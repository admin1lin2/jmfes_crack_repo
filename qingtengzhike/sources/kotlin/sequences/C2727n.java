package kotlin.sequences;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.C2706h;
import p097n4.InterfaceC3031l;
import p104o4.InterfaceC3064a;

/* renamed from: kotlin.sequences.n */
/* loaded from: classes.dex */
public final class C2727n<T> implements InterfaceC2720g<T> {

    /* renamed from: a */
    private final InterfaceC2720g<T> f12485a;

    /* renamed from: b */
    private final InterfaceC3031l<T, Boolean> f12486b;

    /* renamed from: kotlin.sequences.n$a */
    public static final class a implements Iterator<T>, InterfaceC3064a {

        /* renamed from: c */
        private final Iterator<T> f12487c;

        /* renamed from: f */
        private int f12488f = -1;

        /* renamed from: g */
        private T f12489g;

        /* renamed from: h */
        final /* synthetic */ C2727n<T> f12490h;

        a(C2727n<T> c2727n) {
            this.f12490h = c2727n;
            this.f12487c = ((C2727n) c2727n).f12485a.iterator();
        }

        /* renamed from: a */
        private final void m14298a() {
            if (this.f12487c.hasNext()) {
                T next = this.f12487c.next();
                if (((Boolean) ((C2727n) this.f12490h).f12486b.invoke(next)).booleanValue()) {
                    this.f12488f = 1;
                    this.f12489g = next;
                    return;
                }
            }
            this.f12488f = 0;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f12488f == -1) {
                m14298a();
            }
            return this.f12488f == 1;
        }

        @Override // java.util.Iterator
        public T next() {
            if (this.f12488f == -1) {
                m14298a();
            }
            if (this.f12488f == 0) {
                throw new NoSuchElementException();
            }
            T t5 = this.f12489g;
            this.f12489g = null;
            this.f12488f = -1;
            return t5;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2727n(InterfaceC2720g<? extends T> sequence, InterfaceC3031l<? super T, Boolean> predicate) {
        C2706h.m14205f(sequence, "sequence");
        C2706h.m14205f(predicate, "predicate");
        this.f12485a = sequence;
        this.f12486b = predicate;
    }

    @Override // kotlin.sequences.InterfaceC2720g
    public Iterator<T> iterator() {
        return new a(this);
    }
}
