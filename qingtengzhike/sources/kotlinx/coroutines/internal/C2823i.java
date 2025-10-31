package kotlinx.coroutines.internal;

import kotlin.Result;
import p041f4.C2446e;

/* renamed from: kotlinx.coroutines.internal.i */
/* loaded from: classes.dex */
public final class C2823i {

    /* renamed from: a */
    private static final boolean f12626a;

    static {
        Object m17391constructorimpl;
        try {
            Result.C2639a c2639a = Result.Companion;
            m17391constructorimpl = Result.m17391constructorimpl(Class.forName("android.os.Build"));
        } catch (Throwable th) {
            Result.C2639a c2639a2 = Result.Companion;
            m17391constructorimpl = Result.m17391constructorimpl(C2446e.m13274a(th));
        }
        f12626a = Result.m17397isSuccessimpl(m17391constructorimpl);
    }

    /* renamed from: a */
    public static final boolean m14678a() {
        return f12626a;
    }
}
