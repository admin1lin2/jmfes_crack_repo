package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.widgets.ConstraintWidget;
import java.util.ArrayList;

/* renamed from: androidx.constraintlayout.core.widgets.c */
/* loaded from: classes.dex */
public class C0395c {

    /* renamed from: a */
    protected ConstraintWidget f1904a;

    /* renamed from: b */
    protected ConstraintWidget f1905b;

    /* renamed from: c */
    protected ConstraintWidget f1906c;

    /* renamed from: d */
    protected ConstraintWidget f1907d;

    /* renamed from: e */
    protected ConstraintWidget f1908e;

    /* renamed from: f */
    protected ConstraintWidget f1909f;

    /* renamed from: g */
    protected ConstraintWidget f1910g;

    /* renamed from: h */
    protected ArrayList<ConstraintWidget> f1911h;

    /* renamed from: i */
    protected int f1912i;

    /* renamed from: j */
    protected int f1913j;

    /* renamed from: k */
    protected float f1914k = 0.0f;

    /* renamed from: l */
    int f1915l;

    /* renamed from: m */
    int f1916m;

    /* renamed from: n */
    int f1917n;

    /* renamed from: o */
    boolean f1918o;

    /* renamed from: p */
    private int f1919p;

    /* renamed from: q */
    private boolean f1920q;

    /* renamed from: r */
    protected boolean f1921r;

    /* renamed from: s */
    protected boolean f1922s;

    /* renamed from: t */
    protected boolean f1923t;

    /* renamed from: u */
    protected boolean f1924u;

    /* renamed from: v */
    private boolean f1925v;

    public C0395c(ConstraintWidget constraintWidget, int i6, boolean z5) {
        this.f1904a = constraintWidget;
        this.f1919p = i6;
        this.f1920q = z5;
    }

    /* renamed from: b */
    private void m1884b() {
        int i6 = this.f1919p * 2;
        ConstraintWidget constraintWidget = this.f1904a;
        this.f1918o = true;
        ConstraintWidget constraintWidget2 = constraintWidget;
        boolean z5 = false;
        while (!z5) {
            this.f1912i++;
            ConstraintWidget[] constraintWidgetArr = constraintWidget.f1746P0;
            int i7 = this.f1919p;
            ConstraintWidget constraintWidget3 = null;
            constraintWidgetArr[i7] = null;
            constraintWidget.f1744O0[i7] = null;
            if (constraintWidget.m1725X() != 8) {
                this.f1915l++;
                ConstraintWidget.DimensionBehaviour m1790w = constraintWidget.m1790w(this.f1919p);
                ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if (m1790w != dimensionBehaviour) {
                    this.f1916m += constraintWidget.m1693G(this.f1919p);
                }
                int m1660f = this.f1916m + constraintWidget.f1759Y[i6].m1660f();
                this.f1916m = m1660f;
                int i8 = i6 + 1;
                this.f1916m = m1660f + constraintWidget.f1759Y[i8].m1660f();
                int m1660f2 = this.f1917n + constraintWidget.f1759Y[i6].m1660f();
                this.f1917n = m1660f2;
                this.f1917n = m1660f2 + constraintWidget.f1759Y[i8].m1660f();
                if (this.f1905b == null) {
                    this.f1905b = constraintWidget;
                }
                this.f1907d = constraintWidget;
                ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = constraintWidget.f1764b0;
                int i9 = this.f1919p;
                if (dimensionBehaviourArr[i9] == dimensionBehaviour) {
                    int i10 = constraintWidget.f1809y[i9];
                    if (i10 == 0 || i10 == 3 || i10 == 2) {
                        this.f1913j++;
                        float f6 = constraintWidget.f1742N0[i9];
                        if (f6 > 0.0f) {
                            this.f1914k += f6;
                        }
                        if (m1885c(constraintWidget, i9)) {
                            if (f6 < 0.0f) {
                                this.f1921r = true;
                            } else {
                                this.f1922s = true;
                            }
                            if (this.f1911h == null) {
                                this.f1911h = new ArrayList<>();
                            }
                            this.f1911h.add(constraintWidget);
                        }
                        if (this.f1909f == null) {
                            this.f1909f = constraintWidget;
                        }
                        ConstraintWidget constraintWidget4 = this.f1910g;
                        if (constraintWidget4 != null) {
                            constraintWidget4.f1744O0[this.f1919p] = constraintWidget;
                        }
                        this.f1910g = constraintWidget;
                    }
                    if (this.f1919p != 0 ? !(constraintWidget.f1807x == 0 && constraintWidget.f1719C == 0 && constraintWidget.f1721D == 0) : !(constraintWidget.f1805w == 0 && constraintWidget.f1811z == 0 && constraintWidget.f1715A == 0)) {
                        this.f1918o = false;
                    }
                    if (constraintWidget.f1772f0 != 0.0f) {
                        this.f1918o = false;
                        this.f1924u = true;
                    }
                }
            }
            if (constraintWidget2 != constraintWidget) {
                constraintWidget2.f1746P0[this.f1919p] = constraintWidget;
            }
            ConstraintAnchor constraintAnchor = constraintWidget.f1759Y[i6 + 1].f1708f;
            if (constraintAnchor != null) {
                ConstraintWidget constraintWidget5 = constraintAnchor.f1706d;
                ConstraintAnchor constraintAnchor2 = constraintWidget5.f1759Y[i6].f1708f;
                if (constraintAnchor2 != null && constraintAnchor2.f1706d == constraintWidget) {
                    constraintWidget3 = constraintWidget5;
                }
            }
            if (constraintWidget3 == null) {
                constraintWidget3 = constraintWidget;
                z5 = true;
            }
            constraintWidget2 = constraintWidget;
            constraintWidget = constraintWidget3;
        }
        ConstraintWidget constraintWidget6 = this.f1905b;
        if (constraintWidget6 != null) {
            this.f1916m -= constraintWidget6.f1759Y[i6].m1660f();
        }
        ConstraintWidget constraintWidget7 = this.f1907d;
        if (constraintWidget7 != null) {
            this.f1916m -= constraintWidget7.f1759Y[i6 + 1].m1660f();
        }
        this.f1906c = constraintWidget;
        if (this.f1919p == 0 && this.f1920q) {
            this.f1908e = constraintWidget;
        } else {
            this.f1908e = this.f1904a;
        }
        this.f1923t = this.f1922s && this.f1921r;
    }

    /* renamed from: c */
    private static boolean m1885c(ConstraintWidget constraintWidget, int i6) {
        int i7;
        return constraintWidget.m1725X() != 8 && constraintWidget.f1764b0[i6] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && ((i7 = constraintWidget.f1809y[i6]) == 0 || i7 == 3);
    }

    /* renamed from: a */
    public void m1886a() {
        if (!this.f1925v) {
            m1884b();
        }
        this.f1925v = true;
    }
}
