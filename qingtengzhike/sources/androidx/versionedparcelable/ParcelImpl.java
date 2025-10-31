package androidx.versionedparcelable;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import p138u0.InterfaceC3372a;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes.dex */
public class ParcelImpl implements Parcelable {
    public static final Parcelable.Creator<ParcelImpl> CREATOR = new C1246a();

    /* renamed from: c */
    private final InterfaceC3372a f5718c;

    /* renamed from: androidx.versionedparcelable.ParcelImpl$a */
    static class C1246a implements Parcelable.Creator<ParcelImpl> {
        C1246a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ParcelImpl createFromParcel(Parcel parcel) {
            return new ParcelImpl(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ParcelImpl[] newArray(int i6) {
            return new ParcelImpl[i6];
        }
    }

    protected ParcelImpl(Parcel parcel) {
        this.f5718c = new C1248b(parcel).m7140u();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        new C1248b(parcel).m7121L(this.f5718c);
    }
}
