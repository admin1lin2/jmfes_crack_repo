package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.motion.widget.C0429p;
import androidx.constraintlayout.motion.widget.MotionHelper;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.C0451e;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class Carousel extends MotionHelper {

    /* renamed from: A */
    private int f2022A;

    /* renamed from: B */
    private float f2023B;

    /* renamed from: C */
    private int f2024C;

    /* renamed from: D */
    private int f2025D;

    /* renamed from: E */
    private int f2026E;

    /* renamed from: F */
    private float f2027F;

    /* renamed from: G */
    private int f2028G;

    /* renamed from: H */
    private int f2029H;

    /* renamed from: I */
    int f2030I;

    /* renamed from: J */
    Runnable f2031J;

    /* renamed from: r */
    private final ArrayList<View> f2032r;

    /* renamed from: s */
    private int f2033s;

    /* renamed from: t */
    private int f2034t;

    /* renamed from: u */
    private MotionLayout f2035u;

    /* renamed from: v */
    private int f2036v;

    /* renamed from: w */
    private boolean f2037w;

    /* renamed from: x */
    private int f2038x;

    /* renamed from: y */
    private int f2039y;

    /* renamed from: z */
    private int f2040z;

    /* renamed from: androidx.constraintlayout.helper.widget.Carousel$a */
    class RunnableC0402a implements Runnable {
        RunnableC0402a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Carousel.this.f2035u.setProgress(0.0f);
            Carousel.this.m2016J();
            Carousel.m2014H(Carousel.this);
            int unused = Carousel.this.f2034t;
            throw null;
        }
    }

    /* renamed from: androidx.constraintlayout.helper.widget.Carousel$b */
    public interface InterfaceC0403b {
    }

    public Carousel(Context context) {
        super(context);
        this.f2032r = new ArrayList<>();
        this.f2033s = 0;
        this.f2034t = 0;
        this.f2036v = -1;
        this.f2037w = false;
        this.f2038x = -1;
        this.f2039y = -1;
        this.f2040z = -1;
        this.f2022A = -1;
        this.f2023B = 0.9f;
        this.f2024C = 0;
        this.f2025D = 4;
        this.f2026E = 1;
        this.f2027F = 2.0f;
        this.f2028G = -1;
        this.f2029H = 200;
        this.f2030I = -1;
        this.f2031J = new RunnableC0402a();
    }

    public Carousel(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2032r = new ArrayList<>();
        this.f2033s = 0;
        this.f2034t = 0;
        this.f2036v = -1;
        this.f2037w = false;
        this.f2038x = -1;
        this.f2039y = -1;
        this.f2040z = -1;
        this.f2022A = -1;
        this.f2023B = 0.9f;
        this.f2024C = 0;
        this.f2025D = 4;
        this.f2026E = 1;
        this.f2027F = 2.0f;
        this.f2028G = -1;
        this.f2029H = 200;
        this.f2030I = -1;
        this.f2031J = new RunnableC0402a();
        m2015I(context, attributeSet);
    }

    public Carousel(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.f2032r = new ArrayList<>();
        this.f2033s = 0;
        this.f2034t = 0;
        this.f2036v = -1;
        this.f2037w = false;
        this.f2038x = -1;
        this.f2039y = -1;
        this.f2040z = -1;
        this.f2022A = -1;
        this.f2023B = 0.9f;
        this.f2024C = 0;
        this.f2025D = 4;
        this.f2026E = 1;
        this.f2027F = 2.0f;
        this.f2028G = -1;
        this.f2029H = 200;
        this.f2030I = -1;
        this.f2031J = new RunnableC0402a();
        m2015I(context, attributeSet);
    }

    /* renamed from: H */
    static /* synthetic */ InterfaceC0403b m2014H(Carousel carousel) {
        carousel.getClass();
        return null;
    }

    /* renamed from: I */
    private void m2015I(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0451e.Carousel);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = obtainStyledAttributes.getIndex(i6);
                if (index == C0451e.Carousel_carousel_firstView) {
                    this.f2036v = obtainStyledAttributes.getResourceId(index, this.f2036v);
                } else if (index == C0451e.Carousel_carousel_backwardTransition) {
                    this.f2038x = obtainStyledAttributes.getResourceId(index, this.f2038x);
                } else if (index == C0451e.Carousel_carousel_forwardTransition) {
                    this.f2039y = obtainStyledAttributes.getResourceId(index, this.f2039y);
                } else if (index == C0451e.Carousel_carousel_emptyViewsBehavior) {
                    this.f2025D = obtainStyledAttributes.getInt(index, this.f2025D);
                } else if (index == C0451e.Carousel_carousel_previousState) {
                    this.f2040z = obtainStyledAttributes.getResourceId(index, this.f2040z);
                } else if (index == C0451e.Carousel_carousel_nextState) {
                    this.f2022A = obtainStyledAttributes.getResourceId(index, this.f2022A);
                } else if (index == C0451e.Carousel_carousel_touchUp_dampeningFactor) {
                    this.f2023B = obtainStyledAttributes.getFloat(index, this.f2023B);
                } else if (index == C0451e.Carousel_carousel_touchUpMode) {
                    this.f2026E = obtainStyledAttributes.getInt(index, this.f2026E);
                } else if (index == C0451e.Carousel_carousel_touchUp_velocityThreshold) {
                    this.f2027F = obtainStyledAttributes.getFloat(index, this.f2027F);
                } else if (index == C0451e.Carousel_carousel_infinite) {
                    this.f2037w = obtainStyledAttributes.getBoolean(index, this.f2037w);
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J */
    public void m2016J() {
    }

    @Override // androidx.constraintlayout.motion.widget.MotionHelper, androidx.constraintlayout.motion.widget.MotionLayout.InterfaceC0413j
    /* renamed from: a */
    public void mo2017a(MotionLayout motionLayout, int i6, int i7, float f6) {
        this.f2030I = i6;
    }

    @Override // androidx.constraintlayout.motion.widget.MotionHelper, androidx.constraintlayout.motion.widget.MotionLayout.InterfaceC0413j
    /* renamed from: d */
    public void mo2018d(MotionLayout motionLayout, int i6) {
        int i7;
        int i8 = this.f2034t;
        this.f2033s = i8;
        if (i6 != this.f2022A) {
            if (i6 == this.f2040z) {
                i7 = i8 - 1;
            }
            boolean z5 = this.f2037w;
            throw null;
        }
        i7 = i8 + 1;
        this.f2034t = i7;
        boolean z52 = this.f2037w;
        throw null;
    }

    public int getCount() {
        return 0;
    }

    public int getCurrentIndex() {
        return this.f2034t;
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (getParent() instanceof MotionLayout) {
            MotionLayout motionLayout = (MotionLayout) getParent();
            for (int i6 = 0; i6 < this.f2672f; i6++) {
                int i7 = this.f2671c[i6];
                View m2580o = motionLayout.m2580o(i7);
                if (this.f2036v == i7) {
                    this.f2024C = i6;
                }
                this.f2032r.add(m2580o);
            }
            this.f2035u = motionLayout;
            if (this.f2026E == 2) {
                C0429p.b m2096n0 = motionLayout.m2096n0(this.f2039y);
                if (m2096n0 != null) {
                    m2096n0.m2447G(5);
                }
                C0429p.b m2096n02 = this.f2035u.m2096n0(this.f2038x);
                if (m2096n02 != null) {
                    m2096n02.m2447G(5);
                }
            }
            m2016J();
        }
    }

    public void setAdapter(InterfaceC0403b interfaceC0403b) {
    }
}
