package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.CoroutineContext;
import p041f4.C2449h;
import p097n4.InterfaceC3031l;
import p097n4.InterfaceC3035p;

/* renamed from: kotlinx.coroutines.g1 */
/* loaded from: classes.dex */
public interface InterfaceC2800g1 extends CoroutineContext.InterfaceC2677a {

    /* renamed from: e */
    public static final b f12588e = b.f12589c;

    /* renamed from: kotlinx.coroutines.g1$a */
    public static final class a {
        /* renamed from: a */
        public static /* synthetic */ void m14572a(InterfaceC2800g1 interfaceC2800g1, CancellationException cancellationException, int i6, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
            }
            if ((i6 & 1) != 0) {
                cancellationException = null;
            }
            interfaceC2800g1.mo14571s(cancellationException);
        }

        /* renamed from: b */
        public static <R> R m14573b(InterfaceC2800g1 interfaceC2800g1, R r5, InterfaceC3035p<? super R, ? super CoroutineContext.InterfaceC2677a, ? extends R> interfaceC3035p) {
            return (R) CoroutineContext.InterfaceC2677a.a.m14156a(interfaceC2800g1, r5, interfaceC3035p);
        }

        /* renamed from: c */
        public static <E extends CoroutineContext.InterfaceC2677a> E m14574c(InterfaceC2800g1 interfaceC2800g1, CoroutineContext.InterfaceC2678b<E> interfaceC2678b) {
            return (E) CoroutineContext.InterfaceC2677a.a.m14157b(interfaceC2800g1, interfaceC2678b);
        }

        /* renamed from: d */
        public static /* synthetic */ InterfaceC2860p0 m14575d(InterfaceC2800g1 interfaceC2800g1, boolean z5, boolean z6, InterfaceC3031l interfaceC3031l, int i6, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: invokeOnCompletion");
            }
            if ((i6 & 1) != 0) {
                z5 = false;
            }
            if ((i6 & 2) != 0) {
                z6 = true;
            }
            return interfaceC2800g1.mo14569l(z5, z6, interfaceC3031l);
        }

        /* renamed from: e */
        public static CoroutineContext m14576e(InterfaceC2800g1 interfaceC2800g1, CoroutineContext.InterfaceC2678b<?> interfaceC2678b) {
            return CoroutineContext.InterfaceC2677a.a.m14158c(interfaceC2800g1, interfaceC2678b);
        }

        /* renamed from: f */
        public static CoroutineContext m14577f(InterfaceC2800g1 interfaceC2800g1, CoroutineContext coroutineContext) {
            return CoroutineContext.InterfaceC2677a.a.m14159d(interfaceC2800g1, coroutineContext);
        }
    }

    /* renamed from: kotlinx.coroutines.g1$b */
    public static final class b implements CoroutineContext.InterfaceC2678b<InterfaceC2800g1> {

        /* renamed from: c */
        static final /* synthetic */ b f12589c = new b();

        private b() {
        }
    }

    /* renamed from: C */
    InterfaceC2865r mo14568C(InterfaceC2888t interfaceC2888t);

    boolean isActive();

    /* renamed from: l */
    InterfaceC2860p0 mo14569l(boolean z5, boolean z6, InterfaceC3031l<? super Throwable, C2449h> interfaceC3031l);

    /* renamed from: q */
    CancellationException mo14570q();

    /* renamed from: s */
    void mo14571s(CancellationException cancellationException);

    boolean start();
}
