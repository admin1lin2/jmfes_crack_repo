package kotlin.collections;

import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.C2700b;
import kotlin.jvm.internal.C2703e;
import kotlin.jvm.internal.C2706h;
import p104o4.InterfaceC3064a;

/* renamed from: kotlin.collections.c */
/* loaded from: classes.dex */
final class C2647c<T> implements Collection<T>, InterfaceC3064a {

    /* renamed from: c */
    private final T[] f12415c;

    /* renamed from: f */
    private final boolean f12416f;

    public C2647c(T[] values, boolean z5) {
        C2706h.m14205f(values, "values");
        this.f12415c = values;
        this.f12416f = z5;
    }

    /* renamed from: a */
    public int m13990a() {
        return this.f12415c.length;
    }

    @Override // java.util.Collection
    public boolean add(T t5) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean addAll(Collection<? extends T> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean contains(Object obj) {
        return C2658i.m14035l(this.f12415c, obj);
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection<? extends Object> elements) {
        C2706h.m14205f(elements, "elements");
        if (elements.isEmpty()) {
            return true;
        }
        Iterator<T> it = elements.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return this.f12415c.length == 0;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator<T> iterator() {
        return C2700b.m14193a(this.f12415c);
    }

    @Override // java.util.Collection
    public boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean removeAll(Collection<? extends Object> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean retainAll(Collection<? extends Object> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final /* bridge */ int size() {
        return m13990a();
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        return C2661l.m14086a(this.f12415c, this.f12416f);
    }

    @Override // java.util.Collection
    public <T> T[] toArray(T[] array) {
        C2706h.m14205f(array, "array");
        return (T[]) C2703e.m14199b(this, array);
    }
}
