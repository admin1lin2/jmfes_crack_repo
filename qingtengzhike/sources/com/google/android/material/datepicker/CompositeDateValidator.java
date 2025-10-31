package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.core.util.C0622h;
import com.google.android.material.datepicker.CalendarConstraints;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class CompositeDateValidator implements CalendarConstraints.DateValidator {

    /* renamed from: c */
    private final InterfaceC1611d f7561c;

    /* renamed from: f */
    private final List<CalendarConstraints.DateValidator> f7562f;

    /* renamed from: g */
    private static final InterfaceC1611d f7559g = new C1608a();

    /* renamed from: h */
    private static final InterfaceC1611d f7560h = new C1609b();
    public static final Parcelable.Creator<CompositeDateValidator> CREATOR = new C1610c();

    /* renamed from: com.google.android.material.datepicker.CompositeDateValidator$a */
    class C1608a implements InterfaceC1611d {
        C1608a() {
        }

        @Override // com.google.android.material.datepicker.CompositeDateValidator.InterfaceC1611d
        /* renamed from: a */
        public boolean mo9233a(List<CalendarConstraints.DateValidator> list, long j6) {
            for (CalendarConstraints.DateValidator dateValidator : list) {
                if (dateValidator != null && dateValidator.mo9226e(j6)) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.android.material.datepicker.CompositeDateValidator.InterfaceC1611d
        public int getId() {
            return 1;
        }
    }

    /* renamed from: com.google.android.material.datepicker.CompositeDateValidator$b */
    class C1609b implements InterfaceC1611d {
        C1609b() {
        }

        @Override // com.google.android.material.datepicker.CompositeDateValidator.InterfaceC1611d
        /* renamed from: a */
        public boolean mo9233a(List<CalendarConstraints.DateValidator> list, long j6) {
            for (CalendarConstraints.DateValidator dateValidator : list) {
                if (dateValidator != null && !dateValidator.mo9226e(j6)) {
                    return false;
                }
            }
            return true;
        }

        @Override // com.google.android.material.datepicker.CompositeDateValidator.InterfaceC1611d
        public int getId() {
            return 2;
        }
    }

    /* renamed from: com.google.android.material.datepicker.CompositeDateValidator$c */
    class C1610c implements Parcelable.Creator<CompositeDateValidator> {
        C1610c() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CompositeDateValidator createFromParcel(Parcel parcel) {
            ArrayList readArrayList = parcel.readArrayList(CalendarConstraints.DateValidator.class.getClassLoader());
            int readInt = parcel.readInt();
            return new CompositeDateValidator((List) C0622h.m3361f(readArrayList), (readInt != 2 && readInt == 1) ? CompositeDateValidator.f7559g : CompositeDateValidator.f7560h, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CompositeDateValidator[] newArray(int i6) {
            return new CompositeDateValidator[i6];
        }
    }

    /* renamed from: com.google.android.material.datepicker.CompositeDateValidator$d */
    private interface InterfaceC1611d {
        /* renamed from: a */
        boolean mo9233a(List<CalendarConstraints.DateValidator> list, long j6);

        int getId();
    }

    private CompositeDateValidator(List<CalendarConstraints.DateValidator> list, InterfaceC1611d interfaceC1611d) {
        this.f7562f = list;
        this.f7561c = interfaceC1611d;
    }

    /* synthetic */ CompositeDateValidator(List list, InterfaceC1611d interfaceC1611d, C1608a c1608a) {
        this(list, interfaceC1611d);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.google.android.material.datepicker.CalendarConstraints.DateValidator
    /* renamed from: e */
    public boolean mo9226e(long j6) {
        return this.f7561c.mo9233a(this.f7562f, j6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CompositeDateValidator)) {
            return false;
        }
        CompositeDateValidator compositeDateValidator = (CompositeDateValidator) obj;
        return this.f7562f.equals(compositeDateValidator.f7562f) && this.f7561c.getId() == compositeDateValidator.f7561c.getId();
    }

    public int hashCode() {
        return this.f7562f.hashCode();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeList(this.f7562f);
        parcel.writeInt(this.f7561c.getId());
    }
}
