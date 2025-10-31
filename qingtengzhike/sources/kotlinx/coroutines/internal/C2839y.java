package kotlinx.coroutines.internal;

import kotlin.Result;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import p041f4.C2446e;

/* renamed from: kotlinx.coroutines.internal.y */
/* loaded from: classes.dex */
public final class C2839y {

    /* renamed from: a */
    private static final String f12652a;

    /* renamed from: b */
    private static final String f12653b;

    static {
        Object m17391constructorimpl;
        Object m17391constructorimpl2;
        try {
            Result.C2639a c2639a = Result.Companion;
            m17391constructorimpl = Result.m17391constructorimpl(BaseContinuationImpl.class.getCanonicalName());
        } catch (Throwable th) {
            Result.C2639a c2639a2 = Result.Companion;
            m17391constructorimpl = Result.m17391constructorimpl(C2446e.m13274a(th));
        }
        if (Result.m17394exceptionOrNullimpl(m17391constructorimpl) != null) {
            m17391constructorimpl = "kotlin.coroutines.jvm.internal.BaseContinuationImpl";
        }
        f12652a = (String) m17391constructorimpl;
        try {
            m17391constructorimpl2 = Result.m17391constructorimpl(C2839y.class.getCanonicalName());
        } catch (Throwable th2) {
            Result.C2639a c2639a3 = Result.Companion;
            m17391constructorimpl2 = Result.m17391constructorimpl(C2446e.m13274a(th2));
        }
        if (Result.m17394exceptionOrNullimpl(m17391constructorimpl2) != null) {
            m17391constructorimpl2 = "kotlinx.coroutines.internal.StackTraceRecoveryKt";
        }
        f12653b = (String) m17391constructorimpl2;
    }

    /* renamed from: a */
    public static final <E extends Throwable> E m14722a(E e6) {
        return e6;
    }
}
