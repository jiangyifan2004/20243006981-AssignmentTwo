package com.example.whackamole;

import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.Random;

public class GameLogic {
    private static final long MOLE_DISPLAY_TIME = 1000;
    private static final long GAME_DURATION = 30000;
    private final GameActivity activity;
    private final ArrayList<Mole> moles = new ArrayList<>();
    private final TextView scoreTextView;
    private final TextView timerTextView;
    private final Random random = new Random();
    private final Handler moleHandler = new Handler(Looper.getMainLooper());
    private final Runnable moleRunnable = this::showNextMole;
    private CountDownTimer gameTimer;
    private int currentMoleIndex = -1;
    private int currentScore;
    private long endTime;

    public GameLogic(GameActivity activity, ArrayList<ImageView> holes,
                     TextView scoreTextView, TextView timerTextView) {
        this.activity = activity;
        this.scoreTextView = scoreTextView;
        this.timerTextView = timerTextView;
        for (int i = 0; i < holes.size(); i++) {
            Mole mole = new Mole(i, holes.get(i));
            moles.add(mole);
            mole.getImageView().setOnClickListener(view -> hitMole(mole));
        }
    }

    public void startGame() {
        if (endTime == 0) {
            endTime = SystemClock.elapsedRealtime() + GAME_DURATION;
        }
        updateScoreText();
        long remaining = endTime - SystemClock.elapsedRealtime();
        if (remaining <= 0) {
            activity.finishGame(currentScore);
            return;
        }
        showNextMole();
        gameTimer = new CountDownTimer(remaining, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                long seconds = (millisUntilFinished + 999) / 1000;
                timerTextView.setText(activity.getString(R.string.time, seconds));
            }

            @Override
            public void onFinish() {
                stopGame();
                activity.finishGame(currentScore);
            }
        }.start();
    }

    private void showNextMole() {
        hideMole();
        currentMoleIndex = random.nextInt(moles.size());
        moles.get(currentMoleIndex).setVisible(true);
        moleHandler.postDelayed(moleRunnable, MOLE_DISPLAY_TIME);
    }

    private void hitMole(Mole mole) {
        if (mole.isVisible() && SystemClock.elapsedRealtime() < endTime) {
            // Hide immediately so a second tap cannot score on the same mole.
            hideMole();
            currentScore++;
            updateScoreText();
        }
    }

    private void hideMole() {
        if (currentMoleIndex >= 0) {
            moles.get(currentMoleIndex).setVisible(false);
            currentMoleIndex = -1;
        }
    }

    private void updateScoreText() {
        scoreTextView.setText(activity.getString(R.string.score, currentScore));
    }

    public void stopGame() {
        moleHandler.removeCallbacks(moleRunnable);
        if (gameTimer != null) {
            gameTimer.cancel();
        }
        hideMole();
    }

    public int getScore() {
        return currentScore;
    }

    public long getEndTime() {
        return endTime;
    }

    public void restore(int score, long endTime) {
        currentScore = score;
        this.endTime = endTime;
    }
}
