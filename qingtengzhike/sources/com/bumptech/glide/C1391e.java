package com.bumptech.glide;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.bumptech.glide.e */
/* loaded from: classes.dex */
public class C1391e {

    /* renamed from: a */
    private final Map<Class<?>, Object> f6224a;

    /* renamed from: com.bumptech.glide.e$a */
    static final class a {

        /* renamed from: a */
        private final Map<Class<?>, Object> f6225a = new HashMap();

        a() {
        }

        /* renamed from: b */
        C1391e m7678b() {
            return new C1391e(this);
        }
    }

    C1391e(a aVar) {
        this.f6224a = Collections.unmodifiableMap(new HashMap(aVar.f6225a));
    }

    /* renamed from: a */
    public boolean m7676a(Class<Object> cls) {
        return this.f6224a.containsKey(cls);
    }
}
