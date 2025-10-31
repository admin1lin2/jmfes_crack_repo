package androidx.cardview.widget;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* renamed from: androidx.cardview.widget.d */
/* loaded from: classes.dex */
class C0367d extends Drawable {

    /* renamed from: a */
    private float f1598a;

    /* renamed from: c */
    private final RectF f1600c;

    /* renamed from: d */
    private final Rect f1601d;

    /* renamed from: e */
    private float f1602e;

    /* renamed from: h */
    private ColorStateList f1605h;

    /* renamed from: i */
    private PorterDuffColorFilter f1606i;

    /* renamed from: j */
    private ColorStateList f1607j;

    /* renamed from: f */
    private boolean f1603f = false;

    /* renamed from: g */
    private boolean f1604g = true;

    /* renamed from: k */
    private PorterDuff.Mode f1608k = PorterDuff.Mode.SRC_IN;

    /* renamed from: b */
    private final Paint f1599b = new Paint(5);

    C0367d(ColorStateList colorStateList, float f6) {
        this.f1598a = f6;
        m1547e(colorStateList);
        this.f1600c = new RectF();
        this.f1601d = new Rect();
    }

    /* renamed from: a */
    private PorterDuffColorFilter m1546a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    /* renamed from: e */
    private void m1547e(ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        this.f1605h = colorStateList;
        this.f1599b.setColor(colorStateList.getColorForState(getState(), this.f1605h.getDefaultColor()));
    }

    /* renamed from: i */
    private void m1548i(Rect rect) {
        if (rect == null) {
            rect = getBounds();
        }
        this.f1600c.set(rect.left, rect.top, rect.right, rect.bottom);
        this.f1601d.set(rect);
        if (this.f1603f) {
            this.f1601d.inset((int) Math.ceil(C0368e.m1555a(this.f1602e, this.f1598a, this.f1604g)), (int) Math.ceil(C0368e.m1556b(this.f1602e, this.f1598a, this.f1604g)));
            this.f1600c.set(this.f1601d);
        }
    }

    /* renamed from: b */
    public ColorStateList m1549b() {
        return this.f1605h;
    }

    /* renamed from: c */
    float m1550c() {
        return this.f1602e;
    }

    /* renamed from: d */
    public float m1551d() {
        return this.f1598a;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        boolean z5;
        Paint paint = this.f1599b;
        if (this.f1606i == null || paint.getColorFilter() != null) {
            z5 = false;
        } else {
            paint.setColorFilter(this.f1606i);
            z5 = true;
        }
        RectF rectF = this.f1600c;
        float f6 = this.f1598a;
        canvas.drawRoundRect(rectF, f6, f6, paint);
        if (z5) {
            paint.setColorFilter(null);
        }
    }

    /* renamed from: f */
    public void m1552f(ColorStateList colorStateList) {
        m1547e(colorStateList);
        invalidateSelf();
    }

    /* renamed from: g */
    void m1553g(float f6, boolean z5, boolean z6) {
        if (f6 == this.f1602e && this.f1603f == z5 && this.f1604g == z6) {
            return;
        }
        this.f1602e = f6;
        this.f1603f = z5;
        this.f1604g = z6;
        m1548i(null);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        outline.setRoundRect(this.f1601d, this.f1598a);
    }

    /* renamed from: h */
    void m1554h(float f6) {
        if (f6 == this.f1598a) {
            return;
        }
        this.f1598a = f6;
        m1548i(null);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2 = this.f1607j;
        return (colorStateList2 != null && colorStateList2.isStateful()) || ((colorStateList = this.f1605h) != null && colorStateList.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        m1548i(rect);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        ColorStateList colorStateList = this.f1605h;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        boolean z5 = colorForState != this.f1599b.getColor();
        if (z5) {
            this.f1599b.setColor(colorForState);
        }
        ColorStateList colorStateList2 = this.f1607j;
        if (colorStateList2 == null || (mode = this.f1608k) == null) {
            return z5;
        }
        this.f1606i = m1546a(colorStateList2, mode);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i6) {
        this.f1599b.setAlpha(i6);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f1599b.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f1607j = colorStateList;
        this.f1606i = m1546a(colorStateList, this.f1608k);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        this.f1608k = mode;
        this.f1606i = m1546a(this.f1607j, mode);
        invalidateSelf();
    }
}
