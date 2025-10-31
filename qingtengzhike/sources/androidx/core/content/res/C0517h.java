package androidx.core.content.res;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import androidx.core.content.res.C0517h;
import androidx.core.util.C0617c;
import androidx.core.util.C0622h;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

/* renamed from: androidx.core.content.res.h */
/* loaded from: classes.dex */
public final class C0517h {

    /* renamed from: a */
    private static final ThreadLocal<TypedValue> f3146a = new ThreadLocal<>();

    /* renamed from: b */
    private static final WeakHashMap<d, SparseArray<c>> f3147b = new WeakHashMap<>(0);

    /* renamed from: c */
    private static final Object f3148c = new Object();

    /* renamed from: androidx.core.content.res.h$a */
    static class a {
        /* renamed from: a */
        static Drawable m3009a(Resources resources, int i6, Resources.Theme theme) {
            return resources.getDrawable(i6, theme);
        }

        /* renamed from: b */
        static Drawable m3010b(Resources resources, int i6, int i7, Resources.Theme theme) {
            return resources.getDrawableForDensity(i6, i7, theme);
        }
    }

    /* renamed from: androidx.core.content.res.h$b */
    static class b {
        /* renamed from: a */
        static int m3011a(Resources resources, int i6, Resources.Theme theme) {
            int color;
            color = resources.getColor(i6, theme);
            return color;
        }

        /* renamed from: b */
        static ColorStateList m3012b(Resources resources, int i6, Resources.Theme theme) {
            ColorStateList colorStateList;
            colorStateList = resources.getColorStateList(i6, theme);
            return colorStateList;
        }
    }

    /* renamed from: androidx.core.content.res.h$c */
    private static class c {

        /* renamed from: a */
        final ColorStateList f3149a;

        /* renamed from: b */
        final Configuration f3150b;

        /* renamed from: c */
        final int f3151c;

        c(ColorStateList colorStateList, Configuration configuration, Resources.Theme theme) {
            this.f3149a = colorStateList;
            this.f3150b = configuration;
            this.f3151c = theme == null ? 0 : theme.hashCode();
        }
    }

    /* renamed from: androidx.core.content.res.h$d */
    private static final class d {

        /* renamed from: a */
        final Resources f3152a;

        /* renamed from: b */
        final Resources.Theme f3153b;

        d(Resources resources, Resources.Theme theme) {
            this.f3152a = resources;
            this.f3153b = theme;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || d.class != obj.getClass()) {
                return false;
            }
            d dVar = (d) obj;
            return this.f3152a.equals(dVar.f3152a) && C0617c.m3349a(this.f3153b, dVar.f3153b);
        }

        public int hashCode() {
            return C0617c.m3350b(this.f3152a, this.f3153b);
        }
    }

    /* renamed from: androidx.core.content.res.h$e */
    public static abstract class e {
        /* renamed from: e */
        public static Handler m3015e(Handler handler) {
            return handler == null ? new Handler(Looper.getMainLooper()) : handler;
        }

        /* renamed from: c */
        public final void m3018c(final int i6, Handler handler) {
            m3015e(handler).post(new Runnable() { // from class: androidx.core.content.res.l
                @Override // java.lang.Runnable
                public final void run() {
                    C0517h.e.this.m3016f(i6);
                }
            });
        }

        /* renamed from: d */
        public final void m3019d(final Typeface typeface, Handler handler) {
            m3015e(handler).post(new Runnable() { // from class: androidx.core.content.res.k
                @Override // java.lang.Runnable
                public final void run() {
                    C0517h.e.this.m3017g(typeface);
                }
            });
        }

        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public abstract void m3016f(int i6);

        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public abstract void m3017g(Typeface typeface);
    }

    /* renamed from: androidx.core.content.res.h$f */
    public static final class f {

        /* renamed from: androidx.core.content.res.h$f$a */
        static class a {

            /* renamed from: a */
            private static final Object f3154a = new Object();

            /* renamed from: b */
            private static Method f3155b;

            /* renamed from: c */
            private static boolean f3156c;

            @SuppressLint({"BanUncheckedReflection"})
            /* renamed from: a */
            static void m3021a(Resources.Theme theme) {
                synchronized (f3154a) {
                    if (!f3156c) {
                        try {
                            Method declaredMethod = Resources.Theme.class.getDeclaredMethod("rebase", new Class[0]);
                            f3155b = declaredMethod;
                            declaredMethod.setAccessible(true);
                        } catch (NoSuchMethodException e6) {
                            Log.i("ResourcesCompat", "Failed to retrieve rebase() method", e6);
                        }
                        f3156c = true;
                    }
                    Method method = f3155b;
                    if (method != null) {
                        try {
                            method.invoke(theme, new Object[0]);
                        } catch (IllegalAccessException | InvocationTargetException e7) {
                            Log.i("ResourcesCompat", "Failed to invoke rebase() method via reflection", e7);
                            f3155b = null;
                        }
                    }
                }
            }
        }

        /* renamed from: androidx.core.content.res.h$f$b */
        static class b {
            /* renamed from: a */
            static void m3022a(Resources.Theme theme) {
                theme.rebase();
            }
        }

        /* renamed from: a */
        public static void m3020a(Resources.Theme theme) {
            int i6 = Build.VERSION.SDK_INT;
            if (i6 >= 29) {
                b.m3022a(theme);
            } else if (i6 >= 23) {
                a.m3021a(theme);
            }
        }
    }

    /* renamed from: a */
    private static void m2995a(d dVar, int i6, ColorStateList colorStateList, Resources.Theme theme) {
        synchronized (f3148c) {
            WeakHashMap<d, SparseArray<c>> weakHashMap = f3147b;
            SparseArray<c> sparseArray = weakHashMap.get(dVar);
            if (sparseArray == null) {
                sparseArray = new SparseArray<>();
                weakHashMap.put(dVar, sparseArray);
            }
            sparseArray.append(i6, new c(colorStateList, dVar.f3152a.getConfiguration(), theme));
        }
    }

    /* renamed from: b */
    private static ColorStateList m2996b(d dVar, int i6) {
        c cVar;
        Resources.Theme theme;
        synchronized (f3148c) {
            SparseArray<c> sparseArray = f3147b.get(dVar);
            if (sparseArray != null && sparseArray.size() > 0 && (cVar = sparseArray.get(i6)) != null) {
                if (cVar.f3150b.equals(dVar.f3152a.getConfiguration()) && (((theme = dVar.f3153b) == null && cVar.f3151c == 0) || (theme != null && cVar.f3151c == theme.hashCode()))) {
                    return cVar.f3149a;
                }
                sparseArray.remove(i6);
            }
            return null;
        }
    }

    /* renamed from: c */
    public static Typeface m2997c(Context context, int i6) {
        if (context.isRestricted()) {
            return null;
        }
        return m3007m(context, i6, new TypedValue(), 0, null, null, false, true);
    }

    /* renamed from: d */
    public static ColorStateList m2998d(Resources resources, int i6, Resources.Theme theme) {
        d dVar = new d(resources, theme);
        ColorStateList m2996b = m2996b(dVar, i6);
        if (m2996b != null) {
            return m2996b;
        }
        ColorStateList m3005k = m3005k(resources, i6, theme);
        if (m3005k == null) {
            return Build.VERSION.SDK_INT >= 23 ? b.m3012b(resources, i6, theme) : resources.getColorStateList(i6);
        }
        m2995a(dVar, i6, m3005k, theme);
        return m3005k;
    }

    /* renamed from: e */
    public static Drawable m2999e(Resources resources, int i6, Resources.Theme theme) {
        return a.m3009a(resources, i6, theme);
    }

    /* renamed from: f */
    public static Drawable m3000f(Resources resources, int i6, int i7, Resources.Theme theme) {
        return a.m3010b(resources, i6, i7, theme);
    }

    /* renamed from: g */
    public static Typeface m3001g(Context context, int i6) {
        if (context.isRestricted()) {
            return null;
        }
        return m3007m(context, i6, new TypedValue(), 0, null, null, false, false);
    }

    /* renamed from: h */
    public static Typeface m3002h(Context context, int i6, TypedValue typedValue, int i7, e eVar) {
        if (context.isRestricted()) {
            return null;
        }
        return m3007m(context, i6, typedValue, i7, eVar, null, true, false);
    }

    /* renamed from: i */
    public static void m3003i(Context context, int i6, e eVar, Handler handler) {
        C0622h.m3361f(eVar);
        if (context.isRestricted()) {
            eVar.m3018c(-4, handler);
        } else {
            m3007m(context, i6, new TypedValue(), 0, eVar, handler, false, false);
        }
    }

    /* renamed from: j */
    private static TypedValue m3004j() {
        ThreadLocal<TypedValue> threadLocal = f3146a;
        TypedValue typedValue = threadLocal.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        threadLocal.set(typedValue2);
        return typedValue2;
    }

    /* renamed from: k */
    private static ColorStateList m3005k(Resources resources, int i6, Resources.Theme theme) {
        if (m3006l(resources, i6)) {
            return null;
        }
        try {
            return C0512c.m2948a(resources, resources.getXml(i6), theme);
        } catch (Exception e6) {
            Log.w("ResourcesCompat", "Failed to inflate ColorStateList, leaving it to the framework", e6);
            return null;
        }
    }

    /* renamed from: l */
    private static boolean m3006l(Resources resources, int i6) {
        TypedValue m3004j = m3004j();
        resources.getValue(i6, m3004j, true);
        int i7 = m3004j.type;
        return i7 >= 28 && i7 <= 31;
    }

    /* renamed from: m */
    private static Typeface m3007m(Context context, int i6, TypedValue typedValue, int i7, e eVar, Handler handler, boolean z5, boolean z6) {
        Resources resources = context.getResources();
        resources.getValue(i6, typedValue, true);
        Typeface m3008n = m3008n(context, resources, typedValue, i6, i7, eVar, handler, z5, z6);
        if (m3008n != null || eVar != null || z6) {
            return m3008n;
        }
        throw new Resources.NotFoundException("Font resource ID #0x" + Integer.toHexString(i6) + " could not be retrieved.");
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00aa  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static android.graphics.Typeface m3008n(android.content.Context r17, android.content.res.Resources r18, android.util.TypedValue r19, int r20, int r21, androidx.core.content.res.C0517h.e r22, android.os.Handler r23, boolean r24, boolean r25) {
        /*
            r0 = r18
            r1 = r19
            r4 = r20
            r11 = r22
            r12 = r23
            java.lang.String r13 = "ResourcesCompat"
            java.lang.CharSequence r2 = r1.string
            if (r2 == 0) goto Lae
            java.lang.String r14 = r2.toString()
            java.lang.String r2 = "res/"
            boolean r2 = r14.startsWith(r2)
            r15 = -3
            r16 = 0
            if (r2 != 0) goto L25
            if (r11 == 0) goto L24
            r11.m3018c(r15, r12)
        L24:
            return r16
        L25:
            int r2 = r1.assetCookie
            r7 = r21
            android.graphics.Typeface r2 = androidx.core.graphics.C0562g.m3192f(r0, r4, r14, r2, r7)
            if (r2 == 0) goto L35
            if (r11 == 0) goto L34
            r11.m3019d(r2, r12)
        L34:
            return r2
        L35:
            if (r25 == 0) goto L38
            return r16
        L38:
            java.lang.String r2 = r14.toLowerCase()     // Catch: java.io.IOException -> L8a org.xmlpull.v1.XmlPullParserException -> L93
            java.lang.String r3 = ".xml"
            boolean r2 = r2.endsWith(r3)     // Catch: java.io.IOException -> L8a org.xmlpull.v1.XmlPullParserException -> L93
            if (r2 == 0) goto L6f
            android.content.res.XmlResourceParser r2 = r0.getXml(r4)     // Catch: java.io.IOException -> L8a org.xmlpull.v1.XmlPullParserException -> L93
            androidx.core.content.res.e$b r2 = androidx.core.content.res.C0514e.m2969b(r2, r0)     // Catch: java.io.IOException -> L8a org.xmlpull.v1.XmlPullParserException -> L93
            if (r2 != 0) goto L59
            java.lang.String r0 = "Failed to find font-family tag"
            android.util.Log.e(r13, r0)     // Catch: java.io.IOException -> L8a org.xmlpull.v1.XmlPullParserException -> L93
            if (r11 == 0) goto L58
            r11.m3018c(r15, r12)     // Catch: java.io.IOException -> L8a org.xmlpull.v1.XmlPullParserException -> L93
        L58:
            return r16
        L59:
            int r6 = r1.assetCookie     // Catch: java.io.IOException -> L8a org.xmlpull.v1.XmlPullParserException -> L93
            r1 = r17
            r3 = r18
            r4 = r20
            r5 = r14
            r7 = r21
            r8 = r22
            r9 = r23
            r10 = r24
            android.graphics.Typeface r0 = androidx.core.graphics.C0562g.m3189c(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)     // Catch: java.io.IOException -> L8a org.xmlpull.v1.XmlPullParserException -> L93
            return r0
        L6f:
            int r5 = r1.assetCookie     // Catch: java.io.IOException -> L8a org.xmlpull.v1.XmlPullParserException -> L93
            r1 = r17
            r2 = r18
            r3 = r20
            r4 = r14
            r6 = r21
            android.graphics.Typeface r0 = androidx.core.graphics.C0562g.m3190d(r1, r2, r3, r4, r5, r6)     // Catch: java.io.IOException -> L8a org.xmlpull.v1.XmlPullParserException -> L93
            if (r11 == 0) goto L89
            if (r0 == 0) goto L86
            r11.m3019d(r0, r12)     // Catch: java.io.IOException -> L8a org.xmlpull.v1.XmlPullParserException -> L93
            goto L89
        L86:
            r11.m3018c(r15, r12)     // Catch: java.io.IOException -> L8a org.xmlpull.v1.XmlPullParserException -> L93
        L89:
            return r0
        L8a:
            r0 = move-exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Failed to read xml resource "
            goto L9b
        L93:
            r0 = move-exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Failed to parse xml resource "
        L9b:
            r1.append(r2)
            r1.append(r14)
            java.lang.String r1 = r1.toString()
            android.util.Log.e(r13, r1, r0)
            if (r11 == 0) goto Lad
            r11.m3018c(r15, r12)
        Lad:
            return r16
        Lae:
            android.content.res.Resources$NotFoundException r2 = new android.content.res.Resources$NotFoundException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r5 = "Resource \""
            r3.append(r5)
            java.lang.String r0 = r0.getResourceName(r4)
            r3.append(r0)
            java.lang.String r0 = "\" ("
            r3.append(r0)
            java.lang.String r0 = java.lang.Integer.toHexString(r20)
            r3.append(r0)
            java.lang.String r0 = ") is not a Font: "
            r3.append(r0)
            r3.append(r1)
            java.lang.String r0 = r3.toString()
            r2.<init>(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.res.C0517h.m3008n(android.content.Context, android.content.res.Resources, android.util.TypedValue, int, int, androidx.core.content.res.h$e, android.os.Handler, boolean, boolean):android.graphics.Typeface");
    }
}
