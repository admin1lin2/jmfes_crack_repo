package p059i1;

import android.graphics.Bitmap;
import android.os.Build;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;
import p169z1.C3506k;

/* renamed from: i1.o */
/* loaded from: classes.dex */
public class C2535o implements InterfaceC2532l {

    /* renamed from: d */
    private static final Bitmap.Config[] f11970d;

    /* renamed from: e */
    private static final Bitmap.Config[] f11971e;

    /* renamed from: f */
    private static final Bitmap.Config[] f11972f;

    /* renamed from: g */
    private static final Bitmap.Config[] f11973g;

    /* renamed from: h */
    private static final Bitmap.Config[] f11974h;

    /* renamed from: a */
    private final c f11975a = new c();

    /* renamed from: b */
    private final C2527g<b, Bitmap> f11976b = new C2527g<>();

    /* renamed from: c */
    private final Map<Bitmap.Config, NavigableMap<Integer, Integer>> f11977c = new HashMap();

    /* renamed from: i1.o$a */
    static /* synthetic */ class a {

        /* renamed from: a */
        static final /* synthetic */ int[] f11978a;

        static {
            int[] iArr = new int[Bitmap.Config.values().length];
            f11978a = iArr;
            try {
                iArr[Bitmap.Config.ARGB_8888.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11978a[Bitmap.Config.RGB_565.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11978a[Bitmap.Config.ARGB_4444.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f11978a[Bitmap.Config.ALPHA_8.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: i1.o$b */
    static final class b implements InterfaceC2533m {

        /* renamed from: a */
        private final c f11979a;

        /* renamed from: b */
        int f11980b;

        /* renamed from: c */
        private Bitmap.Config f11981c;

        public b(c cVar) {
            this.f11979a = cVar;
        }

        @Override // p059i1.InterfaceC2533m
        /* renamed from: a */
        public void mo13452a() {
            this.f11979a.m13422c(this);
        }

        /* renamed from: b */
        public void m13482b(int i6, Bitmap.Config config) {
            this.f11980b = i6;
            this.f11981c = config;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f11980b == bVar.f11980b && C3506k.m17341c(this.f11981c, bVar.f11981c);
        }

        public int hashCode() {
            int i6 = this.f11980b * 31;
            Bitmap.Config config = this.f11981c;
            return i6 + (config != null ? config.hashCode() : 0);
        }

        public String toString() {
            return C2535o.m13479h(this.f11980b, this.f11981c);
        }
    }

    /* renamed from: i1.o$c */
    static class c extends AbstractC2523c<b> {
        c() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p059i1.AbstractC2523c
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public b mo13420a() {
            return new b(this);
        }

        /* renamed from: e */
        public b m13484e(int i6, Bitmap.Config config) {
            b m13421b = m13421b();
            m13421b.m13482b(i6, config);
            return m13421b;
        }
    }

    static {
        Bitmap.Config config;
        Bitmap.Config[] configArr = {Bitmap.Config.ARGB_8888, null};
        if (Build.VERSION.SDK_INT >= 26) {
            configArr = (Bitmap.Config[]) Arrays.copyOf(configArr, 3);
            int length = configArr.length - 1;
            config = Bitmap.Config.RGBA_F16;
            configArr[length] = config;
        }
        f11970d = configArr;
        f11971e = configArr;
        f11972f = new Bitmap.Config[]{Bitmap.Config.RGB_565};
        f11973g = new Bitmap.Config[]{Bitmap.Config.ARGB_4444};
        f11974h = new Bitmap.Config[]{Bitmap.Config.ALPHA_8};
    }

    /* renamed from: f */
    private void m13477f(Integer num, Bitmap bitmap) {
        NavigableMap<Integer, Integer> m13481j = m13481j(bitmap.getConfig());
        Integer num2 = m13481j.get(num);
        if (num2 != null) {
            if (num2.intValue() == 1) {
                m13481j.remove(num);
                return;
            } else {
                m13481j.put(num, Integer.valueOf(num2.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + num + ", removed: " + mo13475e(bitmap) + ", this: " + this);
    }

    /* renamed from: g */
    private b m13478g(int i6, Bitmap.Config config) {
        b m13484e = this.f11975a.m13484e(i6, config);
        for (Bitmap.Config config2 : m13480i(config)) {
            Integer ceilingKey = m13481j(config2).ceilingKey(Integer.valueOf(i6));
            if (ceilingKey != null && ceilingKey.intValue() <= i6 * 8) {
                if (ceilingKey.intValue() == i6) {
                    if (config2 == null) {
                        if (config == null) {
                            return m13484e;
                        }
                    } else if (config2.equals(config)) {
                        return m13484e;
                    }
                }
                this.f11975a.m13422c(m13484e);
                return this.f11975a.m13484e(ceilingKey.intValue(), config2);
            }
        }
        return m13484e;
    }

    /* renamed from: h */
    static String m13479h(int i6, Bitmap.Config config) {
        return "[" + i6 + "](" + config + ")";
    }

    /* renamed from: i */
    private static Bitmap.Config[] m13480i(Bitmap.Config config) {
        Bitmap.Config config2;
        if (Build.VERSION.SDK_INT >= 26) {
            config2 = Bitmap.Config.RGBA_F16;
            if (config2.equals(config)) {
                return f11971e;
            }
        }
        int i6 = a.f11978a[config.ordinal()];
        return i6 != 1 ? i6 != 2 ? i6 != 3 ? i6 != 4 ? new Bitmap.Config[]{config} : f11974h : f11973g : f11972f : f11970d;
    }

    /* renamed from: j */
    private NavigableMap<Integer, Integer> m13481j(Bitmap.Config config) {
        NavigableMap<Integer, Integer> navigableMap = this.f11977c.get(config);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.f11977c.put(config, treeMap);
        return treeMap;
    }

    @Override // p059i1.InterfaceC2532l
    /* renamed from: a */
    public String mo13471a(int i6, int i7, Bitmap.Config config) {
        return m13479h(C3506k.m17344f(i6, i7, config), config);
    }

    @Override // p059i1.InterfaceC2532l
    /* renamed from: b */
    public int mo13472b(Bitmap bitmap) {
        return C3506k.m17345g(bitmap);
    }

    @Override // p059i1.InterfaceC2532l
    /* renamed from: c */
    public Bitmap mo13473c(int i6, int i7, Bitmap.Config config) {
        b m13478g = m13478g(C3506k.m17344f(i6, i7, config), config);
        Bitmap m13433a = this.f11976b.m13433a(m13478g);
        if (m13433a != null) {
            m13477f(Integer.valueOf(m13478g.f11980b), m13433a);
            m13433a.reconfigure(i6, i7, config);
        }
        return m13433a;
    }

    @Override // p059i1.InterfaceC2532l
    /* renamed from: d */
    public void mo13474d(Bitmap bitmap) {
        b m13484e = this.f11975a.m13484e(C3506k.m17345g(bitmap), bitmap.getConfig());
        this.f11976b.m13434d(m13484e, bitmap);
        NavigableMap<Integer, Integer> m13481j = m13481j(bitmap.getConfig());
        Integer num = m13481j.get(Integer.valueOf(m13484e.f11980b));
        m13481j.put(Integer.valueOf(m13484e.f11980b), Integer.valueOf(num != null ? 1 + num.intValue() : 1));
    }

    @Override // p059i1.InterfaceC2532l
    /* renamed from: e */
    public String mo13475e(Bitmap bitmap) {
        return m13479h(C3506k.m17345g(bitmap), bitmap.getConfig());
    }

    @Override // p059i1.InterfaceC2532l
    public Bitmap removeLast() {
        Bitmap m13435f = this.f11976b.m13435f();
        if (m13435f != null) {
            m13477f(Integer.valueOf(C3506k.m17345g(m13435f)), m13435f);
        }
        return m13435f;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("SizeConfigStrategy{groupedMap=");
        sb.append(this.f11976b);
        sb.append(", sortedSizes=(");
        for (Map.Entry<Bitmap.Config, NavigableMap<Integer, Integer>> entry : this.f11977c.entrySet()) {
            sb.append(entry.getKey());
            sb.append('[');
            sb.append(entry.getValue());
            sb.append("], ");
        }
        if (!this.f11977c.isEmpty()) {
            sb.replace(sb.length() - 2, sb.length(), "");
        }
        sb.append(")}");
        return sb.toString();
    }
}
