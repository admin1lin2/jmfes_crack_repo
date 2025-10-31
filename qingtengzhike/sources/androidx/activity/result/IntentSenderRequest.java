package androidx.activity.result;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes.dex */
public final class IntentSenderRequest implements Parcelable {
    public static final Parcelable.Creator<IntentSenderRequest> CREATOR = new C0093a();

    /* renamed from: c */
    private final IntentSender f225c;

    /* renamed from: f */
    private final Intent f226f;

    /* renamed from: g */
    private final int f227g;

    /* renamed from: h */
    private final int f228h;

    /* renamed from: androidx.activity.result.IntentSenderRequest$a */
    class C0093a implements Parcelable.Creator<IntentSenderRequest> {
        C0093a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public IntentSenderRequest createFromParcel(Parcel parcel) {
            return new IntentSenderRequest(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public IntentSenderRequest[] newArray(int i6) {
            return new IntentSenderRequest[i6];
        }
    }

    IntentSenderRequest(Parcel parcel) {
        this.f225c = (IntentSender) parcel.readParcelable(IntentSender.class.getClassLoader());
        this.f226f = (Intent) parcel.readParcelable(Intent.class.getClassLoader());
        this.f227g = parcel.readInt();
        this.f228h = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeParcelable(this.f225c, i6);
        parcel.writeParcelable(this.f226f, i6);
        parcel.writeInt(this.f227g);
        parcel.writeInt(this.f228h);
    }
}
