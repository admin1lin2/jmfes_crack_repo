package androidx.navigation;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.lifecycle.Lifecycle;
import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes.dex */
public final class NavBackStackEntryState implements Parcelable {

    /* renamed from: c */
    private final String f4533c;

    /* renamed from: f */
    private final int f4534f;

    /* renamed from: g */
    private final Bundle f4535g;

    /* renamed from: h */
    private final Bundle f4536h;

    /* renamed from: i */
    public static final C1041b f4532i = new C1041b(null);
    public static final Parcelable.Creator<NavBackStackEntryState> CREATOR = new C1040a();

    /* renamed from: androidx.navigation.NavBackStackEntryState$a */
    public static final class C1040a implements Parcelable.Creator<NavBackStackEntryState> {
        C1040a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public NavBackStackEntryState createFromParcel(Parcel inParcel) {
            C2706h.m14205f(inParcel, "inParcel");
            return new NavBackStackEntryState(inParcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public NavBackStackEntryState[] newArray(int i6) {
            return new NavBackStackEntryState[i6];
        }
    }

    /* renamed from: androidx.navigation.NavBackStackEntryState$b */
    public static final class C1041b {
        private C1041b() {
        }

        public /* synthetic */ C1041b(C2704f c2704f) {
            this();
        }
    }

    public NavBackStackEntryState(Parcel inParcel) {
        C2706h.m14205f(inParcel, "inParcel");
        String readString = inParcel.readString();
        C2706h.m14202c(readString);
        this.f4533c = readString;
        this.f4534f = inParcel.readInt();
        this.f4535g = inParcel.readBundle(NavBackStackEntryState.class.getClassLoader());
        Bundle readBundle = inParcel.readBundle(NavBackStackEntryState.class.getClassLoader());
        C2706h.m14202c(readBundle);
        this.f4536h = readBundle;
    }

    public NavBackStackEntryState(NavBackStackEntry entry) {
        C2706h.m14205f(entry, "entry");
        this.f4533c = entry.m5453j();
        this.f4534f = entry.m5452i().m5574j();
        this.f4535g = entry.m5451g();
        Bundle bundle = new Bundle();
        this.f4536h = bundle;
        entry.m5456o(bundle);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* renamed from: f */
    public final int m5463f() {
        return this.f4534f;
    }

    /* renamed from: m */
    public final String m5464m() {
        return this.f4533c;
    }

    /* renamed from: n */
    public final NavBackStackEntry m5465n(Context context, NavDestination destination, Lifecycle.State hostLifecycleState, C1060f c1060f) {
        C2706h.m14205f(context, "context");
        C2706h.m14205f(destination, "destination");
        C2706h.m14205f(hostLifecycleState, "hostLifecycleState");
        Bundle bundle = this.f4535g;
        if (bundle != null) {
            bundle.setClassLoader(context.getClassLoader());
        } else {
            bundle = null;
        }
        return NavBackStackEntry.f4517r.m5461a(context, destination, bundle, hostLifecycleState, c1060f, this.f4533c, this.f4536h);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        C2706h.m14205f(parcel, "parcel");
        parcel.writeString(this.f4533c);
        parcel.writeInt(this.f4534f);
        parcel.writeBundle(this.f4535g);
        parcel.writeBundle(this.f4536h);
    }
}
