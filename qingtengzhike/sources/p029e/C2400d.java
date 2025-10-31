package p029e;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import androidx.core.graphics.drawable.C0537a;
import p014c.C1358a;
import p014c.C1366i;
import p014c.C1367j;

/* renamed from: e.d */
/* loaded from: classes.dex */
public class C2400d extends Drawable {

    /* renamed from: m */
    private static final float f11673m = (float) Math.toRadians(45.0d);

    /* renamed from: a */
    private final Paint f11674a;

    /* renamed from: b */
    private float f11675b;

    /* renamed from: c */
    private float f11676c;

    /* renamed from: d */
    private float f11677d;

    /* renamed from: e */
    private float f11678e;

    /* renamed from: f */
    private boolean f11679f;

    /* renamed from: g */
    private final Path f11680g;

    /* renamed from: h */
    private final int f11681h;

    /* renamed from: i */
    private boolean f11682i;

    /* renamed from: j */
    private float f11683j;

    /* renamed from: k */
    private float f11684k;

    /* renamed from: l */
    private int f11685l;

    public C2400d(Context context) {
        Paint paint = new Paint();
        this.f11674a = paint;
        this.f11680g = new Path();
        this.f11682i = false;
        this.f11685l = 2;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeJoin(Paint.Join.MITER);
        paint.setStrokeCap(Paint.Cap.BUTT);
        paint.setAntiAlias(true);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, C1367j.DrawerArrowToggle, C1358a.drawerArrowStyle, C1366i.Base_Widget_AppCompat_DrawerArrowToggle);
        m13102d(obtainStyledAttributes.getColor(C1367j.DrawerArrowToggle_color, 0));
        m13101c(obtainStyledAttributes.getDimension(C1367j.DrawerArrowToggle_thickness, 0.0f));
        m13104f(obtainStyledAttributes.getBoolean(C1367j.DrawerArrowToggle_spinBars, true));
        m13103e(Math.round(obtainStyledAttributes.getDimension(C1367j.DrawerArrowToggle_gapBetweenBars, 0.0f)));
        this.f11681h = obtainStyledAttributes.getDimensionPixelSize(C1367j.DrawerArrowToggle_drawableSize, 0);
        this.f11676c = Math.round(obtainStyledAttributes.getDimension(C1367j.DrawerArrowToggle_barLength, 0.0f));
        this.f11675b = Math.round(obtainStyledAttributes.getDimension(C1367j.DrawerArrowToggle_arrowHeadLength, 0.0f));
        this.f11677d = obtainStyledAttributes.getDimension(C1367j.DrawerArrowToggle_arrowShaftLength, 0.0f);
        obtainStyledAttributes.recycle();
    }

    /* renamed from: b */
    private static float m13099b(float f6, float f7, float f8) {
        return f6 + ((f7 - f6) * f8);
    }

    /* renamed from: a */
    public float m13100a() {
        return this.f11683j;
    }

    /* renamed from: c */
    public void m13101c(float f6) {
        if (this.f11674a.getStrokeWidth() != f6) {
            this.f11674a.setStrokeWidth(f6);
            this.f11684k = (float) ((f6 / 2.0f) * Math.cos(f11673m));
            invalidateSelf();
        }
    }

    /* renamed from: d */
    public void m13102d(int i6) {
        if (i6 != this.f11674a.getColor()) {
            this.f11674a.setColor(i6);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        int i6 = this.f11685l;
        boolean z5 = false;
        if (i6 != 0 && (i6 == 1 || (i6 == 3 ? C0537a.m3102f(this) == 0 : C0537a.m3102f(this) == 1))) {
            z5 = true;
        }
        float f6 = this.f11675b;
        float m13099b = m13099b(this.f11676c, (float) Math.sqrt(f6 * f6 * 2.0f), this.f11683j);
        float m13099b2 = m13099b(this.f11676c, this.f11677d, this.f11683j);
        float round = Math.round(m13099b(0.0f, this.f11684k, this.f11683j));
        float m13099b3 = m13099b(0.0f, f11673m, this.f11683j);
        float m13099b4 = m13099b(z5 ? 0.0f : -180.0f, z5 ? 180.0f : 0.0f, this.f11683j);
        double d6 = m13099b;
        double d7 = m13099b3;
        boolean z6 = z5;
        float round2 = Math.round(Math.cos(d7) * d6);
        float round3 = Math.round(d6 * Math.sin(d7));
        this.f11680g.rewind();
        float m13099b5 = m13099b(this.f11678e + this.f11674a.getStrokeWidth(), -this.f11684k, this.f11683j);
        float f7 = (-m13099b2) / 2.0f;
        this.f11680g.moveTo(f7 + round, 0.0f);
        this.f11680g.rLineTo(m13099b2 - (round * 2.0f), 0.0f);
        this.f11680g.moveTo(f7, m13099b5);
        this.f11680g.rLineTo(round2, round3);
        this.f11680g.moveTo(f7, -m13099b5);
        this.f11680g.rLineTo(round2, -round3);
        this.f11680g.close();
        canvas.save();
        float strokeWidth = this.f11674a.getStrokeWidth();
        float height = bounds.height() - (3.0f * strokeWidth);
        canvas.translate(bounds.centerX(), ((((int) (height - (2.0f * r5))) / 4) * 2) + (strokeWidth * 1.5f) + this.f11678e);
        if (this.f11679f) {
            canvas.rotate(m13099b4 * (this.f11682i ^ z6 ? -1 : 1));
        } else if (z6) {
            canvas.rotate(180.0f);
        }
        canvas.drawPath(this.f11680g, this.f11674a);
        canvas.restore();
    }

    /* renamed from: e */
    public void m13103e(float f6) {
        if (f6 != this.f11678e) {
            this.f11678e = f6;
            invalidateSelf();
        }
    }

    /* renamed from: f */
    public void m13104f(boolean z5) {
        if (this.f11679f != z5) {
            this.f11679f = z5;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f11681h;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f11681h;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i6) {
        if (i6 != this.f11674a.getAlpha()) {
            this.f11674a.setAlpha(i6);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f11674a.setColorFilter(colorFilter);
        invalidateSelf();
    }

    public void setProgress(float f6) {
        if (this.f11683j != f6) {
            this.f11683j = f6;
            invalidateSelf();
        }
    }
}
