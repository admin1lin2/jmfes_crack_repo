package p161y;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.core.view.C0623a;
import androidx.core.view.C0664b1;
import androidx.core.view.accessibility.C0631b;
import androidx.core.view.accessibility.C0634c0;
import androidx.core.view.accessibility.C0636d0;
import androidx.core.view.accessibility.C0638e0;
import java.util.ArrayList;
import java.util.List;
import p071k.C2614h;
import p161y.C3481b;

/* renamed from: y.a */
/* loaded from: classes.dex */
public abstract class AbstractC3480a extends C0623a {

    /* renamed from: n */
    private static final Rect f14482n = new Rect(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);

    /* renamed from: o */
    private static final C3481b.a<C0634c0> f14483o = new a();

    /* renamed from: p */
    private static final C3481b.b<C2614h<C0634c0>, C0634c0> f14484p = new b();

    /* renamed from: h */
    private final AccessibilityManager f14489h;

    /* renamed from: i */
    private final View f14490i;

    /* renamed from: j */
    private c f14491j;

    /* renamed from: d */
    private final Rect f14485d = new Rect();

    /* renamed from: e */
    private final Rect f14486e = new Rect();

    /* renamed from: f */
    private final Rect f14487f = new Rect();

    /* renamed from: g */
    private final int[] f14488g = new int[2];

    /* renamed from: k */
    int f14492k = Integer.MIN_VALUE;

    /* renamed from: l */
    int f14493l = Integer.MIN_VALUE;

    /* renamed from: m */
    private int f14494m = Integer.MIN_VALUE;

    /* renamed from: y.a$a */
    class a implements C3481b.a<C0634c0> {
        a() {
        }

        @Override // p161y.C3481b.a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo17207a(C0634c0 c0634c0, Rect rect) {
            c0634c0.m3469m(rect);
        }
    }

    /* renamed from: y.a$b */
    class b implements C3481b.b<C2614h<C0634c0>, C0634c0> {
        b() {
        }

        @Override // p161y.C3481b.b
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public C0634c0 mo17209a(C2614h<C0634c0> c2614h, int i6) {
            return c2614h.m13902q(i6);
        }

        @Override // p161y.C3481b.b
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public int mo17210b(C2614h<C0634c0> c2614h) {
            return c2614h.m13901p();
        }
    }

    /* renamed from: y.a$c */
    private class c extends C0636d0 {
        c() {
        }

        @Override // androidx.core.view.accessibility.C0636d0
        /* renamed from: b */
        public C0634c0 mo3503b(int i6) {
            return C0634c0.m3410Q(AbstractC3480a.this.m17196J(i6));
        }

        @Override // androidx.core.view.accessibility.C0636d0
        /* renamed from: d */
        public C0634c0 mo3505d(int i6) {
            int i7 = i6 == 2 ? AbstractC3480a.this.f14492k : AbstractC3480a.this.f14493l;
            if (i7 == Integer.MIN_VALUE) {
                return null;
            }
            return mo3503b(i7);
        }

        @Override // androidx.core.view.accessibility.C0636d0
        /* renamed from: f */
        public boolean mo3507f(int i6, int i7, Bundle bundle) {
            return AbstractC3480a.this.m17200R(i6, i7, bundle);
        }
    }

    public AbstractC3480a(View view) {
        if (view == null) {
            throw new IllegalArgumentException("View may not be null");
        }
        this.f14490i = view;
        this.f14489h = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        view.setFocusable(true);
        if (C0664b1.m3553C(view) == 0) {
            C0664b1.m3560F0(view, 1);
        }
    }

    /* renamed from: D */
    private static Rect m17176D(View view, int i6, Rect rect) {
        int width = view.getWidth();
        int height = view.getHeight();
        if (i6 == 17) {
            rect.set(width, 0, width, height);
        } else if (i6 == 33) {
            rect.set(0, height, width, height);
        } else if (i6 == 66) {
            rect.set(-1, 0, -1, height);
        } else {
            if (i6 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            rect.set(0, -1, width, -1);
        }
        return rect;
    }

    /* renamed from: G */
    private boolean m17177G(Rect rect) {
        if (rect == null || rect.isEmpty() || this.f14490i.getWindowVisibility() != 0) {
            return false;
        }
        View view = this.f14490i;
        do {
            Object parent = view.getParent();
            if (!(parent instanceof View)) {
                return parent != null;
            }
            view = (View) parent;
            if (view.getAlpha() <= 0.0f) {
                break;
            }
        } while (view.getVisibility() == 0);
        return false;
    }

    /* renamed from: H */
    private static int m17178H(int i6) {
        if (i6 == 19) {
            return 33;
        }
        if (i6 != 21) {
            return i6 != 22 ? 130 : 66;
        }
        return 17;
    }

    /* renamed from: I */
    private boolean m17179I(int i6, Rect rect) {
        Object m17216d;
        C2614h<C0634c0> m17191y = m17191y();
        int i7 = this.f14493l;
        C0634c0 m13892g = i7 == Integer.MIN_VALUE ? null : m17191y.m13892g(i7);
        if (i6 == 1 || i6 == 2) {
            m17216d = C3481b.m17216d(m17191y, f14484p, f14483o, m13892g, i6, C0664b1.m3557E(this.f14490i) == 1, false);
        } else {
            if (i6 != 17 && i6 != 33 && i6 != 66 && i6 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            Rect rect2 = new Rect();
            int i8 = this.f14493l;
            if (i8 != Integer.MIN_VALUE) {
                m17192z(i8, rect2);
            } else if (rect != null) {
                rect2.set(rect);
            } else {
                m17176D(this.f14490i, i6, rect2);
            }
            m17216d = C3481b.m17215c(m17191y, f14484p, f14483o, m13892g, rect2, i6);
        }
        C0634c0 c0634c0 = (C0634c0) m17216d;
        return m17201V(c0634c0 != null ? m17191y.m13897l(m17191y.m13895j(c0634c0)) : Integer.MIN_VALUE);
    }

    /* renamed from: S */
    private boolean m17180S(int i6, int i7, Bundle bundle) {
        return i7 != 1 ? i7 != 2 ? i7 != 64 ? i7 != 128 ? mo9030L(i6, i7, bundle) : m17184n(i6) : m17182U(i6) : m17203o(i6) : m17201V(i6);
    }

    /* renamed from: T */
    private boolean m17181T(int i6, Bundle bundle) {
        return C0664b1.m3616j0(this.f14490i, i6, bundle);
    }

    /* renamed from: U */
    private boolean m17182U(int i6) {
        int i7;
        if (!this.f14489h.isEnabled() || !this.f14489h.isTouchExplorationEnabled() || (i7 = this.f14492k) == i6) {
            return false;
        }
        if (i7 != Integer.MIN_VALUE) {
            m17184n(i7);
        }
        this.f14492k = i6;
        this.f14490i.invalidate();
        m17202W(i6, 32768);
        return true;
    }

    /* renamed from: X */
    private void m17183X(int i6) {
        int i7 = this.f14494m;
        if (i7 == i6) {
            return;
        }
        this.f14494m = i6;
        m17202W(i6, 128);
        m17202W(i7, 256);
    }

    /* renamed from: n */
    private boolean m17184n(int i6) {
        if (this.f14492k != i6) {
            return false;
        }
        this.f14492k = Integer.MIN_VALUE;
        this.f14490i.invalidate();
        m17202W(i6, 65536);
        return true;
    }

    /* renamed from: p */
    private boolean m17185p() {
        int i6 = this.f14493l;
        return i6 != Integer.MIN_VALUE && mo9030L(i6, 16, null);
    }

    /* renamed from: q */
    private AccessibilityEvent m17186q(int i6, int i7) {
        return i6 != -1 ? m17187r(i6, i7) : m17188s(i7);
    }

    /* renamed from: r */
    private AccessibilityEvent m17187r(int i6, int i7) {
        AccessibilityEvent obtain = AccessibilityEvent.obtain(i7);
        C0634c0 m17196J = m17196J(i6);
        obtain.getText().add(m17196J.m3488x());
        obtain.setContentDescription(m17196J.m3478r());
        obtain.setScrollable(m17196J.m3439K());
        obtain.setPassword(m17196J.m3438J());
        obtain.setEnabled(m17196J.m3431F());
        obtain.setChecked(m17196J.m3427D());
        m17199N(i6, obtain);
        if (obtain.getText().isEmpty() && obtain.getContentDescription() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateEventForVirtualViewId()");
        }
        obtain.setClassName(m17196J.m3475p());
        C0638e0.m3511c(obtain, this.f14490i, i6);
        obtain.setPackageName(this.f14490i.getContext().getPackageName());
        return obtain;
    }

    /* renamed from: s */
    private AccessibilityEvent m17188s(int i6) {
        AccessibilityEvent obtain = AccessibilityEvent.obtain(i6);
        this.f14490i.onInitializeAccessibilityEvent(obtain);
        return obtain;
    }

    /* renamed from: t */
    private C0634c0 m17189t(int i6) {
        C0634c0 m3408O = C0634c0.m3408O();
        m3408O.m3462h0(true);
        m3408O.m3465j0(true);
        m3408O.m3455c0("android.view.View");
        Rect rect = f14482n;
        m3408O.m3447X(rect);
        m3408O.m3448Y(rect);
        m3408O.m3483t0(this.f14490i);
        mo9032P(i6, m3408O);
        if (m3408O.m3488x() == null && m3408O.m3478r() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        }
        m3408O.m3469m(this.f14486e);
        if (this.f14486e.equals(rect)) {
            throw new RuntimeException("Callbacks must set parent bounds in populateNodeForVirtualViewId()");
        }
        int m3466k = m3408O.m3466k();
        if ((m3466k & 64) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        if ((m3466k & 128) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        m3408O.m3479r0(this.f14490i.getContext().getPackageName());
        m3408O.m3426C0(this.f14490i, i6);
        if (this.f14492k == i6) {
            m3408O.m3446V(true);
            m3408O.m3450a(128);
        } else {
            m3408O.m3446V(false);
            m3408O.m3450a(64);
        }
        boolean z5 = this.f14493l == i6;
        if (z5) {
            m3408O.m3450a(2);
        } else if (m3408O.m3433G()) {
            m3408O.m3450a(1);
        }
        m3408O.m3467k0(z5);
        this.f14490i.getLocationOnScreen(this.f14488g);
        m3408O.m3471n(this.f14485d);
        if (this.f14485d.equals(rect)) {
            m3408O.m3469m(this.f14485d);
            if (m3408O.f3348b != -1) {
                C0634c0 m3408O2 = C0634c0.m3408O();
                for (int i7 = m3408O.f3348b; i7 != -1; i7 = m3408O2.f3348b) {
                    m3408O2.m3484u0(this.f14490i, -1);
                    m3408O2.m3447X(f14482n);
                    mo9032P(i7, m3408O2);
                    m3408O2.m3469m(this.f14486e);
                    Rect rect2 = this.f14485d;
                    Rect rect3 = this.f14486e;
                    rect2.offset(rect3.left, rect3.top);
                }
                m3408O2.m3444S();
            }
            this.f14485d.offset(this.f14488g[0] - this.f14490i.getScrollX(), this.f14488g[1] - this.f14490i.getScrollY());
        }
        if (this.f14490i.getLocalVisibleRect(this.f14487f)) {
            this.f14487f.offset(this.f14488g[0] - this.f14490i.getScrollX(), this.f14488g[1] - this.f14490i.getScrollY());
            if (this.f14485d.intersect(this.f14487f)) {
                m3408O.m3448Y(this.f14485d);
                if (m17177G(this.f14485d)) {
                    m3408O.m3434G0(true);
                }
            }
        }
        return m3408O;
    }

    /* renamed from: u */
    private C0634c0 m17190u() {
        C0634c0 m3409P = C0634c0.m3409P(this.f14490i);
        C0664b1.m3612h0(this.f14490i, m3409P);
        ArrayList arrayList = new ArrayList();
        mo9029C(arrayList);
        if (m3409P.m3473o() > 0 && arrayList.size() > 0) {
            throw new RuntimeException("Views cannot have both real and virtual children");
        }
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            m3409P.m3456d(this.f14490i, ((Integer) arrayList.get(i6)).intValue());
        }
        return m3409P;
    }

    /* renamed from: y */
    private C2614h<C0634c0> m17191y() {
        ArrayList arrayList = new ArrayList();
        mo9029C(arrayList);
        C2614h<C0634c0> c2614h = new C2614h<>();
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            c2614h.m13898m(arrayList.get(i6).intValue(), m17189t(arrayList.get(i6).intValue()));
        }
        return c2614h;
    }

    /* renamed from: z */
    private void m17192z(int i6, Rect rect) {
        m17196J(i6).m3469m(rect);
    }

    /* renamed from: A */
    public final int m17193A() {
        return this.f14493l;
    }

    /* renamed from: B */
    protected abstract int mo9028B(float f6, float f7);

    /* renamed from: C */
    protected abstract void mo9029C(List<Integer> list);

    /* renamed from: E */
    public final void m17194E(int i6) {
        m17195F(i6, 0);
    }

    /* renamed from: F */
    public final void m17195F(int i6, int i7) {
        ViewParent parent;
        if (i6 == Integer.MIN_VALUE || !this.f14489h.isEnabled() || (parent = this.f14490i.getParent()) == null) {
            return;
        }
        AccessibilityEvent m17186q = m17186q(i6, 2048);
        C0631b.m3398b(m17186q, i7);
        parent.requestSendAccessibilityEvent(this.f14490i, m17186q);
    }

    /* renamed from: J */
    C0634c0 m17196J(int i6) {
        return i6 == -1 ? m17190u() : m17189t(i6);
    }

    /* renamed from: K */
    public final void m17197K(boolean z5, int i6, Rect rect) {
        int i7 = this.f14493l;
        if (i7 != Integer.MIN_VALUE) {
            m17203o(i7);
        }
        if (z5) {
            m17179I(i6, rect);
        }
    }

    /* renamed from: L */
    protected abstract boolean mo9030L(int i6, int i7, Bundle bundle);

    /* renamed from: M */
    protected void m17198M(AccessibilityEvent accessibilityEvent) {
    }

    /* renamed from: N */
    protected void m17199N(int i6, AccessibilityEvent accessibilityEvent) {
    }

    /* renamed from: O */
    protected void mo9031O(C0634c0 c0634c0) {
    }

    /* renamed from: P */
    protected abstract void mo9032P(int i6, C0634c0 c0634c0);

    /* renamed from: Q */
    protected void mo9033Q(int i6, boolean z5) {
    }

    /* renamed from: R */
    boolean m17200R(int i6, int i7, Bundle bundle) {
        return i6 != -1 ? m17180S(i6, i7, bundle) : m17181T(i7, bundle);
    }

    /* renamed from: V */
    public final boolean m17201V(int i6) {
        int i7;
        if ((!this.f14490i.isFocused() && !this.f14490i.requestFocus()) || (i7 = this.f14493l) == i6) {
            return false;
        }
        if (i7 != Integer.MIN_VALUE) {
            m17203o(i7);
        }
        if (i6 == Integer.MIN_VALUE) {
            return false;
        }
        this.f14493l = i6;
        mo9033Q(i6, true);
        m17202W(i6, 8);
        return true;
    }

    /* renamed from: W */
    public final boolean m17202W(int i6, int i7) {
        ViewParent parent;
        if (i6 == Integer.MIN_VALUE || !this.f14489h.isEnabled() || (parent = this.f14490i.getParent()) == null) {
            return false;
        }
        return parent.requestSendAccessibilityEvent(this.f14490i, m17186q(i6, i7));
    }

    @Override // androidx.core.view.C0623a
    /* renamed from: b */
    public C0636d0 mo3368b(View view) {
        if (this.f14491j == null) {
            this.f14491j = new c();
        }
        return this.f14491j;
    }

    @Override // androidx.core.view.C0623a
    /* renamed from: f */
    public void mo3370f(View view, AccessibilityEvent accessibilityEvent) {
        super.mo3370f(view, accessibilityEvent);
        m17198M(accessibilityEvent);
    }

    @Override // androidx.core.view.C0623a
    /* renamed from: g */
    public void mo3371g(View view, C0634c0 c0634c0) {
        super.mo3371g(view, c0634c0);
        mo9031O(c0634c0);
    }

    /* renamed from: o */
    public final boolean m17203o(int i6) {
        if (this.f14493l != i6) {
            return false;
        }
        this.f14493l = Integer.MIN_VALUE;
        mo9033Q(i6, false);
        m17202W(i6, 8);
        return true;
    }

    /* renamed from: v */
    public final boolean m17204v(MotionEvent motionEvent) {
        if (!this.f14489h.isEnabled() || !this.f14489h.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 7 || action == 9) {
            int mo9028B = mo9028B(motionEvent.getX(), motionEvent.getY());
            m17183X(mo9028B);
            return mo9028B != Integer.MIN_VALUE;
        }
        if (action != 10 || this.f14494m == Integer.MIN_VALUE) {
            return false;
        }
        m17183X(Integer.MIN_VALUE);
        return true;
    }

    /* renamed from: w */
    public final boolean m17205w(KeyEvent keyEvent) {
        int i6 = 0;
        if (keyEvent.getAction() == 1) {
            return false;
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyCode == 61) {
            if (keyEvent.hasNoModifiers()) {
                return m17179I(2, null);
            }
            if (keyEvent.hasModifiers(1)) {
                return m17179I(1, null);
            }
            return false;
        }
        if (keyCode != 66) {
            switch (keyCode) {
                case 19:
                case 20:
                case 21:
                case 22:
                    if (!keyEvent.hasNoModifiers()) {
                        return false;
                    }
                    int m17178H = m17178H(keyCode);
                    int repeatCount = keyEvent.getRepeatCount() + 1;
                    boolean z5 = false;
                    while (i6 < repeatCount && m17179I(m17178H, null)) {
                        i6++;
                        z5 = true;
                    }
                    return z5;
                case 23:
                    break;
                default:
                    return false;
            }
        }
        if (!keyEvent.hasNoModifiers() || keyEvent.getRepeatCount() != 0) {
            return false;
        }
        m17185p();
        return true;
    }

    /* renamed from: x */
    public final int m17206x() {
        return this.f14492k;
    }
}
