package p059i1;

import android.util.Log;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;
import p169z1.C3505j;

/* renamed from: i1.i */
/* loaded from: classes.dex */
public final class C2529i implements InterfaceC2522b {

    /* renamed from: a */
    private final C2527g<a, Object> f11950a = new C2527g<>();

    /* renamed from: b */
    private final b f11951b = new b();

    /* renamed from: c */
    private final Map<Class<?>, NavigableMap<Integer, Integer>> f11952c = new HashMap();

    /* renamed from: d */
    private final Map<Class<?>, InterfaceC2521a<?>> f11953d = new HashMap();

    /* renamed from: e */
    private final int f11954e;

    /* renamed from: f */
    private int f11955f;

    /* renamed from: i1.i$a */
    private static final class a implements InterfaceC2533m {

        /* renamed from: a */
        private final b f11956a;

        /* renamed from: b */
        int f11957b;

        /* renamed from: c */
        private Class<?> f11958c;

        a(b bVar) {
            this.f11956a = bVar;
        }

        @Override // p059i1.InterfaceC2533m
        /* renamed from: a */
        public void mo13452a() {
            this.f11956a.m13422c(this);
        }

        /* renamed from: b */
        void m13453b(int i6, Class<?> cls) {
            this.f11957b = i6;
            this.f11958c = cls;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f11957b == aVar.f11957b && this.f11958c == aVar.f11958c;
        }

        public int hashCode() {
            int i6 = this.f11957b * 31;
            Class<?> cls = this.f11958c;
            return i6 + (cls != null ? cls.hashCode() : 0);
        }

        public String toString() {
            return "Key{size=" + this.f11957b + "array=" + this.f11958c + '}';
        }
    }

    /* renamed from: i1.i$b */
    private static final class b extends AbstractC2523c<a> {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p059i1.AbstractC2523c
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public a mo13420a() {
            return new a(this);
        }

        /* renamed from: e */
        a m13455e(int i6, Class<?> cls) {
            a m13421b = m13421b();
            m13421b.m13453b(i6, cls);
            return m13421b;
        }
    }

    public C2529i(int i6) {
        this.f11954e = i6;
    }

    /* renamed from: e */
    private void m13441e(int i6, Class<?> cls) {
        NavigableMap<Integer, Integer> m13448l = m13448l(cls);
        Integer num = m13448l.get(Integer.valueOf(i6));
        if (num == null) {
            throw new NullPointerException("Tried to decrement empty size, size: " + i6 + ", this: " + this);
        }
        int intValue = num.intValue();
        Integer valueOf = Integer.valueOf(i6);
        if (intValue == 1) {
            m13448l.remove(valueOf);
        } else {
            m13448l.put(valueOf, Integer.valueOf(num.intValue() - 1));
        }
    }

    /* renamed from: f */
    private void m13442f() {
        m13443g(this.f11954e);
    }

    /* renamed from: g */
    private void m13443g(int i6) {
        while (this.f11955f > i6) {
            Object m13435f = this.f11950a.m13435f();
            C3505j.m17337d(m13435f);
            InterfaceC2521a m13444h = m13444h(m13435f);
            this.f11955f -= m13444h.mo13414a(m13435f) * m13444h.mo13415b();
            m13441e(m13444h.mo13414a(m13435f), m13435f.getClass());
            if (Log.isLoggable(m13444h.getTag(), 2)) {
                Log.v(m13444h.getTag(), "evicted: " + m13444h.mo13414a(m13435f));
            }
        }
    }

    /* renamed from: h */
    private <T> InterfaceC2521a<T> m13444h(T t5) {
        return m13445i(t5.getClass());
    }

    /* renamed from: i */
    private <T> InterfaceC2521a<T> m13445i(Class<T> cls) {
        InterfaceC2521a<T> interfaceC2521a = (InterfaceC2521a) this.f11953d.get(cls);
        if (interfaceC2521a == null) {
            if (cls.equals(int[].class)) {
                interfaceC2521a = new C2528h();
            } else {
                if (!cls.equals(byte[].class)) {
                    throw new IllegalArgumentException("No array pool found for: " + cls.getSimpleName());
                }
                interfaceC2521a = new C2526f();
            }
            this.f11953d.put(cls, interfaceC2521a);
        }
        return interfaceC2521a;
    }

    /* renamed from: j */
    private <T> T m13446j(a aVar) {
        return (T) this.f11950a.m13433a(aVar);
    }

    /* renamed from: k */
    private <T> T m13447k(a aVar, Class<T> cls) {
        InterfaceC2521a<T> m13445i = m13445i(cls);
        T t5 = (T) m13446j(aVar);
        if (t5 != null) {
            this.f11955f -= m13445i.mo13414a(t5) * m13445i.mo13415b();
            m13441e(m13445i.mo13414a(t5), cls);
        }
        if (t5 != null) {
            return t5;
        }
        if (Log.isLoggable(m13445i.getTag(), 2)) {
            Log.v(m13445i.getTag(), "Allocated " + aVar.f11957b + " bytes");
        }
        return m13445i.newArray(aVar.f11957b);
    }

    /* renamed from: l */
    private NavigableMap<Integer, Integer> m13448l(Class<?> cls) {
        NavigableMap<Integer, Integer> navigableMap = this.f11952c.get(cls);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.f11952c.put(cls, treeMap);
        return treeMap;
    }

    /* renamed from: m */
    private boolean m13449m() {
        int i6 = this.f11955f;
        return i6 == 0 || this.f11954e / i6 >= 2;
    }

    /* renamed from: n */
    private boolean m13450n(int i6) {
        return i6 <= this.f11954e / 2;
    }

    /* renamed from: o */
    private boolean m13451o(int i6, Integer num) {
        return num != null && (m13449m() || num.intValue() <= i6 * 8);
    }

    @Override // p059i1.InterfaceC2522b
    /* renamed from: a */
    public synchronized void mo13416a(int i6) {
        try {
            if (i6 >= 40) {
                mo13417b();
            } else if (i6 >= 20 || i6 == 15) {
                m13443g(this.f11954e / 2);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // p059i1.InterfaceC2522b
    /* renamed from: b */
    public synchronized void mo13417b() {
        m13443g(0);
    }

    @Override // p059i1.InterfaceC2522b
    /* renamed from: c */
    public synchronized <T> T mo13418c(int i6, Class<T> cls) {
        return (T) m13447k(this.f11951b.m13455e(i6, cls), cls);
    }

    @Override // p059i1.InterfaceC2522b
    /* renamed from: d */
    public synchronized <T> T mo13419d(int i6, Class<T> cls) {
        Integer ceilingKey;
        ceilingKey = m13448l(cls).ceilingKey(Integer.valueOf(i6));
        return (T) m13447k(m13451o(i6, ceilingKey) ? this.f11951b.m13455e(ceilingKey.intValue(), cls) : this.f11951b.m13455e(i6, cls), cls);
    }

    @Override // p059i1.InterfaceC2522b
    public synchronized <T> void put(T t5) {
        Class<?> cls = t5.getClass();
        InterfaceC2521a<T> m13445i = m13445i(cls);
        int mo13414a = m13445i.mo13414a(t5);
        int mo13415b = m13445i.mo13415b() * mo13414a;
        if (m13450n(mo13415b)) {
            a m13455e = this.f11951b.m13455e(mo13414a, cls);
            this.f11950a.m13434d(m13455e, t5);
            NavigableMap<Integer, Integer> m13448l = m13448l(cls);
            Integer num = m13448l.get(Integer.valueOf(m13455e.f11957b));
            Integer valueOf = Integer.valueOf(m13455e.f11957b);
            int i6 = 1;
            if (num != null) {
                i6 = 1 + num.intValue();
            }
            m13448l.put(valueOf, Integer.valueOf(i6));
            this.f11955f += mo13415b;
            m13442f();
        }
    }
}
