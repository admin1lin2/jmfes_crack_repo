package p071k;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* renamed from: k.a */
/* loaded from: classes.dex */
public class C2607a<K, V> extends C2613g<K, V> implements Map<K, V> {

    /* renamed from: l */
    AbstractC2612f<K, V> f12242l;

    /* renamed from: k.a$a */
    class a extends AbstractC2612f<K, V> {
        a() {
        }

        @Override // p071k.AbstractC2612f
        /* renamed from: a */
        protected void mo13820a() {
            C2607a.this.clear();
        }

        @Override // p071k.AbstractC2612f
        /* renamed from: b */
        protected Object mo13821b(int i6, int i7) {
            return C2607a.this.f12291f[(i6 << 1) + i7];
        }

        @Override // p071k.AbstractC2612f
        /* renamed from: c */
        protected Map<K, V> mo13822c() {
            return C2607a.this;
        }

        @Override // p071k.AbstractC2612f
        /* renamed from: d */
        protected int mo13823d() {
            return C2607a.this.f12292g;
        }

        @Override // p071k.AbstractC2612f
        /* renamed from: e */
        protected int mo13824e(Object obj) {
            return C2607a.this.m13879f(obj);
        }

        @Override // p071k.AbstractC2612f
        /* renamed from: f */
        protected int mo13825f(Object obj) {
            return C2607a.this.m13881h(obj);
        }

        @Override // p071k.AbstractC2612f
        /* renamed from: g */
        protected void mo13826g(K k6, V v5) {
            C2607a.this.put(k6, v5);
        }

        @Override // p071k.AbstractC2612f
        /* renamed from: h */
        protected void mo13827h(int i6) {
            C2607a.this.mo13884k(i6);
        }

        @Override // p071k.AbstractC2612f
        /* renamed from: i */
        protected V mo13828i(int i6, V v5) {
            return C2607a.this.mo13885l(i6, v5);
        }
    }

    public C2607a() {
    }

    public C2607a(int i6) {
        super(i6);
    }

    public C2607a(C2613g c2613g) {
        super(c2613g);
    }

    /* renamed from: n */
    private AbstractC2612f<K, V> m13818n() {
        if (this.f12242l == null) {
            this.f12242l = new a();
        }
        return this.f12242l;
    }

    @Override // java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        return m13818n().m13867l();
    }

    @Override // java.util.Map
    public Set<K> keySet() {
        return m13818n().m13868m();
    }

    /* renamed from: o */
    public boolean m13819o(Collection<?> collection) {
        return AbstractC2612f.m13866p(this, collection);
    }

    @Override // java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        m13877c(this.f12292g + map.size());
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public Collection<V> values() {
        return m13818n().m13869n();
    }
}
