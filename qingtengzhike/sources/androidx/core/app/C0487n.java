package androidx.core.app;

import android.os.Bundle;
import android.os.IBinder;

/* renamed from: androidx.core.app.n */
/* loaded from: classes.dex */
public final class C0487n {

    /* renamed from: androidx.core.app.n$a */
    static class a {
        /* renamed from: a */
        static IBinder m2859a(Bundle bundle, String str) {
            return bundle.getBinder(str);
        }

        /* renamed from: b */
        static void m2860b(Bundle bundle, String str, IBinder iBinder) {
            bundle.putBinder(str, iBinder);
        }
    }

    /* renamed from: a */
    public static IBinder m2857a(Bundle bundle, String str) {
        return a.m2859a(bundle, str);
    }

    /* renamed from: b */
    public static void m2858b(Bundle bundle, String str, IBinder iBinder) {
        a.m2860b(bundle, str, iBinder);
    }
}
