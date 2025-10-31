package com.google.android.material.imageview;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.appcompat.widget.AppCompatImageView;
import p022d.C2348a;
import p026d3.C2365h;
import p026d3.C2370m;
import p026d3.C2371n;
import p026d3.InterfaceC2373p;
import p088m2.C2978l;

/* loaded from: classes.dex */
public class ShapeableImageView extends AppCompatImageView implements InterfaceC2373p {

    /* renamed from: z */
    private static final int f7898z = C2978l.Widget_MaterialComponents_ShapeableImageView;

    /* renamed from: h */
    private final C2371n f7899h;

    /* renamed from: i */
    private final RectF f7900i;

    /* renamed from: j */
    private final RectF f7901j;

    /* renamed from: k */
    private final Paint f7902k;

    /* renamed from: l */
    private final Paint f7903l;

    /* renamed from: m */
    private final Path f7904m;

    /* renamed from: n */
    private ColorStateList f7905n;

    /* renamed from: o */
    private C2365h f7906o;

    /* renamed from: p */
    private C2370m f7907p;

    /* renamed from: q */
    private float f7908q;

    /* renamed from: r */
    private Path f7909r;

    /* renamed from: s */
    private int f7910s;

    /* renamed from: t */
    private int f7911t;

    /* renamed from: u */
    private int f7912u;

    /* renamed from: v */
    private int f7913v;

    /* renamed from: w */
    private int f7914w;

    /* renamed from: x */
    private int f7915x;

    /* renamed from: y */
    private boolean f7916y;

    @TargetApi(21)
    /* renamed from: com.google.android.material.imageview.ShapeableImageView$a */
    class C1681a extends ViewOutlineProvider {

        /* renamed from: a */
        private final Rect f7917a = new Rect();

        C1681a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            if (ShapeableImageView.this.f7907p == null) {
                return;
            }
            if (ShapeableImageView.this.f7906o == null) {
                ShapeableImageView.this.f7906o = new C2365h(ShapeableImageView.this.f7907p);
            }
            ShapeableImageView.this.f7900i.round(this.f7917a);
            ShapeableImageView.this.f7906o.setBounds(this.f7917a);
            ShapeableImageView.this.f7906o.getOutline(outline);
        }
    }

    public ShapeableImageView(Context context) {
        this(context, null, 0);
    }

    public ShapeableImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public ShapeableImageView(android.content.Context r7, android.util.AttributeSet r8, int r9) {
        /*
            r6 = this;
            int r0 = com.google.android.material.imageview.ShapeableImageView.f7898z
            android.content.Context r7 = p040f3.C2441a.m13271c(r7, r8, r9, r0)
            r6.<init>(r7, r8, r9)
            d3.n r7 = p026d3.C2371n.m12884k()
            r6.f7899h = r7
            android.graphics.Path r7 = new android.graphics.Path
            r7.<init>()
            r6.f7904m = r7
            r7 = 0
            r6.f7916y = r7
            android.content.Context r1 = r6.getContext()
            android.graphics.Paint r2 = new android.graphics.Paint
            r2.<init>()
            r6.f7903l = r2
            r3 = 1
            r2.setAntiAlias(r3)
            r4 = -1
            r2.setColor(r4)
            android.graphics.PorterDuffXfermode r4 = new android.graphics.PorterDuffXfermode
            android.graphics.PorterDuff$Mode r5 = android.graphics.PorterDuff.Mode.DST_OUT
            r4.<init>(r5)
            r2.setXfermode(r4)
            android.graphics.RectF r2 = new android.graphics.RectF
            r2.<init>()
            r6.f7900i = r2
            android.graphics.RectF r2 = new android.graphics.RectF
            r2.<init>()
            r6.f7901j = r2
            android.graphics.Path r2 = new android.graphics.Path
            r2.<init>()
            r6.f7909r = r2
            int[] r2 = p088m2.C2979m.ShapeableImageView
            android.content.res.TypedArray r2 = r1.obtainStyledAttributes(r8, r2, r9, r0)
            r4 = 2
            r5 = 0
            r6.setLayerType(r4, r5)
            int r4 = p088m2.C2979m.ShapeableImageView_strokeColor
            android.content.res.ColorStateList r4 = p004a3.C0014d.m102a(r1, r2, r4)
            r6.f7905n = r4
            int r4 = p088m2.C2979m.ShapeableImageView_strokeWidth
            int r4 = r2.getDimensionPixelSize(r4, r7)
            float r4 = (float) r4
            r6.f7908q = r4
            int r4 = p088m2.C2979m.ShapeableImageView_contentPadding
            int r7 = r2.getDimensionPixelSize(r4, r7)
            r6.f7910s = r7
            r6.f7911t = r7
            r6.f7912u = r7
            r6.f7913v = r7
            int r4 = p088m2.C2979m.ShapeableImageView_contentPaddingLeft
            int r4 = r2.getDimensionPixelSize(r4, r7)
            r6.f7910s = r4
            int r4 = p088m2.C2979m.ShapeableImageView_contentPaddingTop
            int r4 = r2.getDimensionPixelSize(r4, r7)
            r6.f7911t = r4
            int r4 = p088m2.C2979m.ShapeableImageView_contentPaddingRight
            int r4 = r2.getDimensionPixelSize(r4, r7)
            r6.f7912u = r4
            int r4 = p088m2.C2979m.ShapeableImageView_contentPaddingBottom
            int r7 = r2.getDimensionPixelSize(r4, r7)
            r6.f7913v = r7
            int r7 = p088m2.C2979m.ShapeableImageView_contentPaddingStart
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            int r7 = r2.getDimensionPixelSize(r7, r4)
            r6.f7914w = r7
            int r7 = p088m2.C2979m.ShapeableImageView_contentPaddingEnd
            int r7 = r2.getDimensionPixelSize(r7, r4)
            r6.f7915x = r7
            r2.recycle()
            android.graphics.Paint r7 = new android.graphics.Paint
            r7.<init>()
            r6.f7902k = r7
            android.graphics.Paint$Style r2 = android.graphics.Paint.Style.STROKE
            r7.setStyle(r2)
            r7.setAntiAlias(r3)
            d3.m$b r7 = p026d3.C2370m.m12819e(r1, r8, r9, r0)
            d3.m r7 = r7.m12863m()
            r6.f7907p = r7
            com.google.android.material.imageview.ShapeableImageView$a r7 = new com.google.android.material.imageview.ShapeableImageView$a
            r7.<init>()
            r6.setOutlineProvider(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.imageview.ShapeableImageView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    /* renamed from: g */
    private void m9610g(Canvas canvas) {
        if (this.f7905n == null) {
            return;
        }
        this.f7902k.setStrokeWidth(this.f7908q);
        int colorForState = this.f7905n.getColorForState(getDrawableState(), this.f7905n.getDefaultColor());
        if (this.f7908q <= 0.0f || colorForState == 0) {
            return;
        }
        this.f7902k.setColor(colorForState);
        canvas.drawPath(this.f7904m, this.f7902k);
    }

    /* renamed from: h */
    private boolean m9611h() {
        return (this.f7914w == Integer.MIN_VALUE && this.f7915x == Integer.MIN_VALUE) ? false : true;
    }

    /* renamed from: i */
    private boolean m9612i() {
        return getLayoutDirection() == 1;
    }

    /* renamed from: j */
    private void m9613j(int i6, int i7) {
        this.f7900i.set(getPaddingLeft(), getPaddingTop(), i6 - getPaddingRight(), i7 - getPaddingBottom());
        this.f7899h.m12888d(this.f7907p, 1.0f, this.f7900i, this.f7904m);
        this.f7909r.rewind();
        this.f7909r.addPath(this.f7904m);
        this.f7901j.set(0.0f, 0.0f, i6, i7);
        this.f7909r.addRect(this.f7901j, Path.Direction.CCW);
    }

    public int getContentPaddingBottom() {
        return this.f7913v;
    }

    public final int getContentPaddingEnd() {
        int i6 = this.f7915x;
        return i6 != Integer.MIN_VALUE ? i6 : m9612i() ? this.f7910s : this.f7912u;
    }

    public int getContentPaddingLeft() {
        int i6;
        int i7;
        if (m9611h()) {
            if (m9612i() && (i7 = this.f7915x) != Integer.MIN_VALUE) {
                return i7;
            }
            if (!m9612i() && (i6 = this.f7914w) != Integer.MIN_VALUE) {
                return i6;
            }
        }
        return this.f7910s;
    }

    public int getContentPaddingRight() {
        int i6;
        int i7;
        if (m9611h()) {
            if (m9612i() && (i7 = this.f7914w) != Integer.MIN_VALUE) {
                return i7;
            }
            if (!m9612i() && (i6 = this.f7915x) != Integer.MIN_VALUE) {
                return i6;
            }
        }
        return this.f7912u;
    }

    public final int getContentPaddingStart() {
        int i6 = this.f7914w;
        return i6 != Integer.MIN_VALUE ? i6 : m9612i() ? this.f7912u : this.f7910s;
    }

    public int getContentPaddingTop() {
        return this.f7911t;
    }

    @Override // android.view.View
    public int getPaddingBottom() {
        return super.getPaddingBottom() - getContentPaddingBottom();
    }

    @Override // android.view.View
    public int getPaddingEnd() {
        return super.getPaddingEnd() - getContentPaddingEnd();
    }

    @Override // android.view.View
    public int getPaddingLeft() {
        return super.getPaddingLeft() - getContentPaddingLeft();
    }

    @Override // android.view.View
    public int getPaddingRight() {
        return super.getPaddingRight() - getContentPaddingRight();
    }

    @Override // android.view.View
    public int getPaddingStart() {
        return super.getPaddingStart() - getContentPaddingStart();
    }

    @Override // android.view.View
    public int getPaddingTop() {
        return super.getPaddingTop() - getContentPaddingTop();
    }

    public C2370m getShapeAppearanceModel() {
        return this.f7907p;
    }

    public ColorStateList getStrokeColor() {
        return this.f7905n;
    }

    public float getStrokeWidth() {
        return this.f7908q;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawPath(this.f7909r, this.f7903l);
        m9610g(canvas);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i6, int i7) {
        super.onMeasure(i6, i7);
        if (!this.f7916y && isLayoutDirectionResolved()) {
            this.f7916y = true;
            if (isPaddingRelative() || m9611h()) {
                setPaddingRelative(super.getPaddingStart(), super.getPaddingTop(), super.getPaddingEnd(), super.getPaddingBottom());
            } else {
                setPadding(super.getPaddingLeft(), super.getPaddingTop(), super.getPaddingRight(), super.getPaddingBottom());
            }
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i6, int i7, int i8, int i9) {
        super.onSizeChanged(i6, i7, i8, i9);
        m9613j(i6, i7);
    }

    public void setContentPadding(int i6, int i7, int i8, int i9) {
        this.f7914w = Integer.MIN_VALUE;
        this.f7915x = Integer.MIN_VALUE;
        super.setPadding((super.getPaddingLeft() - this.f7910s) + i6, (super.getPaddingTop() - this.f7911t) + i7, (super.getPaddingRight() - this.f7912u) + i8, (super.getPaddingBottom() - this.f7913v) + i9);
        this.f7910s = i6;
        this.f7911t = i7;
        this.f7912u = i8;
        this.f7913v = i9;
    }

    public void setContentPaddingRelative(int i6, int i7, int i8, int i9) {
        super.setPaddingRelative((super.getPaddingStart() - getContentPaddingStart()) + i6, (super.getPaddingTop() - this.f7911t) + i7, (super.getPaddingEnd() - getContentPaddingEnd()) + i8, (super.getPaddingBottom() - this.f7913v) + i9);
        this.f7910s = m9612i() ? i8 : i6;
        this.f7911t = i7;
        if (!m9612i()) {
            i6 = i8;
        }
        this.f7912u = i6;
        this.f7913v = i9;
    }

    @Override // android.view.View
    public void setPadding(int i6, int i7, int i8, int i9) {
        super.setPadding(i6 + getContentPaddingLeft(), i7 + getContentPaddingTop(), i8 + getContentPaddingRight(), i9 + getContentPaddingBottom());
    }

    @Override // android.view.View
    public void setPaddingRelative(int i6, int i7, int i8, int i9) {
        super.setPaddingRelative(i6 + getContentPaddingStart(), i7 + getContentPaddingTop(), i8 + getContentPaddingEnd(), i9 + getContentPaddingBottom());
    }

    @Override // p026d3.InterfaceC2373p
    public void setShapeAppearanceModel(C2370m c2370m) {
        this.f7907p = c2370m;
        C2365h c2365h = this.f7906o;
        if (c2365h != null) {
            c2365h.setShapeAppearanceModel(c2370m);
        }
        m9613j(getWidth(), getHeight());
        invalidate();
        invalidateOutline();
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        this.f7905n = colorStateList;
        invalidate();
    }

    public void setStrokeColorResource(int i6) {
        setStrokeColor(C2348a.m12577a(getContext(), i6));
    }

    public void setStrokeWidth(float f6) {
        if (this.f7908q != f6) {
            this.f7908q = f6;
            invalidate();
        }
    }

    public void setStrokeWidthResource(int i6) {
        setStrokeWidth(getResources().getDimensionPixelSize(i6));
    }
}
