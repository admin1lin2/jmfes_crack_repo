package androidx.swiperefreshlayout.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.view.animation.Animation;
import android.widget.ImageView;
import androidx.core.view.C0664b1;

/* renamed from: androidx.swiperefreshlayout.widget.a */
/* loaded from: classes.dex */
class C1155a extends ImageView {

    /* renamed from: c */
    private Animation.AnimationListener f5305c;

    /* renamed from: f */
    int f5306f;

    /* renamed from: androidx.swiperefreshlayout.widget.a$a */
    private class a extends OvalShape {

        /* renamed from: c */
        private RadialGradient f5307c;

        /* renamed from: f */
        private Paint f5308f = new Paint();

        a(int i6) {
            C1155a.this.f5306f = i6;
            m6753a((int) rect().width());
        }

        /* renamed from: a */
        private void m6753a(int i6) {
            float f6 = i6 / 2;
            RadialGradient radialGradient = new RadialGradient(f6, f6, C1155a.this.f5306f, new int[]{1023410176, 0}, (float[]) null, Shader.TileMode.CLAMP);
            this.f5307c = radialGradient;
            this.f5308f.setShader(radialGradient);
        }

        @Override // android.graphics.drawable.shapes.OvalShape, android.graphics.drawable.shapes.RectShape, android.graphics.drawable.shapes.Shape
        public void draw(Canvas canvas, Paint paint) {
            float width = C1155a.this.getWidth() / 2;
            float height = C1155a.this.getHeight() / 2;
            canvas.drawCircle(width, height, width, this.f5308f);
            canvas.drawCircle(width, height, r0 - C1155a.this.f5306f, paint);
        }

        @Override // android.graphics.drawable.shapes.RectShape, android.graphics.drawable.shapes.Shape
        protected void onResize(float f6, float f7) {
            super.onResize(f6, f7);
            m6753a((int) f6);
        }
    }

    C1155a(Context context, int i6) {
        super(context);
        ShapeDrawable shapeDrawable;
        float f6 = getContext().getResources().getDisplayMetrics().density;
        int i7 = (int) (1.75f * f6);
        int i8 = (int) (0.0f * f6);
        this.f5306f = (int) (3.5f * f6);
        if (m6751a()) {
            shapeDrawable = new ShapeDrawable(new OvalShape());
            C0664b1.m3554C0(this, f6 * 4.0f);
        } else {
            ShapeDrawable shapeDrawable2 = new ShapeDrawable(new a(this.f5306f));
            setLayerType(1, shapeDrawable2.getPaint());
            shapeDrawable2.getPaint().setShadowLayer(this.f5306f, i8, i7, 503316480);
            int i9 = this.f5306f;
            setPadding(i9, i9, i9, i9);
            shapeDrawable = shapeDrawable2;
        }
        shapeDrawable.getPaint().setColor(i6);
        C0664b1.m3646y0(this, shapeDrawable);
    }

    /* renamed from: a */
    private boolean m6751a() {
        return true;
    }

    /* renamed from: b */
    public void m6752b(Animation.AnimationListener animationListener) {
        this.f5305c = animationListener;
    }

    @Override // android.view.View
    public void onAnimationEnd() {
        super.onAnimationEnd();
        Animation.AnimationListener animationListener = this.f5305c;
        if (animationListener != null) {
            animationListener.onAnimationEnd(getAnimation());
        }
    }

    @Override // android.view.View
    public void onAnimationStart() {
        super.onAnimationStart();
        Animation.AnimationListener animationListener = this.f5305c;
        if (animationListener != null) {
            animationListener.onAnimationStart(getAnimation());
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i6, int i7) {
        super.onMeasure(i6, i7);
        if (m6751a()) {
            return;
        }
        setMeasuredDimension(getMeasuredWidth() + (this.f5306f * 2), getMeasuredHeight() + (this.f5306f * 2));
    }

    @Override // android.view.View
    public void setBackgroundColor(int i6) {
        if (getBackground() instanceof ShapeDrawable) {
            ((ShapeDrawable) getBackground()).getPaint().setColor(i6);
        }
    }
}
