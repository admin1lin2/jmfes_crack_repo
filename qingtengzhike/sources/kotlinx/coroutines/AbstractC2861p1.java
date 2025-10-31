package kotlinx.coroutines;

/* renamed from: kotlinx.coroutines.p1 */
/* loaded from: classes.dex */
public abstract class AbstractC2861p1 extends CoroutineDispatcher {
    /* renamed from: G */
    public abstract AbstractC2861p1 mo14713G();

    /* renamed from: H */
    protected final String m14855H() {
        AbstractC2861p1 abstractC2861p1;
        AbstractC2861p1 m14853c = C2857o0.m14853c();
        if (this == m14853c) {
            return "Dispatchers.Main";
        }
        try {
            abstractC2861p1 = m14853c.mo14713G();
        } catch (UnsupportedOperationException unused) {
            abstractC2861p1 = null;
        }
        if (this == abstractC2861p1) {
            return "Dispatchers.Main.immediate";
        }
        return null;
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public String toString() {
        String m14855H = m14855H();
        if (m14855H != null) {
            return m14855H;
        }
        return C2799g0.m14565a(this) + '@' + C2799g0.m14566b(this);
    }
}
