package com.google.android.material.behavior;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.C0664b1;
import androidx.core.view.accessibility.C0634c0;
import androidx.core.view.accessibility.InterfaceC0640f0;
import p161y.C3483d;

/* loaded from: classes.dex */
public class SwipeDismissBehavior<V extends View> extends CoordinatorLayout.Behavior<V> {

    /* renamed from: a */
    C3483d f7120a;

    /* renamed from: b */
    InterfaceC1547c f7121b;

    /* renamed from: c */
    private boolean f7122c;

    /* renamed from: d */
    private boolean f7123d;

    /* renamed from: f */
    private boolean f7125f;

    /* renamed from: e */
    private float f7124e = 0.0f;

    /* renamed from: g */
    int f7126g = 2;

    /* renamed from: h */
    float f7127h = 0.5f;

    /* renamed from: i */
    float f7128i = 0.0f;

    /* renamed from: j */
    float f7129j = 0.5f;

    /* renamed from: k */
    private final C3483d.c f7130k = new C1545a();

    /* renamed from: com.google.android.material.behavior.SwipeDismissBehavior$a */
    class C1545a extends C3483d.c {

        /* renamed from: a */
        private int f7131a;

        /* renamed from: b */
        private int f7132b = -1;

        C1545a() {
        }

        /* renamed from: n */
        private boolean m8636n(View view, float f6) {
            if (f6 == 0.0f) {
                return Math.abs(view.getLeft() - this.f7131a) >= Math.round(((float) view.getWidth()) * SwipeDismissBehavior.this.f7127h);
            }
            boolean z5 = C0664b1.m3557E(view) == 1;
            int i6 = SwipeDismissBehavior.this.f7126g;
            if (i6 == 2) {
                return true;
            }
            if (i6 == 0) {
                if (z5) {
                    if (f6 >= 0.0f) {
                        return false;
                    }
                } else if (f6 <= 0.0f) {
                    return false;
                }
                return true;
            }
            if (i6 != 1) {
                return false;
            }
            if (z5) {
                if (f6 <= 0.0f) {
                    return false;
                }
            } else if (f6 >= 0.0f) {
                return false;
            }
            return true;
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x001c, code lost:
        
            r5 = r2.f7131a;
            r3 = r3.getWidth() + r5;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x0026, code lost:
        
            if (r5 != false) goto L10;
         */
        /* JADX WARN: Code restructure failed: missing block: B:6:0x0010, code lost:
        
            if (r5 != false) goto L9;
         */
        /* JADX WARN: Code restructure failed: missing block: B:7:0x0012, code lost:
        
            r5 = r2.f7131a - r3.getWidth();
            r3 = r2.f7131a;
         */
        @Override // p161y.C3483d.c
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public int mo4378a(android.view.View r3, int r4, int r5) {
            /*
                r2 = this;
                int r5 = androidx.core.view.C0664b1.m3557E(r3)
                r0 = 1
                if (r5 != r0) goto L9
                r5 = 1
                goto La
            L9:
                r5 = 0
            La:
                com.google.android.material.behavior.SwipeDismissBehavior r1 = com.google.android.material.behavior.SwipeDismissBehavior.this
                int r1 = r1.f7126g
                if (r1 != 0) goto L24
                if (r5 == 0) goto L1c
            L12:
                int r5 = r2.f7131a
                int r3 = r3.getWidth()
                int r5 = r5 - r3
                int r3 = r2.f7131a
                goto L37
            L1c:
                int r5 = r2.f7131a
                int r3 = r3.getWidth()
                int r3 = r3 + r5
                goto L37
            L24:
                if (r1 != r0) goto L29
                if (r5 == 0) goto L12
                goto L1c
            L29:
                int r5 = r2.f7131a
                int r0 = r3.getWidth()
                int r5 = r5 - r0
                int r0 = r2.f7131a
                int r3 = r3.getWidth()
                int r3 = r3 + r0
            L37:
                int r3 = com.google.android.material.behavior.SwipeDismissBehavior.m8627H(r5, r4, r3)
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.behavior.SwipeDismissBehavior.C1545a.mo4378a(android.view.View, int, int):int");
        }

        @Override // p161y.C3483d.c
        /* renamed from: b */
        public int mo4379b(View view, int i6, int i7) {
            return view.getTop();
        }

        @Override // p161y.C3483d.c
        /* renamed from: d */
        public int mo4380d(View view) {
            return view.getWidth();
        }

        @Override // p161y.C3483d.c
        /* renamed from: i */
        public void mo4384i(View view, int i6) {
            this.f7132b = i6;
            this.f7131a = view.getLeft();
            ViewParent parent = view.getParent();
            if (parent != null) {
                SwipeDismissBehavior.this.f7123d = true;
                parent.requestDisallowInterceptTouchEvent(true);
                SwipeDismissBehavior.this.f7123d = false;
            }
        }

        @Override // p161y.C3483d.c
        /* renamed from: j */
        public void mo4385j(int i6) {
            InterfaceC1547c interfaceC1547c = SwipeDismissBehavior.this.f7121b;
            if (interfaceC1547c != null) {
                interfaceC1547c.mo8638b(i6);
            }
        }

        @Override // p161y.C3483d.c
        /* renamed from: k */
        public void mo4386k(View view, int i6, int i7, int i8, int i9) {
            float width = view.getWidth() * SwipeDismissBehavior.this.f7128i;
            float width2 = view.getWidth() * SwipeDismissBehavior.this.f7129j;
            float abs = Math.abs(i6 - this.f7131a);
            if (abs <= width) {
                view.setAlpha(1.0f);
            } else if (abs >= width2) {
                view.setAlpha(0.0f);
            } else {
                view.setAlpha(SwipeDismissBehavior.m8626G(0.0f, 1.0f - SwipeDismissBehavior.m8629J(width, width2, abs), 1.0f));
            }
        }

        @Override // p161y.C3483d.c
        /* renamed from: l */
        public void mo4387l(View view, float f6, float f7) {
            int i6;
            boolean z5;
            InterfaceC1547c interfaceC1547c;
            this.f7132b = -1;
            int width = view.getWidth();
            if (m8636n(view, f6)) {
                if (f6 >= 0.0f) {
                    int left = view.getLeft();
                    int i7 = this.f7131a;
                    if (left >= i7) {
                        i6 = i7 + width;
                        z5 = true;
                    }
                }
                i6 = this.f7131a - width;
                z5 = true;
            } else {
                i6 = this.f7131a;
                z5 = false;
            }
            if (SwipeDismissBehavior.this.f7120a.m17259P(i6, view.getTop())) {
                C0664b1.m3622m0(view, new RunnableC1548d(view, z5));
            } else {
                if (!z5 || (interfaceC1547c = SwipeDismissBehavior.this.f7121b) == null) {
                    return;
                }
                interfaceC1547c.mo8637a(view);
            }
        }

        @Override // p161y.C3483d.c
        /* renamed from: m */
        public boolean mo4388m(View view, int i6) {
            int i7 = this.f7132b;
            return (i7 == -1 || i7 == i6) && SwipeDismissBehavior.this.mo8631F(view);
        }
    }

    /* renamed from: com.google.android.material.behavior.SwipeDismissBehavior$b */
    class C1546b implements InterfaceC0640f0 {
        C1546b() {
        }

        @Override // androidx.core.view.accessibility.InterfaceC0640f0
        /* renamed from: a */
        public boolean mo3518a(View view, InterfaceC0640f0.a aVar) {
            boolean z5 = false;
            if (!SwipeDismissBehavior.this.mo8631F(view)) {
                return false;
            }
            boolean z6 = C0664b1.m3557E(view) == 1;
            int i6 = SwipeDismissBehavior.this.f7126g;
            if ((i6 == 0 && z6) || (i6 == 1 && !z6)) {
                z5 = true;
            }
            int width = view.getWidth();
            if (z5) {
                width = -width;
            }
            C0664b1.m3606e0(view, width);
            view.setAlpha(0.0f);
            InterfaceC1547c interfaceC1547c = SwipeDismissBehavior.this.f7121b;
            if (interfaceC1547c != null) {
                interfaceC1547c.mo8637a(view);
            }
            return true;
        }
    }

    /* renamed from: com.google.android.material.behavior.SwipeDismissBehavior$c */
    public interface InterfaceC1547c {
        /* renamed from: a */
        void mo8637a(View view);

        /* renamed from: b */
        void mo8638b(int i6);
    }

    /* renamed from: com.google.android.material.behavior.SwipeDismissBehavior$d */
    private class RunnableC1548d implements Runnable {

        /* renamed from: c */
        private final View f7135c;

        /* renamed from: f */
        private final boolean f7136f;

        RunnableC1548d(View view, boolean z5) {
            this.f7135c = view;
            this.f7136f = z5;
        }

        @Override // java.lang.Runnable
        public void run() {
            InterfaceC1547c interfaceC1547c;
            C3483d c3483d = SwipeDismissBehavior.this.f7120a;
            if (c3483d != null && c3483d.m17268n(true)) {
                C0664b1.m3622m0(this.f7135c, this);
            } else {
                if (!this.f7136f || (interfaceC1547c = SwipeDismissBehavior.this.f7121b) == null) {
                    return;
                }
                interfaceC1547c.mo8637a(this.f7135c);
            }
        }
    }

    /* renamed from: G */
    static float m8626G(float f6, float f7, float f8) {
        return Math.min(Math.max(f6, f7), f8);
    }

    /* renamed from: H */
    static int m8627H(int i6, int i7, int i8) {
        return Math.min(Math.max(i6, i7), i8);
    }

    /* renamed from: I */
    private void m8628I(ViewGroup viewGroup) {
        if (this.f7120a == null) {
            this.f7120a = this.f7125f ? C3483d.m17241o(viewGroup, this.f7124e, this.f7130k) : C3483d.m17242p(viewGroup, this.f7130k);
        }
    }

    /* renamed from: J */
    static float m8629J(float f6, float f7, float f8) {
        return (f8 - f6) / (f7 - f6);
    }

    /* renamed from: O */
    private void m8630O(View view) {
        C0664b1.m3626o0(view, 1048576);
        if (mo8631F(view)) {
            C0664b1.m3630q0(view, C0634c0.a.f3387y, null, new C1546b());
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: D */
    public boolean mo2727D(CoordinatorLayout coordinatorLayout, V v5, MotionEvent motionEvent) {
        if (this.f7120a == null) {
            return false;
        }
        if (this.f7123d && motionEvent.getActionMasked() == 3) {
            return true;
        }
        this.f7120a.m17254G(motionEvent);
        return true;
    }

    /* renamed from: F */
    public boolean mo8631F(View view) {
        return true;
    }

    /* renamed from: K */
    public void m8632K(float f6) {
        this.f7129j = m8626G(0.0f, f6, 1.0f);
    }

    /* renamed from: L */
    public void m8633L(InterfaceC1547c interfaceC1547c) {
        this.f7121b = interfaceC1547c;
    }

    /* renamed from: M */
    public void m8634M(float f6) {
        this.f7128i = m8626G(0.0f, f6, 1.0f);
    }

    /* renamed from: N */
    public void m8635N(int i6) {
        this.f7126g = i6;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: k */
    public boolean mo2738k(CoordinatorLayout coordinatorLayout, V v5, MotionEvent motionEvent) {
        boolean z5 = this.f7122c;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            z5 = coordinatorLayout.m2705F(v5, (int) motionEvent.getX(), (int) motionEvent.getY());
            this.f7122c = z5;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f7122c = false;
        }
        if (!z5) {
            return false;
        }
        m8628I(coordinatorLayout);
        return !this.f7123d && this.f7120a.m17260Q(motionEvent);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: l */
    public boolean mo2739l(CoordinatorLayout coordinatorLayout, V v5, int i6) {
        boolean mo2739l = super.mo2739l(coordinatorLayout, v5, i6);
        if (C0664b1.m3553C(v5) == 0) {
            C0664b1.m3560F0(v5, 1);
            m8630O(v5);
        }
        return mo2739l;
    }
}
