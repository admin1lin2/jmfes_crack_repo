package androidx.appcompat.widget;

import android.R;
import android.graphics.Insets;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import androidx.core.graphics.drawable.C0537a;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: androidx.appcompat.widget.q1 */
/* loaded from: classes.dex */
public class C0327q1 {

    /* renamed from: a */
    private static final int[] f1509a = {R.attr.state_checked};

    /* renamed from: b */
    private static final int[] f1510b = new int[0];

    /* renamed from: c */
    public static final Rect f1511c = new Rect();

    /* renamed from: androidx.appcompat.widget.q1$a */
    static class a {

        /* renamed from: a */
        private static final boolean f1512a;

        /* renamed from: b */
        private static final Method f1513b;

        /* renamed from: c */
        private static final Field f1514c;

        /* renamed from: d */
        private static final Field f1515d;

        /* renamed from: e */
        private static final Field f1516e;

        /* renamed from: f */
        private static final Field f1517f;

        /* JADX WARN: Removed duplicated region for block: B:14:0x0057  */
        /* JADX WARN: Removed duplicated region for block: B:17:0x0064  */
        static {
            /*
                r0 = 1
                r1 = 0
                r2 = 0
                java.lang.String r3 = "android.graphics.Insets"
                java.lang.Class r3 = java.lang.Class.forName(r3)     // Catch: java.lang.NoSuchFieldException -> L44 java.lang.ClassNotFoundException -> L49 java.lang.NoSuchMethodException -> L4e
                java.lang.Class<android.graphics.drawable.Drawable> r4 = android.graphics.drawable.Drawable.class
                java.lang.String r5 = "getOpticalInsets"
                java.lang.Class[] r6 = new java.lang.Class[r2]     // Catch: java.lang.NoSuchFieldException -> L44 java.lang.ClassNotFoundException -> L49 java.lang.NoSuchMethodException -> L4e
                java.lang.reflect.Method r4 = r4.getMethod(r5, r6)     // Catch: java.lang.NoSuchFieldException -> L44 java.lang.ClassNotFoundException -> L49 java.lang.NoSuchMethodException -> L4e
                java.lang.String r5 = "left"
                java.lang.reflect.Field r5 = r3.getField(r5)     // Catch: java.lang.NoSuchFieldException -> L3b java.lang.ClassNotFoundException -> L3e java.lang.NoSuchMethodException -> L41
                java.lang.String r6 = "top"
                java.lang.reflect.Field r6 = r3.getField(r6)     // Catch: java.lang.NoSuchFieldException -> L32 java.lang.ClassNotFoundException -> L35 java.lang.NoSuchMethodException -> L38
                java.lang.String r7 = "right"
                java.lang.reflect.Field r7 = r3.getField(r7)     // Catch: java.lang.Throwable -> L2f
                java.lang.String r8 = "bottom"
                java.lang.reflect.Field r3 = r3.getField(r8)     // Catch: java.lang.Throwable -> L2d
                r8 = 1
                goto L55
            L2d:
                goto L53
            L2f:
                r7 = r1
                goto L53
            L32:
                r6 = r1
                goto L52
            L35:
                r6 = r1
                goto L52
            L38:
                r6 = r1
                goto L52
            L3b:
                r5 = r1
                goto L47
            L3e:
                r5 = r1
                goto L4c
            L41:
                r5 = r1
                goto L51
            L44:
                r4 = r1
                r5 = r4
            L47:
                r6 = r5
                goto L52
            L49:
                r4 = r1
                r5 = r4
            L4c:
                r6 = r5
                goto L52
            L4e:
                r4 = r1
                r5 = r4
            L51:
                r6 = r5
            L52:
                r7 = r6
            L53:
                r3 = r1
                r8 = 0
            L55:
                if (r8 == 0) goto L64
                androidx.appcompat.widget.C0327q1.a.f1513b = r4
                androidx.appcompat.widget.C0327q1.a.f1514c = r5
                androidx.appcompat.widget.C0327q1.a.f1515d = r6
                androidx.appcompat.widget.C0327q1.a.f1516e = r7
                androidx.appcompat.widget.C0327q1.a.f1517f = r3
                androidx.appcompat.widget.C0327q1.a.f1512a = r0
                goto L70
            L64:
                androidx.appcompat.widget.C0327q1.a.f1513b = r1
                androidx.appcompat.widget.C0327q1.a.f1514c = r1
                androidx.appcompat.widget.C0327q1.a.f1515d = r1
                androidx.appcompat.widget.C0327q1.a.f1516e = r1
                androidx.appcompat.widget.C0327q1.a.f1517f = r1
                androidx.appcompat.widget.C0327q1.a.f1512a = r2
            L70:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.C0327q1.a.<clinit>():void");
        }

        /* renamed from: a */
        static Rect m1421a(Drawable drawable) {
            if (Build.VERSION.SDK_INT < 29 && f1512a) {
                try {
                    Object invoke = f1513b.invoke(drawable, new Object[0]);
                    if (invoke != null) {
                        return new Rect(f1514c.getInt(invoke), f1515d.getInt(invoke), f1516e.getInt(invoke), f1517f.getInt(invoke));
                    }
                } catch (IllegalAccessException | InvocationTargetException unused) {
                }
            }
            return C0327q1.f1511c;
        }
    }

    /* renamed from: androidx.appcompat.widget.q1$b */
    static class b {
        /* renamed from: a */
        static Insets m1422a(Drawable drawable) {
            Insets opticalInsets;
            opticalInsets = drawable.getOpticalInsets();
            return opticalInsets;
        }
    }

    /* renamed from: a */
    public static boolean m1416a(Drawable drawable) {
        return true;
    }

    /* renamed from: b */
    static void m1417b(Drawable drawable) {
        String name = drawable.getClass().getName();
        int i6 = Build.VERSION.SDK_INT;
        if (!(i6 == 21 && "android.graphics.drawable.VectorDrawable".equals(name)) && (i6 < 29 || i6 >= 31 || !"android.graphics.drawable.ColorStateListDrawable".equals(name))) {
            return;
        }
        m1418c(drawable);
    }

    /* renamed from: c */
    private static void m1418c(Drawable drawable) {
        int[] state = drawable.getState();
        if (state == null || state.length == 0) {
            drawable.setState(f1509a);
        } else {
            drawable.setState(f1510b);
        }
        drawable.setState(state);
    }

    /* renamed from: d */
    public static Rect m1419d(Drawable drawable) {
        int i6;
        int i7;
        int i8;
        int i9;
        if (Build.VERSION.SDK_INT < 29) {
            return a.m1421a(C0537a.m3113q(drawable));
        }
        Insets m1422a = b.m1422a(drawable);
        i6 = m1422a.left;
        i7 = m1422a.top;
        i8 = m1422a.right;
        i9 = m1422a.bottom;
        return new Rect(i6, i7, i8, i9);
    }

    /* renamed from: e */
    public static PorterDuff.Mode m1420e(int i6, PorterDuff.Mode mode) {
        if (i6 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i6 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i6 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i6) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }
}
