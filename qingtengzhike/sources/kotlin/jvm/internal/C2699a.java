package kotlin.jvm.internal;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p104o4.InterfaceC3064a;

/* renamed from: kotlin.jvm.internal.a */
/* loaded from: classes.dex */
final class C2699a<T> implements Iterator<T>, InterfaceC3064a {

    /* renamed from: c */
    private final T[] f12442c;

    /* renamed from: f */
    private int f12443f;

    public C2699a(T[] array) {
        C2706h.m14205f(array, "array");
        this.f12442c = array;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f12443f < this.f12442c.length;
    }

    @Override // java.util.Iterator
    public T next() {
        try {
            T[] tArr = this.f12442c;
            int i6 = this.f12443f;
            this.f12443f = i6 + 1;
            return tArr[i6];
        } catch (ArrayIndexOutOfBoundsException e6) {
            this.f12443f--;
            throw new NoSuchElementException(e6.getMessage());
        }
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
