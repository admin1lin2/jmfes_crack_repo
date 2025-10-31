package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.material.datepicker.CalendarConstraints;
import java.util.Arrays;

/* loaded from: classes.dex */
public class DateValidatorPointBackward implements CalendarConstraints.DateValidator {
    public static final Parcelable.Creator<DateValidatorPointBackward> CREATOR = new C1612a();

    /* renamed from: c */
    private final long f7563c;

    /* renamed from: com.google.android.material.datepicker.DateValidatorPointBackward$a */
    class C1612a implements Parcelable.Creator<DateValidatorPointBackward> {
        C1612a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public DateValidatorPointBackward createFromParcel(Parcel parcel) {
            return new DateValidatorPointBackward(parcel.readLong(), null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public DateValidatorPointBackward[] newArray(int i6) {
            return new DateValidatorPointBackward[i6];
        }
    }

    private DateValidatorPointBackward(long j6) {
        this.f7563c = j6;
    }

    /* synthetic */ DateValidatorPointBackward(long j6, C1612a c1612a) {
        this(j6);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.google.android.material.datepicker.CalendarConstraints.DateValidator
    /* renamed from: e */
    public boolean mo9226e(long j6) {
        return j6 <= this.f7563c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof DateValidatorPointBackward) && this.f7563c == ((DateValidatorPointBackward) obj).f7563c;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f7563c)});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeLong(this.f7563c);
    }
}
