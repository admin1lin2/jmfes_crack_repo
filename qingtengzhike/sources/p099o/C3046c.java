package p099o;

import androidx.constraintlayout.core.C0371c;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import java.util.ArrayList;

/* renamed from: o.c */
/* loaded from: classes.dex */
public class C3046c extends ConstraintWidget {

    /* renamed from: V0 */
    public ArrayList<ConstraintWidget> f13171V0 = new ArrayList<>();

    /* renamed from: c */
    public void m15283c(ConstraintWidget constraintWidget) {
        this.f13171V0.add(constraintWidget);
        if (constraintWidget.m1705M() != null) {
            ((C3046c) constraintWidget.m1705M()).m15285x1(constraintWidget);
        }
        constraintWidget.m1747g1(this);
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    /* renamed from: v0 */
    public void mo1789v0() {
        this.f13171V0.clear();
        super.mo1789v0();
    }

    /* renamed from: v1 */
    public ArrayList<ConstraintWidget> m15284v1() {
        return this.f13171V0;
    }

    /* renamed from: w1 */
    public void mo1918w1() {
        ArrayList<ConstraintWidget> arrayList = this.f13171V0;
        if (arrayList == null) {
            return;
        }
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            ConstraintWidget constraintWidget = this.f13171V0.get(i6);
            if (constraintWidget instanceof C3046c) {
                ((C3046c) constraintWidget).mo1918w1();
            }
        }
    }

    /* renamed from: x1 */
    public void m15285x1(ConstraintWidget constraintWidget) {
        this.f13171V0.remove(constraintWidget);
        constraintWidget.mo1789v0();
    }

    /* renamed from: y1 */
    public void m15286y1() {
        this.f13171V0.clear();
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    /* renamed from: z0 */
    public void mo1797z0(C0371c c0371c) {
        super.mo1797z0(c0371c);
        int size = this.f13171V0.size();
        for (int i6 = 0; i6 < size; i6++) {
            this.f13171V0.get(i6).mo1797z0(c0371c);
        }
    }
}
