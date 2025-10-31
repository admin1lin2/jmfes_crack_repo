package p042f5;

import java.lang.reflect.Method;
import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;

/* renamed from: f5.j */
/* loaded from: classes.dex */
public final class C2459j {

    /* renamed from: d */
    public static final a f11847d = new a(null);

    /* renamed from: a */
    private final Method f11848a;

    /* renamed from: b */
    private final Method f11849b;

    /* renamed from: c */
    private final Method f11850c;

    /* renamed from: f5.j$a */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(C2704f c2704f) {
            this();
        }

        /* renamed from: a */
        public final C2459j m13304a() {
            Method method;
            Method method2;
            Method method3;
            try {
                Class<?> cls = Class.forName("dalvik.system.CloseGuard");
                method = cls.getMethod("get", new Class[0]);
                method3 = cls.getMethod("open", String.class);
                method2 = cls.getMethod("warnIfOpen", new Class[0]);
            } catch (Exception unused) {
                method = null;
                method2 = null;
                method3 = null;
            }
            return new C2459j(method, method3, method2);
        }
    }

    public C2459j(Method method, Method method2, Method method3) {
        this.f11848a = method;
        this.f11849b = method2;
        this.f11850c = method3;
    }

    /* renamed from: a */
    public final Object m13302a(String closer) {
        C2706h.m14205f(closer, "closer");
        Method method = this.f11848a;
        if (method != null) {
            try {
                Object invoke = method.invoke(null, new Object[0]);
                Method method2 = this.f11849b;
                C2706h.m14202c(method2);
                method2.invoke(invoke, closer);
                return invoke;
            } catch (Exception unused) {
            }
        }
        return null;
    }

    /* renamed from: b */
    public final boolean m13303b(Object obj) {
        if (obj == null) {
            return false;
        }
        try {
            Method method = this.f11850c;
            C2706h.m14202c(method);
            method.invoke(obj, new Object[0]);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
