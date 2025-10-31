package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.view.C0664b1;
import p014c.C1367j;

/* renamed from: androidx.appcompat.widget.d */
/* loaded from: classes.dex */
class C0273d {

    /* renamed from: a */
    private final View f1366a;

    /* renamed from: d */
    private C0304k2 f1369d;

    /* renamed from: e */
    private C0304k2 f1370e;

    /* renamed from: f */
    private C0304k2 f1371f;

    /* renamed from: c */
    private int f1368c = -1;

    /* renamed from: b */
    private final C0285g f1367b = C0285g.m1217b();

    C0273d(View view) {
        this.f1366a = view;
    }

    /* renamed from: a */
    private boolean m1170a(Drawable drawable) {
        if (this.f1371f == null) {
            this.f1371f = new C0304k2();
        }
        C0304k2 c0304k2 = this.f1371f;
        c0304k2.m1304a();
        ColorStateList m3637u = C0664b1.m3637u(this.f1366a);
        if (m3637u != null) {
            c0304k2.f1456d = true;
            c0304k2.f1453a = m3637u;
        }
        PorterDuff.Mode m3639v = C0664b1.m3639v(this.f1366a);
        if (m3639v != null) {
            c0304k2.f1455c = true;
            c0304k2.f1454b = m3639v;
        }
        if (!c0304k2.f1456d && !c0304k2.f1455c) {
            return false;
        }
        C0285g.m1220i(drawable, c0304k2, this.f1366a.getDrawableState());
        return true;
    }

    /* renamed from: k */
    private boolean m1171k() {
        int i6 = Build.VERSION.SDK_INT;
        return i6 > 21 ? this.f1369d != null : i6 == 21;
    }

    /* renamed from: b */
    void m1172b() {
        Drawable background = this.f1366a.getBackground();
        if (background != null) {
            if (m1171k() && m1170a(background)) {
                return;
            }
            C0304k2 c0304k2 = this.f1370e;
            if (c0304k2 != null) {
                C0285g.m1220i(background, c0304k2, this.f1366a.getDrawableState());
                return;
            }
            C0304k2 c0304k22 = this.f1369d;
            if (c0304k22 != null) {
                C0285g.m1220i(background, c0304k22, this.f1366a.getDrawableState());
            }
        }
    }

    /* renamed from: c */
    ColorStateList m1173c() {
        C0304k2 c0304k2 = this.f1370e;
        if (c0304k2 != null) {
            return c0304k2.f1453a;
        }
        return null;
    }

    /* renamed from: d */
    PorterDuff.Mode m1174d() {
        C0304k2 c0304k2 = this.f1370e;
        if (c0304k2 != null) {
            return c0304k2.f1454b;
        }
        return null;
    }

    /* renamed from: e */
    void m1175e(AttributeSet attributeSet, int i6) {
        Context context = this.f1366a.getContext();
        int[] iArr = C1367j.ViewBackgroundHelper;
        C0312m2 m1332v = C0312m2.m1332v(context, attributeSet, iArr, i6, 0);
        View view = this.f1366a;
        C0664b1.m3634s0(view, view.getContext(), iArr, attributeSet, m1332v.m1350r(), i6, 0);
        try {
            int i7 = C1367j.ViewBackgroundHelper_android_background;
            if (m1332v.m1351s(i7)) {
                this.f1368c = m1332v.m1346n(i7, -1);
                ColorStateList m1223f = this.f1367b.m1223f(this.f1366a.getContext(), this.f1368c);
                if (m1223f != null) {
                    m1178h(m1223f);
                }
            }
            int i8 = C1367j.ViewBackgroundHelper_backgroundTint;
            if (m1332v.m1351s(i8)) {
                C0664b1.m3648z0(this.f1366a, m1332v.m1335c(i8));
            }
            int i9 = C1367j.ViewBackgroundHelper_backgroundTintMode;
            if (m1332v.m1351s(i9)) {
                C0664b1.m3550A0(this.f1366a, C0327q1.m1420e(m1332v.m1343k(i9, -1), null));
            }
        } finally {
            m1332v.m1352w();
        }
    }

    /* renamed from: f */
    void m1176f(Drawable drawable) {
        this.f1368c = -1;
        m1178h(null);
        m1172b();
    }

    /* renamed from: g */
    void m1177g(int i6) {
        this.f1368c = i6;
        C0285g c0285g = this.f1367b;
        m1178h(c0285g != null ? c0285g.m1223f(this.f1366a.getContext(), i6) : null);
        m1172b();
    }

    /* renamed from: h */
    void m1178h(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.f1369d == null) {
                this.f1369d = new C0304k2();
            }
            C0304k2 c0304k2 = this.f1369d;
            c0304k2.f1453a = colorStateList;
            c0304k2.f1456d = true;
        } else {
            this.f1369d = null;
        }
        m1172b();
    }

    /* renamed from: i */
    void m1179i(ColorStateList colorStateList) {
        if (this.f1370e == null) {
            this.f1370e = new C0304k2();
        }
        C0304k2 c0304k2 = this.f1370e;
        c0304k2.f1453a = colorStateList;
        c0304k2.f1456d = true;
        m1172b();
    }

    /* renamed from: j */
    void m1180j(PorterDuff.Mode mode) {
        if (this.f1370e == null) {
            this.f1370e = new C0304k2();
        }
        C0304k2 c0304k2 = this.f1370e;
        c0304k2.f1454b = mode;
        c0304k2.f1455c = true;
        m1172b();
    }
}
