package com.jmfes.digitalpen;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class PdfGraffitiView extends View {

    /* renamed from: c */
    private Path f10583c;

    /* renamed from: f */
    private Paint f10584f;

    /* renamed from: g */
    private List<Path> f10585g;

    public PdfGraffitiView(Context context) {
        super(context);
        this.f10585g = new ArrayList();
        Paint paint = new Paint(1);
        this.f10584f = paint;
        paint.setColor(-65536);
        this.f10584f.setStyle(Paint.Style.STROKE);
        this.f10584f.setStrokeWidth(5.0f);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Iterator<Path> it = this.f10585g.iterator();
        while (it.hasNext()) {
            canvas.drawPath(it.next(), this.f10584f);
        }
        Path path = this.f10583c;
        if (path != null) {
            canvas.drawPath(path, this.f10584f);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        float x5 = motionEvent.getX();
        float y5 = motionEvent.getY();
        int action = motionEvent.getAction();
        if (action == 0) {
            Path path = new Path();
            this.f10583c = path;
            path.moveTo(x5, y5);
            this.f10585g.add(this.f10583c);
        } else if (action == 2) {
            this.f10583c.lineTo(x5, y5);
        }
        invalidate();
        return true;
    }
}
