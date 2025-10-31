package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.InterfaceC2681c;
import kotlin.jvm.internal.C2706h;
import kotlinx.coroutines.internal.C2819f;
import kotlinx.coroutines.internal.ThreadContextKt;
import kotlinx.coroutines.scheduling.AbstractRunnableC2880g;
import kotlinx.coroutines.scheduling.InterfaceC2881h;
import p041f4.C2443b;
import p041f4.C2446e;
import p041f4.C2449h;

/* renamed from: kotlinx.coroutines.l0 */
/* loaded from: classes.dex */
public abstract class AbstractC2848l0<T> extends AbstractRunnableC2880g {

    /* renamed from: g */
    public int f12656g;

    public AbstractC2848l0(int i6) {
        this.f12656g = i6;
    }

    /* renamed from: c */
    public void mo14658c(Object obj, Throwable th) {
    }

    /* renamed from: e */
    public abstract InterfaceC2681c<T> mo14659e();

    /* renamed from: f */
    public Throwable mo14744f(Object obj) {
        C2897w c2897w = obj instanceof C2897w ? (C2897w) obj : null;
        if (c2897w == null) {
            return null;
        }
        return c2897w.f12755a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: g */
    public <T> T mo14745g(Object obj) {
        return obj;
    }

    /* renamed from: h */
    public final void m14746h(Throwable th, Throwable th2) {
        if (th == null && th2 == null) {
            return;
        }
        if (th != null && th2 != null) {
            C2443b.m13273a(th, th2);
        }
        if (th == null) {
            th = th2;
        }
        C2706h.m14202c(th);
        C2766d0.m14472a(mo14659e().getContext(), new CoroutinesInternalError("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    /* renamed from: j */
    public abstract Object mo14660j();

    @Override // java.lang.Runnable
    public final void run() {
        Object m17391constructorimpl;
        Object m17391constructorimpl2;
        Object m17391constructorimpl3;
        InterfaceC2881h interfaceC2881h = this.f12727f;
        try {
            C2819f c2819f = (C2819f) mo14659e();
            InterfaceC2681c<T> interfaceC2681c = c2819f.f12616i;
            Object obj = c2819f.f12618k;
            CoroutineContext context = interfaceC2681c.getContext();
            Object m14617c = ThreadContextKt.m14617c(context, obj);
            C2905y1<?> m14453f = m14617c != ThreadContextKt.f12600a ? CoroutineContextKt.m14453f(interfaceC2681c, context, m14617c) : null;
            try {
                CoroutineContext context2 = interfaceC2681c.getContext();
                Object mo14660j = mo14660j();
                Throwable mo14744f = mo14744f(mo14660j);
                InterfaceC2800g1 interfaceC2800g1 = (mo14744f == null && C2851m0.m14779b(this.f12656g)) ? (InterfaceC2800g1) context2.get(InterfaceC2800g1.f12588e) : null;
                if (interfaceC2800g1 != null && !interfaceC2800g1.isActive()) {
                    CancellationException mo14570q = interfaceC2800g1.mo14570q();
                    mo14658c(mo14660j, mo14570q);
                    Result.C2639a c2639a = Result.Companion;
                    m17391constructorimpl2 = Result.m17391constructorimpl(C2446e.m13274a(mo14570q));
                } else if (mo14744f != null) {
                    Result.C2639a c2639a2 = Result.Companion;
                    m17391constructorimpl2 = Result.m17391constructorimpl(C2446e.m13274a(mo14744f));
                } else {
                    m17391constructorimpl2 = Result.m17391constructorimpl(mo14745g(mo14660j));
                }
                interfaceC2681c.resumeWith(m17391constructorimpl2);
                C2449h c2449h = C2449h.f11828a;
                try {
                    interfaceC2881h.mo14909a();
                    m17391constructorimpl3 = Result.m17391constructorimpl(C2449h.f11828a);
                } catch (Throwable th) {
                    Result.C2639a c2639a3 = Result.Companion;
                    m17391constructorimpl3 = Result.m17391constructorimpl(C2446e.m13274a(th));
                }
                m14746h(null, Result.m17394exceptionOrNullimpl(m17391constructorimpl3));
            } finally {
                if (m14453f == null || m14453f.m14959y0()) {
                    ThreadContextKt.m14615a(context, m14617c);
                }
            }
        } catch (Throwable th2) {
            try {
                Result.C2639a c2639a4 = Result.Companion;
                interfaceC2881h.mo14909a();
                m17391constructorimpl = Result.m17391constructorimpl(C2449h.f11828a);
            } catch (Throwable th3) {
                Result.C2639a c2639a5 = Result.Companion;
                m17391constructorimpl = Result.m17391constructorimpl(C2446e.m13274a(th3));
            }
            m14746h(th2, Result.m17394exceptionOrNullimpl(m17391constructorimpl));
        }
    }
}
