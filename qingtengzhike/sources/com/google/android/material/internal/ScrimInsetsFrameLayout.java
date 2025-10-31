package com.google.android.material.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.view.C0664b1;
import androidx.core.view.C0708i3;
import androidx.core.view.InterfaceC0758s0;
import p088m2.C2978l;
import p088m2.C2979m;

/* loaded from: classes.dex */
public class ScrimInsetsFrameLayout extends FrameLayout {

    /* renamed from: c */
    Drawable f7949c;

    /* renamed from: f */
    Rect f7950f;

    /* renamed from: g */
    private Rect f7951g;

    /* renamed from: h */
    private boolean f7952h;

    /* renamed from: i */
    private boolean f7953i;

    /* renamed from: j */
    private boolean f7954j;

    /* renamed from: k */
    private boolean f7955k;

    /* renamed from: com.google.android.material.internal.ScrimInsetsFrameLayout$a */
    class C1688a implements InterfaceC0758s0 {
        C1688a() {
        }

        @Override // androidx.core.view.InterfaceC0758s0
        /* renamed from: a */
        public C0708i3 mo417a(View view, C0708i3 c0708i3) {
            ScrimInsetsFrameLayout scrimInsetsFrameLayout = ScrimInsetsFrameLayout.this;
            if (scrimInsetsFrameLayout.f7950f == null) {
                scrimInsetsFrameLayout.f7950f = new Rect();
            }
            ScrimInsetsFrameLayout.this.f7950f.set(c0708i3.m3893j(), c0708i3.m3895l(), c0708i3.m3894k(), c0708i3.m3892i());
            ScrimInsetsFrameLayout.this.mo9637a(c0708i3);
            ScrimInsetsFrameLayout.this.setWillNotDraw(!c0708i3.m3896m() || ScrimInsetsFrameLayout.this.f7949c == null);
            C0664b1.m3620l0(ScrimInsetsFrameLayout.this);
            return c0708i3.m3886c();
        }
    }

    public ScrimInsetsFrameLayout(Context context) {
        this(context, null);
    }

    public ScrimInsetsFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ScrimInsetsFrameLayout(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.f7951g = new Rect();
        this.f7952h = true;
        this.f7953i = true;
        this.f7954j = true;
        this.f7955k = true;
        TypedArray m9678i = C1690a0.m9678i(context, attributeSet, C2979m.ScrimInsetsFrameLayout, i6, C2978l.Widget_Design_ScrimInsetsFrameLayout, new int[0]);
        this.f7949c = m9678i.getDrawable(C2979m.ScrimInsetsFrameLayout_insetForeground);
        m9678i.recycle();
        setWillNotDraw(true);
        C0664b1.m3568J0(this, new C1688a());
    }

    /* renamed from: a */
    protected void mo9637a(C0708i3 c0708i3) {
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (this.f7950f == null || this.f7949c == null) {
            return;
        }
        int save = canvas.save();
        canvas.translate(getScrollX(), getScrollY());
        if (this.f7952h) {
            this.f7951g.set(0, 0, width, this.f7950f.top);
            this.f7949c.setBounds(this.f7951g);
            this.f7949c.draw(canvas);
        }
        if (this.f7953i) {
            this.f7951g.set(0, height - this.f7950f.bottom, width, height);
            this.f7949c.setBounds(this.f7951g);
            this.f7949c.draw(canvas);
        }
        if (this.f7954j) {
            Rect rect = this.f7951g;
            Rect rect2 = this.f7950f;
            rect.set(0, rect2.top, rect2.left, height - rect2.bottom);
            this.f7949c.setBounds(this.f7951g);
            this.f7949c.draw(canvas);
        }
        if (this.f7955k) {
            Rect rect3 = this.f7951g;
            Rect rect4 = this.f7950f;
            rect3.set(width - rect4.right, rect4.top, width, height - rect4.bottom);
            this.f7949c.setBounds(this.f7951g);
            this.f7949c.draw(canvas);
        }
        canvas.restoreToCount(save);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable drawable = this.f7949c;
        if (drawable != null) {
            drawable.setCallback(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Drawable drawable = this.f7949c;
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    public void setDrawBottomInsetForeground(boolean z5) {
        this.f7953i = z5;
    }

    public void setDrawLeftInsetForeground(boolean z5) {
        this.f7954j = z5;
    }

    public void setDrawRightInsetForeground(boolean z5) {
        this.f7955k = z5;
    }

    public void setDrawTopInsetForeground(boolean z5) {
        this.f7952h = z5;
    }

    public void setScrimInsetForeground(Drawable drawable) {
        this.f7949c = drawable;
    }
}
