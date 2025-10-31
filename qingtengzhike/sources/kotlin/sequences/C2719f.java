package kotlin.sequences;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.C2706h;
import p097n4.InterfaceC3020a;
import p097n4.InterfaceC3031l;
import p104o4.InterfaceC3064a;

/* renamed from: kotlin.sequences.f */
/* loaded from: classes.dex */
final class C2719f<T> implements InterfaceC2720g<T> {

    /* renamed from: a */
    private final InterfaceC3020a<T> f12475a;

    /* renamed from: b */
    private final InterfaceC3031l<T, T> f12476b;

    /* renamed from: kotlin.sequences.f$a */
    public static final class a implements Iterator<T>, InterfaceC3064a {

        /* renamed from: c */
        private T f12477c;

        /* renamed from: f */
        private int f12478f = -2;

        /* renamed from: g */
        final /* synthetic */ C2719f<T> f12479g;

        a(C2719f<T> c2719f) {
            this.f12479g = c2719f;
        }

        /* renamed from: a */
        private final void m14274a() {
            T t5;
            if (this.f12478f == -2) {
                t5 = (T) ((C2719f) this.f12479g).f12475a.invoke();
            } else {
                InterfaceC3031l interfaceC3031l = ((C2719f) this.f12479g).f12476b;
                T t6 = this.f12477c;
                C2706h.m14202c(t6);
                t5 = (T) interfaceC3031l.invoke(t6);
            }
            this.f12477c = t5;
            this.f12478f = t5 == null ? 0 : 1;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f12478f < 0) {
                m14274a();
            }
            return this.f12478f == 1;
        }

        @Override // java.util.Iterator
        public T next() {
            if (this.f12478f < 0) {
                m14274a();
            }
            if (this.f12478f == 0) {
                throw new NoSuchElementException();
            }
            T t5 = this.f12477c;
            C2706h.m14203d(t5, "null cannot be cast to non-null type T of kotlin.sequences.GeneratorSequence");
            this.f12478f = -1;
            return t5;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2719f(InterfaceC3020a<? extends T> getInitialValue, InterfaceC3031l<? super T, ? extends T> getNextValue) {
        C2706h.m14205f(getInitialValue, "getInitialValue");
        C2706h.m14205f(getNextValue, "getNextValue");
        this.f12475a = getInitialValue;
        this.f12476b = getNextValue;
    }

    @Override // kotlin.sequences.InterfaceC2720g
    public Iterator<T> iterator() {
        return new a(this);
    }
}
