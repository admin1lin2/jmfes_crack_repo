package androidx.transition;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Build;
import android.util.Property;
import android.view.View;
import androidx.core.view.C0664b1;

/* renamed from: androidx.transition.b0 */
/* loaded from: classes.dex */
class C1203b0 {

    /* renamed from: a */
    private static final C1215h0 f5518a;

    /* renamed from: b */
    static final Property<View, Float> f5519b;

    /* renamed from: c */
    static final Property<View, Rect> f5520c;

    /* renamed from: androidx.transition.b0$a */
    class a extends Property<View, Float> {
        a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(View view) {
            return Float.valueOf(C1203b0.m6955c(view));
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, Float f6) {
            C1203b0.m6960h(view, f6.floatValue());
        }
    }

    /* renamed from: androidx.transition.b0$b */
    class b extends Property<View, Rect> {
        b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Rect get(View view) {
            return C0664b1.m3641w(view);
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, Rect rect) {
            C0664b1.m3552B0(view, rect);
        }
    }

    static {
        int i6 = Build.VERSION.SDK_INT;
        f5518a = i6 >= 29 ? new C1213g0() : i6 >= 23 ? new C1211f0() : i6 >= 22 ? new C1209e0() : new C1207d0();
        f5519b = new a(Float.class, "translationAlpha");
        f5520c = new b(Rect.class, "clipBounds");
    }

    /* renamed from: a */
    static void m6953a(View view) {
        f5518a.mo6969a(view);
    }

    /* renamed from: b */
    static InterfaceC1201a0 m6954b(View view) {
        return new C1235z(view);
    }

    /* renamed from: c */
    static float m6955c(View view) {
        return f5518a.mo6970c(view);
    }

    /* renamed from: d */
    static InterfaceC1219j0 m6956d(View view) {
        return new C1217i0(view);
    }

    /* renamed from: e */
    static void m6957e(View view) {
        f5518a.mo6971d(view);
    }

    /* renamed from: f */
    static void m6958f(View view, Matrix matrix) {
        f5518a.mo6975e(view, matrix);
    }

    /* renamed from: g */
    static void m6959g(View view, int i6, int i7, int i8, int i9) {
        f5518a.mo6979f(view, i6, i7, i8, i9);
    }

    /* renamed from: h */
    static void m6960h(View view, float f6) {
        f5518a.mo6972g(view, f6);
    }

    /* renamed from: i */
    static void m6961i(View view, int i6) {
        f5518a.mo6987h(view, i6);
    }

    /* renamed from: j */
    static void m6962j(View view, Matrix matrix) {
        f5518a.mo6976i(view, matrix);
    }

    /* renamed from: k */
    static void m6963k(View view, Matrix matrix) {
        f5518a.mo6977j(view, matrix);
    }
}
