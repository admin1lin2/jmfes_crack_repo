package com.google.gson.internal;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* loaded from: classes.dex */
public final class LinkedTreeMap<K, V> extends AbstractMap<K, V> implements Serializable {
    static final /* synthetic */ boolean $assertionsDisabled = false;

    /* renamed from: c */
    private static final Comparator<Comparable> f9089c = new C1912a();
    Comparator<? super K> comparator;
    private LinkedTreeMap<K, V>.C1913b entrySet;
    final C1916e<K, V> header;
    private LinkedTreeMap<K, V>.C1914c keySet;
    int modCount;
    C1916e<K, V> root;
    int size;

    /* renamed from: com.google.gson.internal.LinkedTreeMap$a */
    static class C1912a implements Comparator<Comparable> {
        C1912a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Comparable comparable, Comparable comparable2) {
            return comparable.compareTo(comparable2);
        }
    }

    /* renamed from: com.google.gson.internal.LinkedTreeMap$b */
    class C1913b extends AbstractSet<Map.Entry<K, V>> {

        /* renamed from: com.google.gson.internal.LinkedTreeMap$b$a */
        class a extends LinkedTreeMap<K, V>.AbstractC1915d<Map.Entry<K, V>> {
            a() {
                super();
            }

            @Override // java.util.Iterator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Map.Entry<K, V> next() {
                return m11085a();
            }
        }

        C1913b() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            LinkedTreeMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return (obj instanceof Map.Entry) && LinkedTreeMap.this.findByEntry((Map.Entry) obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            C1916e<K, V> findByEntry;
            if (!(obj instanceof Map.Entry) || (findByEntry = LinkedTreeMap.this.findByEntry((Map.Entry) obj)) == null) {
                return false;
            }
            LinkedTreeMap.this.removeInternal(findByEntry, true);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return LinkedTreeMap.this.size;
        }
    }

    /* renamed from: com.google.gson.internal.LinkedTreeMap$c */
    final class C1914c extends AbstractSet<K> {

        /* renamed from: com.google.gson.internal.LinkedTreeMap$c$a */
        class a extends LinkedTreeMap<K, V>.AbstractC1915d<K> {
            a() {
                super();
            }

            @Override // java.util.Iterator
            public K next() {
                return m11085a().f9103j;
            }
        }

        C1914c() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            LinkedTreeMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return LinkedTreeMap.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return LinkedTreeMap.this.removeInternalByKey(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return LinkedTreeMap.this.size;
        }
    }

    /* renamed from: com.google.gson.internal.LinkedTreeMap$d */
    private abstract class AbstractC1915d<T> implements Iterator<T> {

        /* renamed from: c */
        C1916e<K, V> f9094c;

        /* renamed from: f */
        C1916e<K, V> f9095f = null;

        /* renamed from: g */
        int f9096g;

        AbstractC1915d() {
            this.f9094c = LinkedTreeMap.this.header.f9101h;
            this.f9096g = LinkedTreeMap.this.modCount;
        }

        /* renamed from: a */
        final C1916e<K, V> m11085a() {
            C1916e<K, V> c1916e = this.f9094c;
            LinkedTreeMap linkedTreeMap = LinkedTreeMap.this;
            if (c1916e == linkedTreeMap.header) {
                throw new NoSuchElementException();
            }
            if (linkedTreeMap.modCount != this.f9096g) {
                throw new ConcurrentModificationException();
            }
            this.f9094c = c1916e.f9101h;
            this.f9095f = c1916e;
            return c1916e;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f9094c != LinkedTreeMap.this.header;
        }

        @Override // java.util.Iterator
        public final void remove() {
            C1916e<K, V> c1916e = this.f9095f;
            if (c1916e == null) {
                throw new IllegalStateException();
            }
            LinkedTreeMap.this.removeInternal(c1916e, true);
            this.f9095f = null;
            this.f9096g = LinkedTreeMap.this.modCount;
        }
    }

    /* renamed from: com.google.gson.internal.LinkedTreeMap$e */
    static final class C1916e<K, V> implements Map.Entry<K, V> {

        /* renamed from: c */
        C1916e<K, V> f9098c;

        /* renamed from: f */
        C1916e<K, V> f9099f;

        /* renamed from: g */
        C1916e<K, V> f9100g;

        /* renamed from: h */
        C1916e<K, V> f9101h;

        /* renamed from: i */
        C1916e<K, V> f9102i;

        /* renamed from: j */
        final K f9103j;

        /* renamed from: k */
        V f9104k;

        /* renamed from: l */
        int f9105l;

        C1916e() {
            this.f9103j = null;
            this.f9102i = this;
            this.f9101h = this;
        }

        C1916e(C1916e<K, V> c1916e, K k6, C1916e<K, V> c1916e2, C1916e<K, V> c1916e3) {
            this.f9098c = c1916e;
            this.f9103j = k6;
            this.f9105l = 1;
            this.f9101h = c1916e2;
            this.f9102i = c1916e3;
            c1916e3.f9101h = this;
            c1916e2.f9102i = this;
        }

        /* renamed from: a */
        public C1916e<K, V> m11086a() {
            C1916e<K, V> c1916e = this;
            for (C1916e<K, V> c1916e2 = this.f9099f; c1916e2 != null; c1916e2 = c1916e2.f9099f) {
                c1916e = c1916e2;
            }
            return c1916e;
        }

        /* renamed from: b */
        public C1916e<K, V> m11087b() {
            C1916e<K, V> c1916e = this;
            for (C1916e<K, V> c1916e2 = this.f9100g; c1916e2 != null; c1916e2 = c1916e2.f9100g) {
                c1916e = c1916e2;
            }
            return c1916e;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            K k6 = this.f9103j;
            if (k6 == null) {
                if (entry.getKey() != null) {
                    return false;
                }
            } else if (!k6.equals(entry.getKey())) {
                return false;
            }
            V v5 = this.f9104k;
            Object value = entry.getValue();
            if (v5 == null) {
                if (value != null) {
                    return false;
                }
            } else if (!v5.equals(value)) {
                return false;
            }
            return true;
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.f9103j;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f9104k;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            K k6 = this.f9103j;
            int hashCode = k6 == null ? 0 : k6.hashCode();
            V v5 = this.f9104k;
            return hashCode ^ (v5 != null ? v5.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public V setValue(V v5) {
            V v6 = this.f9104k;
            this.f9104k = v5;
            return v6;
        }

        public String toString() {
            return this.f9103j + "=" + this.f9104k;
        }
    }

    public LinkedTreeMap() {
        this(f9089c);
    }

    public LinkedTreeMap(Comparator<? super K> comparator) {
        this.size = 0;
        this.modCount = 0;
        this.header = new C1916e<>();
        this.comparator = comparator == null ? f9089c : comparator;
    }

    /* renamed from: a */
    private boolean m11078a(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    /* renamed from: b */
    private void m11079b(C1916e<K, V> c1916e, boolean z5) {
        while (c1916e != null) {
            C1916e<K, V> c1916e2 = c1916e.f9099f;
            C1916e<K, V> c1916e3 = c1916e.f9100g;
            int i6 = c1916e2 != null ? c1916e2.f9105l : 0;
            int i7 = c1916e3 != null ? c1916e3.f9105l : 0;
            int i8 = i6 - i7;
            if (i8 == -2) {
                C1916e<K, V> c1916e4 = c1916e3.f9099f;
                C1916e<K, V> c1916e5 = c1916e3.f9100g;
                int i9 = (c1916e4 != null ? c1916e4.f9105l : 0) - (c1916e5 != null ? c1916e5.f9105l : 0);
                if (i9 != -1 && (i9 != 0 || z5)) {
                    m11082e(c1916e3);
                }
                m11081d(c1916e);
                if (z5) {
                    return;
                }
            } else if (i8 == 2) {
                C1916e<K, V> c1916e6 = c1916e2.f9099f;
                C1916e<K, V> c1916e7 = c1916e2.f9100g;
                int i10 = (c1916e6 != null ? c1916e6.f9105l : 0) - (c1916e7 != null ? c1916e7.f9105l : 0);
                if (i10 != 1 && (i10 != 0 || z5)) {
                    m11081d(c1916e2);
                }
                m11082e(c1916e);
                if (z5) {
                    return;
                }
            } else if (i8 == 0) {
                c1916e.f9105l = i6 + 1;
                if (z5) {
                    return;
                }
            } else {
                c1916e.f9105l = Math.max(i6, i7) + 1;
                if (!z5) {
                    return;
                }
            }
            c1916e = c1916e.f9098c;
        }
    }

    /* renamed from: c */
    private void m11080c(C1916e<K, V> c1916e, C1916e<K, V> c1916e2) {
        C1916e<K, V> c1916e3 = c1916e.f9098c;
        c1916e.f9098c = null;
        if (c1916e2 != null) {
            c1916e2.f9098c = c1916e3;
        }
        if (c1916e3 == null) {
            this.root = c1916e2;
        } else if (c1916e3.f9099f == c1916e) {
            c1916e3.f9099f = c1916e2;
        } else {
            c1916e3.f9100g = c1916e2;
        }
    }

    /* renamed from: d */
    private void m11081d(C1916e<K, V> c1916e) {
        C1916e<K, V> c1916e2 = c1916e.f9099f;
        C1916e<K, V> c1916e3 = c1916e.f9100g;
        C1916e<K, V> c1916e4 = c1916e3.f9099f;
        C1916e<K, V> c1916e5 = c1916e3.f9100g;
        c1916e.f9100g = c1916e4;
        if (c1916e4 != null) {
            c1916e4.f9098c = c1916e;
        }
        m11080c(c1916e, c1916e3);
        c1916e3.f9099f = c1916e;
        c1916e.f9098c = c1916e3;
        int max = Math.max(c1916e2 != null ? c1916e2.f9105l : 0, c1916e4 != null ? c1916e4.f9105l : 0) + 1;
        c1916e.f9105l = max;
        c1916e3.f9105l = Math.max(max, c1916e5 != null ? c1916e5.f9105l : 0) + 1;
    }

    /* renamed from: e */
    private void m11082e(C1916e<K, V> c1916e) {
        C1916e<K, V> c1916e2 = c1916e.f9099f;
        C1916e<K, V> c1916e3 = c1916e.f9100g;
        C1916e<K, V> c1916e4 = c1916e2.f9099f;
        C1916e<K, V> c1916e5 = c1916e2.f9100g;
        c1916e.f9099f = c1916e5;
        if (c1916e5 != null) {
            c1916e5.f9098c = c1916e;
        }
        m11080c(c1916e, c1916e2);
        c1916e2.f9100g = c1916e;
        c1916e.f9098c = c1916e2;
        int max = Math.max(c1916e3 != null ? c1916e3.f9105l : 0, c1916e5 != null ? c1916e5.f9105l : 0) + 1;
        c1916e.f9105l = max;
        c1916e2.f9105l = Math.max(max, c1916e4 != null ? c1916e4.f9105l : 0) + 1;
    }

    private Object writeReplace() {
        return new LinkedHashMap(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this.root = null;
        this.size = 0;
        this.modCount++;
        C1916e<K, V> c1916e = this.header;
        c1916e.f9102i = c1916e;
        c1916e.f9101h = c1916e;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return findByObject(obj) != null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        LinkedTreeMap<K, V>.C1913b c1913b = this.entrySet;
        if (c1913b != null) {
            return c1913b;
        }
        LinkedTreeMap<K, V>.C1913b c1913b2 = new C1913b();
        this.entrySet = c1913b2;
        return c1913b2;
    }

    C1916e<K, V> find(K k6, boolean z5) {
        int i6;
        C1916e<K, V> c1916e;
        Comparator<? super K> comparator = this.comparator;
        C1916e<K, V> c1916e2 = this.root;
        if (c1916e2 != null) {
            Comparable comparable = comparator == f9089c ? (Comparable) k6 : null;
            while (true) {
                K k7 = c1916e2.f9103j;
                i6 = comparable != null ? comparable.compareTo(k7) : comparator.compare(k6, k7);
                if (i6 == 0) {
                    return c1916e2;
                }
                C1916e<K, V> c1916e3 = i6 < 0 ? c1916e2.f9099f : c1916e2.f9100g;
                if (c1916e3 == null) {
                    break;
                }
                c1916e2 = c1916e3;
            }
        } else {
            i6 = 0;
        }
        if (!z5) {
            return null;
        }
        C1916e<K, V> c1916e4 = this.header;
        if (c1916e2 != null) {
            c1916e = new C1916e<>(c1916e2, k6, c1916e4, c1916e4.f9102i);
            if (i6 < 0) {
                c1916e2.f9099f = c1916e;
            } else {
                c1916e2.f9100g = c1916e;
            }
            m11079b(c1916e2, true);
        } else {
            if (comparator == f9089c && !(k6 instanceof Comparable)) {
                throw new ClassCastException(k6.getClass().getName() + " is not Comparable");
            }
            c1916e = new C1916e<>(c1916e2, k6, c1916e4, c1916e4.f9102i);
            this.root = c1916e;
        }
        this.size++;
        this.modCount++;
        return c1916e;
    }

    C1916e<K, V> findByEntry(Map.Entry<?, ?> entry) {
        C1916e<K, V> findByObject = findByObject(entry.getKey());
        if (findByObject != null && m11078a(findByObject.f9104k, entry.getValue())) {
            return findByObject;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    C1916e<K, V> findByObject(Object obj) {
        if (obj == 0) {
            return null;
        }
        try {
            return find(obj, false);
        } catch (ClassCastException unused) {
            return null;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        C1916e<K, V> findByObject = findByObject(obj);
        if (findByObject != null) {
            return findByObject.f9104k;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        LinkedTreeMap<K, V>.C1914c c1914c = this.keySet;
        if (c1914c != null) {
            return c1914c;
        }
        LinkedTreeMap<K, V>.C1914c c1914c2 = new C1914c();
        this.keySet = c1914c2;
        return c1914c2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k6, V v5) {
        if (k6 == null) {
            throw new NullPointerException("key == null");
        }
        C1916e<K, V> find = find(k6, true);
        V v6 = find.f9104k;
        find.f9104k = v5;
        return v6;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        C1916e<K, V> removeInternalByKey = removeInternalByKey(obj);
        if (removeInternalByKey != null) {
            return removeInternalByKey.f9104k;
        }
        return null;
    }

    void removeInternal(C1916e<K, V> c1916e, boolean z5) {
        int i6;
        if (z5) {
            C1916e<K, V> c1916e2 = c1916e.f9102i;
            c1916e2.f9101h = c1916e.f9101h;
            c1916e.f9101h.f9102i = c1916e2;
        }
        C1916e<K, V> c1916e3 = c1916e.f9099f;
        C1916e<K, V> c1916e4 = c1916e.f9100g;
        C1916e<K, V> c1916e5 = c1916e.f9098c;
        int i7 = 0;
        if (c1916e3 == null || c1916e4 == null) {
            if (c1916e3 != null) {
                m11080c(c1916e, c1916e3);
                c1916e.f9099f = null;
            } else if (c1916e4 != null) {
                m11080c(c1916e, c1916e4);
                c1916e.f9100g = null;
            } else {
                m11080c(c1916e, null);
            }
            m11079b(c1916e5, false);
            this.size--;
            this.modCount++;
            return;
        }
        C1916e<K, V> m11087b = c1916e3.f9105l > c1916e4.f9105l ? c1916e3.m11087b() : c1916e4.m11086a();
        removeInternal(m11087b, false);
        C1916e<K, V> c1916e6 = c1916e.f9099f;
        if (c1916e6 != null) {
            i6 = c1916e6.f9105l;
            m11087b.f9099f = c1916e6;
            c1916e6.f9098c = m11087b;
            c1916e.f9099f = null;
        } else {
            i6 = 0;
        }
        C1916e<K, V> c1916e7 = c1916e.f9100g;
        if (c1916e7 != null) {
            i7 = c1916e7.f9105l;
            m11087b.f9100g = c1916e7;
            c1916e7.f9098c = m11087b;
            c1916e.f9100g = null;
        }
        m11087b.f9105l = Math.max(i6, i7) + 1;
        m11080c(c1916e, m11087b);
    }

    C1916e<K, V> removeInternalByKey(Object obj) {
        C1916e<K, V> findByObject = findByObject(obj);
        if (findByObject != null) {
            removeInternal(findByObject, true);
        }
        return findByObject;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.size;
    }
}
