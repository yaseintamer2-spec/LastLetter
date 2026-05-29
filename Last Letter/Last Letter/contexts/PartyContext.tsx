import React, { createContext, useContext, useState, useCallback, useEffect } from "react";
import { useGame, Friend } from "./GameContext";
import { supabase } from "@/lib/supabase";
import * as Haptics from "expo-haptics";
import { Platform } from "react-native";

interface PartyMember {
  id: string;
  username: string;
  avatar: string;
  rp: number;
  isLeader: boolean;
}

interface PartyContextType {
  partyId: string | null;
  members: PartyMember[];
  isLeader: boolean;
  createParty: () => Promise<void>;
  leaveParty: () => Promise<void>;
  inviteFriend: (friendId: string) => Promise<void>;
  kickMember: (userId: string) => Promise<void>;
  showInviteModal: boolean;
  setShowInviteModal: (val: boolean) => void;
}

const PartyContext = createContext<PartyContextType | null>(null);

export function PartyProvider({ children }: { children: React.ReactNode }) {
  const { profile } = useGame();
  const [partyId, setPartyId] = useState<string | null>(null);
  const [members, setMembers] = useState<PartyMember[]>([]);
  const [showInviteModal, setShowInviteModal] = useState(false);

  const isLeader = members.find(m => m.id === profile.id)?.isLeader ?? false;

  const createParty = useCallback(async () => {
    // Logic to initialize a party session in Supabase Realtime
    setPartyId("party_" + Math.random().toString(36).substr(2, 9));
    setMembers([{
      id: profile.id,
      username: profile.username,
      avatar: profile.avatar,
      rp: profile.rp,
      isLeader: true
    }]);
    if (Platform.OS !== "web") Haptics.impactAsync(Haptics.ImpactFeedbackStyle.Medium);
  }, [profile]);

  const leaveParty = useCallback(async () => {
    setPartyId(null);
    setMembers([]);
  }, []);

  const inviteFriend = useCallback(async (friendId: string) => {
    // Placeholder for sending notification
    if (Platform.OS !== "web") Haptics.notificationAsync(Haptics.NotificationFeedbackType.Success);
  }, []);

  const kickMember = useCallback(async (userId: string) => {
    setMembers(prev => prev.filter(m => m.id !== userId));
  }, []);

  return (
    <PartyContext.Provider value={{
      partyId, members, isLeader, createParty, leaveParty, inviteFriend, kickMember,
      showInviteModal, setShowInviteModal
    }}>
      {children}
    </PartyContext.Provider>
  );
}

export function useParty() {
  const ctx = useContext(PartyContext);
  if (!ctx) throw new Error("useParty must be used within PartyProvider");
  return ctx;
}
