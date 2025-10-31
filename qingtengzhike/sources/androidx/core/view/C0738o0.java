package androidx.core.view;

import android.view.View;
import android.view.ViewParent;

/* renamed from: androidx.core.view.o0 */
/* loaded from: classes.dex */
public class C0738o0 {

    /* renamed from: a */
    private ViewParent f3488a;

    /* renamed from: b */
    private ViewParent f3489b;

    /* renamed from: c */
    private final View f3490c;

    /* renamed from: d */
    private boolean f3491d;

    /* renamed from: e */
    private int[] f3492e;

    public C0738o0(View view) {
        this.f3490c = view;
    }

    /* renamed from: g */
    private boolean m3995g(int i6, int i7, int i8, int i9, int[] iArr, int i10, int[] iArr2) {
        ViewParent m3996h;
        int i11;
        int i12;
        int[] iArr3;
        if (!m4007l() || (m3996h = m3996h(i10)) == null) {
            return false;
        }
        if (i6 == 0 && i7 == 0 && i8 == 0 && i9 == 0) {
            if (iArr != null) {
                iArr[0] = 0;
                iArr[1] = 0;
            }
            return false;
        }
        if (iArr != null) {
            this.f3490c.getLocationInWindow(iArr);
            i11 = iArr[0];
            i12 = iArr[1];
        } else {
            i11 = 0;
            i12 = 0;
        }
        if (iArr2 == null) {
            int[] m3997i = m3997i();
            m3997i[0] = 0;
            m3997i[1] = 0;
            iArr3 = m3997i;
        } else {
            iArr3 = iArr2;
        }
        C0627a3.m3384d(m3996h, this.f3490c, i6, i7, i8, i9, i10, iArr3);
        if (iArr != null) {
            this.f3490c.getLocationInWindow(iArr);
            iArr[0] = iArr[0] - i11;
            iArr[1] = iArr[1] - i12;
        }
        return true;
    }

    /* renamed from: h */
    private ViewParent m3996h(int i6) {
        if (i6 == 0) {
            return this.f3488a;
        }
        if (i6 != 1) {
            return null;
        }
        return this.f3489b;
    }

    /* renamed from: i */
    private int[] m3997i() {
        if (this.f3492e == null) {
            this.f3492e = new int[2];
        }
        return this.f3492e;
    }

    /* renamed from: n */
    private void m3998n(int i6, ViewParent viewParent) {
        if (i6 == 0) {
            this.f3488a = viewParent;
        } else {
            if (i6 != 1) {
                return;
            }
            this.f3489b = viewParent;
        }
    }

    /* renamed from: a */
    public boolean m3999a(float f6, float f7, boolean z5) {
        ViewParent m3996h;
        if (!m4007l() || (m3996h = m3996h(0)) == null) {
            return false;
        }
        return C0627a3.m3381a(m3996h, this.f3490c, f6, f7, z5);
    }

    /* renamed from: b */
    public boolean m4000b(float f6, float f7) {
        ViewParent m3996h;
        if (!m4007l() || (m3996h = m3996h(0)) == null) {
            return false;
        }
        return C0627a3.m3382b(m3996h, this.f3490c, f6, f7);
    }

    /* renamed from: c */
    public boolean m4001c(int i6, int i7, int[] iArr, int[] iArr2) {
        return m4002d(i6, i7, iArr, iArr2, 0);
    }

    /* renamed from: d */
    public boolean m4002d(int i6, int i7, int[] iArr, int[] iArr2, int i8) {
        ViewParent m3996h;
        int i9;
        int i10;
        if (!m4007l() || (m3996h = m3996h(i8)) == null) {
            return false;
        }
        if (i6 == 0 && i7 == 0) {
            if (iArr2 == null) {
                return false;
            }
            iArr2[0] = 0;
            iArr2[1] = 0;
            return false;
        }
        if (iArr2 != null) {
            this.f3490c.getLocationInWindow(iArr2);
            i9 = iArr2[0];
            i10 = iArr2[1];
        } else {
            i9 = 0;
            i10 = 0;
        }
        if (iArr == null) {
            iArr = m3997i();
        }
        iArr[0] = 0;
        iArr[1] = 0;
        C0627a3.m3383c(m3996h, this.f3490c, i6, i7, iArr, i8);
        if (iArr2 != null) {
            this.f3490c.getLocationInWindow(iArr2);
            iArr2[0] = iArr2[0] - i9;
            iArr2[1] = iArr2[1] - i10;
        }
        return (iArr[0] == 0 && iArr[1] == 0) ? false : true;
    }

    /* renamed from: e */
    public void m4003e(int i6, int i7, int i8, int i9, int[] iArr, int i10, int[] iArr2) {
        m3995g(i6, i7, i8, i9, iArr, i10, iArr2);
    }

    /* renamed from: f */
    public boolean m4004f(int i6, int i7, int i8, int i9, int[] iArr) {
        return m3995g(i6, i7, i8, i9, iArr, 0, null);
    }

    /* renamed from: j */
    public boolean m4005j() {
        return m4006k(0);
    }

    /* renamed from: k */
    public boolean m4006k(int i6) {
        return m3996h(i6) != null;
    }

    /* renamed from: l */
    public boolean m4007l() {
        return this.f3491d;
    }

    /* renamed from: m */
    public void m4008m(boolean z5) {
        if (this.f3491d) {
            C0664b1.m3590U0(this.f3490c);
        }
        this.f3491d = z5;
    }

    /* renamed from: o */
    public boolean m4009o(int i6) {
        return m4010p(i6, 0);
    }

    /* renamed from: p */
    public boolean m4010p(int i6, int i7) {
        if (m4006k(i7)) {
            return true;
        }
        if (!m4007l()) {
            return false;
        }
        View view = this.f3490c;
        for (ViewParent parent = this.f3490c.getParent(); parent != null; parent = parent.getParent()) {
            if (C0627a3.m3386f(parent, view, this.f3490c, i6, i7)) {
                m3998n(i7, parent);
                C0627a3.m3385e(parent, view, this.f3490c, i6, i7);
                return true;
            }
            if (parent instanceof View) {
                view = (View) parent;
            }
        }
        return false;
    }

    /* renamed from: q */
    public void m4011q() {
        m4012r(0);
    }

    /* renamed from: r */
    public void m4012r(int i6) {
        ViewParent m3996h = m3996h(i6);
        if (m3996h != null) {
            C0627a3.m3387g(m3996h, this.f3490c, i6);
            m3998n(i6, null);
        }
    }
}
