package com.haibin.calendarview;

import java.io.Serializable;

/* loaded from: classes.dex */
final class Month implements Serializable {
    private int count;
    private int diff;
    private int month;
    private int year;

    Month() {
    }

    int getCount() {
        return this.count;
    }

    int getDiff() {
        return this.diff;
    }

    int getMonth() {
        return this.month;
    }

    int getYear() {
        return this.year;
    }

    void setCount(int i6) {
        this.count = i6;
    }

    void setDiff(int i6) {
        this.diff = i6;
    }

    void setMonth(int i6) {
        this.month = i6;
    }

    void setYear(int i6) {
        this.year = i6;
    }
}
