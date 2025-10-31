package kotlinx.coroutines;

import kotlinx.coroutines.internal.C2809a;

/* renamed from: kotlinx.coroutines.s0 */
/* loaded from: classes.dex */
public abstract class AbstractC2869s0 extends CoroutineDispatcher {

    /* renamed from: f */
    private long f12692f;

    /* renamed from: g */
    private boolean f12693g;

    /* renamed from: h */
    private C2809a<AbstractC2848l0<?>> f12694h;

    /* renamed from: H */
    private final long m14857H(boolean z5) {
        return z5 ? 4294967296L : 1L;
    }

    /* renamed from: L */
    public static /* synthetic */ void m14858L(AbstractC2869s0 abstractC2869s0, boolean z5, int i6, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incrementUseCount");
        }
        if ((i6 & 1) != 0) {
            z5 = false;
        }
        abstractC2869s0.m14862K(z5);
    }

    /* renamed from: G */
    public final void m14859G(boolean z5) {
        long m14857H = this.f12692f - m14857H(z5);
        this.f12692f = m14857H;
        if (m14857H <= 0 && this.f12693g) {
            shutdown();
        }
    }

    /* renamed from: I */
    public final void m14860I(AbstractC2848l0<?> abstractC2848l0) {
        C2809a<AbstractC2848l0<?>> c2809a = this.f12694h;
        if (c2809a == null) {
            c2809a = new C2809a<>();
            this.f12694h = c2809a;
        }
        c2809a.m14619a(abstractC2848l0);
    }

    /* renamed from: J */
    protected long mo14861J() {
        C2809a<AbstractC2848l0<?>> c2809a = this.f12694h;
        return (c2809a == null || c2809a.m14620c()) ? Long.MAX_VALUE : 0L;
    }

    /* renamed from: K */
    public final void m14862K(boolean z5) {
        this.f12692f += m14857H(z5);
        if (z5) {
            return;
        }
        this.f12693g = true;
    }

    /* renamed from: M */
    public final boolean m14863M() {
        return this.f12692f >= m14857H(true);
    }

    /* renamed from: N */
    public final boolean m14864N() {
        C2809a<AbstractC2848l0<?>> c2809a = this.f12694h;
        if (c2809a == null) {
            return true;
        }
        return c2809a.m14620c();
    }

    /* renamed from: O */
    public final boolean m14865O() {
        AbstractC2848l0<?> m14621d;
        C2809a<AbstractC2848l0<?>> c2809a = this.f12694h;
        if (c2809a == null || (m14621d = c2809a.m14621d()) == null) {
            return false;
        }
        m14621d.run();
        return true;
    }

    public void shutdown() {
    }
}
