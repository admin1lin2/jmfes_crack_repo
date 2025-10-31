package androidx.appcompat.widget;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import androidx.appcompat.view.menu.InterfaceC0177p;

/* renamed from: androidx.appcompat.widget.u1 */
/* loaded from: classes.dex */
public abstract class AbstractViewOnTouchListenerC0343u1 implements View.OnTouchListener, View.OnAttachStateChangeListener {

    /* renamed from: c */
    private final float f1552c;

    /* renamed from: f */
    private final int f1553f;

    /* renamed from: g */
    private final int f1554g;

    /* renamed from: h */
    final View f1555h;

    /* renamed from: i */
    private Runnable f1556i;

    /* renamed from: j */
    private Runnable f1557j;

    /* renamed from: k */
    private boolean f1558k;

    /* renamed from: l */
    private int f1559l;

    /* renamed from: m */
    private final int[] f1560m = new int[2];

    /* renamed from: androidx.appcompat.widget.u1$a */
    private class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewParent parent = AbstractViewOnTouchListenerC0343u1.this.f1555h.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }
    }

    /* renamed from: androidx.appcompat.widget.u1$b */
    private class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractViewOnTouchListenerC0343u1.this.m1466e();
        }
    }

    public AbstractViewOnTouchListenerC0343u1(View view) {
        this.f1555h = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.f1552c = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.f1553f = tapTimeout;
        this.f1554g = (tapTimeout + ViewConfiguration.getLongPressTimeout()) / 2;
    }

    /* renamed from: a */
    private void m1460a() {
        Runnable runnable = this.f1557j;
        if (runnable != null) {
            this.f1555h.removeCallbacks(runnable);
        }
        Runnable runnable2 = this.f1556i;
        if (runnable2 != null) {
            this.f1555h.removeCallbacks(runnable2);
        }
    }

    /* renamed from: f */
    private boolean m1461f(MotionEvent motionEvent) {
        C0335s1 c0335s1;
        View view = this.f1555h;
        InterfaceC0177p mo616b = mo616b();
        if (mo616b == null || !mo616b.mo661c() || (c0335s1 = (C0335s1) mo616b.mo663h()) == null || !c0335s1.isShown()) {
            return false;
        }
        MotionEvent obtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
        m1464i(view, obtainNoHistory);
        m1465j(c0335s1, obtainNoHistory);
        boolean mo994e = c0335s1.mo994e(obtainNoHistory, this.f1559l);
        obtainNoHistory.recycle();
        int actionMasked = motionEvent.getActionMasked();
        return mo994e && (actionMasked != 1 && actionMasked != 3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0017, code lost:
    
        if (r1 != 3) goto L28;
     */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean m1462g(android.view.MotionEvent r6) {
        /*
            r5 = this;
            android.view.View r0 = r5.f1555h
            boolean r1 = r0.isEnabled()
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            int r1 = r6.getActionMasked()
            if (r1 == 0) goto L41
            r3 = 1
            if (r1 == r3) goto L3d
            r4 = 2
            if (r1 == r4) goto L1a
            r6 = 3
            if (r1 == r6) goto L3d
            goto L6d
        L1a:
            int r1 = r5.f1559l
            int r1 = r6.findPointerIndex(r1)
            if (r1 < 0) goto L6d
            float r4 = r6.getX(r1)
            float r6 = r6.getY(r1)
            float r1 = r5.f1552c
            boolean r6 = m1463h(r0, r4, r6, r1)
            if (r6 != 0) goto L6d
            r5.m1460a()
            android.view.ViewParent r6 = r0.getParent()
            r6.requestDisallowInterceptTouchEvent(r3)
            return r3
        L3d:
            r5.m1460a()
            goto L6d
        L41:
            int r6 = r6.getPointerId(r2)
            r5.f1559l = r6
            java.lang.Runnable r6 = r5.f1556i
            if (r6 != 0) goto L52
            androidx.appcompat.widget.u1$a r6 = new androidx.appcompat.widget.u1$a
            r6.<init>()
            r5.f1556i = r6
        L52:
            java.lang.Runnable r6 = r5.f1556i
            int r1 = r5.f1553f
            long r3 = (long) r1
            r0.postDelayed(r6, r3)
            java.lang.Runnable r6 = r5.f1557j
            if (r6 != 0) goto L65
            androidx.appcompat.widget.u1$b r6 = new androidx.appcompat.widget.u1$b
            r6.<init>()
            r5.f1557j = r6
        L65:
            java.lang.Runnable r6 = r5.f1557j
            int r1 = r5.f1554g
            long r3 = (long) r1
            r0.postDelayed(r6, r3)
        L6d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.AbstractViewOnTouchListenerC0343u1.m1462g(android.view.MotionEvent):boolean");
    }

    /* renamed from: h */
    private static boolean m1463h(View view, float f6, float f7, float f8) {
        float f9 = -f8;
        return f6 >= f9 && f7 >= f9 && f6 < ((float) (view.getRight() - view.getLeft())) + f8 && f7 < ((float) (view.getBottom() - view.getTop())) + f8;
    }

    /* renamed from: i */
    private boolean m1464i(View view, MotionEvent motionEvent) {
        view.getLocationOnScreen(this.f1560m);
        motionEvent.offsetLocation(r0[0], r0[1]);
        return true;
    }

    /* renamed from: j */
    private boolean m1465j(View view, MotionEvent motionEvent) {
        view.getLocationOnScreen(this.f1560m);
        motionEvent.offsetLocation(-r0[0], -r0[1]);
        return true;
    }

    /* renamed from: b */
    public abstract InterfaceC0177p mo616b();

    /* renamed from: c */
    protected abstract boolean mo617c();

    /* renamed from: d */
    protected boolean mo867d() {
        InterfaceC0177p mo616b = mo616b();
        if (mo616b == null || !mo616b.mo661c()) {
            return true;
        }
        mo616b.dismiss();
        return true;
    }

    /* renamed from: e */
    void m1466e() {
        m1460a();
        View view = this.f1555h;
        if (view.isEnabled() && !view.isLongClickable() && mo617c()) {
            view.getParent().requestDisallowInterceptTouchEvent(true);
            long uptimeMillis = SystemClock.uptimeMillis();
            MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
            view.onTouchEvent(obtain);
            obtain.recycle();
            this.f1558k = true;
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z5;
        boolean z6 = this.f1558k;
        if (z6) {
            z5 = m1461f(motionEvent) || !mo867d();
        } else {
            z5 = m1462g(motionEvent) && mo617c();
            if (z5) {
                long uptimeMillis = SystemClock.uptimeMillis();
                MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                this.f1555h.onTouchEvent(obtain);
                obtain.recycle();
            }
        }
        this.f1558k = z5;
        return z5 || z6;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        this.f1558k = false;
        this.f1559l = -1;
        Runnable runnable = this.f1556i;
        if (runnable != null) {
            this.f1555h.removeCallbacks(runnable);
        }
    }
}
