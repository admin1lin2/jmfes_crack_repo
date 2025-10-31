package androidx.recyclerview.widget;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.C0623a;
import androidx.core.view.C0664b1;
import androidx.core.view.accessibility.C0634c0;
import androidx.core.view.accessibility.C0636d0;
import java.util.Map;
import java.util.WeakHashMap;

/* renamed from: androidx.recyclerview.widget.k */
/* loaded from: classes.dex */
public class C1126k extends C0623a {

    /* renamed from: d */
    final RecyclerView f5177d;

    /* renamed from: e */
    private final a f5178e;

    /* renamed from: androidx.recyclerview.widget.k$a */
    public static class a extends C0623a {

        /* renamed from: d */
        final C1126k f5179d;

        /* renamed from: e */
        private Map<View, C0623a> f5180e = new WeakHashMap();

        public a(C1126k c1126k) {
            this.f5179d = c1126k;
        }

        @Override // androidx.core.view.C0623a
        /* renamed from: a */
        public boolean mo3367a(View view, AccessibilityEvent accessibilityEvent) {
            C0623a c0623a = this.f5180e.get(view);
            return c0623a != null ? c0623a.mo3367a(view, accessibilityEvent) : super.mo3367a(view, accessibilityEvent);
        }

        @Override // androidx.core.view.C0623a
        /* renamed from: b */
        public C0636d0 mo3368b(View view) {
            C0623a c0623a = this.f5180e.get(view);
            return c0623a != null ? c0623a.mo3368b(view) : super.mo3368b(view);
        }

        @Override // androidx.core.view.C0623a
        /* renamed from: f */
        public void mo3370f(View view, AccessibilityEvent accessibilityEvent) {
            C0623a c0623a = this.f5180e.get(view);
            if (c0623a != null) {
                c0623a.mo3370f(view, accessibilityEvent);
            } else {
                super.mo3370f(view, accessibilityEvent);
            }
        }

        @Override // androidx.core.view.C0623a
        /* renamed from: g */
        public void mo3371g(View view, C0634c0 c0634c0) {
            if (!this.f5179d.m6625o() && this.f5179d.f5177d.getLayoutManager() != null) {
                this.f5179d.f5177d.getLayoutManager().m6201O0(view, c0634c0);
                C0623a c0623a = this.f5180e.get(view);
                if (c0623a != null) {
                    c0623a.mo3371g(view, c0634c0);
                    return;
                }
            }
            super.mo3371g(view, c0634c0);
        }

        @Override // androidx.core.view.C0623a
        /* renamed from: h */
        public void mo3372h(View view, AccessibilityEvent accessibilityEvent) {
            C0623a c0623a = this.f5180e.get(view);
            if (c0623a != null) {
                c0623a.mo3372h(view, accessibilityEvent);
            } else {
                super.mo3372h(view, accessibilityEvent);
            }
        }

        @Override // androidx.core.view.C0623a
        /* renamed from: i */
        public boolean mo3373i(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            C0623a c0623a = this.f5180e.get(viewGroup);
            return c0623a != null ? c0623a.mo3373i(viewGroup, view, accessibilityEvent) : super.mo3373i(viewGroup, view, accessibilityEvent);
        }

        @Override // androidx.core.view.C0623a
        /* renamed from: j */
        public boolean mo3374j(View view, int i6, Bundle bundle) {
            if (this.f5179d.m6625o() || this.f5179d.f5177d.getLayoutManager() == null) {
                return super.mo3374j(view, i6, bundle);
            }
            C0623a c0623a = this.f5180e.get(view);
            if (c0623a != null) {
                if (c0623a.mo3374j(view, i6, bundle)) {
                    return true;
                }
            } else if (super.mo3374j(view, i6, bundle)) {
                return true;
            }
            return this.f5179d.f5177d.getLayoutManager().m6236i1(view, i6, bundle);
        }

        @Override // androidx.core.view.C0623a
        /* renamed from: l */
        public void mo3375l(View view, int i6) {
            C0623a c0623a = this.f5180e.get(view);
            if (c0623a != null) {
                c0623a.mo3375l(view, i6);
            } else {
                super.mo3375l(view, i6);
            }
        }

        @Override // androidx.core.view.C0623a
        /* renamed from: m */
        public void mo3376m(View view, AccessibilityEvent accessibilityEvent) {
            C0623a c0623a = this.f5180e.get(view);
            if (c0623a != null) {
                c0623a.mo3376m(view, accessibilityEvent);
            } else {
                super.mo3376m(view, accessibilityEvent);
            }
        }

        /* renamed from: n */
        C0623a m6626n(View view) {
            return this.f5180e.remove(view);
        }

        /* renamed from: o */
        void m6627o(View view) {
            C0623a m3623n = C0664b1.m3623n(view);
            if (m3623n == null || m3623n == this) {
                return;
            }
            this.f5180e.put(view, m3623n);
        }
    }

    public C1126k(RecyclerView recyclerView) {
        this.f5177d = recyclerView;
        C0623a m6624n = m6624n();
        this.f5178e = (m6624n == null || !(m6624n instanceof a)) ? new a(this) : (a) m6624n;
    }

    @Override // androidx.core.view.C0623a
    /* renamed from: f */
    public void mo3370f(View view, AccessibilityEvent accessibilityEvent) {
        super.mo3370f(view, accessibilityEvent);
        if (!(view instanceof RecyclerView) || m6625o()) {
            return;
        }
        RecyclerView recyclerView = (RecyclerView) view;
        if (recyclerView.getLayoutManager() != null) {
            recyclerView.getLayoutManager().mo5837K0(accessibilityEvent);
        }
    }

    @Override // androidx.core.view.C0623a
    /* renamed from: g */
    public void mo3371g(View view, C0634c0 c0634c0) {
        super.mo3371g(view, c0634c0);
        if (m6625o() || this.f5177d.getLayoutManager() == null) {
            return;
        }
        this.f5177d.getLayoutManager().m6198M0(c0634c0);
    }

    @Override // androidx.core.view.C0623a
    /* renamed from: j */
    public boolean mo3374j(View view, int i6, Bundle bundle) {
        if (super.mo3374j(view, i6, bundle)) {
            return true;
        }
        if (m6625o() || this.f5177d.getLayoutManager() == null) {
            return false;
        }
        return this.f5177d.getLayoutManager().m6231g1(i6, bundle);
    }

    /* renamed from: n */
    public C0623a m6624n() {
        return this.f5178e;
    }

    /* renamed from: o */
    boolean m6625o() {
        return this.f5177d.m5984m0();
    }
}
