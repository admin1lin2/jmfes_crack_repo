package com.jmfes.digitalpen;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.widget.ProgressBar;

/* loaded from: classes.dex */
public class MyProgress extends ProgressBar {

    /* renamed from: c */
    String f10364c;

    /* renamed from: f */
    Paint f10365f;

    public MyProgress(Context context) {
        super(context);
        m11913a();
    }

    public MyProgress(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m11913a();
    }

    public MyProgress(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        m11913a();
    }

    /* renamed from: a */
    private void m11913a() {
        Paint paint = new Paint();
        this.f10365f = paint;
        paint.setColor(-1);
    }

    private void setText(int i6) {
        this.f10364c = String.valueOf((i6 * 100) / getMax()) + "%";
    }

    @Override // android.widget.ProgressBar, android.view.View
    protected synchronized void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Rect rect = new Rect();
        Paint paint = this.f10365f;
        String str = this.f10364c;
        paint.getTextBounds(str, 0, str.length(), rect);
        canvas.drawText(this.f10364c, (getWidth() / 2) - rect.centerX(), (getHeight() / 2) - rect.centerY(), this.f10365f);
    }

    @Override // android.widget.ProgressBar
    public synchronized void setProgress(int i6) {
        setText(i6);
        super.setProgress(i6);
    }
}
