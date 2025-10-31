package kotlinx.coroutines;

/* renamed from: kotlinx.coroutines.w1 */
/* loaded from: classes.dex */
public final class C2899w1 {

    /* renamed from: a */
    public static final C2899w1 f12758a = new C2899w1();

    /* renamed from: b */
    private static final ThreadLocal<AbstractC2869s0> f12759b = new ThreadLocal<>();

    private C2899w1() {
    }

    /* renamed from: a */
    public final AbstractC2869s0 m14953a() {
        ThreadLocal<AbstractC2869s0> threadLocal = f12759b;
        AbstractC2869s0 abstractC2869s0 = threadLocal.get();
        if (abstractC2869s0 != null) {
            return abstractC2869s0;
        }
        AbstractC2869s0 m14946a = C2895v0.m14946a();
        threadLocal.set(m14946a);
        return m14946a;
    }

    /* renamed from: b */
    public final void m14954b() {
        f12759b.set(null);
    }

    /* renamed from: c */
    public final void m14955c(AbstractC2869s0 abstractC2869s0) {
        f12759b.set(abstractC2869s0);
    }
}
