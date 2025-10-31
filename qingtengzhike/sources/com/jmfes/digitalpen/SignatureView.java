package com.jmfes.digitalpen;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class SignatureView extends View {

    /* renamed from: c */
    private Paint f10636c;

    /* renamed from: f */
    private Path f10637f;

    /* renamed from: g */
    private List<Path> f10638g;

    /* renamed from: h */
    Canvas f10639h;

    /* renamed from: i */
    SparseArray<List<Path>> f10640i;

    public SignatureView(Context context) {
        super(context);
        this.f10636c = new Paint();
        this.f10637f = new Path();
        this.f10638g = new ArrayList();
        this.f10640i = new SparseArray<>();
        this.f10636c.setAntiAlias(true);
        this.f10636c.setStrokeWidth(5.0f);
        this.f10636c.setStyle(Paint.Style.STROKE);
        this.f10636c.setStrokeCap(Paint.Cap.ROUND);
    }

    public Bitmap getSignatureBitmap() {
        Bitmap createBitmap = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
        draw(new Canvas(createBitmap));
        return createBitmap;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Iterator<Path> it = this.f10638g.iterator();
        while (it.hasNext()) {
            canvas.drawPath(it.next(), this.f10636c);
        }
        this.f10639h = canvas;
        canvas.drawPath(this.f10637f, this.f10636c);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        float x5 = motionEvent.getX();
        float y5 = motionEvent.getY();
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f10637f.moveTo(x5, y5);
        } else if (action == 1) {
            this.f10638g.add(new Path(this.f10637f));
            this.f10637f.reset();
        } else if (action == 2) {
            this.f10637f.lineTo(x5, y5);
        }
        invalidate();
        return true;
    }
}
