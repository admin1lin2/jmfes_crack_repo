package p077k5;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.greenrobot.eventbus.EventBusException;
import p091m5.InterfaceC2984a;
import p091m5.InterfaceC2985b;

/* renamed from: k5.o */
/* loaded from: classes.dex */
class C2637o {

    /* renamed from: d */
    private static final Map<Class<?>, List<C2636n>> f12394d = new ConcurrentHashMap();

    /* renamed from: e */
    private static final a[] f12395e = new a[4];

    /* renamed from: a */
    private List<InterfaceC2985b> f12396a;

    /* renamed from: b */
    private final boolean f12397b;

    /* renamed from: c */
    private final boolean f12398c;

    /* renamed from: k5.o$a */
    static class a {

        /* renamed from: a */
        final List<C2636n> f12399a = new ArrayList();

        /* renamed from: b */
        final Map<Class, Object> f12400b = new HashMap();

        /* renamed from: c */
        final Map<String, Class> f12401c = new HashMap();

        /* renamed from: d */
        final StringBuilder f12402d = new StringBuilder(128);

        /* renamed from: e */
        Class<?> f12403e;

        /* renamed from: f */
        Class<?> f12404f;

        /* renamed from: g */
        boolean f12405g;

        a() {
        }

        /* renamed from: b */
        private boolean m13966b(Method method, Class<?> cls) {
            this.f12402d.setLength(0);
            this.f12402d.append(method.getName());
            StringBuilder sb = this.f12402d;
            sb.append('>');
            sb.append(cls.getName());
            String sb2 = this.f12402d.toString();
            Class<?> declaringClass = method.getDeclaringClass();
            Class put = this.f12401c.put(sb2, declaringClass);
            if (put == null || put.isAssignableFrom(declaringClass)) {
                return true;
            }
            this.f12401c.put(sb2, put);
            return false;
        }

        /* renamed from: a */
        boolean m13967a(Method method, Class<?> cls) {
            Object put = this.f12400b.put(cls, method);
            if (put == null) {
                return true;
            }
            if (put instanceof Method) {
                if (!m13966b((Method) put, cls)) {
                    throw new IllegalStateException();
                }
                this.f12400b.put(cls, this);
            }
            return m13966b(method, cls);
        }

        /* renamed from: c */
        void m13968c(Class<?> cls) {
            this.f12404f = cls;
            this.f12403e = cls;
            this.f12405g = false;
        }

        /* renamed from: d */
        void m13969d() {
            if (!this.f12405g) {
                Class<? super Object> superclass = this.f12404f.getSuperclass();
                this.f12404f = superclass;
                String name = superclass.getName();
                if (!name.startsWith("java.") && !name.startsWith("javax.") && !name.startsWith("android.") && !name.startsWith("androidx.")) {
                    return;
                }
            }
            this.f12404f = null;
        }

        /* renamed from: e */
        void m13970e() {
            this.f12399a.clear();
            this.f12400b.clear();
            this.f12401c.clear();
            this.f12402d.setLength(0);
            this.f12403e = null;
            this.f12404f = null;
            this.f12405g = false;
        }
    }

    C2637o(List<InterfaceC2985b> list, boolean z5, boolean z6) {
        this.f12396a = list;
        this.f12397b = z5;
        this.f12398c = z6;
    }

    /* renamed from: b */
    private List<C2636n> m13959b(Class<?> cls) {
        a m13964g = m13964g();
        m13964g.m13968c(cls);
        while (m13964g.f12404f != null) {
            m13963f(m13964g);
            m13961d(m13964g);
            m13964g.m13969d();
        }
        return m13962e(m13964g);
    }

    /* renamed from: c */
    private List<C2636n> m13960c(Class<?> cls) {
        a m13964g = m13964g();
        m13964g.m13968c(cls);
        while (m13964g.f12404f != null) {
            m13961d(m13964g);
            m13964g.m13969d();
        }
        return m13962e(m13964g);
    }

    /* renamed from: d */
    private void m13961d(a aVar) {
        StringBuilder sb;
        String str;
        Method[] methods;
        try {
            try {
                methods = aVar.f12404f.getDeclaredMethods();
            } catch (LinkageError e6) {
                String str2 = "Could not inspect methods of " + aVar.f12404f.getName();
                if (this.f12398c) {
                    sb = new StringBuilder();
                    sb.append(str2);
                    str = ". Please consider using EventBus annotation processor to avoid reflection.";
                } else {
                    sb = new StringBuilder();
                    sb.append(str2);
                    str = ". Please make this class visible to EventBus annotation processor to avoid reflection.";
                }
                sb.append(str);
                throw new EventBusException(sb.toString(), e6);
            }
        } catch (Throwable unused) {
            methods = aVar.f12404f.getMethods();
            aVar.f12405g = true;
        }
        for (Method method : methods) {
            int modifiers = method.getModifiers();
            if ((modifiers & 1) != 0 && (modifiers & 5192) == 0) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length == 1) {
                    InterfaceC2634l interfaceC2634l = (InterfaceC2634l) method.getAnnotation(InterfaceC2634l.class);
                    if (interfaceC2634l != null) {
                        Class<?> cls = parameterTypes[0];
                        if (aVar.m13967a(method, cls)) {
                            aVar.f12399a.add(new C2636n(method, cls, interfaceC2634l.threadMode(), interfaceC2634l.priority(), interfaceC2634l.sticky()));
                        }
                    }
                } else if (this.f12397b && method.isAnnotationPresent(InterfaceC2634l.class)) {
                    throw new EventBusException("@Subscribe method " + (method.getDeclaringClass().getName() + "." + method.getName()) + "must have exactly 1 parameter but has " + parameterTypes.length);
                }
            } else if (this.f12397b && method.isAnnotationPresent(InterfaceC2634l.class)) {
                throw new EventBusException((method.getDeclaringClass().getName() + "." + method.getName()) + " is a illegal @Subscribe method: must be public, non-static, and non-abstract");
            }
        }
    }

    /* renamed from: e */
    private List<C2636n> m13962e(a aVar) {
        ArrayList arrayList = new ArrayList(aVar.f12399a);
        aVar.m13970e();
        synchronized (f12395e) {
            int i6 = 0;
            while (true) {
                if (i6 >= 4) {
                    break;
                }
                a[] aVarArr = f12395e;
                if (aVarArr[i6] == null) {
                    aVarArr[i6] = aVar;
                    break;
                }
                i6++;
            }
        }
        return arrayList;
    }

    /* renamed from: f */
    private InterfaceC2984a m13963f(a aVar) {
        aVar.getClass();
        List<InterfaceC2985b> list = this.f12396a;
        if (list == null) {
            return null;
        }
        Iterator<InterfaceC2985b> it = list.iterator();
        while (it.hasNext()) {
            it.next().m15214a(aVar.f12404f);
        }
        return null;
    }

    /* renamed from: g */
    private a m13964g() {
        synchronized (f12395e) {
            for (int i6 = 0; i6 < 4; i6++) {
                a[] aVarArr = f12395e;
                a aVar = aVarArr[i6];
                if (aVar != null) {
                    aVarArr[i6] = null;
                    return aVar;
                }
            }
            return new a();
        }
    }

    /* renamed from: a */
    List<C2636n> m13965a(Class<?> cls) {
        Map<Class<?>, List<C2636n>> map = f12394d;
        List<C2636n> list = map.get(cls);
        if (list != null) {
            return list;
        }
        List<C2636n> m13960c = this.f12398c ? m13960c(cls) : m13959b(cls);
        if (!m13960c.isEmpty()) {
            map.put(cls, m13960c);
            return m13960c;
        }
        throw new EventBusException("Subscriber " + cls + " and its super classes have no public methods with the @Subscribe annotation");
    }
}
