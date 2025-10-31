package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.res.C0523n;
import androidx.transition.Transition;
import p132t0.C3339e;

/* loaded from: classes.dex */
public abstract class Visibility extends Transition {

    /* renamed from: O */
    private static final String[] f5497O = {"android:visibility:visibility", "android:visibility:parent"};

    /* renamed from: N */
    private int f5498N;

    /* renamed from: androidx.transition.Visibility$a */
    class C1197a extends C1226q {

        /* renamed from: a */
        final /* synthetic */ ViewGroup f5499a;

        /* renamed from: b */
        final /* synthetic */ View f5500b;

        /* renamed from: c */
        final /* synthetic */ View f5501c;

        C1197a(ViewGroup viewGroup, View view, View view2) {
            this.f5499a = viewGroup;
            this.f5500b = view;
            this.f5501c = view2;
        }

        @Override // androidx.transition.C1226q, androidx.transition.Transition.InterfaceC1194f
        /* renamed from: c */
        public void mo6821c(Transition transition) {
            C1234y.m7025b(this.f5499a).mo7023d(this.f5500b);
        }

        @Override // androidx.transition.C1226q, androidx.transition.Transition.InterfaceC1194f
        /* renamed from: d */
        public void mo6822d(Transition transition) {
            if (this.f5500b.getParent() == null) {
                C1234y.m7025b(this.f5499a).mo7022c(this.f5500b);
            } else {
                Visibility.this.mo6908h();
            }
        }

        @Override // androidx.transition.Transition.InterfaceC1194f
        /* renamed from: e */
        public void mo6823e(Transition transition) {
            this.f5501c.setTag(C3339e.save_overlay_view, null);
            C1234y.m7025b(this.f5499a).mo7023d(this.f5500b);
            transition.mo6893U(this);
        }
    }

    /* renamed from: androidx.transition.Visibility$b */
    private static class C1198b extends AnimatorListenerAdapter implements Transition.InterfaceC1194f {

        /* renamed from: a */
        private final View f5503a;

        /* renamed from: b */
        private final int f5504b;

        /* renamed from: c */
        private final ViewGroup f5505c;

        /* renamed from: d */
        private final boolean f5506d;

        /* renamed from: e */
        private boolean f5507e;

        /* renamed from: f */
        boolean f5508f = false;

        C1198b(View view, int i6, boolean z5) {
            this.f5503a = view;
            this.f5504b = i6;
            this.f5505c = (ViewGroup) view.getParent();
            this.f5506d = z5;
            m6946g(true);
        }

        /* renamed from: f */
        private void m6945f() {
            if (!this.f5508f) {
                C1203b0.m6961i(this.f5503a, this.f5504b);
                ViewGroup viewGroup = this.f5505c;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            m6946g(false);
        }

        /* renamed from: g */
        private void m6946g(boolean z5) {
            ViewGroup viewGroup;
            if (!this.f5506d || this.f5507e == z5 || (viewGroup = this.f5505c) == null) {
                return;
            }
            this.f5507e = z5;
            C1234y.m7027d(viewGroup, z5);
        }

        @Override // androidx.transition.Transition.InterfaceC1194f
        /* renamed from: a */
        public void mo6925a(Transition transition) {
        }

        @Override // androidx.transition.Transition.InterfaceC1194f
        /* renamed from: b */
        public void mo6820b(Transition transition) {
        }

        @Override // androidx.transition.Transition.InterfaceC1194f
        /* renamed from: c */
        public void mo6821c(Transition transition) {
            m6946g(false);
        }

        @Override // androidx.transition.Transition.InterfaceC1194f
        /* renamed from: d */
        public void mo6822d(Transition transition) {
            m6946g(true);
        }

        @Override // androidx.transition.Transition.InterfaceC1194f
        /* renamed from: e */
        public void mo6823e(Transition transition) {
            m6945f();
            transition.mo6893U(this);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f5508f = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            m6945f();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator animator) {
            if (this.f5508f) {
                return;
            }
            C1203b0.m6961i(this.f5503a, this.f5504b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator animator) {
            if (this.f5508f) {
                return;
            }
            C1203b0.m6961i(this.f5503a, 0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* renamed from: androidx.transition.Visibility$c */
    private static class C1199c {

        /* renamed from: a */
        boolean f5509a;

        /* renamed from: b */
        boolean f5510b;

        /* renamed from: c */
        int f5511c;

        /* renamed from: d */
        int f5512d;

        /* renamed from: e */
        ViewGroup f5513e;

        /* renamed from: f */
        ViewGroup f5514f;

        C1199c() {
        }
    }

    public Visibility() {
        this.f5498N = 3;
    }

    @SuppressLint({"RestrictedApi"})
    public Visibility(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5498N = 3;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1225p.f5576e);
        int m3032g = C0523n.m3032g(obtainStyledAttributes, (XmlResourceParser) attributeSet, "transitionVisibilityMode", 0, 0);
        obtainStyledAttributes.recycle();
        if (m3032g != 0) {
            m6944p0(m3032g);
        }
    }

    /* renamed from: i0 */
    private void m6939i0(C1229t c1229t) {
        c1229t.f5596a.put("android:visibility:visibility", Integer.valueOf(c1229t.f5597b.getVisibility()));
        c1229t.f5596a.put("android:visibility:parent", c1229t.f5597b.getParent());
        int[] iArr = new int[2];
        c1229t.f5597b.getLocationOnScreen(iArr);
        c1229t.f5596a.put("android:visibility:screenLocation", iArr);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0075, code lost:
    
        if (r9 == 0) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x007f, code lost:
    
        if (r0.f5513e == null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0091, code lost:
    
        if (r0.f5511c == 0) goto L40;
     */
    /* renamed from: k0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private androidx.transition.Visibility.C1199c m6940k0(androidx.transition.C1229t r8, androidx.transition.C1229t r9) {
        /*
            r7 = this;
            androidx.transition.Visibility$c r0 = new androidx.transition.Visibility$c
            r0.<init>()
            r1 = 0
            r0.f5509a = r1
            r0.f5510b = r1
            java.lang.String r2 = "android:visibility:parent"
            r3 = 0
            r4 = -1
            java.lang.String r5 = "android:visibility:visibility"
            if (r8 == 0) goto L33
            java.util.Map<java.lang.String, java.lang.Object> r6 = r8.f5596a
            boolean r6 = r6.containsKey(r5)
            if (r6 == 0) goto L33
            java.util.Map<java.lang.String, java.lang.Object> r6 = r8.f5596a
            java.lang.Object r6 = r6.get(r5)
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r6 = r6.intValue()
            r0.f5511c = r6
            java.util.Map<java.lang.String, java.lang.Object> r6 = r8.f5596a
            java.lang.Object r6 = r6.get(r2)
            android.view.ViewGroup r6 = (android.view.ViewGroup) r6
            r0.f5513e = r6
            goto L37
        L33:
            r0.f5511c = r4
            r0.f5513e = r3
        L37:
            if (r9 == 0) goto L5a
            java.util.Map<java.lang.String, java.lang.Object> r6 = r9.f5596a
            boolean r6 = r6.containsKey(r5)
            if (r6 == 0) goto L5a
            java.util.Map<java.lang.String, java.lang.Object> r3 = r9.f5596a
            java.lang.Object r3 = r3.get(r5)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            r0.f5512d = r3
            java.util.Map<java.lang.String, java.lang.Object> r3 = r9.f5596a
            java.lang.Object r2 = r3.get(r2)
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2
            r0.f5514f = r2
            goto L5e
        L5a:
            r0.f5512d = r4
            r0.f5514f = r3
        L5e:
            r2 = 1
            if (r8 == 0) goto L82
            if (r9 == 0) goto L82
            int r8 = r0.f5511c
            int r9 = r0.f5512d
            if (r8 != r9) goto L70
            android.view.ViewGroup r3 = r0.f5513e
            android.view.ViewGroup r4 = r0.f5514f
            if (r3 != r4) goto L70
            return r0
        L70:
            if (r8 == r9) goto L78
            if (r8 != 0) goto L75
            goto L93
        L75:
            if (r9 != 0) goto L96
            goto L88
        L78:
            android.view.ViewGroup r8 = r0.f5514f
            if (r8 != 0) goto L7d
            goto L93
        L7d:
            android.view.ViewGroup r8 = r0.f5513e
            if (r8 != 0) goto L96
            goto L88
        L82:
            if (r8 != 0) goto L8d
            int r8 = r0.f5512d
            if (r8 != 0) goto L8d
        L88:
            r0.f5510b = r2
        L8a:
            r0.f5509a = r2
            goto L96
        L8d:
            if (r9 != 0) goto L96
            int r8 = r0.f5511c
            if (r8 != 0) goto L96
        L93:
            r0.f5510b = r1
            goto L8a
        L96:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Visibility.m6940k0(androidx.transition.t, androidx.transition.t):androidx.transition.Visibility$c");
    }

    @Override // androidx.transition.Transition
    /* renamed from: G */
    public String[] mo6803G() {
        return f5497O;
    }

    @Override // androidx.transition.Transition
    /* renamed from: I */
    public boolean mo6889I(C1229t c1229t, C1229t c1229t2) {
        if (c1229t == null && c1229t2 == null) {
            return false;
        }
        if (c1229t != null && c1229t2 != null && c1229t2.f5596a.containsKey("android:visibility:visibility") != c1229t.f5596a.containsKey("android:visibility:visibility")) {
            return false;
        }
        C1199c m6940k0 = m6940k0(c1229t, c1229t2);
        if (m6940k0.f5509a) {
            return m6940k0.f5511c == 0 || m6940k0.f5512d == 0;
        }
        return false;
    }

    @Override // androidx.transition.Transition
    /* renamed from: i */
    public void mo6804i(C1229t c1229t) {
        m6939i0(c1229t);
    }

    /* renamed from: j0 */
    public int m6941j0() {
        return this.f5498N;
    }

    @Override // androidx.transition.Transition
    /* renamed from: l */
    public void mo6806l(C1229t c1229t) {
        m6939i0(c1229t);
    }

    /* renamed from: l0 */
    public Animator mo6859l0(ViewGroup viewGroup, View view, C1229t c1229t, C1229t c1229t2) {
        return null;
    }

    /* renamed from: m0 */
    public Animator m6942m0(ViewGroup viewGroup, C1229t c1229t, int i6, C1229t c1229t2, int i7) {
        if ((this.f5498N & 1) != 1 || c1229t2 == null) {
            return null;
        }
        if (c1229t == null) {
            View view = (View) c1229t2.f5597b.getParent();
            if (m6940k0(m6920w(view, false), m6888H(view, false)).f5509a) {
                return null;
            }
        }
        return mo6859l0(viewGroup, c1229t2.f5597b, c1229t, c1229t2);
    }

    /* renamed from: n0 */
    public Animator mo6860n0(ViewGroup viewGroup, View view, C1229t c1229t, C1229t c1229t2) {
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x0089, code lost:
    
        if (r17.f5480z != false) goto L43;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x004a  */
    /* renamed from: o0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.animation.Animator m6943o0(android.view.ViewGroup r18, androidx.transition.C1229t r19, int r20, androidx.transition.C1229t r21, int r22) {
        /*
            Method dump skipped, instructions count: 264
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Visibility.m6943o0(android.view.ViewGroup, androidx.transition.t, int, androidx.transition.t, int):android.animation.Animator");
    }

    @Override // androidx.transition.Transition
    /* renamed from: p */
    public Animator mo6807p(ViewGroup viewGroup, C1229t c1229t, C1229t c1229t2) {
        C1199c m6940k0 = m6940k0(c1229t, c1229t2);
        if (!m6940k0.f5509a) {
            return null;
        }
        if (m6940k0.f5513e == null && m6940k0.f5514f == null) {
            return null;
        }
        return m6940k0.f5510b ? m6942m0(viewGroup, c1229t, m6940k0.f5511c, c1229t2, m6940k0.f5512d) : m6943o0(viewGroup, c1229t, m6940k0.f5511c, c1229t2, m6940k0.f5512d);
    }

    /* renamed from: p0 */
    public void m6944p0(int i6) {
        if ((i6 & (-4)) != 0) {
            throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
        }
        this.f5498N = i6;
    }
}
