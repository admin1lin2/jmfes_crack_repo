package kotlinx.coroutines;

import java.util.concurrent.CancellationException;

/* renamed from: kotlinx.coroutines.x0 */
/* loaded from: classes.dex */
public final class C2901x0 {
    /* renamed from: a */
    public static final CancellationException m14956a(String str, Throwable th) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th);
        return cancellationException;
    }
}
