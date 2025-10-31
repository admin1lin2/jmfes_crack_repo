package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.material.datepicker.CalendarConstraints;
import java.util.Arrays;

/* loaded from: classes.dex */
public class DateValidatorPointForward implements CalendarConstraints.DateValidator {
    public static final Parcelable.Creator<DateValidatorPointForward> CREATOR = new C1613a();

    /* renamed from: c */
    private final long f7564c;

    /* renamed from: com.google.android.material.datepicker.DateValidatorPointForward$a */
    class C1613a implements Parcelable.Creator<DateValidatorPointForward> {
        C1613a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public DateValidatorPointForward createFromParcel(Parcel parcel) {
            return new DateValidatorPointForward(parcel.readLong(), null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public DateValidatorPointForward[] newArray(int i6) {
            return new DateValidatorPointForward[i6];
        }
    }

    private DateValidatorPointForward(long j6) {
        this.f7564c = j6;
    }

    /* synthetic */ DateValidatorPointForward(long j6, C1613a c1613a) {
        this(j6);
    }

    /* renamed from: f */
    public static DateValidatorPointForward m9248f(long j6) {
        return new DateValidatorPointForward(j6);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.google.android.material.datepicker.CalendarConstraints.DateValidator
    /* renamed from: e */
    public boolean mo9226e(long j6) {
        return j6 >= this.f7564c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof DateValidatorPointForward) && this.f7564c == ((DateValidatorPointForward) obj).f7564c;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f7564c)});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeLong(this.f7564c);
    }
}
