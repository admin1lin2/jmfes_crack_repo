package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.lifecycle.Lifecycle;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes.dex */
final class FragmentState implements Parcelable {
    public static final Parcelable.Creator<FragmentState> CREATOR = new C0898a();

    /* renamed from: c */
    final String f3933c;

    /* renamed from: f */
    final String f3934f;

    /* renamed from: g */
    final boolean f3935g;

    /* renamed from: h */
    final int f3936h;

    /* renamed from: i */
    final int f3937i;

    /* renamed from: j */
    final String f3938j;

    /* renamed from: k */
    final boolean f3939k;

    /* renamed from: l */
    final boolean f3940l;

    /* renamed from: m */
    final boolean f3941m;

    /* renamed from: n */
    final Bundle f3942n;

    /* renamed from: o */
    final boolean f3943o;

    /* renamed from: p */
    final int f3944p;

    /* renamed from: q */
    Bundle f3945q;

    /* renamed from: androidx.fragment.app.FragmentState$a */
    class C0898a implements Parcelable.Creator<FragmentState> {
        C0898a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public FragmentState createFromParcel(Parcel parcel) {
            return new FragmentState(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public FragmentState[] newArray(int i6) {
            return new FragmentState[i6];
        }
    }

    FragmentState(Parcel parcel) {
        this.f3933c = parcel.readString();
        this.f3934f = parcel.readString();
        this.f3935g = parcel.readInt() != 0;
        this.f3936h = parcel.readInt();
        this.f3937i = parcel.readInt();
        this.f3938j = parcel.readString();
        this.f3939k = parcel.readInt() != 0;
        this.f3940l = parcel.readInt() != 0;
        this.f3941m = parcel.readInt() != 0;
        this.f3942n = parcel.readBundle();
        this.f3943o = parcel.readInt() != 0;
        this.f3945q = parcel.readBundle();
        this.f3944p = parcel.readInt();
    }

    FragmentState(Fragment fragment) {
        this.f3933c = fragment.getClass().getName();
        this.f3934f = fragment.f3801j;
        this.f3935g = fragment.f3810s;
        this.f3936h = fragment.f3766B;
        this.f3937i = fragment.f3767C;
        this.f3938j = fragment.f3768D;
        this.f3939k = fragment.f3771G;
        this.f3940l = fragment.f3808q;
        this.f3941m = fragment.f3770F;
        this.f3942n = fragment.f3802k;
        this.f3943o = fragment.f3769E;
        this.f3944p = fragment.f3786V.ordinal();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* renamed from: f */
    Fragment m4845f(C0921k c0921k, ClassLoader classLoader) {
        Fragment mo4836a = c0921k.mo4836a(classLoader, this.f3933c);
        Bundle bundle = this.f3942n;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
        }
        mo4836a.m4663w1(this.f3942n);
        mo4836a.f3801j = this.f3934f;
        mo4836a.f3810s = this.f3935g;
        mo4836a.f3812u = true;
        mo4836a.f3766B = this.f3936h;
        mo4836a.f3767C = this.f3937i;
        mo4836a.f3768D = this.f3938j;
        mo4836a.f3771G = this.f3939k;
        mo4836a.f3808q = this.f3940l;
        mo4836a.f3770F = this.f3941m;
        mo4836a.f3769E = this.f3943o;
        mo4836a.f3786V = Lifecycle.State.values()[this.f3944p];
        Bundle bundle2 = this.f3945q;
        if (bundle2 == null) {
            bundle2 = new Bundle();
        }
        mo4836a.f3797f = bundle2;
        return mo4836a;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentState{");
        sb.append(this.f3933c);
        sb.append(" (");
        sb.append(this.f3934f);
        sb.append(")}:");
        if (this.f3935g) {
            sb.append(" fromLayout");
        }
        if (this.f3937i != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.f3937i));
        }
        String str = this.f3938j;
        if (str != null && !str.isEmpty()) {
            sb.append(" tag=");
            sb.append(this.f3938j);
        }
        if (this.f3939k) {
            sb.append(" retainInstance");
        }
        if (this.f3940l) {
            sb.append(" removing");
        }
        if (this.f3941m) {
            sb.append(" detached");
        }
        if (this.f3943o) {
            sb.append(" hidden");
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeString(this.f3933c);
        parcel.writeString(this.f3934f);
        parcel.writeInt(this.f3935g ? 1 : 0);
        parcel.writeInt(this.f3936h);
        parcel.writeInt(this.f3937i);
        parcel.writeString(this.f3938j);
        parcel.writeInt(this.f3939k ? 1 : 0);
        parcel.writeInt(this.f3940l ? 1 : 0);
        parcel.writeInt(this.f3941m ? 1 : 0);
        parcel.writeBundle(this.f3942n);
        parcel.writeInt(this.f3943o ? 1 : 0);
        parcel.writeBundle(this.f3945q);
        parcel.writeInt(this.f3944p);
    }
}
