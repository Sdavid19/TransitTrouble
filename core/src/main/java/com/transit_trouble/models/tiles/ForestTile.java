package com.transit_trouble.models.tiles;

import java.util.concurrent.ThreadLocalRandom;

public class ForestTile extends Tile {

    private int treeCount;
    private float growthTimer;
    private float growthInterval;
    private static final int MAX_TREES = 4;
    private boolean justMatured = false;

    private static final float MIN_GROWTH_MINUTES = 1f;
    private static final float MAX_GROWTH_MINUTES = 5f;

    public ForestTile(int x, int y, int initialTreeNumber) {
        super(x, y);
        this.treeCount = initialTreeNumber;
        this.growthTimer = 0f;
        this.growthInterval = getRandomInterval();
    }

    /**
     * További fa növesztése az idő függvényében
     *
     */
    public int growTrees(float deltaTime) {
        if (treeCount >= MAX_TREES) {
            return 0;
        }

        growthTimer += deltaTime;

        if (growthTimer >= growthInterval) {
            treeCount++;
            growthTimer = 0f;
            growthInterval = getRandomInterval();

            if (treeCount == MAX_TREES) {
                justMatured = true;
            }

            return 1;
        }

        return 0;
    }

    /**
     * Az adott fa most érte-e el a max szintet vagy sem
     *
     */
    public boolean justReachedMax() {
        if (justMatured) {
            justMatured = false;
            return true;
        }
        return false;
    }

    /**
     * Radnom időköz visszaadása a növekedéshez
     *
     */
    private float getRandomInterval() {
        float minSec = MIN_GROWTH_MINUTES * 60;
        float maxSec = MAX_GROWTH_MINUTES * 60;

        return ThreadLocalRandom.current().nextFloat() * (maxSec - minSec) + minSec;
    }

    public int getTreeCount() {
        return treeCount;
    }
}
