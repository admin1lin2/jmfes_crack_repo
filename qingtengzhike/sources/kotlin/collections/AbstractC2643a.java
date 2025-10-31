package kotlin.collections;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;
import p104o4.InterfaceC3064a;

/* renamed from: kotlin.collections.a */
/* loaded from: classes.dex */
public abstract class AbstractC2643a<E> extends AbstractCollection<E> implements List<E> {
    public static final a Companion = new a(null);

    /* renamed from: kotlin.collections.a$a */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(C2704f c2704f) {
            this();
        }

        /* renamed from: a */
        public final void m13973a(int i6, int i7, int i8) {
            if (i6 < 0 || i7 > i8) {
                throw new IndexOutOfBoundsException("startIndex: " + i6 + ", endIndex: " + i7 + ", size: " + i8);
            }
            if (i6 <= i7) {
                return;
            }
            throw new IllegalArgumentException("startIndex: " + i6 + " > endIndex: " + i7);
        }

        /* renamed from: b */
        public final void m13974b(int i6, int i7) {
            if (i6 < 0 || i6 >= i7) {
                throw new IndexOutOfBoundsException("index: " + i6 + ", size: " + i7);
            }
        }

        /* renamed from: c */
        public final void m13975c(int i6, int i7) {
            if (i6 < 0 || i6 > i7) {
                throw new IndexOutOfBoundsException("index: " + i6 + ", size: " + i7);
            }
        }

        /* renamed from: d */
        public final void m13976d(int i6, int i7, int i8) {
            if (i6 < 0 || i7 > i8) {
                throw new IndexOutOfBoundsException("fromIndex: " + i6 + ", toIndex: " + i7 + ", size: " + i8);
            }
            if (i6 <= i7) {
                return;
            }
            throw new IllegalArgumentException("fromIndex: " + i6 + " > toIndex: " + i7);
        }

        /* renamed from: e */
        public final boolean m13977e(Collection<?> c6, Collection<?> other) {
            C2706h.m14205f(c6, "c");
            C2706h.m14205f(other, "other");
            if (c6.size() != other.size()) {
                return false;
            }
            Iterator<?> it = other.iterator();
            Iterator<?> it2 = c6.iterator();
            while (it2.hasNext()) {
                if (!C2706h.m14200a(it2.next(), it.next())) {
                    return false;
                }
            }
            return true;
        }

        /* renamed from: f */
        public final int m13978f(Collection<?> c6) {
            C2706h.m14205f(c6, "c");
            Iterator<?> it = c6.iterator();
            int i6 = 1;
            while (it.hasNext()) {
                Object next = it.next();
                i6 = (i6 * 31) + (next != null ? next.hashCode() : 0);
            }
            return i6;
        }
    }

    /* renamed from: kotlin.collections.a$b */
    private class b implements Iterator<E>, InterfaceC3064a {

        /* renamed from: c */
        private int f12409c;

        public b() {
        }

        /* renamed from: a */
        protected final int m13979a() {
            return this.f12409c;
        }

        /* renamed from: b */
        protected final void m13980b(int i6) {
            this.f12409c = i6;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f12409c < AbstractC2643a.this.size();
        }

        @Override // java.util.Iterator
        public E next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            AbstractC2643a<E> abstractC2643a = AbstractC2643a.this;
            int i6 = this.f12409c;
            this.f12409c = i6 + 1;
            return abstractC2643a.get(i6);
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* renamed from: kotlin.collections.a$c */
    private class c extends AbstractC2643a<E>.b implements ListIterator<E> {
        public c(int i6) {
            super();
            AbstractC2643a.Companion.m13975c(i6, AbstractC2643a.this.size());
            m13980b(i6);
        }

        @Override // java.util.ListIterator
        public void add(E e6) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return m13979a() > 0;
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return m13979a();
        }

        @Override // java.util.ListIterator
        public E previous() {
            if (!hasPrevious()) {
                throw new NoSuchElementException();
            }
            AbstractC2643a<E> abstractC2643a = AbstractC2643a.this;
            m13980b(m13979a() - 1);
            return abstractC2643a.get(m13979a());
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return m13979a() - 1;
        }

        @Override // java.util.ListIterator
        public void set(E e6) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* renamed from: kotlin.collections.a$d */
    private static final class d<E> extends AbstractC2643a<E> implements RandomAccess {

        /* renamed from: c */
        private final AbstractC2643a<E> f12412c;

        /* renamed from: f */
        private final int f12413f;

        /* renamed from: g */
        private int f12414g;

        /* JADX WARN: Multi-variable type inference failed */
        public d(AbstractC2643a<? extends E> list, int i6, int i7) {
            C2706h.m14205f(list, "list");
            this.f12412c = list;
            this.f12413f = i6;
            AbstractC2643a.Companion.m13976d(i6, i7, list.size());
            this.f12414g = i7 - i6;
        }

        @Override // kotlin.collections.AbstractC2643a, java.util.List
        public E get(int i6) {
            AbstractC2643a.Companion.m13974b(i6, this.f12414g);
            return this.f12412c.get(this.f12413f + i6);
        }

        @Override // kotlin.collections.AbstractC2643a, kotlin.collections.AbstractCollection
        public int getSize() {
            return this.f12414g;
        }
    }

    protected AbstractC2643a() {
    }

    @Override // java.util.List
    public void add(int i6, E e6) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public boolean addAll(int i6, Collection<? extends E> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            return Companion.m13977e(this, (Collection) obj);
        }
        return false;
    }

    public abstract E get(int i6);

    @Override // kotlin.collections.AbstractCollection
    public abstract int getSize();

    @Override // java.util.Collection, java.util.List
    public int hashCode() {
        return Companion.m13978f(this);
    }

    public int indexOf(E e6) {
        Iterator<E> it = iterator();
        int i6 = 0;
        while (it.hasNext()) {
            if (C2706h.m14200a(it.next(), e6)) {
                return i6;
            }
            i6++;
        }
        return -1;
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator<E> iterator() {
        return new b();
    }

    public int lastIndexOf(E e6) {
        ListIterator<E> listIterator = listIterator(size());
        while (listIterator.hasPrevious()) {
            if (C2706h.m14200a(listIterator.previous(), e6)) {
                return listIterator.nextIndex();
            }
        }
        return -1;
    }

    @Override // java.util.List
    public ListIterator<E> listIterator() {
        return new c(0);
    }

    @Override // java.util.List
    public ListIterator<E> listIterator(int i6) {
        return new c(i6);
    }

    @Override // java.util.List
    public E remove(int i6) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public E set(int i6, E e6) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public List<E> subList(int i6, int i7) {
        return new d(this, i6, i7);
    }
}
