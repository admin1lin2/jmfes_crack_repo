package p041f4;

import kotlin.Result;
import kotlin.jvm.internal.C2706h;

/* renamed from: f4.e */
/* loaded from: classes.dex */
public final class C2446e {
    /* renamed from: a */
    public static final Object m13274a(Throwable exception) {
        C2706h.m14205f(exception, "exception");
        return new Result.Failure(exception);
    }

    /* renamed from: b */
    public static final void m13275b(Object obj) {
        if (obj instanceof Result.Failure) {
            throw ((Result.Failure) obj).exception;
        }
    }
}
