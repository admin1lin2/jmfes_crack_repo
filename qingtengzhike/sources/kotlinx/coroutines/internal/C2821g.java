package kotlinx.coroutines.internal;

import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.InterfaceC2681c;
import kotlinx.coroutines.AbstractC2869s0;
import kotlinx.coroutines.C2899w1;
import kotlinx.coroutines.C2905y1;
import kotlinx.coroutines.C2906z;
import kotlinx.coroutines.CoroutineContextKt;
import kotlinx.coroutines.InterfaceC2800g1;
import p041f4.C2446e;
import p041f4.C2449h;
import p097n4.InterfaceC3031l;

/* renamed from: kotlinx.coroutines.internal.g */
/* loaded from: classes.dex */
public final class C2821g {

    /* renamed from: a */
    private static final C2840z f12623a = new C2840z("UNDEFINED");

    /* renamed from: b */
    public static final C2840z f12624b = new C2840z("REUSABLE_CLAIMED");

    /* JADX WARN: Finally extract failed */
    /* renamed from: b */
    public static final <T> void m14670b(InterfaceC2681c<? super T> interfaceC2681c, Object obj, InterfaceC3031l<? super Throwable, C2449h> interfaceC3031l) {
        boolean z5;
        if (!(interfaceC2681c instanceof C2819f)) {
            interfaceC2681c.resumeWith(obj);
            return;
        }
        C2819f c2819f = (C2819f) interfaceC2681c;
        Object m14963c = C2906z.m14963c(obj, interfaceC3031l);
        if (c2819f.f12615h.mo14455E(c2819f.getContext())) {
            c2819f.f12617j = m14963c;
            c2819f.f12656g = 1;
            c2819f.f12615h.mo14454D(c2819f.getContext(), c2819f);
            return;
        }
        AbstractC2869s0 m14953a = C2899w1.f12758a.m14953a();
        if (m14953a.m14863M()) {
            c2819f.f12617j = m14963c;
            c2819f.f12656g = 1;
            m14953a.m14860I(c2819f);
            return;
        }
        m14953a.m14862K(true);
        try {
            InterfaceC2800g1 interfaceC2800g1 = (InterfaceC2800g1) c2819f.getContext().get(InterfaceC2800g1.f12588e);
            if (interfaceC2800g1 == null || interfaceC2800g1.isActive()) {
                z5 = false;
            } else {
                CancellationException mo14570q = interfaceC2800g1.mo14570q();
                c2819f.mo14658c(m14963c, mo14570q);
                Result.C2639a c2639a = Result.Companion;
                c2819f.resumeWith(Result.m17391constructorimpl(C2446e.m13274a(mo14570q)));
                z5 = true;
            }
            if (!z5) {
                InterfaceC2681c<T> interfaceC2681c2 = c2819f.f12616i;
                Object obj2 = c2819f.f12618k;
                CoroutineContext context = interfaceC2681c2.getContext();
                Object m14617c = ThreadContextKt.m14617c(context, obj2);
                C2905y1<?> m14453f = m14617c != ThreadContextKt.f12600a ? CoroutineContextKt.m14453f(interfaceC2681c2, context, m14617c) : null;
                try {
                    c2819f.f12616i.resumeWith(obj);
                    C2449h c2449h = C2449h.f11828a;
                    if (m14453f == null || m14453f.m14959y0()) {
                        ThreadContextKt.m14615a(context, m14617c);
                    }
                } catch (Throwable th) {
                    if (m14453f == null || m14453f.m14959y0()) {
                        ThreadContextKt.m14615a(context, m14617c);
                    }
                    throw th;
                }
            }
            while (m14953a.m14865O()) {
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    /* renamed from: c */
    public static /* synthetic */ void m14671c(InterfaceC2681c interfaceC2681c, Object obj, InterfaceC3031l interfaceC3031l, int i6, Object obj2) {
        if ((i6 & 2) != 0) {
            interfaceC3031l = null;
        }
        m14670b(interfaceC2681c, obj, interfaceC3031l);
    }
}
