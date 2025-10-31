package p057i;

import java.util.HashMap;
import java.util.Map;
import p057i.C2519b;

/* renamed from: i.a */
/* loaded from: classes.dex */
public class C2518a<K, V> extends C2519b<K, V> {

    /* renamed from: i */
    private HashMap<K, C2519b.c<K, V>> f11929i = new HashMap<>();

    @Override // p057i.C2519b
    /* renamed from: b */
    protected C2519b.c<K, V> mo13400b(K k6) {
        return this.f11929i.get(k6);
    }

    public boolean contains(K k6) {
        return this.f11929i.containsKey(k6);
    }

    @Override // p057i.C2519b
    /* renamed from: f */
    public V mo13401f(K k6, V v5) {
        C2519b.c<K, V> mo13400b = mo13400b(k6);
        if (mo13400b != null) {
            return mo13400b.f11935f;
        }
        this.f11929i.put(k6, m13407e(k6, v5));
        return null;
    }

    @Override // p057i.C2519b
    /* renamed from: g */
    public V mo13402g(K k6) {
        V v5 = (V) super.mo13402g(k6);
        this.f11929i.remove(k6);
        return v5;
    }

    /* renamed from: h */
    public Map.Entry<K, V> m13403h(K k6) {
        if (contains(k6)) {
            return this.f11929i.get(k6).f11937h;
        }
        return null;
    }
}
