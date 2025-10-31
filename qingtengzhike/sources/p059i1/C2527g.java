package p059i1;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p059i1.InterfaceC2533m;

/* renamed from: i1.g */
/* loaded from: classes.dex */
class C2527g<K extends InterfaceC2533m, V> {

    /* renamed from: a */
    private final a<K, V> f11944a = new a<>();

    /* renamed from: b */
    private final Map<K, a<K, V>> f11945b = new HashMap();

    /* renamed from: i1.g$a */
    private static class a<K, V> {

        /* renamed from: a */
        final K f11946a;

        /* renamed from: b */
        private List<V> f11947b;

        /* renamed from: c */
        a<K, V> f11948c;

        /* renamed from: d */
        a<K, V> f11949d;

        a() {
            this(null);
        }

        a(K k6) {
            this.f11949d = this;
            this.f11948c = this;
            this.f11946a = k6;
        }

        /* renamed from: a */
        public void m13436a(V v5) {
            if (this.f11947b == null) {
                this.f11947b = new ArrayList();
            }
            this.f11947b.add(v5);
        }

        /* renamed from: b */
        public V m13437b() {
            int m13438c = m13438c();
            if (m13438c > 0) {
                return this.f11947b.remove(m13438c - 1);
            }
            return null;
        }

        /* renamed from: c */
        public int m13438c() {
            List<V> list = this.f11947b;
            if (list != null) {
                return list.size();
            }
            return 0;
        }
    }

    C2527g() {
    }

    /* renamed from: b */
    private void m13429b(a<K, V> aVar) {
        m13431e(aVar);
        a<K, V> aVar2 = this.f11944a;
        aVar.f11949d = aVar2;
        aVar.f11948c = aVar2.f11948c;
        m13432g(aVar);
    }

    /* renamed from: c */
    private void m13430c(a<K, V> aVar) {
        m13431e(aVar);
        a<K, V> aVar2 = this.f11944a;
        aVar.f11949d = aVar2.f11949d;
        aVar.f11948c = aVar2;
        m13432g(aVar);
    }

    /* renamed from: e */
    private static <K, V> void m13431e(a<K, V> aVar) {
        a<K, V> aVar2 = aVar.f11949d;
        aVar2.f11948c = aVar.f11948c;
        aVar.f11948c.f11949d = aVar2;
    }

    /* renamed from: g */
    private static <K, V> void m13432g(a<K, V> aVar) {
        aVar.f11948c.f11949d = aVar;
        aVar.f11949d.f11948c = aVar;
    }

    /* renamed from: a */
    public V m13433a(K k6) {
        a<K, V> aVar = this.f11945b.get(k6);
        if (aVar == null) {
            aVar = new a<>(k6);
            this.f11945b.put(k6, aVar);
        } else {
            k6.mo13452a();
        }
        m13429b(aVar);
        return aVar.m13437b();
    }

    /* renamed from: d */
    public void m13434d(K k6, V v5) {
        a<K, V> aVar = this.f11945b.get(k6);
        if (aVar == null) {
            aVar = new a<>(k6);
            m13430c(aVar);
            this.f11945b.put(k6, aVar);
        } else {
            k6.mo13452a();
        }
        aVar.m13436a(v5);
    }

    /* renamed from: f */
    public V m13435f() {
        a aVar = this.f11944a;
        while (true) {
            aVar = aVar.f11949d;
            if (aVar.equals(this.f11944a)) {
                return null;
            }
            V v5 = (V) aVar.m13437b();
            if (v5 != null) {
                return v5;
            }
            m13431e(aVar);
            this.f11945b.remove(aVar.f11946a);
            ((InterfaceC2533m) aVar.f11946a).mo13452a();
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("GroupedLinkedMap( ");
        a aVar = this.f11944a.f11948c;
        boolean z5 = false;
        while (!aVar.equals(this.f11944a)) {
            sb.append('{');
            sb.append(aVar.f11946a);
            sb.append(':');
            sb.append(aVar.m13438c());
            sb.append("}, ");
            aVar = aVar.f11948c;
            z5 = true;
        }
        if (z5) {
            sb.delete(sb.length() - 2, sb.length());
        }
        sb.append(" )");
        return sb.toString();
    }
}
