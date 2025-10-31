package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.C0372d;
import androidx.constraintlayout.core.widgets.ConstraintAnchor;

/* renamed from: androidx.constraintlayout.core.widgets.h */
/* loaded from: classes.dex */
public class C0400h extends C0401i {
    @Override // androidx.constraintlayout.core.widgets.C0401i
    /* renamed from: G1 */
    public void mo1953G1(int i6, int i7, int i8, int i9) {
        int m1992D1 = m1992D1() + m1993E1() + 0;
        int m1994F1 = m1994F1() + m1991C1() + 0;
        if (this.f13170W0 > 0) {
            m1992D1 += this.f13169V0[0].m1727Y();
            m1994F1 += this.f13169V0[0].m1796z();
        }
        int max = Math.max(m1701K(), m1992D1);
        int max2 = Math.max(m1699J(), m1994F1);
        if (i6 != 1073741824) {
            i7 = i6 == Integer.MIN_VALUE ? Math.min(max, i7) : i6 == 0 ? max : 0;
        }
        if (i8 != 1073741824) {
            i9 = i8 == Integer.MIN_VALUE ? Math.min(max2, i9) : i8 == 0 ? max2 : 0;
        }
        m1999L1(i7, i9);
        m1769o1(i7);
        m1712P0(i9);
        m1998K1(this.f13170W0 > 0);
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    /* renamed from: g */
    public void mo1745g(C0372d c0372d, boolean z5) {
        super.mo1745g(c0372d, z5);
        if (this.f13170W0 > 0) {
            ConstraintWidget constraintWidget = this.f13169V0[0];
            constraintWidget.m1791w0();
            ConstraintAnchor.Type type = ConstraintAnchor.Type.LEFT;
            constraintWidget.m1752j(type, this, type);
            ConstraintAnchor.Type type2 = ConstraintAnchor.Type.RIGHT;
            constraintWidget.m1752j(type2, this, type2);
            ConstraintAnchor.Type type3 = ConstraintAnchor.Type.TOP;
            constraintWidget.m1752j(type3, this, type3);
            ConstraintAnchor.Type type4 = ConstraintAnchor.Type.BOTTOM;
            constraintWidget.m1752j(type4, this, type4);
        }
    }
}
