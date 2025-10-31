package p099o;

import androidx.constraintlayout.core.widgets.C0396d;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.analyzer.C0387g;
import androidx.constraintlayout.core.widgets.analyzer.C0393m;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

/* renamed from: o.b */
/* loaded from: classes.dex */
public class C3045b extends ConstraintWidget implements InterfaceC3044a {

    /* renamed from: V0 */
    public ConstraintWidget[] f13169V0 = new ConstraintWidget[4];

    /* renamed from: W0 */
    public int f13170W0 = 0;

    /* renamed from: a */
    public void mo2007a(C0396d c0396d) {
    }

    @Override // p099o.InterfaceC3044a
    /* renamed from: b */
    public void mo15279b() {
        this.f13170W0 = 0;
        Arrays.fill(this.f13169V0, (Object) null);
    }

    @Override // p099o.InterfaceC3044a
    /* renamed from: c */
    public void mo15280c(ConstraintWidget constraintWidget) {
        if (constraintWidget == this || constraintWidget == null) {
            return;
        }
        int i6 = this.f13170W0 + 1;
        ConstraintWidget[] constraintWidgetArr = this.f13169V0;
        if (i6 > constraintWidgetArr.length) {
            this.f13169V0 = (ConstraintWidget[]) Arrays.copyOf(constraintWidgetArr, constraintWidgetArr.length * 2);
        }
        ConstraintWidget[] constraintWidgetArr2 = this.f13169V0;
        int i7 = this.f13170W0;
        constraintWidgetArr2[i7] = constraintWidget;
        this.f13170W0 = i7 + 1;
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    /* renamed from: n */
    public void mo1764n(ConstraintWidget constraintWidget, HashMap<ConstraintWidget, ConstraintWidget> hashMap) {
        super.mo1764n(constraintWidget, hashMap);
        C3045b c3045b = (C3045b) constraintWidget;
        this.f13170W0 = 0;
        int i6 = c3045b.f13170W0;
        for (int i7 = 0; i7 < i6; i7++) {
            mo15280c(hashMap.get(c3045b.f13169V0[i7]));
        }
    }

    /* renamed from: v1 */
    public void m15281v1(ArrayList<C0393m> arrayList, int i6, C0393m c0393m) {
        for (int i7 = 0; i7 < this.f13170W0; i7++) {
            c0393m.m1874a(this.f13169V0[i7]);
        }
        for (int i8 = 0; i8 < this.f13170W0; i8++) {
            C0387g.m1859a(this.f13169V0[i8], i6, arrayList, c0393m);
        }
    }

    /* renamed from: w1 */
    public int m15282w1(int i6) {
        int i7;
        int i8;
        for (int i9 = 0; i9 < this.f13170W0; i9++) {
            ConstraintWidget constraintWidget = this.f13169V0[i9];
            if (i6 == 0 && (i8 = constraintWidget.f1752S0) != -1) {
                return i8;
            }
            if (i6 == 1 && (i7 = constraintWidget.f1754T0) != -1) {
                return i7;
            }
        }
        return -1;
    }
}
