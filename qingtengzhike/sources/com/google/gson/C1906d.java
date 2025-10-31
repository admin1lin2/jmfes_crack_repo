package com.google.gson;

import com.google.gson.internal.C1918b;
import com.google.gson.internal.C1919c;
import com.google.gson.internal.C1922f;
import com.google.gson.internal.C1923g;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.MalformedJsonException;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;
import p061i3.C2538a;
import p061i3.C2539b;
import p061i3.C2540c;
import p061i3.C2541d;
import p061i3.C2544g;
import p061i3.C2545h;
import p061i3.C2546i;
import p061i3.C2547j;
import p061i3.C2548k;
import p061i3.C2551n;
import p075k3.C2621a;
import p082l3.C2939a;
import p082l3.C2940b;

/* renamed from: com.google.gson.d */
/* loaded from: classes.dex */
public final class C1906d {

    /* renamed from: m */
    private static final C2621a<?> f9069m = C2621a.m13918a(Object.class);

    /* renamed from: a */
    private final ThreadLocal<Map<C2621a<?>, f<?>>> f9070a;

    /* renamed from: b */
    private final Map<C2621a<?>, AbstractC1931p<?>> f9071b;

    /* renamed from: c */
    private final List<InterfaceC1932q> f9072c;

    /* renamed from: d */
    private final C1918b f9073d;

    /* renamed from: e */
    private final C1919c f9074e;

    /* renamed from: f */
    private final InterfaceC1905c f9075f;

    /* renamed from: g */
    private final boolean f9076g;

    /* renamed from: h */
    private final boolean f9077h;

    /* renamed from: i */
    private final boolean f9078i;

    /* renamed from: j */
    private final boolean f9079j;

    /* renamed from: k */
    private final boolean f9080k;

    /* renamed from: l */
    private final C2541d f9081l;

    /* renamed from: com.google.gson.d$a */
    class a extends AbstractC1931p<Number> {
        a() {
        }

        @Override // com.google.gson.AbstractC1931p
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Double mo11028b(C2939a c2939a) {
            if (c2939a.mo13510O() != JsonToken.NULL) {
                return Double.valueOf(c2939a.mo13504F());
            }
            c2939a.mo13508K();
            return null;
        }

        @Override // com.google.gson.AbstractC1931p
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo11029d(C2940b c2940b, Number number) {
            if (number == null) {
                c2940b.mo13521D();
            } else {
                C1906d.m11008d(number.doubleValue());
                c2940b.mo13524P(number);
            }
        }
    }

    /* renamed from: com.google.gson.d$b */
    class b extends AbstractC1931p<Number> {
        b() {
        }

        @Override // com.google.gson.AbstractC1931p
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Float mo11028b(C2939a c2939a) {
            if (c2939a.mo13510O() != JsonToken.NULL) {
                return Float.valueOf((float) c2939a.mo13504F());
            }
            c2939a.mo13508K();
            return null;
        }

        @Override // com.google.gson.AbstractC1931p
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo11029d(C2940b c2940b, Number number) {
            if (number == null) {
                c2940b.mo13521D();
            } else {
                C1906d.m11008d(number.floatValue());
                c2940b.mo13524P(number);
            }
        }
    }

    /* renamed from: com.google.gson.d$c */
    static class c extends AbstractC1931p<Number> {
        c() {
        }

        @Override // com.google.gson.AbstractC1931p
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number mo11028b(C2939a c2939a) {
            if (c2939a.mo13510O() != JsonToken.NULL) {
                return Long.valueOf(c2939a.mo13506H());
            }
            c2939a.mo13508K();
            return null;
        }

        @Override // com.google.gson.AbstractC1931p
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo11029d(C2940b c2940b, Number number) {
            if (number == null) {
                c2940b.mo13521D();
            } else {
                c2940b.mo13525Q(number.toString());
            }
        }
    }

    /* renamed from: com.google.gson.d$d */
    static class d extends AbstractC1931p<AtomicLong> {

        /* renamed from: a */
        final /* synthetic */ AbstractC1931p f9084a;

        d(AbstractC1931p abstractC1931p) {
            this.f9084a = abstractC1931p;
        }

        @Override // com.google.gson.AbstractC1931p
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public AtomicLong mo11028b(C2939a c2939a) {
            return new AtomicLong(((Number) this.f9084a.mo11028b(c2939a)).longValue());
        }

        @Override // com.google.gson.AbstractC1931p
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo11029d(C2940b c2940b, AtomicLong atomicLong) {
            this.f9084a.mo11029d(c2940b, Long.valueOf(atomicLong.get()));
        }
    }

    /* renamed from: com.google.gson.d$e */
    static class e extends AbstractC1931p<AtomicLongArray> {

        /* renamed from: a */
        final /* synthetic */ AbstractC1931p f9085a;

        e(AbstractC1931p abstractC1931p) {
            this.f9085a = abstractC1931p;
        }

        @Override // com.google.gson.AbstractC1931p
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public AtomicLongArray mo11028b(C2939a c2939a) {
            ArrayList arrayList = new ArrayList();
            c2939a.mo13512c();
            while (c2939a.mo13518u()) {
                arrayList.add(Long.valueOf(((Number) this.f9085a.mo11028b(c2939a)).longValue()));
            }
            c2939a.mo13515l();
            int size = arrayList.size();
            AtomicLongArray atomicLongArray = new AtomicLongArray(size);
            for (int i6 = 0; i6 < size; i6++) {
                atomicLongArray.set(i6, ((Long) arrayList.get(i6)).longValue());
            }
            return atomicLongArray;
        }

        @Override // com.google.gson.AbstractC1931p
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo11029d(C2940b c2940b, AtomicLongArray atomicLongArray) {
            c2940b.mo13528g();
            int length = atomicLongArray.length();
            for (int i6 = 0; i6 < length; i6++) {
                this.f9085a.mo11029d(c2940b, Long.valueOf(atomicLongArray.get(i6)));
            }
            c2940b.mo13530l();
        }
    }

    /* renamed from: com.google.gson.d$f */
    static class f<T> extends AbstractC1931p<T> {

        /* renamed from: a */
        private AbstractC1931p<T> f9086a;

        f() {
        }

        @Override // com.google.gson.AbstractC1931p
        /* renamed from: b */
        public T mo11028b(C2939a c2939a) {
            AbstractC1931p<T> abstractC1931p = this.f9086a;
            if (abstractC1931p != null) {
                return abstractC1931p.mo11028b(c2939a);
            }
            throw new IllegalStateException();
        }

        @Override // com.google.gson.AbstractC1931p
        /* renamed from: d */
        public void mo11029d(C2940b c2940b, T t5) {
            AbstractC1931p<T> abstractC1931p = this.f9086a;
            if (abstractC1931p == null) {
                throw new IllegalStateException();
            }
            abstractC1931p.mo11029d(c2940b, t5);
        }

        /* renamed from: e */
        public void m11040e(AbstractC1931p<T> abstractC1931p) {
            if (this.f9086a != null) {
                throw new AssertionError();
            }
            this.f9086a = abstractC1931p;
        }
    }

    public C1906d() {
        this(C1919c.f9130k, FieldNamingPolicy.IDENTITY, Collections.emptyMap(), false, false, false, true, false, false, false, LongSerializationPolicy.DEFAULT, Collections.emptyList());
    }

    C1906d(C1919c c1919c, InterfaceC1905c interfaceC1905c, Map<Type, InterfaceC1907e<?>> map, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, LongSerializationPolicy longSerializationPolicy, List<InterfaceC1932q> list) {
        this.f9070a = new ThreadLocal<>();
        this.f9071b = new ConcurrentHashMap();
        C1918b c1918b = new C1918b(map);
        this.f9073d = c1918b;
        this.f9074e = c1919c;
        this.f9075f = interfaceC1905c;
        this.f9076g = z5;
        this.f9078i = z7;
        this.f9077h = z8;
        this.f9079j = z9;
        this.f9080k = z10;
        ArrayList arrayList = new ArrayList();
        arrayList.add(C2551n.f12078Y);
        arrayList.add(C2545h.f12020b);
        arrayList.add(c1919c);
        arrayList.addAll(list);
        arrayList.add(C2551n.f12057D);
        arrayList.add(C2551n.f12092m);
        arrayList.add(C2551n.f12086g);
        arrayList.add(C2551n.f12088i);
        arrayList.add(C2551n.f12090k);
        AbstractC1931p<Number> m11011n = m11011n(longSerializationPolicy);
        arrayList.add(C2551n.m13552b(Long.TYPE, Long.class, m11011n));
        arrayList.add(C2551n.m13552b(Double.TYPE, Double.class, m11009e(z11)));
        arrayList.add(C2551n.m13552b(Float.TYPE, Float.class, m11010f(z11)));
        arrayList.add(C2551n.f12103x);
        arrayList.add(C2551n.f12094o);
        arrayList.add(C2551n.f12096q);
        arrayList.add(C2551n.m13551a(AtomicLong.class, m11006b(m11011n)));
        arrayList.add(C2551n.m13551a(AtomicLongArray.class, m11007c(m11011n)));
        arrayList.add(C2551n.f12098s);
        arrayList.add(C2551n.f12105z);
        arrayList.add(C2551n.f12059F);
        arrayList.add(C2551n.f12061H);
        arrayList.add(C2551n.m13551a(BigDecimal.class, C2551n.f12055B));
        arrayList.add(C2551n.m13551a(BigInteger.class, C2551n.f12056C));
        arrayList.add(C2551n.f12063J);
        arrayList.add(C2551n.f12065L);
        arrayList.add(C2551n.f12069P);
        arrayList.add(C2551n.f12071R);
        arrayList.add(C2551n.f12076W);
        arrayList.add(C2551n.f12067N);
        arrayList.add(C2551n.f12083d);
        arrayList.add(C2540c.f11999c);
        arrayList.add(C2551n.f12074U);
        arrayList.add(C2548k.f12041b);
        arrayList.add(C2547j.f12039b);
        arrayList.add(C2551n.f12072S);
        arrayList.add(C2538a.f11993c);
        arrayList.add(C2551n.f12081b);
        arrayList.add(new C2539b(c1918b));
        arrayList.add(new C2544g(c1918b, z6));
        C2541d c2541d = new C2541d(c1918b);
        this.f9081l = c2541d;
        arrayList.add(c2541d);
        arrayList.add(C2551n.f12079Z);
        arrayList.add(new C2546i(c1918b, interfaceC1905c, c1919c, c2541d));
        this.f9072c = Collections.unmodifiableList(arrayList);
    }

    /* renamed from: a */
    private static void m11005a(Object obj, C2939a c2939a) {
        if (obj != null) {
            try {
                if (c2939a.mo13510O() == JsonToken.END_DOCUMENT) {
                } else {
                    throw new JsonIOException("JSON document was not fully consumed.");
                }
            } catch (MalformedJsonException e6) {
                throw new JsonSyntaxException(e6);
            } catch (IOException e7) {
                throw new JsonIOException(e7);
            }
        }
    }

    /* renamed from: b */
    private static AbstractC1931p<AtomicLong> m11006b(AbstractC1931p<Number> abstractC1931p) {
        return new d(abstractC1931p).m11132a();
    }

    /* renamed from: c */
    private static AbstractC1931p<AtomicLongArray> m11007c(AbstractC1931p<Number> abstractC1931p) {
        return new e(abstractC1931p).m11132a();
    }

    /* renamed from: d */
    static void m11008d(double d6) {
        if (Double.isNaN(d6) || Double.isInfinite(d6)) {
            throw new IllegalArgumentException(d6 + " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
        }
    }

    /* renamed from: e */
    private AbstractC1931p<Number> m11009e(boolean z5) {
        return z5 ? C2551n.f12101v : new a();
    }

    /* renamed from: f */
    private AbstractC1931p<Number> m11010f(boolean z5) {
        return z5 ? C2551n.f12100u : new b();
    }

    /* renamed from: n */
    private static AbstractC1931p<Number> m11011n(LongSerializationPolicy longSerializationPolicy) {
        return longSerializationPolicy == LongSerializationPolicy.DEFAULT ? C2551n.f12099t : new c();
    }

    /* renamed from: g */
    public <T> T m11012g(Reader reader, Type type) {
        C2939a m11019o = m11019o(reader);
        T t5 = (T) m11015j(m11019o, type);
        m11005a(t5, m11019o);
        return t5;
    }

    /* renamed from: h */
    public <T> T m11013h(String str, Class<T> cls) {
        return (T) C1922f.m11109c(cls).cast(m11014i(str, cls));
    }

    /* renamed from: i */
    public <T> T m11014i(String str, Type type) {
        if (str == null) {
            return null;
        }
        return (T) m11012g(new StringReader(str), type);
    }

    /* renamed from: j */
    public <T> T m11015j(C2939a c2939a, Type type) {
        boolean m15083y = c2939a.m15083y();
        boolean z5 = true;
        c2939a.m15081T(true);
        try {
            try {
                try {
                    c2939a.mo13510O();
                    z5 = false;
                    return m11017l(C2621a.m13919b(type)).mo11028b(c2939a);
                } catch (EOFException e6) {
                    if (!z5) {
                        throw new JsonSyntaxException(e6);
                    }
                    c2939a.m15081T(m15083y);
                    return null;
                } catch (IllegalStateException e7) {
                    throw new JsonSyntaxException(e7);
                }
            } catch (IOException e8) {
                throw new JsonSyntaxException(e8);
            }
        } finally {
            c2939a.m15081T(m15083y);
        }
    }

    /* renamed from: k */
    public <T> AbstractC1931p<T> m11016k(Class<T> cls) {
        return m11017l(C2621a.m13918a(cls));
    }

    /* renamed from: l */
    public <T> AbstractC1931p<T> m11017l(C2621a<T> c2621a) {
        boolean z5;
        AbstractC1931p<T> abstractC1931p = (AbstractC1931p) this.f9071b.get(c2621a == null ? f9069m : c2621a);
        if (abstractC1931p != null) {
            return abstractC1931p;
        }
        Map<C2621a<?>, f<?>> map = this.f9070a.get();
        if (map == null) {
            map = new HashMap<>();
            this.f9070a.set(map);
            z5 = true;
        } else {
            z5 = false;
        }
        f<?> fVar = map.get(c2621a);
        if (fVar != null) {
            return fVar;
        }
        try {
            f<?> fVar2 = new f<>();
            map.put(c2621a, fVar2);
            Iterator<InterfaceC1932q> it = this.f9072c.iterator();
            while (it.hasNext()) {
                AbstractC1931p<T> mo11101a = it.next().mo11101a(this, c2621a);
                if (mo11101a != null) {
                    fVar2.m11040e(mo11101a);
                    this.f9071b.put(c2621a, mo11101a);
                    return mo11101a;
                }
            }
            throw new IllegalArgumentException("GSON cannot handle " + c2621a);
        } finally {
            map.remove(c2621a);
            if (z5) {
                this.f9070a.remove();
            }
        }
    }

    /* renamed from: m */
    public <T> AbstractC1931p<T> m11018m(InterfaceC1932q interfaceC1932q, C2621a<T> c2621a) {
        if (!this.f9072c.contains(interfaceC1932q)) {
            interfaceC1932q = this.f9081l;
        }
        boolean z5 = false;
        for (InterfaceC1932q interfaceC1932q2 : this.f9072c) {
            if (z5) {
                AbstractC1931p<T> mo11101a = interfaceC1932q2.mo11101a(this, c2621a);
                if (mo11101a != null) {
                    return mo11101a;
                }
            } else if (interfaceC1932q2 == interfaceC1932q) {
                z5 = true;
            }
        }
        throw new IllegalArgumentException("GSON cannot serialize " + c2621a);
    }

    /* renamed from: o */
    public C2939a m11019o(Reader reader) {
        C2939a c2939a = new C2939a(reader);
        c2939a.m15081T(this.f9080k);
        return c2939a;
    }

    /* renamed from: p */
    public C2940b m11020p(Writer writer) {
        if (this.f9078i) {
            writer.write(")]}'\n");
        }
        C2940b c2940b = new C2940b(writer);
        if (this.f9079j) {
            c2940b.m15095J("  ");
        }
        c2940b.m15097L(this.f9076g);
        return c2940b;
    }

    /* renamed from: q */
    public String m11021q(AbstractC1911i abstractC1911i) {
        StringWriter stringWriter = new StringWriter();
        m11024t(abstractC1911i, stringWriter);
        return stringWriter.toString();
    }

    /* renamed from: r */
    public String m11022r(Object obj) {
        return obj == null ? m11021q(C1925j.f9154c) : m11023s(obj, obj.getClass());
    }

    /* renamed from: s */
    public String m11023s(Object obj, Type type) {
        StringWriter stringWriter = new StringWriter();
        m11026v(obj, type, stringWriter);
        return stringWriter.toString();
    }

    /* renamed from: t */
    public void m11024t(AbstractC1911i abstractC1911i, Appendable appendable) {
        try {
            m11025u(abstractC1911i, m11020p(C1923g.m11112c(appendable)));
        } catch (IOException e6) {
            throw new JsonIOException(e6);
        }
    }

    public String toString() {
        return "{serializeNulls:" + this.f9076g + ",factories:" + this.f9072c + ",instanceCreators:" + this.f9073d + "}";
    }

    /* renamed from: u */
    public void m11025u(AbstractC1911i abstractC1911i, C2940b c2940b) {
        boolean m15100u = c2940b.m15100u();
        c2940b.m15096K(true);
        boolean m15099s = c2940b.m15099s();
        c2940b.m15094I(this.f9077h);
        boolean m15098q = c2940b.m15098q();
        c2940b.m15097L(this.f9076g);
        try {
            try {
                C1923g.m11111b(abstractC1911i, c2940b);
            } catch (IOException e6) {
                throw new JsonIOException(e6);
            }
        } finally {
            c2940b.m15096K(m15100u);
            c2940b.m15094I(m15099s);
            c2940b.m15097L(m15098q);
        }
    }

    /* renamed from: v */
    public void m11026v(Object obj, Type type, Appendable appendable) {
        try {
            m11027w(obj, type, m11020p(C1923g.m11112c(appendable)));
        } catch (IOException e6) {
            throw new JsonIOException(e6);
        }
    }

    /* renamed from: w */
    public void m11027w(Object obj, Type type, C2940b c2940b) {
        AbstractC1931p m11017l = m11017l(C2621a.m13919b(type));
        boolean m15100u = c2940b.m15100u();
        c2940b.m15096K(true);
        boolean m15099s = c2940b.m15099s();
        c2940b.m15094I(this.f9077h);
        boolean m15098q = c2940b.m15098q();
        c2940b.m15097L(this.f9076g);
        try {
            try {
                m11017l.mo11029d(c2940b, obj);
            } catch (IOException e6) {
                throw new JsonIOException(e6);
            }
        } finally {
            c2940b.m15096K(m15100u);
            c2940b.m15094I(m15099s);
            c2940b.m15097L(m15098q);
        }
    }
}
