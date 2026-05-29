export const RANK_IMAGES: Record<string, any> = {
  "Bronze 1": require("../assets/images/ranks/bronze_1.png"),
  "Bronze 2": require("../assets/images/ranks/bronze_2.png"),
  "Bronze 3": require("../assets/images/ranks/bronze_3.png"),
  "Silver 1": require("../assets/images/ranks/silver_1.png"),
  "Silver 2": require("../assets/images/ranks/silver_2.png"),
  "Silver 3": require("../assets/images/ranks/silver_3.png"),
  "Gold 1": require("../assets/images/ranks/gold_1.png"),
  "Gold 2": require("../assets/images/ranks/gold_2.png"),
  "Gold 3": require("../assets/images/ranks/gold_3.png"),
  "Platinum 1": require("../assets/images/ranks/platinum_1.png"),
  "Platinum 2": require("../assets/images/ranks/platinum_2.png"),
  "Platinum 3": require("../assets/images/ranks/platinum_3.png"),
  "Diamond 1": require("../assets/images/ranks/diamond_1.png"),
  "Diamond 2": require("../assets/images/ranks/diamond_2.png"),
  "Diamond 3": require("../assets/images/ranks/diamond_3.png"),
  "Emerald 1": require("../assets/images/ranks/emerald_1.png"),
  "Emerald 2": require("../assets/images/ranks/emerald_2.png"),
  "Nightmare": require("../assets/images/ranks/nightmare.png"),
};

export const RANK_COLORS: Record<string, string> = {
  "Bronze": "#CD7F32",
  "Silver": "#C0C0C0",
  "Gold": "#FFD700",
  "Platinum": "#00D4FF",
  "Diamond": "#A855F7",
  "Emerald": "#10B981",
  "Nightmare": "#EF4444",
};

export function getRankColor(name: string): string {
  const base = name.split(" ")[0];
  return RANK_COLORS[base] || "#8899BB";
}
