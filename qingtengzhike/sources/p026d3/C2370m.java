package p026d3;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import p088m2.C2979m;

/* renamed from: d3.m */
/* loaded from: classes.dex */
public class C2370m {

    /* renamed from: m */
    public static final InterfaceC2360c f11470m = new C2368k(0.5f);

    /* renamed from: a */
    C2361d f11471a;

    /* renamed from: b */
    C2361d f11472b;

    /* renamed from: c */
    C2361d f11473c;

    /* renamed from: d */
    C2361d f11474d;

    /* renamed from: e */
    InterfaceC2360c f11475e;

    /* renamed from: f */
    InterfaceC2360c f11476f;

    /* renamed from: g */
    InterfaceC2360c f11477g;

    /* renamed from: h */
    InterfaceC2360c f11478h;

    /* renamed from: i */
    C2363f f11479i;

    /* renamed from: j */
    C2363f f11480j;

    /* renamed from: k */
    C2363f f11481k;

    /* renamed from: l */
    C2363f f11482l;

    /* renamed from: d3.m$b */
    public static final class b {

        /* renamed from: a */
        private C2361d f11483a;

        /* renamed from: b */
        private C2361d f11484b;

        /* renamed from: c */
        private C2361d f11485c;

        /* renamed from: d */
        private C2361d f11486d;

        /* renamed from: e */
        private InterfaceC2360c f11487e;

        /* renamed from: f */
        private InterfaceC2360c f11488f;

        /* renamed from: g */
        private InterfaceC2360c f11489g;

        /* renamed from: h */
        private InterfaceC2360c f11490h;

        /* renamed from: i */
        private C2363f f11491i;

        /* renamed from: j */
        private C2363f f11492j;

        /* renamed from: k */
        private C2363f f11493k;

        /* renamed from: l */
        private C2363f f11494l;

        public b() {
            this.f11483a = C2366i.m12809b();
            this.f11484b = C2366i.m12809b();
            this.f11485c = C2366i.m12809b();
            this.f11486d = C2366i.m12809b();
            this.f11487e = new C2358a(0.0f);
            this.f11488f = new C2358a(0.0f);
            this.f11489g = new C2358a(0.0f);
            this.f11490h = new C2358a(0.0f);
            this.f11491i = C2366i.m12810c();
            this.f11492j = C2366i.m12810c();
            this.f11493k = C2366i.m12810c();
            this.f11494l = C2366i.m12810c();
        }

        public b(C2370m c2370m) {
            this.f11483a = C2366i.m12809b();
            this.f11484b = C2366i.m12809b();
            this.f11485c = C2366i.m12809b();
            this.f11486d = C2366i.m12809b();
            this.f11487e = new C2358a(0.0f);
            this.f11488f = new C2358a(0.0f);
            this.f11489g = new C2358a(0.0f);
            this.f11490h = new C2358a(0.0f);
            this.f11491i = C2366i.m12810c();
            this.f11492j = C2366i.m12810c();
            this.f11493k = C2366i.m12810c();
            this.f11494l = C2366i.m12810c();
            this.f11483a = c2370m.f11471a;
            this.f11484b = c2370m.f11472b;
            this.f11485c = c2370m.f11473c;
            this.f11486d = c2370m.f11474d;
            this.f11487e = c2370m.f11475e;
            this.f11488f = c2370m.f11476f;
            this.f11489g = c2370m.f11477g;
            this.f11490h = c2370m.f11478h;
            this.f11491i = c2370m.f11479i;
            this.f11492j = c2370m.f11480j;
            this.f11493k = c2370m.f11481k;
            this.f11494l = c2370m.f11482l;
        }

        /* renamed from: n */
        private static float m12852n(C2361d c2361d) {
            if (c2361d instanceof C2369l) {
                return ((C2369l) c2361d).f11469a;
            }
            if (c2361d instanceof C2362e) {
                return ((C2362e) c2361d).f11414a;
            }
            return -1.0f;
        }

        /* renamed from: A */
        public b m12853A(InterfaceC2360c interfaceC2360c) {
            this.f11489g = interfaceC2360c;
            return this;
        }

        /* renamed from: B */
        public b m12854B(C2363f c2363f) {
            this.f11491i = c2363f;
            return this;
        }

        /* renamed from: C */
        public b m12855C(int i6, InterfaceC2360c interfaceC2360c) {
            return m12856D(C2366i.m12808a(i6)).m12858F(interfaceC2360c);
        }

        /* renamed from: D */
        public b m12856D(C2361d c2361d) {
            this.f11483a = c2361d;
            float m12852n = m12852n(c2361d);
            if (m12852n != -1.0f) {
                m12857E(m12852n);
            }
            return this;
        }

        /* renamed from: E */
        public b m12857E(float f6) {
            this.f11487e = new C2358a(f6);
            return this;
        }

        /* renamed from: F */
        public b m12858F(InterfaceC2360c interfaceC2360c) {
            this.f11487e = interfaceC2360c;
            return this;
        }

        /* renamed from: G */
        public b m12859G(int i6, InterfaceC2360c interfaceC2360c) {
            return m12860H(C2366i.m12808a(i6)).m12862J(interfaceC2360c);
        }

        /* renamed from: H */
        public b m12860H(C2361d c2361d) {
            this.f11484b = c2361d;
            float m12852n = m12852n(c2361d);
            if (m12852n != -1.0f) {
                m12861I(m12852n);
            }
            return this;
        }

        /* renamed from: I */
        public b m12861I(float f6) {
            this.f11488f = new C2358a(f6);
            return this;
        }

        /* renamed from: J */
        public b m12862J(InterfaceC2360c interfaceC2360c) {
            this.f11488f = interfaceC2360c;
            return this;
        }

        /* renamed from: m */
        public C2370m m12863m() {
            return new C2370m(this);
        }

        /* renamed from: o */
        public b m12864o(float f6) {
            return m12857E(f6).m12861I(f6).m12875z(f6).m12871v(f6);
        }

        /* renamed from: p */
        public b m12865p(InterfaceC2360c interfaceC2360c) {
            return m12858F(interfaceC2360c).m12862J(interfaceC2360c).m12853A(interfaceC2360c).m12872w(interfaceC2360c);
        }

        /* renamed from: q */
        public b m12866q(int i6, float f6) {
            return m12867r(C2366i.m12808a(i6)).m12864o(f6);
        }

        /* renamed from: r */
        public b m12867r(C2361d c2361d) {
            return m12856D(c2361d).m12860H(c2361d).m12874y(c2361d).m12870u(c2361d);
        }

        /* renamed from: s */
        public b m12868s(C2363f c2363f) {
            this.f11493k = c2363f;
            return this;
        }

        /* renamed from: t */
        public b m12869t(int i6, InterfaceC2360c interfaceC2360c) {
            return m12870u(C2366i.m12808a(i6)).m12872w(interfaceC2360c);
        }

        /* renamed from: u */
        public b m12870u(C2361d c2361d) {
            this.f11486d = c2361d;
            float m12852n = m12852n(c2361d);
            if (m12852n != -1.0f) {
                m12871v(m12852n);
            }
            return this;
        }

        /* renamed from: v */
        public b m12871v(float f6) {
            this.f11490h = new C2358a(f6);
            return this;
        }

        /* renamed from: w */
        public b m12872w(InterfaceC2360c interfaceC2360c) {
            this.f11490h = interfaceC2360c;
            return this;
        }

        /* renamed from: x */
        public b m12873x(int i6, InterfaceC2360c interfaceC2360c) {
            return m12874y(C2366i.m12808a(i6)).m12853A(interfaceC2360c);
        }

        /* renamed from: y */
        public b m12874y(C2361d c2361d) {
            this.f11485c = c2361d;
            float m12852n = m12852n(c2361d);
            if (m12852n != -1.0f) {
                m12875z(m12852n);
            }
            return this;
        }

        /* renamed from: z */
        public b m12875z(float f6) {
            this.f11489g = new C2358a(f6);
            return this;
        }
    }

    /* renamed from: d3.m$c */
    public interface c {
        /* renamed from: a */
        InterfaceC2360c mo12807a(InterfaceC2360c interfaceC2360c);
    }

    public C2370m() {
        this.f11471a = C2366i.m12809b();
        this.f11472b = C2366i.m12809b();
        this.f11473c = C2366i.m12809b();
        this.f11474d = C2366i.m12809b();
        this.f11475e = new C2358a(0.0f);
        this.f11476f = new C2358a(0.0f);
        this.f11477g = new C2358a(0.0f);
        this.f11478h = new C2358a(0.0f);
        this.f11479i = C2366i.m12810c();
        this.f11480j = C2366i.m12810c();
        this.f11481k = C2366i.m12810c();
        this.f11482l = C2366i.m12810c();
    }

    private C2370m(b bVar) {
        this.f11471a = bVar.f11483a;
        this.f11472b = bVar.f11484b;
        this.f11473c = bVar.f11485c;
        this.f11474d = bVar.f11486d;
        this.f11475e = bVar.f11487e;
        this.f11476f = bVar.f11488f;
        this.f11477g = bVar.f11489g;
        this.f11478h = bVar.f11490h;
        this.f11479i = bVar.f11491i;
        this.f11480j = bVar.f11492j;
        this.f11481k = bVar.f11493k;
        this.f11482l = bVar.f11494l;
    }

    /* renamed from: a */
    public static b m12815a() {
        return new b();
    }

    /* renamed from: b */
    public static b m12816b(Context context, int i6, int i7) {
        return m12817c(context, i6, i7, 0);
    }

    /* renamed from: c */
    private static b m12817c(Context context, int i6, int i7, int i8) {
        return m12818d(context, i6, i7, new C2358a(i8));
    }

    /* renamed from: d */
    private static b m12818d(Context context, int i6, int i7, InterfaceC2360c interfaceC2360c) {
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i6);
        if (i7 != 0) {
            contextThemeWrapper = new ContextThemeWrapper(contextThemeWrapper, i7);
        }
        TypedArray obtainStyledAttributes = contextThemeWrapper.obtainStyledAttributes(C2979m.ShapeAppearance);
        try {
            int i8 = obtainStyledAttributes.getInt(C2979m.ShapeAppearance_cornerFamily, 0);
            int i9 = obtainStyledAttributes.getInt(C2979m.ShapeAppearance_cornerFamilyTopLeft, i8);
            int i10 = obtainStyledAttributes.getInt(C2979m.ShapeAppearance_cornerFamilyTopRight, i8);
            int i11 = obtainStyledAttributes.getInt(C2979m.ShapeAppearance_cornerFamilyBottomRight, i8);
            int i12 = obtainStyledAttributes.getInt(C2979m.ShapeAppearance_cornerFamilyBottomLeft, i8);
            InterfaceC2360c m12822m = m12822m(obtainStyledAttributes, C2979m.ShapeAppearance_cornerSize, interfaceC2360c);
            InterfaceC2360c m12822m2 = m12822m(obtainStyledAttributes, C2979m.ShapeAppearance_cornerSizeTopLeft, m12822m);
            InterfaceC2360c m12822m3 = m12822m(obtainStyledAttributes, C2979m.ShapeAppearance_cornerSizeTopRight, m12822m);
            InterfaceC2360c m12822m4 = m12822m(obtainStyledAttributes, C2979m.ShapeAppearance_cornerSizeBottomRight, m12822m);
            return new b().m12855C(i9, m12822m2).m12859G(i10, m12822m3).m12873x(i11, m12822m4).m12869t(i12, m12822m(obtainStyledAttributes, C2979m.ShapeAppearance_cornerSizeBottomLeft, m12822m));
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: e */
    public static b m12819e(Context context, AttributeSet attributeSet, int i6, int i7) {
        return m12820f(context, attributeSet, i6, i7, 0);
    }

    /* renamed from: f */
    public static b m12820f(Context context, AttributeSet attributeSet, int i6, int i7, int i8) {
        return m12821g(context, attributeSet, i6, i7, new C2358a(i8));
    }

    /* renamed from: g */
    public static b m12821g(Context context, AttributeSet attributeSet, int i6, int i7, InterfaceC2360c interfaceC2360c) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2979m.MaterialShape, i6, i7);
        int resourceId = obtainStyledAttributes.getResourceId(C2979m.MaterialShape_shapeAppearance, 0);
        int resourceId2 = obtainStyledAttributes.getResourceId(C2979m.MaterialShape_shapeAppearanceOverlay, 0);
        obtainStyledAttributes.recycle();
        return m12818d(context, resourceId, resourceId2, interfaceC2360c);
    }

    /* renamed from: m */
    private static InterfaceC2360c m12822m(TypedArray typedArray, int i6, InterfaceC2360c interfaceC2360c) {
        TypedValue peekValue = typedArray.peekValue(i6);
        if (peekValue == null) {
            return interfaceC2360c;
        }
        int i7 = peekValue.type;
        return i7 == 5 ? new C2358a(TypedValue.complexToDimensionPixelSize(peekValue.data, typedArray.getResources().getDisplayMetrics())) : i7 == 6 ? new C2368k(peekValue.getFraction(1.0f, 1.0f)) : interfaceC2360c;
    }

    /* renamed from: h */
    public C2363f m12823h() {
        return this.f11481k;
    }

    /* renamed from: i */
    public C2361d m12824i() {
        return this.f11474d;
    }

    /* renamed from: j */
    public InterfaceC2360c m12825j() {
        return this.f11478h;
    }

    /* renamed from: k */
    public C2361d m12826k() {
        return this.f11473c;
    }

    /* renamed from: l */
    public InterfaceC2360c m12827l() {
        return this.f11477g;
    }

    /* renamed from: n */
    public C2363f m12828n() {
        return this.f11482l;
    }

    /* renamed from: o */
    public C2363f m12829o() {
        return this.f11480j;
    }

    /* renamed from: p */
    public C2363f m12830p() {
        return this.f11479i;
    }

    /* renamed from: q */
    public C2361d m12831q() {
        return this.f11471a;
    }

    /* renamed from: r */
    public InterfaceC2360c m12832r() {
        return this.f11475e;
    }

    /* renamed from: s */
    public C2361d m12833s() {
        return this.f11472b;
    }

    /* renamed from: t */
    public InterfaceC2360c m12834t() {
        return this.f11476f;
    }

    /* renamed from: u */
    public boolean m12835u(RectF rectF) {
        boolean z5 = this.f11482l.getClass().equals(C2363f.class) && this.f11480j.getClass().equals(C2363f.class) && this.f11479i.getClass().equals(C2363f.class) && this.f11481k.getClass().equals(C2363f.class);
        float mo12735a = this.f11475e.mo12735a(rectF);
        return z5 && ((this.f11476f.mo12735a(rectF) > mo12735a ? 1 : (this.f11476f.mo12735a(rectF) == mo12735a ? 0 : -1)) == 0 && (this.f11478h.mo12735a(rectF) > mo12735a ? 1 : (this.f11478h.mo12735a(rectF) == mo12735a ? 0 : -1)) == 0 && (this.f11477g.mo12735a(rectF) > mo12735a ? 1 : (this.f11477g.mo12735a(rectF) == mo12735a ? 0 : -1)) == 0) && ((this.f11472b instanceof C2369l) && (this.f11471a instanceof C2369l) && (this.f11473c instanceof C2369l) && (this.f11474d instanceof C2369l));
    }

    /* renamed from: v */
    public b m12836v() {
        return new b(this);
    }

    /* renamed from: w */
    public C2370m m12837w(float f6) {
        return m12836v().m12864o(f6).m12863m();
    }

    /* renamed from: x */
    public C2370m m12838x(InterfaceC2360c interfaceC2360c) {
        return m12836v().m12865p(interfaceC2360c).m12863m();
    }

    /* renamed from: y */
    public C2370m m12839y(c cVar) {
        return m12836v().m12858F(cVar.mo12807a(m12832r())).m12862J(cVar.mo12807a(m12834t())).m12872w(cVar.mo12807a(m12825j())).m12853A(cVar.mo12807a(m12827l())).m12863m();
    }
}
