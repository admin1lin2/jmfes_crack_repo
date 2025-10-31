package p121r1;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.bumptech.glide.C1392f;
import com.bumptech.glide.ComponentCallbacks2C1388b;
import com.bumptech.glide.ComponentCallbacks2C1393g;
import com.bumptech.glide.load.engine.AbstractC1425h;
import com.bumptech.glide.request.C1499e;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import p038f1.InterfaceC2434a;
import p045g1.InterfaceC2468b;
import p045g1.InterfaceC2473g;
import p059i1.InterfaceC2524d;
import p151w1.AbstractC3452a;
import p157x1.InterfaceC3470b;
import p163y1.C3487b;
import p169z1.C3505j;
import p169z1.C3506k;

/* renamed from: r1.g */
/* loaded from: classes.dex */
class C3297g {

    /* renamed from: a */
    private final InterfaceC2434a f14128a;

    /* renamed from: b */
    private final Handler f14129b;

    /* renamed from: c */
    private final List<b> f14130c;

    /* renamed from: d */
    final ComponentCallbacks2C1393g f14131d;

    /* renamed from: e */
    private final InterfaceC2524d f14132e;

    /* renamed from: f */
    private boolean f14133f;

    /* renamed from: g */
    private boolean f14134g;

    /* renamed from: h */
    private boolean f14135h;

    /* renamed from: i */
    private C1392f<Bitmap> f14136i;

    /* renamed from: j */
    private a f14137j;

    /* renamed from: k */
    private boolean f14138k;

    /* renamed from: l */
    private a f14139l;

    /* renamed from: m */
    private Bitmap f14140m;

    /* renamed from: n */
    private InterfaceC2473g<Bitmap> f14141n;

    /* renamed from: o */
    private a f14142o;

    /* renamed from: p */
    private int f14143p;

    /* renamed from: q */
    private int f14144q;

    /* renamed from: r */
    private int f14145r;

    /* renamed from: r1.g$a */
    static class a extends AbstractC3452a<Bitmap> {

        /* renamed from: h */
        private final Handler f14146h;

        /* renamed from: i */
        final int f14147i;

        /* renamed from: j */
        private final long f14148j;

        /* renamed from: k */
        private Bitmap f14149k;

        a(Handler handler, int i6, long j6) {
            this.f14146h = handler;
            this.f14147i = i6;
            this.f14148j = j6;
        }

        @Override // p151w1.InterfaceC3455d
        /* renamed from: h */
        public void mo16614h(Drawable drawable) {
            this.f14149k = null;
        }

        /* renamed from: k */
        Bitmap m16615k() {
            return this.f14149k;
        }

        @Override // p151w1.InterfaceC3455d
        /* renamed from: l, reason: merged with bridge method [inline-methods] */
        public void mo16613f(Bitmap bitmap, InterfaceC3470b<? super Bitmap> interfaceC3470b) {
            this.f14149k = bitmap;
            this.f14146h.sendMessageAtTime(this.f14146h.obtainMessage(1, this), this.f14148j);
        }
    }

    /* renamed from: r1.g$b */
    public interface b {
        /* renamed from: a */
        void mo16585a();
    }

    /* renamed from: r1.g$c */
    private class c implements Handler.Callback {
        c() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i6 = message.what;
            if (i6 == 1) {
                C3297g.this.m16609m((a) message.obj);
                return true;
            }
            if (i6 != 2) {
                return false;
            }
            C3297g.this.f14131d.m7701m((a) message.obj);
            return false;
        }
    }

    C3297g(ComponentCallbacks2C1388b componentCallbacks2C1388b, InterfaceC2434a interfaceC2434a, int i6, int i7, InterfaceC2473g<Bitmap> interfaceC2473g, Bitmap bitmap) {
        this(componentCallbacks2C1388b.m7656f(), ComponentCallbacks2C1388b.m7653t(componentCallbacks2C1388b.m7658h()), interfaceC2434a, null, m16595i(ComponentCallbacks2C1388b.m7653t(componentCallbacks2C1388b.m7658h()), i6, i7), interfaceC2473g, bitmap);
    }

    C3297g(InterfaceC2524d interfaceC2524d, ComponentCallbacks2C1393g componentCallbacks2C1393g, InterfaceC2434a interfaceC2434a, Handler handler, C1392f<Bitmap> c1392f, InterfaceC2473g<Bitmap> interfaceC2473g, Bitmap bitmap) {
        this.f14130c = new ArrayList();
        this.f14131d = componentCallbacks2C1393g;
        handler = handler == null ? new Handler(Looper.getMainLooper(), new c()) : handler;
        this.f14132e = interfaceC2524d;
        this.f14129b = handler;
        this.f14136i = c1392f;
        this.f14128a = interfaceC2434a;
        m16610o(interfaceC2473g, bitmap);
    }

    /* renamed from: g */
    private static InterfaceC2468b m16594g() {
        return new C3487b(Double.valueOf(Math.random()));
    }

    /* renamed from: i */
    private static C1392f<Bitmap> m16595i(ComponentCallbacks2C1393g componentCallbacks2C1393g, int i6, int i7) {
        return componentCallbacks2C1393g.m7700l().mo7691a(C1499e.m8183U(AbstractC1425h.f6401b).m8151S(true).m8147O(true).m8142I(i6, i7));
    }

    /* renamed from: l */
    private void m16596l() {
        if (!this.f14133f || this.f14134g) {
            return;
        }
        if (this.f14135h) {
            C3505j.m17334a(this.f14142o == null, "Pending target must be null when starting from the first frame");
            this.f14128a.mo13230h();
            this.f14135h = false;
        }
        a aVar = this.f14142o;
        if (aVar != null) {
            this.f14142o = null;
            m16609m(aVar);
            return;
        }
        this.f14134g = true;
        long uptimeMillis = SystemClock.uptimeMillis() + this.f14128a.mo13227e();
        this.f14128a.mo13225c();
        this.f14139l = new a(this.f14129b, this.f14128a.mo13223a(), uptimeMillis);
        this.f14136i.mo7691a(C1499e.m8184V(m16594g())).m7695f0(this.f14128a).m7692b0(this.f14139l);
    }

    /* renamed from: n */
    private void m16597n() {
        Bitmap bitmap = this.f14140m;
        if (bitmap != null) {
            this.f14132e.mo8019d(bitmap);
            this.f14140m = null;
        }
    }

    /* renamed from: p */
    private void m16598p() {
        if (this.f14133f) {
            return;
        }
        this.f14133f = true;
        this.f14138k = false;
        m16596l();
    }

    /* renamed from: q */
    private void m16599q() {
        this.f14133f = false;
    }

    /* renamed from: a */
    void m16600a() {
        this.f14130c.clear();
        m16597n();
        m16599q();
        a aVar = this.f14137j;
        if (aVar != null) {
            this.f14131d.m7701m(aVar);
            this.f14137j = null;
        }
        a aVar2 = this.f14139l;
        if (aVar2 != null) {
            this.f14131d.m7701m(aVar2);
            this.f14139l = null;
        }
        a aVar3 = this.f14142o;
        if (aVar3 != null) {
            this.f14131d.m7701m(aVar3);
            this.f14142o = null;
        }
        this.f14128a.clear();
        this.f14138k = true;
    }

    /* renamed from: b */
    ByteBuffer m16601b() {
        return this.f14128a.getData().asReadOnlyBuffer();
    }

    /* renamed from: c */
    Bitmap m16602c() {
        a aVar = this.f14137j;
        return aVar != null ? aVar.m16615k() : this.f14140m;
    }

    /* renamed from: d */
    int m16603d() {
        a aVar = this.f14137j;
        if (aVar != null) {
            return aVar.f14147i;
        }
        return -1;
    }

    /* renamed from: e */
    Bitmap m16604e() {
        return this.f14140m;
    }

    /* renamed from: f */
    int m16605f() {
        return this.f14128a.mo13226d();
    }

    /* renamed from: h */
    int m16606h() {
        return this.f14145r;
    }

    /* renamed from: j */
    int m16607j() {
        return this.f14128a.mo13228f() + this.f14143p;
    }

    /* renamed from: k */
    int m16608k() {
        return this.f14144q;
    }

    /* renamed from: m */
    void m16609m(a aVar) {
        this.f14134g = false;
        if (this.f14138k) {
            this.f14129b.obtainMessage(2, aVar).sendToTarget();
            return;
        }
        if (!this.f14133f) {
            if (this.f14135h) {
                this.f14129b.obtainMessage(2, aVar).sendToTarget();
                return;
            } else {
                this.f14142o = aVar;
                return;
            }
        }
        if (aVar.m16615k() != null) {
            m16597n();
            a aVar2 = this.f14137j;
            this.f14137j = aVar;
            for (int size = this.f14130c.size() - 1; size >= 0; size--) {
                this.f14130c.get(size).mo16585a();
            }
            if (aVar2 != null) {
                this.f14129b.obtainMessage(2, aVar2).sendToTarget();
            }
        }
        m16596l();
    }

    /* renamed from: o */
    void m16610o(InterfaceC2473g<Bitmap> interfaceC2473g, Bitmap bitmap) {
        this.f14141n = (InterfaceC2473g) C3505j.m17337d(interfaceC2473g);
        this.f14140m = (Bitmap) C3505j.m17337d(bitmap);
        this.f14136i = this.f14136i.mo7691a(new C1499e().m8148P(interfaceC2473g));
        this.f14143p = C3506k.m17345g(bitmap);
        this.f14144q = bitmap.getWidth();
        this.f14145r = bitmap.getHeight();
    }

    /* renamed from: r */
    void m16611r(b bVar) {
        if (this.f14138k) {
            throw new IllegalStateException("Cannot subscribe to a cleared frame loader");
        }
        if (this.f14130c.contains(bVar)) {
            throw new IllegalStateException("Cannot subscribe twice in a row");
        }
        boolean isEmpty = this.f14130c.isEmpty();
        this.f14130c.add(bVar);
        if (isEmpty) {
            m16598p();
        }
    }

    /* renamed from: s */
    void m16612s(b bVar) {
        this.f14130c.remove(bVar);
        if (this.f14130c.isEmpty()) {
            m16599q();
        }
    }
}
