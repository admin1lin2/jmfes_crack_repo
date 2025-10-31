package kotlinx.coroutines;

import kotlin.coroutines.AbstractC2679a;
import kotlin.coroutines.AbstractC2680b;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.InterfaceC2681c;
import kotlin.coroutines.InterfaceC2682d;
import kotlin.jvm.internal.C2704f;
import kotlinx.coroutines.internal.C2819f;
import kotlinx.coroutines.internal.C2826l;
import kotlinx.coroutines.internal.RunnableC2825k;
import p097n4.InterfaceC3031l;

/* loaded from: classes.dex */
public abstract class CoroutineDispatcher extends AbstractC2679a implements InterfaceC2682d {

    /* renamed from: c */
    public static final Key f12522c = new Key(null);

    public static final class Key extends AbstractC2680b<InterfaceC2682d, CoroutineDispatcher> {
        private Key() {
            super(InterfaceC2682d.f12426b, new InterfaceC3031l<CoroutineContext.InterfaceC2677a, CoroutineDispatcher>() { // from class: kotlinx.coroutines.CoroutineDispatcher.Key.1
                @Override // p097n4.InterfaceC3031l
                public final CoroutineDispatcher invoke(CoroutineContext.InterfaceC2677a interfaceC2677a) {
                    if (interfaceC2677a instanceof CoroutineDispatcher) {
                        return (CoroutineDispatcher) interfaceC2677a;
                    }
                    return null;
                }
            });
        }

        public /* synthetic */ Key(C2704f c2704f) {
            this();
        }
    }

    public CoroutineDispatcher() {
        super(InterfaceC2682d.f12426b);
    }

    /* renamed from: D */
    public abstract void mo14454D(CoroutineContext coroutineContext, Runnable runnable);

    /* renamed from: E */
    public boolean mo14455E(CoroutineContext coroutineContext) {
        return true;
    }

    /* renamed from: F */
    public CoroutineDispatcher m14456F(int i6) {
        C2826l.m14684a(i6);
        return new RunnableC2825k(this, i6);
    }

    @Override // kotlin.coroutines.InterfaceC2682d
    /* renamed from: c */
    public final void mo14162c(InterfaceC2681c<?> interfaceC2681c) {
        ((C2819f) interfaceC2681c).m14665r();
    }

    @Override // kotlin.coroutines.InterfaceC2682d
    /* renamed from: f */
    public final <T> InterfaceC2681c<T> mo14163f(InterfaceC2681c<? super T> interfaceC2681c) {
        return new C2819f(this, interfaceC2681c);
    }

    @Override // kotlin.coroutines.AbstractC2679a, kotlin.coroutines.CoroutineContext.InterfaceC2677a, kotlin.coroutines.CoroutineContext
    public <E extends CoroutineContext.InterfaceC2677a> E get(CoroutineContext.InterfaceC2678b<E> interfaceC2678b) {
        return (E) InterfaceC2682d.a.m14164a(this, interfaceC2678b);
    }

    @Override // kotlin.coroutines.AbstractC2679a, kotlin.coroutines.CoroutineContext
    public CoroutineContext minusKey(CoroutineContext.InterfaceC2678b<?> interfaceC2678b) {
        return InterfaceC2682d.a.m14165b(this, interfaceC2678b);
    }

    public String toString() {
        return C2799g0.m14565a(this) + '@' + C2799g0.m14566b(this);
    }
}
