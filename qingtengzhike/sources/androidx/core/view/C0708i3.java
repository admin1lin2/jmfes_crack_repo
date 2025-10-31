package androidx.core.view;

import android.annotation.SuppressLint;
import android.graphics.Insets;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.DisplayCutout;
import android.view.View;
import android.view.WindowInsets;
import androidx.core.graphics.C0529c;
import androidx.core.util.C0617c;
import androidx.core.util.C0622h;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;

/* renamed from: androidx.core.view.i3 */
/* loaded from: classes.dex */
public class C0708i3 {

    /* renamed from: b */
    public static final C0708i3 f3454b;

    /* renamed from: a */
    private final l f3455a;

    @SuppressLint({"SoonBlockedPrivateApi"})
    /* renamed from: androidx.core.view.i3$a */
    static class a {

        /* renamed from: a */
        private static Field f3456a;

        /* renamed from: b */
        private static Field f3457b;

        /* renamed from: c */
        private static Field f3458c;

        /* renamed from: d */
        private static boolean f3459d;

        static {
            try {
                Field declaredField = View.class.getDeclaredField("mAttachInfo");
                f3456a = declaredField;
                declaredField.setAccessible(true);
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                Field declaredField2 = cls.getDeclaredField("mStableInsets");
                f3457b = declaredField2;
                declaredField2.setAccessible(true);
                Field declaredField3 = cls.getDeclaredField("mContentInsets");
                f3458c = declaredField3;
                declaredField3.setAccessible(true);
                f3459d = true;
            } catch (ReflectiveOperationException e6) {
                Log.w("WindowInsetsCompat", "Failed to get visible insets from AttachInfo " + e6.getMessage(), e6);
            }
        }

        /* renamed from: a */
        public static C0708i3 m3905a(View view) {
            if (f3459d && view.isAttachedToWindow()) {
                try {
                    Object obj = f3456a.get(view.getRootView());
                    if (obj != null) {
                        Rect rect = (Rect) f3457b.get(obj);
                        Rect rect2 = (Rect) f3458c.get(obj);
                        if (rect != null && rect2 != null) {
                            C0708i3 m3906a = new b().m3907b(C0529c.m3065c(rect)).m3908c(C0529c.m3065c(rect2)).m3906a();
                            m3906a.m3902t(m3906a);
                            m3906a.m3887d(view.getRootView());
                            return m3906a;
                        }
                    }
                } catch (IllegalAccessException e6) {
                    Log.w("WindowInsetsCompat", "Failed to get insets from AttachInfo. " + e6.getMessage(), e6);
                }
            }
            return null;
        }
    }

    /* renamed from: androidx.core.view.i3$b */
    public static final class b {

        /* renamed from: a */
        private final f f3460a;

        public b() {
            int i6 = Build.VERSION.SDK_INT;
            this.f3460a = i6 >= 30 ? new e() : i6 >= 29 ? new d() : new c();
        }

        public b(C0708i3 c0708i3) {
            int i6 = Build.VERSION.SDK_INT;
            this.f3460a = i6 >= 30 ? new e(c0708i3) : i6 >= 29 ? new d(c0708i3) : new c(c0708i3);
        }

        /* renamed from: a */
        public C0708i3 m3906a() {
            return this.f3460a.mo3910b();
        }

        @Deprecated
        /* renamed from: b */
        public b m3907b(C0529c c0529c) {
            this.f3460a.mo3911d(c0529c);
            return this;
        }

        @Deprecated
        /* renamed from: c */
        public b m3908c(C0529c c0529c) {
            this.f3460a.mo3912f(c0529c);
            return this;
        }
    }

    /* renamed from: androidx.core.view.i3$c */
    private static class c extends f {

        /* renamed from: e */
        private static Field f3461e = null;

        /* renamed from: f */
        private static boolean f3462f = false;

        /* renamed from: g */
        private static Constructor<WindowInsets> f3463g = null;

        /* renamed from: h */
        private static boolean f3464h = false;

        /* renamed from: c */
        private WindowInsets f3465c;

        /* renamed from: d */
        private C0529c f3466d;

        c() {
            this.f3465c = m3909h();
        }

        c(C0708i3 c0708i3) {
            super(c0708i3);
            this.f3465c = c0708i3.m3904v();
        }

        /* renamed from: h */
        private static WindowInsets m3909h() {
            if (!f3462f) {
                try {
                    f3461e = WindowInsets.class.getDeclaredField("CONSUMED");
                } catch (ReflectiveOperationException e6) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets.CONSUMED field", e6);
                }
                f3462f = true;
            }
            Field field = f3461e;
            if (field != null) {
                try {
                    WindowInsets windowInsets = (WindowInsets) field.get(null);
                    if (windowInsets != null) {
                        return new WindowInsets(windowInsets);
                    }
                } catch (ReflectiveOperationException e7) {
                    Log.i("WindowInsetsCompat", "Could not get value from WindowInsets.CONSUMED field", e7);
                }
            }
            if (!f3464h) {
                try {
                    f3463g = WindowInsets.class.getConstructor(Rect.class);
                } catch (ReflectiveOperationException e8) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets(Rect) constructor", e8);
                }
                f3464h = true;
            }
            Constructor<WindowInsets> constructor = f3463g;
            if (constructor != null) {
                try {
                    return constructor.newInstance(new Rect());
                } catch (ReflectiveOperationException e9) {
                    Log.i("WindowInsetsCompat", "Could not invoke WindowInsets(Rect) constructor", e9);
                }
            }
            return null;
        }

        @Override // androidx.core.view.C0708i3.f
        /* renamed from: b */
        C0708i3 mo3910b() {
            m3916a();
            C0708i3 m3882w = C0708i3.m3882w(this.f3465c);
            m3882w.m3900r(this.f3469b);
            m3882w.m3903u(this.f3466d);
            return m3882w;
        }

        @Override // androidx.core.view.C0708i3.f
        /* renamed from: d */
        void mo3911d(C0529c c0529c) {
            this.f3466d = c0529c;
        }

        @Override // androidx.core.view.C0708i3.f
        /* renamed from: f */
        void mo3912f(C0529c c0529c) {
            WindowInsets windowInsets = this.f3465c;
            if (windowInsets != null) {
                this.f3465c = windowInsets.replaceSystemWindowInsets(c0529c.f3174a, c0529c.f3175b, c0529c.f3176c, c0529c.f3177d);
            }
        }
    }

    /* renamed from: androidx.core.view.i3$d */
    private static class d extends f {

        /* renamed from: c */
        final WindowInsets.Builder f3467c;

        d() {
            this.f3467c = new WindowInsets.Builder();
        }

        d(C0708i3 c0708i3) {
            super(c0708i3);
            WindowInsets m3904v = c0708i3.m3904v();
            this.f3467c = m3904v != null ? new WindowInsets.Builder(m3904v) : new WindowInsets.Builder();
        }

        @Override // androidx.core.view.C0708i3.f
        /* renamed from: b */
        C0708i3 mo3910b() {
            WindowInsets build;
            m3916a();
            build = this.f3467c.build();
            C0708i3 m3882w = C0708i3.m3882w(build);
            m3882w.m3900r(this.f3469b);
            return m3882w;
        }

        @Override // androidx.core.view.C0708i3.f
        /* renamed from: c */
        void mo3913c(C0529c c0529c) {
            this.f3467c.setMandatorySystemGestureInsets(c0529c.m3067e());
        }

        @Override // androidx.core.view.C0708i3.f
        /* renamed from: d */
        void mo3911d(C0529c c0529c) {
            this.f3467c.setStableInsets(c0529c.m3067e());
        }

        @Override // androidx.core.view.C0708i3.f
        /* renamed from: e */
        void mo3914e(C0529c c0529c) {
            this.f3467c.setSystemGestureInsets(c0529c.m3067e());
        }

        @Override // androidx.core.view.C0708i3.f
        /* renamed from: f */
        void mo3912f(C0529c c0529c) {
            this.f3467c.setSystemWindowInsets(c0529c.m3067e());
        }

        @Override // androidx.core.view.C0708i3.f
        /* renamed from: g */
        void mo3915g(C0529c c0529c) {
            this.f3467c.setTappableElementInsets(c0529c.m3067e());
        }
    }

    /* renamed from: androidx.core.view.i3$e */
    private static class e extends d {
        e() {
        }

        e(C0708i3 c0708i3) {
            super(c0708i3);
        }
    }

    /* renamed from: androidx.core.view.i3$f */
    private static class f {

        /* renamed from: a */
        private final C0708i3 f3468a;

        /* renamed from: b */
        C0529c[] f3469b;

        f() {
            this(new C0708i3((C0708i3) null));
        }

        f(C0708i3 c0708i3) {
            this.f3468a = c0708i3;
        }

        /* renamed from: a */
        protected final void m3916a() {
            C0529c[] c0529cArr = this.f3469b;
            if (c0529cArr != null) {
                C0529c c0529c = c0529cArr[m.m3942b(1)];
                C0529c c0529c2 = this.f3469b[m.m3942b(2)];
                if (c0529c2 == null) {
                    c0529c2 = this.f3468a.m3889f(2);
                }
                if (c0529c == null) {
                    c0529c = this.f3468a.m3889f(1);
                }
                mo3912f(C0529c.m3063a(c0529c, c0529c2));
                C0529c c0529c3 = this.f3469b[m.m3942b(16)];
                if (c0529c3 != null) {
                    mo3914e(c0529c3);
                }
                C0529c c0529c4 = this.f3469b[m.m3942b(32)];
                if (c0529c4 != null) {
                    mo3913c(c0529c4);
                }
                C0529c c0529c5 = this.f3469b[m.m3942b(64)];
                if (c0529c5 != null) {
                    mo3915g(c0529c5);
                }
            }
        }

        /* renamed from: b */
        C0708i3 mo3910b() {
            throw null;
        }

        /* renamed from: c */
        void mo3913c(C0529c c0529c) {
        }

        /* renamed from: d */
        void mo3911d(C0529c c0529c) {
            throw null;
        }

        /* renamed from: e */
        void mo3914e(C0529c c0529c) {
        }

        /* renamed from: f */
        void mo3912f(C0529c c0529c) {
            throw null;
        }

        /* renamed from: g */
        void mo3915g(C0529c c0529c) {
        }
    }

    /* renamed from: androidx.core.view.i3$g */
    private static class g extends l {

        /* renamed from: h */
        private static boolean f3470h = false;

        /* renamed from: i */
        private static Method f3471i;

        /* renamed from: j */
        private static Class<?> f3472j;

        /* renamed from: k */
        private static Field f3473k;

        /* renamed from: l */
        private static Field f3474l;

        /* renamed from: c */
        final WindowInsets f3475c;

        /* renamed from: d */
        private C0529c[] f3476d;

        /* renamed from: e */
        private C0529c f3477e;

        /* renamed from: f */
        private C0708i3 f3478f;

        /* renamed from: g */
        C0529c f3479g;

        g(C0708i3 c0708i3, WindowInsets windowInsets) {
            super(c0708i3);
            this.f3477e = null;
            this.f3475c = windowInsets;
        }

        g(C0708i3 c0708i3, g gVar) {
            this(c0708i3, new WindowInsets(gVar.f3475c));
        }

        @SuppressLint({"WrongConstant"})
        /* renamed from: t */
        private C0529c m3917t(int i6, boolean z5) {
            C0529c c0529c = C0529c.f3173e;
            for (int i7 = 1; i7 <= 256; i7 <<= 1) {
                if ((i6 & i7) != 0) {
                    c0529c = C0529c.m3063a(c0529c, m3930u(i7, z5));
                }
            }
            return c0529c;
        }

        /* renamed from: v */
        private C0529c m3918v() {
            C0708i3 c0708i3 = this.f3478f;
            return c0708i3 != null ? c0708i3.m3890g() : C0529c.f3173e;
        }

        /* renamed from: w */
        private C0529c m3919w(View view) {
            if (Build.VERSION.SDK_INT >= 30) {
                throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
            }
            if (!f3470h) {
                m3920x();
            }
            Method method = f3471i;
            if (method != null && f3472j != null && f3473k != null) {
                try {
                    Object invoke = method.invoke(view, new Object[0]);
                    if (invoke == null) {
                        Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                        return null;
                    }
                    Rect rect = (Rect) f3473k.get(f3474l.get(invoke));
                    if (rect != null) {
                        return C0529c.m3065c(rect);
                    }
                    return null;
                } catch (ReflectiveOperationException e6) {
                    Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e6.getMessage(), e6);
                }
            }
            return null;
        }

        @SuppressLint({"PrivateApi"})
        /* renamed from: x */
        private static void m3920x() {
            try {
                f3471i = View.class.getDeclaredMethod("getViewRootImpl", new Class[0]);
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                f3472j = cls;
                f3473k = cls.getDeclaredField("mVisibleInsets");
                f3474l = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
                f3473k.setAccessible(true);
                f3474l.setAccessible(true);
            } catch (ReflectiveOperationException e6) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e6.getMessage(), e6);
            }
            f3470h = true;
        }

        @Override // androidx.core.view.C0708i3.l
        /* renamed from: d */
        void mo3921d(View view) {
            C0529c m3919w = m3919w(view);
            if (m3919w == null) {
                m3919w = C0529c.f3173e;
            }
            mo3928q(m3919w);
        }

        @Override // androidx.core.view.C0708i3.l
        /* renamed from: e */
        void mo3922e(C0708i3 c0708i3) {
            c0708i3.m3902t(this.f3478f);
            c0708i3.m3901s(this.f3479g);
        }

        @Override // androidx.core.view.C0708i3.l
        public boolean equals(Object obj) {
            if (super.equals(obj)) {
                return Objects.equals(this.f3479g, ((g) obj).f3479g);
            }
            return false;
        }

        @Override // androidx.core.view.C0708i3.l
        /* renamed from: g */
        public C0529c mo3923g(int i6) {
            return m3917t(i6, false);
        }

        @Override // androidx.core.view.C0708i3.l
        /* renamed from: k */
        final C0529c mo3924k() {
            if (this.f3477e == null) {
                this.f3477e = C0529c.m3064b(this.f3475c.getSystemWindowInsetLeft(), this.f3475c.getSystemWindowInsetTop(), this.f3475c.getSystemWindowInsetRight(), this.f3475c.getSystemWindowInsetBottom());
            }
            return this.f3477e;
        }

        @Override // androidx.core.view.C0708i3.l
        /* renamed from: m */
        C0708i3 mo3925m(int i6, int i7, int i8, int i9) {
            b bVar = new b(C0708i3.m3882w(this.f3475c));
            bVar.m3908c(C0708i3.m3881o(mo3924k(), i6, i7, i8, i9));
            bVar.m3907b(C0708i3.m3881o(mo3933i(), i6, i7, i8, i9));
            return bVar.m3906a();
        }

        @Override // androidx.core.view.C0708i3.l
        /* renamed from: o */
        boolean mo3926o() {
            return this.f3475c.isRound();
        }

        @Override // androidx.core.view.C0708i3.l
        /* renamed from: p */
        public void mo3927p(C0529c[] c0529cArr) {
            this.f3476d = c0529cArr;
        }

        @Override // androidx.core.view.C0708i3.l
        /* renamed from: q */
        void mo3928q(C0529c c0529c) {
            this.f3479g = c0529c;
        }

        @Override // androidx.core.view.C0708i3.l
        /* renamed from: r */
        void mo3929r(C0708i3 c0708i3) {
            this.f3478f = c0708i3;
        }

        /* renamed from: u */
        protected C0529c m3930u(int i6, boolean z5) {
            C0529c m3890g;
            int i7;
            if (i6 == 1) {
                return z5 ? C0529c.m3064b(0, Math.max(m3918v().f3175b, mo3924k().f3175b), 0, 0) : C0529c.m3064b(0, mo3924k().f3175b, 0, 0);
            }
            if (i6 == 2) {
                if (z5) {
                    C0529c m3918v = m3918v();
                    C0529c mo3933i = mo3933i();
                    return C0529c.m3064b(Math.max(m3918v.f3174a, mo3933i.f3174a), 0, Math.max(m3918v.f3176c, mo3933i.f3176c), Math.max(m3918v.f3177d, mo3933i.f3177d));
                }
                C0529c mo3924k = mo3924k();
                C0708i3 c0708i3 = this.f3478f;
                m3890g = c0708i3 != null ? c0708i3.m3890g() : null;
                int i8 = mo3924k.f3177d;
                if (m3890g != null) {
                    i8 = Math.min(i8, m3890g.f3177d);
                }
                return C0529c.m3064b(mo3924k.f3174a, 0, mo3924k.f3176c, i8);
            }
            if (i6 != 8) {
                if (i6 == 16) {
                    return mo3939j();
                }
                if (i6 == 32) {
                    return mo3938h();
                }
                if (i6 == 64) {
                    return mo3940l();
                }
                if (i6 != 128) {
                    return C0529c.f3173e;
                }
                C0708i3 c0708i32 = this.f3478f;
                C0747q m3888e = c0708i32 != null ? c0708i32.m3888e() : mo3937f();
                return m3888e != null ? C0529c.m3064b(m3888e.m4022b(), m3888e.m4024d(), m3888e.m4023c(), m3888e.m4021a()) : C0529c.f3173e;
            }
            C0529c[] c0529cArr = this.f3476d;
            m3890g = c0529cArr != null ? c0529cArr[m.m3942b(8)] : null;
            if (m3890g != null) {
                return m3890g;
            }
            C0529c mo3924k2 = mo3924k();
            C0529c m3918v2 = m3918v();
            int i9 = mo3924k2.f3177d;
            if (i9 > m3918v2.f3177d) {
                return C0529c.m3064b(0, 0, 0, i9);
            }
            C0529c c0529c = this.f3479g;
            return (c0529c == null || c0529c.equals(C0529c.f3173e) || (i7 = this.f3479g.f3177d) <= m3918v2.f3177d) ? C0529c.f3173e : C0529c.m3064b(0, 0, 0, i7);
        }
    }

    /* renamed from: androidx.core.view.i3$h */
    private static class h extends g {

        /* renamed from: m */
        private C0529c f3480m;

        h(C0708i3 c0708i3, WindowInsets windowInsets) {
            super(c0708i3, windowInsets);
            this.f3480m = null;
        }

        h(C0708i3 c0708i3, h hVar) {
            super(c0708i3, hVar);
            this.f3480m = null;
            this.f3480m = hVar.f3480m;
        }

        @Override // androidx.core.view.C0708i3.l
        /* renamed from: b */
        C0708i3 mo3931b() {
            return C0708i3.m3882w(this.f3475c.consumeStableInsets());
        }

        @Override // androidx.core.view.C0708i3.l
        /* renamed from: c */
        C0708i3 mo3932c() {
            return C0708i3.m3882w(this.f3475c.consumeSystemWindowInsets());
        }

        @Override // androidx.core.view.C0708i3.l
        /* renamed from: i */
        final C0529c mo3933i() {
            if (this.f3480m == null) {
                this.f3480m = C0529c.m3064b(this.f3475c.getStableInsetLeft(), this.f3475c.getStableInsetTop(), this.f3475c.getStableInsetRight(), this.f3475c.getStableInsetBottom());
            }
            return this.f3480m;
        }

        @Override // androidx.core.view.C0708i3.l
        /* renamed from: n */
        boolean mo3934n() {
            return this.f3475c.isConsumed();
        }

        @Override // androidx.core.view.C0708i3.l
        /* renamed from: s */
        public void mo3935s(C0529c c0529c) {
            this.f3480m = c0529c;
        }
    }

    /* renamed from: androidx.core.view.i3$i */
    private static class i extends h {
        i(C0708i3 c0708i3, WindowInsets windowInsets) {
            super(c0708i3, windowInsets);
        }

        i(C0708i3 c0708i3, i iVar) {
            super(c0708i3, iVar);
        }

        @Override // androidx.core.view.C0708i3.l
        /* renamed from: a */
        C0708i3 mo3936a() {
            WindowInsets consumeDisplayCutout;
            consumeDisplayCutout = this.f3475c.consumeDisplayCutout();
            return C0708i3.m3882w(consumeDisplayCutout);
        }

        @Override // androidx.core.view.C0708i3.g, androidx.core.view.C0708i3.l
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof i)) {
                return false;
            }
            i iVar = (i) obj;
            return Objects.equals(this.f3475c, iVar.f3475c) && Objects.equals(this.f3479g, iVar.f3479g);
        }

        @Override // androidx.core.view.C0708i3.l
        /* renamed from: f */
        C0747q mo3937f() {
            DisplayCutout displayCutout;
            displayCutout = this.f3475c.getDisplayCutout();
            return C0747q.m4020e(displayCutout);
        }

        @Override // androidx.core.view.C0708i3.l
        public int hashCode() {
            return this.f3475c.hashCode();
        }
    }

    /* renamed from: androidx.core.view.i3$j */
    private static class j extends i {

        /* renamed from: n */
        private C0529c f3481n;

        /* renamed from: o */
        private C0529c f3482o;

        /* renamed from: p */
        private C0529c f3483p;

        j(C0708i3 c0708i3, WindowInsets windowInsets) {
            super(c0708i3, windowInsets);
            this.f3481n = null;
            this.f3482o = null;
            this.f3483p = null;
        }

        j(C0708i3 c0708i3, j jVar) {
            super(c0708i3, jVar);
            this.f3481n = null;
            this.f3482o = null;
            this.f3483p = null;
        }

        @Override // androidx.core.view.C0708i3.l
        /* renamed from: h */
        C0529c mo3938h() {
            Insets mandatorySystemGestureInsets;
            if (this.f3482o == null) {
                mandatorySystemGestureInsets = this.f3475c.getMandatorySystemGestureInsets();
                this.f3482o = C0529c.m3066d(mandatorySystemGestureInsets);
            }
            return this.f3482o;
        }

        @Override // androidx.core.view.C0708i3.l
        /* renamed from: j */
        C0529c mo3939j() {
            Insets systemGestureInsets;
            if (this.f3481n == null) {
                systemGestureInsets = this.f3475c.getSystemGestureInsets();
                this.f3481n = C0529c.m3066d(systemGestureInsets);
            }
            return this.f3481n;
        }

        @Override // androidx.core.view.C0708i3.l
        /* renamed from: l */
        C0529c mo3940l() {
            Insets tappableElementInsets;
            if (this.f3483p == null) {
                tappableElementInsets = this.f3475c.getTappableElementInsets();
                this.f3483p = C0529c.m3066d(tappableElementInsets);
            }
            return this.f3483p;
        }

        @Override // androidx.core.view.C0708i3.g, androidx.core.view.C0708i3.l
        /* renamed from: m */
        C0708i3 mo3925m(int i6, int i7, int i8, int i9) {
            WindowInsets inset;
            inset = this.f3475c.inset(i6, i7, i8, i9);
            return C0708i3.m3882w(inset);
        }

        @Override // androidx.core.view.C0708i3.h, androidx.core.view.C0708i3.l
        /* renamed from: s */
        public void mo3935s(C0529c c0529c) {
        }
    }

    /* renamed from: androidx.core.view.i3$k */
    private static class k extends j {

        /* renamed from: q */
        static final C0708i3 f3484q;

        static {
            WindowInsets windowInsets;
            windowInsets = WindowInsets.CONSUMED;
            f3484q = C0708i3.m3882w(windowInsets);
        }

        k(C0708i3 c0708i3, WindowInsets windowInsets) {
            super(c0708i3, windowInsets);
        }

        k(C0708i3 c0708i3, k kVar) {
            super(c0708i3, kVar);
        }

        @Override // androidx.core.view.C0708i3.g, androidx.core.view.C0708i3.l
        /* renamed from: d */
        final void mo3921d(View view) {
        }

        @Override // androidx.core.view.C0708i3.g, androidx.core.view.C0708i3.l
        /* renamed from: g */
        public C0529c mo3923g(int i6) {
            Insets insets;
            insets = this.f3475c.getInsets(n.m3945a(i6));
            return C0529c.m3066d(insets);
        }
    }

    /* renamed from: androidx.core.view.i3$l */
    private static class l {

        /* renamed from: b */
        static final C0708i3 f3485b = new b().m3906a().m3884a().m3885b().m3886c();

        /* renamed from: a */
        final C0708i3 f3486a;

        l(C0708i3 c0708i3) {
            this.f3486a = c0708i3;
        }

        /* renamed from: a */
        C0708i3 mo3936a() {
            return this.f3486a;
        }

        /* renamed from: b */
        C0708i3 mo3931b() {
            return this.f3486a;
        }

        /* renamed from: c */
        C0708i3 mo3932c() {
            return this.f3486a;
        }

        /* renamed from: d */
        void mo3921d(View view) {
        }

        /* renamed from: e */
        void mo3922e(C0708i3 c0708i3) {
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof l)) {
                return false;
            }
            l lVar = (l) obj;
            return mo3926o() == lVar.mo3926o() && mo3934n() == lVar.mo3934n() && C0617c.m3349a(mo3924k(), lVar.mo3924k()) && C0617c.m3349a(mo3933i(), lVar.mo3933i()) && C0617c.m3349a(mo3937f(), lVar.mo3937f());
        }

        /* renamed from: f */
        C0747q mo3937f() {
            return null;
        }

        /* renamed from: g */
        C0529c mo3923g(int i6) {
            return C0529c.f3173e;
        }

        /* renamed from: h */
        C0529c mo3938h() {
            return mo3924k();
        }

        public int hashCode() {
            return C0617c.m3350b(Boolean.valueOf(mo3926o()), Boolean.valueOf(mo3934n()), mo3924k(), mo3933i(), mo3937f());
        }

        /* renamed from: i */
        C0529c mo3933i() {
            return C0529c.f3173e;
        }

        /* renamed from: j */
        C0529c mo3939j() {
            return mo3924k();
        }

        /* renamed from: k */
        C0529c mo3924k() {
            return C0529c.f3173e;
        }

        /* renamed from: l */
        C0529c mo3940l() {
            return mo3924k();
        }

        /* renamed from: m */
        C0708i3 mo3925m(int i6, int i7, int i8, int i9) {
            return f3485b;
        }

        /* renamed from: n */
        boolean mo3934n() {
            return false;
        }

        /* renamed from: o */
        boolean mo3926o() {
            return false;
        }

        /* renamed from: p */
        public void mo3927p(C0529c[] c0529cArr) {
        }

        /* renamed from: q */
        void mo3928q(C0529c c0529c) {
        }

        /* renamed from: r */
        void mo3929r(C0708i3 c0708i3) {
        }

        /* renamed from: s */
        public void mo3935s(C0529c c0529c) {
        }
    }

    /* renamed from: androidx.core.view.i3$m */
    public static final class m {
        /* renamed from: a */
        public static int m3941a() {
            return 8;
        }

        /* renamed from: b */
        static int m3942b(int i6) {
            if (i6 == 1) {
                return 0;
            }
            if (i6 == 2) {
                return 1;
            }
            if (i6 == 4) {
                return 2;
            }
            if (i6 == 8) {
                return 3;
            }
            if (i6 == 16) {
                return 4;
            }
            if (i6 == 32) {
                return 5;
            }
            if (i6 == 64) {
                return 6;
            }
            if (i6 == 128) {
                return 7;
            }
            if (i6 == 256) {
                return 8;
            }
            throw new IllegalArgumentException("type needs to be >= FIRST and <= LAST, type=" + i6);
        }

        /* renamed from: c */
        public static int m3943c() {
            return 32;
        }

        /* renamed from: d */
        public static int m3944d() {
            return 7;
        }
    }

    /* renamed from: androidx.core.view.i3$n */
    private static final class n {
        /* renamed from: a */
        static int m3945a(int i6) {
            int statusBars;
            int i7 = 0;
            for (int i8 = 1; i8 <= 256; i8 <<= 1) {
                if ((i6 & i8) != 0) {
                    if (i8 == 1) {
                        statusBars = WindowInsets.Type.statusBars();
                    } else if (i8 == 2) {
                        statusBars = WindowInsets.Type.navigationBars();
                    } else if (i8 == 4) {
                        statusBars = WindowInsets.Type.captionBar();
                    } else if (i8 == 8) {
                        statusBars = WindowInsets.Type.ime();
                    } else if (i8 == 16) {
                        statusBars = WindowInsets.Type.systemGestures();
                    } else if (i8 == 32) {
                        statusBars = WindowInsets.Type.mandatorySystemGestures();
                    } else if (i8 == 64) {
                        statusBars = WindowInsets.Type.tappableElement();
                    } else if (i8 == 128) {
                        statusBars = WindowInsets.Type.displayCutout();
                    }
                    i7 |= statusBars;
                }
            }
            return i7;
        }
    }

    static {
        f3454b = Build.VERSION.SDK_INT >= 30 ? k.f3484q : l.f3485b;
    }

    private C0708i3(WindowInsets windowInsets) {
        int i6 = Build.VERSION.SDK_INT;
        this.f3455a = i6 >= 30 ? new k(this, windowInsets) : i6 >= 29 ? new j(this, windowInsets) : i6 >= 28 ? new i(this, windowInsets) : new h(this, windowInsets);
    }

    public C0708i3(C0708i3 c0708i3) {
        if (c0708i3 == null) {
            this.f3455a = new l(this);
            return;
        }
        l lVar = c0708i3.f3455a;
        int i6 = Build.VERSION.SDK_INT;
        this.f3455a = (i6 < 30 || !(lVar instanceof k)) ? (i6 < 29 || !(lVar instanceof j)) ? (i6 < 28 || !(lVar instanceof i)) ? lVar instanceof h ? new h(this, (h) lVar) : lVar instanceof g ? new g(this, (g) lVar) : new l(this) : new i(this, (i) lVar) : new j(this, (j) lVar) : new k(this, (k) lVar);
        lVar.mo3922e(this);
    }

    /* renamed from: o */
    static C0529c m3881o(C0529c c0529c, int i6, int i7, int i8, int i9) {
        int max = Math.max(0, c0529c.f3174a - i6);
        int max2 = Math.max(0, c0529c.f3175b - i7);
        int max3 = Math.max(0, c0529c.f3176c - i8);
        int max4 = Math.max(0, c0529c.f3177d - i9);
        return (max == i6 && max2 == i7 && max3 == i8 && max4 == i9) ? c0529c : C0529c.m3064b(max, max2, max3, max4);
    }

    /* renamed from: w */
    public static C0708i3 m3882w(WindowInsets windowInsets) {
        return m3883x(windowInsets, null);
    }

    /* renamed from: x */
    public static C0708i3 m3883x(WindowInsets windowInsets, View view) {
        C0708i3 c0708i3 = new C0708i3((WindowInsets) C0622h.m3361f(windowInsets));
        if (view != null && C0664b1.m3594X(view)) {
            c0708i3.m3902t(C0664b1.m3571L(view));
            c0708i3.m3887d(view.getRootView());
        }
        return c0708i3;
    }

    @Deprecated
    /* renamed from: a */
    public C0708i3 m3884a() {
        return this.f3455a.mo3936a();
    }

    @Deprecated
    /* renamed from: b */
    public C0708i3 m3885b() {
        return this.f3455a.mo3931b();
    }

    @Deprecated
    /* renamed from: c */
    public C0708i3 m3886c() {
        return this.f3455a.mo3932c();
    }

    /* renamed from: d */
    void m3887d(View view) {
        this.f3455a.mo3921d(view);
    }

    /* renamed from: e */
    public C0747q m3888e() {
        return this.f3455a.mo3937f();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0708i3) {
            return C0617c.m3349a(this.f3455a, ((C0708i3) obj).f3455a);
        }
        return false;
    }

    /* renamed from: f */
    public C0529c m3889f(int i6) {
        return this.f3455a.mo3923g(i6);
    }

    @Deprecated
    /* renamed from: g */
    public C0529c m3890g() {
        return this.f3455a.mo3933i();
    }

    @Deprecated
    /* renamed from: h */
    public C0529c m3891h() {
        return this.f3455a.mo3939j();
    }

    public int hashCode() {
        l lVar = this.f3455a;
        if (lVar == null) {
            return 0;
        }
        return lVar.hashCode();
    }

    @Deprecated
    /* renamed from: i */
    public int m3892i() {
        return this.f3455a.mo3924k().f3177d;
    }

    @Deprecated
    /* renamed from: j */
    public int m3893j() {
        return this.f3455a.mo3924k().f3174a;
    }

    @Deprecated
    /* renamed from: k */
    public int m3894k() {
        return this.f3455a.mo3924k().f3176c;
    }

    @Deprecated
    /* renamed from: l */
    public int m3895l() {
        return this.f3455a.mo3924k().f3175b;
    }

    @Deprecated
    /* renamed from: m */
    public boolean m3896m() {
        return !this.f3455a.mo3924k().equals(C0529c.f3173e);
    }

    /* renamed from: n */
    public C0708i3 m3897n(int i6, int i7, int i8, int i9) {
        return this.f3455a.mo3925m(i6, i7, i8, i9);
    }

    /* renamed from: p */
    public boolean m3898p() {
        return this.f3455a.mo3934n();
    }

    @Deprecated
    /* renamed from: q */
    public C0708i3 m3899q(int i6, int i7, int i8, int i9) {
        return new b(this).m3908c(C0529c.m3064b(i6, i7, i8, i9)).m3906a();
    }

    /* renamed from: r */
    void m3900r(C0529c[] c0529cArr) {
        this.f3455a.mo3927p(c0529cArr);
    }

    /* renamed from: s */
    void m3901s(C0529c c0529c) {
        this.f3455a.mo3928q(c0529c);
    }

    /* renamed from: t */
    void m3902t(C0708i3 c0708i3) {
        this.f3455a.mo3929r(c0708i3);
    }

    /* renamed from: u */
    void m3903u(C0529c c0529c) {
        this.f3455a.mo3935s(c0529c);
    }

    /* renamed from: v */
    public WindowInsets m3904v() {
        l lVar = this.f3455a;
        if (lVar instanceof g) {
            return ((g) lVar).f3475c;
        }
        return null;
    }
}
