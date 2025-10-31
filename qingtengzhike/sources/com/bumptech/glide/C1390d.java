package com.bumptech.glide;

import android.content.Context;
import android.content.ContextWrapper;
import com.bumptech.glide.ComponentCallbacks2C1388b;
import com.bumptech.glide.load.engine.C1426i;
import com.bumptech.glide.request.C1499e;
import com.bumptech.glide.request.InterfaceC1498d;
import java.util.List;
import java.util.Map;
import p059i1.InterfaceC2522b;
import p151w1.C3453b;

/* renamed from: com.bumptech.glide.d */
/* loaded from: classes.dex */
public class C1390d extends ContextWrapper {

    /* renamed from: k */
    static final AbstractC1394h<?, ?> f6213k = new C1387a();

    /* renamed from: a */
    private final InterfaceC2522b f6214a;

    /* renamed from: b */
    private final Registry f6215b;

    /* renamed from: c */
    private final C3453b f6216c;

    /* renamed from: d */
    private final ComponentCallbacks2C1388b.a f6217d;

    /* renamed from: e */
    private final List<InterfaceC1498d<Object>> f6218e;

    /* renamed from: f */
    private final Map<Class<?>, AbstractC1394h<?, ?>> f6219f;

    /* renamed from: g */
    private final C1426i f6220g;

    /* renamed from: h */
    private final C1391e f6221h;

    /* renamed from: i */
    private final int f6222i;

    /* renamed from: j */
    private C1499e f6223j;

    public C1390d(Context context, InterfaceC2522b interfaceC2522b, Registry registry, C3453b c3453b, ComponentCallbacks2C1388b.a aVar, Map<Class<?>, AbstractC1394h<?, ?>> map, List<InterfaceC1498d<Object>> list, C1426i c1426i, C1391e c1391e, int i6) {
        super(context.getApplicationContext());
        this.f6214a = interfaceC2522b;
        this.f6215b = registry;
        this.f6216c = c3453b;
        this.f6217d = aVar;
        this.f6218e = list;
        this.f6219f = map;
        this.f6220g = c1426i;
        this.f6221h = c1391e;
        this.f6222i = i6;
    }

    /* renamed from: a */
    public InterfaceC2522b m7668a() {
        return this.f6214a;
    }

    /* renamed from: b */
    public List<InterfaceC1498d<Object>> m7669b() {
        return this.f6218e;
    }

    /* renamed from: c */
    public synchronized C1499e m7670c() {
        if (this.f6223j == null) {
            this.f6223j = this.f6217d.build().m8141H();
        }
        return this.f6223j;
    }

    /* renamed from: d */
    public <T> AbstractC1394h<?, T> m7671d(Class<T> cls) {
        AbstractC1394h<?, T> abstractC1394h = (AbstractC1394h) this.f6219f.get(cls);
        if (abstractC1394h == null) {
            for (Map.Entry<Class<?>, AbstractC1394h<?, ?>> entry : this.f6219f.entrySet()) {
                if (entry.getKey().isAssignableFrom(cls)) {
                    abstractC1394h = (AbstractC1394h) entry.getValue();
                }
            }
        }
        return abstractC1394h == null ? (AbstractC1394h<?, T>) f6213k : abstractC1394h;
    }

    /* renamed from: e */
    public C1426i m7672e() {
        return this.f6220g;
    }

    /* renamed from: f */
    public C1391e m7673f() {
        return this.f6221h;
    }

    /* renamed from: g */
    public int m7674g() {
        return this.f6222i;
    }

    /* renamed from: h */
    public Registry m7675h() {
        return this.f6215b;
    }
}
