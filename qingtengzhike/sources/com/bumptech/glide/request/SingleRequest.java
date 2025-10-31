package com.bumptech.glide.request;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.Log;
import com.bumptech.glide.C1389c;
import com.bumptech.glide.C1390d;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.C1426i;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.engine.InterfaceC1436s;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import p003a2.AbstractC0010c;
import p108p1.C3257a;
import p151w1.InterfaceC3454c;
import p151w1.InterfaceC3455d;
import p157x1.InterfaceC3471c;
import p169z1.C3501f;
import p169z1.C3506k;

/* loaded from: classes.dex */
public final class SingleRequest<R> implements InterfaceC1497c, InterfaceC3454c, InterfaceC1500f {

    /* renamed from: D */
    private static final boolean f6642D = Log.isLoggable("Request", 2);

    /* renamed from: A */
    private int f6643A;

    /* renamed from: B */
    private boolean f6644B;

    /* renamed from: C */
    private RuntimeException f6645C;

    /* renamed from: a */
    private final String f6646a;

    /* renamed from: b */
    private final AbstractC0010c f6647b;

    /* renamed from: c */
    private final Object f6648c;

    /* renamed from: d */
    private final InterfaceC1498d<R> f6649d;

    /* renamed from: e */
    private final RequestCoordinator f6650e;

    /* renamed from: f */
    private final Context f6651f;

    /* renamed from: g */
    private final C1390d f6652g;

    /* renamed from: h */
    private final Object f6653h;

    /* renamed from: i */
    private final Class<R> f6654i;

    /* renamed from: j */
    private final AbstractC1495a<?> f6655j;

    /* renamed from: k */
    private final int f6656k;

    /* renamed from: l */
    private final int f6657l;

    /* renamed from: m */
    private final Priority f6658m;

    /* renamed from: n */
    private final InterfaceC3455d<R> f6659n;

    /* renamed from: o */
    private final List<InterfaceC1498d<R>> f6660o;

    /* renamed from: p */
    private final InterfaceC3471c<? super R> f6661p;

    /* renamed from: q */
    private final Executor f6662q;

    /* renamed from: r */
    private InterfaceC1436s<R> f6663r;

    /* renamed from: s */
    private C1426i.d f6664s;

    /* renamed from: t */
    private long f6665t;

    /* renamed from: u */
    private volatile C1426i f6666u;

    /* renamed from: v */
    private Status f6667v;

    /* renamed from: w */
    private Drawable f6668w;

    /* renamed from: x */
    private Drawable f6669x;

    /* renamed from: y */
    private Drawable f6670y;

    /* renamed from: z */
    private int f6671z;

    private enum Status {
        PENDING,
        RUNNING,
        WAITING_FOR_SIZE,
        COMPLETE,
        FAILED,
        CLEARED
    }

    private SingleRequest(Context context, C1390d c1390d, Object obj, Object obj2, Class<R> cls, AbstractC1495a<?> abstractC1495a, int i6, int i7, Priority priority, InterfaceC3455d<R> interfaceC3455d, InterfaceC1498d<R> interfaceC1498d, List<InterfaceC1498d<R>> list, RequestCoordinator requestCoordinator, C1426i c1426i, InterfaceC3471c<? super R> interfaceC3471c, Executor executor) {
        this.f6646a = f6642D ? String.valueOf(super.hashCode()) : null;
        this.f6647b = AbstractC0010c.m87a();
        this.f6648c = obj;
        this.f6651f = context;
        this.f6652g = c1390d;
        this.f6653h = obj2;
        this.f6654i = cls;
        this.f6655j = abstractC1495a;
        this.f6656k = i6;
        this.f6657l = i7;
        this.f6658m = priority;
        this.f6659n = interfaceC3455d;
        this.f6649d = interfaceC1498d;
        this.f6660o = list;
        this.f6650e = requestCoordinator;
        this.f6666u = c1426i;
        this.f6661p = interfaceC3471c;
        this.f6662q = executor;
        this.f6667v = Status.PENDING;
        if (this.f6645C == null && c1390d.m7673f().m7676a(C1389c.c.class)) {
            this.f6645C = new RuntimeException("Glide request origin trace");
        }
    }

    /* renamed from: A */
    private void m8107A() {
        if (m8110l()) {
            Drawable m8114p = this.f6653h == null ? m8114p() : null;
            if (m8114p == null) {
                m8114p = m8113o();
            }
            if (m8114p == null) {
                m8114p = m8115q();
            }
            this.f6659n.mo17054d(m8114p);
        }
    }

    /* renamed from: j */
    private void m8108j() {
        if (this.f6644B) {
            throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
        }
    }

    /* renamed from: k */
    private boolean m8109k() {
        RequestCoordinator requestCoordinator = this.f6650e;
        return requestCoordinator == null || requestCoordinator.mo8106j(this);
    }

    /* renamed from: l */
    private boolean m8110l() {
        RequestCoordinator requestCoordinator = this.f6650e;
        return requestCoordinator == null || requestCoordinator.mo8103c(this);
    }

    /* renamed from: m */
    private boolean m8111m() {
        RequestCoordinator requestCoordinator = this.f6650e;
        return requestCoordinator == null || requestCoordinator.mo8104f(this);
    }

    /* renamed from: n */
    private void m8112n() {
        m8108j();
        this.f6647b.mo89c();
        this.f6659n.mo17053c(this);
        C1426i.d dVar = this.f6664s;
        if (dVar != null) {
            dVar.m7877a();
            this.f6664s = null;
        }
    }

    /* renamed from: o */
    private Drawable m8113o() {
        if (this.f6668w == null) {
            Drawable m8157i = this.f6655j.m8157i();
            this.f6668w = m8157i;
            if (m8157i == null && this.f6655j.m8156h() > 0) {
                this.f6668w = m8117s(this.f6655j.m8156h());
            }
        }
        return this.f6668w;
    }

    /* renamed from: p */
    private Drawable m8114p() {
        if (this.f6670y == null) {
            Drawable m8158j = this.f6655j.m8158j();
            this.f6670y = m8158j;
            if (m8158j == null && this.f6655j.m8159k() > 0) {
                this.f6670y = m8117s(this.f6655j.m8159k());
            }
        }
        return this.f6670y;
    }

    /* renamed from: q */
    private Drawable m8115q() {
        if (this.f6669x == null) {
            Drawable m8164p = this.f6655j.m8164p();
            this.f6669x = m8164p;
            if (m8164p == null && this.f6655j.m8165q() > 0) {
                this.f6669x = m8117s(this.f6655j.m8165q());
            }
        }
        return this.f6669x;
    }

    /* renamed from: r */
    private boolean m8116r() {
        RequestCoordinator requestCoordinator = this.f6650e;
        return requestCoordinator == null || !requestCoordinator.getRoot().mo8102b();
    }

    /* renamed from: s */
    private Drawable m8117s(int i6) {
        return C3257a.m16505a(this.f6652g, i6, this.f6655j.m8170v() != null ? this.f6655j.m8170v() : this.f6651f.getTheme());
    }

    /* renamed from: t */
    private void m8118t(String str) {
        Log.v("Request", str + " this: " + this.f6646a);
    }

    /* renamed from: u */
    private static int m8119u(int i6, float f6) {
        return i6 == Integer.MIN_VALUE ? i6 : Math.round(f6 * i6);
    }

    /* renamed from: v */
    private void m8120v() {
        RequestCoordinator requestCoordinator = this.f6650e;
        if (requestCoordinator != null) {
            requestCoordinator.mo8101a(this);
        }
    }

    /* renamed from: w */
    private void m8121w() {
        RequestCoordinator requestCoordinator = this.f6650e;
        if (requestCoordinator != null) {
            requestCoordinator.mo8105h(this);
        }
    }

    /* renamed from: x */
    public static <R> SingleRequest<R> m8122x(Context context, C1390d c1390d, Object obj, Object obj2, Class<R> cls, AbstractC1495a<?> abstractC1495a, int i6, int i7, Priority priority, InterfaceC3455d<R> interfaceC3455d, InterfaceC1498d<R> interfaceC1498d, List<InterfaceC1498d<R>> list, RequestCoordinator requestCoordinator, C1426i c1426i, InterfaceC3471c<? super R> interfaceC3471c, Executor executor) {
        return new SingleRequest<>(context, c1390d, obj, obj2, cls, abstractC1495a, i6, i7, priority, interfaceC3455d, interfaceC1498d, list, requestCoordinator, c1426i, interfaceC3471c, executor);
    }

    /* renamed from: y */
    private void m8123y(GlideException glideException, int i6) {
        boolean z5;
        this.f6647b.mo89c();
        synchronized (this.f6648c) {
            glideException.setOrigin(this.f6645C);
            int m7674g = this.f6652g.m7674g();
            if (m7674g <= i6) {
                Log.w("Glide", "Load failed for " + this.f6653h + " with size [" + this.f6671z + "x" + this.f6643A + "]", glideException);
                if (m7674g <= 4) {
                    glideException.logRootCauses("Glide");
                }
            }
            this.f6664s = null;
            this.f6667v = Status.FAILED;
            boolean z6 = true;
            this.f6644B = true;
            try {
                List<InterfaceC1498d<R>> list = this.f6660o;
                if (list != null) {
                    Iterator<InterfaceC1498d<R>> it = list.iterator();
                    z5 = false;
                    while (it.hasNext()) {
                        z5 |= it.next().m8180a(glideException, this.f6653h, this.f6659n, m8116r());
                    }
                } else {
                    z5 = false;
                }
                InterfaceC1498d<R> interfaceC1498d = this.f6649d;
                if (interfaceC1498d == null || !interfaceC1498d.m8180a(glideException, this.f6653h, this.f6659n, m8116r())) {
                    z6 = false;
                }
                if (!(z5 | z6)) {
                    m8107A();
                }
                this.f6644B = false;
                m8120v();
            } catch (Throwable th) {
                this.f6644B = false;
                throw th;
            }
        }
    }

    /* renamed from: z */
    private void m8124z(InterfaceC1436s<R> interfaceC1436s, R r5, DataSource dataSource, boolean z5) {
        boolean z6;
        boolean m8116r = m8116r();
        this.f6667v = Status.COMPLETE;
        this.f6663r = interfaceC1436s;
        if (this.f6652g.m7674g() <= 3) {
            Log.d("Glide", "Finished loading " + r5.getClass().getSimpleName() + " from " + dataSource + " for " + this.f6653h + " with size [" + this.f6671z + "x" + this.f6643A + "] in " + C3501f.m17322a(this.f6665t) + " ms");
        }
        boolean z7 = true;
        this.f6644B = true;
        try {
            List<InterfaceC1498d<R>> list = this.f6660o;
            if (list != null) {
                Iterator<InterfaceC1498d<R>> it = list.iterator();
                z6 = false;
                while (it.hasNext()) {
                    z6 |= it.next().m8181b(r5, this.f6653h, this.f6659n, dataSource, m8116r);
                }
            } else {
                z6 = false;
            }
            InterfaceC1498d<R> interfaceC1498d = this.f6649d;
            if (interfaceC1498d == null || !interfaceC1498d.m8181b(r5, this.f6653h, this.f6659n, dataSource, m8116r)) {
                z7 = false;
            }
            if (!(z7 | z6)) {
                this.f6659n.mo16613f(r5, this.f6661p.mo17075a(dataSource, m8116r));
            }
            this.f6644B = false;
            m8121w();
        } catch (Throwable th) {
            this.f6644B = false;
            throw th;
        }
    }

    @Override // com.bumptech.glide.request.InterfaceC1500f
    /* renamed from: a */
    public void mo8125a(GlideException glideException) {
        m8123y(glideException, 5);
    }

    @Override // com.bumptech.glide.request.InterfaceC1497c
    /* renamed from: b */
    public boolean mo8102b() {
        boolean z5;
        synchronized (this.f6648c) {
            z5 = this.f6667v == Status.COMPLETE;
        }
        return z5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bumptech.glide.request.InterfaceC1500f
    /* renamed from: c */
    public void mo8126c(InterfaceC1436s<?> interfaceC1436s, DataSource dataSource, boolean z5) {
        this.f6647b.mo89c();
        InterfaceC1436s<?> interfaceC1436s2 = null;
        try {
            synchronized (this.f6648c) {
                try {
                    this.f6664s = null;
                    if (interfaceC1436s == null) {
                        mo8125a(new GlideException("Expected to receive a Resource<R> with an object of " + this.f6654i + " inside, but instead got null."));
                        return;
                    }
                    Object obj = interfaceC1436s.get();
                    try {
                        if (obj != null && this.f6654i.isAssignableFrom(obj.getClass())) {
                            if (m8111m()) {
                                m8124z(interfaceC1436s, obj, dataSource, z5);
                                return;
                            }
                            this.f6663r = null;
                            this.f6667v = Status.COMPLETE;
                            this.f6666u.m7872k(interfaceC1436s);
                            return;
                        }
                        this.f6663r = null;
                        StringBuilder sb = new StringBuilder();
                        sb.append("Expected to receive an object of ");
                        sb.append(this.f6654i);
                        sb.append(" but instead got ");
                        sb.append(obj != null ? obj.getClass() : "");
                        sb.append("{");
                        sb.append(obj);
                        sb.append("} inside Resource{");
                        sb.append(interfaceC1436s);
                        sb.append("}.");
                        sb.append(obj != null ? "" : " To indicate failure return a null Resource object, rather than a Resource object containing null data.");
                        mo8125a(new GlideException(sb.toString()));
                        this.f6666u.m7872k(interfaceC1436s);
                    } catch (Throwable th) {
                        interfaceC1436s2 = interfaceC1436s;
                        th = th;
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        } catch (Throwable th3) {
            if (interfaceC1436s2 != null) {
                this.f6666u.m7872k(interfaceC1436s2);
            }
            throw th3;
        }
    }

    @Override // com.bumptech.glide.request.InterfaceC1497c
    public void clear() {
        synchronized (this.f6648c) {
            m8108j();
            this.f6647b.mo89c();
            Status status = this.f6667v;
            Status status2 = Status.CLEARED;
            if (status == status2) {
                return;
            }
            m8112n();
            InterfaceC1436s<R> interfaceC1436s = this.f6663r;
            if (interfaceC1436s != null) {
                this.f6663r = null;
            } else {
                interfaceC1436s = null;
            }
            if (m8109k()) {
                this.f6659n.mo16614h(m8115q());
            }
            this.f6667v = status2;
            if (interfaceC1436s != null) {
                this.f6666u.m7872k(interfaceC1436s);
            }
        }
    }

    @Override // com.bumptech.glide.request.InterfaceC1497c
    /* renamed from: d */
    public boolean mo8127d(InterfaceC1497c interfaceC1497c) {
        int i6;
        int i7;
        Object obj;
        Class<R> cls;
        AbstractC1495a<?> abstractC1495a;
        Priority priority;
        int size;
        int i8;
        int i9;
        Object obj2;
        Class<R> cls2;
        AbstractC1495a<?> abstractC1495a2;
        Priority priority2;
        int size2;
        if (!(interfaceC1497c instanceof SingleRequest)) {
            return false;
        }
        synchronized (this.f6648c) {
            i6 = this.f6656k;
            i7 = this.f6657l;
            obj = this.f6653h;
            cls = this.f6654i;
            abstractC1495a = this.f6655j;
            priority = this.f6658m;
            List<InterfaceC1498d<R>> list = this.f6660o;
            size = list != null ? list.size() : 0;
        }
        SingleRequest singleRequest = (SingleRequest) interfaceC1497c;
        synchronized (singleRequest.f6648c) {
            i8 = singleRequest.f6656k;
            i9 = singleRequest.f6657l;
            obj2 = singleRequest.f6653h;
            cls2 = singleRequest.f6654i;
            abstractC1495a2 = singleRequest.f6655j;
            priority2 = singleRequest.f6658m;
            List<InterfaceC1498d<R>> list2 = singleRequest.f6660o;
            size2 = list2 != null ? list2.size() : 0;
        }
        return i6 == i8 && i7 == i9 && C3506k.m17340b(obj, obj2) && cls.equals(cls2) && abstractC1495a.equals(abstractC1495a2) && priority == priority2 && size == size2;
    }

    @Override // com.bumptech.glide.request.InterfaceC1497c
    /* renamed from: e */
    public boolean mo8128e() {
        boolean z5;
        synchronized (this.f6648c) {
            z5 = this.f6667v == Status.CLEARED;
        }
        return z5;
    }

    @Override // com.bumptech.glide.request.InterfaceC1500f
    /* renamed from: f */
    public Object mo8129f() {
        this.f6647b.mo89c();
        return this.f6648c;
    }

    @Override // com.bumptech.glide.request.InterfaceC1497c
    /* renamed from: g */
    public void mo8130g() {
        synchronized (this.f6648c) {
            m8108j();
            this.f6647b.mo89c();
            this.f6665t = C3501f.m17323b();
            if (this.f6653h == null) {
                if (C3506k.m17357s(this.f6656k, this.f6657l)) {
                    this.f6671z = this.f6656k;
                    this.f6643A = this.f6657l;
                }
                m8123y(new GlideException("Received null model"), m8114p() == null ? 5 : 3);
                return;
            }
            Status status = this.f6667v;
            Status status2 = Status.RUNNING;
            if (status == status2) {
                throw new IllegalArgumentException("Cannot restart a running request");
            }
            if (status == Status.COMPLETE) {
                mo8126c(this.f6663r, DataSource.MEMORY_CACHE, false);
                return;
            }
            Status status3 = Status.WAITING_FOR_SIZE;
            this.f6667v = status3;
            if (C3506k.m17357s(this.f6656k, this.f6657l)) {
                mo8131h(this.f6656k, this.f6657l);
            } else {
                this.f6659n.mo17052a(this);
            }
            Status status4 = this.f6667v;
            if ((status4 == status2 || status4 == status3) && m8110l()) {
                this.f6659n.mo17055e(m8115q());
            }
            if (f6642D) {
                m8118t("finished run method in " + C3501f.m17322a(this.f6665t));
            }
        }
    }

    @Override // p151w1.InterfaceC3454c
    /* renamed from: h */
    public void mo8131h(int i6, int i7) {
        Object obj;
        this.f6647b.mo89c();
        Object obj2 = this.f6648c;
        synchronized (obj2) {
            try {
                try {
                    boolean z5 = f6642D;
                    if (z5) {
                        m8118t("Got onSizeReady in " + C3501f.m17322a(this.f6665t));
                    }
                    if (this.f6667v == Status.WAITING_FOR_SIZE) {
                        Status status = Status.RUNNING;
                        this.f6667v = status;
                        float m8169u = this.f6655j.m8169u();
                        this.f6671z = m8119u(i6, m8169u);
                        this.f6643A = m8119u(i7, m8169u);
                        if (z5) {
                            m8118t("finished setup for calling load in " + C3501f.m17322a(this.f6665t));
                        }
                        obj = obj2;
                        try {
                            this.f6664s = this.f6666u.m7871f(this.f6652g, this.f6653h, this.f6655j.m8168t(), this.f6671z, this.f6643A, this.f6655j.m8167s(), this.f6654i, this.f6658m, this.f6655j.m8155g(), this.f6655j.m8171w(), this.f6655j.m8139F(), this.f6655j.m8138C(), this.f6655j.m8161m(), this.f6655j.m8136A(), this.f6655j.m8173y(), this.f6655j.m8172x(), this.f6655j.m8160l(), this, this.f6662q);
                            if (this.f6667v != status) {
                                this.f6664s = null;
                            }
                            if (z5) {
                                m8118t("finished onSizeReady in " + C3501f.m17322a(this.f6665t));
                            }
                        } catch (Throwable th) {
                            th = th;
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    obj = obj2;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    @Override // com.bumptech.glide.request.InterfaceC1497c
    /* renamed from: i */
    public boolean mo8132i() {
        boolean z5;
        synchronized (this.f6648c) {
            z5 = this.f6667v == Status.COMPLETE;
        }
        return z5;
    }

    @Override // com.bumptech.glide.request.InterfaceC1497c
    public boolean isRunning() {
        boolean z5;
        synchronized (this.f6648c) {
            Status status = this.f6667v;
            z5 = status == Status.RUNNING || status == Status.WAITING_FOR_SIZE;
        }
        return z5;
    }

    @Override // com.bumptech.glide.request.InterfaceC1497c
    public void pause() {
        synchronized (this.f6648c) {
            if (isRunning()) {
                clear();
            }
        }
    }
}
