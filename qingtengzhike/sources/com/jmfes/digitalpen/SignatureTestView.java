package com.jmfes.digitalpen;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class SignatureTestView extends View {

    /* renamed from: c */
    private Paint f10633c;

    /* renamed from: f */
    private Path f10634f;

    /* renamed from: g */
    private ArrayList<Path> f10635g;

    public SignatureTestView(Context context) {
        super(context);
        Paint paint = new Paint();
        this.f10633c = paint;
        paint.setColor(-16777216);
        this.f10633c.setStrokeWidth(5.0f);
        this.f10633c.setStyle(Paint.Style.STROKE);
        this.f10633c.setAntiAlias(true);
        this.f10634f = new Path();
        this.f10635g = new ArrayList<>();
        for (int i6 = 0; i6 < 100; i6++) {
            this.f10635g.add(this.f10634f);
        }
    }

    public Bitmap getSignatureBitmap() {
        Bitmap createBitmap = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
        draw(new Canvas(createBitmap));
        return createBitmap;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawPath(this.f10634f, this.f10633c);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        float x5 = motionEvent.getX();
        float y5 = motionEvent.getY();
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f10634f.moveTo(x5, y5);
        } else if (action == 2) {
            this.f10634f.lineTo(x5, y5);
        }
        invalidate();
        return true;
    }
}
