package com.jmfes.digitalpen;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;

/* loaded from: classes.dex */
public class CustomView extends View {

    /* renamed from: c */
    private Paint f9695c;

    /* renamed from: f */
    private Path f9696f;

    /* renamed from: g */
    private float f9697g;

    /* renamed from: h */
    private float f9698h;

    /* renamed from: i */
    private final RectF f9699i;

    public CustomView(Context context) {
        super(context);
        this.f9699i = new RectF();
        m11634a();
    }

    /* renamed from: a */
    private void m11634a() {
        Paint paint = new Paint();
        this.f9695c = paint;
        paint.setColor(-16777216);
        this.f9695c.setStyle(Paint.Style.STROKE);
        this.f9695c.setStrokeWidth(5.0f);
        this.f9696f = new Path();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.translate(this.f9699i.centerX(), this.f9699i.centerY());
        canvas.drawPath(this.f9696f, this.f9695c);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i6, int i7, int i8, int i9) {
        super.onSizeChanged(i6, i7, i8, i9);
        this.f9699i.set(0.0f, 0.0f, i6, i7);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        float x5 = motionEvent.getX();
        float y5 = motionEvent.getY();
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f9696f.moveTo(x5, y5);
            this.f9697g = x5;
            this.f9698h = y5;
            return true;
        }
        if (action != 1) {
            if (action != 2) {
                return false;
            }
            this.f9696f.rLineTo(x5 - this.f9697g, y5 - this.f9698h);
            this.f9697g = x5;
            this.f9698h = y5;
        }
        invalidate();
        return true;
    }
}
