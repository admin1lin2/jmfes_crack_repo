package kotlin.sequences;

import java.util.Iterator;
import kotlin.jvm.internal.C2706h;
import p104o4.InterfaceC3064a;

/* renamed from: kotlin.sequences.b */
/* loaded from: classes.dex */
public final class C2715b<T> implements InterfaceC2720g<T>, InterfaceC2716c<T> {

    /* renamed from: a */
    private final InterfaceC2720g<T> f12463a;

    /* renamed from: b */
    private final int f12464b;

    /* renamed from: kotlin.sequences.b$a */
    public static final class a implements Iterator<T>, InterfaceC3064a {

        /* renamed from: c */
        private final Iterator<T> f12465c;

        /* renamed from: f */
        private int f12466f;

        a(C2715b<T> c2715b) {
            this.f12465c = ((C2715b) c2715b).f12463a.iterator();
            this.f12466f = ((C2715b) c2715b).f12464b;
        }

        /* renamed from: a */
        private final void m14266a() {
            while (this.f12466f > 0 && this.f12465c.hasNext()) {
                this.f12465c.next();
                this.f12466f--;
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            m14266a();
            return this.f12465c.hasNext();
        }

        @Override // java.util.Iterator
        public T next() {
            m14266a();
            return this.f12465c.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2715b(InterfaceC2720g<? extends T> sequence, int i6) {
        C2706h.m14205f(sequence, "sequence");
        this.f12463a = sequence;
        this.f12464b = i6;
        if (i6 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("count must be non-negative, but was " + i6 + '.').toString());
    }

    @Override // kotlin.sequences.InterfaceC2716c
    /* renamed from: a */
    public InterfaceC2720g<T> mo14265a(int i6) {
        int i7 = this.f12464b + i6;
        return i7 < 0 ? new C2715b(this, i6) : new C2715b(this.f12463a, i7);
    }

    @Override // kotlin.sequences.InterfaceC2720g
    public Iterator<T> iterator() {
        return new a(this);
    }
}
