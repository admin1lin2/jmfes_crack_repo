package com.google.android.material.internal;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.FrameLayout;

/* loaded from: classes.dex */
public class ClippableRoundedCornerLayout extends FrameLayout {

    /* renamed from: c */
    private Path f7926c;

    public ClippableRoundedCornerLayout(Context context) {
        super(context);
    }

    public ClippableRoundedCornerLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public ClippableRoundedCornerLayout(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
    }

    /* renamed from: a */
    public void m9619a() {
        this.f7926c = null;
        invalidate();
    }

    /* renamed from: b */
    public void m9620b(float f6, float f7, float f8, float f9, float f10) {
        m9622d(new RectF(f6, f7, f8, f9), f10);
    }

    /* renamed from: c */
    public void m9621c(Rect rect, float f6) {
        m9620b(rect.left, rect.top, rect.right, rect.bottom, f6);
    }

    /* renamed from: d */
    public void m9622d(RectF rectF, float f6) {
        if (this.f7926c == null) {
            this.f7926c = new Path();
        }
        this.f7926c.reset();
        this.f7926c.addRoundRect(rectF, f6, f6, Path.Direction.CW);
        this.f7926c.close();
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        if (this.f7926c == null) {
            super.dispatchDraw(canvas);
            return;
        }
        int save = canvas.save();
        canvas.clipPath(this.f7926c);
        super.dispatchDraw(canvas);
        canvas.restoreToCount(save);
    }
}
