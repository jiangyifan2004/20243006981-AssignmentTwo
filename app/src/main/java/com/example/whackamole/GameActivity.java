package com.example.whackamole;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;

import java.util.ArrayList;

public class GameActivity extends Activity {
    static final String EXTRA_SCORE = "score";
    private GameLogic gameLogic;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);
        int[] holeIds = {
            R.id.iv_without_mole_01, R.id.iv_without_mole_02, R.id.iv_without_mole_03,
            R.id.iv_without_mole_04, R.id.iv_without_mole_05, R.id.iv_without_mole_06,
            R.id.iv_without_mole_07, R.id.iv_without_mole_08, R.id.iv_without_mole_09
        };
        ArrayList<ImageView> holes = new ArrayList<>();
        for (int id : holeIds) {
            holes.add(findViewById(id));
        }
        gameLogic = new GameLogic(this, holes, findViewById(R.id.tv_score_text),
                findViewById(R.id.tv_timer_text));
        if (savedInstanceState != null) {
            gameLogic.restore(savedInstanceState.getInt(EXTRA_SCORE), savedInstanceState.getLong("endTime"));
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        gameLogic.startGame();
    }

    @Override
    protected void onPause() {
        gameLogic.stopGame();
        super.onPause();
    }

    @Override
    protected void onSaveInstanceState(Bundle state) {
        super.onSaveInstanceState(state);
        state.putInt(EXTRA_SCORE, gameLogic.getScore());
        state.putLong("endTime", gameLogic.getEndTime());
    }

    void finishGame(int score) {
        Intent intent = new Intent(this, PlayerActivity.class);
        intent.putExtra(EXTRA_SCORE, score);
        startActivity(intent);
        finish();
    }
}
