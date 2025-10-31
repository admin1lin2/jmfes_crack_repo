package androidx.core.graphics;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import androidx.core.content.res.C0514e;
import androidx.core.provider.C0595g;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Map;

/* renamed from: androidx.core.graphics.n */
/* loaded from: classes.dex */
public class C0569n extends C0563h {

    /* renamed from: g */
    protected final Class<?> f3224g;

    /* renamed from: h */
    protected final Constructor<?> f3225h;

    /* renamed from: i */
    protected final Method f3226i;

    /* renamed from: j */
    protected final Method f3227j;

    /* renamed from: k */
    protected final Method f3228k;

    /* renamed from: l */
    protected final Method f3229l;

    /* renamed from: m */
    protected final Method f3230m;

    public C0569n() {
        Class<?> cls;
        Constructor<?> constructor;
        Method method;
        Method method2;
        Method method3;
        Method method4;
        Method method5;
        try {
            cls = m3220u();
            constructor = m3221v(cls);
            method = m3217r(cls);
            method2 = m3218s(cls);
            method3 = m3222w(cls);
            method4 = m3216q(cls);
            method5 = mo3219t(cls);
        } catch (ClassNotFoundException | NoSuchMethodException e6) {
            Log.e("TypefaceCompatApi26Impl", "Unable to collect necessary methods for class " + e6.getClass().getName(), e6);
            cls = null;
            constructor = null;
            method = null;
            method2 = null;
            method3 = null;
            method4 = null;
            method5 = null;
        }
        this.f3224g = cls;
        this.f3225h = constructor;
        this.f3226i = method;
        this.f3227j = method2;
        this.f3228k = method3;
        this.f3229l = method4;
        this.f3230m = method5;
    }

    /* renamed from: k */
    private Object m3209k() {
        try {
            return this.f3225h.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    /* renamed from: l */
    private void m3210l(Object obj) {
        try {
            this.f3229l.invoke(obj, new Object[0]);
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
    }

    /* renamed from: m */
    private boolean m3211m(Context context, Object obj, String str, int i6, int i7, int i8, FontVariationAxis[] fontVariationAxisArr) {
        try {
            return ((Boolean) this.f3226i.invoke(obj, context.getAssets(), str, 0, Boolean.FALSE, Integer.valueOf(i6), Integer.valueOf(i7), Integer.valueOf(i8), fontVariationAxisArr)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    /* renamed from: n */
    private boolean m3212n(Object obj, ByteBuffer byteBuffer, int i6, int i7, int i8) {
        try {
            return ((Boolean) this.f3227j.invoke(obj, byteBuffer, Integer.valueOf(i6), null, Integer.valueOf(i7), Integer.valueOf(i8))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    /* renamed from: o */
    private boolean m3213o(Object obj) {
        try {
            return ((Boolean) this.f3228k.invoke(obj, new Object[0])).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    /* renamed from: p */
    private boolean m3214p() {
        if (this.f3226i == null) {
            Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        return this.f3226i != null;
    }

    @Override // androidx.core.graphics.C0563h, androidx.core.graphics.C0559e0
    /* renamed from: a */
    public Typeface mo3073a(Context context, C0514e.c cVar, Resources resources, int i6) {
        FontVariationAxis[] fromFontVariationSettings;
        if (!m3214p()) {
            return super.mo3073a(context, cVar, resources, i6);
        }
        Object m3209k = m3209k();
        if (m3209k == null) {
            return null;
        }
        for (C0514e.d dVar : cVar.m2977a()) {
            String m2978a = dVar.m2978a();
            int m2980c = dVar.m2980c();
            int m2982e = dVar.m2982e();
            boolean m2983f = dVar.m2983f();
            fromFontVariationSettings = FontVariationAxis.fromFontVariationSettings(dVar.m2981d());
            if (!m3211m(context, m3209k, m2978a, m2980c, m2982e, m2983f ? 1 : 0, fromFontVariationSettings)) {
                m3210l(m3209k);
                return null;
            }
        }
        if (m3213o(m3209k)) {
            return mo3215h(m3209k);
        }
        return null;
    }

    @Override // androidx.core.graphics.C0563h, androidx.core.graphics.C0559e0
    /* renamed from: b */
    public Typeface mo3074b(Context context, CancellationSignal cancellationSignal, C0595g.b[] bVarArr, int i6) {
        Typeface mo3215h;
        Typeface.Builder weight;
        Typeface.Builder italic;
        Typeface build;
        if (bVarArr.length < 1) {
            return null;
        }
        if (!m3214p()) {
            C0595g.b mo3076f = mo3076f(bVarArr, i6);
            try {
                ParcelFileDescriptor openFileDescriptor = context.getContentResolver().openFileDescriptor(mo3076f.m3288d(), "r", cancellationSignal);
                if (openFileDescriptor == null) {
                    if (openFileDescriptor != null) {
                        openFileDescriptor.close();
                    }
                    return null;
                }
                try {
                    weight = new Typeface.Builder(openFileDescriptor.getFileDescriptor()).setWeight(mo3076f.m3289e());
                    italic = weight.setItalic(mo3076f.m3290f());
                    build = italic.build();
                    openFileDescriptor.close();
                    return build;
                } finally {
                }
            } catch (IOException unused) {
                return null;
            }
        }
        Map<Uri, ByteBuffer> m3185h = C0561f0.m3185h(context, bVarArr, cancellationSignal);
        Object m3209k = m3209k();
        if (m3209k == null) {
            return null;
        }
        boolean z5 = false;
        for (C0595g.b bVar : bVarArr) {
            ByteBuffer byteBuffer = m3185h.get(bVar.m3288d());
            if (byteBuffer != null) {
                if (!m3212n(m3209k, byteBuffer, bVar.m3287c(), bVar.m3289e(), bVar.m3290f() ? 1 : 0)) {
                    m3210l(m3209k);
                    return null;
                }
                z5 = true;
            }
        }
        if (!z5) {
            m3210l(m3209k);
            return null;
        }
        if (m3213o(m3209k) && (mo3215h = mo3215h(m3209k)) != null) {
            return Typeface.create(mo3215h, i6);
        }
        return null;
    }

    @Override // androidx.core.graphics.C0559e0
    /* renamed from: d */
    public Typeface mo3075d(Context context, Resources resources, int i6, String str, int i7) {
        if (!m3214p()) {
            return super.mo3075d(context, resources, i6, str, i7);
        }
        Object m3209k = m3209k();
        if (m3209k == null) {
            return null;
        }
        if (!m3211m(context, m3209k, str, 0, -1, -1, null)) {
            m3210l(m3209k);
            return null;
        }
        if (m3213o(m3209k)) {
            return mo3215h(m3209k);
        }
        return null;
    }

    /* renamed from: h */
    protected Typeface mo3215h(Object obj) {
        try {
            Object newInstance = Array.newInstance(this.f3224g, 1);
            Array.set(newInstance, 0, obj);
            return (Typeface) this.f3230m.invoke(null, newInstance, -1, -1);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    /* renamed from: q */
    protected Method m3216q(Class<?> cls) {
        return cls.getMethod("abortCreation", new Class[0]);
    }

    /* renamed from: r */
    protected Method m3217r(Class<?> cls) {
        Class<?> cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromAssetManager", AssetManager.class, String.class, cls2, Boolean.TYPE, cls2, cls2, cls2, FontVariationAxis[].class);
    }

    /* renamed from: s */
    protected Method m3218s(Class<?> cls) {
        Class<?> cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromBuffer", ByteBuffer.class, cls2, FontVariationAxis[].class, cls2, cls2);
    }

    /* renamed from: t */
    protected Method mo3219t(Class<?> cls) {
        Class cls2 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass(), cls2, cls2);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }

    /* renamed from: u */
    protected Class<?> m3220u() {
        return Class.forName("android.graphics.FontFamily");
    }

    /* renamed from: v */
    protected Constructor<?> m3221v(Class<?> cls) {
        return cls.getConstructor(new Class[0]);
    }

    /* renamed from: w */
    protected Method m3222w(Class<?> cls) {
        return cls.getMethod("freeze", new Class[0]);
    }
}
