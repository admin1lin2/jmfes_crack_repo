package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Deprecated
/* renamed from: androidx.lifecycle.c */
/* loaded from: classes.dex */
final class C0973c {

    /* renamed from: c */
    static C0973c f4334c = new C0973c();

    /* renamed from: a */
    private final Map<Class<?>, a> f4335a = new HashMap();

    /* renamed from: b */
    private final Map<Class<?>, Boolean> f4336b = new HashMap();

    @Deprecated
    /* renamed from: androidx.lifecycle.c$a */
    static class a {

        /* renamed from: a */
        final Map<Lifecycle.Event, List<b>> f4337a = new HashMap();

        /* renamed from: b */
        final Map<b, Lifecycle.Event> f4338b;

        a(Map<b, Lifecycle.Event> map) {
            this.f4338b = map;
            for (Map.Entry<b, Lifecycle.Event> entry : map.entrySet()) {
                Lifecycle.Event value = entry.getValue();
                List<b> list = this.f4337a.get(value);
                if (list == null) {
                    list = new ArrayList<>();
                    this.f4337a.put(value, list);
                }
                list.add(entry.getKey());
            }
        }

        /* renamed from: b */
        private static void m5276b(List<b> list, InterfaceC0992n interfaceC0992n, Lifecycle.Event event, Object obj) {
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    list.get(size).m5278a(interfaceC0992n, event, obj);
                }
            }
        }

        /* renamed from: a */
        void m5277a(InterfaceC0992n interfaceC0992n, Lifecycle.Event event, Object obj) {
            m5276b(this.f4337a.get(event), interfaceC0992n, event, obj);
            m5276b(this.f4337a.get(Lifecycle.Event.ON_ANY), interfaceC0992n, event, obj);
        }
    }

    @Deprecated
    /* renamed from: androidx.lifecycle.c$b */
    static final class b {

        /* renamed from: a */
        final int f4339a;

        /* renamed from: b */
        final Method f4340b;

        b(int i6, Method method) {
            this.f4339a = i6;
            this.f4340b = method;
            method.setAccessible(true);
        }

        /* renamed from: a */
        void m5278a(InterfaceC0992n interfaceC0992n, Lifecycle.Event event, Object obj) {
            try {
                int i6 = this.f4339a;
                if (i6 == 0) {
                    this.f4340b.invoke(obj, new Object[0]);
                } else if (i6 == 1) {
                    this.f4340b.invoke(obj, interfaceC0992n);
                } else {
                    if (i6 != 2) {
                        return;
                    }
                    this.f4340b.invoke(obj, interfaceC0992n, event);
                }
            } catch (IllegalAccessException e6) {
                throw new RuntimeException(e6);
            } catch (InvocationTargetException e7) {
                throw new RuntimeException("Failed to call observer method", e7.getCause());
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f4339a == bVar.f4339a && this.f4340b.getName().equals(bVar.f4340b.getName());
        }

        public int hashCode() {
            return (this.f4339a * 31) + this.f4340b.getName().hashCode();
        }
    }

    C0973c() {
    }

    /* renamed from: a */
    private a m5271a(Class<?> cls, Method[] methodArr) {
        int i6;
        a m5274c;
        Class<? super Object> superclass = cls.getSuperclass();
        HashMap hashMap = new HashMap();
        if (superclass != null && (m5274c = m5274c(superclass)) != null) {
            hashMap.putAll(m5274c.f4338b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            for (Map.Entry<b, Lifecycle.Event> entry : m5274c(cls2).f4338b.entrySet()) {
                m5273e(hashMap, entry.getKey(), entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            methodArr = m5272b(cls);
        }
        boolean z5 = false;
        for (Method method : methodArr) {
            InterfaceC0999u interfaceC0999u = (InterfaceC0999u) method.getAnnotation(InterfaceC0999u.class);
            if (interfaceC0999u != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i6 = 0;
                } else {
                    if (!parameterTypes[0].isAssignableFrom(InterfaceC0992n.class)) {
                        throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                    }
                    i6 = 1;
                }
                Lifecycle.Event value = interfaceC0999u.value();
                if (parameterTypes.length > 1) {
                    if (!parameterTypes[1].isAssignableFrom(Lifecycle.Event.class)) {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    }
                    if (value != Lifecycle.Event.ON_ANY) {
                        throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                    }
                    i6 = 2;
                }
                if (parameterTypes.length > 2) {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
                m5273e(hashMap, new b(i6, method), value, cls);
                z5 = true;
            }
        }
        a aVar = new a(hashMap);
        this.f4335a.put(cls, aVar);
        this.f4336b.put(cls, Boolean.valueOf(z5));
        return aVar;
    }

    /* renamed from: b */
    private Method[] m5272b(Class<?> cls) {
        try {
            return cls.getDeclaredMethods();
        } catch (NoClassDefFoundError e6) {
            throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e6);
        }
    }

    /* renamed from: e */
    private void m5273e(Map<b, Lifecycle.Event> map, b bVar, Lifecycle.Event event, Class<?> cls) {
        Lifecycle.Event event2 = map.get(bVar);
        if (event2 == null || event == event2) {
            if (event2 == null) {
                map.put(bVar, event);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Method " + bVar.f4340b.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + event2 + ", new value " + event);
    }

    /* renamed from: c */
    a m5274c(Class<?> cls) {
        a aVar = this.f4335a.get(cls);
        return aVar != null ? aVar : m5271a(cls, null);
    }

    /* renamed from: d */
    boolean m5275d(Class<?> cls) {
        Boolean bool = this.f4336b.get(cls);
        if (bool != null) {
            return bool.booleanValue();
        }
        Method[] m5272b = m5272b(cls);
        for (Method method : m5272b) {
            if (((InterfaceC0999u) method.getAnnotation(InterfaceC0999u.class)) != null) {
                m5271a(cls, m5272b);
                return true;
            }
        }
        this.f4336b.put(cls, Boolean.FALSE);
        return false;
    }
}
