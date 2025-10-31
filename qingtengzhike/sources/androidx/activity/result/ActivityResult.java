package androidx.activity.result;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes.dex */
public final class ActivityResult implements Parcelable {
    public static final Parcelable.Creator<ActivityResult> CREATOR = new C0092a();

    /* renamed from: c */
    private final int f219c;

    /* renamed from: f */
    private final Intent f220f;

    /* renamed from: androidx.activity.result.ActivityResult$a */
    class C0092a implements Parcelable.Creator<ActivityResult> {
        C0092a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ActivityResult createFromParcel(Parcel parcel) {
            return new ActivityResult(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ActivityResult[] newArray(int i6) {
            return new ActivityResult[i6];
        }
    }

    public ActivityResult(int i6, Intent intent) {
        this.f219c = i6;
        this.f220f = intent;
    }

    ActivityResult(Parcel parcel) {
        this.f219c = parcel.readInt();
        this.f220f = parcel.readInt() == 0 ? null : (Intent) Intent.CREATOR.createFromParcel(parcel);
    }

    /* renamed from: n */
    public static String m235n(int i6) {
        return i6 != -1 ? i6 != 0 ? String.valueOf(i6) : "RESULT_CANCELED" : "RESULT_OK";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* renamed from: f */
    public Intent m236f() {
        return this.f220f;
    }

    /* renamed from: m */
    public int m237m() {
        return this.f219c;
    }

    public String toString() {
        return "ActivityResult{resultCode=" + m235n(this.f219c) + ", data=" + this.f220f + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeInt(this.f219c);
        parcel.writeInt(this.f220f == null ? 0 : 1);
        Intent intent = this.f220f;
        if (intent != null) {
            intent.writeToParcel(parcel, i6);
        }
    }
}
