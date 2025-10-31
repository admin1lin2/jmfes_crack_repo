package com.google.android.material.slider;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.widget.SeekBar;
import androidx.core.graphics.drawable.C0537a;
import androidx.core.view.C0664b1;
import androidx.core.view.accessibility.C0634c0;
import com.google.android.material.internal.C1690a0;
import com.google.android.material.internal.C1695d;
import com.google.android.material.internal.C1698e0;
import com.google.android.material.internal.InterfaceC1696d0;
import com.google.android.material.slider.BaseSlider;
import com.google.android.material.slider.InterfaceC1793a;
import com.google.android.material.slider.InterfaceC1794b;
import java.math.BigDecimal;
import java.math.MathContext;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import p004a3.C0014d;
import p022d.C2348a;
import p026d3.C2365h;
import p026d3.C2370m;
import p040f3.C2441a;
import p047g3.C2476a;
import p088m2.C2969c;
import p088m2.C2970d;
import p088m2.C2971e;
import p088m2.C2977k;
import p088m2.C2978l;
import p088m2.C2979m;
import p095n2.C3008b;
import p140u2.C3380d;
import p143v.C3425a;
import p161y.AbstractC3480a;
import p164y2.C3488a;

/* loaded from: classes.dex */
abstract class BaseSlider<S extends BaseSlider<S, L, T>, L extends InterfaceC1793a<S>, T extends InterfaceC1794b<S>> extends View {

    /* renamed from: j0 */
    private static final String f8505j0 = "BaseSlider";

    /* renamed from: k0 */
    static final int f8506k0 = C2978l.Widget_MaterialComponents_Slider;

    /* renamed from: l0 */
    private static final int f8507l0 = C2969c.motionDurationMedium4;

    /* renamed from: m0 */
    private static final int f8508m0 = C2969c.motionDurationShort3;

    /* renamed from: n0 */
    private static final int f8509n0 = C2969c.motionEasingEmphasizedInterpolator;

    /* renamed from: o0 */
    private static final int f8510o0 = C2969c.motionEasingEmphasizedAccelerateInterpolator;

    /* renamed from: A */
    private int f8511A;

    /* renamed from: B */
    private int f8512B;

    /* renamed from: C */
    private int f8513C;

    /* renamed from: D */
    private int f8514D;

    /* renamed from: E */
    private int f8515E;

    /* renamed from: F */
    private int f8516F;

    /* renamed from: G */
    private int f8517G;

    /* renamed from: H */
    private float f8518H;

    /* renamed from: I */
    private MotionEvent f8519I;

    /* renamed from: J */
    private boolean f8520J;

    /* renamed from: K */
    private float f8521K;

    /* renamed from: L */
    private float f8522L;

    /* renamed from: M */
    private ArrayList<Float> f8523M;

    /* renamed from: N */
    private int f8524N;

    /* renamed from: O */
    private int f8525O;

    /* renamed from: P */
    private float f8526P;

    /* renamed from: Q */
    private float[] f8527Q;

    /* renamed from: R */
    private boolean f8528R;

    /* renamed from: S */
    private int f8529S;

    /* renamed from: T */
    private boolean f8530T;

    /* renamed from: U */
    private boolean f8531U;

    /* renamed from: V */
    private boolean f8532V;

    /* renamed from: W */
    private ColorStateList f8533W;

    /* renamed from: a0 */
    private ColorStateList f8534a0;

    /* renamed from: b0 */
    private ColorStateList f8535b0;

    /* renamed from: c */
    private final Paint f8536c;

    /* renamed from: c0 */
    private ColorStateList f8537c0;

    /* renamed from: d0 */
    private ColorStateList f8538d0;

    /* renamed from: e0 */
    private final C2365h f8539e0;

    /* renamed from: f */
    private final Paint f8540f;

    /* renamed from: f0 */
    private Drawable f8541f0;

    /* renamed from: g */
    private final Paint f8542g;

    /* renamed from: g0 */
    private List<Drawable> f8543g0;

    /* renamed from: h */
    private final Paint f8544h;

    /* renamed from: h0 */
    private float f8545h0;

    /* renamed from: i */
    private final Paint f8546i;

    /* renamed from: i0 */
    private int f8547i0;

    /* renamed from: j */
    private final Paint f8548j;

    /* renamed from: k */
    private final C1790d f8549k;

    /* renamed from: l */
    private final AccessibilityManager f8550l;

    /* renamed from: m */
    private BaseSlider<S, L, T>.RunnableC1789c f8551m;

    /* renamed from: n */
    private int f8552n;

    /* renamed from: o */
    private final List<C2476a> f8553o;

    /* renamed from: p */
    private final List<L> f8554p;

    /* renamed from: q */
    private final List<T> f8555q;

    /* renamed from: r */
    private boolean f8556r;

    /* renamed from: s */
    private ValueAnimator f8557s;

    /* renamed from: t */
    private ValueAnimator f8558t;

    /* renamed from: u */
    private final int f8559u;

    /* renamed from: v */
    private int f8560v;

    /* renamed from: w */
    private int f8561w;

    /* renamed from: x */
    private int f8562x;

    /* renamed from: y */
    private int f8563y;

    /* renamed from: z */
    private int f8564z;

    static class SliderState extends View.BaseSavedState {
        public static final Parcelable.Creator<SliderState> CREATOR = new C1786a();

        /* renamed from: c */
        float f8565c;

        /* renamed from: f */
        float f8566f;

        /* renamed from: g */
        ArrayList<Float> f8567g;

        /* renamed from: h */
        float f8568h;

        /* renamed from: i */
        boolean f8569i;

        /* renamed from: com.google.android.material.slider.BaseSlider$SliderState$a */
        class C1786a implements Parcelable.Creator<SliderState> {
            C1786a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SliderState createFromParcel(Parcel parcel) {
                return new SliderState(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SliderState[] newArray(int i6) {
                return new SliderState[i6];
            }
        }

        private SliderState(Parcel parcel) {
            super(parcel);
            this.f8565c = parcel.readFloat();
            this.f8566f = parcel.readFloat();
            ArrayList<Float> arrayList = new ArrayList<>();
            this.f8567g = arrayList;
            parcel.readList(arrayList, Float.class.getClassLoader());
            this.f8568h = parcel.readFloat();
            this.f8569i = parcel.createBooleanArray()[0];
        }

        /* synthetic */ SliderState(Parcel parcel, C1787a c1787a) {
            this(parcel);
        }

        SliderState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i6) {
            super.writeToParcel(parcel, i6);
            parcel.writeFloat(this.f8565c);
            parcel.writeFloat(this.f8566f);
            parcel.writeList(this.f8567g);
            parcel.writeFloat(this.f8568h);
            parcel.writeBooleanArray(new boolean[]{this.f8569i});
        }
    }

    /* renamed from: com.google.android.material.slider.BaseSlider$a */
    class C1787a implements ValueAnimator.AnimatorUpdateListener {
        C1787a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            Iterator it = BaseSlider.this.f8553o.iterator();
            while (it.hasNext()) {
                ((C2476a) it.next()).m13335B0(floatValue);
            }
            C0664b1.m3620l0(BaseSlider.this);
        }
    }

    /* renamed from: com.google.android.material.slider.BaseSlider$b */
    class C1788b extends AnimatorListenerAdapter {
        C1788b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            InterfaceC1696d0 m9800h = C1698e0.m9800h(BaseSlider.this);
            Iterator it = BaseSlider.this.f8553o.iterator();
            while (it.hasNext()) {
                m9800h.mo9783b((C2476a) it.next());
            }
        }
    }

    /* renamed from: com.google.android.material.slider.BaseSlider$c */
    private class RunnableC1789c implements Runnable {

        /* renamed from: c */
        int f8572c;

        private RunnableC1789c() {
            this.f8572c = -1;
        }

        /* synthetic */ RunnableC1789c(BaseSlider baseSlider, C1787a c1787a) {
            this();
        }

        /* renamed from: a */
        void m10383a(int i6) {
            this.f8572c = i6;
        }

        @Override // java.lang.Runnable
        public void run() {
            BaseSlider.this.f8549k.m17202W(this.f8572c, 4);
        }
    }

    /* renamed from: com.google.android.material.slider.BaseSlider$d */
    private static class C1790d extends AbstractC3480a {

        /* renamed from: q */
        private final BaseSlider<?, ?, ?> f8574q;

        /* renamed from: r */
        final Rect f8575r;

        C1790d(BaseSlider<?, ?, ?> baseSlider) {
            super(baseSlider);
            this.f8575r = new Rect();
            this.f8574q = baseSlider;
        }

        /* renamed from: Y */
        private String m10384Y(int i6) {
            Context context;
            int i7;
            if (i6 == this.f8574q.getValues().size() - 1) {
                context = this.f8574q.getContext();
                i7 = C2977k.material_slider_range_end;
            } else {
                if (i6 != 0) {
                    return "";
                }
                context = this.f8574q.getContext();
                i7 = C2977k.material_slider_range_start;
            }
            return context.getString(i7);
        }

        @Override // p161y.AbstractC3480a
        /* renamed from: B */
        protected int mo9028B(float f6, float f7) {
            for (int i6 = 0; i6 < this.f8574q.getValues().size(); i6++) {
                this.f8574q.m10380g0(i6, this.f8575r);
                if (this.f8575r.contains((int) f6, (int) f7)) {
                    return i6;
                }
            }
            return -1;
        }

        @Override // p161y.AbstractC3480a
        /* renamed from: C */
        protected void mo9029C(List<Integer> list) {
            for (int i6 = 0; i6 < this.f8574q.getValues().size(); i6++) {
                list.add(Integer.valueOf(i6));
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x002e, code lost:
        
            if (r4.f8574q.m10342e0(r5, r7.getFloat("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE")) != false) goto L17;
         */
        @Override // p161y.AbstractC3480a
        /* renamed from: L */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        protected boolean mo9030L(int r5, int r6, android.os.Bundle r7) {
            /*
                r4 = this;
                com.google.android.material.slider.BaseSlider<?, ?, ?> r0 = r4.f8574q
                boolean r0 = r0.isEnabled()
                r1 = 0
                if (r0 != 0) goto La
                return r1
            La:
                r0 = 4096(0x1000, float:5.74E-42)
                r2 = 1
                r3 = 8192(0x2000, float:1.148E-41)
                if (r6 == r0) goto L3f
                if (r6 == r3) goto L3f
                r0 = 16908349(0x102003d, float:2.38774E-38)
                if (r6 == r0) goto L19
                return r1
            L19:
                if (r7 == 0) goto L3e
                java.lang.String r6 = "android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE"
                boolean r0 = r7.containsKey(r6)
                if (r0 != 0) goto L24
                goto L3e
            L24:
                float r6 = r7.getFloat(r6)
                com.google.android.material.slider.BaseSlider<?, ?, ?> r7 = r4.f8574q
                boolean r6 = com.google.android.material.slider.BaseSlider.m10339d(r7, r5, r6)
                if (r6 == 0) goto L3e
            L30:
                com.google.android.material.slider.BaseSlider<?, ?, ?> r6 = r4.f8574q
                com.google.android.material.slider.BaseSlider.m10341e(r6)
                com.google.android.material.slider.BaseSlider<?, ?, ?> r6 = r4.f8574q
                r6.postInvalidate()
                r4.m17194E(r5)
                return r2
            L3e:
                return r1
            L3f:
                com.google.android.material.slider.BaseSlider<?, ?, ?> r7 = r4.f8574q
                r0 = 20
                float r7 = com.google.android.material.slider.BaseSlider.m10343f(r7, r0)
                if (r6 != r3) goto L4a
                float r7 = -r7
            L4a:
                com.google.android.material.slider.BaseSlider<?, ?, ?> r6 = r4.f8574q
                boolean r6 = r6.m10378I()
                if (r6 == 0) goto L53
                float r7 = -r7
            L53:
                com.google.android.material.slider.BaseSlider<?, ?, ?> r6 = r4.f8574q
                java.util.List r6 = r6.getValues()
                java.lang.Object r6 = r6.get(r5)
                java.lang.Float r6 = (java.lang.Float) r6
                float r6 = r6.floatValue()
                float r6 = r6 + r7
                com.google.android.material.slider.BaseSlider<?, ?, ?> r7 = r4.f8574q
                float r7 = r7.getValueFrom()
                com.google.android.material.slider.BaseSlider<?, ?, ?> r0 = r4.f8574q
                float r0 = r0.getValueTo()
                float r6 = p143v.C3425a.m16975a(r6, r7, r0)
                com.google.android.material.slider.BaseSlider<?, ?, ?> r7 = r4.f8574q
                boolean r6 = com.google.android.material.slider.BaseSlider.m10339d(r7, r5, r6)
                if (r6 == 0) goto L7d
                goto L30
            L7d:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.slider.BaseSlider.C1790d.mo9030L(int, int, android.os.Bundle):boolean");
        }

        @Override // p161y.AbstractC3480a
        /* renamed from: P */
        protected void mo9032P(int i6, C0634c0 c0634c0) {
            c0634c0.m3452b(C0634c0.a.f3361L);
            List<Float> values = this.f8574q.getValues();
            float floatValue = values.get(i6).floatValue();
            float valueFrom = this.f8574q.getValueFrom();
            float valueTo = this.f8574q.getValueTo();
            if (this.f8574q.isEnabled()) {
                if (floatValue > valueFrom) {
                    c0634c0.m3450a(8192);
                }
                if (floatValue < valueTo) {
                    c0634c0.m3450a(4096);
                }
            }
            c0634c0.m3486v0(C0634c0.d.m3500a(1, valueFrom, valueTo, floatValue));
            c0634c0.m3455c0(SeekBar.class.getName());
            StringBuilder sb = new StringBuilder();
            if (this.f8574q.getContentDescription() != null) {
                sb.append(this.f8574q.getContentDescription());
                sb.append(",");
            }
            String m10376z = this.f8574q.m10376z(floatValue);
            String string = this.f8574q.getContext().getString(C2977k.material_slider_value);
            if (values.size() > 1) {
                string = m10384Y(i6);
            }
            sb.append(String.format(Locale.US, "%s, %s", string, m10376z));
            c0634c0.m3461g0(sb.toString());
            this.f8574q.m10380g0(i6, this.f8575r);
            c0634c0.m3447X(this.f8575r);
        }
    }

    public BaseSlider(Context context) {
        this(context, null);
    }

    public BaseSlider(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2969c.sliderStyle);
    }

    public BaseSlider(Context context, AttributeSet attributeSet, int i6) {
        super(C2441a.m13271c(context, attributeSet, i6, f8506k0), attributeSet, i6);
        this.f8553o = new ArrayList();
        this.f8554p = new ArrayList();
        this.f8555q = new ArrayList();
        this.f8556r = false;
        this.f8520J = false;
        this.f8523M = new ArrayList<>();
        this.f8524N = -1;
        this.f8525O = -1;
        this.f8526P = 0.0f;
        this.f8528R = true;
        this.f8531U = false;
        C2365h c2365h = new C2365h();
        this.f8539e0 = c2365h;
        this.f8543g0 = Collections.emptyList();
        this.f8547i0 = 0;
        Context context2 = getContext();
        Paint paint = new Paint();
        this.f8536c = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        Paint paint2 = new Paint();
        this.f8540f = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        Paint paint3 = new Paint(1);
        this.f8542g = paint3;
        paint3.setStyle(Paint.Style.FILL);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        Paint paint4 = new Paint(1);
        this.f8544h = paint4;
        paint4.setStyle(Paint.Style.FILL);
        Paint paint5 = new Paint();
        this.f8546i = paint5;
        paint5.setStyle(Paint.Style.STROKE);
        paint5.setStrokeCap(Paint.Cap.ROUND);
        Paint paint6 = new Paint();
        this.f8548j = paint6;
        paint6.setStyle(Paint.Style.STROKE);
        paint6.setStrokeCap(Paint.Cap.ROUND);
        m10317J(context2.getResources());
        m10330X(context2, attributeSet, i6);
        setFocusable(true);
        setClickable(true);
        c2365h.m12791i0(2);
        this.f8559u = ViewConfiguration.get(context2).getScaledTouchSlop();
        C1790d c1790d = new C1790d(this);
        this.f8549k = c1790d;
        C0664b1.m3638u0(this, c1790d);
        this.f8550l = (AccessibilityManager) getContext().getSystemService("accessibility");
    }

    /* renamed from: A */
    private static float m10310A(ValueAnimator valueAnimator, float f6) {
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            return f6;
        }
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        valueAnimator.cancel();
        return floatValue;
    }

    /* renamed from: B */
    private float m10311B(int i6, float f6) {
        float minSeparation = getMinSeparation();
        if (this.f8547i0 == 0) {
            minSeparation = m10362p(minSeparation);
        }
        if (m10378I()) {
            minSeparation = -minSeparation;
        }
        int i7 = i6 + 1;
        int i8 = i6 - 1;
        return C3425a.m16975a(f6, i8 < 0 ? this.f8521K : this.f8523M.get(i8).floatValue() + minSeparation, i7 >= this.f8523M.size() ? this.f8522L : this.f8523M.get(i7).floatValue() - minSeparation);
    }

    /* renamed from: C */
    private int m10312C(ColorStateList colorStateList) {
        return colorStateList.getColorForState(getDrawableState(), colorStateList.getDefaultColor());
    }

    /* renamed from: E */
    private Drawable m10313E(Drawable drawable) {
        Drawable newDrawable = drawable.mutate().getConstantState().newDrawable();
        m10345g(newDrawable);
        return newDrawable;
    }

    /* renamed from: F */
    private void m10314F() {
        this.f8536c.setStrokeWidth(this.f8513C);
        this.f8540f.setStrokeWidth(this.f8513C);
        this.f8546i.setStrokeWidth(this.f8513C / 2.0f);
        this.f8548j.setStrokeWidth(this.f8513C / 2.0f);
    }

    /* renamed from: G */
    private boolean m10315G() {
        ViewParent parent = getParent();
        while (true) {
            if (!(parent instanceof ViewGroup)) {
                return false;
            }
            ViewGroup viewGroup = (ViewGroup) parent;
            if ((viewGroup.canScrollVertically(1) || viewGroup.canScrollVertically(-1)) && viewGroup.shouldDelayChildPressedState()) {
                return true;
            }
            parent = parent.getParent();
        }
    }

    /* renamed from: H */
    private boolean m10316H(float f6) {
        double doubleValue = new BigDecimal(Float.toString(f6)).divide(new BigDecimal(Float.toString(this.f8526P)), MathContext.DECIMAL64).doubleValue();
        return Math.abs(((double) Math.round(doubleValue)) - doubleValue) < 1.0E-4d;
    }

    /* renamed from: J */
    private void m10317J(Resources resources) {
        this.f8564z = resources.getDimensionPixelSize(C2971e.mtrl_slider_widget_height);
        int dimensionPixelOffset = resources.getDimensionPixelOffset(C2971e.mtrl_slider_track_side_padding);
        this.f8560v = dimensionPixelOffset;
        this.f8514D = dimensionPixelOffset;
        this.f8561w = resources.getDimensionPixelSize(C2971e.mtrl_slider_thumb_radius);
        this.f8562x = resources.getDimensionPixelSize(C2971e.mtrl_slider_track_height);
        this.f8517G = resources.getDimensionPixelSize(C2971e.mtrl_slider_label_padding);
    }

    /* renamed from: K */
    private void m10318K() {
        if (this.f8526P <= 0.0f) {
            return;
        }
        m10353k0();
        int min = Math.min((int) (((this.f8522L - this.f8521K) / this.f8526P) + 1.0f), (this.f8529S / (this.f8513C * 2)) + 1);
        float[] fArr = this.f8527Q;
        if (fArr == null || fArr.length != min * 2) {
            this.f8527Q = new float[min * 2];
        }
        float f6 = this.f8529S / (min - 1);
        for (int i6 = 0; i6 < min * 2; i6 += 2) {
            float[] fArr2 = this.f8527Q;
            fArr2[i6] = this.f8514D + ((i6 / 2.0f) * f6);
            fArr2[i6 + 1] = m10354l();
        }
    }

    /* renamed from: L */
    private void m10319L(Canvas canvas, int i6, int i7) {
        if (m10336b0()) {
            int m10325R = (int) (this.f8514D + (m10325R(this.f8523M.get(this.f8525O).floatValue()) * i6));
            if (Build.VERSION.SDK_INT < 28) {
                int i8 = this.f8516F;
                canvas.clipRect(m10325R - i8, i7 - i8, m10325R + i8, i8 + i7, Region.Op.UNION);
            }
            canvas.drawCircle(m10325R, i7, this.f8516F, this.f8544h);
        }
    }

    /* renamed from: M */
    private void m10320M(Canvas canvas) {
        if (!this.f8528R || this.f8526P <= 0.0f) {
            return;
        }
        float[] activeRange = getActiveRange();
        int m10329W = m10329W(this.f8527Q, activeRange[0]);
        int m10329W2 = m10329W(this.f8527Q, activeRange[1]);
        int i6 = m10329W * 2;
        canvas.drawPoints(this.f8527Q, 0, i6, this.f8546i);
        int i7 = m10329W2 * 2;
        canvas.drawPoints(this.f8527Q, i6, i7 - i6, this.f8548j);
        float[] fArr = this.f8527Q;
        canvas.drawPoints(fArr, i7, fArr.length - i7, this.f8546i);
    }

    /* renamed from: N */
    private boolean m10321N() {
        int max = this.f8560v + Math.max(Math.max(this.f8515E - this.f8561w, 0), Math.max((this.f8513C - this.f8562x) / 2, 0));
        if (this.f8514D == max) {
            return false;
        }
        this.f8514D = max;
        if (!C0664b1.m3595Y(this)) {
            return true;
        }
        m10349i0(getWidth());
        return true;
    }

    /* renamed from: O */
    private boolean m10322O() {
        int max = Math.max(this.f8564z, Math.max(this.f8513C + getPaddingTop() + getPaddingBottom(), (this.f8515E * 2) + getPaddingTop() + getPaddingBottom()));
        if (max == this.f8511A) {
            return false;
        }
        this.f8511A = max;
        return true;
    }

    /* renamed from: P */
    private boolean m10323P(int i6) {
        int i7 = this.f8525O;
        int m16977c = (int) C3425a.m16977c(i7 + i6, 0L, this.f8523M.size() - 1);
        this.f8525O = m16977c;
        if (m16977c == i7) {
            return false;
        }
        if (this.f8524N != -1) {
            this.f8524N = m16977c;
        }
        m10347h0();
        postInvalidate();
        return true;
    }

    /* renamed from: Q */
    private boolean m10324Q(int i6) {
        if (m10378I()) {
            i6 = i6 == Integer.MIN_VALUE ? Integer.MAX_VALUE : -i6;
        }
        return m10323P(i6);
    }

    /* renamed from: R */
    private float m10325R(float f6) {
        float f7 = this.f8521K;
        float f8 = (f6 - f7) / (this.f8522L - f7);
        return m10378I() ? 1.0f - f8 : f8;
    }

    /* renamed from: S */
    private Boolean m10326S(int i6, KeyEvent keyEvent) {
        if (i6 == 61) {
            return keyEvent.hasNoModifiers() ? Boolean.valueOf(m10323P(1)) : keyEvent.isShiftPressed() ? Boolean.valueOf(m10323P(-1)) : Boolean.FALSE;
        }
        if (i6 != 66) {
            if (i6 != 81) {
                if (i6 == 69) {
                    m10323P(-1);
                    return Boolean.TRUE;
                }
                if (i6 != 70) {
                    switch (i6) {
                        case 21:
                            m10324Q(-1);
                            break;
                        case 22:
                            m10324Q(1);
                            break;
                    }
                    return Boolean.TRUE;
                }
            }
            m10323P(1);
            return Boolean.TRUE;
        }
        this.f8524N = this.f8525O;
        postInvalidate();
        return Boolean.TRUE;
    }

    /* renamed from: T */
    private void m10327T() {
        Iterator<T> it = this.f8555q.iterator();
        while (it.hasNext()) {
            it.next().m10393a(this);
        }
    }

    /* renamed from: U */
    private void m10328U() {
        Iterator<T> it = this.f8555q.iterator();
        while (it.hasNext()) {
            it.next().m10394b(this);
        }
    }

    /* renamed from: W */
    private static int m10329W(float[] fArr, float f6) {
        return Math.round(f6 * ((fArr.length / 2) - 1));
    }

    /* renamed from: X */
    private void m10330X(Context context, AttributeSet attributeSet, int i6) {
        TypedArray m9678i = C1690a0.m9678i(context, attributeSet, C2979m.Slider, i6, f8506k0, new int[0]);
        this.f8552n = m9678i.getResourceId(C2979m.Slider_labelStyle, C2978l.Widget_MaterialComponents_Tooltip);
        this.f8521K = m9678i.getFloat(C2979m.Slider_android_valueFrom, 0.0f);
        this.f8522L = m9678i.getFloat(C2979m.Slider_android_valueTo, 1.0f);
        setValues(Float.valueOf(this.f8521K));
        this.f8526P = m9678i.getFloat(C2979m.Slider_android_stepSize, 0.0f);
        this.f8563y = (int) Math.ceil(m9678i.getDimension(C2979m.Slider_minTouchTargetSize, (float) Math.ceil(C1698e0.m9797e(getContext(), 48))));
        int i7 = C2979m.Slider_trackColor;
        boolean hasValue = m9678i.hasValue(i7);
        int i8 = hasValue ? i7 : C2979m.Slider_trackColorInactive;
        if (!hasValue) {
            i7 = C2979m.Slider_trackColorActive;
        }
        ColorStateList m102a = C0014d.m102a(context, m9678i, i8);
        if (m102a == null) {
            m102a = C2348a.m12577a(context, C2970d.material_slider_inactive_track_color);
        }
        setTrackInactiveTintList(m102a);
        ColorStateList m102a2 = C0014d.m102a(context, m9678i, i7);
        if (m102a2 == null) {
            m102a2 = C2348a.m12577a(context, C2970d.material_slider_active_track_color);
        }
        setTrackActiveTintList(m102a2);
        this.f8539e0.m12783b0(C0014d.m102a(context, m9678i, C2979m.Slider_thumbColor));
        int i9 = C2979m.Slider_thumbStrokeColor;
        if (m9678i.hasValue(i9)) {
            setThumbStrokeColor(C0014d.m102a(context, m9678i, i9));
        }
        setThumbStrokeWidth(m9678i.getDimension(C2979m.Slider_thumbStrokeWidth, 0.0f));
        ColorStateList m102a3 = C0014d.m102a(context, m9678i, C2979m.Slider_haloColor);
        if (m102a3 == null) {
            m102a3 = C2348a.m12577a(context, C2970d.material_slider_halo_color);
        }
        setHaloTintList(m102a3);
        this.f8528R = m9678i.getBoolean(C2979m.Slider_tickVisible, true);
        int i10 = C2979m.Slider_tickColor;
        boolean hasValue2 = m9678i.hasValue(i10);
        int i11 = hasValue2 ? i10 : C2979m.Slider_tickColorInactive;
        if (!hasValue2) {
            i10 = C2979m.Slider_tickColorActive;
        }
        ColorStateList m102a4 = C0014d.m102a(context, m9678i, i11);
        if (m102a4 == null) {
            m102a4 = C2348a.m12577a(context, C2970d.material_slider_inactive_tick_marks_color);
        }
        setTickInactiveTintList(m102a4);
        ColorStateList m102a5 = C0014d.m102a(context, m9678i, i10);
        if (m102a5 == null) {
            m102a5 = C2348a.m12577a(context, C2970d.material_slider_active_tick_marks_color);
        }
        setTickActiveTintList(m102a5);
        setThumbRadius(m9678i.getDimensionPixelSize(C2979m.Slider_thumbRadius, 0));
        setHaloRadius(m9678i.getDimensionPixelSize(C2979m.Slider_haloRadius, 0));
        setThumbElevation(m9678i.getDimension(C2979m.Slider_thumbElevation, 0.0f));
        setTrackHeight(m9678i.getDimensionPixelSize(C2979m.Slider_trackHeight, 0));
        setLabelBehavior(m9678i.getInt(C2979m.Slider_labelBehavior, 0));
        if (!m9678i.getBoolean(C2979m.Slider_android_enabled, true)) {
            setEnabled(false);
        }
        m9678i.recycle();
    }

    /* renamed from: Y */
    private void m10331Y(int i6) {
        BaseSlider<S, L, T>.RunnableC1789c runnableC1789c = this.f8551m;
        if (runnableC1789c == null) {
            this.f8551m = new RunnableC1789c(this, null);
        } else {
            removeCallbacks(runnableC1789c);
        }
        this.f8551m.m10383a(i6);
        postDelayed(this.f8551m, 200L);
    }

    /* renamed from: Z */
    private void m10332Z(C2476a c2476a, float f6) {
        c2476a.m13336C0(m10376z(f6));
        int m10325R = (this.f8514D + ((int) (m10325R(f6) * this.f8529S))) - (c2476a.getIntrinsicWidth() / 2);
        int m10354l = m10354l() - (this.f8517G + this.f8515E);
        c2476a.setBounds(m10325R, m10354l - c2476a.getIntrinsicHeight(), c2476a.getIntrinsicWidth() + m10325R, m10354l);
        Rect rect = new Rect(c2476a.getBounds());
        C1695d.m9786c(C1698e0.m9799g(this), this, rect);
        c2476a.setBounds(rect);
        C1698e0.m9800h(this).mo9782a(c2476a);
    }

    /* renamed from: a0 */
    private boolean m10334a0() {
        return this.f8512B == 3;
    }

    /* renamed from: b0 */
    private boolean m10336b0() {
        return this.f8530T || !(getBackground() instanceof RippleDrawable);
    }

    /* renamed from: c0 */
    private boolean m10338c0(float f6) {
        return m10342e0(this.f8524N, f6);
    }

    /* renamed from: d0 */
    private double m10340d0(float f6) {
        float f7 = this.f8526P;
        if (f7 <= 0.0f) {
            return f6;
        }
        return Math.round(f6 * r0) / ((int) ((this.f8522L - this.f8521K) / f7));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e0 */
    public boolean m10342e0(int i6, float f6) {
        this.f8525O = i6;
        if (Math.abs(f6 - this.f8523M.get(i6).floatValue()) < 1.0E-4d) {
            return false;
        }
        this.f8523M.set(i6, Float.valueOf(m10311B(i6, f6)));
        m10364q(i6);
        return true;
    }

    /* renamed from: f0 */
    private boolean m10344f0() {
        return m10338c0(getValueOfTouchPosition());
    }

    /* renamed from: g */
    private void m10345g(Drawable drawable) {
        int i6 = this.f8515E * 2;
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth == -1 && intrinsicHeight == -1) {
            drawable.setBounds(0, 0, i6, i6);
        } else {
            float max = i6 / Math.max(intrinsicWidth, intrinsicHeight);
            drawable.setBounds(0, 0, (int) (intrinsicWidth * max), (int) (intrinsicHeight * max));
        }
    }

    private float[] getActiveRange() {
        float floatValue = ((Float) Collections.max(getValues())).floatValue();
        float floatValue2 = ((Float) Collections.min(getValues())).floatValue();
        if (this.f8523M.size() == 1) {
            floatValue2 = this.f8521K;
        }
        float m10325R = m10325R(floatValue2);
        float m10325R2 = m10325R(floatValue);
        return m10378I() ? new float[]{m10325R2, m10325R} : new float[]{m10325R, m10325R2};
    }

    private float getValueOfTouchPosition() {
        double m10340d0 = m10340d0(this.f8545h0);
        if (m10378I()) {
            m10340d0 = 1.0d - m10340d0;
        }
        float f6 = this.f8522L;
        return (float) ((m10340d0 * (f6 - r3)) + this.f8521K);
    }

    private float getValueOfTouchPositionAbsolute() {
        float f6 = this.f8545h0;
        if (m10378I()) {
            f6 = 1.0f - f6;
        }
        float f7 = this.f8522L;
        float f8 = this.f8521K;
        return (f6 * (f7 - f8)) + f8;
    }

    /* renamed from: h */
    private void m10346h(C2476a c2476a) {
        c2476a.m13334A0(C1698e0.m9799g(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h0 */
    public void m10347h0() {
        if (m10336b0() || getMeasuredWidth() <= 0) {
            return;
        }
        Drawable background = getBackground();
        if (background instanceof RippleDrawable) {
            int m10325R = (int) ((m10325R(this.f8523M.get(this.f8525O).floatValue()) * this.f8529S) + this.f8514D);
            int m10354l = m10354l();
            int i6 = this.f8516F;
            C0537a.m3108l(background, m10325R - i6, m10354l - i6, m10325R + i6, m10354l + i6);
        }
    }

    /* renamed from: i */
    private Float m10348i(int i6) {
        float m10352k = this.f8531U ? m10352k(20) : m10350j();
        if (i6 == 21) {
            if (!m10378I()) {
                m10352k = -m10352k;
            }
            return Float.valueOf(m10352k);
        }
        if (i6 == 22) {
            if (m10378I()) {
                m10352k = -m10352k;
            }
            return Float.valueOf(m10352k);
        }
        if (i6 == 69) {
            return Float.valueOf(-m10352k);
        }
        if (i6 == 70 || i6 == 81) {
            return Float.valueOf(m10352k);
        }
        return null;
    }

    /* renamed from: i0 */
    private void m10349i0(int i6) {
        this.f8529S = Math.max(i6 - (this.f8514D * 2), 0);
        m10318K();
    }

    /* renamed from: j */
    private float m10350j() {
        float f6 = this.f8526P;
        if (f6 == 0.0f) {
            return 1.0f;
        }
        return f6;
    }

    /* renamed from: j0 */
    private void m10351j0() {
        boolean m10322O = m10322O();
        boolean m10321N = m10321N();
        if (m10322O) {
            requestLayout();
        } else if (m10321N) {
            postInvalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public float m10352k(int i6) {
        float m10350j = m10350j();
        return (this.f8522L - this.f8521K) / m10350j <= i6 ? m10350j : Math.round(r1 / r4) * m10350j;
    }

    /* renamed from: k0 */
    private void m10353k0() {
        if (this.f8532V) {
            m10359n0();
            m10361o0();
            m10357m0();
            m10363p0();
            m10355l0();
            m10369s0();
            this.f8532V = false;
        }
    }

    /* renamed from: l */
    private int m10354l() {
        return (this.f8511A / 2) + ((this.f8512B == 1 || m10334a0()) ? this.f8553o.get(0).getIntrinsicHeight() : 0);
    }

    /* renamed from: l0 */
    private void m10355l0() {
        float minSeparation = getMinSeparation();
        if (minSeparation < 0.0f) {
            throw new IllegalStateException(String.format("minSeparation(%s) must be greater or equal to 0", Float.valueOf(minSeparation)));
        }
        float f6 = this.f8526P;
        if (f6 <= 0.0f || minSeparation <= 0.0f) {
            return;
        }
        if (this.f8547i0 != 1) {
            throw new IllegalStateException(String.format("minSeparation(%s) cannot be set as a dimension when using stepSize(%s)", Float.valueOf(minSeparation), Float.valueOf(this.f8526P)));
        }
        if (minSeparation < f6 || !m10316H(minSeparation)) {
            throw new IllegalStateException(String.format("minSeparation(%s) must be greater or equal and a multiple of stepSize(%s) when using stepSize(%s)", Float.valueOf(minSeparation), Float.valueOf(this.f8526P), Float.valueOf(this.f8526P)));
        }
    }

    /* renamed from: m */
    private ValueAnimator m10356m(boolean z5) {
        int m17280f;
        Context context;
        int i6;
        TimeInterpolator timeInterpolator;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(m10310A(z5 ? this.f8558t : this.f8557s, z5 ? 0.0f : 1.0f), z5 ? 1.0f : 0.0f);
        if (z5) {
            m17280f = C3488a.m17280f(getContext(), f8507l0, 83);
            context = getContext();
            i6 = f8509n0;
            timeInterpolator = C3008b.f13148e;
        } else {
            m17280f = C3488a.m17280f(getContext(), f8508m0, 117);
            context = getContext();
            i6 = f8510o0;
            timeInterpolator = C3008b.f13146c;
        }
        TimeInterpolator m17281g = C3488a.m17281g(context, i6, timeInterpolator);
        ofFloat.setDuration(m17280f);
        ofFloat.setInterpolator(m17281g);
        ofFloat.addUpdateListener(new C1787a());
        return ofFloat;
    }

    /* renamed from: m0 */
    private void m10357m0() {
        if (this.f8526P > 0.0f && !m10365q0(this.f8522L)) {
            throw new IllegalStateException(String.format("The stepSize(%s) must be 0, or a factor of the valueFrom(%s)-valueTo(%s) range", Float.valueOf(this.f8526P), Float.valueOf(this.f8521K), Float.valueOf(this.f8522L)));
        }
    }

    /* renamed from: n */
    private void m10358n() {
        if (this.f8553o.size() > this.f8523M.size()) {
            List<C2476a> subList = this.f8553o.subList(this.f8523M.size(), this.f8553o.size());
            for (C2476a c2476a : subList) {
                if (C0664b1.m3594X(this)) {
                    m10360o(c2476a);
                }
            }
            subList.clear();
        }
        while (true) {
            if (this.f8553o.size() >= this.f8523M.size()) {
                break;
            }
            C2476a m13329u0 = C2476a.m13329u0(getContext(), null, 0, this.f8552n);
            this.f8553o.add(m13329u0);
            if (C0664b1.m3594X(this)) {
                m10346h(m13329u0);
            }
        }
        int i6 = this.f8553o.size() != 1 ? 1 : 0;
        Iterator<C2476a> it = this.f8553o.iterator();
        while (it.hasNext()) {
            it.next().m12796m0(i6);
        }
    }

    /* renamed from: n0 */
    private void m10359n0() {
        if (this.f8521K >= this.f8522L) {
            throw new IllegalStateException(String.format("valueFrom(%s) must be smaller than valueTo(%s)", Float.valueOf(this.f8521K), Float.valueOf(this.f8522L)));
        }
    }

    /* renamed from: o */
    private void m10360o(C2476a c2476a) {
        InterfaceC1696d0 m9800h = C1698e0.m9800h(this);
        if (m9800h != null) {
            m9800h.mo9783b(c2476a);
            c2476a.m13338w0(C1698e0.m9799g(this));
        }
    }

    /* renamed from: o0 */
    private void m10361o0() {
        if (this.f8522L <= this.f8521K) {
            throw new IllegalStateException(String.format("valueTo(%s) must be greater than valueFrom(%s)", Float.valueOf(this.f8522L), Float.valueOf(this.f8521K)));
        }
    }

    /* renamed from: p */
    private float m10362p(float f6) {
        if (f6 == 0.0f) {
            return 0.0f;
        }
        float f7 = (f6 - this.f8514D) / this.f8529S;
        float f8 = this.f8521K;
        return (f7 * (f8 - this.f8522L)) + f8;
    }

    /* renamed from: p0 */
    private void m10363p0() {
        Iterator<Float> it = this.f8523M.iterator();
        while (it.hasNext()) {
            Float next = it.next();
            if (next.floatValue() < this.f8521K || next.floatValue() > this.f8522L) {
                throw new IllegalStateException(String.format("Slider value(%s) must be greater or equal to valueFrom(%s), and lower or equal to valueTo(%s)", next, Float.valueOf(this.f8521K), Float.valueOf(this.f8522L)));
            }
            if (this.f8526P > 0.0f && !m10365q0(next.floatValue())) {
                throw new IllegalStateException(String.format("Value(%s) must be equal to valueFrom(%s) plus a multiple of stepSize(%s) when using stepSize(%s)", next, Float.valueOf(this.f8521K), Float.valueOf(this.f8526P), Float.valueOf(this.f8526P)));
            }
        }
    }

    /* renamed from: q */
    private void m10364q(int i6) {
        Iterator<L> it = this.f8554p.iterator();
        while (it.hasNext()) {
            it.next().m10392a(this, this.f8523M.get(i6).floatValue(), true);
        }
        AccessibilityManager accessibilityManager = this.f8550l;
        if (accessibilityManager == null || !accessibilityManager.isEnabled()) {
            return;
        }
        m10331Y(i6);
    }

    /* renamed from: q0 */
    private boolean m10365q0(float f6) {
        return m10316H(f6 - this.f8521K);
    }

    /* renamed from: r */
    private void m10366r() {
        for (L l6 : this.f8554p) {
            Iterator<Float> it = this.f8523M.iterator();
            while (it.hasNext()) {
                l6.m10392a(this, it.next().floatValue(), false);
            }
        }
    }

    /* renamed from: r0 */
    private float m10367r0(float f6) {
        return (m10325R(f6) * this.f8529S) + this.f8514D;
    }

    /* renamed from: s */
    private void m10368s(Canvas canvas, int i6, int i7) {
        float[] activeRange = getActiveRange();
        int i8 = this.f8514D;
        float f6 = i6;
        float f7 = i7;
        canvas.drawLine(i8 + (activeRange[0] * f6), f7, i8 + (activeRange[1] * f6), f7, this.f8540f);
    }

    /* renamed from: s0 */
    private void m10369s0() {
        float f6 = this.f8526P;
        if (f6 == 0.0f) {
            return;
        }
        if (((int) f6) != f6) {
            Log.w(f8505j0, String.format("Floating point value used for %s(%s). Using floats can have rounding errors which may result in incorrect values. Instead, consider using integers with a custom LabelFormatter to display the value correctly.", "stepSize", Float.valueOf(f6)));
        }
        float f7 = this.f8521K;
        if (((int) f7) != f7) {
            Log.w(f8505j0, String.format("Floating point value used for %s(%s). Using floats can have rounding errors which may result in incorrect values. Instead, consider using integers with a custom LabelFormatter to display the value correctly.", "valueFrom", Float.valueOf(f7)));
        }
        float f8 = this.f8522L;
        if (((int) f8) != f8) {
            Log.w(f8505j0, String.format("Floating point value used for %s(%s). Using floats can have rounding errors which may result in incorrect values. Instead, consider using integers with a custom LabelFormatter to display the value correctly.", "valueTo", Float.valueOf(f8)));
        }
    }

    private void setValuesInternal(ArrayList<Float> arrayList) {
        if (arrayList.isEmpty()) {
            throw new IllegalArgumentException("At least one value must be set");
        }
        Collections.sort(arrayList);
        if (this.f8523M.size() == arrayList.size() && this.f8523M.equals(arrayList)) {
            return;
        }
        this.f8523M = arrayList;
        this.f8532V = true;
        this.f8525O = 0;
        m10347h0();
        m10358n();
        m10366r();
        postInvalidate();
    }

    /* renamed from: t */
    private void m10370t(Canvas canvas, int i6, int i7) {
        float[] activeRange = getActiveRange();
        float f6 = i6;
        float f7 = this.f8514D + (activeRange[1] * f6);
        if (f7 < r1 + i6) {
            float f8 = i7;
            canvas.drawLine(f7, f8, r1 + i6, f8, this.f8536c);
        }
        int i8 = this.f8514D;
        float f9 = i8 + (activeRange[0] * f6);
        if (f9 > i8) {
            float f10 = i7;
            canvas.drawLine(i8, f10, f9, f10, this.f8536c);
        }
    }

    /* renamed from: u */
    private void m10371u(Canvas canvas, int i6, int i7, float f6, Drawable drawable) {
        canvas.save();
        canvas.translate((this.f8514D + ((int) (m10325R(f6) * i6))) - (drawable.getBounds().width() / 2.0f), i7 - (drawable.getBounds().height() / 2.0f));
        drawable.draw(canvas);
        canvas.restore();
    }

    /* renamed from: v */
    private void m10372v(Canvas canvas, int i6, int i7) {
        for (int i8 = 0; i8 < this.f8523M.size(); i8++) {
            float floatValue = this.f8523M.get(i8).floatValue();
            Drawable drawable = this.f8541f0;
            if (drawable == null) {
                if (i8 < this.f8543g0.size()) {
                    drawable = this.f8543g0.get(i8);
                } else {
                    if (!isEnabled()) {
                        canvas.drawCircle(this.f8514D + (m10325R(floatValue) * i6), i7, this.f8515E, this.f8542g);
                    }
                    drawable = this.f8539e0;
                }
            }
            m10371u(canvas, i6, i7, floatValue, drawable);
        }
    }

    /* renamed from: w */
    private void m10373w() {
        if (this.f8512B == 2) {
            return;
        }
        if (!this.f8556r) {
            this.f8556r = true;
            ValueAnimator m10356m = m10356m(true);
            this.f8557s = m10356m;
            this.f8558t = null;
            m10356m.start();
        }
        Iterator<C2476a> it = this.f8553o.iterator();
        for (int i6 = 0; i6 < this.f8523M.size() && it.hasNext(); i6++) {
            if (i6 != this.f8525O) {
                m10332Z(it.next(), this.f8523M.get(i6).floatValue());
            }
        }
        if (!it.hasNext()) {
            throw new IllegalStateException(String.format("Not enough labels(%d) to display all the values(%d)", Integer.valueOf(this.f8553o.size()), Integer.valueOf(this.f8523M.size())));
        }
        m10332Z(it.next(), this.f8523M.get(this.f8525O).floatValue());
    }

    /* renamed from: x */
    private void m10374x() {
        if (this.f8556r) {
            this.f8556r = false;
            ValueAnimator m10356m = m10356m(false);
            this.f8558t = m10356m;
            this.f8557s = null;
            m10356m.addListener(new C1788b());
            this.f8558t.start();
        }
    }

    /* renamed from: y */
    private void m10375y(int i6) {
        if (i6 == 1) {
            m10323P(Integer.MAX_VALUE);
            return;
        }
        if (i6 == 2) {
            m10323P(Integer.MIN_VALUE);
        } else if (i6 == 17) {
            m10324Q(Integer.MAX_VALUE);
        } else {
            if (i6 != 66) {
                return;
            }
            m10324Q(Integer.MIN_VALUE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: z */
    public String m10376z(float f6) {
        if (mo10377D()) {
            throw null;
        }
        return String.format(((float) ((int) f6)) == f6 ? "%.0f" : "%.2f", Float.valueOf(f6));
    }

    /* renamed from: D */
    public boolean mo10377D() {
        return false;
    }

    /* renamed from: I */
    final boolean m10378I() {
        return C0664b1.m3557E(this) == 1;
    }

    /* renamed from: V */
    protected boolean mo10379V() {
        if (this.f8524N != -1) {
            return true;
        }
        float valueOfTouchPositionAbsolute = getValueOfTouchPositionAbsolute();
        float m10367r0 = m10367r0(valueOfTouchPositionAbsolute);
        this.f8524N = 0;
        float abs = Math.abs(this.f8523M.get(0).floatValue() - valueOfTouchPositionAbsolute);
        for (int i6 = 1; i6 < this.f8523M.size(); i6++) {
            float abs2 = Math.abs(this.f8523M.get(i6).floatValue() - valueOfTouchPositionAbsolute);
            float m10367r02 = m10367r0(this.f8523M.get(i6).floatValue());
            if (Float.compare(abs2, abs) > 1) {
                break;
            }
            boolean z5 = !m10378I() ? m10367r02 - m10367r0 >= 0.0f : m10367r02 - m10367r0 <= 0.0f;
            if (Float.compare(abs2, abs) >= 0) {
                if (Float.compare(abs2, abs) != 0) {
                    continue;
                } else {
                    if (Math.abs(m10367r02 - m10367r0) < this.f8559u) {
                        this.f8524N = -1;
                        return false;
                    }
                    if (!z5) {
                    }
                }
            }
            this.f8524N = i6;
            abs = abs2;
        }
        return this.f8524N != -1;
    }

    @Override // android.view.View
    public boolean dispatchHoverEvent(MotionEvent motionEvent) {
        return this.f8549k.m17204v(motionEvent) || super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        this.f8536c.setColor(m10312C(this.f8538d0));
        this.f8540f.setColor(m10312C(this.f8537c0));
        this.f8546i.setColor(m10312C(this.f8535b0));
        this.f8548j.setColor(m10312C(this.f8534a0));
        for (C2476a c2476a : this.f8553o) {
            if (c2476a.isStateful()) {
                c2476a.setState(getDrawableState());
            }
        }
        if (this.f8539e0.isStateful()) {
            this.f8539e0.setState(getDrawableState());
        }
        this.f8544h.setColor(m10312C(this.f8533W));
        this.f8544h.setAlpha(63);
    }

    /* renamed from: g0 */
    void m10380g0(int i6, Rect rect) {
        int m10325R = this.f8514D + ((int) (m10325R(getValues().get(i6).floatValue()) * this.f8529S));
        int m10354l = m10354l();
        int i7 = this.f8515E;
        int i8 = this.f8563y;
        if (i7 <= i8) {
            i7 = i8;
        }
        int i9 = i7 / 2;
        rect.set(m10325R - i9, m10354l - i9, m10325R + i9, m10354l + i9);
    }

    @Override // android.view.View
    public CharSequence getAccessibilityClassName() {
        return SeekBar.class.getName();
    }

    final int getAccessibilityFocusedVirtualViewId() {
        return this.f8549k.m17206x();
    }

    public int getActiveThumbIndex() {
        return this.f8524N;
    }

    public int getFocusedThumbIndex() {
        return this.f8525O;
    }

    public int getHaloRadius() {
        return this.f8516F;
    }

    public ColorStateList getHaloTintList() {
        return this.f8533W;
    }

    public int getLabelBehavior() {
        return this.f8512B;
    }

    protected float getMinSeparation() {
        return 0.0f;
    }

    public float getStepSize() {
        return this.f8526P;
    }

    public float getThumbElevation() {
        return this.f8539e0.m12801w();
    }

    public int getThumbRadius() {
        return this.f8515E;
    }

    public ColorStateList getThumbStrokeColor() {
        return this.f8539e0.m12769F();
    }

    public float getThumbStrokeWidth() {
        return this.f8539e0.m12770H();
    }

    public ColorStateList getThumbTintList() {
        return this.f8539e0.m12802x();
    }

    public ColorStateList getTickActiveTintList() {
        return this.f8534a0;
    }

    public ColorStateList getTickInactiveTintList() {
        return this.f8535b0;
    }

    public ColorStateList getTickTintList() {
        if (this.f8535b0.equals(this.f8534a0)) {
            return this.f8534a0;
        }
        throw new IllegalStateException("The inactive and active ticks are different colors. Use the getTickColorInactive() and getTickColorActive() methods instead.");
    }

    public ColorStateList getTrackActiveTintList() {
        return this.f8537c0;
    }

    public int getTrackHeight() {
        return this.f8513C;
    }

    public ColorStateList getTrackInactiveTintList() {
        return this.f8538d0;
    }

    public int getTrackSidePadding() {
        return this.f8514D;
    }

    public ColorStateList getTrackTintList() {
        if (this.f8538d0.equals(this.f8537c0)) {
            return this.f8537c0;
        }
        throw new IllegalStateException("The inactive and active parts of the track are different colors. Use the getInactiveTrackColor() and getActiveTrackColor() methods instead.");
    }

    public int getTrackWidth() {
        return this.f8529S;
    }

    public float getValueFrom() {
        return this.f8521K;
    }

    public float getValueTo() {
        return this.f8522L;
    }

    List<Float> getValues() {
        return new ArrayList(this.f8523M);
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        Iterator<C2476a> it = this.f8553o.iterator();
        while (it.hasNext()) {
            m10346h(it.next());
        }
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        BaseSlider<S, L, T>.RunnableC1789c runnableC1789c = this.f8551m;
        if (runnableC1789c != null) {
            removeCallbacks(runnableC1789c);
        }
        this.f8556r = false;
        Iterator<C2476a> it = this.f8553o.iterator();
        while (it.hasNext()) {
            m10360o(it.next());
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.f8532V) {
            m10353k0();
            m10318K();
        }
        super.onDraw(canvas);
        int m10354l = m10354l();
        m10370t(canvas, this.f8529S, m10354l);
        if (((Float) Collections.max(getValues())).floatValue() > this.f8521K) {
            m10368s(canvas, this.f8529S, m10354l);
        }
        m10320M(canvas);
        if ((this.f8520J || isFocused()) && isEnabled()) {
            m10319L(canvas, this.f8529S, m10354l);
        }
        if ((this.f8524N != -1 || m10334a0()) && isEnabled()) {
            m10373w();
        } else {
            m10374x();
        }
        m10372v(canvas, this.f8529S, m10354l);
    }

    @Override // android.view.View
    protected void onFocusChanged(boolean z5, int i6, Rect rect) {
        super.onFocusChanged(z5, i6, rect);
        if (z5) {
            m10375y(i6);
            this.f8549k.m17201V(this.f8525O);
        } else {
            this.f8524N = -1;
            this.f8549k.m17203o(this.f8525O);
        }
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i6, KeyEvent keyEvent) {
        if (!isEnabled()) {
            return super.onKeyDown(i6, keyEvent);
        }
        if (this.f8523M.size() == 1) {
            this.f8524N = 0;
        }
        if (this.f8524N == -1) {
            Boolean m10326S = m10326S(i6, keyEvent);
            return m10326S != null ? m10326S.booleanValue() : super.onKeyDown(i6, keyEvent);
        }
        this.f8531U |= keyEvent.isLongPress();
        Float m10348i = m10348i(i6);
        if (m10348i != null) {
            if (m10338c0(this.f8523M.get(this.f8524N).floatValue() + m10348i.floatValue())) {
                m10347h0();
                postInvalidate();
            }
            return true;
        }
        if (i6 != 23) {
            if (i6 == 61) {
                if (keyEvent.hasNoModifiers()) {
                    return m10323P(1);
                }
                if (keyEvent.isShiftPressed()) {
                    return m10323P(-1);
                }
                return false;
            }
            if (i6 != 66) {
                return super.onKeyDown(i6, keyEvent);
            }
        }
        this.f8524N = -1;
        postInvalidate();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i6, KeyEvent keyEvent) {
        this.f8531U = false;
        return super.onKeyUp(i6, keyEvent);
    }

    @Override // android.view.View
    protected void onMeasure(int i6, int i7) {
        super.onMeasure(i6, View.MeasureSpec.makeMeasureSpec(this.f8511A + ((this.f8512B == 1 || m10334a0()) ? this.f8553o.get(0).getIntrinsicHeight() : 0), 1073741824));
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        SliderState sliderState = (SliderState) parcelable;
        super.onRestoreInstanceState(sliderState.getSuperState());
        this.f8521K = sliderState.f8565c;
        this.f8522L = sliderState.f8566f;
        setValuesInternal(sliderState.f8567g);
        this.f8526P = sliderState.f8568h;
        if (sliderState.f8569i) {
            requestFocus();
        }
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SliderState sliderState = new SliderState(super.onSaveInstanceState());
        sliderState.f8565c = this.f8521K;
        sliderState.f8566f = this.f8522L;
        sliderState.f8567g = new ArrayList<>(this.f8523M);
        sliderState.f8568h = this.f8526P;
        sliderState.f8569i = hasFocus();
        return sliderState;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i6, int i7, int i8, int i9) {
        m10349i0(i6);
        m10347h0();
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0033, code lost:
    
        if (r2 != 3) goto L47;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r6) {
        /*
            Method dump skipped, instructions count: 241
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.slider.BaseSlider.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i6) {
        InterfaceC1696d0 m9800h;
        super.onVisibilityChanged(view, i6);
        if (i6 == 0 || (m9800h = C1698e0.m9800h(this)) == null) {
            return;
        }
        Iterator<C2476a> it = this.f8553o.iterator();
        while (it.hasNext()) {
            m9800h.mo9783b(it.next());
        }
    }

    protected void setActiveThumbIndex(int i6) {
        this.f8524N = i6;
    }

    void setCustomThumbDrawable(int i6) {
        setCustomThumbDrawable(getResources().getDrawable(i6));
    }

    void setCustomThumbDrawable(Drawable drawable) {
        this.f8541f0 = m10313E(drawable);
        this.f8543g0.clear();
        postInvalidate();
    }

    void setCustomThumbDrawablesForValues(int... iArr) {
        Drawable[] drawableArr = new Drawable[iArr.length];
        for (int i6 = 0; i6 < iArr.length; i6++) {
            drawableArr[i6] = getResources().getDrawable(iArr[i6]);
        }
        setCustomThumbDrawablesForValues(drawableArr);
    }

    void setCustomThumbDrawablesForValues(Drawable... drawableArr) {
        this.f8541f0 = null;
        this.f8543g0 = new ArrayList();
        for (Drawable drawable : drawableArr) {
            this.f8543g0.add(m10313E(drawable));
        }
        postInvalidate();
    }

    @Override // android.view.View
    public void setEnabled(boolean z5) {
        super.setEnabled(z5);
        setLayerType(z5 ? 0 : 2, null);
    }

    public void setFocusedThumbIndex(int i6) {
        if (i6 < 0 || i6 >= this.f8523M.size()) {
            throw new IllegalArgumentException("index out of range");
        }
        this.f8525O = i6;
        this.f8549k.m17201V(i6);
        postInvalidate();
    }

    public void setHaloRadius(int i6) {
        if (i6 == this.f8516F) {
            return;
        }
        this.f8516F = i6;
        Drawable background = getBackground();
        if (m10336b0() || !(background instanceof RippleDrawable)) {
            postInvalidate();
        } else {
            C3380d.m16904i((RippleDrawable) background, this.f8516F);
        }
    }

    public void setHaloRadiusResource(int i6) {
        setHaloRadius(getResources().getDimensionPixelSize(i6));
    }

    public void setHaloTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.f8533W)) {
            return;
        }
        this.f8533W = colorStateList;
        Drawable background = getBackground();
        if (!m10336b0() && (background instanceof RippleDrawable)) {
            ((RippleDrawable) background).setColor(colorStateList);
            return;
        }
        this.f8544h.setColor(m10312C(colorStateList));
        this.f8544h.setAlpha(63);
        invalidate();
    }

    public void setLabelBehavior(int i6) {
        if (this.f8512B != i6) {
            this.f8512B = i6;
            requestLayout();
        }
    }

    public void setLabelFormatter(InterfaceC1795c interfaceC1795c) {
    }

    protected void setSeparationUnit(int i6) {
        this.f8547i0 = i6;
        this.f8532V = true;
        postInvalidate();
    }

    public void setStepSize(float f6) {
        if (f6 < 0.0f) {
            throw new IllegalArgumentException(String.format("The stepSize(%s) must be 0, or a factor of the valueFrom(%s)-valueTo(%s) range", Float.valueOf(f6), Float.valueOf(this.f8521K), Float.valueOf(this.f8522L)));
        }
        if (this.f8526P != f6) {
            this.f8526P = f6;
            this.f8532V = true;
            postInvalidate();
        }
    }

    public void setThumbElevation(float f6) {
        this.f8539e0.m12782a0(f6);
    }

    public void setThumbElevationResource(int i6) {
        setThumbElevation(getResources().getDimension(i6));
    }

    public void setThumbRadius(int i6) {
        if (i6 == this.f8515E) {
            return;
        }
        this.f8515E = i6;
        this.f8539e0.setShapeAppearanceModel(C2370m.m12815a().m12866q(0, this.f8515E).m12863m());
        C2365h c2365h = this.f8539e0;
        int i7 = this.f8515E;
        c2365h.setBounds(0, 0, i7 * 2, i7 * 2);
        Drawable drawable = this.f8541f0;
        if (drawable != null) {
            m10345g(drawable);
        }
        Iterator<Drawable> it = this.f8543g0.iterator();
        while (it.hasNext()) {
            m10345g(it.next());
        }
        m10351j0();
    }

    public void setThumbRadiusResource(int i6) {
        setThumbRadius(getResources().getDimensionPixelSize(i6));
    }

    public void setThumbStrokeColor(ColorStateList colorStateList) {
        this.f8539e0.m12795l0(colorStateList);
        postInvalidate();
    }

    public void setThumbStrokeColorResource(int i6) {
        if (i6 != 0) {
            setThumbStrokeColor(C2348a.m12577a(getContext(), i6));
        }
    }

    public void setThumbStrokeWidth(float f6) {
        this.f8539e0.m12796m0(f6);
        postInvalidate();
    }

    public void setThumbStrokeWidthResource(int i6) {
        if (i6 != 0) {
            setThumbStrokeWidth(getResources().getDimension(i6));
        }
    }

    public void setThumbTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.f8539e0.m12802x())) {
            return;
        }
        this.f8539e0.m12783b0(colorStateList);
        invalidate();
    }

    public void setTickActiveTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.f8534a0)) {
            return;
        }
        this.f8534a0 = colorStateList;
        this.f8548j.setColor(m10312C(colorStateList));
        invalidate();
    }

    public void setTickInactiveTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.f8535b0)) {
            return;
        }
        this.f8535b0 = colorStateList;
        this.f8546i.setColor(m10312C(colorStateList));
        invalidate();
    }

    public void setTickTintList(ColorStateList colorStateList) {
        setTickInactiveTintList(colorStateList);
        setTickActiveTintList(colorStateList);
    }

    public void setTickVisible(boolean z5) {
        if (this.f8528R != z5) {
            this.f8528R = z5;
            postInvalidate();
        }
    }

    public void setTrackActiveTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.f8537c0)) {
            return;
        }
        this.f8537c0 = colorStateList;
        this.f8540f.setColor(m10312C(colorStateList));
        invalidate();
    }

    public void setTrackHeight(int i6) {
        if (this.f8513C != i6) {
            this.f8513C = i6;
            m10314F();
            m10351j0();
        }
    }

    public void setTrackInactiveTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.f8538d0)) {
            return;
        }
        this.f8538d0 = colorStateList;
        this.f8536c.setColor(m10312C(colorStateList));
        invalidate();
    }

    public void setTrackTintList(ColorStateList colorStateList) {
        setTrackInactiveTintList(colorStateList);
        setTrackActiveTintList(colorStateList);
    }

    public void setValueFrom(float f6) {
        this.f8521K = f6;
        this.f8532V = true;
        postInvalidate();
    }

    public void setValueTo(float f6) {
        this.f8522L = f6;
        this.f8532V = true;
        postInvalidate();
    }

    void setValues(List<Float> list) {
        setValuesInternal(new ArrayList<>(list));
    }

    void setValues(Float... fArr) {
        ArrayList<Float> arrayList = new ArrayList<>();
        Collections.addAll(arrayList, fArr);
        setValuesInternal(arrayList);
    }
}
