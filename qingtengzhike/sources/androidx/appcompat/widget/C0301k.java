package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.core.view.C0664b1;
import androidx.core.widget.C0819k;
import p014c.C1367j;
import p022d.C2348a;

/* renamed from: androidx.appcompat.widget.k */
/* loaded from: classes.dex */
public class C0301k {

    /* renamed from: a */
    private final ImageView f1448a;

    /* renamed from: b */
    private C0304k2 f1449b;

    /* renamed from: c */
    private C0304k2 f1450c;

    /* renamed from: d */
    private C0304k2 f1451d;

    /* renamed from: e */
    private int f1452e = 0;

    public C0301k(ImageView imageView) {
        this.f1448a = imageView;
    }

    /* renamed from: a */
    private boolean m1291a(Drawable drawable) {
        if (this.f1451d == null) {
            this.f1451d = new C0304k2();
        }
        C0304k2 c0304k2 = this.f1451d;
        c0304k2.m1304a();
        ColorStateList m4243a = C0819k.m4243a(this.f1448a);
        if (m4243a != null) {
            c0304k2.f1456d = true;
            c0304k2.f1453a = m4243a;
        }
        PorterDuff.Mode m4244b = C0819k.m4244b(this.f1448a);
        if (m4244b != null) {
            c0304k2.f1455c = true;
            c0304k2.f1454b = m4244b;
        }
        if (!c0304k2.f1456d && !c0304k2.f1455c) {
            return false;
        }
        C0285g.m1220i(drawable, c0304k2, this.f1448a.getDrawableState());
        return true;
    }

    /* renamed from: l */
    private boolean m1292l() {
        int i6 = Build.VERSION.SDK_INT;
        return i6 > 21 ? this.f1449b != null : i6 == 21;
    }

    /* renamed from: b */
    void m1293b() {
        if (this.f1448a.getDrawable() != null) {
            this.f1448a.getDrawable().setLevel(this.f1452e);
        }
    }

    /* renamed from: c */
    void m1294c() {
        Drawable drawable = this.f1448a.getDrawable();
        if (drawable != null) {
            C0327q1.m1417b(drawable);
        }
        if (drawable != null) {
            if (m1292l() && m1291a(drawable)) {
                return;
            }
            C0304k2 c0304k2 = this.f1450c;
            if (c0304k2 != null) {
                C0285g.m1220i(drawable, c0304k2, this.f1448a.getDrawableState());
                return;
            }
            C0304k2 c0304k22 = this.f1449b;
            if (c0304k22 != null) {
                C0285g.m1220i(drawable, c0304k22, this.f1448a.getDrawableState());
            }
        }
    }

    /* renamed from: d */
    ColorStateList m1295d() {
        C0304k2 c0304k2 = this.f1450c;
        if (c0304k2 != null) {
            return c0304k2.f1453a;
        }
        return null;
    }

    /* renamed from: e */
    PorterDuff.Mode m1296e() {
        C0304k2 c0304k2 = this.f1450c;
        if (c0304k2 != null) {
            return c0304k2.f1454b;
        }
        return null;
    }

    /* renamed from: f */
    boolean m1297f() {
        return !(this.f1448a.getBackground() instanceof RippleDrawable);
    }

    /* renamed from: g */
    public void m1298g(AttributeSet attributeSet, int i6) {
        int m1346n;
        Context context = this.f1448a.getContext();
        int[] iArr = C1367j.AppCompatImageView;
        C0312m2 m1332v = C0312m2.m1332v(context, attributeSet, iArr, i6, 0);
        ImageView imageView = this.f1448a;
        C0664b1.m3634s0(imageView, imageView.getContext(), iArr, attributeSet, m1332v.m1350r(), i6, 0);
        try {
            Drawable drawable = this.f1448a.getDrawable();
            if (drawable == null && (m1346n = m1332v.m1346n(C1367j.AppCompatImageView_srcCompat, -1)) != -1 && (drawable = C2348a.m12578b(this.f1448a.getContext(), m1346n)) != null) {
                this.f1448a.setImageDrawable(drawable);
            }
            if (drawable != null) {
                C0327q1.m1417b(drawable);
            }
            int i7 = C1367j.AppCompatImageView_tint;
            if (m1332v.m1351s(i7)) {
                C0819k.m4245c(this.f1448a, m1332v.m1335c(i7));
            }
            int i8 = C1367j.AppCompatImageView_tintMode;
            if (m1332v.m1351s(i8)) {
                C0819k.m4246d(this.f1448a, C0327q1.m1420e(m1332v.m1343k(i8, -1), null));
            }
        } finally {
            m1332v.m1352w();
        }
    }

    /* renamed from: h */
    void m1299h(Drawable drawable) {
        this.f1452e = drawable.getLevel();
    }

    /* renamed from: i */
    public void m1300i(int i6) {
        if (i6 != 0) {
            Drawable m12578b = C2348a.m12578b(this.f1448a.getContext(), i6);
            if (m12578b != null) {
                C0327q1.m1417b(m12578b);
            }
            this.f1448a.setImageDrawable(m12578b);
        } else {
            this.f1448a.setImageDrawable(null);
        }
        m1294c();
    }

    /* renamed from: j */
    void m1301j(ColorStateList colorStateList) {
        if (this.f1450c == null) {
            this.f1450c = new C0304k2();
        }
        C0304k2 c0304k2 = this.f1450c;
        c0304k2.f1453a = colorStateList;
        c0304k2.f1456d = true;
        m1294c();
    }

    /* renamed from: k */
    void m1302k(PorterDuff.Mode mode) {
        if (this.f1450c == null) {
            this.f1450c = new C0304k2();
        }
        C0304k2 c0304k2 = this.f1450c;
        c0304k2.f1454b = mode;
        c0304k2.f1455c = true;
        m1294c();
    }
}
