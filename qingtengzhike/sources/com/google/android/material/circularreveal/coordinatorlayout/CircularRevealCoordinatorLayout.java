package com.google.android.material.circularreveal.coordinatorlayout;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.circularreveal.C1604b;
import com.google.android.material.circularreveal.InterfaceC1605c;

/* loaded from: classes.dex */
public class CircularRevealCoordinatorLayout extends CoordinatorLayout implements InterfaceC1605c {

    /* renamed from: D */
    private final C1604b f7544D;

    public CircularRevealCoordinatorLayout(Context context) {
        this(context, null);
    }

    public CircularRevealCoordinatorLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f7544D = new C1604b(this);
    }

    @Override // com.google.android.material.circularreveal.InterfaceC1605c
    /* renamed from: a */
    public void mo9182a() {
        this.f7544D.m9195b();
    }

    @Override // com.google.android.material.circularreveal.C1604b.a
    /* renamed from: b */
    public void mo9183b(Canvas canvas) {
        super.draw(canvas);
    }

    @Override // com.google.android.material.circularreveal.InterfaceC1605c
    /* renamed from: c */
    public void mo9184c() {
        this.f7544D.m9194a();
    }

    @Override // com.google.android.material.circularreveal.C1604b.a
    /* renamed from: d */
    public boolean mo9185d() {
        return super.isOpaque();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        C1604b c1604b = this.f7544D;
        if (c1604b != null) {
            c1604b.m9196c(canvas);
        } else {
            super.draw(canvas);
        }
    }

    public Drawable getCircularRevealOverlayDrawable() {
        return this.f7544D.m9197e();
    }

    @Override // com.google.android.material.circularreveal.InterfaceC1605c
    public int getCircularRevealScrimColor() {
        return this.f7544D.m9198f();
    }

    @Override // com.google.android.material.circularreveal.InterfaceC1605c
    public InterfaceC1605c.e getRevealInfo() {
        return this.f7544D.m9199h();
    }

    @Override // android.view.View
    public boolean isOpaque() {
        C1604b c1604b = this.f7544D;
        return c1604b != null ? c1604b.m9200j() : super.isOpaque();
    }

    @Override // com.google.android.material.circularreveal.InterfaceC1605c
    public void setCircularRevealOverlayDrawable(Drawable drawable) {
        this.f7544D.m9201k(drawable);
    }

    @Override // com.google.android.material.circularreveal.InterfaceC1605c
    public void setCircularRevealScrimColor(int i6) {
        this.f7544D.m9202l(i6);
    }

    @Override // com.google.android.material.circularreveal.InterfaceC1605c
    public void setRevealInfo(InterfaceC1605c.e eVar) {
        this.f7544D.m9203m(eVar);
    }
}
