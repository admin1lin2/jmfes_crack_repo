package androidx.activity;

import android.annotation.SuppressLint;
import androidx.lifecycle.InterfaceC0990l;
import androidx.lifecycle.InterfaceC0992n;
import androidx.lifecycle.Lifecycle;
import java.util.ArrayDeque;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class OnBackPressedDispatcher {

    /* renamed from: a */
    private final Runnable f203a;

    /* renamed from: b */
    final ArrayDeque<AbstractC0088g> f204b = new ArrayDeque<>();

    private class LifecycleOnBackPressedCancellable implements InterfaceC0990l, InterfaceC0082a {

        /* renamed from: c */
        private final Lifecycle f205c;

        /* renamed from: f */
        private final AbstractC0088g f206f;

        /* renamed from: g */
        private InterfaceC0082a f207g;

        LifecycleOnBackPressedCancellable(Lifecycle lifecycle, AbstractC0088g abstractC0088g) {
            this.f205c = lifecycle;
            this.f206f = abstractC0088g;
            lifecycle.mo5221a(this);
        }

        @Override // androidx.activity.InterfaceC0082a
        public void cancel() {
            this.f205c.mo5223c(this);
            this.f206f.m232e(this);
            InterfaceC0082a interfaceC0082a = this.f207g;
            if (interfaceC0082a != null) {
                interfaceC0082a.cancel();
                this.f207g = null;
            }
        }

        @Override // androidx.lifecycle.InterfaceC0990l
        /* renamed from: d */
        public void mo217d(InterfaceC0992n interfaceC0992n, Lifecycle.Event event) {
            if (event == Lifecycle.Event.ON_START) {
                this.f207g = OnBackPressedDispatcher.this.m221b(this.f206f);
                return;
            }
            if (event != Lifecycle.Event.ON_STOP) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    cancel();
                }
            } else {
                InterfaceC0082a interfaceC0082a = this.f207g;
                if (interfaceC0082a != null) {
                    interfaceC0082a.cancel();
                }
            }
        }
    }

    /* renamed from: androidx.activity.OnBackPressedDispatcher$a */
    private class C0081a implements InterfaceC0082a {

        /* renamed from: c */
        private final AbstractC0088g f209c;

        C0081a(AbstractC0088g abstractC0088g) {
            this.f209c = abstractC0088g;
        }

        @Override // androidx.activity.InterfaceC0082a
        public void cancel() {
            OnBackPressedDispatcher.this.f204b.remove(this.f209c);
            this.f209c.m232e(this);
        }
    }

    public OnBackPressedDispatcher(Runnable runnable) {
        this.f203a = runnable;
    }

    @SuppressLint({"LambdaLast"})
    /* renamed from: a */
    public void m220a(InterfaceC0992n interfaceC0992n, AbstractC0088g abstractC0088g) {
        Lifecycle mo200a = interfaceC0992n.mo200a();
        if (mo200a.mo5222b() == Lifecycle.State.DESTROYED) {
            return;
        }
        abstractC0088g.m228a(new LifecycleOnBackPressedCancellable(mo200a, abstractC0088g));
    }

    /* renamed from: b */
    InterfaceC0082a m221b(AbstractC0088g abstractC0088g) {
        this.f204b.add(abstractC0088g);
        C0081a c0081a = new C0081a(abstractC0088g);
        abstractC0088g.m228a(c0081a);
        return c0081a;
    }

    /* renamed from: c */
    public void m222c() {
        Iterator<AbstractC0088g> descendingIterator = this.f204b.descendingIterator();
        while (descendingIterator.hasNext()) {
            AbstractC0088g next = descendingIterator.next();
            if (next.m230c()) {
                next.mo229b();
                return;
            }
        }
        Runnable runnable = this.f203a;
        if (runnable != null) {
            runnable.run();
        }
    }
}
