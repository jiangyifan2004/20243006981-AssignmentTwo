package com.example.whackamole;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;

public class LeaderboardActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_leaderboard);

        int[] rows = {R.id.row_1, R.id.row_2, R.id.row_3, R.id.row_4, R.id.row_5};
        ArrayList<Player> players = Leaderboard.getInstance(this).getLeaderboard();
        for (int i = 0; i < players.size(); i++) {
            android.widget.LinearLayout row = findViewById(rows[i]);
            ImageView avatar = (ImageView) row.getChildAt(0);
            TextView name = (TextView) row.getChildAt(1);
            TextView score = (TextView) row.getChildAt(2);
            Player player = players.get(i);
            avatar.setImageResource(player.getAvatar());
            name.setText(getString(R.string.scored, player.getName()));
            score.setText(String.valueOf(player.getScore()));
            row.setVisibility(View.VISIBLE);
        }
    }
}
