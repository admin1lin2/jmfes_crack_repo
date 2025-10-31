package com.jmfes.digitalpen;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.MotionEvent;
import android.view.View;

/* loaded from: classes.dex */
public class GraffitiView extends View {

    /* renamed from: c */
    private Paint f9934c;

    /* renamed from: f */
    private Boolean f9935f;

    /* renamed from: g */
    private Path f9936g;

    /* renamed from: h */
    private int f9937h;

    /* renamed from: i */
    private C2296u f9938i;

    public GraffitiView(Context context) {
        super(context);
        this.f9935f = Boolean.FALSE;
        this.f9937h = 0;
        this.f9938i = new C2296u();
        Paint paint = new Paint();
        this.f9934c = paint;
        paint.setColor(-65536);
        this.f9934c.setStrokeWidth(6.0f);
        this.f9934c.setStyle(Paint.Style.STROKE);
        this.f9934c.setAntiAlias(true);
        this.f9936g = new Path();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        for (int i6 = 0; i6 < this.f9938i.m12397a(this.f9937h).size(); i6++) {
            canvas.drawPath(this.f9938i.m12397a(this.f9937h).get(i6), this.f9934c);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        float x5 = motionEvent.getX();
        float y5 = motionEvent.getY();
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f9936g.moveTo(x5, y5);
        } else if (action != 1) {
            if (action == 2) {
                this.f9936g.lineTo(x5, y5);
            }
        } else if (this.f9936g != null) {
            this.f9938i.m12397a(this.f9937h).add(this.f9936g);
            this.f9938i.m12398b(this.f9937h).clear();
        }
        this.f9936g = null;
        invalidate();
        return true;
    }

    public void setData(C2296u c2296u) {
        this.f9938i = c2296u;
    }

    public void setPageIndex(int i6) {
        this.f9937h = i6;
    }
}
