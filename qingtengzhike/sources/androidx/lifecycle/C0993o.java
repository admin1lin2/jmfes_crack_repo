package androidx.lifecycle;

import android.annotation.SuppressLint;
import androidx.lifecycle.Lifecycle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import p050h.C2484a;
import p057i.C2518a;
import p057i.C2519b;

/* renamed from: androidx.lifecycle.o */
/* loaded from: classes.dex */
public class C0993o extends Lifecycle {

    /* renamed from: b */
    private C2518a<InterfaceC0991m, a> f4358b;

    /* renamed from: c */
    private Lifecycle.State f4359c;

    /* renamed from: d */
    private final WeakReference<InterfaceC0992n> f4360d;

    /* renamed from: e */
    private int f4361e;

    /* renamed from: f */
    private boolean f4362f;

    /* renamed from: g */
    private boolean f4363g;

    /* renamed from: h */
    private ArrayList<Lifecycle.State> f4364h;

    /* renamed from: i */
    private final boolean f4365i;

    /* renamed from: androidx.lifecycle.o$a */
    static class a {

        /* renamed from: a */
        Lifecycle.State f4366a;

        /* renamed from: b */
        InterfaceC0990l f4367b;

        a(InterfaceC0991m interfaceC0991m, Lifecycle.State state) {
            this.f4367b = C0995q.m5328f(interfaceC0991m);
            this.f4366a = state;
        }

        /* renamed from: a */
        void m5322a(InterfaceC0992n interfaceC0992n, Lifecycle.Event event) {
            Lifecycle.State targetState = event.getTargetState();
            this.f4366a = C0993o.m5314k(this.f4366a, targetState);
            this.f4367b.mo217d(interfaceC0992n, event);
            this.f4366a = targetState;
        }
    }

    public C0993o(InterfaceC0992n interfaceC0992n) {
        this(interfaceC0992n, true);
    }

    private C0993o(InterfaceC0992n interfaceC0992n, boolean z5) {
        this.f4358b = new C2518a<>();
        this.f4361e = 0;
        this.f4362f = false;
        this.f4363g = false;
        this.f4364h = new ArrayList<>();
        this.f4360d = new WeakReference<>(interfaceC0992n);
        this.f4359c = Lifecycle.State.INITIALIZED;
        this.f4365i = z5;
    }

    /* renamed from: d */
    private void m5309d(InterfaceC0992n interfaceC0992n) {
        Iterator<Map.Entry<InterfaceC0991m, a>> descendingIterator = this.f4358b.descendingIterator();
        while (descendingIterator.hasNext() && !this.f4363g) {
            Map.Entry<InterfaceC0991m, a> next = descendingIterator.next();
            a value = next.getValue();
            while (value.f4366a.compareTo(this.f4359c) > 0 && !this.f4363g && this.f4358b.contains(next.getKey())) {
                Lifecycle.Event downFrom = Lifecycle.Event.downFrom(value.f4366a);
                if (downFrom == null) {
                    throw new IllegalStateException("no event down from " + value.f4366a);
                }
                m5317n(downFrom.getTargetState());
                value.m5322a(interfaceC0992n, downFrom);
                m5316m();
            }
        }
    }

    /* renamed from: e */
    private Lifecycle.State m5310e(InterfaceC0991m interfaceC0991m) {
        Map.Entry<InterfaceC0991m, a> m13403h = this.f4358b.m13403h(interfaceC0991m);
        Lifecycle.State state = null;
        Lifecycle.State state2 = m13403h != null ? m13403h.getValue().f4366a : null;
        if (!this.f4364h.isEmpty()) {
            state = this.f4364h.get(r0.size() - 1);
        }
        return m5314k(m5314k(this.f4359c, state2), state);
    }

    @SuppressLint({"RestrictedApi"})
    /* renamed from: f */
    private void m5311f(String str) {
        if (!this.f4365i || C2484a.m13345d().mo13347b()) {
            return;
        }
        throw new IllegalStateException("Method " + str + " must be called on the main thread");
    }

    /* renamed from: g */
    private void m5312g(InterfaceC0992n interfaceC0992n) {
        C2519b<InterfaceC0991m, a>.d m13405c = this.f4358b.m13405c();
        while (m13405c.hasNext() && !this.f4363g) {
            Map.Entry next = m13405c.next();
            a aVar = (a) next.getValue();
            while (aVar.f4366a.compareTo(this.f4359c) < 0 && !this.f4363g && this.f4358b.contains((InterfaceC0991m) next.getKey())) {
                m5317n(aVar.f4366a);
                Lifecycle.Event upFrom = Lifecycle.Event.upFrom(aVar.f4366a);
                if (upFrom == null) {
                    throw new IllegalStateException("no event up from " + aVar.f4366a);
                }
                aVar.m5322a(interfaceC0992n, upFrom);
                m5316m();
            }
        }
    }

    /* renamed from: i */
    private boolean m5313i() {
        if (this.f4358b.size() == 0) {
            return true;
        }
        Lifecycle.State state = this.f4358b.m13404a().getValue().f4366a;
        Lifecycle.State state2 = this.f4358b.m13406d().getValue().f4366a;
        return state == state2 && this.f4359c == state2;
    }

    /* renamed from: k */
    static Lifecycle.State m5314k(Lifecycle.State state, Lifecycle.State state2) {
        return (state2 == null || state2.compareTo(state) >= 0) ? state : state2;
    }

    /* renamed from: l */
    private void m5315l(Lifecycle.State state) {
        Lifecycle.State state2 = this.f4359c;
        if (state2 == state) {
            return;
        }
        if (state2 == Lifecycle.State.INITIALIZED && state == Lifecycle.State.DESTROYED) {
            throw new IllegalStateException("no event down from " + this.f4359c);
        }
        this.f4359c = state;
        if (this.f4362f || this.f4361e != 0) {
            this.f4363g = true;
            return;
        }
        this.f4362f = true;
        m5318p();
        this.f4362f = false;
        if (this.f4359c == Lifecycle.State.DESTROYED) {
            this.f4358b = new C2518a<>();
        }
    }

    /* renamed from: m */
    private void m5316m() {
        this.f4364h.remove(r0.size() - 1);
    }

    /* renamed from: n */
    private void m5317n(Lifecycle.State state) {
        this.f4364h.add(state);
    }

    /* renamed from: p */
    private void m5318p() {
        InterfaceC0992n interfaceC0992n = this.f4360d.get();
        if (interfaceC0992n == null) {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is alreadygarbage collected. It is too late to change lifecycle state.");
        }
        while (true) {
            boolean m5313i = m5313i();
            this.f4363g = false;
            if (m5313i) {
                return;
            }
            if (this.f4359c.compareTo(this.f4358b.m13404a().getValue().f4366a) < 0) {
                m5309d(interfaceC0992n);
            }
            Map.Entry<InterfaceC0991m, a> m13406d = this.f4358b.m13406d();
            if (!this.f4363g && m13406d != null && this.f4359c.compareTo(m13406d.getValue().f4366a) > 0) {
                m5312g(interfaceC0992n);
            }
        }
    }

    @Override // androidx.lifecycle.Lifecycle
    /* renamed from: a */
    public void mo5221a(InterfaceC0991m interfaceC0991m) {
        InterfaceC0992n interfaceC0992n;
        m5311f("addObserver");
        Lifecycle.State state = this.f4359c;
        Lifecycle.State state2 = Lifecycle.State.DESTROYED;
        if (state != state2) {
            state2 = Lifecycle.State.INITIALIZED;
        }
        a aVar = new a(interfaceC0991m, state2);
        if (this.f4358b.mo13401f(interfaceC0991m, aVar) == null && (interfaceC0992n = this.f4360d.get()) != null) {
            boolean z5 = this.f4361e != 0 || this.f4362f;
            Lifecycle.State m5310e = m5310e(interfaceC0991m);
            this.f4361e++;
            while (aVar.f4366a.compareTo(m5310e) < 0 && this.f4358b.contains(interfaceC0991m)) {
                m5317n(aVar.f4366a);
                Lifecycle.Event upFrom = Lifecycle.Event.upFrom(aVar.f4366a);
                if (upFrom == null) {
                    throw new IllegalStateException("no event up from " + aVar.f4366a);
                }
                aVar.m5322a(interfaceC0992n, upFrom);
                m5316m();
                m5310e = m5310e(interfaceC0991m);
            }
            if (!z5) {
                m5318p();
            }
            this.f4361e--;
        }
    }

    @Override // androidx.lifecycle.Lifecycle
    /* renamed from: b */
    public Lifecycle.State mo5222b() {
        return this.f4359c;
    }

    @Override // androidx.lifecycle.Lifecycle
    /* renamed from: c */
    public void mo5223c(InterfaceC0991m interfaceC0991m) {
        m5311f("removeObserver");
        this.f4358b.mo13402g(interfaceC0991m);
    }

    /* renamed from: h */
    public void m5319h(Lifecycle.Event event) {
        m5311f("handleLifecycleEvent");
        m5315l(event.getTargetState());
    }

    @Deprecated
    /* renamed from: j */
    public void m5320j(Lifecycle.State state) {
        m5311f("markState");
        m5321o(state);
    }

    /* renamed from: o */
    public void m5321o(Lifecycle.State state) {
        m5311f("setCurrentState");
        m5315l(state);
    }
}
