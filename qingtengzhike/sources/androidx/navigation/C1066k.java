package androidx.navigation;

import kotlin.jvm.internal.C2706h;

/* renamed from: androidx.navigation.k */
/* loaded from: classes.dex */
public final class C1066k {

    /* renamed from: a */
    private final boolean f4656a;

    /* renamed from: b */
    private final boolean f4657b;

    /* renamed from: c */
    private final int f4658c;

    /* renamed from: d */
    private final boolean f4659d;

    /* renamed from: e */
    private final boolean f4660e;

    /* renamed from: f */
    private final int f4661f;

    /* renamed from: g */
    private final int f4662g;

    /* renamed from: h */
    private final int f4663h;

    /* renamed from: i */
    private final int f4664i;

    /* renamed from: j */
    private String f4665j;

    /* renamed from: androidx.navigation.k$a */
    public static final class a {

        /* renamed from: a */
        private boolean f4666a;

        /* renamed from: b */
        private boolean f4667b;

        /* renamed from: d */
        private String f4669d;

        /* renamed from: e */
        private boolean f4670e;

        /* renamed from: f */
        private boolean f4671f;

        /* renamed from: c */
        private int f4668c = -1;

        /* renamed from: g */
        private int f4672g = -1;

        /* renamed from: h */
        private int f4673h = -1;

        /* renamed from: i */
        private int f4674i = -1;

        /* renamed from: j */
        private int f4675j = -1;

        /* renamed from: i */
        public static /* synthetic */ a m5667i(a aVar, int i6, boolean z5, boolean z6, int i7, Object obj) {
            if ((i7 & 4) != 0) {
                z6 = false;
            }
            return aVar.m5674g(i6, z5, z6);
        }

        /* renamed from: a */
        public final C1066k m5668a() {
            String str = this.f4669d;
            return str != null ? new C1066k(this.f4666a, this.f4667b, str, this.f4670e, this.f4671f, this.f4672g, this.f4673h, this.f4674i, this.f4675j) : new C1066k(this.f4666a, this.f4667b, this.f4668c, this.f4670e, this.f4671f, this.f4672g, this.f4673h, this.f4674i, this.f4675j);
        }

        /* renamed from: b */
        public final a m5669b(int i6) {
            this.f4672g = i6;
            return this;
        }

        /* renamed from: c */
        public final a m5670c(int i6) {
            this.f4673h = i6;
            return this;
        }

        /* renamed from: d */
        public final a m5671d(boolean z5) {
            this.f4666a = z5;
            return this;
        }

        /* renamed from: e */
        public final a m5672e(int i6) {
            this.f4674i = i6;
            return this;
        }

        /* renamed from: f */
        public final a m5673f(int i6) {
            this.f4675j = i6;
            return this;
        }

        /* renamed from: g */
        public final a m5674g(int i6, boolean z5, boolean z6) {
            this.f4668c = i6;
            this.f4669d = null;
            this.f4670e = z5;
            this.f4671f = z6;
            return this;
        }

        /* renamed from: h */
        public final a m5675h(String str, boolean z5, boolean z6) {
            this.f4669d = str;
            this.f4668c = -1;
            this.f4670e = z5;
            this.f4671f = z6;
            return this;
        }

        /* renamed from: j */
        public final a m5676j(boolean z5) {
            this.f4667b = z5;
            return this;
        }
    }

    public C1066k(boolean z5, boolean z6, int i6, boolean z7, boolean z8, int i7, int i8, int i9, int i10) {
        this.f4656a = z5;
        this.f4657b = z6;
        this.f4658c = i6;
        this.f4659d = z7;
        this.f4660e = z8;
        this.f4661f = i7;
        this.f4662g = i8;
        this.f4663h = i9;
        this.f4664i = i10;
    }

    public C1066k(boolean z5, boolean z6, String str, boolean z7, boolean z8, int i6, int i7, int i8, int i9) {
        this(z5, z6, NavDestination.f4596n.m5584a(str).hashCode(), z7, z8, i6, i7, i8, i9);
        this.f4665j = str;
    }

    /* renamed from: a */
    public final int m5658a() {
        return this.f4661f;
    }

    /* renamed from: b */
    public final int m5659b() {
        return this.f4662g;
    }

    /* renamed from: c */
    public final int m5660c() {
        return this.f4663h;
    }

    /* renamed from: d */
    public final int m5661d() {
        return this.f4664i;
    }

    /* renamed from: e */
    public final int m5662e() {
        return this.f4658c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !C2706h.m14200a(C1066k.class, obj.getClass())) {
            return false;
        }
        C1066k c1066k = (C1066k) obj;
        return this.f4656a == c1066k.f4656a && this.f4657b == c1066k.f4657b && this.f4658c == c1066k.f4658c && C2706h.m14200a(this.f4665j, c1066k.f4665j) && this.f4659d == c1066k.f4659d && this.f4660e == c1066k.f4660e && this.f4661f == c1066k.f4661f && this.f4662g == c1066k.f4662g && this.f4663h == c1066k.f4663h && this.f4664i == c1066k.f4664i;
    }

    /* renamed from: f */
    public final boolean m5663f() {
        return this.f4659d;
    }

    /* renamed from: g */
    public final boolean m5664g() {
        return this.f4656a;
    }

    /* renamed from: h */
    public final boolean m5665h() {
        return this.f4660e;
    }

    public int hashCode() {
        int i6 = (((((m5664g() ? 1 : 0) * 31) + (m5666i() ? 1 : 0)) * 31) + this.f4658c) * 31;
        String str = this.f4665j;
        return ((((((((((((i6 + (str != null ? str.hashCode() : 0)) * 31) + (m5663f() ? 1 : 0)) * 31) + (m5665h() ? 1 : 0)) * 31) + this.f4661f) * 31) + this.f4662g) * 31) + this.f4663h) * 31) + this.f4664i;
    }

    /* renamed from: i */
    public final boolean m5666i() {
        return this.f4657b;
    }
}
