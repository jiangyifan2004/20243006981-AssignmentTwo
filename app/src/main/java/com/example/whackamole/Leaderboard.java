package com.example.whackamole;

import android.content.Context;
import android.content.SharedPreferences;

import java.util.ArrayList;

public class Leaderboard {
    private static final int MAX_LEADERBOARD_SIZE = 5;
    private static Leaderboard instance;
    private final ArrayList<Player> players = new ArrayList<>();
    private final SharedPreferences preferences;

    private Leaderboard(Context context) {
        preferences = context.getSharedPreferences("leaderboard", Context.MODE_PRIVATE);
        int count = preferences.getInt("count", 0);
        for (int i = 0; i < count; i++) {
            String name = preferences.getString("name" + i, "");
            int avatar = preferences.getInt("avatar" + i, 0);
            int score = preferences.getInt("score" + i, 0);
            players.add(new Player(name, avatar, score));
        }
    }

    public static Leaderboard getInstance(Context context) {
        if (instance == null) {
            instance = new Leaderboard(context.getApplicationContext());
        }
        return instance;
    }

    public void updateLeaderboard(Player player) {
        // Insert after equal scores, so the earlier result keeps its place.
        int position = 0;
        while (position < players.size() && players.get(position).getScore() >= player.getScore()) {
            position++;
        }
        if (position >= MAX_LEADERBOARD_SIZE) {
            return;
        }
        players.add(position, player);
        if (players.size() > MAX_LEADERBOARD_SIZE) {
            players.remove(MAX_LEADERBOARD_SIZE);
        }

        SharedPreferences.Editor editor = preferences.edit();
        editor.putInt("count", players.size());
        for (int i = 0; i < players.size(); i++) {
            Player entry = players.get(i);
            editor.putString("name" + i, entry.getName());
            editor.putInt("avatar" + i, entry.getAvatarIndex());
            editor.putInt("score" + i, entry.getScore());
        }
        editor.apply();
    }

    public ArrayList<Player> getLeaderboard() {
        return new ArrayList<>(players);
    }
}
