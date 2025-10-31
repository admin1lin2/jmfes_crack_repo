package androidx.core.graphics;

import android.graphics.Typeface;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: androidx.core.graphics.o */
/* loaded from: classes.dex */
public class C0570o extends C0569n {
    @Override // androidx.core.graphics.C0569n
    /* renamed from: h */
    protected Typeface mo3215h(Object obj) {
        try {
            Object newInstance = Array.newInstance(this.f3224g, 1);
            Array.set(newInstance, 0, obj);
            return (Typeface) this.f3230m.invoke(null, newInstance, "sans-serif", -1, -1);
        } catch (IllegalAccessException | InvocationTargetException e6) {
            throw new RuntimeException(e6);
        }
    }

    @Override // androidx.core.graphics.C0569n
    /* renamed from: t */
    protected Method mo3219t(Class<?> cls) {
        Class cls2 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass(), String.class, cls2, cls2);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }
}
