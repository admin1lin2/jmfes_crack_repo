package androidx.core.graphics;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.CancellationSignal;
import android.util.Log;
import androidx.core.content.res.C0514e;
import androidx.core.provider.C0595g;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.List;
import p071k.C2613g;

/* renamed from: androidx.core.graphics.i */
/* loaded from: classes.dex */
class C0564i extends C0559e0 {

    /* renamed from: b */
    private static final Class<?> f3220b;

    /* renamed from: c */
    private static final Constructor<?> f3221c;

    /* renamed from: d */
    private static final Method f3222d;

    /* renamed from: e */
    private static final Method f3223e;

    static {
        Class<?> cls;
        Method method;
        Constructor<?> constructor;
        Method method2;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            constructor = cls.getConstructor(new Class[0]);
            Class<?> cls2 = Integer.TYPE;
            method2 = cls.getMethod("addFontWeightStyle", ByteBuffer.class, cls2, List.class, cls2, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
        } catch (ClassNotFoundException | NoSuchMethodException e6) {
            Log.e("TypefaceCompatApi24Impl", e6.getClass().getName(), e6);
            cls = null;
            method = null;
            constructor = null;
            method2 = null;
        }
        f3221c = constructor;
        f3220b = cls;
        f3222d = method2;
        f3223e = method;
    }

    C0564i() {
    }

    /* renamed from: g */
    private static boolean m3201g(Object obj, ByteBuffer byteBuffer, int i6, int i7, boolean z5) {
        try {
            return ((Boolean) f3222d.invoke(obj, byteBuffer, Integer.valueOf(i6), null, Integer.valueOf(i7), Boolean.valueOf(z5))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    /* renamed from: h */
    private static Typeface m3202h(Object obj) {
        try {
            Object newInstance = Array.newInstance(f3220b, 1);
            Array.set(newInstance, 0, obj);
            return (Typeface) f3223e.invoke(null, newInstance);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    /* renamed from: i */
    public static boolean m3203i() {
        Method method = f3222d;
        if (method == null) {
            Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
        }
        return method != null;
    }

    /* renamed from: j */
    private static Object m3204j() {
        try {
            return f3221c.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    @Override // androidx.core.graphics.C0559e0
    /* renamed from: a */
    public Typeface mo3073a(Context context, C0514e.c cVar, Resources resources, int i6) {
        Object m3204j = m3204j();
        if (m3204j == null) {
            return null;
        }
        for (C0514e.d dVar : cVar.m2977a()) {
            ByteBuffer m3179b = C0561f0.m3179b(context, resources, dVar.m2979b());
            if (m3179b == null || !m3201g(m3204j, m3179b, dVar.m2980c(), dVar.m2982e(), dVar.m2983f())) {
                return null;
            }
        }
        return m3202h(m3204j);
    }

    @Override // androidx.core.graphics.C0559e0
    /* renamed from: b */
    public Typeface mo3074b(Context context, CancellationSignal cancellationSignal, C0595g.b[] bVarArr, int i6) {
        Object m3204j = m3204j();
        if (m3204j == null) {
            return null;
        }
        C2613g c2613g = new C2613g();
        for (C0595g.b bVar : bVarArr) {
            Uri m3288d = bVar.m3288d();
            ByteBuffer byteBuffer = (ByteBuffer) c2613g.get(m3288d);
            if (byteBuffer == null) {
                byteBuffer = C0561f0.m3183f(context, cancellationSignal, m3288d);
                c2613g.put(m3288d, byteBuffer);
            }
            if (byteBuffer == null || !m3201g(m3204j, byteBuffer, bVar.m3287c(), bVar.m3289e(), bVar.m3290f())) {
                return null;
            }
        }
        Typeface m3202h = m3202h(m3204j);
        if (m3202h == null) {
            return null;
        }
        return Typeface.create(m3202h, i6);
    }
}
