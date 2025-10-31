package com.google.android.material.timepicker;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import androidx.core.view.C0623a;
import androidx.core.view.C0664b1;
import androidx.core.view.accessibility.C0634c0;
import com.google.android.material.timepicker.ClockHandView;
import java.util.Arrays;
import p004a3.C0014d;
import p022d.C2348a;
import p088m2.C2969c;
import p088m2.C2970d;
import p088m2.C2971e;
import p088m2.C2973g;
import p088m2.C2975i;
import p088m2.C2978l;
import p088m2.C2979m;

/* loaded from: classes.dex */
class ClockFaceView extends RadialViewGroup implements ClockHandView.InterfaceC1876b {

    /* renamed from: F */
    private final ClockHandView f8972F;

    /* renamed from: G */
    private final Rect f8973G;

    /* renamed from: H */
    private final RectF f8974H;

    /* renamed from: I */
    private final Rect f8975I;

    /* renamed from: J */
    private final SparseArray<TextView> f8976J;

    /* renamed from: K */
    private final C0623a f8977K;

    /* renamed from: L */
    private final int[] f8978L;

    /* renamed from: M */
    private final float[] f8979M;

    /* renamed from: N */
    private final int f8980N;

    /* renamed from: O */
    private final int f8981O;

    /* renamed from: P */
    private final int f8982P;

    /* renamed from: Q */
    private final int f8983Q;

    /* renamed from: R */
    private String[] f8984R;

    /* renamed from: S */
    private float f8985S;

    /* renamed from: T */
    private final ColorStateList f8986T;

    /* renamed from: com.google.android.material.timepicker.ClockFaceView$a */
    class ViewTreeObserverOnPreDrawListenerC1873a implements ViewTreeObserver.OnPreDrawListener {
        ViewTreeObserverOnPreDrawListenerC1873a() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            if (!ClockFaceView.this.isShown()) {
                return true;
            }
            ClockFaceView.this.getViewTreeObserver().removeOnPreDrawListener(this);
            ClockFaceView.this.mo10933E(((ClockFaceView.this.getHeight() / 2) - ClockFaceView.this.f8972F.m10949i()) - ClockFaceView.this.f8980N);
            return true;
        }
    }

    /* renamed from: com.google.android.material.timepicker.ClockFaceView$b */
    class C1874b extends C0623a {
        C1874b() {
        }

        @Override // androidx.core.view.C0623a
        /* renamed from: g */
        public void mo3371g(View view, C0634c0 c0634c0) {
            super.mo3371g(view, c0634c0);
            int intValue = ((Integer) view.getTag(C2973g.material_value_index)).intValue();
            if (intValue > 0) {
                c0634c0.m3432F0((View) ClockFaceView.this.f8976J.get(intValue - 1));
            }
            c0634c0.m3460f0(C0634c0.c.m3499a(0, 1, intValue, 1, false, view.isSelected()));
            c0634c0.m3457d0(true);
            c0634c0.m3452b(C0634c0.a.f3371i);
        }

        @Override // androidx.core.view.C0623a
        /* renamed from: j */
        public boolean mo3374j(View view, int i6, Bundle bundle) {
            if (i6 != 16) {
                return super.mo3374j(view, i6, bundle);
            }
            long uptimeMillis = SystemClock.uptimeMillis();
            view.getHitRect(ClockFaceView.this.f8973G);
            float centerX = ClockFaceView.this.f8973G.centerX();
            float centerY = ClockFaceView.this.f8973G.centerY();
            ClockFaceView.this.f8972F.onTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis, 0, centerX, centerY, 0));
            ClockFaceView.this.f8972F.onTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis, 1, centerX, centerY, 0));
            return true;
        }
    }

    public ClockFaceView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2969c.materialClockStyle);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public ClockFaceView(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.f8973G = new Rect();
        this.f8974H = new RectF();
        this.f8975I = new Rect();
        this.f8976J = new SparseArray<>();
        this.f8979M = new float[]{0.0f, 0.9f, 1.0f};
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2979m.ClockFaceView, i6, C2978l.Widget_MaterialComponents_TimePicker_Clock);
        Resources resources = getResources();
        ColorStateList m102a = C0014d.m102a(context, obtainStyledAttributes, C2979m.ClockFaceView_clockNumberTextColor);
        this.f8986T = m102a;
        LayoutInflater.from(context).inflate(C2975i.material_clockface_view, (ViewGroup) this, true);
        ClockHandView clockHandView = (ClockHandView) findViewById(C2973g.material_clock_hand);
        this.f8972F = clockHandView;
        this.f8980N = resources.getDimensionPixelSize(C2971e.material_clock_hand_padding);
        int colorForState = m102a.getColorForState(new int[]{R.attr.state_selected}, m102a.getDefaultColor());
        this.f8978L = new int[]{colorForState, colorForState, m102a.getDefaultColor()};
        clockHandView.m10946b(this);
        int defaultColor = C2348a.m12577a(context, C2970d.material_timepicker_clockface).getDefaultColor();
        ColorStateList m102a2 = C0014d.m102a(context, obtainStyledAttributes, C2979m.ClockFaceView_clockFaceBackgroundColor);
        setBackgroundColor(m102a2 != null ? m102a2.getDefaultColor() : defaultColor);
        getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserverOnPreDrawListenerC1873a());
        setFocusable(true);
        obtainStyledAttributes.recycle();
        this.f8977K = new C1874b();
        String[] strArr = new String[12];
        Arrays.fill(strArr, "");
        m10935Q(strArr, 0);
        this.f8981O = resources.getDimensionPixelSize(C2971e.material_time_picker_minimum_screen_height);
        this.f8982P = resources.getDimensionPixelSize(C2971e.material_time_picker_minimum_screen_width);
        this.f8983Q = resources.getDimensionPixelSize(C2971e.material_clock_size);
    }

    /* renamed from: M */
    private void m10928M() {
        RectF m10947e = this.f8972F.m10947e();
        TextView m10930O = m10930O(m10947e);
        for (int i6 = 0; i6 < this.f8976J.size(); i6++) {
            TextView textView = this.f8976J.get(i6);
            if (textView != null) {
                textView.setSelected(textView == m10930O);
                textView.getPaint().setShader(m10929N(m10947e, textView));
                textView.invalidate();
            }
        }
    }

    /* renamed from: N */
    private RadialGradient m10929N(RectF rectF, TextView textView) {
        textView.getHitRect(this.f8973G);
        this.f8974H.set(this.f8973G);
        textView.getLineBounds(0, this.f8975I);
        RectF rectF2 = this.f8974H;
        Rect rect = this.f8975I;
        rectF2.inset(rect.left, rect.top);
        if (RectF.intersects(rectF, this.f8974H)) {
            return new RadialGradient(rectF.centerX() - this.f8974H.left, rectF.centerY() - this.f8974H.top, rectF.width() * 0.5f, this.f8978L, this.f8979M, Shader.TileMode.CLAMP);
        }
        return null;
    }

    /* renamed from: O */
    private TextView m10930O(RectF rectF) {
        float f6 = Float.MAX_VALUE;
        TextView textView = null;
        for (int i6 = 0; i6 < this.f8976J.size(); i6++) {
            TextView textView2 = this.f8976J.get(i6);
            if (textView2 != null) {
                textView2.getHitRect(this.f8973G);
                this.f8974H.set(this.f8973G);
                this.f8974H.union(rectF);
                float width = this.f8974H.width() * this.f8974H.height();
                if (width < f6) {
                    textView = textView2;
                    f6 = width;
                }
            }
        }
        return textView;
    }

    /* renamed from: P */
    private static float m10931P(float f6, float f7, float f8) {
        return Math.max(Math.max(f6, f7), f8);
    }

    /* renamed from: R */
    private void m10932R(int i6) {
        LayoutInflater from = LayoutInflater.from(getContext());
        int size = this.f8976J.size();
        boolean z5 = false;
        for (int i7 = 0; i7 < Math.max(this.f8984R.length, size); i7++) {
            TextView textView = this.f8976J.get(i7);
            if (i7 >= this.f8984R.length) {
                removeView(textView);
                this.f8976J.remove(i7);
            } else {
                if (textView == null) {
                    textView = (TextView) from.inflate(C2975i.material_clockface_textview, (ViewGroup) this, false);
                    this.f8976J.put(i7, textView);
                    addView(textView);
                }
                textView.setText(this.f8984R[i7]);
                textView.setTag(C2973g.material_value_index, Integer.valueOf(i7));
                int i8 = (i7 / 12) + 1;
                textView.setTag(C2973g.material_clock_level, Integer.valueOf(i8));
                if (i8 > 1) {
                    z5 = true;
                }
                C0664b1.m3638u0(textView, this.f8977K);
                textView.setTextColor(this.f8986T);
                if (i6 != 0) {
                    textView.setContentDescription(getResources().getString(i6, this.f8984R[i7]));
                }
            }
        }
        this.f8972F.m10953q(z5);
    }

    @Override // com.google.android.material.timepicker.RadialViewGroup
    /* renamed from: E */
    public void mo10933E(int i6) {
        if (i6 != m10959D()) {
            super.mo10933E(i6);
            this.f8972F.m10950m(m10959D());
        }
    }

    @Override // com.google.android.material.timepicker.RadialViewGroup
    /* renamed from: G */
    protected void mo10934G() {
        super.mo10934G();
        for (int i6 = 0; i6 < this.f8976J.size(); i6++) {
            this.f8976J.get(i6).setVisibility(0);
        }
    }

    /* renamed from: Q */
    public void m10935Q(String[] strArr, int i6) {
        this.f8984R = strArr;
        m10932R(i6);
    }

    @Override // com.google.android.material.timepicker.ClockHandView.InterfaceC1876b
    /* renamed from: a */
    public void mo10936a(float f6, boolean z5) {
        if (Math.abs(this.f8985S - f6) > 0.001f) {
            this.f8985S = f6;
            m10928M();
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        C0634c0.m3407I0(accessibilityNodeInfo).m3458e0(C0634c0.b.m3498b(1, this.f8984R.length, false, 1));
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        super.onLayout(z5, i6, i7, i8, i9);
        m10928M();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    protected void onMeasure(int i6, int i7) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int m10931P = (int) (this.f8983Q / m10931P(this.f8981O / displayMetrics.heightPixels, this.f8982P / displayMetrics.widthPixels, 1.0f));
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(m10931P, 1073741824);
        setMeasuredDimension(m10931P, m10931P);
        super.onMeasure(makeMeasureSpec, makeMeasureSpec);
    }
}
