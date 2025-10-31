package com.google.gson.internal;

import java.lang.reflect.Type;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.google.gson.internal.f */
/* loaded from: classes.dex */
public final class C1922f {

    /* renamed from: a */
    private static final Map<Class<?>, Class<?>> f9144a;

    /* renamed from: b */
    private static final Map<Class<?>, Class<?>> f9145b;

    static {
        HashMap hashMap = new HashMap(16);
        HashMap hashMap2 = new HashMap(16);
        m11107a(hashMap, hashMap2, Boolean.TYPE, Boolean.class);
        m11107a(hashMap, hashMap2, Byte.TYPE, Byte.class);
        m11107a(hashMap, hashMap2, Character.TYPE, Character.class);
        m11107a(hashMap, hashMap2, Double.TYPE, Double.class);
        m11107a(hashMap, hashMap2, Float.TYPE, Float.class);
        m11107a(hashMap, hashMap2, Integer.TYPE, Integer.class);
        m11107a(hashMap, hashMap2, Long.TYPE, Long.class);
        m11107a(hashMap, hashMap2, Short.TYPE, Short.class);
        m11107a(hashMap, hashMap2, Void.TYPE, Void.class);
        f9144a = Collections.unmodifiableMap(hashMap);
        f9145b = Collections.unmodifiableMap(hashMap2);
    }

    /* renamed from: a */
    private static void m11107a(Map<Class<?>, Class<?>> map, Map<Class<?>, Class<?>> map2, Class<?> cls, Class<?> cls2) {
        map.put(cls, cls2);
        map2.put(cls2, cls);
    }

    /* renamed from: b */
    public static boolean m11108b(Type type) {
        return f9144a.containsKey(type);
    }

    /* renamed from: c */
    public static <T> Class<T> m11109c(Class<T> cls) {
        Class<T> cls2 = (Class) f9144a.get(C1917a.m11089b(cls));
        return cls2 == null ? cls : cls2;
    }
}
