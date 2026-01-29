package com.coderhack.leaderboard.util;

import java.util.HashSet;
import java.util.Set;

public class BadgeCalculator {

    public static Set<String> calculateBadges(int score) {
        Set<String> badges = new HashSet<>();

        if (score >= 1) badges.add("Code Ninja");
        if (score >= 30) badges.add("Code Champ");
        if (score >= 60) badges.add("Code Master");

        return badges;
    }
}