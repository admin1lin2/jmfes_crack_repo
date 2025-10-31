package com.bumptech.glide;

import android.annotation.SuppressLint;
import android.content.Context;
import android.widget.ImageView;
import com.bumptech.glide.load.engine.AbstractC1425h;
import com.bumptech.glide.request.AbstractC1495a;
import com.bumptech.glide.request.C1496b;
import com.bumptech.glide.request.C1499e;
import com.bumptech.glide.request.C1501g;
import com.bumptech.glide.request.InterfaceC1497c;
import com.bumptech.glide.request.InterfaceC1498d;
import com.bumptech.glide.request.RequestCoordinator;
import com.bumptech.glide.request.SingleRequest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import p151w1.InterfaceC3455d;
import p169z1.C3500e;
import p169z1.C3505j;
import p169z1.C3506k;

/* renamed from: com.bumptech.glide.f */
/* loaded from: classes.dex */
public class C1392f<TranscodeType> extends AbstractC1495a<C1392f<TranscodeType>> {

    /* renamed from: S */
    protected static final C1499e f6226S = new C1499e().m8154e(AbstractC1425h.f6402c).m8143J(Priority.LOW).m8147O(true);

    /* renamed from: E */
    private final Context f6227E;

    /* renamed from: F */
    private final ComponentCallbacks2C1393g f6228F;

    /* renamed from: G */
    private final Class<TranscodeType> f6229G;

    /* renamed from: H */
    private final ComponentCallbacks2C1388b f6230H;

    /* renamed from: I */
    private final C1390d f6231I;

    /* renamed from: J */
    private AbstractC1394h<?, ? super TranscodeType> f6232J;

    /* renamed from: K */
    private Object f6233K;

    /* renamed from: L */
    private List<InterfaceC1498d<TranscodeType>> f6234L;

    /* renamed from: M */
    private C1392f<TranscodeType> f6235M;

    /* renamed from: N */
    private C1392f<TranscodeType> f6236N;

    /* renamed from: O */
    private Float f6237O;

    /* renamed from: P */
    private boolean f6238P = true;

    /* renamed from: Q */
    private boolean f6239Q;

    /* renamed from: R */
    private boolean f6240R;

    /* renamed from: com.bumptech.glide.f$a */
    static /* synthetic */ class a {

        /* renamed from: a */
        static final /* synthetic */ int[] f6241a;

        /* renamed from: b */
        static final /* synthetic */ int[] f6242b;

        static {
            int[] iArr = new int[Priority.values().length];
            f6242b = iArr;
            try {
                iArr[Priority.LOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6242b[Priority.NORMAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6242b[Priority.HIGH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f6242b[Priority.IMMEDIATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[ImageView.ScaleType.values().length];
            f6241a = iArr2;
            try {
                iArr2[ImageView.ScaleType.CENTER_CROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f6241a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f6241a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f6241a[ImageView.ScaleType.FIT_START.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f6241a[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f6241a[ImageView.ScaleType.FIT_XY.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f6241a[ImageView.ScaleType.CENTER.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f6241a[ImageView.ScaleType.MATRIX.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    @SuppressLint({"CheckResult"})
    protected C1392f(ComponentCallbacks2C1388b componentCallbacks2C1388b, ComponentCallbacks2C1393g componentCallbacks2C1393g, Class<TranscodeType> cls, Context context) {
        this.f6230H = componentCallbacks2C1388b;
        this.f6228F = componentCallbacks2C1393g;
        this.f6229G = cls;
        this.f6227E = context;
        this.f6232J = componentCallbacks2C1393g.m7704p(cls);
        this.f6231I = componentCallbacks2C1388b.m7659i();
        m7683a0(componentCallbacks2C1393g.m7702n());
        mo7691a(componentCallbacks2C1393g.m7703o());
    }

    /* renamed from: V */
    private InterfaceC1497c m7679V(InterfaceC3455d<TranscodeType> interfaceC3455d, InterfaceC1498d<TranscodeType> interfaceC1498d, AbstractC1495a<?> abstractC1495a, Executor executor) {
        return m7680W(new Object(), interfaceC3455d, interfaceC1498d, null, this.f6232J, abstractC1495a.m8166r(), abstractC1495a.m8163o(), abstractC1495a.m8162n(), abstractC1495a, executor);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: W */
    private InterfaceC1497c m7680W(Object obj, InterfaceC3455d<TranscodeType> interfaceC3455d, InterfaceC1498d<TranscodeType> interfaceC1498d, RequestCoordinator requestCoordinator, AbstractC1394h<?, ? super TranscodeType> abstractC1394h, Priority priority, int i6, int i7, AbstractC1495a<?> abstractC1495a, Executor executor) {
        RequestCoordinator requestCoordinator2;
        RequestCoordinator requestCoordinator3;
        if (this.f6236N != null) {
            requestCoordinator3 = new C1496b(obj, requestCoordinator);
            requestCoordinator2 = requestCoordinator3;
        } else {
            requestCoordinator2 = null;
            requestCoordinator3 = requestCoordinator;
        }
        InterfaceC1497c m7681X = m7681X(obj, interfaceC3455d, interfaceC1498d, requestCoordinator3, abstractC1394h, priority, i6, i7, abstractC1495a, executor);
        if (requestCoordinator2 == null) {
            return m7681X;
        }
        int m8163o = this.f6236N.m8163o();
        int m8162n = this.f6236N.m8162n();
        if (C3506k.m17357s(i6, i7) && !this.f6236N.m8140G()) {
            m8163o = abstractC1495a.m8163o();
            m8162n = abstractC1495a.m8162n();
        }
        C1392f<TranscodeType> c1392f = this.f6236N;
        C1496b c1496b = requestCoordinator2;
        c1496b.m8179o(m7681X, c1392f.m7680W(obj, interfaceC3455d, interfaceC1498d, c1496b, c1392f.f6232J, c1392f.m8166r(), m8163o, m8162n, this.f6236N, executor));
        return c1496b;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [com.bumptech.glide.request.a] */
    /* renamed from: X */
    private InterfaceC1497c m7681X(Object obj, InterfaceC3455d<TranscodeType> interfaceC3455d, InterfaceC1498d<TranscodeType> interfaceC1498d, RequestCoordinator requestCoordinator, AbstractC1394h<?, ? super TranscodeType> abstractC1394h, Priority priority, int i6, int i7, AbstractC1495a<?> abstractC1495a, Executor executor) {
        C1392f<TranscodeType> c1392f = this.f6235M;
        if (c1392f == null) {
            if (this.f6237O == null) {
                return m7687h0(obj, interfaceC3455d, interfaceC1498d, abstractC1495a, requestCoordinator, abstractC1394h, priority, i6, i7, executor);
            }
            C1501g c1501g = new C1501g(obj, requestCoordinator);
            c1501g.m8188n(m7687h0(obj, interfaceC3455d, interfaceC1498d, abstractC1495a, c1501g, abstractC1394h, priority, i6, i7, executor), m7687h0(obj, interfaceC3455d, interfaceC1498d, abstractC1495a.clone().m8146N(this.f6237O.floatValue()), c1501g, abstractC1394h, m7682Z(priority), i6, i7, executor));
            return c1501g;
        }
        if (this.f6240R) {
            throw new IllegalStateException("You cannot use a request as both the main request and a thumbnail, consider using clone() on the request(s) passed to thumbnail()");
        }
        AbstractC1394h<?, ? super TranscodeType> abstractC1394h2 = c1392f.f6238P ? abstractC1394h : c1392f.f6232J;
        Priority m8166r = c1392f.m8137B() ? this.f6235M.m8166r() : m7682Z(priority);
        int m8163o = this.f6235M.m8163o();
        int m8162n = this.f6235M.m8162n();
        if (C3506k.m17357s(i6, i7) && !this.f6235M.m8140G()) {
            m8163o = abstractC1495a.m8163o();
            m8162n = abstractC1495a.m8162n();
        }
        C1501g c1501g2 = new C1501g(obj, requestCoordinator);
        InterfaceC1497c m7687h0 = m7687h0(obj, interfaceC3455d, interfaceC1498d, abstractC1495a, c1501g2, abstractC1394h, priority, i6, i7, executor);
        this.f6240R = true;
        C1392f<TranscodeType> c1392f2 = this.f6235M;
        InterfaceC1497c m7680W = c1392f2.m7680W(obj, interfaceC3455d, interfaceC1498d, c1501g2, abstractC1394h2, m8166r, m8163o, m8162n, c1392f2, executor);
        this.f6240R = false;
        c1501g2.m8188n(m7687h0, m7680W);
        return c1501g2;
    }

    /* renamed from: Z */
    private Priority m7682Z(Priority priority) {
        int i6 = a.f6242b[priority.ordinal()];
        if (i6 == 1) {
            return Priority.NORMAL;
        }
        if (i6 == 2) {
            return Priority.HIGH;
        }
        if (i6 == 3 || i6 == 4) {
            return Priority.IMMEDIATE;
        }
        throw new IllegalArgumentException("unknown priority: " + m8166r());
    }

    @SuppressLint({"CheckResult"})
    /* renamed from: a0 */
    private void m7683a0(List<InterfaceC1498d<Object>> list) {
        Iterator<InterfaceC1498d<Object>> it = list.iterator();
        while (it.hasNext()) {
            m7688T((InterfaceC1498d) it.next());
        }
    }

    /* renamed from: c0 */
    private <Y extends InterfaceC3455d<TranscodeType>> Y m7684c0(Y y5, InterfaceC1498d<TranscodeType> interfaceC1498d, AbstractC1495a<?> abstractC1495a, Executor executor) {
        C3505j.m17337d(y5);
        if (!this.f6239Q) {
            throw new IllegalArgumentException("You must call #load() before calling #into()");
        }
        InterfaceC1497c m7679V = m7679V(y5, interfaceC1498d, abstractC1495a, executor);
        InterfaceC1497c mo17056g = y5.mo17056g();
        if (m7679V.mo8127d(mo17056g) && !m7685e0(abstractC1495a, mo17056g)) {
            if (!((InterfaceC1497c) C3505j.m17337d(mo17056g)).isRunning()) {
                mo17056g.mo8130g();
            }
            return y5;
        }
        this.f6228F.m7701m(y5);
        y5.mo17057i(m7679V);
        this.f6228F.m7710v(y5, m7679V);
        return y5;
    }

    /* renamed from: e0 */
    private boolean m7685e0(AbstractC1495a<?> abstractC1495a, InterfaceC1497c interfaceC1497c) {
        return !abstractC1495a.m8136A() && interfaceC1497c.mo8132i();
    }

    /* renamed from: g0 */
    private C1392f<TranscodeType> m7686g0(Object obj) {
        if (m8174z()) {
            return clone().m7686g0(obj);
        }
        this.f6233K = obj;
        this.f6239Q = true;
        return m8144L();
    }

    /* renamed from: h0 */
    private InterfaceC1497c m7687h0(Object obj, InterfaceC3455d<TranscodeType> interfaceC3455d, InterfaceC1498d<TranscodeType> interfaceC1498d, AbstractC1495a<?> abstractC1495a, RequestCoordinator requestCoordinator, AbstractC1394h<?, ? super TranscodeType> abstractC1394h, Priority priority, int i6, int i7, Executor executor) {
        Context context = this.f6227E;
        C1390d c1390d = this.f6231I;
        return SingleRequest.m8122x(context, c1390d, obj, this.f6233K, this.f6229G, abstractC1495a, i6, i7, priority, interfaceC3455d, interfaceC1498d, this.f6234L, requestCoordinator, c1390d.m7672e(), abstractC1394h.m7714b(), executor);
    }

    /* renamed from: T */
    public C1392f<TranscodeType> m7688T(InterfaceC1498d<TranscodeType> interfaceC1498d) {
        if (m8174z()) {
            return clone().m7688T(interfaceC1498d);
        }
        if (interfaceC1498d != null) {
            if (this.f6234L == null) {
                this.f6234L = new ArrayList();
            }
            this.f6234L.add(interfaceC1498d);
        }
        return m8144L();
    }

    @Override // com.bumptech.glide.request.AbstractC1495a
    /* renamed from: U, reason: merged with bridge method [inline-methods] */
    public C1392f<TranscodeType> mo7691a(AbstractC1495a<?> abstractC1495a) {
        C3505j.m17337d(abstractC1495a);
        return (C1392f) super.mo7691a(abstractC1495a);
    }

    @Override // com.bumptech.glide.request.AbstractC1495a
    /* renamed from: Y, reason: merged with bridge method [inline-methods] */
    public C1392f<TranscodeType> clone() {
        C1392f<TranscodeType> c1392f = (C1392f) super.clone();
        c1392f.f6232J = (AbstractC1394h<?, ? super TranscodeType>) c1392f.f6232J.clone();
        if (c1392f.f6234L != null) {
            c1392f.f6234L = new ArrayList(c1392f.f6234L);
        }
        C1392f<TranscodeType> c1392f2 = c1392f.f6235M;
        if (c1392f2 != null) {
            c1392f.f6235M = c1392f2.clone();
        }
        C1392f<TranscodeType> c1392f3 = c1392f.f6236N;
        if (c1392f3 != null) {
            c1392f.f6236N = c1392f3.clone();
        }
        return c1392f;
    }

    /* renamed from: b0 */
    public <Y extends InterfaceC3455d<TranscodeType>> Y m7692b0(Y y5) {
        return (Y) m7694d0(y5, null, C3500e.m17321b());
    }

    /* renamed from: d0 */
    <Y extends InterfaceC3455d<TranscodeType>> Y m7694d0(Y y5, InterfaceC1498d<TranscodeType> interfaceC1498d, Executor executor) {
        return (Y) m7684c0(y5, interfaceC1498d, this, executor);
    }

    /* renamed from: f0 */
    public C1392f<TranscodeType> m7695f0(Object obj) {
        return m7686g0(obj);
    }
}
