package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Calendar;
import java.util.GregorianCalendar;

/* loaded from: classes.dex */
final class Month implements Comparable<Month>, Parcelable {
    public static final Parcelable.Creator<Month> CREATOR = new C1627a();

    /* renamed from: c */
    private final Calendar f7605c;

    /* renamed from: f */
    final int f7606f;

    /* renamed from: g */
    final int f7607g;

    /* renamed from: h */
    final int f7608h;

    /* renamed from: i */
    final int f7609i;

    /* renamed from: j */
    final long f7610j;

    /* renamed from: k */
    private String f7611k;

    /* renamed from: com.google.android.material.datepicker.Month$a */
    class C1627a implements Parcelable.Creator<Month> {
        C1627a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Month createFromParcel(Parcel parcel) {
            return Month.m9287m(parcel.readInt(), parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Month[] newArray(int i6) {
            return new Month[i6];
        }
    }

    private Month(Calendar calendar) {
        calendar.set(5, 1);
        Calendar m9421f = C1655w.m9421f(calendar);
        this.f7605c = m9421f;
        this.f7606f = m9421f.get(2);
        this.f7607g = m9421f.get(1);
        this.f7608h = m9421f.getMaximum(7);
        this.f7609i = m9421f.getActualMaximum(5);
        this.f7610j = m9421f.getTimeInMillis();
    }

    /* renamed from: m */
    static Month m9287m(int i6, int i7) {
        Calendar m9432q = C1655w.m9432q();
        m9432q.set(1, i6);
        m9432q.set(2, i7);
        return new Month(m9432q);
    }

    /* renamed from: n */
    static Month m9288n(long j6) {
        Calendar m9432q = C1655w.m9432q();
        m9432q.setTimeInMillis(j6);
        return new Month(m9432q);
    }

    /* renamed from: o */
    static Month m9289o() {
        return new Month(C1655w.m9430o());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Month)) {
            return false;
        }
        Month month = (Month) obj;
        return this.f7606f == month.f7606f && this.f7607g == month.f7607g;
    }

    @Override // java.lang.Comparable
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public int compareTo(Month month) {
        return this.f7605c.compareTo(month.f7605c);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f7606f), Integer.valueOf(this.f7607g)});
    }

    /* renamed from: p */
    int m9291p(int i6) {
        int i7 = this.f7605c.get(7);
        if (i6 <= 0) {
            i6 = this.f7605c.getFirstDayOfWeek();
        }
        int i8 = i7 - i6;
        return i8 < 0 ? i8 + this.f7608h : i8;
    }

    /* renamed from: q */
    long m9292q(int i6) {
        Calendar m9421f = C1655w.m9421f(this.f7605c);
        m9421f.set(5, i6);
        return m9421f.getTimeInMillis();
    }

    /* renamed from: r */
    int m9293r(long j6) {
        Calendar m9421f = C1655w.m9421f(this.f7605c);
        m9421f.setTimeInMillis(j6);
        return m9421f.get(5);
    }

    /* renamed from: s */
    String m9294s() {
        if (this.f7611k == null) {
            this.f7611k = C1641i.m9348l(this.f7605c.getTimeInMillis());
        }
        return this.f7611k;
    }

    /* renamed from: t */
    long m9295t() {
        return this.f7605c.getTimeInMillis();
    }

    /* renamed from: u */
    Month m9296u(int i6) {
        Calendar m9421f = C1655w.m9421f(this.f7605c);
        m9421f.add(2, i6);
        return new Month(m9421f);
    }

    /* renamed from: v */
    int m9297v(Month month) {
        if (this.f7605c instanceof GregorianCalendar) {
            return ((month.f7607g - this.f7607g) * 12) + (month.f7606f - this.f7606f);
        }
        throw new IllegalArgumentException("Only Gregorian calendars are supported.");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeInt(this.f7607g);
        parcel.writeInt(this.f7606f);
    }
}
