package com.example.whackamole;

public class Player {
    // The colour order matches the radio buttons on the player screen.
    private static final int[] AVATARS = {
        R.drawable.img_grey_mole, R.drawable.img_blue_mole, R.drawable.img_orange_mole,
        R.drawable.img_green_mole, R.drawable.img_purple_mole, R.drawable.img_pink_mole
    };

    private final String name;
    private final int avatarIndex;
    private final int score;

    public Player(String name, int avatarIndex, int score) {
        this.name = name;
        this.avatarIndex = avatarIndex;
        this.score = score;
    }

    public String getName() {
        return name;
    }

    public int getAvatarIndex() {
        return avatarIndex;
    }

    public int getAvatar() {
        return AVATARS[avatarIndex];
    }

    public int getScore() {
        return score;
    }
}
