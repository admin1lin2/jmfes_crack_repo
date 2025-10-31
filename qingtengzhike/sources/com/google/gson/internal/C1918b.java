package com.google.gson.internal;

import com.google.gson.InterfaceC1907e;
import com.google.gson.JsonIOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.ConcurrentSkipListMap;
import p075k3.C2621a;

/* renamed from: com.google.gson.internal.b */
/* loaded from: classes.dex */
public final class C1918b {

    /* renamed from: a */
    private final Map<Type, InterfaceC1907e<?>> f9106a;

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* renamed from: com.google.gson.internal.b$a */
    class a<T> implements InterfaceC1921e<T> {
        a() {
        }

        @Override // com.google.gson.internal.InterfaceC1921e
        /* renamed from: a */
        public T mo11094a() {
            return (T) new ConcurrentHashMap();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* renamed from: com.google.gson.internal.b$b */
    class b<T> implements InterfaceC1921e<T> {
        b() {
        }

        @Override // com.google.gson.internal.InterfaceC1921e
        /* renamed from: a */
        public T mo11094a() {
            return (T) new TreeMap();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* renamed from: com.google.gson.internal.b$c */
    class c<T> implements InterfaceC1921e<T> {
        c() {
        }

        @Override // com.google.gson.internal.InterfaceC1921e
        /* renamed from: a */
        public T mo11094a() {
            return (T) new LinkedHashMap();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* renamed from: com.google.gson.internal.b$d */
    class d<T> implements InterfaceC1921e<T> {
        d() {
        }

        @Override // com.google.gson.internal.InterfaceC1921e
        /* renamed from: a */
        public T mo11094a() {
            return (T) new LinkedTreeMap();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* renamed from: com.google.gson.internal.b$e */
    class e<T> implements InterfaceC1921e<T> {

        /* renamed from: a */
        private final AbstractC1924h f9111a = AbstractC1924h.m11114b();

        /* renamed from: b */
        final /* synthetic */ Class f9112b;

        /* renamed from: c */
        final /* synthetic */ Type f9113c;

        e(Class cls, Type type) {
            this.f9112b = cls;
            this.f9113c = type;
        }

        @Override // com.google.gson.internal.InterfaceC1921e
        /* renamed from: a */
        public T mo11094a() {
            try {
                return (T) this.f9111a.mo11115c(this.f9112b);
            } catch (Exception e6) {
                throw new RuntimeException("Unable to invoke no-args constructor for " + this.f9113c + ". Registering an InstanceCreator with Gson for this type may fix this problem.", e6);
            }
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* renamed from: com.google.gson.internal.b$f */
    class f<T> implements InterfaceC1921e<T> {

        /* renamed from: a */
        final /* synthetic */ InterfaceC1907e f9115a;

        /* renamed from: b */
        final /* synthetic */ Type f9116b;

        f(InterfaceC1907e interfaceC1907e, Type type) {
            this.f9115a = interfaceC1907e;
            this.f9116b = type;
        }

        @Override // com.google.gson.internal.InterfaceC1921e
        /* renamed from: a */
        public T mo11094a() {
            return (T) this.f9115a.m11041a(this.f9116b);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* renamed from: com.google.gson.internal.b$g */
    class g<T> implements InterfaceC1921e<T> {

        /* renamed from: a */
        final /* synthetic */ InterfaceC1907e f9118a;

        /* renamed from: b */
        final /* synthetic */ Type f9119b;

        g(InterfaceC1907e interfaceC1907e, Type type) {
            this.f9118a = interfaceC1907e;
            this.f9119b = type;
        }

        @Override // com.google.gson.internal.InterfaceC1921e
        /* renamed from: a */
        public T mo11094a() {
            return (T) this.f9118a.m11041a(this.f9119b);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* renamed from: com.google.gson.internal.b$h */
    class h<T> implements InterfaceC1921e<T> {

        /* renamed from: a */
        final /* synthetic */ Constructor f9121a;

        h(Constructor constructor) {
            this.f9121a = constructor;
        }

        @Override // com.google.gson.internal.InterfaceC1921e
        /* renamed from: a */
        public T mo11094a() {
            try {
                return (T) this.f9121a.newInstance(null);
            } catch (IllegalAccessException e6) {
                throw new AssertionError(e6);
            } catch (InstantiationException e7) {
                throw new RuntimeException("Failed to invoke " + this.f9121a + " with no args", e7);
            } catch (InvocationTargetException e8) {
                throw new RuntimeException("Failed to invoke " + this.f9121a + " with no args", e8.getTargetException());
            }
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* renamed from: com.google.gson.internal.b$i */
    class i<T> implements InterfaceC1921e<T> {
        i() {
        }

        @Override // com.google.gson.internal.InterfaceC1921e
        /* renamed from: a */
        public T mo11094a() {
            return (T) new TreeSet();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* renamed from: com.google.gson.internal.b$j */
    class j<T> implements InterfaceC1921e<T> {

        /* renamed from: a */
        final /* synthetic */ Type f9124a;

        j(Type type) {
            this.f9124a = type;
        }

        @Override // com.google.gson.internal.InterfaceC1921e
        /* renamed from: a */
        public T mo11094a() {
            Type type = this.f9124a;
            if (!(type instanceof ParameterizedType)) {
                throw new JsonIOException("Invalid EnumSet type: " + this.f9124a.toString());
            }
            Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
            if (type2 instanceof Class) {
                return (T) EnumSet.noneOf((Class) type2);
            }
            throw new JsonIOException("Invalid EnumSet type: " + this.f9124a.toString());
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* renamed from: com.google.gson.internal.b$k */
    class k<T> implements InterfaceC1921e<T> {
        k() {
        }

        @Override // com.google.gson.internal.InterfaceC1921e
        /* renamed from: a */
        public T mo11094a() {
            return (T) new LinkedHashSet();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* renamed from: com.google.gson.internal.b$l */
    class l<T> implements InterfaceC1921e<T> {
        l() {
        }

        @Override // com.google.gson.internal.InterfaceC1921e
        /* renamed from: a */
        public T mo11094a() {
            return (T) new ArrayDeque();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* renamed from: com.google.gson.internal.b$m */
    class m<T> implements InterfaceC1921e<T> {
        m() {
        }

        @Override // com.google.gson.internal.InterfaceC1921e
        /* renamed from: a */
        public T mo11094a() {
            return (T) new ArrayList();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* renamed from: com.google.gson.internal.b$n */
    class n<T> implements InterfaceC1921e<T> {
        n() {
        }

        @Override // com.google.gson.internal.InterfaceC1921e
        /* renamed from: a */
        public T mo11094a() {
            return (T) new ConcurrentSkipListMap();
        }
    }

    public C1918b(Map<Type, InterfaceC1907e<?>> map) {
        this.f9106a = map;
    }

    /* renamed from: b */
    private <T> InterfaceC1921e<T> m11090b(Class<? super T> cls) {
        try {
            Constructor<? super T> declaredConstructor = cls.getDeclaredConstructor(new Class[0]);
            if (!declaredConstructor.isAccessible()) {
                declaredConstructor.setAccessible(true);
            }
            return new h(declaredConstructor);
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    /* renamed from: c */
    private <T> InterfaceC1921e<T> m11091c(Type type, Class<? super T> cls) {
        if (Collection.class.isAssignableFrom(cls)) {
            return SortedSet.class.isAssignableFrom(cls) ? new i() : EnumSet.class.isAssignableFrom(cls) ? new j(type) : Set.class.isAssignableFrom(cls) ? new k() : Queue.class.isAssignableFrom(cls) ? new l() : new m();
        }
        if (Map.class.isAssignableFrom(cls)) {
            return ConcurrentNavigableMap.class.isAssignableFrom(cls) ? new n() : ConcurrentMap.class.isAssignableFrom(cls) ? new a() : SortedMap.class.isAssignableFrom(cls) ? new b() : (!(type instanceof ParameterizedType) || String.class.isAssignableFrom(C2621a.m13919b(((ParameterizedType) type).getActualTypeArguments()[0]).m13921c())) ? new d() : new c();
        }
        return null;
    }

    /* renamed from: d */
    private <T> InterfaceC1921e<T> m11092d(Type type, Class<? super T> cls) {
        return new e(cls, type);
    }

    /* renamed from: a */
    public <T> InterfaceC1921e<T> m11093a(C2621a<T> c2621a) {
        Type m13922e = c2621a.m13922e();
        Class<? super T> m13921c = c2621a.m13921c();
        InterfaceC1907e<?> interfaceC1907e = this.f9106a.get(m13922e);
        if (interfaceC1907e != null) {
            return new f(interfaceC1907e, m13922e);
        }
        InterfaceC1907e<?> interfaceC1907e2 = this.f9106a.get(m13921c);
        if (interfaceC1907e2 != null) {
            return new g(interfaceC1907e2, m13922e);
        }
        InterfaceC1921e<T> m11090b = m11090b(m13921c);
        if (m11090b != null) {
            return m11090b;
        }
        InterfaceC1921e<T> m11091c = m11091c(m13922e, m13921c);
        return m11091c != null ? m11091c : m11092d(m13922e, m13921c);
    }

    public String toString() {
        return this.f9106a.toString();
    }
}
