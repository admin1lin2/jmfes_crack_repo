package kotlin.jvm.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.C2644a0;
import kotlin.collections.C2662m;
import kotlin.collections.C2663n;
import kotlin.collections.C2675z;
import kotlin.text.StringsKt__StringsKt;
import p041f4.C2447f;
import p041f4.InterfaceC2444c;
import p090m4.C2983a;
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
import p130s4.InterfaceC3327c;

/* renamed from: kotlin.jvm.internal.d */
/* loaded from: classes.dex */
public final class C2702d implements InterfaceC3327c<Object>, InterfaceC2701c {

    /* renamed from: f */
    public static final a f12444f = new a(null);

    /* renamed from: g */
    private static final Map<Class<? extends InterfaceC2444c<?>>, Integer> f12445g;

    /* renamed from: h */
    private static final HashMap<String, String> f12446h;

    /* renamed from: i */
    private static final HashMap<String, String> f12447i;

    /* renamed from: j */
    private static final HashMap<String, String> f12448j;

    /* renamed from: k */
    private static final Map<String, String> f12449k;

    /* renamed from: c */
    private final Class<?> f12450c;

    /* renamed from: kotlin.jvm.internal.d$a */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(C2704f c2704f) {
            this();
        }

        /* JADX WARN: Code restructure failed: missing block: B:8:0x003d, code lost:
        
            if (r2 == null) goto L13;
         */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.String m14197a(java.lang.Class<?> r8) {
            /*
                r7 = this;
                java.lang.String r0 = "jClass"
                kotlin.jvm.internal.C2706h.m14205f(r8, r0)
                boolean r0 = r8.isAnonymousClass()
                r1 = 0
                if (r0 == 0) goto Le
                goto Lb3
            Le:
                boolean r0 = r8.isLocalClass()
                if (r0 == 0) goto L69
                java.lang.String r0 = r8.getSimpleName()
                java.lang.reflect.Method r2 = r8.getEnclosingMethod()
                r3 = 2
                r4 = 36
                java.lang.String r5 = "name"
                if (r2 == 0) goto L43
                kotlin.jvm.internal.C2706h.m14204e(r0, r5)
                java.lang.StringBuilder r6 = new java.lang.StringBuilder
                r6.<init>()
                java.lang.String r2 = r2.getName()
                r6.append(r2)
                r6.append(r4)
                java.lang.String r2 = r6.toString()
                java.lang.String r2 = kotlin.text.C2741k.m14418u0(r0, r2, r1, r3, r1)
                if (r2 != 0) goto L40
                goto L43
            L40:
                r1 = r2
                goto Lb3
            L43:
                java.lang.reflect.Constructor r8 = r8.getEnclosingConstructor()
                kotlin.jvm.internal.C2706h.m14204e(r0, r5)
                if (r8 == 0) goto L64
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r2.<init>()
                java.lang.String r8 = r8.getName()
                r2.append(r8)
                r2.append(r4)
                java.lang.String r8 = r2.toString()
                java.lang.String r1 = kotlin.text.C2741k.m14418u0(r0, r8, r1, r3, r1)
                goto Lb3
            L64:
                java.lang.String r1 = kotlin.text.C2741k.m14416t0(r0, r4, r1, r3, r1)
                goto Lb3
            L69:
                boolean r0 = r8.isArray()
                if (r0 == 0) goto L9e
                java.lang.Class r8 = r8.getComponentType()
                boolean r0 = r8.isPrimitive()
                java.lang.String r2 = "Array"
                if (r0 == 0) goto L9b
                java.util.Map r0 = kotlin.jvm.internal.C2702d.m14195c()
                java.lang.String r8 = r8.getName()
                java.lang.Object r8 = r0.get(r8)
                java.lang.String r8 = (java.lang.String) r8
                if (r8 == 0) goto L9b
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                r0.append(r8)
                r0.append(r2)
                java.lang.String r8 = r0.toString()
                r1 = r8
            L9b:
                if (r1 != 0) goto Lb3
                goto L40
            L9e:
                java.util.Map r0 = kotlin.jvm.internal.C2702d.m14195c()
                java.lang.String r1 = r8.getName()
                java.lang.Object r0 = r0.get(r1)
                r1 = r0
                java.lang.String r1 = (java.lang.String) r1
                if (r1 != 0) goto Lb3
                java.lang.String r1 = r8.getSimpleName()
            Lb3:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.C2702d.a.m14197a(java.lang.Class):java.lang.String");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        List m14094i;
        Map<Class<? extends InterfaceC2444c<?>>, Integer> m13984g;
        int m14149a;
        String m14363w0;
        String m14363w02;
        int i6 = 0;
        m14094i = C2662m.m14094i(InterfaceC3020a.class, InterfaceC3031l.class, InterfaceC3035p.class, InterfaceC3036q.class, InterfaceC3037r.class, InterfaceC3038s.class, InterfaceC3039t.class, InterfaceC3040u.class, InterfaceC3041v.class, InterfaceC3042w.class, InterfaceC3021b.class, InterfaceC3022c.class, InterfaceC3023d.class, InterfaceC3024e.class, InterfaceC3025f.class, InterfaceC3026g.class, InterfaceC3027h.class, InterfaceC3028i.class, InterfaceC3029j.class, InterfaceC3030k.class, InterfaceC3032m.class, InterfaceC3033n.class, InterfaceC3034o.class);
        ArrayList arrayList = new ArrayList(C2663n.m14101p(m14094i, 10));
        for (Object obj : m14094i) {
            int i7 = i6 + 1;
            if (i6 < 0) {
                C2662m.m14100o();
            }
            arrayList.add(C2447f.m13276a((Class) obj, Integer.valueOf(i6)));
            i6 = i7;
        }
        m13984g = C2644a0.m13984g(arrayList);
        f12445g = m13984g;
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("boolean", "kotlin.Boolean");
        hashMap.put("char", "kotlin.Char");
        hashMap.put("byte", "kotlin.Byte");
        hashMap.put("short", "kotlin.Short");
        hashMap.put("int", "kotlin.Int");
        hashMap.put("float", "kotlin.Float");
        hashMap.put("long", "kotlin.Long");
        hashMap.put("double", "kotlin.Double");
        f12446h = hashMap;
        HashMap<String, String> hashMap2 = new HashMap<>();
        hashMap2.put("java.lang.Boolean", "kotlin.Boolean");
        hashMap2.put("java.lang.Character", "kotlin.Char");
        hashMap2.put("java.lang.Byte", "kotlin.Byte");
        hashMap2.put("java.lang.Short", "kotlin.Short");
        hashMap2.put("java.lang.Integer", "kotlin.Int");
        hashMap2.put("java.lang.Float", "kotlin.Float");
        hashMap2.put("java.lang.Long", "kotlin.Long");
        hashMap2.put("java.lang.Double", "kotlin.Double");
        f12447i = hashMap2;
        HashMap<String, String> hashMap3 = new HashMap<>();
        hashMap3.put("java.lang.Object", "kotlin.Any");
        hashMap3.put("java.lang.String", "kotlin.String");
        hashMap3.put("java.lang.CharSequence", "kotlin.CharSequence");
        hashMap3.put("java.lang.Throwable", "kotlin.Throwable");
        hashMap3.put("java.lang.Cloneable", "kotlin.Cloneable");
        hashMap3.put("java.lang.Number", "kotlin.Number");
        hashMap3.put("java.lang.Comparable", "kotlin.Comparable");
        hashMap3.put("java.lang.Enum", "kotlin.Enum");
        hashMap3.put("java.lang.annotation.Annotation", "kotlin.Annotation");
        hashMap3.put("java.lang.Iterable", "kotlin.collections.Iterable");
        hashMap3.put("java.util.Iterator", "kotlin.collections.Iterator");
        hashMap3.put("java.util.Collection", "kotlin.collections.Collection");
        hashMap3.put("java.util.List", "kotlin.collections.List");
        hashMap3.put("java.util.Set", "kotlin.collections.Set");
        hashMap3.put("java.util.ListIterator", "kotlin.collections.ListIterator");
        hashMap3.put("java.util.Map", "kotlin.collections.Map");
        hashMap3.put("java.util.Map$Entry", "kotlin.collections.Map.Entry");
        hashMap3.put("kotlin.jvm.internal.StringCompanionObject", "kotlin.String.Companion");
        hashMap3.put("kotlin.jvm.internal.EnumCompanionObject", "kotlin.Enum.Companion");
        hashMap3.putAll(hashMap);
        hashMap3.putAll(hashMap2);
        Collection<String> values = hashMap.values();
        C2706h.m14204e(values, "primitiveFqNames.values");
        for (String kotlinName : values) {
            StringBuilder sb = new StringBuilder();
            sb.append("kotlin.jvm.internal.");
            C2706h.m14204e(kotlinName, "kotlinName");
            m14363w02 = StringsKt__StringsKt.m14363w0(kotlinName, '.', null, 2, null);
            sb.append(m14363w02);
            sb.append("CompanionObject");
            Pair m13276a = C2447f.m13276a(sb.toString(), kotlinName + ".Companion");
            hashMap3.put(m13276a.getFirst(), m13276a.getSecond());
        }
        for (Map.Entry<Class<? extends InterfaceC2444c<?>>, Integer> entry : f12445g.entrySet()) {
            hashMap3.put(entry.getKey().getName(), "kotlin.Function" + entry.getValue().intValue());
        }
        f12448j = hashMap3;
        m14149a = C2675z.m14149a(hashMap3.size());
        LinkedHashMap linkedHashMap = new LinkedHashMap(m14149a);
        for (Map.Entry entry2 : hashMap3.entrySet()) {
            Object key = entry2.getKey();
            m14363w0 = StringsKt__StringsKt.m14363w0((String) entry2.getValue(), '.', null, 2, null);
            linkedHashMap.put(key, m14363w0);
        }
        f12449k = linkedHashMap;
    }

    public C2702d(Class<?> jClass) {
        C2706h.m14205f(jClass, "jClass");
        this.f12450c = jClass;
    }

    @Override // p130s4.InterfaceC3327c
    /* renamed from: a */
    public String mo14196a() {
        return f12444f.m14197a(mo14194b());
    }

    @Override // kotlin.jvm.internal.InterfaceC2701c
    /* renamed from: b */
    public Class<?> mo14194b() {
        return this.f12450c;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C2702d) && C2706h.m14200a(C2983a.m15213b(this), C2983a.m15213b((InterfaceC3327c) obj));
    }

    public int hashCode() {
        return C2983a.m15213b(this).hashCode();
    }

    public String toString() {
        return mo14194b().toString() + " (Kotlin reflection is not available)";
    }
}
