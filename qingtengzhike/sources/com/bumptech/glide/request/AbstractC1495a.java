package com.bumptech.glide.request;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.engine.AbstractC1425h;
import com.bumptech.glide.load.resource.bitmap.C1475q;
import com.bumptech.glide.request.AbstractC1495a;
import java.util.Map;
import p045g1.C2470d;
import p045g1.InterfaceC2468b;
import p045g1.InterfaceC2473g;
import p121r1.C3293c;
import p121r1.C3296f;
import p163y1.C3486a;
import p169z1.C3497b;
import p169z1.C3505j;
import p169z1.C3506k;

/* renamed from: com.bumptech.glide.request.a */
/* loaded from: classes.dex */
public abstract class AbstractC1495a<T extends AbstractC1495a<T>> implements Cloneable {

    /* renamed from: A */
    private boolean f6673A;

    /* renamed from: B */
    private boolean f6674B;

    /* renamed from: D */
    private boolean f6676D;

    /* renamed from: c */
    private int f6677c;

    /* renamed from: i */
    private Drawable f6681i;

    /* renamed from: j */
    private int f6682j;

    /* renamed from: k */
    private Drawable f6683k;

    /* renamed from: l */
    private int f6684l;

    /* renamed from: q */
    private boolean f6689q;

    /* renamed from: s */
    private Drawable f6691s;

    /* renamed from: t */
    private int f6692t;

    /* renamed from: x */
    private boolean f6696x;

    /* renamed from: y */
    private Resources.Theme f6697y;

    /* renamed from: z */
    private boolean f6698z;

    /* renamed from: f */
    private float f6678f = 1.0f;

    /* renamed from: g */
    private AbstractC1425h f6679g = AbstractC1425h.f6404e;

    /* renamed from: h */
    private Priority f6680h = Priority.NORMAL;

    /* renamed from: m */
    private boolean f6685m = true;

    /* renamed from: n */
    private int f6686n = -1;

    /* renamed from: o */
    private int f6687o = -1;

    /* renamed from: p */
    private InterfaceC2468b f6688p = C3486a.m17274c();

    /* renamed from: r */
    private boolean f6690r = true;

    /* renamed from: u */
    private C2470d f6693u = new C2470d();

    /* renamed from: v */
    private Map<Class<?>, InterfaceC2473g<?>> f6694v = new C3497b();

    /* renamed from: w */
    private Class<?> f6695w = Object.class;

    /* renamed from: C */
    private boolean f6675C = true;

    /* renamed from: D */
    private boolean m8133D(int i6) {
        return m8134E(this.f6677c, i6);
    }

    /* renamed from: E */
    private static boolean m8134E(int i6, int i7) {
        return (i6 & i7) != 0;
    }

    /* renamed from: K */
    private T m8135K() {
        return this;
    }

    /* renamed from: A */
    public final boolean m8136A() {
        return this.f6685m;
    }

    /* renamed from: B */
    public final boolean m8137B() {
        return m8133D(8);
    }

    /* renamed from: C */
    boolean m8138C() {
        return this.f6675C;
    }

    /* renamed from: F */
    public final boolean m8139F() {
        return this.f6689q;
    }

    /* renamed from: G */
    public final boolean m8140G() {
        return C3506k.m17357s(this.f6687o, this.f6686n);
    }

    /* renamed from: H */
    public T m8141H() {
        this.f6696x = true;
        return m8135K();
    }

    /* renamed from: I */
    public T m8142I(int i6, int i7) {
        if (this.f6698z) {
            return (T) clone().m8142I(i6, i7);
        }
        this.f6687o = i6;
        this.f6686n = i7;
        this.f6677c |= 512;
        return m8144L();
    }

    /* renamed from: J */
    public T m8143J(Priority priority) {
        if (this.f6698z) {
            return (T) clone().m8143J(priority);
        }
        this.f6680h = (Priority) C3505j.m17337d(priority);
        this.f6677c |= 8;
        return m8144L();
    }

    /* renamed from: L */
    protected final T m8144L() {
        if (this.f6696x) {
            throw new IllegalStateException("You cannot modify locked T, consider clone()");
        }
        return m8135K();
    }

    /* renamed from: M */
    public T m8145M(InterfaceC2468b interfaceC2468b) {
        if (this.f6698z) {
            return (T) clone().m8145M(interfaceC2468b);
        }
        this.f6688p = (InterfaceC2468b) C3505j.m17337d(interfaceC2468b);
        this.f6677c |= 1024;
        return m8144L();
    }

    /* renamed from: N */
    public T m8146N(float f6) {
        if (this.f6698z) {
            return (T) clone().m8146N(f6);
        }
        if (f6 < 0.0f || f6 > 1.0f) {
            throw new IllegalArgumentException("sizeMultiplier must be between 0 and 1");
        }
        this.f6678f = f6;
        this.f6677c |= 2;
        return m8144L();
    }

    /* renamed from: O */
    public T m8147O(boolean z5) {
        if (this.f6698z) {
            return (T) clone().m8147O(true);
        }
        this.f6685m = !z5;
        this.f6677c |= 256;
        return m8144L();
    }

    /* renamed from: P */
    public T m8148P(InterfaceC2473g<Bitmap> interfaceC2473g) {
        return m8149Q(interfaceC2473g, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: Q */
    T m8149Q(InterfaceC2473g<Bitmap> interfaceC2473g, boolean z5) {
        if (this.f6698z) {
            return (T) clone().m8149Q(interfaceC2473g, z5);
        }
        C1475q c1475q = new C1475q(interfaceC2473g, z5);
        m8150R(Bitmap.class, interfaceC2473g, z5);
        m8150R(Drawable.class, c1475q, z5);
        m8150R(BitmapDrawable.class, c1475q.m8022c(), z5);
        m8150R(C3293c.class, new C3296f(interfaceC2473g), z5);
        return m8144L();
    }

    /* renamed from: R */
    <Y> T m8150R(Class<Y> cls, InterfaceC2473g<Y> interfaceC2473g, boolean z5) {
        if (this.f6698z) {
            return (T) clone().m8150R(cls, interfaceC2473g, z5);
        }
        C3505j.m17337d(cls);
        C3505j.m17337d(interfaceC2473g);
        this.f6694v.put(cls, interfaceC2473g);
        int i6 = this.f6677c | 2048;
        this.f6690r = true;
        int i7 = i6 | 65536;
        this.f6677c = i7;
        this.f6675C = false;
        if (z5) {
            this.f6677c = i7 | 131072;
            this.f6689q = true;
        }
        return m8144L();
    }

    /* renamed from: S */
    public T m8151S(boolean z5) {
        if (this.f6698z) {
            return (T) clone().m8151S(z5);
        }
        this.f6676D = z5;
        this.f6677c |= 1048576;
        return m8144L();
    }

    /* renamed from: a */
    public T mo7691a(AbstractC1495a<?> abstractC1495a) {
        if (this.f6698z) {
            return (T) clone().mo7691a(abstractC1495a);
        }
        if (m8134E(abstractC1495a.f6677c, 2)) {
            this.f6678f = abstractC1495a.f6678f;
        }
        if (m8134E(abstractC1495a.f6677c, 262144)) {
            this.f6673A = abstractC1495a.f6673A;
        }
        if (m8134E(abstractC1495a.f6677c, 1048576)) {
            this.f6676D = abstractC1495a.f6676D;
        }
        if (m8134E(abstractC1495a.f6677c, 4)) {
            this.f6679g = abstractC1495a.f6679g;
        }
        if (m8134E(abstractC1495a.f6677c, 8)) {
            this.f6680h = abstractC1495a.f6680h;
        }
        if (m8134E(abstractC1495a.f6677c, 16)) {
            this.f6681i = abstractC1495a.f6681i;
            this.f6682j = 0;
            this.f6677c &= -33;
        }
        if (m8134E(abstractC1495a.f6677c, 32)) {
            this.f6682j = abstractC1495a.f6682j;
            this.f6681i = null;
            this.f6677c &= -17;
        }
        if (m8134E(abstractC1495a.f6677c, 64)) {
            this.f6683k = abstractC1495a.f6683k;
            this.f6684l = 0;
            this.f6677c &= -129;
        }
        if (m8134E(abstractC1495a.f6677c, 128)) {
            this.f6684l = abstractC1495a.f6684l;
            this.f6683k = null;
            this.f6677c &= -65;
        }
        if (m8134E(abstractC1495a.f6677c, 256)) {
            this.f6685m = abstractC1495a.f6685m;
        }
        if (m8134E(abstractC1495a.f6677c, 512)) {
            this.f6687o = abstractC1495a.f6687o;
            this.f6686n = abstractC1495a.f6686n;
        }
        if (m8134E(abstractC1495a.f6677c, 1024)) {
            this.f6688p = abstractC1495a.f6688p;
        }
        if (m8134E(abstractC1495a.f6677c, 4096)) {
            this.f6695w = abstractC1495a.f6695w;
        }
        if (m8134E(abstractC1495a.f6677c, 8192)) {
            this.f6691s = abstractC1495a.f6691s;
            this.f6692t = 0;
            this.f6677c &= -16385;
        }
        if (m8134E(abstractC1495a.f6677c, 16384)) {
            this.f6692t = abstractC1495a.f6692t;
            this.f6691s = null;
            this.f6677c &= -8193;
        }
        if (m8134E(abstractC1495a.f6677c, 32768)) {
            this.f6697y = abstractC1495a.f6697y;
        }
        if (m8134E(abstractC1495a.f6677c, 65536)) {
            this.f6690r = abstractC1495a.f6690r;
        }
        if (m8134E(abstractC1495a.f6677c, 131072)) {
            this.f6689q = abstractC1495a.f6689q;
        }
        if (m8134E(abstractC1495a.f6677c, 2048)) {
            this.f6694v.putAll(abstractC1495a.f6694v);
            this.f6675C = abstractC1495a.f6675C;
        }
        if (m8134E(abstractC1495a.f6677c, 524288)) {
            this.f6674B = abstractC1495a.f6674B;
        }
        if (!this.f6690r) {
            this.f6694v.clear();
            int i6 = this.f6677c & (-2049);
            this.f6689q = false;
            this.f6677c = i6 & (-131073);
            this.f6675C = true;
        }
        this.f6677c |= abstractC1495a.f6677c;
        this.f6693u.m13319d(abstractC1495a.f6693u);
        return m8144L();
    }

    /* renamed from: b */
    public T m8152b() {
        if (this.f6696x && !this.f6698z) {
            throw new IllegalStateException("You cannot auto lock an already locked options object, try clone() first");
        }
        this.f6698z = true;
        return m8141H();
    }

    @Override // 
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public T clone() {
        try {
            T t5 = (T) super.clone();
            C2470d c2470d = new C2470d();
            t5.f6693u = c2470d;
            c2470d.m13319d(this.f6693u);
            C3497b c3497b = new C3497b();
            t5.f6694v = c3497b;
            c3497b.putAll(this.f6694v);
            t5.f6696x = false;
            t5.f6698z = false;
            return t5;
        } catch (CloneNotSupportedException e6) {
            throw new RuntimeException(e6);
        }
    }

    /* renamed from: d */
    public T m8153d(Class<?> cls) {
        if (this.f6698z) {
            return (T) clone().m8153d(cls);
        }
        this.f6695w = (Class) C3505j.m17337d(cls);
        this.f6677c |= 4096;
        return m8144L();
    }

    /* renamed from: e */
    public T m8154e(AbstractC1425h abstractC1425h) {
        if (this.f6698z) {
            return (T) clone().m8154e(abstractC1425h);
        }
        this.f6679g = (AbstractC1425h) C3505j.m17337d(abstractC1425h);
        this.f6677c |= 4;
        return m8144L();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AbstractC1495a)) {
            return false;
        }
        AbstractC1495a abstractC1495a = (AbstractC1495a) obj;
        return Float.compare(abstractC1495a.f6678f, this.f6678f) == 0 && this.f6682j == abstractC1495a.f6682j && C3506k.m17341c(this.f6681i, abstractC1495a.f6681i) && this.f6684l == abstractC1495a.f6684l && C3506k.m17341c(this.f6683k, abstractC1495a.f6683k) && this.f6692t == abstractC1495a.f6692t && C3506k.m17341c(this.f6691s, abstractC1495a.f6691s) && this.f6685m == abstractC1495a.f6685m && this.f6686n == abstractC1495a.f6686n && this.f6687o == abstractC1495a.f6687o && this.f6689q == abstractC1495a.f6689q && this.f6690r == abstractC1495a.f6690r && this.f6673A == abstractC1495a.f6673A && this.f6674B == abstractC1495a.f6674B && this.f6679g.equals(abstractC1495a.f6679g) && this.f6680h == abstractC1495a.f6680h && this.f6693u.equals(abstractC1495a.f6693u) && this.f6694v.equals(abstractC1495a.f6694v) && this.f6695w.equals(abstractC1495a.f6695w) && C3506k.m17341c(this.f6688p, abstractC1495a.f6688p) && C3506k.m17341c(this.f6697y, abstractC1495a.f6697y);
    }

    /* renamed from: g */
    public final AbstractC1425h m8155g() {
        return this.f6679g;
    }

    /* renamed from: h */
    public final int m8156h() {
        return this.f6682j;
    }

    public int hashCode() {
        return C3506k.m17352n(this.f6697y, C3506k.m17352n(this.f6688p, C3506k.m17352n(this.f6695w, C3506k.m17352n(this.f6694v, C3506k.m17352n(this.f6693u, C3506k.m17352n(this.f6680h, C3506k.m17352n(this.f6679g, C3506k.m17353o(this.f6674B, C3506k.m17353o(this.f6673A, C3506k.m17353o(this.f6690r, C3506k.m17353o(this.f6689q, C3506k.m17351m(this.f6687o, C3506k.m17351m(this.f6686n, C3506k.m17353o(this.f6685m, C3506k.m17352n(this.f6691s, C3506k.m17351m(this.f6692t, C3506k.m17352n(this.f6683k, C3506k.m17351m(this.f6684l, C3506k.m17352n(this.f6681i, C3506k.m17351m(this.f6682j, C3506k.m17349k(this.f6678f)))))))))))))))))))));
    }

    /* renamed from: i */
    public final Drawable m8157i() {
        return this.f6681i;
    }

    /* renamed from: j */
    public final Drawable m8158j() {
        return this.f6691s;
    }

    /* renamed from: k */
    public final int m8159k() {
        return this.f6692t;
    }

    /* renamed from: l */
    public final boolean m8160l() {
        return this.f6674B;
    }

    /* renamed from: m */
    public final C2470d m8161m() {
        return this.f6693u;
    }

    /* renamed from: n */
    public final int m8162n() {
        return this.f6686n;
    }

    /* renamed from: o */
    public final int m8163o() {
        return this.f6687o;
    }

    /* renamed from: p */
    public final Drawable m8164p() {
        return this.f6683k;
    }

    /* renamed from: q */
    public final int m8165q() {
        return this.f6684l;
    }

    /* renamed from: r */
    public final Priority m8166r() {
        return this.f6680h;
    }

    /* renamed from: s */
    public final Class<?> m8167s() {
        return this.f6695w;
    }

    /* renamed from: t */
    public final InterfaceC2468b m8168t() {
        return this.f6688p;
    }

    /* renamed from: u */
    public final float m8169u() {
        return this.f6678f;
    }

    /* renamed from: v */
    public final Resources.Theme m8170v() {
        return this.f6697y;
    }

    /* renamed from: w */
    public final Map<Class<?>, InterfaceC2473g<?>> m8171w() {
        return this.f6694v;
    }

    /* renamed from: x */
    public final boolean m8172x() {
        return this.f6676D;
    }

    /* renamed from: y */
    public final boolean m8173y() {
        return this.f6673A;
    }

    /* renamed from: z */
    protected final boolean m8174z() {
        return this.f6698z;
    }
}
