package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseArray;
import androidx.constraintlayout.core.widgets.C0379a;
import androidx.constraintlayout.core.widgets.C0396d;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.widget.C0448b;
import androidx.constraintlayout.widget.ConstraintLayout;
import p099o.C3045b;

/* loaded from: classes.dex */
public class Barrier extends ConstraintHelper {

    /* renamed from: n */
    private int f2658n;

    /* renamed from: o */
    private int f2659o;

    /* renamed from: p */
    private C0379a f2660p;

    public Barrier(Context context) {
        super(context);
        super.setVisibility(8);
    }

    public Barrier(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        super.setVisibility(8);
    }

    public Barrier(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        super.setVisibility(8);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x000f, code lost:
    
        if (r6 == 6) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0019, code lost:
    
        if (r6 == 6) goto L6;
     */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m2543x(androidx.constraintlayout.core.widgets.ConstraintWidget r4, int r5, boolean r6) {
        /*
            r3 = this;
            r3.f2659o = r5
            r5 = 1
            r0 = 0
            r1 = 6
            r2 = 5
            if (r6 == 0) goto L12
            int r6 = r3.f2658n
            if (r6 != r2) goto Lf
        Lc:
            r3.f2659o = r5
            goto L1c
        Lf:
            if (r6 != r1) goto L1c
            goto L16
        L12:
            int r6 = r3.f2658n
            if (r6 != r2) goto L19
        L16:
            r3.f2659o = r0
            goto L1c
        L19:
            if (r6 != r1) goto L1c
            goto Lc
        L1c:
            boolean r5 = r4 instanceof androidx.constraintlayout.core.widgets.C0379a
            if (r5 == 0) goto L27
            androidx.constraintlayout.core.widgets.a r4 = (androidx.constraintlayout.core.widgets.C0379a) r4
            int r5 = r3.f2659o
            r4.m1802E1(r5)
        L27:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.Barrier.m2543x(androidx.constraintlayout.core.widgets.ConstraintWidget, int, boolean):void");
    }

    public boolean getAllowsGoneWidget() {
        return this.f2660p.m1805y1();
    }

    public int getMargin() {
        return this.f2660p.m1798A1();
    }

    public int getType() {
        return this.f2658n;
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: o */
    protected void mo2022o(AttributeSet attributeSet) {
        super.mo2022o(attributeSet);
        this.f2660p = new C0379a();
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C0451e.ConstraintLayout_Layout);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = obtainStyledAttributes.getIndex(i6);
                if (index == C0451e.ConstraintLayout_Layout_barrierDirection) {
                    setType(obtainStyledAttributes.getInt(index, 0));
                } else if (index == C0451e.ConstraintLayout_Layout_barrierAllowsGoneWidgets) {
                    this.f2660p.m1801D1(obtainStyledAttributes.getBoolean(index, true));
                } else if (index == C0451e.ConstraintLayout_Layout_barrierMargin) {
                    this.f2660p.m1803F1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                }
            }
            obtainStyledAttributes.recycle();
        }
        this.f2674h = this.f2660p;
        m2567w();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: p */
    public void mo2023p(C0448b.a aVar, C3045b c3045b, ConstraintLayout.LayoutParams layoutParams, SparseArray<ConstraintWidget> sparseArray) {
        super.mo2023p(aVar, c3045b, layoutParams, sparseArray);
        if (c3045b instanceof C0379a) {
            C0379a c0379a = (C0379a) c3045b;
            m2543x(c0379a, aVar.f2843e.f2901h0, ((C0396d) c3045b.m1705M()).m1908T1());
            c0379a.m1801D1(aVar.f2843e.f2917p0);
            c0379a.m1803F1(aVar.f2843e.f2903i0);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: q */
    public void mo2024q(ConstraintWidget constraintWidget, boolean z5) {
        m2543x(constraintWidget, this.f2658n, z5);
    }

    public void setAllowsGoneWidget(boolean z5) {
        this.f2660p.m1801D1(z5);
    }

    public void setDpMargin(int i6) {
        this.f2660p.m1803F1((int) ((i6 * getResources().getDisplayMetrics().density) + 0.5f));
    }

    public void setMargin(int i6) {
        this.f2660p.m1803F1(i6);
    }

    public void setType(int i6) {
        this.f2658n = i6;
    }
}
