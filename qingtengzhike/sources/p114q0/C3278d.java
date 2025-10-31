package p114q0;

import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.savedstate.Recreator;
import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;

/* renamed from: q0.d */
/* loaded from: classes.dex */
public final class C3278d {

    /* renamed from: d */
    public static final a f14100d = new a(null);

    /* renamed from: a */
    private final InterfaceC3279e f14101a;

    /* renamed from: b */
    private final C3277c f14102b;

    /* renamed from: c */
    private boolean f14103c;

    /* renamed from: q0.d$a */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(C2704f c2704f) {
            this();
        }

        /* renamed from: a */
        public final C3278d m16565a(InterfaceC3279e owner) {
            C2706h.m14205f(owner, "owner");
            return new C3278d(owner, null);
        }
    }

    private C3278d(InterfaceC3279e interfaceC3279e) {
        this.f14101a = interfaceC3279e;
        this.f14102b = new C3277c();
    }

    public /* synthetic */ C3278d(InterfaceC3279e interfaceC3279e, C2704f c2704f) {
        this(interfaceC3279e);
    }

    /* renamed from: a */
    public static final C3278d m16560a(InterfaceC3279e interfaceC3279e) {
        return f14100d.m16565a(interfaceC3279e);
    }

    /* renamed from: b */
    public final C3277c m16561b() {
        return this.f14102b;
    }

    /* renamed from: c */
    public final void m16562c() {
        Lifecycle mo200a = this.f14101a.mo200a();
        C2706h.m14204e(mo200a, "owner.lifecycle");
        if (!(mo200a.mo5222b() == Lifecycle.State.INITIALIZED)) {
            throw new IllegalStateException("Restarter must be created only during owner's initialization stage".toString());
        }
        mo200a.mo5221a(new Recreator(this.f14101a));
        this.f14102b.m16555e(mo200a);
        this.f14103c = true;
    }

    /* renamed from: d */
    public final void m16563d(Bundle bundle) {
        if (!this.f14103c) {
            m16562c();
        }
        Lifecycle mo200a = this.f14101a.mo200a();
        C2706h.m14204e(mo200a, "owner.lifecycle");
        if (!mo200a.mo5222b().isAtLeast(Lifecycle.State.STARTED)) {
            this.f14102b.m16556f(bundle);
            return;
        }
        throw new IllegalStateException(("performRestore cannot be called when owner is " + mo200a.mo5222b()).toString());
    }

    /* renamed from: e */
    public final void m16564e(Bundle outBundle) {
        C2706h.m14205f(outBundle, "outBundle");
        this.f14102b.m16557g(outBundle);
    }
}
