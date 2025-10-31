package kotlinx.coroutines;

import kotlin.jvm.internal.C2706h;

/* renamed from: kotlinx.coroutines.l1 */
/* loaded from: classes.dex */
public abstract class AbstractC2849l1 extends AbstractC2903y implements InterfaceC2860p0, InterfaceC2761b1 {

    /* renamed from: h */
    public C2852m1 f12657h;

    @Override // kotlinx.coroutines.InterfaceC2860p0
    /* renamed from: a */
    public void mo14521a() {
        m14747x().m14821h0(this);
    }

    @Override // kotlinx.coroutines.InterfaceC2761b1
    /* renamed from: f */
    public C2864q1 mo14468f() {
        return null;
    }

    @Override // kotlinx.coroutines.InterfaceC2761b1
    public boolean isActive() {
        return true;
    }

    @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode
    public String toString() {
        return C2799g0.m14565a(this) + '@' + C2799g0.m14566b(this) + "[job@" + C2799g0.m14566b(m14747x()) + ']';
    }

    /* renamed from: x */
    public final C2852m1 m14747x() {
        C2852m1 c2852m1 = this.f12657h;
        if (c2852m1 != null) {
            return c2852m1;
        }
        C2706h.m14217r("job");
        return null;
    }

    /* renamed from: y */
    public final void m14748y(C2852m1 c2852m1) {
        this.f12657h = c2852m1;
    }
}
