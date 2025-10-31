package com.tstudy.blepenlib.data;

import android.bluetooth.BluetoothDevice;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* loaded from: classes.dex */
public class BleDevice implements Parcelable, Comparable<BleDevice> {
    public static final Parcelable.Creator<BleDevice> CREATOR = new C2339a();

    /* renamed from: c */
    private BluetoothDevice f11230c;

    /* renamed from: f */
    private byte[] f11231f;

    /* renamed from: g */
    private int f11232g;

    /* renamed from: h */
    private long f11233h;

    /* renamed from: com.tstudy.blepenlib.data.BleDevice$a */
    class C2339a implements Parcelable.Creator<BleDevice> {
        C2339a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public BleDevice createFromParcel(Parcel parcel) {
            return new BleDevice(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public BleDevice[] newArray(int i6) {
            return new BleDevice[i6];
        }
    }

    public BleDevice() {
    }

    public BleDevice(BluetoothDevice bluetoothDevice, int i6, byte[] bArr, long j6) {
        this.f11230c = bluetoothDevice;
        this.f11231f = bArr;
        this.f11232g = i6;
        this.f11233h = j6;
    }

    protected BleDevice(Parcel parcel) {
        this.f11230c = (BluetoothDevice) parcel.readParcelable(BluetoothDevice.class.getClassLoader());
        this.f11231f = parcel.createByteArray();
        this.f11232g = parcel.readInt();
        this.f11233h = parcel.readLong();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.f11230c, ((BleDevice) obj).f11230c);
    }

    @Override // java.lang.Comparable
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public int compareTo(BleDevice bleDevice) {
        return m12536q() >= bleDevice.m12536q() ? -1 : 1;
    }

    /* renamed from: m */
    public BluetoothDevice m12532m() {
        return this.f11230c;
    }

    /* renamed from: n */
    public String m12533n() {
        if (this.f11230c == null) {
            return "";
        }
        return this.f11230c.getName() + this.f11230c.getAddress();
    }

    /* renamed from: o */
    public String m12534o() {
        BluetoothDevice bluetoothDevice = this.f11230c;
        if (bluetoothDevice != null) {
            return bluetoothDevice.getAddress();
        }
        return null;
    }

    /* renamed from: p */
    public String m12535p() {
        BluetoothDevice bluetoothDevice = this.f11230c;
        if (bluetoothDevice != null) {
            return bluetoothDevice.getName();
        }
        return null;
    }

    /* renamed from: q */
    public int m12536q() {
        return this.f11232g;
    }

    /* renamed from: r */
    public byte[] m12537r() {
        return this.f11231f;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeParcelable(this.f11230c, i6);
        parcel.writeByteArray(this.f11231f);
        parcel.writeInt(this.f11232g);
        parcel.writeLong(this.f11233h);
    }
}
