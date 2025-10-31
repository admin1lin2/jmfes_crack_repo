package com.google.android.material.timepicker;

import android.content.res.Resources;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* loaded from: classes.dex */
class TimeModel implements Parcelable {
    public static final Parcelable.Creator<TimeModel> CREATOR = new C1877a();

    /* renamed from: c */
    private final C1885c f9013c;

    /* renamed from: f */
    private final C1885c f9014f;

    /* renamed from: g */
    final int f9015g;

    /* renamed from: h */
    int f9016h;

    /* renamed from: i */
    int f9017i;

    /* renamed from: j */
    int f9018j;

    /* renamed from: k */
    int f9019k;

    /* renamed from: com.google.android.material.timepicker.TimeModel$a */
    class C1877a implements Parcelable.Creator<TimeModel> {
        C1877a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TimeModel createFromParcel(Parcel parcel) {
            return new TimeModel(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public TimeModel[] newArray(int i6) {
            return new TimeModel[i6];
        }
    }

    public TimeModel() {
        this(0);
    }

    public TimeModel(int i6) {
        this(0, 0, 10, i6);
    }

    public TimeModel(int i6, int i7, int i8, int i9) {
        this.f9016h = i6;
        this.f9017i = i7;
        this.f9018j = i8;
        this.f9015g = i9;
        this.f9019k = m10962n(i6);
        this.f9013c = new C1885c(59);
        this.f9014f = new C1885c(i9 == 1 ? 24 : 12);
    }

    protected TimeModel(Parcel parcel) {
        this(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
    }

    /* renamed from: f */
    public static String m10960f(Resources resources, CharSequence charSequence) {
        return m10961m(resources, charSequence, "%02d");
    }

    /* renamed from: m */
    public static String m10961m(Resources resources, CharSequence charSequence, String str) {
        try {
            return String.format(resources.getConfiguration().locale, str, Integer.valueOf(Integer.parseInt(String.valueOf(charSequence))));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    /* renamed from: n */
    private static int m10962n(int i6) {
        return i6 >= 12 ? 1 : 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TimeModel)) {
            return false;
        }
        TimeModel timeModel = (TimeModel) obj;
        return this.f9016h == timeModel.f9016h && this.f9017i == timeModel.f9017i && this.f9015g == timeModel.f9015g && this.f9018j == timeModel.f9018j;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f9015g), Integer.valueOf(this.f9016h), Integer.valueOf(this.f9017i), Integer.valueOf(this.f9018j)});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeInt(this.f9016h);
        parcel.writeInt(this.f9017i);
        parcel.writeInt(this.f9018j);
        parcel.writeInt(this.f9015g);
    }
}
