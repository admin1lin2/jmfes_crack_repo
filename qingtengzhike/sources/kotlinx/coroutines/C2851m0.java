package kotlinx.coroutines;

import kotlin.Result;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.InterfaceC2681c;
import kotlinx.coroutines.internal.C2819f;
import kotlinx.coroutines.internal.ThreadContextKt;
import p041f4.C2446e;
import p041f4.C2449h;

/* renamed from: kotlinx.coroutines.m0 */
/* loaded from: classes.dex */
public final class C2851m0 {
    /* renamed from: a */
    public static final <T> void m14778a(AbstractC2848l0<? super T> abstractC2848l0, int i6) {
        InterfaceC2681c<? super T> mo14659e = abstractC2848l0.mo14659e();
        boolean z5 = i6 == 4;
        if (z5 || !(mo14659e instanceof C2819f) || m14779b(i6) != m14779b(abstractC2848l0.f12656g)) {
            m14781d(abstractC2848l0, mo14659e, z5);
            return;
        }
        CoroutineDispatcher coroutineDispatcher = ((C2819f) mo14659e).f12615h;
        CoroutineContext context = mo14659e.getContext();
        if (coroutineDispatcher.mo14455E(context)) {
            coroutineDispatcher.mo14454D(context, abstractC2848l0);
        } else {
            m14782e(abstractC2848l0);
        }
    }

    /* renamed from: b */
    public static final boolean m14779b(int i6) {
        return i6 == 1 || i6 == 2;
    }

    /* renamed from: c */
    public static final boolean m14780c(int i6) {
        return i6 == 2;
    }

    /* renamed from: d */
    public static final <T> void m14781d(AbstractC2848l0<? super T> abstractC2848l0, InterfaceC2681c<? super T> interfaceC2681c, boolean z5) {
        Object mo14745g;
        Object mo14660j = abstractC2848l0.mo14660j();
        Throwable mo14744f = abstractC2848l0.mo14744f(mo14660j);
        if (mo14744f != null) {
            Result.C2639a c2639a = Result.Companion;
            mo14745g = C2446e.m13274a(mo14744f);
        } else {
            Result.C2639a c2639a2 = Result.Companion;
            mo14745g = abstractC2848l0.mo14745g(mo14660j);
        }
        Object m17391constructorimpl = Result.m17391constructorimpl(mo14745g);
        if (!z5) {
            interfaceC2681c.resumeWith(m17391constructorimpl);
            return;
        }
        C2819f c2819f = (C2819f) interfaceC2681c;
        InterfaceC2681c<T> interfaceC2681c2 = c2819f.f12616i;
        Object obj = c2819f.f12618k;
        CoroutineContext context = interfaceC2681c2.getContext();
        Object m14617c = ThreadContextKt.m14617c(context, obj);
        C2905y1<?> m14453f = m14617c != ThreadContextKt.f12600a ? CoroutineContextKt.m14453f(interfaceC2681c2, context, m14617c) : null;
        try {
            c2819f.f12616i.resumeWith(m17391constructorimpl);
            C2449h c2449h = C2449h.f11828a;
        } finally {
            if (m14453f == null || m14453f.m14959y0()) {
                ThreadContextKt.m14615a(context, m14617c);
            }
        }
    }

    /* renamed from: e */
    private static final void m14782e(AbstractC2848l0<?> abstractC2848l0) {
        AbstractC2869s0 m14953a = C2899w1.f12758a.m14953a();
        if (m14953a.m14863M()) {
            m14953a.m14860I(abstractC2848l0);
            return;
        }
        m14953a.m14862K(true);
        try {
            m14781d(abstractC2848l0, abstractC2848l0.mo14659e(), true);
            do {
            } while (m14953a.m14865O());
        } finally {
            try {
            } finally {
            }
        }
    }
}
