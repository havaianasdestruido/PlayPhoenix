package com.google.android.music;

import android.util.Log;
import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Random;
import java.util.TreeSet;

/* loaded from: classes.dex */
public class StrictShuffler {
    private LinkedList<Integer> mHistoryOfNumbers;
    private int mHistorySize;
    private final int mMaxHistorySize;
    private TreeSet<Integer> mPreviousNumbers;
    private Random mRandom;

    public StrictShuffler() {
        this.mHistoryOfNumbers = Lists.newLinkedList();
        this.mPreviousNumbers = Sets.newTreeSet();
        this.mHistorySize = 1;
        this.mRandom = new Random();
        this.mMaxHistorySize = 200;
    }

    public StrictShuffler(int maxHistorySize) {
        this.mHistoryOfNumbers = Lists.newLinkedList();
        this.mPreviousNumbers = Sets.newTreeSet();
        this.mHistorySize = 1;
        this.mRandom = new Random();
        this.mMaxHistorySize = maxHistorySize;
    }

    public void setHistorySize(int size) {
        this.mHistoryOfNumbers.clear();
        this.mPreviousNumbers.clear();
        int i = this.mMaxHistorySize;
        if (size > i) {
            this.mHistorySize = i;
        } else {
            this.mHistorySize = size;
        }
    }

    public int nextInt(int i) {
        if (i < this.mHistorySize) {
            int i2 = this.mHistorySize;
            StringBuilder sb = new StringBuilder(84);
            sb.append("Given range (");
            sb.append(i);
            sb.append(") must be larger than the assigned history size: ");
            sb.append(i2);
            throw new IllegalArgumentException(sb.toString());
        }
        cleanUpHistory();
        int i3 = 0;
        do {
            int nextInt = this.mRandom.nextInt(i);
            if (!this.mPreviousNumbers.contains(Integer.valueOf(nextInt))) {
                this.mPreviousNumbers.add(Integer.valueOf(nextInt));
                this.mHistoryOfNumbers.add(Integer.valueOf(nextInt));
                return nextInt;
            }
            i3++;
        } while (i3 <= 20);
        Log.w("StrictShuffler", "Too many iterations to get a non-repeated random number.  Returning next available integer");
        int nextAvailableInt = getNextAvailableInt(i);
        this.mPreviousNumbers.add(Integer.valueOf(nextAvailableInt));
        this.mHistoryOfNumbers.add(Integer.valueOf(nextAvailableInt));
        return nextAvailableInt;
    }

    private int getNextAvailableInt(int i) {
        Iterator<Integer> it = this.mPreviousNumbers.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            if (it.next().intValue() == i2) {
                i2++;
            } else {
                return i2;
            }
        }
        if (i2 >= i) {
            throw new IllegalArgumentException("No valid return");
        }
        return i2;
    }

    private void cleanUpHistory() {
        if (!this.mHistoryOfNumbers.isEmpty() && this.mHistoryOfNumbers.size() >= this.mHistorySize) {
            for (int i = 0; i < Math.max(1, this.mHistorySize / 2); i++) {
                this.mPreviousNumbers.remove(this.mHistoryOfNumbers.removeFirst());
            }
        }
    }
}
