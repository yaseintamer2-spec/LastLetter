import React from "react";
import { Modal, StyleSheet, Text, TouchableOpacity, View, Image } from "react-native";
import { AvatarImage } from "./AvatarImage";
import { RANK_IMAGES } from "@/data/ranks";

export interface ProfileData {
  username: string;
  avatar_id: string;
  rp: number;
  words_played?: number;
  wins?: number;
}

interface ProfileModalProps {
  visible: boolean;
  onClose: () => void;
  data: ProfileData | null;
}

function getTier(rp: number): string {
  const RANKS = [
    "Bronze 1", "Bronze 2", "Bronze 3",
    "Silver 1", "Silver 2", "Silver 3",
    "Gold 1", "Gold 2", "Gold 3",
    "Platinum 1", "Platinum 2", "Platinum 3",
    "Diamond 1", "Diamond 2", "Diamond 3",
    "Emerald 1", "Emerald 2",
    "Nightmare"
  ];
  const index = Math.floor(rp / 100);
  return RANKS[Math.min(index, RANKS.length - 1)];
}

export function ProfileModal({ visible, onClose, data }: ProfileModalProps) {
  if (!data) return null;
  const tier = getTier(data.rp);

  return (
    <Modal visible={visible} transparent animationType="fade" onRequestClose={onClose}>
      <TouchableOpacity style={styles.overlay} activeOpacity={1} onPress={onClose}>
        <TouchableOpacity activeOpacity={1} style={styles.card}>
          <View style={styles.header}>
            <AvatarImage avatarId={data.avatar_id} size={80} />
            <View style={styles.rankBadge}>
              <Image source={RANK_IMAGES[tier]} style={styles.rankImg} />
            </View>
          </View>

          <Text style={styles.name}>{data.username}</Text>
          <Text style={styles.tier}>{tier.toUpperCase()}</Text>

          <View style={styles.stats}>
            <View style={styles.statBox}>
              <Text style={styles.statVal}>{data.rp}</Text>
              <Text style={styles.statLabel}>RP</Text>
            </View>
            <View style={styles.statBox}>
              <Text style={styles.statVal}>{data.wins ?? 0}</Text>
              <Text style={styles.statLabel}>WINS</Text>
            </View>
          </View>

          <TouchableOpacity style={styles.closeBtn} onPress={onClose}>
            <Text style={styles.closeText}>CLOSE</Text>
          </TouchableOpacity>
        </TouchableOpacity>
      </TouchableOpacity>
    </Modal>
  );
}

const styles = StyleSheet.create({
  overlay: { flex: 1, backgroundColor: "rgba(0,0,0,0.8)", alignItems: "center", justifyContent: "center" },
  card: { width: 280, backgroundColor: "#0D1728", borderRadius: 24, borderWidth: 2, borderColor: "#1A2540", padding: 24, alignItems: "center" },
  header: { width: 80, height: 80, marginBottom: 16, position: "relative" },
  rankBadge: { position: "absolute", bottom: -4, right: -4, backgroundColor: "#0D1728", borderRadius: 12, padding: 4, borderWidth: 1, borderColor: "#1A2540" },
  rankImg: { width: 28, height: 28, resizeMode: "contain" },
  name: { fontSize: 20, fontFamily: "Inter_900Black", color: "#EAF6FF", marginBottom: 4 },
  tier: { fontSize: 12, fontFamily: "Inter_800ExtraBold", color: "#00D4FF", letterSpacing: 1, marginBottom: 20 },
  stats: { flexDirection: "row", gap: 32, marginBottom: 24 },
  statBox: { alignItems: "center" },
  statVal: { fontSize: 18, fontFamily: "Inter_900Black", color: "#EAF6FF" },
  statLabel: { fontSize: 10, fontFamily: "Inter_700Bold", color: "#6F819A" },
  closeBtn: { width: "100%", height: 48, borderRadius: 14, backgroundColor: "#1A2540", alignItems: "center", justifyContent: "center" },
  closeText: { fontSize: 14, fontFamily: "Inter_800ExtraBold", color: "#EAF6FF" },
});
