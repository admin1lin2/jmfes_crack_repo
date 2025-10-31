package kotlin.sequences;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Result;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.InterfaceC2681c;
import kotlin.coroutines.intrinsics.C2689b;
import kotlin.coroutines.jvm.internal.C2695f;
import kotlin.jvm.internal.C2706h;
import p041f4.C2446e;
import p041f4.C2449h;
import p104o4.InterfaceC3064a;

/* renamed from: kotlin.sequences.h */
/* loaded from: classes.dex */
final class C2721h<T> extends AbstractC2722i<T> implements Iterator<T>, InterfaceC2681c<C2449h>, InterfaceC3064a {

    /* renamed from: c */
    private int f12480c;

    /* renamed from: f */
    private T f12481f;

    /* renamed from: g */
    private Iterator<? extends T> f12482g;

    /* renamed from: h */
    private InterfaceC2681c<? super C2449h> f12483h;

    /* renamed from: e */
    private final Throwable m14275e() {
        int i6 = this.f12480c;
        if (i6 == 4) {
            return new NoSuchElementException();
        }
        if (i6 == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + this.f12480c);
    }

    /* renamed from: f */
    private final T m14276f() {
        if (hasNext()) {
            return next();
        }
        throw new NoSuchElementException();
    }

    @Override // kotlin.sequences.AbstractC2722i
    /* renamed from: c */
    public Object mo14277c(T t5, InterfaceC2681c<? super C2449h> interfaceC2681c) {
        Object m14176d;
        Object m14176d2;
        Object m14176d3;
        this.f12481f = t5;
        this.f12480c = 3;
        this.f12483h = interfaceC2681c;
        m14176d = C2689b.m14176d();
        m14176d2 = C2689b.m14176d();
        if (m14176d == m14176d2) {
            C2695f.m14189c(interfaceC2681c);
        }
        m14176d3 = C2689b.m14176d();
        return m14176d == m14176d3 ? m14176d : C2449h.f11828a;
    }

    /* renamed from: g */
    public final void m14278g(InterfaceC2681c<? super C2449h> interfaceC2681c) {
        this.f12483h = interfaceC2681c;
    }

    @Override // kotlin.coroutines.InterfaceC2681c
    public CoroutineContext getContext() {
        return EmptyCoroutineContext.INSTANCE;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        while (true) {
            int i6 = this.f12480c;
            if (i6 != 0) {
                if (i6 != 1) {
                    if (i6 == 2 || i6 == 3) {
                        return true;
                    }
                    if (i6 == 4) {
                        return false;
                    }
                    throw m14275e();
                }
                Iterator<? extends T> it = this.f12482g;
                C2706h.m14202c(it);
                if (it.hasNext()) {
                    this.f12480c = 2;
                    return true;
                }
                this.f12482g = null;
            }
            this.f12480c = 5;
            InterfaceC2681c<? super C2449h> interfaceC2681c = this.f12483h;
            C2706h.m14202c(interfaceC2681c);
            this.f12483h = null;
            Result.C2639a c2639a = Result.Companion;
            interfaceC2681c.resumeWith(Result.m17391constructorimpl(C2449h.f11828a));
        }
    }

    @Override // java.util.Iterator
    public T next() {
        int i6 = this.f12480c;
        if (i6 == 0 || i6 == 1) {
            return m14276f();
        }
        if (i6 == 2) {
            this.f12480c = 1;
            Iterator<? extends T> it = this.f12482g;
            C2706h.m14202c(it);
            return it.next();
        }
        if (i6 != 3) {
            throw m14275e();
        }
        this.f12480c = 0;
        T t5 = this.f12481f;
        this.f12481f = null;
        return t5;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // kotlin.coroutines.InterfaceC2681c
    public void resumeWith(Object obj) {
        C2446e.m13275b(obj);
        this.f12480c = 4;
    }
}
