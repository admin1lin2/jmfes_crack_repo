package com.google.android.material.appbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.OverScroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.C0664b1;
import p143v.C3425a;

/* loaded from: classes.dex */
abstract class HeaderBehavior<V extends View> extends ViewOffsetBehavior<V> {

    /* renamed from: d */
    private Runnable f7023d;

    /* renamed from: e */
    OverScroller f7024e;

    /* renamed from: f */
    private boolean f7025f;

    /* renamed from: g */
    private int f7026g;

    /* renamed from: h */
    private int f7027h;

    /* renamed from: i */
    private int f7028i;

    /* renamed from: j */
    private VelocityTracker f7029j;

    /* renamed from: com.google.android.material.appbar.HeaderBehavior$a */
    private class RunnableC1529a implements Runnable {

        /* renamed from: c */
        private final CoordinatorLayout f7030c;

        /* renamed from: f */
        private final V f7031f;

        RunnableC1529a(CoordinatorLayout coordinatorLayout, V v5) {
            this.f7030c = coordinatorLayout;
            this.f7031f = v5;
        }

        @Override // java.lang.Runnable
        public void run() {
            OverScroller overScroller;
            if (this.f7031f == null || (overScroller = HeaderBehavior.this.f7024e) == null) {
                return;
            }
            if (!overScroller.computeScrollOffset()) {
                HeaderBehavior.this.mo8424N(this.f7030c, this.f7031f);
                return;
            }
            HeaderBehavior headerBehavior = HeaderBehavior.this;
            headerBehavior.m8491P(this.f7030c, this.f7031f, headerBehavior.f7024e.getCurrY());
            C0664b1.m3622m0(this.f7031f, this);
        }
    }

    public HeaderBehavior() {
        this.f7026g = -1;
        this.f7028i = -1;
    }

    public HeaderBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f7026g = -1;
        this.f7028i = -1;
    }

    /* renamed from: I */
    private void m8488I() {
        if (this.f7029j == null) {
            this.f7029j = VelocityTracker.obtain();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x008c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007b  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: D */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean mo2727D(androidx.coordinatorlayout.widget.CoordinatorLayout r12, V r13, android.view.MotionEvent r14) {
        /*
            r11 = this;
            int r0 = r14.getActionMasked()
            r1 = -1
            r2 = 1
            r3 = 0
            if (r0 == r2) goto L4e
            r4 = 2
            if (r0 == r4) goto L2d
            r12 = 3
            if (r0 == r12) goto L72
            r12 = 6
            if (r0 == r12) goto L13
            goto L4c
        L13:
            int r12 = r14.getActionIndex()
            if (r12 != 0) goto L1b
            r12 = 1
            goto L1c
        L1b:
            r12 = 0
        L1c:
            int r13 = r14.getPointerId(r12)
            r11.f7026g = r13
            float r12 = r14.getY(r12)
            r13 = 1056964608(0x3f000000, float:0.5)
            float r12 = r12 + r13
            int r12 = (int) r12
            r11.f7027h = r12
            goto L4c
        L2d:
            int r0 = r11.f7026g
            int r0 = r14.findPointerIndex(r0)
            if (r0 != r1) goto L36
            return r3
        L36:
            float r0 = r14.getY(r0)
            int r0 = (int) r0
            int r1 = r11.f7027h
            int r7 = r1 - r0
            r11.f7027h = r0
            int r8 = r11.mo8421K(r13)
            r9 = 0
            r4 = r11
            r5 = r12
            r6 = r13
            r4.m8490O(r5, r6, r7, r8, r9)
        L4c:
            r12 = 0
            goto L81
        L4e:
            android.view.VelocityTracker r0 = r11.f7029j
            if (r0 == 0) goto L72
            r0.addMovement(r14)
            android.view.VelocityTracker r0 = r11.f7029j
            r4 = 1000(0x3e8, float:1.401E-42)
            r0.computeCurrentVelocity(r4)
            android.view.VelocityTracker r0 = r11.f7029j
            int r4 = r11.f7026g
            float r10 = r0.getYVelocity(r4)
            int r0 = r11.mo8422L(r13)
            int r8 = -r0
            r9 = 0
            r5 = r11
            r6 = r12
            r7 = r13
            r5.m8489J(r6, r7, r8, r9, r10)
            r12 = 1
            goto L73
        L72:
            r12 = 0
        L73:
            r11.f7025f = r3
            r11.f7026g = r1
            android.view.VelocityTracker r13 = r11.f7029j
            if (r13 == 0) goto L81
            r13.recycle()
            r13 = 0
            r11.f7029j = r13
        L81:
            android.view.VelocityTracker r13 = r11.f7029j
            if (r13 == 0) goto L88
            r13.addMovement(r14)
        L88:
            boolean r13 = r11.f7025f
            if (r13 != 0) goto L90
            if (r12 == 0) goto L8f
            goto L90
        L8f:
            r2 = 0
        L90:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.appbar.HeaderBehavior.mo2727D(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.MotionEvent):boolean");
    }

    /* renamed from: H */
    boolean mo8420H(V v5) {
        return false;
    }

    /* renamed from: J */
    final boolean m8489J(CoordinatorLayout coordinatorLayout, V v5, int i6, int i7, float f6) {
        Runnable runnable = this.f7023d;
        if (runnable != null) {
            v5.removeCallbacks(runnable);
            this.f7023d = null;
        }
        if (this.f7024e == null) {
            this.f7024e = new OverScroller(v5.getContext());
        }
        this.f7024e.fling(0, mo8444E(), 0, Math.round(f6), 0, 0, i6, i7);
        if (!this.f7024e.computeScrollOffset()) {
            mo8424N(coordinatorLayout, v5);
            return false;
        }
        RunnableC1529a runnableC1529a = new RunnableC1529a(coordinatorLayout, v5);
        this.f7023d = runnableC1529a;
        C0664b1.m3622m0(v5, runnableC1529a);
        return true;
    }

    /* renamed from: K */
    int mo8421K(V v5) {
        return -v5.getHeight();
    }

    /* renamed from: L */
    int mo8422L(V v5) {
        return v5.getHeight();
    }

    /* renamed from: M */
    int mo8423M() {
        return mo8444E();
    }

    /* renamed from: N */
    void mo8424N(CoordinatorLayout coordinatorLayout, V v5) {
    }

    /* renamed from: O */
    final int m8490O(CoordinatorLayout coordinatorLayout, V v5, int i6, int i7, int i8) {
        return mo8425Q(coordinatorLayout, v5, mo8423M() - i6, i7, i8);
    }

    /* renamed from: P */
    int m8491P(CoordinatorLayout coordinatorLayout, V v5, int i6) {
        return mo8425Q(coordinatorLayout, v5, i6, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    /* renamed from: Q */
    int mo8425Q(CoordinatorLayout coordinatorLayout, V v5, int i6, int i7, int i8) {
        int m16976b;
        int mo8444E = mo8444E();
        if (i7 == 0 || mo8444E < i7 || mo8444E > i8 || mo8444E == (m16976b = C3425a.m16976b(i6, i7, i8))) {
            return 0;
        }
        mo8445G(m16976b);
        return mo8444E - m16976b;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: k */
    public boolean mo2738k(CoordinatorLayout coordinatorLayout, V v5, MotionEvent motionEvent) {
        int findPointerIndex;
        if (this.f7028i < 0) {
            this.f7028i = ViewConfiguration.get(coordinatorLayout.getContext()).getScaledTouchSlop();
        }
        if (motionEvent.getActionMasked() == 2 && this.f7025f) {
            int i6 = this.f7026g;
            if (i6 == -1 || (findPointerIndex = motionEvent.findPointerIndex(i6)) == -1) {
                return false;
            }
            int y5 = (int) motionEvent.getY(findPointerIndex);
            if (Math.abs(y5 - this.f7027h) > this.f7028i) {
                this.f7027h = y5;
                return true;
            }
        }
        if (motionEvent.getActionMasked() == 0) {
            this.f7026g = -1;
            int x5 = (int) motionEvent.getX();
            int y6 = (int) motionEvent.getY();
            boolean z5 = mo8420H(v5) && coordinatorLayout.m2705F(v5, x5, y6);
            this.f7025f = z5;
            if (z5) {
                this.f7027h = y6;
                this.f7026g = motionEvent.getPointerId(0);
                m8488I();
                OverScroller overScroller = this.f7024e;
                if (overScroller != null && !overScroller.isFinished()) {
                    this.f7024e.abortAnimation();
                    return true;
                }
            }
        }
        VelocityTracker velocityTracker = this.f7029j;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        return false;
    }
}
