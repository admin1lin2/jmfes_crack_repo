package com.bumptech.glide;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import com.bumptech.glide.load.engine.AbstractC1425h;
import com.bumptech.glide.request.C1499e;
import com.bumptech.glide.request.InterfaceC1497c;
import com.bumptech.glide.request.InterfaceC1498d;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import p121r1.C3293c;
import p133t1.C3361i;
import p133t1.C3362j;
import p133t1.InterfaceC3353a;
import p133t1.InterfaceC3354b;
import p133t1.InterfaceC3357e;
import p133t1.InterfaceC3358f;
import p133t1.InterfaceC3360h;
import p151w1.InterfaceC3455d;
import p169z1.C3506k;

/* renamed from: com.bumptech.glide.g */
/* loaded from: classes.dex */
public class ComponentCallbacks2C1393g implements ComponentCallbacks2, InterfaceC3358f {

    /* renamed from: p */
    private static final C1499e f6243p = C1499e.m8182T(Bitmap.class).m8141H();

    /* renamed from: q */
    private static final C1499e f6244q = C1499e.m8182T(C3293c.class).m8141H();

    /* renamed from: r */
    private static final C1499e f6245r = C1499e.m8183U(AbstractC1425h.f6402c).m8143J(Priority.LOW).m8147O(true);

    /* renamed from: c */
    protected final ComponentCallbacks2C1388b f6246c;

    /* renamed from: f */
    protected final Context f6247f;

    /* renamed from: g */
    final InterfaceC3357e f6248g;

    /* renamed from: h */
    private final C3361i f6249h;

    /* renamed from: i */
    private final InterfaceC3360h f6250i;

    /* renamed from: j */
    private final C3362j f6251j;

    /* renamed from: k */
    private final Runnable f6252k;

    /* renamed from: l */
    private final InterfaceC3353a f6253l;

    /* renamed from: m */
    private final CopyOnWriteArrayList<InterfaceC1498d<Object>> f6254m;

    /* renamed from: n */
    private C1499e f6255n;

    /* renamed from: o */
    private boolean f6256o;

    /* renamed from: com.bumptech.glide.g$a */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ComponentCallbacks2C1393g componentCallbacks2C1393g = ComponentCallbacks2C1393g.this;
            componentCallbacks2C1393g.f6248g.mo8068b(componentCallbacks2C1393g);
        }
    }

    /* renamed from: com.bumptech.glide.g$b */
    private class b implements InterfaceC3353a.a {

        /* renamed from: a */
        private final C3361i f6258a;

        b(C3361i c3361i) {
            this.f6258a = c3361i;
        }

        @Override // p133t1.InterfaceC3353a.a
        /* renamed from: a */
        public void mo7712a(boolean z5) {
            if (z5) {
                synchronized (ComponentCallbacks2C1393g.this) {
                    this.f6258a.m16861e();
                }
            }
        }
    }

    public ComponentCallbacks2C1393g(ComponentCallbacks2C1388b componentCallbacks2C1388b, InterfaceC3357e interfaceC3357e, InterfaceC3360h interfaceC3360h, Context context) {
        this(componentCallbacks2C1388b, interfaceC3357e, interfaceC3360h, new C3361i(), componentCallbacks2C1388b.m7657g(), context);
    }

    ComponentCallbacks2C1393g(ComponentCallbacks2C1388b componentCallbacks2C1388b, InterfaceC3357e interfaceC3357e, InterfaceC3360h interfaceC3360h, C3361i c3361i, InterfaceC3354b interfaceC3354b, Context context) {
        this.f6251j = new C3362j();
        a aVar = new a();
        this.f6252k = aVar;
        this.f6246c = componentCallbacks2C1388b;
        this.f6248g = interfaceC3357e;
        this.f6250i = interfaceC3360h;
        this.f6249h = c3361i;
        this.f6247f = context;
        InterfaceC3353a mo16853a = interfaceC3354b.mo16853a(context.getApplicationContext(), new b(c3361i));
        this.f6253l = mo16853a;
        if (C3506k.m17354p()) {
            C3506k.m17358t(aVar);
        } else {
            interfaceC3357e.mo8068b(this);
        }
        interfaceC3357e.mo8068b(mo16853a);
        this.f6254m = new CopyOnWriteArrayList<>(componentCallbacks2C1388b.m7659i().m7669b());
        m7709u(componentCallbacks2C1388b.m7659i().m7670c());
        componentCallbacks2C1388b.m7662o(this);
    }

    /* renamed from: x */
    private void m7696x(InterfaceC3455d<?> interfaceC3455d) {
        boolean m7711w = m7711w(interfaceC3455d);
        InterfaceC1497c mo17056g = interfaceC3455d.mo17056g();
        if (m7711w || this.f6246c.m7663p(interfaceC3455d) || mo17056g == null) {
            return;
        }
        interfaceC3455d.mo17057i(null);
        mo17056g.clear();
    }

    @Override // p133t1.InterfaceC3358f
    /* renamed from: b */
    public synchronized void mo7697b() {
        m7708t();
        this.f6251j.mo7697b();
    }

    @Override // p133t1.InterfaceC3358f
    /* renamed from: j */
    public synchronized void mo7698j() {
        this.f6251j.mo7698j();
        Iterator<InterfaceC3455d<?>> it = this.f6251j.m16865l().iterator();
        while (it.hasNext()) {
            m7701m(it.next());
        }
        this.f6251j.m16864k();
        this.f6249h.m16858b();
        this.f6248g.mo8067a(this);
        this.f6248g.mo8067a(this.f6253l);
        C3506k.m17359u(this.f6252k);
        this.f6246c.m7665s(this);
    }

    /* renamed from: k */
    public <ResourceType> C1392f<ResourceType> m7699k(Class<ResourceType> cls) {
        return new C1392f<>(this.f6246c, this, cls, this.f6247f);
    }

    /* renamed from: l */
    public C1392f<Bitmap> m7700l() {
        return m7699k(Bitmap.class).mo7691a(f6243p);
    }

    /* renamed from: m */
    public void m7701m(InterfaceC3455d<?> interfaceC3455d) {
        if (interfaceC3455d == null) {
            return;
        }
        m7696x(interfaceC3455d);
    }

    /* renamed from: n */
    List<InterfaceC1498d<Object>> m7702n() {
        return this.f6254m;
    }

    /* renamed from: o */
    synchronized C1499e m7703o() {
        return this.f6255n;
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
    }

    @Override // p133t1.InterfaceC3358f
    public synchronized void onStop() {
        m7707s();
        this.f6251j.onStop();
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i6) {
        if (i6 == 60 && this.f6256o) {
            m7706r();
        }
    }

    /* renamed from: p */
    <T> AbstractC1394h<?, T> m7704p(Class<T> cls) {
        return this.f6246c.m7659i().m7671d(cls);
    }

    /* renamed from: q */
    public synchronized void m7705q() {
        this.f6249h.m16859c();
    }

    /* renamed from: r */
    public synchronized void m7706r() {
        m7705q();
        Iterator<ComponentCallbacks2C1393g> it = this.f6250i.mo8066a().iterator();
        while (it.hasNext()) {
            it.next().m7705q();
        }
    }

    /* renamed from: s */
    public synchronized void m7707s() {
        this.f6249h.m16860d();
    }

    /* renamed from: t */
    public synchronized void m7708t() {
        this.f6249h.m16862f();
    }

    public synchronized String toString() {
        return super.toString() + "{tracker=" + this.f6249h + ", treeNode=" + this.f6250i + "}";
    }

    /* renamed from: u */
    protected synchronized void m7709u(C1499e c1499e) {
        this.f6255n = c1499e.clone().m8152b();
    }

    /* renamed from: v */
    synchronized void m7710v(InterfaceC3455d<?> interfaceC3455d, InterfaceC1497c interfaceC1497c) {
        this.f6251j.m16866m(interfaceC3455d);
        this.f6249h.m16863g(interfaceC1497c);
    }

    /* renamed from: w */
    synchronized boolean m7711w(InterfaceC3455d<?> interfaceC3455d) {
        InterfaceC1497c mo17056g = interfaceC3455d.mo17056g();
        if (mo17056g == null) {
            return true;
        }
        if (!this.f6249h.m16857a(mo17056g)) {
            return false;
        }
        this.f6251j.m16867n(interfaceC3455d);
        interfaceC3455d.mo17057i(null);
        return true;
    }
}
