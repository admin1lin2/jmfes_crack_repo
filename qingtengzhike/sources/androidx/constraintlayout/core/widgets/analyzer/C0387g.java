package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.C0398f;
import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import java.util.ArrayList;
import p099o.C3045b;

/* renamed from: androidx.constraintlayout.core.widgets.analyzer.g */
/* loaded from: classes.dex */
public class C0387g {
    /* renamed from: a */
    public static C0393m m1859a(ConstraintWidget constraintWidget, int i6, ArrayList<C0393m> arrayList, C0393m c0393m) {
        ConstraintAnchor constraintAnchor;
        int m15282w1;
        int i7 = i6 == 0 ? constraintWidget.f1752S0 : constraintWidget.f1754T0;
        if (i7 != -1 && (c0393m == null || i7 != c0393m.f1891b)) {
            int i8 = 0;
            while (true) {
                if (i8 >= arrayList.size()) {
                    break;
                }
                C0393m c0393m2 = arrayList.get(i8);
                if (c0393m2.m1876c() == i7) {
                    if (c0393m != null) {
                        c0393m.m1879g(i6, c0393m2);
                        arrayList.remove(c0393m);
                    }
                    c0393m = c0393m2;
                } else {
                    i8++;
                }
            }
        } else if (i7 != -1) {
            return c0393m;
        }
        if (c0393m == null) {
            if ((constraintWidget instanceof C3045b) && (m15282w1 = ((C3045b) constraintWidget).m15282w1(i6)) != -1) {
                int i9 = 0;
                while (true) {
                    if (i9 >= arrayList.size()) {
                        break;
                    }
                    C0393m c0393m3 = arrayList.get(i9);
                    if (c0393m3.m1876c() == m15282w1) {
                        c0393m = c0393m3;
                        break;
                    }
                    i9++;
                }
            }
            if (c0393m == null) {
                c0393m = new C0393m(i6);
            }
            arrayList.add(c0393m);
        }
        if (c0393m.m1874a(constraintWidget)) {
            if (constraintWidget instanceof C0398f) {
                C0398f c0398f = (C0398f) constraintWidget;
                c0398f.m1982v1().m1657c(c0398f.m1983w1() == 0 ? 1 : 0, arrayList, c0393m);
            }
            int m1876c = c0393m.m1876c();
            if (i6 == 0) {
                constraintWidget.f1752S0 = m1876c;
                constraintWidget.f1747Q.m1657c(i6, arrayList, c0393m);
                constraintAnchor = constraintWidget.f1751S;
            } else {
                constraintWidget.f1754T0 = m1876c;
                constraintWidget.f1749R.m1657c(i6, arrayList, c0393m);
                constraintWidget.f1755U.m1657c(i6, arrayList, c0393m);
                constraintAnchor = constraintWidget.f1753T;
            }
            constraintAnchor.m1657c(i6, arrayList, c0393m);
            constraintWidget.f1758X.m1657c(i6, arrayList, c0393m);
        }
        return c0393m;
    }

    /* renamed from: b */
    private static C0393m m1860b(ArrayList<C0393m> arrayList, int i6) {
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            C0393m c0393m = arrayList.get(i7);
            if (i6 == c0393m.f1891b) {
                return c0393m;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:210:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0392 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:233:0x038d  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean m1861c(androidx.constraintlayout.core.widgets.C0396d r16, androidx.constraintlayout.core.widgets.analyzer.C0382b.b r17) {
        /*
            Method dump skipped, instructions count: 921
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.C0387g.m1861c(androidx.constraintlayout.core.widgets.d, androidx.constraintlayout.core.widgets.analyzer.b$b):boolean");
    }

    /* renamed from: d */
    public static boolean m1862d(ConstraintWidget.DimensionBehaviour dimensionBehaviour, ConstraintWidget.DimensionBehaviour dimensionBehaviour2, ConstraintWidget.DimensionBehaviour dimensionBehaviour3, ConstraintWidget.DimensionBehaviour dimensionBehaviour4) {
        ConstraintWidget.DimensionBehaviour dimensionBehaviour5;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour6;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour7 = ConstraintWidget.DimensionBehaviour.FIXED;
        return (dimensionBehaviour3 == dimensionBehaviour7 || dimensionBehaviour3 == (dimensionBehaviour6 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) || (dimensionBehaviour3 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT && dimensionBehaviour != dimensionBehaviour6)) || (dimensionBehaviour4 == dimensionBehaviour7 || dimensionBehaviour4 == (dimensionBehaviour5 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) || (dimensionBehaviour4 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT && dimensionBehaviour2 != dimensionBehaviour5));
    }
}
