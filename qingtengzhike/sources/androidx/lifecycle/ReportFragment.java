package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.app.FragmentManager;
import android.os.Build;
import android.os.Bundle;
import androidx.lifecycle.Lifecycle;

/* loaded from: classes.dex */
public class ReportFragment extends Fragment {

    /* renamed from: c */
    private InterfaceC0963a f4307c;

    /* renamed from: androidx.lifecycle.ReportFragment$a */
    interface InterfaceC0963a {
        /* renamed from: a */
        void mo5249a();

        /* renamed from: b */
        void mo5250b();

        /* renamed from: c */
        void mo5251c();
    }

    /* renamed from: androidx.lifecycle.ReportFragment$b */
    static class C0964b implements Application.ActivityLifecycleCallbacks {
        C0964b() {
        }

        static void registerIn(Activity activity) {
            activity.registerActivityLifecycleCallbacks(new C0964b());
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostCreated(Activity activity, Bundle bundle) {
            ReportFragment.m5241a(activity, Lifecycle.Event.ON_CREATE);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            ReportFragment.m5241a(activity, Lifecycle.Event.ON_RESUME);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            ReportFragment.m5241a(activity, Lifecycle.Event.ON_START);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreDestroyed(Activity activity) {
            ReportFragment.m5241a(activity, Lifecycle.Event.ON_DESTROY);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPrePaused(Activity activity) {
            ReportFragment.m5241a(activity, Lifecycle.Event.ON_PAUSE);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreStopped(Activity activity) {
            ReportFragment.m5241a(activity, Lifecycle.Event.ON_STOP);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    static void m5241a(Activity activity, Lifecycle.Event event) {
        if (activity instanceof InterfaceC0994p) {
            ((InterfaceC0994p) activity).mo200a().m5319h(event);
        } else if (activity instanceof InterfaceC0992n) {
            Lifecycle mo200a = ((InterfaceC0992n) activity).mo200a();
            if (mo200a instanceof C0993o) {
                ((C0993o) mo200a).m5319h(event);
            }
        }
    }

    /* renamed from: b */
    private void m5242b(Lifecycle.Event event) {
        if (Build.VERSION.SDK_INT < 29) {
            m5241a(getActivity(), event);
        }
    }

    /* renamed from: c */
    private void m5243c(InterfaceC0963a interfaceC0963a) {
        if (interfaceC0963a != null) {
            interfaceC0963a.mo5249a();
        }
    }

    /* renamed from: d */
    private void m5244d(InterfaceC0963a interfaceC0963a) {
        if (interfaceC0963a != null) {
            interfaceC0963a.mo5251c();
        }
    }

    /* renamed from: e */
    private void m5245e(InterfaceC0963a interfaceC0963a) {
        if (interfaceC0963a != null) {
            interfaceC0963a.mo5250b();
        }
    }

    /* renamed from: f */
    static ReportFragment m5246f(Activity activity) {
        return (ReportFragment) activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
    }

    /* renamed from: g */
    public static void m5247g(Activity activity) {
        if (Build.VERSION.SDK_INT >= 29) {
            C0964b.registerIn(activity);
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        if (fragmentManager.findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag") == null) {
            fragmentManager.beginTransaction().add(new ReportFragment(), "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag").commit();
            fragmentManager.executePendingTransactions();
        }
    }

    /* renamed from: h */
    void m5248h(InterfaceC0963a interfaceC0963a) {
        this.f4307c = interfaceC0963a;
    }

    @Override // android.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        m5243c(this.f4307c);
        m5242b(Lifecycle.Event.ON_CREATE);
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        m5242b(Lifecycle.Event.ON_DESTROY);
        this.f4307c = null;
    }

    @Override // android.app.Fragment
    public void onPause() {
        super.onPause();
        m5242b(Lifecycle.Event.ON_PAUSE);
    }

    @Override // android.app.Fragment
    public void onResume() {
        super.onResume();
        m5244d(this.f4307c);
        m5242b(Lifecycle.Event.ON_RESUME);
    }

    @Override // android.app.Fragment
    public void onStart() {
        super.onStart();
        m5245e(this.f4307c);
        m5242b(Lifecycle.Event.ON_START);
    }

    @Override // android.app.Fragment
    public void onStop() {
        super.onStop();
        m5242b(Lifecycle.Event.ON_STOP);
    }
}
