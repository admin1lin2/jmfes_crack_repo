package kotlinx.coroutines;

import java.util.Iterator;
import java.util.List;
import java.util.ServiceLoader;
import kotlin.Result;
import kotlin.coroutines.CoroutineContext;
import kotlin.sequences.InterfaceC2720g;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import p041f4.C2443b;
import p041f4.C2446e;
import p041f4.C2449h;

/* renamed from: kotlinx.coroutines.c0 */
/* loaded from: classes.dex */
public final class C2763c0 {

    /* renamed from: a */
    private static final List<InterfaceC2760b0> f12532a;

    static {
        InterfaceC2720g m14244c;
        List<InterfaceC2760b0> m14261t;
        m14244c = SequencesKt__SequencesKt.m14244c(ServiceLoader.load(InterfaceC2760b0.class, InterfaceC2760b0.class.getClassLoader()).iterator());
        m14261t = SequencesKt___SequencesKt.m14261t(m14244c);
        f12532a = m14261t;
    }

    /* renamed from: a */
    public static final void m14470a(CoroutineContext coroutineContext, Throwable th) {
        Iterator<InterfaceC2760b0> it = f12532a.iterator();
        while (it.hasNext()) {
            try {
                it.next().handleException(coroutineContext, th);
            } catch (Throwable th2) {
                Thread currentThread = Thread.currentThread();
                currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, C2766d0.m14473b(th, th2));
            }
        }
        Thread currentThread2 = Thread.currentThread();
        try {
            Result.C2639a c2639a = Result.Companion;
            C2443b.m13273a(th, new DiagnosticCoroutineContextException(coroutineContext));
            Result.m17391constructorimpl(C2449h.f11828a);
        } catch (Throwable th3) {
            Result.C2639a c2639a2 = Result.Companion;
            Result.m17391constructorimpl(C2446e.m13274a(th3));
        }
        currentThread2.getUncaughtExceptionHandler().uncaughtException(currentThread2, th);
    }
}
