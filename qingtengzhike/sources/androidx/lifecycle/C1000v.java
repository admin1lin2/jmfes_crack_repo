package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ReportFragment;

/* renamed from: androidx.lifecycle.v */
/* loaded from: classes.dex */
public class C1000v implements InterfaceC0992n {

    /* renamed from: m */
    private static final C1000v f4371m = new C1000v();

    /* renamed from: i */
    private Handler f4376i;

    /* renamed from: c */
    private int f4372c = 0;

    /* renamed from: f */
    private int f4373f = 0;

    /* renamed from: g */
    private boolean f4374g = true;

    /* renamed from: h */
    private boolean f4375h = true;

    /* renamed from: j */
    private final C0993o f4377j = new C0993o(this);

    /* renamed from: k */
    private Runnable f4378k = new a();

    /* renamed from: l */
    ReportFragment.InterfaceC0963a f4379l = new b();

    /* renamed from: androidx.lifecycle.v$a */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C1000v.this.m5337i();
            C1000v.this.m5338j();
        }
    }

    /* renamed from: androidx.lifecycle.v$b */
    class b implements ReportFragment.InterfaceC0963a {
        b() {
        }

        @Override // androidx.lifecycle.ReportFragment.InterfaceC0963a
        /* renamed from: a */
        public void mo5249a() {
        }

        @Override // androidx.lifecycle.ReportFragment.InterfaceC0963a
        /* renamed from: b */
        public void mo5250b() {
            C1000v.this.m5334f();
        }

        @Override // androidx.lifecycle.ReportFragment.InterfaceC0963a
        /* renamed from: c */
        public void mo5251c() {
            C1000v.this.m5333e();
        }
    }

    /* renamed from: androidx.lifecycle.v$c */
    class c extends C0979f {

        /* renamed from: androidx.lifecycle.v$c$a */
        class a extends C0979f {
            a() {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPostResumed(Activity activity) {
                C1000v.this.m5333e();
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPostStarted(Activity activity) {
                C1000v.this.m5334f();
            }
        }

        c() {
        }

        @Override // androidx.lifecycle.C0979f, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            if (Build.VERSION.SDK_INT < 29) {
                ReportFragment.m5246f(activity).m5248h(C1000v.this.f4379l);
            }
        }

        @Override // androidx.lifecycle.C0979f, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            C1000v.this.m5332b();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreCreated(Activity activity, Bundle bundle) {
            activity.registerActivityLifecycleCallbacks(new a());
        }

        @Override // androidx.lifecycle.C0979f, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            C1000v.this.m5335g();
        }
    }

    private C1000v() {
    }

    /* renamed from: k */
    public static InterfaceC0992n m5330k() {
        return f4371m;
    }

    /* renamed from: l */
    static void m5331l(Context context) {
        f4371m.m5336h(context);
    }

    @Override // androidx.lifecycle.InterfaceC0992n
    /* renamed from: a */
    public Lifecycle mo200a() {
        return this.f4377j;
    }

    /* renamed from: b */
    void m5332b() {
        int i6 = this.f4373f - 1;
        this.f4373f = i6;
        if (i6 == 0) {
            this.f4376i.postDelayed(this.f4378k, 700L);
        }
    }

    /* renamed from: e */
    void m5333e() {
        int i6 = this.f4373f + 1;
        this.f4373f = i6;
        if (i6 == 1) {
            if (!this.f4374g) {
                this.f4376i.removeCallbacks(this.f4378k);
            } else {
                this.f4377j.m5319h(Lifecycle.Event.ON_RESUME);
                this.f4374g = false;
            }
        }
    }

    /* renamed from: f */
    void m5334f() {
        int i6 = this.f4372c + 1;
        this.f4372c = i6;
        if (i6 == 1 && this.f4375h) {
            this.f4377j.m5319h(Lifecycle.Event.ON_START);
            this.f4375h = false;
        }
    }

    /* renamed from: g */
    void m5335g() {
        this.f4372c--;
        m5338j();
    }

    /* renamed from: h */
    void m5336h(Context context) {
        this.f4376i = new Handler();
        this.f4377j.m5319h(Lifecycle.Event.ON_CREATE);
        ((Application) context.getApplicationContext()).registerActivityLifecycleCallbacks(new c());
    }

    /* renamed from: i */
    void m5337i() {
        if (this.f4373f == 0) {
            this.f4374g = true;
            this.f4377j.m5319h(Lifecycle.Event.ON_PAUSE);
        }
    }

    /* renamed from: j */
    void m5338j() {
        if (this.f4372c == 0 && this.f4374g) {
            this.f4377j.m5319h(Lifecycle.Event.ON_STOP);
            this.f4375h = true;
        }
    }
}
