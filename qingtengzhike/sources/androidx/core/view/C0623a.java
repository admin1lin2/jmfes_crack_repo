package androidx.core.view;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import androidx.core.view.accessibility.C0634c0;
import androidx.core.view.accessibility.C0636d0;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.List;
import p125s.C3310b;

/* renamed from: androidx.core.view.a */
/* loaded from: classes.dex */
public class C0623a {

    /* renamed from: c */
    private static final View.AccessibilityDelegate f3338c = new View.AccessibilityDelegate();

    /* renamed from: a */
    private final View.AccessibilityDelegate f3339a;

    /* renamed from: b */
    private final View.AccessibilityDelegate f3340b;

    /* renamed from: androidx.core.view.a$a */
    static final class a extends View.AccessibilityDelegate {

        /* renamed from: a */
        final C0623a f3341a;

        a(C0623a c0623a) {
            this.f3341a = c0623a;
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            return this.f3341a.mo3367a(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public AccessibilityNodeProvider getAccessibilityNodeProvider(View view) {
            C0636d0 mo3368b = this.f3341a.mo3368b(view);
            if (mo3368b != null) {
                return (AccessibilityNodeProvider) mo3368b.m3506e();
            }
            return null;
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            this.f3341a.mo3370f(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            C0634c0 m3407I0 = C0634c0.m3407I0(accessibilityNodeInfo);
            m3407I0.m3489x0(C0664b1.m3600b0(view));
            m3407I0.m3468l0(C0664b1.m3593W(view));
            m3407I0.m3481s0(C0664b1.m3631r(view));
            m3407I0.m3428D0(C0664b1.m3573M(view));
            this.f3341a.mo3371g(view, m3407I0);
            m3407I0.m3459f(accessibilityNodeInfo.getText(), view);
            List<C0634c0.a> m3364c = C0623a.m3364c(view);
            for (int i6 = 0; i6 < m3364c.size(); i6++) {
                m3407I0.m3452b(m3364c.get(i6));
            }
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            this.f3341a.mo3372h(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            return this.f3341a.mo3373i(viewGroup, view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean performAccessibilityAction(View view, int i6, Bundle bundle) {
            return this.f3341a.mo3374j(view, i6, bundle);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void sendAccessibilityEvent(View view, int i6) {
            this.f3341a.mo3375l(view, i6);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void sendAccessibilityEventUnchecked(View view, AccessibilityEvent accessibilityEvent) {
            this.f3341a.mo3376m(view, accessibilityEvent);
        }
    }

    /* renamed from: androidx.core.view.a$b */
    static class b {
        /* renamed from: a */
        static AccessibilityNodeProvider m3377a(View.AccessibilityDelegate accessibilityDelegate, View view) {
            return accessibilityDelegate.getAccessibilityNodeProvider(view);
        }

        /* renamed from: b */
        static boolean m3378b(View.AccessibilityDelegate accessibilityDelegate, View view, int i6, Bundle bundle) {
            return accessibilityDelegate.performAccessibilityAction(view, i6, bundle);
        }
    }

    public C0623a() {
        this(f3338c);
    }

    public C0623a(View.AccessibilityDelegate accessibilityDelegate) {
        this.f3339a = accessibilityDelegate;
        this.f3340b = new a(this);
    }

    /* renamed from: c */
    static List<C0634c0.a> m3364c(View view) {
        List<C0634c0.a> list = (List) view.getTag(C3310b.tag_accessibility_actions);
        return list == null ? Collections.emptyList() : list;
    }

    /* renamed from: e */
    private boolean m3365e(ClickableSpan clickableSpan, View view) {
        if (clickableSpan != null) {
            ClickableSpan[] m3418q = C0634c0.m3418q(view.createAccessibilityNodeInfo().getText());
            for (int i6 = 0; m3418q != null && i6 < m3418q.length; i6++) {
                if (clickableSpan.equals(m3418q[i6])) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: k */
    private boolean m3366k(int i6, View view) {
        WeakReference weakReference;
        SparseArray sparseArray = (SparseArray) view.getTag(C3310b.tag_accessibility_clickable_spans);
        if (sparseArray == null || (weakReference = (WeakReference) sparseArray.get(i6)) == null) {
            return false;
        }
        ClickableSpan clickableSpan = (ClickableSpan) weakReference.get();
        if (!m3365e(clickableSpan, view)) {
            return false;
        }
        clickableSpan.onClick(view);
        return true;
    }

    /* renamed from: a */
    public boolean mo3367a(View view, AccessibilityEvent accessibilityEvent) {
        return this.f3339a.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    /* renamed from: b */
    public C0636d0 mo3368b(View view) {
        AccessibilityNodeProvider m3377a = b.m3377a(this.f3339a, view);
        if (m3377a != null) {
            return new C0636d0(m3377a);
        }
        return null;
    }

    /* renamed from: d */
    View.AccessibilityDelegate m3369d() {
        return this.f3340b;
    }

    /* renamed from: f */
    public void mo3370f(View view, AccessibilityEvent accessibilityEvent) {
        this.f3339a.onInitializeAccessibilityEvent(view, accessibilityEvent);
    }

    /* renamed from: g */
    public void mo3371g(View view, C0634c0 c0634c0) {
        this.f3339a.onInitializeAccessibilityNodeInfo(view, c0634c0.m3436H0());
    }

    /* renamed from: h */
    public void mo3372h(View view, AccessibilityEvent accessibilityEvent) {
        this.f3339a.onPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    /* renamed from: i */
    public boolean mo3373i(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        return this.f3339a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    /* renamed from: j */
    public boolean mo3374j(View view, int i6, Bundle bundle) {
        List<C0634c0.a> m3364c = m3364c(view);
        boolean z5 = false;
        int i7 = 0;
        while (true) {
            if (i7 >= m3364c.size()) {
                break;
            }
            C0634c0.a aVar = m3364c.get(i7);
            if (aVar.m3494b() == i6) {
                z5 = aVar.m3496d(view, bundle);
                break;
            }
            i7++;
        }
        if (!z5) {
            z5 = b.m3378b(this.f3339a, view, i6, bundle);
        }
        return (z5 || i6 != C3310b.accessibility_action_clickable_span || bundle == null) ? z5 : m3366k(bundle.getInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", -1), view);
    }

    /* renamed from: l */
    public void mo3375l(View view, int i6) {
        this.f3339a.sendAccessibilityEvent(view, i6);
    }

    /* renamed from: m */
    public void mo3376m(View view, AccessibilityEvent accessibilityEvent) {
        this.f3339a.sendAccessibilityEventUnchecked(view, accessibilityEvent);
    }
}
