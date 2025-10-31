package p061i3;

import com.google.gson.AbstractC1911i;
import com.google.gson.AbstractC1931p;
import com.google.gson.C1906d;
import com.google.gson.C1928m;
import com.google.gson.InterfaceC1932q;
import com.google.gson.JsonSyntaxException;
import com.google.gson.internal.AbstractC1920d;
import com.google.gson.internal.C$Gson$Types;
import com.google.gson.internal.C1918b;
import com.google.gson.internal.C1923g;
import com.google.gson.internal.InterfaceC1921e;
import com.google.gson.stream.JsonToken;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Map;
import p075k3.C2621a;
import p082l3.C2939a;
import p082l3.C2940b;

/* renamed from: i3.g */
/* loaded from: classes.dex */
public final class C2544g implements InterfaceC1932q {

    /* renamed from: c */
    private final C1918b f12014c;

    /* renamed from: f */
    final boolean f12015f;

    /* renamed from: i3.g$a */
    private final class a<K, V> extends AbstractC1931p<Map<K, V>> {

        /* renamed from: a */
        private final AbstractC1931p<K> f12016a;

        /* renamed from: b */
        private final AbstractC1931p<V> f12017b;

        /* renamed from: c */
        private final InterfaceC1921e<? extends Map<K, V>> f12018c;

        public a(C1906d c1906d, Type type, AbstractC1931p<K> abstractC1931p, Type type2, AbstractC1931p<V> abstractC1931p2, InterfaceC1921e<? extends Map<K, V>> interfaceC1921e) {
            this.f12016a = new C2550m(c1906d, abstractC1931p, type);
            this.f12017b = new C2550m(c1906d, abstractC1931p2, type2);
            this.f12018c = interfaceC1921e;
        }

        /* renamed from: e */
        private String m13534e(AbstractC1911i abstractC1911i) {
            if (!abstractC1911i.m11056l()) {
                if (abstractC1911i.m11054j()) {
                    return "null";
                }
                throw new AssertionError();
            }
            C1928m m11052f = abstractC1911i.m11052f();
            if (m11052f.m11128r()) {
                return String.valueOf(m11052f.m11126o());
            }
            if (m11052f.m11127p()) {
                return Boolean.toString(m11052f.mo11042a());
            }
            if (m11052f.m11129t()) {
                return m11052f.mo11046h();
            }
            throw new AssertionError();
        }

        @Override // com.google.gson.AbstractC1931p
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public Map<K, V> mo11028b(C2939a c2939a) {
            JsonToken mo13510O = c2939a.mo13510O();
            if (mo13510O == JsonToken.NULL) {
                c2939a.mo13508K();
                return null;
            }
            Map<K, V> mo11094a = this.f12018c.mo11094a();
            if (mo13510O == JsonToken.BEGIN_ARRAY) {
                c2939a.mo13512c();
                while (c2939a.mo13518u()) {
                    c2939a.mo13512c();
                    K mo11028b = this.f12016a.mo11028b(c2939a);
                    if (mo11094a.put(mo11028b, this.f12017b.mo11028b(c2939a)) != null) {
                        throw new JsonSyntaxException("duplicate key: " + mo11028b);
                    }
                    c2939a.mo13515l();
                }
                c2939a.mo13515l();
            } else {
                c2939a.mo13514f();
                while (c2939a.mo13518u()) {
                    AbstractC1920d.f9143a.mo11106a(c2939a);
                    K mo11028b2 = this.f12016a.mo11028b(c2939a);
                    if (mo11094a.put(mo11028b2, this.f12017b.mo11028b(c2939a)) != null) {
                        throw new JsonSyntaxException("duplicate key: " + mo11028b2);
                    }
                }
                c2939a.mo13516p();
            }
            return mo11094a;
        }

        @Override // com.google.gson.AbstractC1931p
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public void mo11029d(C2940b c2940b, Map<K, V> map) {
            if (map == null) {
                c2940b.mo13521D();
                return;
            }
            if (!C2544g.this.f12015f) {
                c2940b.mo13529h();
                for (Map.Entry<K, V> entry : map.entrySet()) {
                    c2940b.mo13532y(String.valueOf(entry.getKey()));
                    this.f12017b.mo11029d(c2940b, entry.getValue());
                }
                c2940b.mo13531p();
                return;
            }
            ArrayList arrayList = new ArrayList(map.size());
            ArrayList arrayList2 = new ArrayList(map.size());
            int i6 = 0;
            boolean z5 = false;
            for (Map.Entry<K, V> entry2 : map.entrySet()) {
                AbstractC1911i m11133c = this.f12016a.m11133c(entry2.getKey());
                arrayList.add(m11133c);
                arrayList2.add(entry2.getValue());
                z5 |= m11133c.m11053i() || m11133c.m11055k();
            }
            if (!z5) {
                c2940b.mo13529h();
                int size = arrayList.size();
                while (i6 < size) {
                    c2940b.mo13532y(m13534e((AbstractC1911i) arrayList.get(i6)));
                    this.f12017b.mo11029d(c2940b, arrayList2.get(i6));
                    i6++;
                }
                c2940b.mo13531p();
                return;
            }
            c2940b.mo13528g();
            int size2 = arrayList.size();
            while (i6 < size2) {
                c2940b.mo13528g();
                C1923g.m11111b((AbstractC1911i) arrayList.get(i6), c2940b);
                this.f12017b.mo11029d(c2940b, arrayList2.get(i6));
                c2940b.mo13530l();
                i6++;
            }
            c2940b.mo13530l();
        }
    }

    public C2544g(C1918b c1918b, boolean z5) {
        this.f12014c = c1918b;
        this.f12015f = z5;
    }

    /* renamed from: b */
    private AbstractC1931p<?> m13533b(C1906d c1906d, Type type) {
        return (type == Boolean.TYPE || type == Boolean.class) ? C2551n.f12085f : c1906d.m11017l(C2621a.m13919b(type));
    }

    @Override // com.google.gson.InterfaceC1932q
    /* renamed from: a */
    public <T> AbstractC1931p<T> mo11101a(C1906d c1906d, C2621a<T> c2621a) {
        Type m13922e = c2621a.m13922e();
        if (!Map.class.isAssignableFrom(c2621a.m13921c())) {
            return null;
        }
        Type[] m11066j = C$Gson$Types.m11066j(m13922e, C$Gson$Types.m11067k(m13922e));
        return new a(c1906d, m11066j[0], m13533b(c1906d, m11066j[0]), m11066j[1], c1906d.m11017l(C2621a.m13919b(m11066j[1])), this.f12014c.m11093a(c2621a));
    }
}
