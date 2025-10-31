package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.res.C0523n;
import androidx.core.view.C0664b1;
import org.xmlpull.v1.XmlPullParser;
import p132t0.C3339e;

/* loaded from: classes.dex */
public class ChangeTransform extends Transition {

    /* renamed from: Q */
    private static final String[] f5396Q = {"android:changeTransform:matrix", "android:changeTransform:transforms", "android:changeTransform:parentMatrix"};

    /* renamed from: R */
    private static final Property<C1176e, float[]> f5397R = new C1172a(float[].class, "nonTranslations");

    /* renamed from: S */
    private static final Property<C1176e, PointF> f5398S = new C1173b(PointF.class, "translations");

    /* renamed from: T */
    private static final boolean f5399T = true;

    /* renamed from: N */
    boolean f5400N;

    /* renamed from: O */
    private boolean f5401O;

    /* renamed from: P */
    private Matrix f5402P;

    /* renamed from: androidx.transition.ChangeTransform$a */
    class C1172a extends Property<C1176e, float[]> {
        C1172a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public float[] get(C1176e c1176e) {
            return null;
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(C1176e c1176e, float[] fArr) {
            c1176e.m6853d(fArr);
        }
    }

    /* renamed from: androidx.transition.ChangeTransform$b */
    class C1173b extends Property<C1176e, PointF> {
        C1173b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(C1176e c1176e) {
            return null;
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(C1176e c1176e, PointF pointF) {
            c1176e.m6852c(pointF);
        }
    }

    /* renamed from: androidx.transition.ChangeTransform$c */
    class C1174c extends AnimatorListenerAdapter {

        /* renamed from: a */
        private boolean f5403a;

        /* renamed from: b */
        private Matrix f5404b = new Matrix();

        /* renamed from: c */
        final /* synthetic */ boolean f5405c;

        /* renamed from: d */
        final /* synthetic */ Matrix f5406d;

        /* renamed from: e */
        final /* synthetic */ View f5407e;

        /* renamed from: f */
        final /* synthetic */ C1177f f5408f;

        /* renamed from: g */
        final /* synthetic */ C1176e f5409g;

        C1174c(boolean z5, Matrix matrix, View view, C1177f c1177f, C1176e c1176e) {
            this.f5405c = z5;
            this.f5406d = matrix;
            this.f5407e = view;
            this.f5408f = c1177f;
            this.f5409g = c1176e;
        }

        /* renamed from: a */
        private void m6849a(Matrix matrix) {
            this.f5404b.set(matrix);
            this.f5407e.setTag(C3339e.transition_transform, this.f5404b);
            this.f5408f.m6854a(this.f5407e);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f5403a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!this.f5403a) {
                if (this.f5405c && ChangeTransform.this.f5400N) {
                    m6849a(this.f5406d);
                } else {
                    this.f5407e.setTag(C3339e.transition_transform, null);
                    this.f5407e.setTag(C3339e.parent_matrix, null);
                }
            }
            C1203b0.m6958f(this.f5407e, null);
            this.f5408f.m6854a(this.f5407e);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator animator) {
            m6849a(this.f5409g.m6851a());
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator animator) {
            ChangeTransform.m6842m0(this.f5407e);
        }
    }

    /* renamed from: androidx.transition.ChangeTransform$d */
    private static class C1175d extends C1226q {

        /* renamed from: a */
        private View f5411a;

        /* renamed from: b */
        private InterfaceC1208e f5412b;

        C1175d(View view, InterfaceC1208e interfaceC1208e) {
            this.f5411a = view;
            this.f5412b = interfaceC1208e;
        }

        @Override // androidx.transition.C1226q, androidx.transition.Transition.InterfaceC1194f
        /* renamed from: c */
        public void mo6821c(Transition transition) {
            this.f5412b.setVisibility(4);
        }

        @Override // androidx.transition.C1226q, androidx.transition.Transition.InterfaceC1194f
        /* renamed from: d */
        public void mo6822d(Transition transition) {
            this.f5412b.setVisibility(0);
        }

        @Override // androidx.transition.Transition.InterfaceC1194f
        /* renamed from: e */
        public void mo6823e(Transition transition) {
            transition.mo6893U(this);
            C1216i.m7002b(this.f5411a);
            this.f5411a.setTag(C3339e.transition_transform, null);
            this.f5411a.setTag(C3339e.parent_matrix, null);
        }
    }

    /* renamed from: androidx.transition.ChangeTransform$e */
    private static class C1176e {

        /* renamed from: a */
        private final Matrix f5413a = new Matrix();

        /* renamed from: b */
        private final View f5414b;

        /* renamed from: c */
        private final float[] f5415c;

        /* renamed from: d */
        private float f5416d;

        /* renamed from: e */
        private float f5417e;

        C1176e(View view, float[] fArr) {
            this.f5414b = view;
            float[] fArr2 = (float[]) fArr.clone();
            this.f5415c = fArr2;
            this.f5416d = fArr2[2];
            this.f5417e = fArr2[5];
            m6850b();
        }

        /* renamed from: b */
        private void m6850b() {
            float[] fArr = this.f5415c;
            fArr[2] = this.f5416d;
            fArr[5] = this.f5417e;
            this.f5413a.setValues(fArr);
            C1203b0.m6958f(this.f5414b, this.f5413a);
        }

        /* renamed from: a */
        Matrix m6851a() {
            return this.f5413a;
        }

        /* renamed from: c */
        void m6852c(PointF pointF) {
            this.f5416d = pointF.x;
            this.f5417e = pointF.y;
            m6850b();
        }

        /* renamed from: d */
        void m6853d(float[] fArr) {
            System.arraycopy(fArr, 0, this.f5415c, 0, fArr.length);
            m6850b();
        }
    }

    /* renamed from: androidx.transition.ChangeTransform$f */
    private static class C1177f {

        /* renamed from: a */
        final float f5418a;

        /* renamed from: b */
        final float f5419b;

        /* renamed from: c */
        final float f5420c;

        /* renamed from: d */
        final float f5421d;

        /* renamed from: e */
        final float f5422e;

        /* renamed from: f */
        final float f5423f;

        /* renamed from: g */
        final float f5424g;

        /* renamed from: h */
        final float f5425h;

        C1177f(View view) {
            this.f5418a = view.getTranslationX();
            this.f5419b = view.getTranslationY();
            this.f5420c = C0664b1.m3577O(view);
            this.f5421d = view.getScaleX();
            this.f5422e = view.getScaleY();
            this.f5423f = view.getRotationX();
            this.f5424g = view.getRotationY();
            this.f5425h = view.getRotation();
        }

        /* renamed from: a */
        public void m6854a(View view) {
            ChangeTransform.m6844o0(view, this.f5418a, this.f5419b, this.f5420c, this.f5421d, this.f5422e, this.f5423f, this.f5424g, this.f5425h);
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof C1177f)) {
                return false;
            }
            C1177f c1177f = (C1177f) obj;
            return c1177f.f5418a == this.f5418a && c1177f.f5419b == this.f5419b && c1177f.f5420c == this.f5420c && c1177f.f5421d == this.f5421d && c1177f.f5422e == this.f5422e && c1177f.f5423f == this.f5423f && c1177f.f5424g == this.f5424g && c1177f.f5425h == this.f5425h;
        }

        public int hashCode() {
            float f6 = this.f5418a;
            int floatToIntBits = (f6 != 0.0f ? Float.floatToIntBits(f6) : 0) * 31;
            float f7 = this.f5419b;
            int floatToIntBits2 = (floatToIntBits + (f7 != 0.0f ? Float.floatToIntBits(f7) : 0)) * 31;
            float f8 = this.f5420c;
            int floatToIntBits3 = (floatToIntBits2 + (f8 != 0.0f ? Float.floatToIntBits(f8) : 0)) * 31;
            float f9 = this.f5421d;
            int floatToIntBits4 = (floatToIntBits3 + (f9 != 0.0f ? Float.floatToIntBits(f9) : 0)) * 31;
            float f10 = this.f5422e;
            int floatToIntBits5 = (floatToIntBits4 + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 31;
            float f11 = this.f5423f;
            int floatToIntBits6 = (floatToIntBits5 + (f11 != 0.0f ? Float.floatToIntBits(f11) : 0)) * 31;
            float f12 = this.f5424g;
            int floatToIntBits7 = (floatToIntBits6 + (f12 != 0.0f ? Float.floatToIntBits(f12) : 0)) * 31;
            float f13 = this.f5425h;
            return floatToIntBits7 + (f13 != 0.0f ? Float.floatToIntBits(f13) : 0);
        }
    }

    public ChangeTransform() {
        this.f5400N = true;
        this.f5401O = true;
        this.f5402P = new Matrix();
    }

    @SuppressLint({"RestrictedApi"})
    public ChangeTransform(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5400N = true;
        this.f5401O = true;
        this.f5402P = new Matrix();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1225p.f5578g);
        XmlPullParser xmlPullParser = (XmlPullParser) attributeSet;
        this.f5400N = C0523n.m3026a(obtainStyledAttributes, xmlPullParser, "reparentWithOverlay", 1, true);
        this.f5401O = C0523n.m3026a(obtainStyledAttributes, xmlPullParser, "reparent", 0, true);
        obtainStyledAttributes.recycle();
    }

    /* renamed from: i0 */
    private void m6838i0(C1229t c1229t) {
        View view = c1229t.f5597b;
        if (view.getVisibility() == 8) {
            return;
        }
        c1229t.f5596a.put("android:changeTransform:parent", view.getParent());
        c1229t.f5596a.put("android:changeTransform:transforms", new C1177f(view));
        Matrix matrix = view.getMatrix();
        c1229t.f5596a.put("android:changeTransform:matrix", (matrix == null || matrix.isIdentity()) ? null : new Matrix(matrix));
        if (this.f5401O) {
            Matrix matrix2 = new Matrix();
            C1203b0.m6962j((ViewGroup) view.getParent(), matrix2);
            matrix2.preTranslate(-r2.getScrollX(), -r2.getScrollY());
            c1229t.f5596a.put("android:changeTransform:parentMatrix", matrix2);
            c1229t.f5596a.put("android:changeTransform:intermediateMatrix", view.getTag(C3339e.transition_transform));
            c1229t.f5596a.put("android:changeTransform:intermediateParentMatrix", view.getTag(C3339e.parent_matrix));
        }
    }

    /* renamed from: j0 */
    private void m6839j0(ViewGroup viewGroup, C1229t c1229t, C1229t c1229t2) {
        View view = c1229t2.f5597b;
        Matrix matrix = new Matrix((Matrix) c1229t2.f5596a.get("android:changeTransform:parentMatrix"));
        C1203b0.m6963k(viewGroup, matrix);
        InterfaceC1208e m7001a = C1216i.m7001a(view, viewGroup, matrix);
        if (m7001a == null) {
            return;
        }
        m7001a.mo6978a((ViewGroup) c1229t.f5596a.get("android:changeTransform:parent"), c1229t.f5597b);
        Transition transition = this;
        while (true) {
            Transition transition2 = transition.f5476v;
            if (transition2 == null) {
                break;
            } else {
                transition = transition2;
            }
        }
        transition.mo6898a(new C1175d(view, m7001a));
        if (f5399T) {
            View view2 = c1229t.f5597b;
            if (view2 != c1229t2.f5597b) {
                C1203b0.m6960h(view2, 0.0f);
            }
            C1203b0.m6960h(view, 1.0f);
        }
    }

    /* renamed from: k0 */
    private ObjectAnimator m6840k0(C1229t c1229t, C1229t c1229t2, boolean z5) {
        Matrix matrix = (Matrix) c1229t.f5596a.get("android:changeTransform:matrix");
        Matrix matrix2 = (Matrix) c1229t2.f5596a.get("android:changeTransform:matrix");
        if (matrix == null) {
            matrix = C1220k.f5568a;
        }
        if (matrix2 == null) {
            matrix2 = C1220k.f5568a;
        }
        Matrix matrix3 = matrix2;
        if (matrix.equals(matrix3)) {
            return null;
        }
        C1177f c1177f = (C1177f) c1229t2.f5596a.get("android:changeTransform:transforms");
        View view = c1229t2.f5597b;
        m6842m0(view);
        float[] fArr = new float[9];
        matrix.getValues(fArr);
        float[] fArr2 = new float[9];
        matrix3.getValues(fArr2);
        C1176e c1176e = new C1176e(view, fArr);
        ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(c1176e, PropertyValuesHolder.ofObject(f5397R, new C1204c(new float[9]), fArr, fArr2), C1222m.m7007a(f5398S, m6922y().mo6796a(fArr[2], fArr[5], fArr2[2], fArr2[5])));
        C1174c c1174c = new C1174c(z5, matrix3, view, c1177f, c1176e);
        ofPropertyValuesHolder.addListener(c1174c);
        C1200a.m6947a(ofPropertyValuesHolder, c1174c);
        return ofPropertyValuesHolder;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001f, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x001a, code lost:
    
        if (r4 == r5) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0017, code lost:
    
        if (r5 == r4.f5597b) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001d, code lost:
    
        r1 = false;
     */
    /* renamed from: l0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean m6841l0(android.view.ViewGroup r4, android.view.ViewGroup r5) {
        /*
            r3 = this;
            boolean r0 = r3.m6890K(r4)
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L1a
            boolean r0 = r3.m6890K(r5)
            if (r0 != 0) goto Lf
            goto L1a
        Lf:
            androidx.transition.t r4 = r3.m6920w(r4, r1)
            if (r4 == 0) goto L1f
            android.view.View r4 = r4.f5597b
            if (r5 != r4) goto L1d
            goto L1e
        L1a:
            if (r4 != r5) goto L1d
            goto L1e
        L1d:
            r1 = 0
        L1e:
            r2 = r1
        L1f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ChangeTransform.m6841l0(android.view.ViewGroup, android.view.ViewGroup):boolean");
    }

    /* renamed from: m0 */
    static void m6842m0(View view) {
        m6844o0(view, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, 0.0f);
    }

    /* renamed from: n0 */
    private void m6843n0(C1229t c1229t, C1229t c1229t2) {
        Matrix matrix = (Matrix) c1229t2.f5596a.get("android:changeTransform:parentMatrix");
        c1229t2.f5597b.setTag(C3339e.parent_matrix, matrix);
        Matrix matrix2 = this.f5402P;
        matrix2.reset();
        matrix.invert(matrix2);
        Matrix matrix3 = (Matrix) c1229t.f5596a.get("android:changeTransform:matrix");
        if (matrix3 == null) {
            matrix3 = new Matrix();
            c1229t.f5596a.put("android:changeTransform:matrix", matrix3);
        }
        matrix3.postConcat((Matrix) c1229t.f5596a.get("android:changeTransform:parentMatrix"));
        matrix3.postConcat(matrix2);
    }

    /* renamed from: o0 */
    static void m6844o0(View view, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13) {
        view.setTranslationX(f6);
        view.setTranslationY(f7);
        C0664b1.m3582Q0(view, f8);
        view.setScaleX(f9);
        view.setScaleY(f10);
        view.setRotationX(f11);
        view.setRotationY(f12);
        view.setRotation(f13);
    }

    @Override // androidx.transition.Transition
    /* renamed from: G */
    public String[] mo6803G() {
        return f5396Q;
    }

    @Override // androidx.transition.Transition
    /* renamed from: i */
    public void mo6804i(C1229t c1229t) {
        m6838i0(c1229t);
    }

    @Override // androidx.transition.Transition
    /* renamed from: l */
    public void mo6806l(C1229t c1229t) {
        m6838i0(c1229t);
        if (f5399T) {
            return;
        }
        ((ViewGroup) c1229t.f5597b.getParent()).startViewTransition(c1229t.f5597b);
    }

    @Override // androidx.transition.Transition
    /* renamed from: p */
    public Animator mo6807p(ViewGroup viewGroup, C1229t c1229t, C1229t c1229t2) {
        if (c1229t == null || c1229t2 == null || !c1229t.f5596a.containsKey("android:changeTransform:parent") || !c1229t2.f5596a.containsKey("android:changeTransform:parent")) {
            return null;
        }
        ViewGroup viewGroup2 = (ViewGroup) c1229t.f5596a.get("android:changeTransform:parent");
        boolean z5 = this.f5401O && !m6841l0(viewGroup2, (ViewGroup) c1229t2.f5596a.get("android:changeTransform:parent"));
        Matrix matrix = (Matrix) c1229t.f5596a.get("android:changeTransform:intermediateMatrix");
        if (matrix != null) {
            c1229t.f5596a.put("android:changeTransform:matrix", matrix);
        }
        Matrix matrix2 = (Matrix) c1229t.f5596a.get("android:changeTransform:intermediateParentMatrix");
        if (matrix2 != null) {
            c1229t.f5596a.put("android:changeTransform:parentMatrix", matrix2);
        }
        if (z5) {
            m6843n0(c1229t, c1229t2);
        }
        ObjectAnimator m6840k0 = m6840k0(c1229t, c1229t2, z5);
        if (z5 && m6840k0 != null && this.f5400N) {
            m6839j0(viewGroup, c1229t, c1229t2);
        } else if (!f5399T) {
            viewGroup2.endViewTransition(c1229t.f5597b);
        }
        return m6840k0;
    }
}
