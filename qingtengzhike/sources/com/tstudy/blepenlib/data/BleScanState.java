package com.tstudy.blepenlib.data;

/* loaded from: classes.dex */
public enum BleScanState {
    STATE_IDLE(-1),
    STATE_SCANNING(1);

    private int code;

    BleScanState(int i6) {
        this.code = i6;
    }

    public int getCode() {
        return this.code;
    }
}
