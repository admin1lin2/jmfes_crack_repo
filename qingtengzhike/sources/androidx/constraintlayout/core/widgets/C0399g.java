package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.C0372d;
import androidx.constraintlayout.core.widgets.ConstraintWidget;

/* renamed from: androidx.constraintlayout.core.widgets.g */
/* loaded from: classes.dex */
public class C0399g {

    /* renamed from: a */
    static boolean[] f2008a = new boolean[3];

    /* renamed from: a */
    static void m1987a(C0396d c0396d, C0372d c0372d, ConstraintWidget constraintWidget) {
        constraintWidget.f1799t = -1;
        constraintWidget.f1801u = -1;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = c0396d.f1764b0[0];
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        if (dimensionBehaviour != dimensionBehaviour2 && constraintWidget.f1764b0[0] == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
            int i6 = constraintWidget.f1747Q.f1709g;
            int m1727Y = c0396d.m1727Y() - constraintWidget.f1751S.f1709g;
            ConstraintAnchor constraintAnchor = constraintWidget.f1747Q;
            constraintAnchor.f1711i = c0372d.m1630q(constraintAnchor);
            ConstraintAnchor constraintAnchor2 = constraintWidget.f1751S;
            constraintAnchor2.f1711i = c0372d.m1630q(constraintAnchor2);
            c0372d.m1621f(constraintWidget.f1747Q.f1711i, i6);
            c0372d.m1621f(constraintWidget.f1751S.f1711i, m1727Y);
            constraintWidget.f1799t = 2;
            constraintWidget.m1716S0(i6, m1727Y);
        }
        if (c0396d.f1764b0[1] == dimensionBehaviour2 || constraintWidget.f1764b0[1] != ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
            return;
        }
        int i7 = constraintWidget.f1749R.f1709g;
        int m1796z = c0396d.m1796z() - constraintWidget.f1753T.f1709g;
        ConstraintAnchor constraintAnchor3 = constraintWidget.f1749R;
        constraintAnchor3.f1711i = c0372d.m1630q(constraintAnchor3);
        ConstraintAnchor constraintAnchor4 = constraintWidget.f1753T;
        constraintAnchor4.f1711i = c0372d.m1630q(constraintAnchor4);
        c0372d.m1621f(constraintWidget.f1749R.f1711i, i7);
        c0372d.m1621f(constraintWidget.f1753T.f1711i, m1796z);
        if (constraintWidget.f1788n0 > 0 || constraintWidget.m1725X() == 8) {
            ConstraintAnchor constraintAnchor5 = constraintWidget.f1755U;
            constraintAnchor5.f1711i = c0372d.m1630q(constraintAnchor5);
            c0372d.m1621f(constraintWidget.f1755U.f1711i, constraintWidget.f1788n0 + i7);
        }
        constraintWidget.f1801u = 2;
        constraintWidget.m1754j1(i7, m1796z);
    }

    /* renamed from: b */
    public static final boolean m1988b(int i6, int i7) {
        return (i6 & i7) == i7;
    }
}
