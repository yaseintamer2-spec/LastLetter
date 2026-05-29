import React, { createContext, useContext, useEffect, useState, useCallback } from "react";
import { Platform } from "react-native";
import {
  MobileAds,
  BannerAd,
  BannerAdSize,
  TestIds,
  InterstitialAd,
  AdEventType,
  RewardedAd,
  RewardedAdEventType
} from "react-native-google-mobile-ads";

// Real IDs provided by user
const APP_ID = "ca-app-pub-1445407957198527~4580529986";
const BANNER_ID = "ca-app-pub-1445407957198527/3628586568";
const INTERSTITIAL_ID = "ca-app-pub-1445407957198527/6095352248";
const REWARDED_ID = "ca-app-pub-1445407957198527/6949268913";

// Use test IDs in dev if needed, but the user asked for these specific ones
const bannerUnitId = __DEV__ ? TestIds.BANNER : BANNER_ID;
const interstitialUnitId = __DEV__ ? TestIds.INTERSTITIAL : INTERSTITIAL_ID;
const rewardedUnitId = __DEV__ ? TestIds.REWARDED : REWARDED_ID;

interface AdContextType {
  showInterstitial: () => void;
  showRewarded: (onComplete: () => void) => void;
  isInterstitialLoaded: boolean;
  isRewardedLoaded: boolean;
}

const AdContext = createContext<AdContextType | null>(null);

const interstitial = InterstitialAd.createForAdRequest(interstitialUnitId, {
  requestNonPersonalizedAdsOnly: true,
});

const rewarded = RewardedAd.createForAdRequest(rewardedUnitId, {
  requestNonPersonalizedAdsOnly: true,
});

export function AdProvider({ children }: { children: React.ReactNode }) {
  const [interstitialLoaded, setInterstitialLoaded] = useState(false);
  const [rewardedLoaded, setRewardedLoaded] = useState(false);

  useEffect(() => {
    MobileAds().initialize();

    const unsubscribeInterstitial = interstitial.addAdEventListener(AdEventType.LOADED, () => {
      setInterstitialLoaded(true);
    });

    const unsubscribeInterstitialClosed = interstitial.addAdEventListener(AdEventType.CLOSED, () => {
      setInterstitialLoaded(false);
      interstitial.load();
    });

    const unsubscribeRewarded = rewarded.addAdEventListener(RewardedAdEventType.LOADED, () => {
      setRewardedLoaded(true);
    });

    const unsubscribeRewardedClosed = rewarded.addAdEventListener(AdEventType.CLOSED, () => {
      setRewardedLoaded(false);
      rewarded.load();
    });

    interstitial.load();
    rewarded.load();

    return () => {
      unsubscribeInterstitial();
      unsubscribeInterstitialClosed();
      unsubscribeRewarded();
      unsubscribeRewardedClosed();
    };
  }, []);

  const showInterstitial = useCallback(() => {
    if (interstitialLoaded) {
      interstitial.show();
    } else {
      interstitial.load();
    }
  }, [interstitialLoaded]);

  const showRewarded = useCallback((onComplete: () => void) => {
    if (rewardedLoaded) {
      const unsubscribeEarned = rewarded.addAdEventListener(
        RewardedAdEventType.EARNED_REWARD,
        (reward) => {
          onComplete();
          unsubscribeEarned();
        }
      );
      rewarded.show();
    } else {
      rewarded.load();
    }
  }, [rewardedLoaded]);

  return (
    <AdContext.Provider value={{ showInterstitial, showRewarded, isInterstitialLoaded: interstitialLoaded, isRewardedLoaded: rewardedLoaded }}>
      {children}
    </AdContext.Provider>
  );
}

export function useAds() {
  const context = useContext(AdContext);
  if (!context) throw new Error("useAds must be used within AdProvider");
  return context;
}

export { BannerAd, BannerAdSize, bannerUnitId };
