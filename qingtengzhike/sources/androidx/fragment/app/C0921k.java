package androidx.fragment.app;

import androidx.fragment.app.Fragment;
import p071k.C2613g;

/* renamed from: androidx.fragment.app.k */
/* loaded from: classes.dex */
public class C0921k {

    /* renamed from: a */
    private static final C2613g<ClassLoader, C2613g<String, Class<?>>> f4094a = new C2613g<>();

    /* renamed from: b */
    static boolean m4989b(ClassLoader classLoader, String str) {
        try {
            return Fragment.class.isAssignableFrom(m4990c(classLoader, str));
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    /* renamed from: c */
    private static Class<?> m4990c(ClassLoader classLoader, String str) {
        C2613g<ClassLoader, C2613g<String, Class<?>>> c2613g = f4094a;
        C2613g<String, Class<?>> c2613g2 = c2613g.get(classLoader);
        if (c2613g2 == null) {
            c2613g2 = new C2613g<>();
            c2613g.put(classLoader, c2613g2);
        }
        Class<?> cls = c2613g2.get(str);
        if (cls != null) {
            return cls;
        }
        Class<?> cls2 = Class.forName(str, false, classLoader);
        c2613g2.put(str, cls2);
        return cls2;
    }

    /* renamed from: d */
    public static Class<? extends Fragment> m4991d(ClassLoader classLoader, String str) {
        try {
            return m4990c(classLoader, str);
        } catch (ClassCastException e6) {
            throw new Fragment.InstantiationException("Unable to instantiate fragment " + str + ": make sure class is a valid subclass of Fragment", e6);
        } catch (ClassNotFoundException e7) {
            throw new Fragment.InstantiationException("Unable to instantiate fragment " + str + ": make sure class name exists", e7);
        }
    }

    /* renamed from: a */
    public Fragment mo4836a(ClassLoader classLoader, String str) {
        throw null;
    }
}
