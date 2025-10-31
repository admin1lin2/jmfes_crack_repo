package kotlin.sequences;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.C2706h;
import p097n4.InterfaceC3031l;
import p104o4.InterfaceC3064a;

/* renamed from: kotlin.sequences.e */
/* loaded from: classes.dex */
public final class C2718e<T> implements InterfaceC2720g<T> {

    /* renamed from: a */
    private final InterfaceC2720g<T> f12468a;

    /* renamed from: b */
    private final boolean f12469b;

    /* renamed from: c */
    private final InterfaceC3031l<T, Boolean> f12470c;

    /* renamed from: kotlin.sequences.e$a */
    public static final class a implements Iterator<T>, InterfaceC3064a {

        /* renamed from: c */
        private final Iterator<T> f12471c;

        /* renamed from: f */
        private int f12472f = -1;

        /* renamed from: g */
        private T f12473g;

        /* renamed from: h */
        final /* synthetic */ C2718e<T> f12474h;

        a(C2718e<T> c2718e) {
            this.f12474h = c2718e;
            this.f12471c = ((C2718e) c2718e).f12468a.iterator();
        }

        /* renamed from: a */
        private final void m14271a() {
            int i6;
            while (true) {
                if (!this.f12471c.hasNext()) {
                    i6 = 0;
                    break;
                }
                T next = this.f12471c.next();
                if (((Boolean) ((C2718e) this.f12474h).f12470c.invoke(next)).booleanValue() == ((C2718e) this.f12474h).f12469b) {
                    this.f12473g = next;
                    i6 = 1;
                    break;
                }
            }
            this.f12472f = i6;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f12472f == -1) {
                m14271a();
            }
            return this.f12472f == 1;
        }

        @Override // java.util.Iterator
        public T next() {
            if (this.f12472f == -1) {
                m14271a();
            }
            if (this.f12472f == 0) {
                throw new NoSuchElementException();
            }
            T t5 = this.f12473g;
            this.f12473g = null;
            this.f12472f = -1;
            return t5;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2718e(InterfaceC2720g<? extends T> sequence, boolean z5, InterfaceC3031l<? super T, Boolean> predicate) {
        C2706h.m14205f(sequence, "sequence");
        C2706h.m14205f(predicate, "predicate");
        this.f12468a = sequence;
        this.f12469b = z5;
        this.f12470c = predicate;
    }

    @Override // kotlin.sequences.InterfaceC2720g
    public Iterator<T> iterator() {
        return new a(this);
    }
}
