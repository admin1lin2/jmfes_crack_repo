package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: androidx.lifecycle.k */
/* loaded from: classes.dex */
class C0989k {

    /* renamed from: a */
    private static AtomicBoolean f4357a = new AtomicBoolean(false);

    /* renamed from: androidx.lifecycle.k$a */
    static class a extends C0979f {
        a() {
        }

        @Override // androidx.lifecycle.C0979f, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            ReportFragment.m5247g(activity);
        }

        @Override // androidx.lifecycle.C0979f, android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // androidx.lifecycle.C0979f, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }
    }

    /* renamed from: a */
    static void m5308a(Context context) {
        if (f4357a.getAndSet(true)) {
            return;
        }
        ((Application) context.getApplicationContext()).registerActivityLifecycleCallbacks(new a());
    }
}
