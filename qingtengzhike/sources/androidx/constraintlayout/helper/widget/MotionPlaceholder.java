package androidx.constraintlayout.helper.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.core.widgets.C0396d;
import androidx.constraintlayout.core.widgets.C0400h;
import androidx.constraintlayout.core.widgets.C0401i;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.widget.VirtualLayout;
import p099o.InterfaceC3044a;

/* loaded from: classes.dex */
public class MotionPlaceholder extends VirtualLayout {

    /* renamed from: p */
    C0400h f2081p;

    public MotionPlaceholder(Context context) {
        super(context);
    }

    public MotionPlaceholder(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public MotionPlaceholder(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout, androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: o */
    protected void mo2022o(AttributeSet attributeSet) {
        super.mo2022o(attributeSet);
        this.f2674h = new C0400h();
        m2567w();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    @SuppressLint({"WrongCall"})
    protected void onMeasure(int i6, int i7) {
        mo2025x(this.f2081p, i6, i7);
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: u */
    public void mo2035u(C0396d c0396d, InterfaceC3044a interfaceC3044a, SparseArray<ConstraintWidget> sparseArray) {
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout
    /* renamed from: x */
    public void mo2025x(C0401i c0401i, int i6, int i7) {
        int mode = View.MeasureSpec.getMode(i6);
        int size = View.MeasureSpec.getSize(i6);
        int mode2 = View.MeasureSpec.getMode(i7);
        int size2 = View.MeasureSpec.getSize(i7);
        if (c0401i == null) {
            setMeasuredDimension(0, 0);
        } else {
            c0401i.mo1953G1(mode, size, mode2, size2);
            setMeasuredDimension(c0401i.m1990B1(), c0401i.m1989A1());
        }
    }
}
