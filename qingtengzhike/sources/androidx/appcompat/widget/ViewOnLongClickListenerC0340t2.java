package androidx.appcompat.widget;

import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityManager;
import androidx.core.view.C0664b1;
import androidx.core.view.C0780w2;

/* renamed from: androidx.appcompat.widget.t2 */
/* loaded from: classes.dex */
class ViewOnLongClickListenerC0340t2 implements View.OnLongClickListener, View.OnHoverListener, View.OnAttachStateChangeListener {

    /* renamed from: o */
    private static ViewOnLongClickListenerC0340t2 f1540o;

    /* renamed from: p */
    private static ViewOnLongClickListenerC0340t2 f1541p;

    /* renamed from: c */
    private final View f1542c;

    /* renamed from: f */
    private final CharSequence f1543f;

    /* renamed from: g */
    private final int f1544g;

    /* renamed from: h */
    private final Runnable f1545h = new Runnable() { // from class: androidx.appcompat.widget.r2
        @Override // java.lang.Runnable
        public final void run() {
            ViewOnLongClickListenerC0340t2.this.m1451e();
        }
    };

    /* renamed from: i */
    private final Runnable f1546i = new Runnable() { // from class: androidx.appcompat.widget.s2
        @Override // java.lang.Runnable
        public final void run() {
            ViewOnLongClickListenerC0340t2.this.m1456d();
        }
    };

    /* renamed from: j */
    private int f1547j;

    /* renamed from: k */
    private int f1548k;

    /* renamed from: l */
    private C0344u2 f1549l;

    /* renamed from: m */
    private boolean f1550m;

    /* renamed from: n */
    private boolean f1551n;

    private ViewOnLongClickListenerC0340t2(View view, CharSequence charSequence) {
        this.f1542c = view;
        this.f1543f = charSequence;
        this.f1544g = C0780w2.m4092c(ViewConfiguration.get(view.getContext()));
        m1450c();
        view.setOnLongClickListener(this);
        view.setOnHoverListener(this);
    }

    /* renamed from: b */
    private void m1449b() {
        this.f1542c.removeCallbacks(this.f1545h);
    }

    /* renamed from: c */
    private void m1450c() {
        this.f1551n = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public /* synthetic */ void m1451e() {
        m1457i(false);
    }

    /* renamed from: f */
    private void m1452f() {
        this.f1542c.postDelayed(this.f1545h, ViewConfiguration.getLongPressTimeout());
    }

    /* renamed from: g */
    private static void m1453g(ViewOnLongClickListenerC0340t2 viewOnLongClickListenerC0340t2) {
        ViewOnLongClickListenerC0340t2 viewOnLongClickListenerC0340t22 = f1540o;
        if (viewOnLongClickListenerC0340t22 != null) {
            viewOnLongClickListenerC0340t22.m1449b();
        }
        f1540o = viewOnLongClickListenerC0340t2;
        if (viewOnLongClickListenerC0340t2 != null) {
            viewOnLongClickListenerC0340t2.m1452f();
        }
    }

    /* renamed from: h */
    public static void m1454h(View view, CharSequence charSequence) {
        ViewOnLongClickListenerC0340t2 viewOnLongClickListenerC0340t2 = f1540o;
        if (viewOnLongClickListenerC0340t2 != null && viewOnLongClickListenerC0340t2.f1542c == view) {
            m1453g(null);
        }
        if (!TextUtils.isEmpty(charSequence)) {
            new ViewOnLongClickListenerC0340t2(view, charSequence);
            return;
        }
        ViewOnLongClickListenerC0340t2 viewOnLongClickListenerC0340t22 = f1541p;
        if (viewOnLongClickListenerC0340t22 != null && viewOnLongClickListenerC0340t22.f1542c == view) {
            viewOnLongClickListenerC0340t22.m1456d();
        }
        view.setOnLongClickListener(null);
        view.setLongClickable(false);
        view.setOnHoverListener(null);
    }

    /* renamed from: j */
    private boolean m1455j(MotionEvent motionEvent) {
        int x5 = (int) motionEvent.getX();
        int y5 = (int) motionEvent.getY();
        if (!this.f1551n && Math.abs(x5 - this.f1547j) <= this.f1544g && Math.abs(y5 - this.f1548k) <= this.f1544g) {
            return false;
        }
        this.f1547j = x5;
        this.f1548k = y5;
        this.f1551n = false;
        return true;
    }

    /* renamed from: d */
    void m1456d() {
        if (f1541p == this) {
            f1541p = null;
            C0344u2 c0344u2 = this.f1549l;
            if (c0344u2 != null) {
                c0344u2.m1469c();
                this.f1549l = null;
                m1450c();
                this.f1542c.removeOnAttachStateChangeListener(this);
            } else {
                Log.e("TooltipCompatHandler", "sActiveHandler.mPopup == null");
            }
        }
        if (f1540o == this) {
            m1453g(null);
        }
        this.f1542c.removeCallbacks(this.f1546i);
    }

    /* renamed from: i */
    void m1457i(boolean z5) {
        long longPressTimeout;
        long j6;
        long j7;
        if (C0664b1.m3594X(this.f1542c)) {
            m1453g(null);
            ViewOnLongClickListenerC0340t2 viewOnLongClickListenerC0340t2 = f1541p;
            if (viewOnLongClickListenerC0340t2 != null) {
                viewOnLongClickListenerC0340t2.m1456d();
            }
            f1541p = this;
            this.f1550m = z5;
            C0344u2 c0344u2 = new C0344u2(this.f1542c.getContext());
            this.f1549l = c0344u2;
            c0344u2.m1471e(this.f1542c, this.f1547j, this.f1548k, this.f1550m, this.f1543f);
            this.f1542c.addOnAttachStateChangeListener(this);
            if (this.f1550m) {
                j7 = 2500;
            } else {
                if ((C0664b1.m3581Q(this.f1542c) & 1) == 1) {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j6 = 3000;
                } else {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j6 = 15000;
                }
                j7 = j6 - longPressTimeout;
            }
            this.f1542c.removeCallbacks(this.f1546i);
            this.f1542c.postDelayed(this.f1546i, j7);
        }
    }

    @Override // android.view.View.OnHoverListener
    public boolean onHover(View view, MotionEvent motionEvent) {
        if (this.f1549l != null && this.f1550m) {
            return false;
        }
        AccessibilityManager accessibilityManager = (AccessibilityManager) this.f1542c.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 7) {
            if (action == 10) {
                m1450c();
                m1456d();
            }
        } else if (this.f1542c.isEnabled() && this.f1549l == null && m1455j(motionEvent)) {
            m1453g(this);
        }
        return false;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        this.f1547j = view.getWidth() / 2;
        this.f1548k = view.getHeight() / 2;
        m1457i(true);
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        m1456d();
    }
}
