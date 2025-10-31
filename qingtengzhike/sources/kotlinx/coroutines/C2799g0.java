package kotlinx.coroutines;

import kotlin.Result;
import kotlin.coroutines.InterfaceC2681c;
import kotlinx.coroutines.internal.C2819f;
import p041f4.C2446e;

/* renamed from: kotlinx.coroutines.g0 */
/* loaded from: classes.dex */
public final class C2799g0 {
    /* renamed from: a */
    public static final String m14565a(Object obj) {
        return obj.getClass().getSimpleName();
    }

    /* renamed from: b */
    public static final String m14566b(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    /* renamed from: c */
    public static final String m14567c(InterfaceC2681c<?> interfaceC2681c) {
        Object m17391constructorimpl;
        if (interfaceC2681c instanceof C2819f) {
            return interfaceC2681c.toString();
        }
        try {
            Result.C2639a c2639a = Result.Companion;
            m17391constructorimpl = Result.m17391constructorimpl(interfaceC2681c + '@' + m14566b(interfaceC2681c));
        } catch (Throwable th) {
            Result.C2639a c2639a2 = Result.Companion;
            m17391constructorimpl = Result.m17391constructorimpl(C2446e.m13274a(th));
        }
        if (Result.m17394exceptionOrNullimpl(m17391constructorimpl) != null) {
            m17391constructorimpl = ((Object) interfaceC2681c.getClass().getName()) + '@' + m14566b(interfaceC2681c);
        }
        return (String) m17391constructorimpl;
    }
}
