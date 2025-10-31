package androidx.lifecycle;

import android.app.Application;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.C2658i;
import kotlin.collections.C2661l;
import kotlin.collections.C2662m;
import kotlin.jvm.internal.C2706h;

/* renamed from: androidx.lifecycle.b0 */
/* loaded from: classes.dex */
public final class C0972b0 {

    /* renamed from: a */
    private static final List<Class<?>> f4332a;

    /* renamed from: b */
    private static final List<Class<?>> f4333b;

    static {
        List<Class<?>> m14094i;
        m14094i = C2662m.m14094i(Application.class, C1003y.class);
        f4332a = m14094i;
        f4333b = C2661l.m14087b(C1003y.class);
    }

    /* renamed from: c */
    public static final <T> Constructor<T> m5269c(Class<T> modelClass, List<? extends Class<?>> signature) {
        List m14045v;
        C2706h.m14205f(modelClass, "modelClass");
        C2706h.m14205f(signature, "signature");
        Object[] constructors = modelClass.getConstructors();
        C2706h.m14204e(constructors, "modelClass.constructors");
        for (Object obj : constructors) {
            Constructor<T> constructor = (Constructor<T>) obj;
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            C2706h.m14204e(parameterTypes, "constructor.parameterTypes");
            m14045v = C2658i.m14045v(parameterTypes);
            if (C2706h.m14200a(signature, m14045v)) {
                return constructor;
            }
            if (signature.size() == m14045v.size() && m14045v.containsAll(signature)) {
                throw new UnsupportedOperationException("Class " + modelClass.getSimpleName() + " must have parameters in the proper order: " + signature);
            }
        }
        return null;
    }

    /* renamed from: d */
    public static final <T extends AbstractC0974c0> T m5270d(Class<T> modelClass, Constructor<T> constructor, Object... params) {
        C2706h.m14205f(modelClass, "modelClass");
        C2706h.m14205f(constructor, "constructor");
        C2706h.m14205f(params, "params");
        try {
            return constructor.newInstance(Arrays.copyOf(params, params.length));
        } catch (IllegalAccessException e6) {
            throw new RuntimeException("Failed to access " + modelClass, e6);
        } catch (InstantiationException e7) {
            throw new RuntimeException("A " + modelClass + " cannot be instantiated.", e7);
        } catch (InvocationTargetException e8) {
            throw new RuntimeException("An exception happened in constructor of " + modelClass, e8.getCause());
        }
    }
}
