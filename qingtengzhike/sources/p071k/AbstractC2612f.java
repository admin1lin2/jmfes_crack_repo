package p071k;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* renamed from: k.f */
/* loaded from: classes.dex */
abstract class AbstractC2612f<K, V> {

    /* renamed from: a */
    AbstractC2612f<K, V>.b f12271a;

    /* renamed from: b */
    AbstractC2612f<K, V>.c f12272b;

    /* renamed from: c */
    AbstractC2612f<K, V>.e f12273c;

    /* renamed from: k.f$a */
    final class a<T> implements Iterator<T> {

        /* renamed from: c */
        final int f12274c;

        /* renamed from: f */
        int f12275f;

        /* renamed from: g */
        int f12276g;

        /* renamed from: h */
        boolean f12277h = false;

        a(int i6) {
            this.f12274c = i6;
            this.f12275f = AbstractC2612f.this.mo13823d();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f12276g < this.f12275f;
        }

        @Override // java.util.Iterator
        public T next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            T t5 = (T) AbstractC2612f.this.mo13821b(this.f12276g, this.f12274c);
            this.f12276g++;
            this.f12277h = true;
            return t5;
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.f12277h) {
                throw new IllegalStateException();
            }
            int i6 = this.f12276g - 1;
            this.f12276g = i6;
            this.f12275f--;
            this.f12277h = false;
            AbstractC2612f.this.mo13827h(i6);
        }
    }

    /* renamed from: k.f$b */
    final class b implements Set<Map.Entry<K, V>> {
        b() {
        }

        @Override // java.util.Set, java.util.Collection
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean add(Map.Entry<K, V> entry) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean addAll(Collection<? extends Map.Entry<K, V>> collection) {
            int mo13823d = AbstractC2612f.this.mo13823d();
            for (Map.Entry<K, V> entry : collection) {
                AbstractC2612f.this.mo13826g(entry.getKey(), entry.getValue());
            }
            return mo13823d != AbstractC2612f.this.mo13823d();
        }

        @Override // java.util.Set, java.util.Collection
        public void clear() {
            AbstractC2612f.this.mo13820a();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            int mo13824e = AbstractC2612f.this.mo13824e(entry.getKey());
            if (mo13824e < 0) {
                return false;
            }
            return C2609c.m13839c(AbstractC2612f.this.mo13821b(mo13824e, 1), entry.getValue());
        }

        @Override // java.util.Set, java.util.Collection
        public boolean containsAll(Collection<?> collection) {
            Iterator<?> it = collection.iterator();
            while (it.hasNext()) {
                if (!contains(it.next())) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean equals(Object obj) {
            return AbstractC2612f.m13864k(this, obj);
        }

        @Override // java.util.Set, java.util.Collection
        public int hashCode() {
            int i6 = 0;
            for (int mo13823d = AbstractC2612f.this.mo13823d() - 1; mo13823d >= 0; mo13823d--) {
                Object mo13821b = AbstractC2612f.this.mo13821b(mo13823d, 0);
                Object mo13821b2 = AbstractC2612f.this.mo13821b(mo13823d, 1);
                i6 += (mo13821b == null ? 0 : mo13821b.hashCode()) ^ (mo13821b2 == null ? 0 : mo13821b2.hashCode());
            }
            return i6;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean isEmpty() {
            return AbstractC2612f.this.mo13823d() == 0;
        }

        @Override // java.util.Set, java.util.Collection, java.lang.Iterable
        public Iterator<Map.Entry<K, V>> iterator() {
            return new d();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean remove(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public int size() {
            return AbstractC2612f.this.mo13823d();
        }

        @Override // java.util.Set, java.util.Collection
        public Object[] toArray() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            throw new UnsupportedOperationException();
        }
    }

    /* renamed from: k.f$c */
    final class c implements Set<K> {
        c() {
        }

        @Override // java.util.Set, java.util.Collection
        public boolean add(K k6) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean addAll(Collection<? extends K> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public void clear() {
            AbstractC2612f.this.mo13820a();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean contains(Object obj) {
            return AbstractC2612f.this.mo13824e(obj) >= 0;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean containsAll(Collection<?> collection) {
            return AbstractC2612f.m13863j(AbstractC2612f.this.mo13822c(), collection);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean equals(Object obj) {
            return AbstractC2612f.m13864k(this, obj);
        }

        @Override // java.util.Set, java.util.Collection
        public int hashCode() {
            int i6 = 0;
            for (int mo13823d = AbstractC2612f.this.mo13823d() - 1; mo13823d >= 0; mo13823d--) {
                Object mo13821b = AbstractC2612f.this.mo13821b(mo13823d, 0);
                i6 += mo13821b == null ? 0 : mo13821b.hashCode();
            }
            return i6;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean isEmpty() {
            return AbstractC2612f.this.mo13823d() == 0;
        }

        @Override // java.util.Set, java.util.Collection, java.lang.Iterable
        public Iterator<K> iterator() {
            return new a(0);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean remove(Object obj) {
            int mo13824e = AbstractC2612f.this.mo13824e(obj);
            if (mo13824e < 0) {
                return false;
            }
            AbstractC2612f.this.mo13827h(mo13824e);
            return true;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            return AbstractC2612f.m13865o(AbstractC2612f.this.mo13822c(), collection);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            return AbstractC2612f.m13866p(AbstractC2612f.this.mo13822c(), collection);
        }

        @Override // java.util.Set, java.util.Collection
        public int size() {
            return AbstractC2612f.this.mo13823d();
        }

        @Override // java.util.Set, java.util.Collection
        public Object[] toArray() {
            return AbstractC2612f.this.m13870q(0);
        }

        @Override // java.util.Set, java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            return (T[]) AbstractC2612f.this.m13871r(tArr, 0);
        }
    }

    /* renamed from: k.f$d */
    final class d implements Iterator<Map.Entry<K, V>>, Map.Entry<K, V> {

        /* renamed from: c */
        int f12281c;

        /* renamed from: g */
        boolean f12283g = false;

        /* renamed from: f */
        int f12282f = -1;

        d() {
            this.f12281c = AbstractC2612f.this.mo13823d() - 1;
        }

        @Override // java.util.Iterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            this.f12282f++;
            this.f12283g = true;
            return this;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (!this.f12283g) {
                throw new IllegalStateException("This container does not support retaining Map.Entry objects");
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return C2609c.m13839c(entry.getKey(), AbstractC2612f.this.mo13821b(this.f12282f, 0)) && C2609c.m13839c(entry.getValue(), AbstractC2612f.this.mo13821b(this.f12282f, 1));
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            if (this.f12283g) {
                return (K) AbstractC2612f.this.mo13821b(this.f12282f, 0);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            if (this.f12283g) {
                return (V) AbstractC2612f.this.mo13821b(this.f12282f, 1);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f12282f < this.f12281c;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            if (!this.f12283g) {
                throw new IllegalStateException("This container does not support retaining Map.Entry objects");
            }
            Object mo13821b = AbstractC2612f.this.mo13821b(this.f12282f, 0);
            Object mo13821b2 = AbstractC2612f.this.mo13821b(this.f12282f, 1);
            return (mo13821b == null ? 0 : mo13821b.hashCode()) ^ (mo13821b2 != null ? mo13821b2.hashCode() : 0);
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.f12283g) {
                throw new IllegalStateException();
            }
            AbstractC2612f.this.mo13827h(this.f12282f);
            this.f12282f--;
            this.f12281c--;
            this.f12283g = false;
        }

        @Override // java.util.Map.Entry
        public V setValue(V v5) {
            if (this.f12283g) {
                return (V) AbstractC2612f.this.mo13828i(this.f12282f, v5);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        public String toString() {
            return getKey() + "=" + getValue();
        }
    }

    /* renamed from: k.f$e */
    final class e implements Collection<V> {
        e() {
        }

        @Override // java.util.Collection
        public boolean add(V v5) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Collection
        public boolean addAll(Collection<? extends V> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Collection
        public void clear() {
            AbstractC2612f.this.mo13820a();
        }

        @Override // java.util.Collection
        public boolean contains(Object obj) {
            return AbstractC2612f.this.mo13825f(obj) >= 0;
        }

        @Override // java.util.Collection
        public boolean containsAll(Collection<?> collection) {
            Iterator<?> it = collection.iterator();
            while (it.hasNext()) {
                if (!contains(it.next())) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            return AbstractC2612f.this.mo13823d() == 0;
        }

        @Override // java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return new a(1);
        }

        @Override // java.util.Collection
        public boolean remove(Object obj) {
            int mo13825f = AbstractC2612f.this.mo13825f(obj);
            if (mo13825f < 0) {
                return false;
            }
            AbstractC2612f.this.mo13827h(mo13825f);
            return true;
        }

        @Override // java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            int mo13823d = AbstractC2612f.this.mo13823d();
            int i6 = 0;
            boolean z5 = false;
            while (i6 < mo13823d) {
                if (collection.contains(AbstractC2612f.this.mo13821b(i6, 1))) {
                    AbstractC2612f.this.mo13827h(i6);
                    i6--;
                    mo13823d--;
                    z5 = true;
                }
                i6++;
            }
            return z5;
        }

        @Override // java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            int mo13823d = AbstractC2612f.this.mo13823d();
            int i6 = 0;
            boolean z5 = false;
            while (i6 < mo13823d) {
                if (!collection.contains(AbstractC2612f.this.mo13821b(i6, 1))) {
                    AbstractC2612f.this.mo13827h(i6);
                    i6--;
                    mo13823d--;
                    z5 = true;
                }
                i6++;
            }
            return z5;
        }

        @Override // java.util.Collection
        public int size() {
            return AbstractC2612f.this.mo13823d();
        }

        @Override // java.util.Collection
        public Object[] toArray() {
            return AbstractC2612f.this.m13870q(1);
        }

        @Override // java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            return (T[]) AbstractC2612f.this.m13871r(tArr, 1);
        }
    }

    AbstractC2612f() {
    }

    /* renamed from: j */
    public static <K, V> boolean m13863j(Map<K, V> map, Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            if (!map.containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: k */
    public static <T> boolean m13864k(Set<T> set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set2 = (Set) obj;
            try {
                if (set.size() == set2.size()) {
                    if (set.containsAll(set2)) {
                        return true;
                    }
                }
                return false;
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    /* renamed from: o */
    public static <K, V> boolean m13865o(Map<K, V> map, Collection<?> collection) {
        int size = map.size();
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            map.remove(it.next());
        }
        return size != map.size();
    }

    /* renamed from: p */
    public static <K, V> boolean m13866p(Map<K, V> map, Collection<?> collection) {
        int size = map.size();
        Iterator<K> it = map.keySet().iterator();
        while (it.hasNext()) {
            if (!collection.contains(it.next())) {
                it.remove();
            }
        }
        return size != map.size();
    }

    /* renamed from: a */
    protected abstract void mo13820a();

    /* renamed from: b */
    protected abstract Object mo13821b(int i6, int i7);

    /* renamed from: c */
    protected abstract Map<K, V> mo13822c();

    /* renamed from: d */
    protected abstract int mo13823d();

    /* renamed from: e */
    protected abstract int mo13824e(Object obj);

    /* renamed from: f */
    protected abstract int mo13825f(Object obj);

    /* renamed from: g */
    protected abstract void mo13826g(K k6, V v5);

    /* renamed from: h */
    protected abstract void mo13827h(int i6);

    /* renamed from: i */
    protected abstract V mo13828i(int i6, V v5);

    /* renamed from: l */
    public Set<Map.Entry<K, V>> m13867l() {
        if (this.f12271a == null) {
            this.f12271a = new b();
        }
        return this.f12271a;
    }

    /* renamed from: m */
    public Set<K> m13868m() {
        if (this.f12272b == null) {
            this.f12272b = new c();
        }
        return this.f12272b;
    }

    /* renamed from: n */
    public Collection<V> m13869n() {
        if (this.f12273c == null) {
            this.f12273c = new e();
        }
        return this.f12273c;
    }

    /* renamed from: q */
    public Object[] m13870q(int i6) {
        int mo13823d = mo13823d();
        Object[] objArr = new Object[mo13823d];
        for (int i7 = 0; i7 < mo13823d; i7++) {
            objArr[i7] = mo13821b(i7, i6);
        }
        return objArr;
    }

    /* renamed from: r */
    public <T> T[] m13871r(T[] tArr, int i6) {
        int mo13823d = mo13823d();
        if (tArr.length < mo13823d) {
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), mo13823d));
        }
        for (int i7 = 0; i7 < mo13823d; i7++) {
            tArr[i7] = mo13821b(i7, i6);
        }
        if (tArr.length > mo13823d) {
            tArr[mo13823d] = null;
        }
        return tArr;
    }
}
