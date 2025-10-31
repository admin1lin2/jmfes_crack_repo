package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.fragment.app.AbstractC0937y;
import androidx.lifecycle.Lifecycle;
import java.util.ArrayList;
import java.util.Map;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes.dex */
final class BackStackRecordState implements Parcelable {
    public static final Parcelable.Creator<BackStackRecordState> CREATOR = new C0866a();

    /* renamed from: c */
    final int[] f3748c;

    /* renamed from: f */
    final ArrayList<String> f3749f;

    /* renamed from: g */
    final int[] f3750g;

    /* renamed from: h */
    final int[] f3751h;

    /* renamed from: i */
    final int f3752i;

    /* renamed from: j */
    final String f3753j;

    /* renamed from: k */
    final int f3754k;

    /* renamed from: l */
    final int f3755l;

    /* renamed from: m */
    final CharSequence f3756m;

    /* renamed from: n */
    final int f3757n;

    /* renamed from: o */
    final CharSequence f3758o;

    /* renamed from: p */
    final ArrayList<String> f3759p;

    /* renamed from: q */
    final ArrayList<String> f3760q;

    /* renamed from: r */
    final boolean f3761r;

    /* renamed from: androidx.fragment.app.BackStackRecordState$a */
    class C0866a implements Parcelable.Creator<BackStackRecordState> {
        C0866a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public BackStackRecordState createFromParcel(Parcel parcel) {
            return new BackStackRecordState(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public BackStackRecordState[] newArray(int i6) {
            return new BackStackRecordState[i6];
        }
    }

    BackStackRecordState(Parcel parcel) {
        this.f3748c = parcel.createIntArray();
        this.f3749f = parcel.createStringArrayList();
        this.f3750g = parcel.createIntArray();
        this.f3751h = parcel.createIntArray();
        this.f3752i = parcel.readInt();
        this.f3753j = parcel.readString();
        this.f3754k = parcel.readInt();
        this.f3755l = parcel.readInt();
        this.f3756m = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f3757n = parcel.readInt();
        this.f3758o = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f3759p = parcel.createStringArrayList();
        this.f3760q = parcel.createStringArrayList();
        this.f3761r = parcel.readInt() != 0;
    }

    BackStackRecordState(C0906a c0906a) {
        int size = c0906a.f4140c.size();
        this.f3748c = new int[size * 6];
        if (!c0906a.f4146i) {
            throw new IllegalStateException("Not on back stack");
        }
        this.f3749f = new ArrayList<>(size);
        this.f3750g = new int[size];
        this.f3751h = new int[size];
        int i6 = 0;
        int i7 = 0;
        while (i6 < size) {
            AbstractC0937y.a aVar = c0906a.f4140c.get(i6);
            int i8 = i7 + 1;
            this.f3748c[i7] = aVar.f4157a;
            ArrayList<String> arrayList = this.f3749f;
            Fragment fragment = aVar.f4158b;
            arrayList.add(fragment != null ? fragment.f3801j : null);
            int[] iArr = this.f3748c;
            int i9 = i8 + 1;
            iArr[i8] = aVar.f4159c ? 1 : 0;
            int i10 = i9 + 1;
            iArr[i9] = aVar.f4160d;
            int i11 = i10 + 1;
            iArr[i10] = aVar.f4161e;
            int i12 = i11 + 1;
            iArr[i11] = aVar.f4162f;
            iArr[i12] = aVar.f4163g;
            this.f3750g[i6] = aVar.f4164h.ordinal();
            this.f3751h[i6] = aVar.f4165i.ordinal();
            i6++;
            i7 = i12 + 1;
        }
        this.f3752i = c0906a.f4145h;
        this.f3753j = c0906a.f4148k;
        this.f3754k = c0906a.f3983v;
        this.f3755l = c0906a.f4149l;
        this.f3756m = c0906a.f4150m;
        this.f3757n = c0906a.f4151n;
        this.f3758o = c0906a.f4152o;
        this.f3759p = c0906a.f4153p;
        this.f3760q = c0906a.f4154q;
        this.f3761r = c0906a.f4155r;
    }

    /* renamed from: f */
    private void m4536f(C0906a c0906a) {
        int i6 = 0;
        int i7 = 0;
        while (true) {
            boolean z5 = true;
            if (i6 >= this.f3748c.length) {
                c0906a.f4145h = this.f3752i;
                c0906a.f4148k = this.f3753j;
                c0906a.f4146i = true;
                c0906a.f4149l = this.f3755l;
                c0906a.f4150m = this.f3756m;
                c0906a.f4151n = this.f3757n;
                c0906a.f4152o = this.f3758o;
                c0906a.f4153p = this.f3759p;
                c0906a.f4154q = this.f3760q;
                c0906a.f4155r = this.f3761r;
                return;
            }
            AbstractC0937y.a aVar = new AbstractC0937y.a();
            int i8 = i6 + 1;
            aVar.f4157a = this.f3748c[i6];
            if (FragmentManager.m4705J0(2)) {
                Log.v("FragmentManager", "Instantiate " + c0906a + " op #" + i7 + " base fragment #" + this.f3748c[i8]);
            }
            aVar.f4164h = Lifecycle.State.values()[this.f3750g[i7]];
            aVar.f4165i = Lifecycle.State.values()[this.f3751h[i7]];
            int[] iArr = this.f3748c;
            int i9 = i8 + 1;
            if (iArr[i8] == 0) {
                z5 = false;
            }
            aVar.f4159c = z5;
            int i10 = i9 + 1;
            int i11 = iArr[i9];
            aVar.f4160d = i11;
            int i12 = i10 + 1;
            int i13 = iArr[i10];
            aVar.f4161e = i13;
            int i14 = i12 + 1;
            int i15 = iArr[i12];
            aVar.f4162f = i15;
            int i16 = iArr[i14];
            aVar.f4163g = i16;
            c0906a.f4141d = i11;
            c0906a.f4142e = i13;
            c0906a.f4143f = i15;
            c0906a.f4144g = i16;
            c0906a.m5094e(aVar);
            i7++;
            i6 = i14 + 1;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* renamed from: m */
    public C0906a m4537m(FragmentManager fragmentManager) {
        C0906a c0906a = new C0906a(fragmentManager);
        m4536f(c0906a);
        c0906a.f3983v = this.f3754k;
        for (int i6 = 0; i6 < this.f3749f.size(); i6++) {
            String str = this.f3749f.get(i6);
            if (str != null) {
                c0906a.f4140c.get(i6).f4158b = fragmentManager.m4793f0(str);
            }
        }
        c0906a.m4899v(1);
        return c0906a;
    }

    /* renamed from: n */
    public C0906a m4538n(FragmentManager fragmentManager, Map<String, Fragment> map) {
        C0906a c0906a = new C0906a(fragmentManager);
        m4536f(c0906a);
        for (int i6 = 0; i6 < this.f3749f.size(); i6++) {
            String str = this.f3749f.get(i6);
            if (str != null) {
                Fragment fragment = map.get(str);
                if (fragment == null) {
                    throw new IllegalStateException("Restoring FragmentTransaction " + this.f3753j + " failed due to missing saved state for Fragment (" + str + ")");
                }
                c0906a.f4140c.get(i6).f4158b = fragment;
            }
        }
        return c0906a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeIntArray(this.f3748c);
        parcel.writeStringList(this.f3749f);
        parcel.writeIntArray(this.f3750g);
        parcel.writeIntArray(this.f3751h);
        parcel.writeInt(this.f3752i);
        parcel.writeString(this.f3753j);
        parcel.writeInt(this.f3754k);
        parcel.writeInt(this.f3755l);
        TextUtils.writeToParcel(this.f3756m, parcel, 0);
        parcel.writeInt(this.f3757n);
        TextUtils.writeToParcel(this.f3758o, parcel, 0);
        parcel.writeStringList(this.f3759p);
        parcel.writeStringList(this.f3760q);
        parcel.writeInt(this.f3761r ? 1 : 0);
    }
}
