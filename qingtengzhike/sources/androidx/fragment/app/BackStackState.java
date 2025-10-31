package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes.dex */
class BackStackState implements Parcelable {
    public static final Parcelable.Creator<BackStackState> CREATOR = new C0867a();

    /* renamed from: c */
    final List<String> f3762c;

    /* renamed from: f */
    final List<BackStackRecordState> f3763f;

    /* renamed from: androidx.fragment.app.BackStackState$a */
    class C0867a implements Parcelable.Creator<BackStackState> {
        C0867a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public BackStackState createFromParcel(Parcel parcel) {
            return new BackStackState(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public BackStackState[] newArray(int i6) {
            return new BackStackState[i6];
        }
    }

    BackStackState(Parcel parcel) {
        this.f3762c = parcel.createStringArrayList();
        this.f3763f = parcel.createTypedArrayList(BackStackRecordState.CREATOR);
    }

    BackStackState(List<String> list, List<BackStackRecordState> list2) {
        this.f3762c = list;
        this.f3763f = list2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* renamed from: f */
    List<C0906a> m4541f(FragmentManager fragmentManager, Map<String, Fragment> map) {
        HashMap hashMap = new HashMap(this.f3762c.size());
        for (String str : this.f3762c) {
            Fragment fragment = map.get(str);
            if (fragment != null) {
                hashMap.put(fragment.f3801j, fragment);
            } else {
                FragmentState m5064B = fragmentManager.m4821u0().m5064B(str, null);
                if (m5064B != null) {
                    Fragment m4845f = m5064B.m4845f(fragmentManager.m4819t0(), fragmentManager.m4826w0().m4993n().getClassLoader());
                    hashMap.put(m4845f.f3801j, m4845f);
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        Iterator<BackStackRecordState> it = this.f3763f.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().m4538n(fragmentManager, hashMap));
        }
        return arrayList;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeStringList(this.f3762c);
        parcel.writeTypedList(this.f3763f);
    }
}
