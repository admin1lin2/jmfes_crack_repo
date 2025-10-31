package androidx.core.os;

import android.os.Bundle;
import android.os.IBinder;
import kotlin.jvm.internal.C2706h;

/* renamed from: androidx.core.os.b */
/* loaded from: classes.dex */
final class C0583b {

    /* renamed from: a */
    public static final C0583b f3231a = new C0583b();

    private C0583b() {
    }

    /* renamed from: a */
    public static final void m3235a(Bundle bundle, String key, IBinder iBinder) {
        C2706h.m14205f(bundle, "bundle");
        C2706h.m14205f(key, "key");
        bundle.putBinder(key, iBinder);
    }
}
