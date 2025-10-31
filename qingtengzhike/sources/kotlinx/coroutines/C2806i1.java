package kotlinx.coroutines;

/* renamed from: kotlinx.coroutines.i1 */
/* loaded from: classes.dex */
public class C2806i1 extends C2852m1 implements InterfaceC2891u {

    /* renamed from: f */
    private final boolean f12594f;

    public C2806i1(InterfaceC2800g1 interfaceC2800g1) {
        super(true);
        m14816S(interfaceC2800g1);
        this.f12594f = m14590t0();
    }

    /* renamed from: t0 */
    private final boolean m14590t0() {
        InterfaceC2865r m14813O = m14813O();
        C2868s c2868s = m14813O instanceof C2868s ? (C2868s) m14813O : null;
        C2852m1 m14747x = c2868s == null ? null : c2868s.m14747x();
        if (m14747x == null) {
            return false;
        }
        while (!m14747x.mo14591L()) {
            InterfaceC2865r m14813O2 = m14747x.m14813O();
            C2868s c2868s2 = m14813O2 instanceof C2868s ? (C2868s) m14813O2 : null;
            m14747x = c2868s2 == null ? null : c2868s2.m14747x();
            if (m14747x == null) {
                return false;
            }
        }
        return true;
    }

    @Override // kotlinx.coroutines.C2852m1
    /* renamed from: L */
    public boolean mo14591L() {
        return this.f12594f;
    }

    @Override // kotlinx.coroutines.C2852m1
    /* renamed from: M */
    public boolean mo14592M() {
        return true;
    }
}
