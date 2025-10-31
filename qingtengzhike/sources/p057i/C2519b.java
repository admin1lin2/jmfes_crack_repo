package p057i;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* renamed from: i.b */
/* loaded from: classes.dex */
public class C2519b<K, V> implements Iterable<Map.Entry<K, V>> {

    /* renamed from: c */
    c<K, V> f11930c;

    /* renamed from: f */
    private c<K, V> f11931f;

    /* renamed from: g */
    private WeakHashMap<f<K, V>, Boolean> f11932g = new WeakHashMap<>();

    /* renamed from: h */
    private int f11933h = 0;

    /* renamed from: i.b$a */
    static class a<K, V> extends e<K, V> {
        a(c<K, V> cVar, c<K, V> cVar2) {
            super(cVar, cVar2);
        }

        @Override // p057i.C2519b.e
        /* renamed from: b */
        c<K, V> mo13408b(c<K, V> cVar) {
            return cVar.f11937h;
        }

        @Override // p057i.C2519b.e
        /* renamed from: c */
        c<K, V> mo13409c(c<K, V> cVar) {
            return cVar.f11936g;
        }
    }

    /* renamed from: i.b$b */
    private static class b<K, V> extends e<K, V> {
        b(c<K, V> cVar, c<K, V> cVar2) {
            super(cVar, cVar2);
        }

        @Override // p057i.C2519b.e
        /* renamed from: b */
        c<K, V> mo13408b(c<K, V> cVar) {
            return cVar.f11936g;
        }

        @Override // p057i.C2519b.e
        /* renamed from: c */
        c<K, V> mo13409c(c<K, V> cVar) {
            return cVar.f11937h;
        }
    }

    /* renamed from: i.b$c */
    static class c<K, V> implements Map.Entry<K, V> {

        /* renamed from: c */
        final K f11934c;

        /* renamed from: f */
        final V f11935f;

        /* renamed from: g */
        c<K, V> f11936g;

        /* renamed from: h */
        c<K, V> f11937h;

        c(K k6, V v5) {
            this.f11934c = k6;
            this.f11935f = v5;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f11934c.equals(cVar.f11934c) && this.f11935f.equals(cVar.f11935f);
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.f11934c;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f11935f;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return this.f11934c.hashCode() ^ this.f11935f.hashCode();
        }

        @Override // java.util.Map.Entry
        public V setValue(V v5) {
            throw new UnsupportedOperationException("An entry modification is not supported");
        }

        public String toString() {
            return this.f11934c + "=" + this.f11935f;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i.b$d */
    public class d implements Iterator<Map.Entry<K, V>>, f<K, V> {

        /* renamed from: c */
        private c<K, V> f11938c;

        /* renamed from: f */
        private boolean f11939f = true;

        d() {
        }

        @Override // p057i.C2519b.f
        /* renamed from: a */
        public void mo13410a(c<K, V> cVar) {
            c<K, V> cVar2 = this.f11938c;
            if (cVar == cVar2) {
                c<K, V> cVar3 = cVar2.f11937h;
                this.f11938c = cVar3;
                this.f11939f = cVar3 == null;
            }
        }

        @Override // java.util.Iterator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            c<K, V> cVar;
            if (this.f11939f) {
                this.f11939f = false;
                cVar = C2519b.this.f11930c;
            } else {
                c<K, V> cVar2 = this.f11938c;
                cVar = cVar2 != null ? cVar2.f11936g : null;
            }
            this.f11938c = cVar;
            return this.f11938c;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f11939f) {
                return C2519b.this.f11930c != null;
            }
            c<K, V> cVar = this.f11938c;
            return (cVar == null || cVar.f11936g == null) ? false : true;
        }
    }

    /* renamed from: i.b$e */
    private static abstract class e<K, V> implements Iterator<Map.Entry<K, V>>, f<K, V> {

        /* renamed from: c */
        c<K, V> f11941c;

        /* renamed from: f */
        c<K, V> f11942f;

        e(c<K, V> cVar, c<K, V> cVar2) {
            this.f11941c = cVar2;
            this.f11942f = cVar;
        }

        /* renamed from: e */
        private c<K, V> m13412e() {
            c<K, V> cVar = this.f11942f;
            c<K, V> cVar2 = this.f11941c;
            if (cVar == cVar2 || cVar2 == null) {
                return null;
            }
            return mo13409c(cVar);
        }

        @Override // p057i.C2519b.f
        /* renamed from: a */
        public void mo13410a(c<K, V> cVar) {
            if (this.f11941c == cVar && cVar == this.f11942f) {
                this.f11942f = null;
                this.f11941c = null;
            }
            c<K, V> cVar2 = this.f11941c;
            if (cVar2 == cVar) {
                this.f11941c = mo13408b(cVar2);
            }
            if (this.f11942f == cVar) {
                this.f11942f = m13412e();
            }
        }

        /* renamed from: b */
        abstract c<K, V> mo13408b(c<K, V> cVar);

        /* renamed from: c */
        abstract c<K, V> mo13409c(c<K, V> cVar);

        @Override // java.util.Iterator
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            c<K, V> cVar = this.f11942f;
            this.f11942f = m13412e();
            return cVar;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f11942f != null;
        }
    }

    /* renamed from: i.b$f */
    interface f<K, V> {
        /* renamed from: a */
        void mo13410a(c<K, V> cVar);
    }

    /* renamed from: a */
    public Map.Entry<K, V> m13404a() {
        return this.f11930c;
    }

    /* renamed from: b */
    protected c<K, V> mo13400b(K k6) {
        c<K, V> cVar = this.f11930c;
        while (cVar != null && !cVar.f11934c.equals(k6)) {
            cVar = cVar.f11936g;
        }
        return cVar;
    }

    /* renamed from: c */
    public C2519b<K, V>.d m13405c() {
        C2519b<K, V>.d dVar = new d();
        this.f11932g.put(dVar, Boolean.FALSE);
        return dVar;
    }

    /* renamed from: d */
    public Map.Entry<K, V> m13406d() {
        return this.f11931f;
    }

    public Iterator<Map.Entry<K, V>> descendingIterator() {
        b bVar = new b(this.f11931f, this.f11930c);
        this.f11932g.put(bVar, Boolean.FALSE);
        return bVar;
    }

    /* renamed from: e */
    protected c<K, V> m13407e(K k6, V v5) {
        c<K, V> cVar = new c<>(k6, v5);
        this.f11933h++;
        c<K, V> cVar2 = this.f11931f;
        if (cVar2 == null) {
            this.f11930c = cVar;
        } else {
            cVar2.f11936g = cVar;
            cVar.f11937h = cVar2;
        }
        this.f11931f = cVar;
        return cVar;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2519b)) {
            return false;
        }
        C2519b c2519b = (C2519b) obj;
        if (size() != c2519b.size()) {
            return false;
        }
        Iterator<Map.Entry<K, V>> it = iterator();
        Iterator<Map.Entry<K, V>> it2 = c2519b.iterator();
        while (it.hasNext() && it2.hasNext()) {
            Map.Entry<K, V> next = it.next();
            Map.Entry<K, V> next2 = it2.next();
            if ((next == null && next2 != null) || (next != null && !next.equals(next2))) {
                return false;
            }
        }
        return (it.hasNext() || it2.hasNext()) ? false : true;
    }

    /* renamed from: f */
    public V mo13401f(K k6, V v5) {
        c<K, V> mo13400b = mo13400b(k6);
        if (mo13400b != null) {
            return mo13400b.f11935f;
        }
        m13407e(k6, v5);
        return null;
    }

    /* renamed from: g */
    public V mo13402g(K k6) {
        c<K, V> mo13400b = mo13400b(k6);
        if (mo13400b == null) {
            return null;
        }
        this.f11933h--;
        if (!this.f11932g.isEmpty()) {
            Iterator<f<K, V>> it = this.f11932g.keySet().iterator();
            while (it.hasNext()) {
                it.next().mo13410a(mo13400b);
            }
        }
        c<K, V> cVar = mo13400b.f11937h;
        c<K, V> cVar2 = mo13400b.f11936g;
        if (cVar != null) {
            cVar.f11936g = cVar2;
        } else {
            this.f11930c = cVar2;
        }
        c<K, V> cVar3 = mo13400b.f11936g;
        if (cVar3 != null) {
            cVar3.f11937h = cVar;
        } else {
            this.f11931f = cVar;
        }
        mo13400b.f11936g = null;
        mo13400b.f11937h = null;
        return mo13400b.f11935f;
    }

    public int hashCode() {
        Iterator<Map.Entry<K, V>> it = iterator();
        int i6 = 0;
        while (it.hasNext()) {
            i6 += it.next().hashCode();
        }
        return i6;
    }

    @Override // java.lang.Iterable
    public Iterator<Map.Entry<K, V>> iterator() {
        a aVar = new a(this.f11930c, this.f11931f);
        this.f11932g.put(aVar, Boolean.FALSE);
        return aVar;
    }

    public int size() {
        return this.f11933h;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        Iterator<Map.Entry<K, V>> it = iterator();
        while (it.hasNext()) {
            sb.append(it.next().toString());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}
