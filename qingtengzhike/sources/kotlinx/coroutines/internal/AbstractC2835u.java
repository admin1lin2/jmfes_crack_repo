package kotlinx.coroutines.internal;

import kotlinx.coroutines.C2799g0;

/* renamed from: kotlinx.coroutines.internal.u */
/* loaded from: classes.dex */
public abstract class AbstractC2835u {
    /* renamed from: a */
    public abstract AbstractC2813c<?> mo14631a();

    /* renamed from: b */
    public final boolean m14715b(AbstractC2835u abstractC2835u) {
        AbstractC2813c<?> mo14631a;
        AbstractC2813c<?> mo14631a2 = mo14631a();
        return (mo14631a2 == null || (mo14631a = abstractC2835u.mo14631a()) == null || mo14631a2.m14634f() >= mo14631a.m14634f()) ? false : true;
    }

    /* renamed from: c */
    public abstract Object mo14632c(Object obj);

    public String toString() {
        return C2799g0.m14565a(this) + '@' + C2799g0.m14566b(this);
    }
}
