package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.C0372d;
import androidx.constraintlayout.core.widgets.C0394b;
import androidx.constraintlayout.core.widgets.C0396d;
import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: androidx.constraintlayout.core.widgets.analyzer.m */
/* loaded from: classes.dex */
public class C0393m {

    /* renamed from: g */
    static int f1889g;

    /* renamed from: b */
    int f1891b;

    /* renamed from: d */
    int f1893d;

    /* renamed from: a */
    ArrayList<ConstraintWidget> f1890a = new ArrayList<>();

    /* renamed from: c */
    boolean f1892c = false;

    /* renamed from: e */
    ArrayList<a> f1894e = null;

    /* renamed from: f */
    private int f1895f = -1;

    /* renamed from: androidx.constraintlayout.core.widgets.analyzer.m$a */
    class a {

        /* renamed from: a */
        WeakReference<ConstraintWidget> f1896a;

        /* renamed from: b */
        int f1897b;

        /* renamed from: c */
        int f1898c;

        /* renamed from: d */
        int f1899d;

        /* renamed from: e */
        int f1900e;

        /* renamed from: f */
        int f1901f;

        /* renamed from: g */
        int f1902g;

        public a(ConstraintWidget constraintWidget, C0372d c0372d, int i6) {
            this.f1896a = new WeakReference<>(constraintWidget);
            this.f1897b = c0372d.m1634x(constraintWidget.f1747Q);
            this.f1898c = c0372d.m1634x(constraintWidget.f1749R);
            this.f1899d = c0372d.m1634x(constraintWidget.f1751S);
            this.f1900e = c0372d.m1634x(constraintWidget.f1753T);
            this.f1901f = c0372d.m1634x(constraintWidget.f1755U);
            this.f1902g = i6;
        }
    }

    public C0393m(int i6) {
        int i7 = f1889g;
        f1889g = i7 + 1;
        this.f1891b = i7;
        this.f1893d = i6;
    }

    /* renamed from: e */
    private String m1872e() {
        int i6 = this.f1893d;
        return i6 == 0 ? "Horizontal" : i6 == 1 ? "Vertical" : i6 == 2 ? "Both" : "Unknown";
    }

    /* renamed from: j */
    private int m1873j(C0372d c0372d, ArrayList<ConstraintWidget> arrayList, int i6) {
        int m1634x;
        ConstraintAnchor constraintAnchor;
        C0396d c0396d = (C0396d) arrayList.get(0).m1705M();
        c0372d.m1616D();
        c0396d.mo1745g(c0372d, false);
        for (int i7 = 0; i7 < arrayList.size(); i7++) {
            arrayList.get(i7).mo1745g(c0372d, false);
        }
        if (i6 == 0 && c0396d.f1936g1 > 0) {
            C0394b.m1883b(c0396d, c0372d, arrayList, 0);
        }
        if (i6 == 1 && c0396d.f1937h1 > 0) {
            C0394b.m1883b(c0396d, c0372d, arrayList, 1);
        }
        try {
            c0372d.m1635z();
        } catch (Exception e6) {
            e6.printStackTrace();
        }
        this.f1894e = new ArrayList<>();
        for (int i8 = 0; i8 < arrayList.size(); i8++) {
            this.f1894e.add(new a(arrayList.get(i8), c0372d, i6));
        }
        if (i6 == 0) {
            m1634x = c0372d.m1634x(c0396d.f1747Q);
            constraintAnchor = c0396d.f1751S;
        } else {
            m1634x = c0372d.m1634x(c0396d.f1749R);
            constraintAnchor = c0396d.f1753T;
        }
        int m1634x2 = c0372d.m1634x(constraintAnchor);
        c0372d.m1616D();
        return m1634x2 - m1634x;
    }

    /* renamed from: a */
    public boolean m1874a(ConstraintWidget constraintWidget) {
        if (this.f1890a.contains(constraintWidget)) {
            return false;
        }
        this.f1890a.add(constraintWidget);
        return true;
    }

    /* renamed from: b */
    public void m1875b(ArrayList<C0393m> arrayList) {
        int size = this.f1890a.size();
        if (this.f1895f != -1 && size > 0) {
            for (int i6 = 0; i6 < arrayList.size(); i6++) {
                C0393m c0393m = arrayList.get(i6);
                if (this.f1895f == c0393m.f1891b) {
                    m1879g(this.f1893d, c0393m);
                }
            }
        }
        if (size == 0) {
            arrayList.remove(this);
        }
    }

    /* renamed from: c */
    public int m1876c() {
        return this.f1891b;
    }

    /* renamed from: d */
    public int m1877d() {
        return this.f1893d;
    }

    /* renamed from: f */
    public int m1878f(C0372d c0372d, int i6) {
        if (this.f1890a.size() == 0) {
            return 0;
        }
        return m1873j(c0372d, this.f1890a, i6);
    }

    /* renamed from: g */
    public void m1879g(int i6, C0393m c0393m) {
        Iterator<ConstraintWidget> it = this.f1890a.iterator();
        while (it.hasNext()) {
            ConstraintWidget next = it.next();
            c0393m.m1874a(next);
            int m1876c = c0393m.m1876c();
            if (i6 == 0) {
                next.f1752S0 = m1876c;
            } else {
                next.f1754T0 = m1876c;
            }
        }
        this.f1895f = c0393m.f1891b;
    }

    /* renamed from: h */
    public void m1880h(boolean z5) {
        this.f1892c = z5;
    }

    /* renamed from: i */
    public void m1881i(int i6) {
        this.f1893d = i6;
    }

    public String toString() {
        String str = m1872e() + " [" + this.f1891b + "] <";
        Iterator<ConstraintWidget> it = this.f1890a.iterator();
        while (it.hasNext()) {
            str = str + " " + it.next().m1788v();
        }
        return str + " >";
    }
}
