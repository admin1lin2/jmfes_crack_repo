package androidx.transition;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.core.view.C0664b1;
import p132t0.C3339e;

@SuppressLint({"ViewConstructor"})
/* renamed from: androidx.transition.h */
/* loaded from: classes.dex */
class C1214h extends ViewGroup implements InterfaceC1208e {

    /* renamed from: c */
    ViewGroup f5555c;

    /* renamed from: f */
    View f5556f;

    /* renamed from: g */
    final View f5557g;

    /* renamed from: h */
    int f5558h;

    /* renamed from: i */
    private Matrix f5559i;

    /* renamed from: j */
    private final ViewTreeObserver.OnPreDrawListener f5560j;

    /* renamed from: androidx.transition.h$a */
    class a implements ViewTreeObserver.OnPreDrawListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            View view;
            C0664b1.m3620l0(C1214h.this);
            C1214h c1214h = C1214h.this;
            ViewGroup viewGroup = c1214h.f5555c;
            if (viewGroup == null || (view = c1214h.f5556f) == null) {
                return true;
            }
            viewGroup.endViewTransition(view);
            C0664b1.m3620l0(C1214h.this.f5555c);
            C1214h c1214h2 = C1214h.this;
            c1214h2.f5555c = null;
            c1214h2.f5556f = null;
            return true;
        }
    }

    C1214h(View view) {
        super(view.getContext());
        this.f5560j = new a();
        this.f5557g = view;
        setWillNotDraw(false);
        setClipChildren(false);
        setLayerType(2, null);
    }

    /* renamed from: b */
    static C1214h m6993b(View view, ViewGroup viewGroup, Matrix matrix) {
        int i6;
        C1210f c1210f;
        if (!(view.getParent() instanceof ViewGroup)) {
            throw new IllegalArgumentException("Ghosted views must be parented by a ViewGroup");
        }
        C1210f m6980b = C1210f.m6980b(viewGroup);
        C1214h m6996e = m6996e(view);
        if (m6996e == null || (c1210f = (C1210f) m6996e.getParent()) == m6980b) {
            i6 = 0;
        } else {
            i6 = m6996e.f5558h;
            c1210f.removeView(m6996e);
            m6996e = null;
        }
        if (m6996e == null) {
            if (matrix == null) {
                matrix = new Matrix();
                m6994c(view, viewGroup, matrix);
            }
            m6996e = new C1214h(view);
            m6996e.m6999h(matrix);
            if (m6980b == null) {
                m6980b = new C1210f(viewGroup);
            } else {
                m6980b.m6986g();
            }
            m6995d(viewGroup, m6980b);
            m6995d(viewGroup, m6996e);
            m6980b.m6985a(m6996e);
            m6996e.f5558h = i6;
        } else if (matrix != null) {
            m6996e.m6999h(matrix);
        }
        m6996e.f5558h++;
        return m6996e;
    }

    /* renamed from: c */
    static void m6994c(View view, ViewGroup viewGroup, Matrix matrix) {
        ViewGroup viewGroup2 = (ViewGroup) view.getParent();
        matrix.reset();
        C1203b0.m6962j(viewGroup2, matrix);
        matrix.preTranslate(-viewGroup2.getScrollX(), -viewGroup2.getScrollY());
        C1203b0.m6963k(viewGroup, matrix);
    }

    /* renamed from: d */
    static void m6995d(View view, View view2) {
        C1203b0.m6959g(view2, view2.getLeft(), view2.getTop(), view2.getLeft() + view.getWidth(), view2.getTop() + view.getHeight());
    }

    /* renamed from: e */
    static C1214h m6996e(View view) {
        return (C1214h) view.getTag(C3339e.ghost_view);
    }

    /* renamed from: f */
    static void m6997f(View view) {
        C1214h m6996e = m6996e(view);
        if (m6996e != null) {
            int i6 = m6996e.f5558h - 1;
            m6996e.f5558h = i6;
            if (i6 <= 0) {
                ((C1210f) m6996e.getParent()).removeView(m6996e);
            }
        }
    }

    /* renamed from: g */
    static void m6998g(View view, C1214h c1214h) {
        view.setTag(C3339e.ghost_view, c1214h);
    }

    @Override // androidx.transition.InterfaceC1208e
    /* renamed from: a */
    public void mo6978a(ViewGroup viewGroup, View view) {
        this.f5555c = viewGroup;
        this.f5556f = view;
    }

    /* renamed from: h */
    void m6999h(Matrix matrix) {
        this.f5559i = matrix;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        m6998g(this.f5557g, this);
        this.f5557g.getViewTreeObserver().addOnPreDrawListener(this.f5560j);
        C1203b0.m6961i(this.f5557g, 4);
        if (this.f5557g.getParent() != null) {
            ((View) this.f5557g.getParent()).invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        this.f5557g.getViewTreeObserver().removeOnPreDrawListener(this.f5560j);
        C1203b0.m6961i(this.f5557g, 0);
        m6998g(this.f5557g, null);
        if (this.f5557g.getParent() != null) {
            ((View) this.f5557g.getParent()).invalidate();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        C1202b.m6952a(canvas, true);
        canvas.setMatrix(this.f5559i);
        C1203b0.m6961i(this.f5557g, 0);
        this.f5557g.invalidate();
        C1203b0.m6961i(this.f5557g, 4);
        drawChild(canvas, this.f5557g, getDrawingTime());
        C1202b.m6952a(canvas, false);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
    }

    @Override // android.view.View, androidx.transition.InterfaceC1208e
    public void setVisibility(int i6) {
        super.setVisibility(i6);
        if (m6996e(this.f5557g) == this) {
            C1203b0.m6961i(this.f5557g, i6 == 0 ? 4 : 0);
        }
    }
}
