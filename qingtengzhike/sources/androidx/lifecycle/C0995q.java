package androidx.lifecycle;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: androidx.lifecycle.q */
/* loaded from: classes.dex */
public class C0995q {

    /* renamed from: a */
    private static Map<Class<?>, Integer> f4368a = new HashMap();

    /* renamed from: b */
    private static Map<Class<?>, List<Constructor<? extends InterfaceC0983h>>> f4369b = new HashMap();

    /* renamed from: a */
    private static InterfaceC0983h m5323a(Constructor<? extends InterfaceC0983h> constructor, Object obj) {
        try {
            return constructor.newInstance(obj);
        } catch (IllegalAccessException e6) {
            throw new RuntimeException(e6);
        } catch (InstantiationException e7) {
            throw new RuntimeException(e7);
        } catch (InvocationTargetException e8) {
            throw new RuntimeException(e8);
        }
    }

    /* renamed from: b */
    private static Constructor<? extends InterfaceC0983h> m5324b(Class<?> cls) {
        try {
            Package r02 = cls.getPackage();
            String canonicalName = cls.getCanonicalName();
            String name = r02 != null ? r02.getName() : "";
            if (!name.isEmpty()) {
                canonicalName = canonicalName.substring(name.length() + 1);
            }
            String m5325c = m5325c(canonicalName);
            if (!name.isEmpty()) {
                m5325c = name + "." + m5325c;
            }
            Constructor declaredConstructor = Class.forName(m5325c).getDeclaredConstructor(cls);
            if (!declaredConstructor.isAccessible()) {
                declaredConstructor.setAccessible(true);
            }
            return declaredConstructor;
        } catch (ClassNotFoundException unused) {
            return null;
        } catch (NoSuchMethodException e6) {
            throw new RuntimeException(e6);
        }
    }

    /* renamed from: c */
    public static String m5325c(String str) {
        return str.replace(".", "_") + "_LifecycleAdapter";
    }

    /* renamed from: d */
    private static int m5326d(Class<?> cls) {
        Integer num = f4368a.get(cls);
        if (num != null) {
            return num.intValue();
        }
        int m5329g = m5329g(cls);
        f4368a.put(cls, Integer.valueOf(m5329g));
        return m5329g;
    }

    /* renamed from: e */
    private static boolean m5327e(Class<?> cls) {
        return cls != null && InterfaceC0991m.class.isAssignableFrom(cls);
    }

    /* renamed from: f */
    static InterfaceC0990l m5328f(Object obj) {
        boolean z5 = obj instanceof InterfaceC0990l;
        boolean z6 = obj instanceof InterfaceC0981g;
        if (z5 && z6) {
            return new FullLifecycleObserverAdapter((InterfaceC0981g) obj, (InterfaceC0990l) obj);
        }
        if (z6) {
            return new FullLifecycleObserverAdapter((InterfaceC0981g) obj, null);
        }
        if (z5) {
            return (InterfaceC0990l) obj;
        }
        Class<?> cls = obj.getClass();
        if (m5326d(cls) != 2) {
            return new ReflectiveGenericLifecycleObserver(obj);
        }
        List<Constructor<? extends InterfaceC0983h>> list = f4369b.get(cls);
        if (list.size() == 1) {
            return new SingleGeneratedAdapterObserver(m5323a(list.get(0), obj));
        }
        InterfaceC0983h[] interfaceC0983hArr = new InterfaceC0983h[list.size()];
        for (int i6 = 0; i6 < list.size(); i6++) {
            interfaceC0983hArr[i6] = m5323a(list.get(i6), obj);
        }
        return new CompositeGeneratedAdaptersObserver(interfaceC0983hArr);
    }

    /* renamed from: g */
    private static int m5329g(Class<?> cls) {
        ArrayList arrayList;
        if (cls.getCanonicalName() == null) {
            return 1;
        }
        Constructor<? extends InterfaceC0983h> m5324b = m5324b(cls);
        if (m5324b != null) {
            f4369b.put(cls, Collections.singletonList(m5324b));
            return 2;
        }
        if (C0973c.f4334c.m5275d(cls)) {
            return 1;
        }
        Class<? super Object> superclass = cls.getSuperclass();
        if (!m5327e(superclass)) {
            arrayList = null;
        } else {
            if (m5326d(superclass) == 1) {
                return 1;
            }
            arrayList = new ArrayList(f4369b.get(superclass));
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            if (m5327e(cls2)) {
                if (m5326d(cls2) == 1) {
                    return 1;
                }
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.addAll(f4369b.get(cls2));
            }
        }
        if (arrayList == null) {
            return 1;
        }
        f4369b.put(cls, arrayList);
        return 2;
    }
}
