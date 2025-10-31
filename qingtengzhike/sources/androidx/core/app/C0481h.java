package androidx.core.app;

import android.app.Activity;
import android.app.Application;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.util.Log;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;

/* renamed from: androidx.core.app.h */
/* loaded from: classes.dex */
final class C0481h {

    /* renamed from: a */
    protected static final Class<?> f3078a;

    /* renamed from: b */
    protected static final Field f3079b;

    /* renamed from: c */
    protected static final Field f3080c;

    /* renamed from: d */
    protected static final Method f3081d;

    /* renamed from: e */
    protected static final Method f3082e;

    /* renamed from: f */
    protected static final Method f3083f;

    /* renamed from: g */
    private static final Handler f3084g = new Handler(Looper.getMainLooper());

    /* renamed from: androidx.core.app.h$a */
    class a implements Runnable {

        /* renamed from: c */
        final /* synthetic */ d f3085c;

        /* renamed from: f */
        final /* synthetic */ Object f3086f;

        a(d dVar, Object obj) {
            this.f3085c = dVar;
            this.f3086f = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f3085c.f3091a = this.f3086f;
        }
    }

    /* renamed from: androidx.core.app.h$b */
    class b implements Runnable {

        /* renamed from: c */
        final /* synthetic */ Application f3087c;

        /* renamed from: f */
        final /* synthetic */ d f3088f;

        b(Application application, d dVar) {
            this.f3087c = application;
            this.f3088f = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f3087c.unregisterActivityLifecycleCallbacks(this.f3088f);
        }
    }

    /* renamed from: androidx.core.app.h$c */
    class c implements Runnable {

        /* renamed from: c */
        final /* synthetic */ Object f3089c;

        /* renamed from: f */
        final /* synthetic */ Object f3090f;

        c(Object obj, Object obj2) {
            this.f3089c = obj;
            this.f3090f = obj2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Method method = C0481h.f3081d;
                if (method != null) {
                    method.invoke(this.f3089c, this.f3090f, Boolean.FALSE, "AppCompat recreation");
                } else {
                    C0481h.f3082e.invoke(this.f3089c, this.f3090f, Boolean.FALSE);
                }
            } catch (RuntimeException e6) {
                if (e6.getClass() == RuntimeException.class && e6.getMessage() != null && e6.getMessage().startsWith("Unable to stop")) {
                    throw e6;
                }
            } catch (Throwable th) {
                Log.e("ActivityRecreator", "Exception while invoking performStopActivity", th);
            }
        }
    }

    /* renamed from: androidx.core.app.h$d */
    private static final class d implements Application.ActivityLifecycleCallbacks {

        /* renamed from: a */
        Object f3091a;

        /* renamed from: b */
        private Activity f3092b;

        /* renamed from: c */
        private final int f3093c;

        /* renamed from: d */
        private boolean f3094d = false;

        /* renamed from: e */
        private boolean f3095e = false;

        /* renamed from: f */
        private boolean f3096f = false;

        d(Activity activity) {
            this.f3092b = activity;
            this.f3093c = activity.hashCode();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            if (this.f3092b == activity) {
                this.f3092b = null;
                this.f3095e = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            if (!this.f3095e || this.f3096f || this.f3094d || !C0481h.m2841h(this.f3091a, this.f3093c, activity)) {
                return;
            }
            this.f3096f = true;
            this.f3091a = null;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            if (this.f3092b == activity) {
                this.f3094d = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }
    }

    static {
        Class<?> m2834a = m2834a();
        f3078a = m2834a;
        f3079b = m2835b();
        f3080c = m2839f();
        f3081d = m2837d(m2834a);
        f3082e = m2836c(m2834a);
        f3083f = m2838e(m2834a);
    }

    /* renamed from: a */
    private static Class<?> m2834a() {
        try {
            return Class.forName("android.app.ActivityThread");
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: b */
    private static Field m2835b() {
        try {
            Field declaredField = Activity.class.getDeclaredField("mMainThread");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: c */
    private static Method m2836c(Class<?> cls) {
        if (cls == null) {
            return null;
        }
        try {
            Method declaredMethod = cls.getDeclaredMethod("performStopActivity", IBinder.class, Boolean.TYPE);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: d */
    private static Method m2837d(Class<?> cls) {
        if (cls == null) {
            return null;
        }
        try {
            Method declaredMethod = cls.getDeclaredMethod("performStopActivity", IBinder.class, Boolean.TYPE, String.class);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: e */
    private static Method m2838e(Class<?> cls) {
        if (m2840g() && cls != null) {
            try {
                Class<?> cls2 = Boolean.TYPE;
                Method declaredMethod = cls.getDeclaredMethod("requestRelaunchActivity", IBinder.class, List.class, List.class, Integer.TYPE, cls2, Configuration.class, Configuration.class, cls2, cls2);
                declaredMethod.setAccessible(true);
                return declaredMethod;
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    /* renamed from: f */
    private static Field m2839f() {
        try {
            Field declaredField = Activity.class.getDeclaredField("mToken");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: g */
    private static boolean m2840g() {
        int i6 = Build.VERSION.SDK_INT;
        return i6 == 26 || i6 == 27;
    }

    /* renamed from: h */
    protected static boolean m2841h(Object obj, int i6, Activity activity) {
        try {
            Object obj2 = f3080c.get(activity);
            if (obj2 == obj && activity.hashCode() == i6) {
                f3084g.postAtFrontOfQueue(new c(f3079b.get(activity), obj2));
                return true;
            }
            return false;
        } catch (Throwable th) {
            Log.e("ActivityRecreator", "Exception while fetching field values", th);
            return false;
        }
    }

    /* renamed from: i */
    static boolean m2842i(Activity activity) {
        Object obj;
        if (Build.VERSION.SDK_INT >= 28) {
            activity.recreate();
            return true;
        }
        if (m2840g() && f3083f == null) {
            return false;
        }
        if (f3082e == null && f3081d == null) {
            return false;
        }
        try {
            Object obj2 = f3080c.get(activity);
            if (obj2 == null || (obj = f3079b.get(activity)) == null) {
                return false;
            }
            Application application = activity.getApplication();
            d dVar = new d(activity);
            application.registerActivityLifecycleCallbacks(dVar);
            Handler handler = f3084g;
            handler.post(new a(dVar, obj2));
            try {
                if (m2840g()) {
                    Method method = f3083f;
                    Boolean bool = Boolean.FALSE;
                    method.invoke(obj, obj2, null, null, 0, bool, null, null, bool, bool);
                } else {
                    activity.recreate();
                }
                handler.post(new b(application, dVar));
                return true;
            } catch (Throwable th) {
                f3084g.post(new b(application, dVar));
                throw th;
            }
        } catch (Throwable unused) {
            return false;
        }
    }
}
