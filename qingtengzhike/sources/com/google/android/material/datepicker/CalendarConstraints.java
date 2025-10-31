package com.google.android.material.datepicker;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.core.util.C0617c;
import java.util.Arrays;
import java.util.Objects;

/* loaded from: classes.dex */
public final class CalendarConstraints implements Parcelable {
    public static final Parcelable.Creator<CalendarConstraints> CREATOR = new C1606a();

    /* renamed from: c */
    private final Month f7545c;

    /* renamed from: f */
    private final Month f7546f;

    /* renamed from: g */
    private final DateValidator f7547g;

    /* renamed from: h */
    private Month f7548h;

    /* renamed from: i */
    private final int f7549i;

    /* renamed from: j */
    private final int f7550j;

    /* renamed from: k */
    private final int f7551k;

    public interface DateValidator extends Parcelable {
        /* renamed from: e */
        boolean mo9226e(long j6);
    }

    /* renamed from: com.google.android.material.datepicker.CalendarConstraints$a */
    class C1606a implements Parcelable.Creator<CalendarConstraints> {
        C1606a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CalendarConstraints createFromParcel(Parcel parcel) {
            return new CalendarConstraints((Month) parcel.readParcelable(Month.class.getClassLoader()), (Month) parcel.readParcelable(Month.class.getClassLoader()), (DateValidator) parcel.readParcelable(DateValidator.class.getClassLoader()), (Month) parcel.readParcelable(Month.class.getClassLoader()), parcel.readInt(), null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CalendarConstraints[] newArray(int i6) {
            return new CalendarConstraints[i6];
        }
    }

    /* renamed from: com.google.android.material.datepicker.CalendarConstraints$b */
    public static final class C1607b {

        /* renamed from: f */
        static final long f7552f = C1655w.m9416a(Month.m9287m(1900, 0).f7610j);

        /* renamed from: g */
        static final long f7553g = C1655w.m9416a(Month.m9287m(2100, 11).f7610j);

        /* renamed from: a */
        private long f7554a;

        /* renamed from: b */
        private long f7555b;

        /* renamed from: c */
        private Long f7556c;

        /* renamed from: d */
        private int f7557d;

        /* renamed from: e */
        private DateValidator f7558e;

        C1607b(CalendarConstraints calendarConstraints) {
            this.f7554a = f7552f;
            this.f7555b = f7553g;
            this.f7558e = DateValidatorPointForward.m9248f(Long.MIN_VALUE);
            this.f7554a = calendarConstraints.f7545c.f7610j;
            this.f7555b = calendarConstraints.f7546f.f7610j;
            this.f7556c = Long.valueOf(calendarConstraints.f7548h.f7610j);
            this.f7557d = calendarConstraints.f7549i;
            this.f7558e = calendarConstraints.f7547g;
        }

        /* renamed from: a */
        public CalendarConstraints m9229a() {
            Bundle bundle = new Bundle();
            bundle.putParcelable("DEEP_COPY_VALIDATOR_KEY", this.f7558e);
            Month m9288n = Month.m9288n(this.f7554a);
            Month m9288n2 = Month.m9288n(this.f7555b);
            DateValidator dateValidator = (DateValidator) bundle.getParcelable("DEEP_COPY_VALIDATOR_KEY");
            Long l6 = this.f7556c;
            return new CalendarConstraints(m9288n, m9288n2, dateValidator, l6 == null ? null : Month.m9288n(l6.longValue()), this.f7557d, null);
        }

        /* renamed from: b */
        public C1607b m9230b(long j6) {
            this.f7556c = Long.valueOf(j6);
            return this;
        }
    }

    private CalendarConstraints(Month month, Month month2, DateValidator dateValidator, Month month3, int i6) {
        Objects.requireNonNull(month, "start cannot be null");
        Objects.requireNonNull(month2, "end cannot be null");
        Objects.requireNonNull(dateValidator, "validator cannot be null");
        this.f7545c = month;
        this.f7546f = month2;
        this.f7548h = month3;
        this.f7549i = i6;
        this.f7547g = dateValidator;
        if (month3 != null && month.compareTo(month3) > 0) {
            throw new IllegalArgumentException("start Month cannot be after current Month");
        }
        if (month3 != null && month3.compareTo(month2) > 0) {
            throw new IllegalArgumentException("current Month cannot be after end Month");
        }
        if (i6 < 0 || i6 > C1655w.m9432q().getMaximum(7)) {
            throw new IllegalArgumentException("firstDayOfWeek is not valid");
        }
        this.f7551k = month.m9297v(month2) + 1;
        this.f7550j = (month2.f7607g - month.f7607g) + 1;
    }

    /* synthetic */ CalendarConstraints(Month month, Month month2, DateValidator dateValidator, Month month3, int i6, C1606a c1606a) {
        this(month, month2, dateValidator, month3, i6);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CalendarConstraints)) {
            return false;
        }
        CalendarConstraints calendarConstraints = (CalendarConstraints) obj;
        return this.f7545c.equals(calendarConstraints.f7545c) && this.f7546f.equals(calendarConstraints.f7546f) && C0617c.m3349a(this.f7548h, calendarConstraints.f7548h) && this.f7549i == calendarConstraints.f7549i && this.f7547g.equals(calendarConstraints.f7547g);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f7545c, this.f7546f, this.f7548h, Integer.valueOf(this.f7549i), this.f7547g});
    }

    /* renamed from: q */
    Month m9217q(Month month) {
        return month.compareTo(this.f7545c) < 0 ? this.f7545c : month.compareTo(this.f7546f) > 0 ? this.f7546f : month;
    }

    /* renamed from: r */
    public DateValidator m9218r() {
        return this.f7547g;
    }

    /* renamed from: s */
    Month m9219s() {
        return this.f7546f;
    }

    /* renamed from: t */
    int m9220t() {
        return this.f7549i;
    }

    /* renamed from: u */
    int m9221u() {
        return this.f7551k;
    }

    /* renamed from: v */
    Month m9222v() {
        return this.f7548h;
    }

    /* renamed from: w */
    Month m9223w() {
        return this.f7545c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeParcelable(this.f7545c, 0);
        parcel.writeParcelable(this.f7546f, 0);
        parcel.writeParcelable(this.f7548h, 0);
        parcel.writeParcelable(this.f7547g, 0);
        parcel.writeInt(this.f7549i);
    }

    /* renamed from: x */
    int m9224x() {
        return this.f7550j;
    }

    /* renamed from: y */
    boolean m9225y(long j6) {
        if (this.f7545c.m9292q(1) <= j6) {
            Month month = this.f7546f;
            if (j6 <= month.m9292q(month.f7609i)) {
                return true;
            }
        }
        return false;
    }
}
