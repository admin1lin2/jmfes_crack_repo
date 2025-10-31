package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.fragment.app.FragmentManager;
import java.util.ArrayList;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes.dex */
final class FragmentManagerState implements Parcelable {
    public static final Parcelable.Creator<FragmentManagerState> CREATOR = new C0897a();

    /* renamed from: c */
    ArrayList<String> f3925c;

    /* renamed from: f */
    ArrayList<String> f3926f;

    /* renamed from: g */
    BackStackRecordState[] f3927g;

    /* renamed from: h */
    int f3928h;

    /* renamed from: i */
    String f3929i;

    /* renamed from: j */
    ArrayList<String> f3930j;

    /* renamed from: k */
    ArrayList<BackStackState> f3931k;

    /* renamed from: l */
    ArrayList<FragmentManager.LaunchedFragmentInfo> f3932l;

    /* renamed from: androidx.fragment.app.FragmentManagerState$a */
    class C0897a implements Parcelable.Creator<FragmentManagerState> {
        C0897a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public FragmentManagerState createFromParcel(Parcel parcel) {
            return new FragmentManagerState(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public FragmentManagerState[] newArray(int i6) {
            return new FragmentManagerState[i6];
        }
    }

    public FragmentManagerState() {
        this.f3929i = null;
        this.f3930j = new ArrayList<>();
        this.f3931k = new ArrayList<>();
    }

    public FragmentManagerState(Parcel parcel) {
        this.f3929i = null;
        this.f3930j = new ArrayList<>();
        this.f3931k = new ArrayList<>();
        this.f3925c = parcel.createStringArrayList();
        this.f3926f = parcel.createStringArrayList();
        this.f3927g = (BackStackRecordState[]) parcel.createTypedArray(BackStackRecordState.CREATOR);
        this.f3928h = parcel.readInt();
        this.f3929i = parcel.readString();
        this.f3930j = parcel.createStringArrayList();
        this.f3931k = parcel.createTypedArrayList(BackStackState.CREATOR);
        this.f3932l = parcel.createTypedArrayList(FragmentManager.LaunchedFragmentInfo.CREATOR);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeStringList(this.f3925c);
        parcel.writeStringList(this.f3926f);
        parcel.writeTypedArray(this.f3927g, i6);
        parcel.writeInt(this.f3928h);
        parcel.writeString(this.f3929i);
        parcel.writeStringList(this.f3930j);
        parcel.writeTypedList(this.f3931k);
        parcel.writeTypedList(this.f3932l);
    }
}
