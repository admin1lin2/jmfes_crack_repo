package com.bumptech.glide.load.engine;

import com.bumptech.glide.C1390d;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.engine.DecodeJob;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p045g1.C2470d;
import p045g1.InterfaceC2467a;
import p045g1.InterfaceC2468b;
import p045g1.InterfaceC2472f;
import p045g1.InterfaceC2473g;
import p059i1.InterfaceC2522b;
import p066j1.InterfaceC2591a;
import p080l1.InterfaceC2924n;
import p094n1.C3006n;

/* renamed from: com.bumptech.glide.load.engine.f */
/* loaded from: classes.dex */
final class C1423f<Transcode> {

    /* renamed from: a */
    private final List<InterfaceC2924n.a<?>> f6377a = new ArrayList();

    /* renamed from: b */
    private final List<InterfaceC2468b> f6378b = new ArrayList();

    /* renamed from: c */
    private C1390d f6379c;

    /* renamed from: d */
    private Object f6380d;

    /* renamed from: e */
    private int f6381e;

    /* renamed from: f */
    private int f6382f;

    /* renamed from: g */
    private Class<?> f6383g;

    /* renamed from: h */
    private DecodeJob.InterfaceC1415e f6384h;

    /* renamed from: i */
    private C2470d f6385i;

    /* renamed from: j */
    private Map<Class<?>, InterfaceC2473g<?>> f6386j;

    /* renamed from: k */
    private Class<Transcode> f6387k;

    /* renamed from: l */
    private boolean f6388l;

    /* renamed from: m */
    private boolean f6389m;

    /* renamed from: n */
    private InterfaceC2468b f6390n;

    /* renamed from: o */
    private Priority f6391o;

    /* renamed from: p */
    private AbstractC1425h f6392p;

    /* renamed from: q */
    private boolean f6393q;

    /* renamed from: r */
    private boolean f6394r;

    C1423f() {
    }

    /* renamed from: a */
    void m7830a() {
        this.f6379c = null;
        this.f6380d = null;
        this.f6390n = null;
        this.f6383g = null;
        this.f6387k = null;
        this.f6385i = null;
        this.f6391o = null;
        this.f6386j = null;
        this.f6392p = null;
        this.f6377a.clear();
        this.f6388l = false;
        this.f6378b.clear();
        this.f6389m = false;
    }

    /* renamed from: b */
    InterfaceC2522b m7831b() {
        return this.f6379c.m7668a();
    }

    /* renamed from: c */
    List<InterfaceC2468b> m7832c() {
        if (!this.f6389m) {
            this.f6389m = true;
            this.f6378b.clear();
            List<InterfaceC2924n.a<?>> m7836g = m7836g();
            int size = m7836g.size();
            for (int i6 = 0; i6 < size; i6++) {
                InterfaceC2924n.a<?> aVar = m7836g.get(i6);
                if (!this.f6378b.contains(aVar.f12816a)) {
                    this.f6378b.add(aVar.f12816a);
                }
                for (int i7 = 0; i7 < aVar.f12817b.size(); i7++) {
                    if (!this.f6378b.contains(aVar.f12817b.get(i7))) {
                        this.f6378b.add(aVar.f12817b.get(i7));
                    }
                }
            }
        }
        return this.f6378b;
    }

    /* renamed from: d */
    InterfaceC2591a m7833d() {
        return this.f6384h.mo7807a();
    }

    /* renamed from: e */
    AbstractC1425h m7834e() {
        return this.f6392p;
    }

    /* renamed from: f */
    int m7835f() {
        return this.f6382f;
    }

    /* renamed from: g */
    List<InterfaceC2924n.a<?>> m7836g() {
        if (!this.f6388l) {
            this.f6388l = true;
            this.f6377a.clear();
            List m7636i = this.f6379c.m7675h().m7636i(this.f6380d);
            int size = m7636i.size();
            for (int i6 = 0; i6 < size; i6++) {
                InterfaceC2924n.a<?> mo14967a = ((InterfaceC2924n) m7636i.get(i6)).mo14967a(this.f6380d, this.f6381e, this.f6382f, this.f6385i);
                if (mo14967a != null) {
                    this.f6377a.add(mo14967a);
                }
            }
        }
        return this.f6377a;
    }

    /* renamed from: h */
    <Data> C1434q<Data, ?, Transcode> m7837h(Class<Data> cls) {
        return this.f6379c.m7675h().m7635h(cls, this.f6383g, this.f6387k);
    }

    /* renamed from: i */
    Class<?> m7838i() {
        return this.f6380d.getClass();
    }

    /* renamed from: j */
    List<InterfaceC2924n<File, ?>> m7839j(File file) {
        return this.f6379c.m7675h().m7636i(file);
    }

    /* renamed from: k */
    C2470d m7840k() {
        return this.f6385i;
    }

    /* renamed from: l */
    Priority m7841l() {
        return this.f6391o;
    }

    /* renamed from: m */
    List<Class<?>> m7842m() {
        return this.f6379c.m7675h().m7637j(this.f6380d.getClass(), this.f6383g, this.f6387k);
    }

    /* renamed from: n */
    <Z> InterfaceC2472f<Z> m7843n(InterfaceC1436s<Z> interfaceC1436s) {
        return this.f6379c.m7675h().m7638k(interfaceC1436s);
    }

    /* renamed from: o */
    InterfaceC2468b m7844o() {
        return this.f6390n;
    }

    /* renamed from: p */
    <X> InterfaceC2467a<X> m7845p(X x5) {
        return this.f6379c.m7675h().m7640m(x5);
    }

    /* renamed from: q */
    Class<?> m7846q() {
        return this.f6387k;
    }

    /* renamed from: r */
    <Z> InterfaceC2473g<Z> m7847r(Class<Z> cls) {
        InterfaceC2473g<Z> interfaceC2473g = (InterfaceC2473g) this.f6386j.get(cls);
        if (interfaceC2473g == null) {
            Iterator<Map.Entry<Class<?>, InterfaceC2473g<?>>> it = this.f6386j.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry<Class<?>, InterfaceC2473g<?>> next = it.next();
                if (next.getKey().isAssignableFrom(cls)) {
                    interfaceC2473g = (InterfaceC2473g) next.getValue();
                    break;
                }
            }
        }
        if (interfaceC2473g != null) {
            return interfaceC2473g;
        }
        if (!this.f6386j.isEmpty() || !this.f6393q) {
            return C3006n.m15242c();
        }
        throw new IllegalArgumentException("Missing transformation for " + cls + ". If you wish to ignore unknown resource types, use the optional transformation methods.");
    }

    /* renamed from: s */
    int m7848s() {
        return this.f6381e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: t */
    boolean m7849t(Class<?> cls) {
        return m7837h(cls) != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: u */
    <R> void m7850u(C1390d c1390d, Object obj, InterfaceC2468b interfaceC2468b, int i6, int i7, AbstractC1425h abstractC1425h, Class<?> cls, Class<R> cls2, Priority priority, C2470d c2470d, Map<Class<?>, InterfaceC2473g<?>> map, boolean z5, boolean z6, DecodeJob.InterfaceC1415e interfaceC1415e) {
        this.f6379c = c1390d;
        this.f6380d = obj;
        this.f6390n = interfaceC2468b;
        this.f6381e = i6;
        this.f6382f = i7;
        this.f6392p = abstractC1425h;
        this.f6383g = cls;
        this.f6384h = interfaceC1415e;
        this.f6387k = cls2;
        this.f6391o = priority;
        this.f6385i = c2470d;
        this.f6386j = map;
        this.f6393q = z5;
        this.f6394r = z6;
    }

    /* renamed from: v */
    boolean m7851v(InterfaceC1436s<?> interfaceC1436s) {
        return this.f6379c.m7675h().m7641n(interfaceC1436s);
    }

    /* renamed from: w */
    boolean m7852w() {
        return this.f6394r;
    }

    /* renamed from: x */
    boolean m7853x(InterfaceC2468b interfaceC2468b) {
        List<InterfaceC2924n.a<?>> m7836g = m7836g();
        int size = m7836g.size();
        for (int i6 = 0; i6 < size; i6++) {
            if (m7836g.get(i6).f12816a.equals(interfaceC2468b)) {
                return true;
            }
        }
        return false;
    }
}
