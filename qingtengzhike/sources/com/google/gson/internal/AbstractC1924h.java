package com.google.gson.internal;

import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

/* renamed from: com.google.gson.internal.h */
/* loaded from: classes.dex */
public abstract class AbstractC1924h {

    /* renamed from: com.google.gson.internal.h$a */
    static class a extends AbstractC1924h {

        /* renamed from: a */
        final /* synthetic */ Method f9149a;

        /* renamed from: b */
        final /* synthetic */ Object f9150b;

        a(Method method, Object obj) {
            this.f9149a = method;
            this.f9150b = obj;
        }

        @Override // com.google.gson.internal.AbstractC1924h
        /* renamed from: c */
        public <T> T mo11115c(Class<T> cls) {
            AbstractC1924h.m11113a(cls);
            return (T) this.f9149a.invoke(this.f9150b, cls);
        }
    }

    /* renamed from: com.google.gson.internal.h$b */
    static class b extends AbstractC1924h {

        /* renamed from: a */
        final /* synthetic */ Method f9151a;

        /* renamed from: b */
        final /* synthetic */ int f9152b;

        b(Method method, int i6) {
            this.f9151a = method;
            this.f9152b = i6;
        }

        @Override // com.google.gson.internal.AbstractC1924h
        /* renamed from: c */
        public <T> T mo11115c(Class<T> cls) {
            AbstractC1924h.m11113a(cls);
            return (T) this.f9151a.invoke(null, cls, Integer.valueOf(this.f9152b));
        }
    }

    /* renamed from: com.google.gson.internal.h$c */
    static class c extends AbstractC1924h {

        /* renamed from: a */
        final /* synthetic */ Method f9153a;

        c(Method method) {
            this.f9153a = method;
        }

        @Override // com.google.gson.internal.AbstractC1924h
        /* renamed from: c */
        public <T> T mo11115c(Class<T> cls) {
            AbstractC1924h.m11113a(cls);
            return (T) this.f9153a.invoke(null, cls, Object.class);
        }
    }

    /* renamed from: com.google.gson.internal.h$d */
    static class d extends AbstractC1924h {
        d() {
        }

        @Override // com.google.gson.internal.AbstractC1924h
        /* renamed from: c */
        public <T> T mo11115c(Class<T> cls) {
            throw new UnsupportedOperationException("Cannot allocate " + cls);
        }
    }

    /* renamed from: a */
    static void m11113a(Class<?> cls) {
        int modifiers = cls.getModifiers();
        if (Modifier.isInterface(modifiers)) {
            throw new UnsupportedOperationException("Interface can't be instantiated! Interface name: " + cls.getName());
        }
        if (Modifier.isAbstract(modifiers)) {
            throw new UnsupportedOperationException("Abstract class can't be instantiated! Class name: " + cls.getName());
        }
    }

    /* renamed from: b */
    public static AbstractC1924h m11114b() {
        try {
            Class<?> cls = Class.forName("sun.misc.Unsafe");
            Field declaredField = cls.getDeclaredField("theUnsafe");
            declaredField.setAccessible(true);
            return new a(cls.getMethod("allocateInstance", Class.class), declaredField.get(null));
        } catch (Exception unused) {
            try {
                try {
                    Method declaredMethod = ObjectStreamClass.class.getDeclaredMethod("getConstructorId", Class.class);
                    declaredMethod.setAccessible(true);
                    int intValue = ((Integer) declaredMethod.invoke(null, Object.class)).intValue();
                    Method declaredMethod2 = ObjectStreamClass.class.getDeclaredMethod("newInstance", Class.class, Integer.TYPE);
                    declaredMethod2.setAccessible(true);
                    return new b(declaredMethod2, intValue);
                } catch (Exception unused2) {
                    return new d();
                }
            } catch (Exception unused3) {
                Method declaredMethod3 = ObjectInputStream.class.getDeclaredMethod("newInstance", Class.class, Class.class);
                declaredMethod3.setAccessible(true);
                return new c(declaredMethod3);
            }
        }
    }

    /* renamed from: c */
    public abstract <T> T mo11115c(Class<T> cls);
}
