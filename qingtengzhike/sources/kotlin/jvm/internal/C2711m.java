package kotlin.jvm.internal;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import p041f4.InterfaceC2444c;
import p097n4.InterfaceC3020a;
import p097n4.InterfaceC3021b;
import p097n4.InterfaceC3022c;
import p097n4.InterfaceC3023d;
import p097n4.InterfaceC3024e;
import p097n4.InterfaceC3025f;
import p097n4.InterfaceC3026g;
import p097n4.InterfaceC3027h;
import p097n4.InterfaceC3028i;
import p097n4.InterfaceC3029j;
import p097n4.InterfaceC3030k;
import p097n4.InterfaceC3031l;
import p097n4.InterfaceC3032m;
import p097n4.InterfaceC3033n;
import p097n4.InterfaceC3034o;
import p097n4.InterfaceC3035p;
import p097n4.InterfaceC3036q;
import p097n4.InterfaceC3037r;
import p097n4.InterfaceC3038s;
import p097n4.InterfaceC3039t;
import p097n4.InterfaceC3040u;
import p097n4.InterfaceC3041v;
import p097n4.InterfaceC3042w;
import p104o4.InterfaceC3064a;
import p104o4.InterfaceC3065b;
import p104o4.InterfaceC3066c;

/* renamed from: kotlin.jvm.internal.m */
/* loaded from: classes.dex */
public class C2711m {
    /* renamed from: a */
    public static Collection m14230a(Object obj) {
        if ((obj instanceof InterfaceC3064a) && !(obj instanceof InterfaceC3065b)) {
            m14241l(obj, "kotlin.collections.MutableCollection");
        }
        return m14234e(obj);
    }

    /* renamed from: b */
    public static List m14231b(Object obj) {
        if ((obj instanceof InterfaceC3064a) && !(obj instanceof InterfaceC3066c)) {
            m14241l(obj, "kotlin.collections.MutableList");
        }
        return m14235f(obj);
    }

    /* renamed from: c */
    public static Map m14232c(Object obj) {
        if (obj instanceof InterfaceC3064a) {
            m14241l(obj, "kotlin.collections.MutableMap");
        }
        return m14236g(obj);
    }

    /* renamed from: d */
    public static Object m14233d(Object obj, int i6) {
        if (obj != null && !m14238i(obj, i6)) {
            m14241l(obj, "kotlin.jvm.functions.Function" + i6);
        }
        return obj;
    }

    /* renamed from: e */
    public static Collection m14234e(Object obj) {
        try {
            return (Collection) obj;
        } catch (ClassCastException e6) {
            throw m14240k(e6);
        }
    }

    /* renamed from: f */
    public static List m14235f(Object obj) {
        try {
            return (List) obj;
        } catch (ClassCastException e6) {
            throw m14240k(e6);
        }
    }

    /* renamed from: g */
    public static Map m14236g(Object obj) {
        try {
            return (Map) obj;
        } catch (ClassCastException e6) {
            throw m14240k(e6);
        }
    }

    /* renamed from: h */
    public static int m14237h(Object obj) {
        if (obj instanceof InterfaceC2705g) {
            return ((InterfaceC2705g) obj).getArity();
        }
        if (obj instanceof InterfaceC3020a) {
            return 0;
        }
        if (obj instanceof InterfaceC3031l) {
            return 1;
        }
        if (obj instanceof InterfaceC3035p) {
            return 2;
        }
        if (obj instanceof InterfaceC3036q) {
            return 3;
        }
        if (obj instanceof InterfaceC3037r) {
            return 4;
        }
        if (obj instanceof InterfaceC3038s) {
            return 5;
        }
        if (obj instanceof InterfaceC3039t) {
            return 6;
        }
        if (obj instanceof InterfaceC3040u) {
            return 7;
        }
        if (obj instanceof InterfaceC3041v) {
            return 8;
        }
        if (obj instanceof InterfaceC3042w) {
            return 9;
        }
        if (obj instanceof InterfaceC3021b) {
            return 10;
        }
        if (obj instanceof InterfaceC3022c) {
            return 11;
        }
        if (obj instanceof InterfaceC3023d) {
            return 12;
        }
        if (obj instanceof InterfaceC3024e) {
            return 13;
        }
        if (obj instanceof InterfaceC3025f) {
            return 14;
        }
        if (obj instanceof InterfaceC3026g) {
            return 15;
        }
        if (obj instanceof InterfaceC3027h) {
            return 16;
        }
        if (obj instanceof InterfaceC3028i) {
            return 17;
        }
        if (obj instanceof InterfaceC3029j) {
            return 18;
        }
        if (obj instanceof InterfaceC3030k) {
            return 19;
        }
        if (obj instanceof InterfaceC3032m) {
            return 20;
        }
        if (obj instanceof InterfaceC3033n) {
            return 21;
        }
        return obj instanceof InterfaceC3034o ? 22 : -1;
    }

    /* renamed from: i */
    public static boolean m14238i(Object obj, int i6) {
        return (obj instanceof InterfaceC2444c) && m14237h(obj) == i6;
    }

    /* renamed from: j */
    private static <T extends Throwable> T m14239j(T t5) {
        return (T) C2706h.m14210k(t5, C2711m.class.getName());
    }

    /* renamed from: k */
    public static ClassCastException m14240k(ClassCastException classCastException) {
        throw ((ClassCastException) m14239j(classCastException));
    }

    /* renamed from: l */
    public static void m14241l(Object obj, String str) {
        m14242m((obj == null ? "null" : obj.getClass().getName()) + " cannot be cast to " + str);
    }

    /* renamed from: m */
    public static void m14242m(String str) {
        throw m14240k(new ClassCastException(str));
    }
}
