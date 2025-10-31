package androidx.startup;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p120r0.C3290b;
import p120r0.InterfaceC3289a;
import p126s0.C3313b;

/* renamed from: androidx.startup.a */
/* loaded from: classes.dex */
public final class C1144a {

    /* renamed from: d */
    private static volatile C1144a f5250d;

    /* renamed from: e */
    private static final Object f5251e = new Object();

    /* renamed from: c */
    final Context f5254c;

    /* renamed from: b */
    final Set<Class<? extends InterfaceC3289a<?>>> f5253b = new HashSet();

    /* renamed from: a */
    final Map<Class<?>, Object> f5252a = new HashMap();

    C1144a(Context context) {
        this.f5254c = context.getApplicationContext();
    }

    /* renamed from: d */
    private <T> T m6725d(Class<? extends InterfaceC3289a<?>> cls, Set<Class<?>> set) {
        T t5;
        if (C3313b.m16655d()) {
            try {
                C3313b.m16652a(cls.getSimpleName());
            } finally {
                C3313b.m16653b();
            }
        }
        if (set.contains(cls)) {
            throw new IllegalStateException(String.format("Cannot initialize %s. Cycle detected.", cls.getName()));
        }
        if (this.f5252a.containsKey(cls)) {
            t5 = (T) this.f5252a.get(cls);
        } else {
            set.add(cls);
            try {
                InterfaceC3289a<?> newInstance = cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                List<Class<? extends InterfaceC3289a<?>>> mo4392a = newInstance.mo4392a();
                if (!mo4392a.isEmpty()) {
                    for (Class<? extends InterfaceC3289a<?>> cls2 : mo4392a) {
                        if (!this.f5252a.containsKey(cls2)) {
                            m6725d(cls2, set);
                        }
                    }
                }
                t5 = (T) newInstance.mo4393b(this.f5254c);
                set.remove(cls);
                this.f5252a.put(cls, t5);
            } catch (Throwable th) {
                throw new StartupException(th);
            }
        }
        return t5;
    }

    /* renamed from: e */
    public static C1144a m6726e(Context context) {
        if (f5250d == null) {
            synchronized (f5251e) {
                if (f5250d == null) {
                    f5250d = new C1144a(context);
                }
            }
        }
        return f5250d;
    }

    /* renamed from: a */
    void m6727a() {
        try {
            try {
                C3313b.m16652a("Startup");
                m6728b(this.f5254c.getPackageManager().getProviderInfo(new ComponentName(this.f5254c.getPackageName(), InitializationProvider.class.getName()), 128).metaData);
            } catch (PackageManager.NameNotFoundException e6) {
                throw new StartupException(e6);
            }
        } finally {
            C3313b.m16653b();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    void m6728b(Bundle bundle) {
        String string = this.f5254c.getString(C3290b.androidx_startup);
        if (bundle != null) {
            try {
                HashSet hashSet = new HashSet();
                for (String str : bundle.keySet()) {
                    if (string.equals(bundle.getString(str, null))) {
                        Class<?> cls = Class.forName(str);
                        if (InterfaceC3289a.class.isAssignableFrom(cls)) {
                            this.f5253b.add(cls);
                        }
                    }
                }
                Iterator<Class<? extends InterfaceC3289a<?>>> it = this.f5253b.iterator();
                while (it.hasNext()) {
                    m6725d(it.next(), hashSet);
                }
            } catch (ClassNotFoundException e6) {
                throw new StartupException(e6);
            }
        }
    }

    /* renamed from: c */
    <T> T m6729c(Class<? extends InterfaceC3289a<?>> cls) {
        T t5;
        synchronized (f5251e) {
            t5 = (T) this.f5252a.get(cls);
            if (t5 == null) {
                t5 = (T) m6725d(cls, new HashSet());
            }
        }
        return t5;
    }

    /* renamed from: f */
    public <T> T m6730f(Class<? extends InterfaceC3289a<T>> cls) {
        return (T) m6729c(cls);
    }

    /* renamed from: g */
    public boolean m6731g(Class<? extends InterfaceC3289a<?>> cls) {
        return this.f5253b.contains(cls);
    }
}
