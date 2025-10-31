package androidx.versionedparcelable;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseIntArray;
import java.lang.reflect.Method;
import p071k.C2607a;

/* renamed from: androidx.versionedparcelable.b */
/* loaded from: classes.dex */
class C1248b extends AbstractC1247a {

    /* renamed from: d */
    private final SparseIntArray f5722d;

    /* renamed from: e */
    private final Parcel f5723e;

    /* renamed from: f */
    private final int f5724f;

    /* renamed from: g */
    private final int f5725g;

    /* renamed from: h */
    private final String f5726h;

    /* renamed from: i */
    private int f5727i;

    /* renamed from: j */
    private int f5728j;

    /* renamed from: k */
    private int f5729k;

    C1248b(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new C2607a(), new C2607a(), new C2607a());
    }

    private C1248b(Parcel parcel, int i6, int i7, String str, C2607a<String, Method> c2607a, C2607a<String, Method> c2607a2, C2607a<String, Class> c2607a3) {
        super(c2607a, c2607a2, c2607a3);
        this.f5722d = new SparseIntArray();
        this.f5727i = -1;
        this.f5729k = -1;
        this.f5723e = parcel;
        this.f5724f = i6;
        this.f5725g = i7;
        this.f5728j = i6;
        this.f5726h = str;
    }

    @Override // androidx.versionedparcelable.AbstractC1247a
    /* renamed from: A */
    public void mo7110A(byte[] bArr) {
        if (bArr == null) {
            this.f5723e.writeInt(-1);
        } else {
            this.f5723e.writeInt(bArr.length);
            this.f5723e.writeByteArray(bArr);
        }
    }

    @Override // androidx.versionedparcelable.AbstractC1247a
    /* renamed from: C */
    protected void mo7112C(CharSequence charSequence) {
        TextUtils.writeToParcel(charSequence, this.f5723e, 0);
    }

    @Override // androidx.versionedparcelable.AbstractC1247a
    /* renamed from: E */
    public void mo7114E(int i6) {
        this.f5723e.writeInt(i6);
    }

    @Override // androidx.versionedparcelable.AbstractC1247a
    /* renamed from: G */
    public void mo7116G(Parcelable parcelable) {
        this.f5723e.writeParcelable(parcelable, 0);
    }

    @Override // androidx.versionedparcelable.AbstractC1247a
    /* renamed from: I */
    public void mo7118I(String str) {
        this.f5723e.writeString(str);
    }

    @Override // androidx.versionedparcelable.AbstractC1247a
    /* renamed from: a */
    public void mo7123a() {
        int i6 = this.f5727i;
        if (i6 >= 0) {
            int i7 = this.f5722d.get(i6);
            int dataPosition = this.f5723e.dataPosition();
            this.f5723e.setDataPosition(i7);
            this.f5723e.writeInt(dataPosition - i7);
            this.f5723e.setDataPosition(dataPosition);
        }
    }

    @Override // androidx.versionedparcelable.AbstractC1247a
    /* renamed from: b */
    protected AbstractC1247a mo7124b() {
        Parcel parcel = this.f5723e;
        int dataPosition = parcel.dataPosition();
        int i6 = this.f5728j;
        if (i6 == this.f5724f) {
            i6 = this.f5725g;
        }
        return new C1248b(parcel, dataPosition, i6, this.f5726h + "  ", this.f5719a, this.f5720b, this.f5721c);
    }

    @Override // androidx.versionedparcelable.AbstractC1247a
    /* renamed from: g */
    public boolean mo7126g() {
        return this.f5723e.readInt() != 0;
    }

    @Override // androidx.versionedparcelable.AbstractC1247a
    /* renamed from: i */
    public byte[] mo7128i() {
        int readInt = this.f5723e.readInt();
        if (readInt < 0) {
            return null;
        }
        byte[] bArr = new byte[readInt];
        this.f5723e.readByteArray(bArr);
        return bArr;
    }

    @Override // androidx.versionedparcelable.AbstractC1247a
    /* renamed from: k */
    protected CharSequence mo7130k() {
        return (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(this.f5723e);
    }

    @Override // androidx.versionedparcelable.AbstractC1247a
    /* renamed from: m */
    public boolean mo7132m(int i6) {
        while (this.f5728j < this.f5725g) {
            int i7 = this.f5729k;
            if (i7 == i6) {
                return true;
            }
            if (String.valueOf(i7).compareTo(String.valueOf(i6)) > 0) {
                return false;
            }
            this.f5723e.setDataPosition(this.f5728j);
            int readInt = this.f5723e.readInt();
            this.f5729k = this.f5723e.readInt();
            this.f5728j += readInt;
        }
        return this.f5729k == i6;
    }

    @Override // androidx.versionedparcelable.AbstractC1247a
    /* renamed from: o */
    public int mo7134o() {
        return this.f5723e.readInt();
    }

    @Override // androidx.versionedparcelable.AbstractC1247a
    /* renamed from: q */
    public <T extends Parcelable> T mo7136q() {
        return (T) this.f5723e.readParcelable(getClass().getClassLoader());
    }

    @Override // androidx.versionedparcelable.AbstractC1247a
    /* renamed from: s */
    public String mo7138s() {
        return this.f5723e.readString();
    }

    @Override // androidx.versionedparcelable.AbstractC1247a
    /* renamed from: w */
    public void mo7142w(int i6) {
        mo7123a();
        this.f5727i = i6;
        this.f5722d.put(i6, this.f5723e.dataPosition());
        mo7114E(0);
        mo7114E(i6);
    }

    @Override // androidx.versionedparcelable.AbstractC1247a
    /* renamed from: y */
    public void mo7144y(boolean z5) {
        this.f5723e.writeInt(z5 ? 1 : 0);
    }
}
