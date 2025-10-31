package p077k5;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.logging.Level;
import org.greenrobot.eventbus.EventBusException;
import org.greenrobot.eventbus.ThreadMode;
import p091m5.InterfaceC2985b;

/* renamed from: k5.c */
/* loaded from: classes.dex */
public class C2625c {

    /* renamed from: s */
    static volatile C2625c f12329s;

    /* renamed from: t */
    private static final C2626d f12330t = new C2626d();

    /* renamed from: u */
    private static final Map<Class<?>, List<Class<?>>> f12331u = new HashMap();

    /* renamed from: a */
    private final Map<Class<?>, CopyOnWriteArrayList<C2638p>> f12332a;

    /* renamed from: b */
    private final Map<Object, List<Class<?>>> f12333b;

    /* renamed from: c */
    private final Map<Class<?>, Object> f12334c;

    /* renamed from: d */
    private final ThreadLocal<c> f12335d;

    /* renamed from: e */
    private final InterfaceC2629g f12336e;

    /* renamed from: f */
    private final InterfaceC2633k f12337f;

    /* renamed from: g */
    private final RunnableC2624b f12338g;

    /* renamed from: h */
    private final RunnableC2623a f12339h;

    /* renamed from: i */
    private final C2637o f12340i;

    /* renamed from: j */
    private final ExecutorService f12341j;

    /* renamed from: k */
    private final boolean f12342k;

    /* renamed from: l */
    private final boolean f12343l;

    /* renamed from: m */
    private final boolean f12344m;

    /* renamed from: n */
    private final boolean f12345n;

    /* renamed from: o */
    private final boolean f12346o;

    /* renamed from: p */
    private final boolean f12347p;

    /* renamed from: q */
    private final int f12348q;

    /* renamed from: r */
    private final InterfaceC2628f f12349r;

    /* renamed from: k5.c$a */
    class a extends ThreadLocal<c> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public c initialValue() {
            return new c();
        }
    }

    /* renamed from: k5.c$b */
    static /* synthetic */ class b {

        /* renamed from: a */
        static final /* synthetic */ int[] f12351a;

        static {
            int[] iArr = new int[ThreadMode.values().length];
            f12351a = iArr;
            try {
                iArr[ThreadMode.POSTING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12351a[ThreadMode.MAIN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12351a[ThreadMode.MAIN_ORDERED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f12351a[ThreadMode.BACKGROUND.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f12351a[ThreadMode.ASYNC.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* renamed from: k5.c$c */
    static final class c {

        /* renamed from: a */
        final List<Object> f12352a = new ArrayList();

        /* renamed from: b */
        boolean f12353b;

        /* renamed from: c */
        boolean f12354c;

        /* renamed from: d */
        C2638p f12355d;

        /* renamed from: e */
        Object f12356e;

        /* renamed from: f */
        boolean f12357f;

        c() {
        }
    }

    public C2625c() {
        this(f12330t);
    }

    C2625c(C2626d c2626d) {
        this.f12335d = new a();
        this.f12349r = c2626d.m13945b();
        this.f12332a = new HashMap();
        this.f12333b = new HashMap();
        this.f12334c = new ConcurrentHashMap();
        InterfaceC2629g m13946c = c2626d.m13946c();
        this.f12336e = m13946c;
        this.f12337f = m13946c != null ? m13946c.mo13951a(this) : null;
        this.f12338g = new RunnableC2624b(this);
        this.f12339h = new RunnableC2623a(this);
        List<InterfaceC2985b> list = c2626d.f12368j;
        this.f12348q = list != null ? list.size() : 0;
        this.f12340i = new C2637o(c2626d.f12368j, c2626d.f12366h, c2626d.f12365g);
        this.f12343l = c2626d.f12359a;
        this.f12344m = c2626d.f12360b;
        this.f12345n = c2626d.f12361c;
        this.f12346o = c2626d.f12362d;
        this.f12342k = c2626d.f12363e;
        this.f12347p = c2626d.f12364f;
        this.f12341j = c2626d.f12367i;
    }

    /* renamed from: a */
    static void m13925a(List<Class<?>> list, Class<?>[] clsArr) {
        for (Class<?> cls : clsArr) {
            if (!list.contains(cls)) {
                list.add(cls);
                m13925a(list, cls.getInterfaces());
            }
        }
    }

    /* renamed from: b */
    private void m13926b(C2638p c2638p, Object obj) {
        if (obj != null) {
            m13933n(c2638p, obj, m13929i());
        }
    }

    /* renamed from: c */
    public static C2625c m13927c() {
        C2625c c2625c = f12329s;
        if (c2625c == null) {
            synchronized (C2625c.class) {
                c2625c = f12329s;
                if (c2625c == null) {
                    c2625c = new C2625c();
                    f12329s = c2625c;
                }
            }
        }
        return c2625c;
    }

    /* renamed from: f */
    private void m13928f(C2638p c2638p, Object obj, Throwable th) {
        if (!(obj instanceof C2635m)) {
            if (this.f12342k) {
                throw new EventBusException("Invoking subscriber failed", th);
            }
            if (this.f12343l) {
                this.f12349r.mo13948b(Level.SEVERE, "Could not dispatch event: " + obj.getClass() + " to subscribing class " + c2638p.f12406a.getClass(), th);
            }
            if (this.f12345n) {
                m13940k(new C2635m(this, th, obj, c2638p.f12406a));
                return;
            }
            return;
        }
        if (this.f12343l) {
            InterfaceC2628f interfaceC2628f = this.f12349r;
            Level level = Level.SEVERE;
            interfaceC2628f.mo13948b(level, "SubscriberExceptionEvent subscriber " + c2638p.f12406a.getClass() + " threw an exception", th);
            C2635m c2635m = (C2635m) obj;
            this.f12349r.mo13948b(level, "Initial event " + c2635m.f12386c + " caused exception in " + c2635m.f12387d, c2635m.f12385b);
        }
    }

    /* renamed from: i */
    private boolean m13929i() {
        InterfaceC2629g interfaceC2629g = this.f12336e;
        return interfaceC2629g == null || interfaceC2629g.mo13952b();
    }

    /* renamed from: j */
    private static List<Class<?>> m13930j(Class<?> cls) {
        List<Class<?>> list;
        Map<Class<?>, List<Class<?>>> map = f12331u;
        synchronized (map) {
            list = map.get(cls);
            if (list == null) {
                list = new ArrayList<>();
                for (Class<?> cls2 = cls; cls2 != null; cls2 = cls2.getSuperclass()) {
                    list.add(cls2);
                    m13925a(list, cls2.getInterfaces());
                }
                f12331u.put(cls, list);
            }
        }
        return list;
    }

    /* renamed from: l */
    private void m13931l(Object obj, c cVar) {
        boolean m13932m;
        Class<?> cls = obj.getClass();
        if (this.f12347p) {
            List<Class<?>> m13930j = m13930j(cls);
            int size = m13930j.size();
            m13932m = false;
            for (int i6 = 0; i6 < size; i6++) {
                m13932m |= m13932m(obj, cVar, m13930j.get(i6));
            }
        } else {
            m13932m = m13932m(obj, cVar, cls);
        }
        if (m13932m) {
            return;
        }
        if (this.f12344m) {
            this.f12349r.mo13947a(Level.FINE, "No subscribers registered for event " + cls);
        }
        if (!this.f12346o || cls == C2630h.class || cls == C2635m.class) {
            return;
        }
        m13940k(new C2630h(this, obj));
    }

    /* renamed from: m */
    private boolean m13932m(Object obj, c cVar, Class<?> cls) {
        CopyOnWriteArrayList<C2638p> copyOnWriteArrayList;
        synchronized (this) {
            copyOnWriteArrayList = this.f12332a.get(cls);
        }
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        Iterator<C2638p> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            C2638p next = it.next();
            cVar.f12356e = obj;
            cVar.f12355d = next;
            try {
                m13933n(next, obj, cVar.f12354c);
                if (cVar.f12357f) {
                    return true;
                }
            } finally {
                cVar.f12356e = null;
                cVar.f12355d = null;
                cVar.f12357f = false;
            }
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0046, code lost:
    
        if (r5 != null) goto L23;
     */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m13933n(p077k5.C2638p r3, java.lang.Object r4, boolean r5) {
        /*
            r2 = this;
            int[] r0 = p077k5.C2625c.b.f12351a
            k5.n r1 = r3.f12407b
            org.greenrobot.eventbus.ThreadMode r1 = r1.f12389b
            int r1 = r1.ordinal()
            r0 = r0[r1]
            r1 = 1
            if (r0 == r1) goto L52
            r1 = 2
            if (r0 == r1) goto L49
            r1 = 3
            if (r0 == r1) goto L44
            r1 = 4
            if (r0 == r1) goto L3c
            r5 = 5
            if (r0 != r5) goto L21
            k5.a r5 = r2.f12339h
            r5.mo13924a(r3, r4)
            goto L55
        L21:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r0 = "Unknown thread mode: "
            r5.append(r0)
            k5.n r3 = r3.f12407b
            org.greenrobot.eventbus.ThreadMode r3 = r3.f12389b
            r5.append(r3)
            java.lang.String r3 = r5.toString()
            r4.<init>(r3)
            throw r4
        L3c:
            if (r5 == 0) goto L52
            k5.b r5 = r2.f12338g
            r5.mo13924a(r3, r4)
            goto L55
        L44:
            k5.k r5 = r2.f12337f
            if (r5 == 0) goto L52
            goto L4e
        L49:
            if (r5 == 0) goto L4c
            goto L52
        L4c:
            k5.k r5 = r2.f12337f
        L4e:
            r5.mo13924a(r3, r4)
            goto L55
        L52:
            r2.m13939h(r3, r4)
        L55:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p077k5.C2625c.m13933n(k5.p, java.lang.Object, boolean):void");
    }

    /* renamed from: p */
    private void m13934p(Object obj, C2636n c2636n) {
        Class<?> cls = c2636n.f12390c;
        C2638p c2638p = new C2638p(obj, c2636n);
        CopyOnWriteArrayList<C2638p> copyOnWriteArrayList = this.f12332a.get(cls);
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            this.f12332a.put(cls, copyOnWriteArrayList);
        } else if (copyOnWriteArrayList.contains(c2638p)) {
            throw new EventBusException("Subscriber " + obj.getClass() + " already registered to event " + cls);
        }
        int size = copyOnWriteArrayList.size();
        for (int i6 = 0; i6 <= size; i6++) {
            if (i6 == size || c2636n.f12391d > copyOnWriteArrayList.get(i6).f12407b.f12391d) {
                copyOnWriteArrayList.add(i6, c2638p);
                break;
            }
        }
        List<Class<?>> list = this.f12333b.get(obj);
        if (list == null) {
            list = new ArrayList<>();
            this.f12333b.put(obj, list);
        }
        list.add(cls);
        if (c2636n.f12392e) {
            if (!this.f12347p) {
                m13926b(c2638p, this.f12334c.get(cls));
                return;
            }
            for (Map.Entry<Class<?>, Object> entry : this.f12334c.entrySet()) {
                if (cls.isAssignableFrom(entry.getKey())) {
                    m13926b(c2638p, entry.getValue());
                }
            }
        }
    }

    /* renamed from: r */
    private void m13935r(Object obj, Class<?> cls) {
        CopyOnWriteArrayList<C2638p> copyOnWriteArrayList = this.f12332a.get(cls);
        if (copyOnWriteArrayList != null) {
            int size = copyOnWriteArrayList.size();
            int i6 = 0;
            while (i6 < size) {
                C2638p c2638p = copyOnWriteArrayList.get(i6);
                if (c2638p.f12406a == obj) {
                    c2638p.f12408c = false;
                    copyOnWriteArrayList.remove(i6);
                    i6--;
                    size--;
                }
                i6++;
            }
        }
    }

    /* renamed from: d */
    ExecutorService m13936d() {
        return this.f12341j;
    }

    /* renamed from: e */
    public InterfaceC2628f m13937e() {
        return this.f12349r;
    }

    /* renamed from: g */
    void m13938g(C2631i c2631i) {
        Object obj = c2631i.f12379a;
        C2638p c2638p = c2631i.f12380b;
        C2631i.m13954b(c2631i);
        if (c2638p.f12408c) {
            m13939h(c2638p, obj);
        }
    }

    /* renamed from: h */
    void m13939h(C2638p c2638p, Object obj) {
        try {
            c2638p.f12407b.f12388a.invoke(c2638p.f12406a, obj);
        } catch (IllegalAccessException e6) {
            throw new IllegalStateException("Unexpected exception", e6);
        } catch (InvocationTargetException e7) {
            m13928f(c2638p, obj, e7.getCause());
        }
    }

    /* renamed from: k */
    public void m13940k(Object obj) {
        c cVar = this.f12335d.get();
        List<Object> list = cVar.f12352a;
        list.add(obj);
        if (cVar.f12353b) {
            return;
        }
        cVar.f12354c = m13929i();
        cVar.f12353b = true;
        if (cVar.f12357f) {
            throw new EventBusException("Internal error. Abort state was not reset");
        }
        while (true) {
            try {
                if (list.isEmpty()) {
                    return;
                } else {
                    m13931l(list.remove(0), cVar);
                }
            } finally {
                cVar.f12353b = false;
                cVar.f12354c = false;
            }
        }
    }

    /* renamed from: o */
    public void m13941o(Object obj) {
        List<C2636n> m13965a = this.f12340i.m13965a(obj.getClass());
        synchronized (this) {
            Iterator<C2636n> it = m13965a.iterator();
            while (it.hasNext()) {
                m13934p(obj, it.next());
            }
        }
    }

    /* renamed from: q */
    public synchronized void m13942q(Object obj) {
        List<Class<?>> list = this.f12333b.get(obj);
        if (list != null) {
            Iterator<Class<?>> it = list.iterator();
            while (it.hasNext()) {
                m13935r(obj, it.next());
            }
            this.f12333b.remove(obj);
        } else {
            this.f12349r.mo13947a(Level.WARNING, "Subscriber to unregister was not registered before: " + obj.getClass());
        }
    }

    public String toString() {
        return "EventBus[indexCount=" + this.f12348q + ", eventInheritance=" + this.f12347p + "]";
    }
}
