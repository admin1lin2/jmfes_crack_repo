package com.tstudy.blepenlib.exception;

/* loaded from: classes.dex */
public class GattException extends BleException {
    private int gattStatus;

    public GattException(int i6) {
        super(101, "Gatt Exception Occurred! ");
        this.gattStatus = i6;
    }

    public int getGattStatus() {
        return this.gattStatus;
    }

    public GattException setGattStatus(int i6) {
        this.gattStatus = i6;
        return this;
    }

    @Override // com.tstudy.blepenlib.exception.BleException
    public String toString() {
        return "GattException{gattStatus=" + this.gattStatus + "} " + super.toString();
    }
}
