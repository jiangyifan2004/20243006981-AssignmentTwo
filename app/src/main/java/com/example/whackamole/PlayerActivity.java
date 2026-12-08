package com.example.whackamole;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;

public class PlayerActivity extends Activity {
    private EditText nameInput;
    private RadioGroup avatars;
    private int finalScore;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_player);
        finalScore = getIntent().getIntExtra(GameActivity.EXTRA_SCORE, 0);
        TextView scoreText = findViewById(R.id.tv_playerscore);
        scoreText.setText(getString(R.string.score, finalScore));
        nameInput = findViewById(R.id.et_playername);
        avatars = findViewById(R.id.rg_avatar);
    }

    public void onclickSubmit(View button) {
        String name = nameInput.getText().toString().trim();
        if (name.isEmpty()) {
            nameInput.setError(getString(R.string.enter_name));
            nameInput.requestFocus();
            return;
        }

        button.setEnabled(false);
        View selected = avatars.findViewById(avatars.getCheckedRadioButtonId());
        int avatarIndex = avatars.indexOfChild(selected);
        Player player = new Player(name, avatarIndex, finalScore);
        Leaderboard.getInstance(this).updateLeaderboard(player);
        startActivity(new Intent(this, LeaderboardActivity.class));
        finish();
    }
}
