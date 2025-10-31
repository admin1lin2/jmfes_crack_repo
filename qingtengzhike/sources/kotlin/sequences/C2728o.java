package kotlin.sequences;

import java.util.Iterator;
import kotlin.jvm.internal.C2706h;
import p097n4.InterfaceC3031l;
import p104o4.InterfaceC3064a;

/* renamed from: kotlin.sequences.o */
/* loaded from: classes.dex */
public final class C2728o<T, R> implements InterfaceC2720g<R> {

    /* renamed from: a */
    private final InterfaceC2720g<T> f12491a;

    /* renamed from: b */
    private final InterfaceC3031l<T, R> f12492b;

    /* renamed from: kotlin.sequences.o$a */
    public static final class a implements Iterator<R>, InterfaceC3064a {

        /* renamed from: c */
        private final Iterator<T> f12493c;

        /* renamed from: f */
        final /* synthetic */ C2728o<T, R> f12494f;

        a(C2728o<T, R> c2728o) {
            this.f12494f = c2728o;
            this.f12493c = ((C2728o) c2728o).f12491a.iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f12493c.hasNext();
        }

        @Override // java.util.Iterator
        public R next() {
            return (R) ((C2728o) this.f12494f).f12492b.invoke(this.f12493c.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2728o(InterfaceC2720g<? extends T> sequence, InterfaceC3031l<? super T, ? extends R> transformer) {
        C2706h.m14205f(sequence, "sequence");
        C2706h.m14205f(transformer, "transformer");
        this.f12491a = sequence;
        this.f12492b = transformer;
    }

    @Override // kotlin.sequences.InterfaceC2720g
    public Iterator<R> iterator() {
        return new a(this);
    }
}
