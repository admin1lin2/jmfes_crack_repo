package com.google.android.material.timepicker;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.core.view.C0664b1;
import com.google.android.material.internal.C1698e0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p088m2.C2969c;
import p088m2.C2971e;
import p088m2.C2978l;
import p088m2.C2979m;
import p095n2.C3008b;
import p158x2.C3472a;
import p164y2.C3488a;

/* loaded from: classes.dex */
class ClockHandView extends View {

    /* renamed from: c */
    private final int f8989c;

    /* renamed from: f */
    private final TimeInterpolator f8990f;

    /* renamed from: g */
    private final ValueAnimator f8991g;

    /* renamed from: h */
    private boolean f8992h;

    /* renamed from: i */
    private float f8993i;

    /* renamed from: j */
    private float f8994j;

    /* renamed from: k */
    private boolean f8995k;

    /* renamed from: l */
    private final int f8996l;

    /* renamed from: m */
    private boolean f8997m;

    /* renamed from: n */
    private final List<InterfaceC1876b> f8998n;

    /* renamed from: o */
    private final int f8999o;

    /* renamed from: p */
    private final float f9000p;

    /* renamed from: q */
    private final Paint f9001q;

    /* renamed from: r */
    private final RectF f9002r;

    /* renamed from: s */
    private final int f9003s;

    /* renamed from: t */
    private float f9004t;

    /* renamed from: u */
    private boolean f9005u;

    /* renamed from: v */
    private double f9006v;

    /* renamed from: w */
    private int f9007w;

    /* renamed from: x */
    private int f9008x;

    /* renamed from: com.google.android.material.timepicker.ClockHandView$a */
    class C1875a extends AnimatorListenerAdapter {
        C1875a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            animator.end();
        }
    }

    /* renamed from: com.google.android.material.timepicker.ClockHandView$b */
    public interface InterfaceC1876b {
        /* renamed from: a */
        void mo10936a(float f6, boolean z5);
    }

    public ClockHandView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2969c.materialClockStyle);
    }

    public ClockHandView(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.f8991g = new ValueAnimator();
        this.f8998n = new ArrayList();
        Paint paint = new Paint();
        this.f9001q = paint;
        this.f9002r = new RectF();
        this.f9008x = 1;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2979m.ClockHandView, i6, C2978l.Widget_MaterialComponents_TimePicker_Clock);
        this.f8989c = C3488a.m17280f(context, C2969c.motionDurationLong2, 200);
        this.f8990f = C3488a.m17281g(context, C2969c.motionEasingEmphasizedInterpolator, C3008b.f13145b);
        this.f9007w = obtainStyledAttributes.getDimensionPixelSize(C2979m.ClockHandView_materialCircleRadius, 0);
        this.f8999o = obtainStyledAttributes.getDimensionPixelSize(C2979m.ClockHandView_selectorSize, 0);
        this.f9003s = getResources().getDimensionPixelSize(C2971e.material_clock_hand_stroke_width);
        this.f9000p = r7.getDimensionPixelSize(C2971e.material_clock_hand_center_dot_radius);
        int color = obtainStyledAttributes.getColor(C2979m.ClockHandView_clockHandColor, 0);
        paint.setAntiAlias(true);
        paint.setColor(color);
        m10951n(0.0f);
        this.f8996l = ViewConfiguration.get(context).getScaledTouchSlop();
        C0664b1.m3560F0(this, 2);
        obtainStyledAttributes.recycle();
    }

    /* renamed from: c */
    private void m10938c(float f6, float f7) {
        this.f9008x = C3472a.m17076a((float) (getWidth() / 2), (float) (getHeight() / 2), f6, f7) > ((float) m10941h(2)) + C1698e0.m9797e(getContext(), 12) ? 1 : 2;
    }

    /* renamed from: d */
    private void m10939d(Canvas canvas) {
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        float f6 = width;
        float m10941h = m10941h(this.f9008x);
        float cos = (((float) Math.cos(this.f9006v)) * m10941h) + f6;
        float f7 = height;
        float sin = (m10941h * ((float) Math.sin(this.f9006v))) + f7;
        this.f9001q.setStrokeWidth(0.0f);
        canvas.drawCircle(cos, sin, this.f8999o, this.f9001q);
        double sin2 = Math.sin(this.f9006v);
        double cos2 = Math.cos(this.f9006v);
        this.f9001q.setStrokeWidth(this.f9003s);
        canvas.drawLine(f6, f7, width + ((int) (cos2 * r7)), height + ((int) (r7 * sin2)), this.f9001q);
        canvas.drawCircle(f6, f7, this.f9000p, this.f9001q);
    }

    /* renamed from: f */
    private int m10940f(float f6, float f7) {
        int degrees = ((int) Math.toDegrees(Math.atan2(f7 - (getHeight() / 2), f6 - (getWidth() / 2)))) + 90;
        return degrees < 0 ? degrees + 360 : degrees;
    }

    /* renamed from: h */
    private int m10941h(int i6) {
        return i6 == 2 ? Math.round(this.f9007w * 0.66f) : this.f9007w;
    }

    /* renamed from: j */
    private Pair<Float, Float> m10942j(float f6) {
        float m10948g = m10948g();
        if (Math.abs(m10948g - f6) > 180.0f) {
            if (m10948g > 180.0f && f6 < 180.0f) {
                f6 += 360.0f;
            }
            if (m10948g < 180.0f && f6 > 180.0f) {
                m10948g += 360.0f;
            }
        }
        return new Pair<>(Float.valueOf(m10948g), Float.valueOf(f6));
    }

    /* renamed from: k */
    private boolean m10943k(float f6, float f7, boolean z5, boolean z6, boolean z7) {
        float m10940f = m10940f(f6, f7);
        boolean z8 = false;
        boolean z9 = m10948g() != m10940f;
        if (z6 && z9) {
            return true;
        }
        if (!z9 && !z5) {
            return false;
        }
        if (z7 && this.f8992h) {
            z8 = true;
        }
        m10952o(m10940f, z8);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public /* synthetic */ void m10944l(ValueAnimator valueAnimator) {
        m10945p(((Float) valueAnimator.getAnimatedValue()).floatValue(), true);
    }

    /* renamed from: p */
    private void m10945p(float f6, boolean z5) {
        float f7 = f6 % 360.0f;
        this.f9004t = f7;
        this.f9006v = Math.toRadians(f7 - 90.0f);
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        float m10941h = m10941h(this.f9008x);
        float cos = width + (((float) Math.cos(this.f9006v)) * m10941h);
        float sin = height + (m10941h * ((float) Math.sin(this.f9006v)));
        RectF rectF = this.f9002r;
        int i6 = this.f8999o;
        rectF.set(cos - i6, sin - i6, cos + i6, sin + i6);
        Iterator<InterfaceC1876b> it = this.f8998n.iterator();
        while (it.hasNext()) {
            it.next().mo10936a(f7, z5);
        }
        invalidate();
    }

    /* renamed from: b */
    public void m10946b(InterfaceC1876b interfaceC1876b) {
        this.f8998n.add(interfaceC1876b);
    }

    /* renamed from: e */
    public RectF m10947e() {
        return this.f9002r;
    }

    /* renamed from: g */
    public float m10948g() {
        return this.f9004t;
    }

    /* renamed from: i */
    public int m10949i() {
        return this.f8999o;
    }

    /* renamed from: m */
    public void m10950m(int i6) {
        this.f9007w = i6;
        invalidate();
    }

    /* renamed from: n */
    public void m10951n(float f6) {
        m10952o(f6, false);
    }

    /* renamed from: o */
    public void m10952o(float f6, boolean z5) {
        ValueAnimator valueAnimator = this.f8991g;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (!z5) {
            m10945p(f6, false);
            return;
        }
        Pair<Float, Float> m10942j = m10942j(f6);
        this.f8991g.setFloatValues(((Float) m10942j.first).floatValue(), ((Float) m10942j.second).floatValue());
        this.f8991g.setDuration(this.f8989c);
        this.f8991g.setInterpolator(this.f8990f);
        this.f8991g.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.timepicker.b
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                ClockHandView.this.m10944l(valueAnimator2);
            }
        });
        this.f8991g.addListener(new C1875a());
        this.f8991g.start();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        m10939d(canvas);
    }

    @Override // android.view.View
    protected void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        super.onLayout(z5, i6, i7, i8, i9);
        if (this.f8991g.isRunning()) {
            return;
        }
        m10951n(m10948g());
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z5;
        boolean z6;
        boolean z7;
        int actionMasked = motionEvent.getActionMasked();
        float x5 = motionEvent.getX();
        float y5 = motionEvent.getY();
        if (actionMasked == 0) {
            this.f8993i = x5;
            this.f8994j = y5;
            this.f8995k = true;
            this.f9005u = false;
            z5 = false;
            z6 = true;
        } else {
            if (actionMasked == 1 || actionMasked == 2) {
                int i6 = (int) (x5 - this.f8993i);
                int i7 = (int) (y5 - this.f8994j);
                this.f8995k = (i6 * i6) + (i7 * i7) > this.f8996l;
                z5 = this.f9005u;
                boolean z8 = actionMasked == 1;
                if (this.f8997m) {
                    m10938c(x5, y5);
                }
                z7 = z8;
                z6 = false;
                this.f9005u |= m10943k(x5, y5, z5, z6, z7);
                return true;
            }
            z5 = false;
            z6 = false;
        }
        z7 = false;
        this.f9005u |= m10943k(x5, y5, z5, z6, z7);
        return true;
    }

    /* renamed from: q */
    void m10953q(boolean z5) {
        if (this.f8997m && !z5) {
            this.f9008x = 1;
        }
        this.f8997m = z5;
        invalidate();
    }
}
