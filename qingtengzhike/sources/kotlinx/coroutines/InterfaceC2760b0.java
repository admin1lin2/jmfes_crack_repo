package kotlinx.coroutines;

import kotlin.coroutines.CoroutineContext;

/* renamed from: kotlinx.coroutines.b0 */
/* loaded from: classes.dex */
public interface InterfaceC2760b0 extends CoroutineContext.InterfaceC2677a {

    /* renamed from: d */
    public static final a f12530d = a.f12531c;

    /* renamed from: kotlinx.coroutines.b0$a */
    public static final class a implements CoroutineContext.InterfaceC2678b<InterfaceC2760b0> {

        /* renamed from: c */
        static final /* synthetic */ a f12531c = new a();

        private a() {
        }
    }

    void handleException(CoroutineContext coroutineContext, Throwable th);
}
