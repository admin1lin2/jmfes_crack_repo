package p124r4;

import kotlin.jvm.internal.C2704f;

/* renamed from: r4.c */
/* loaded from: classes.dex */
public final class C3305c extends C3303a {

    /* renamed from: i */
    public static final a f14168i = new a(null);

    /* renamed from: j */
    private static final C3305c f14169j = new C3305c(1, 0);

    /* renamed from: r4.c$a */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(C2704f c2704f) {
            this();
        }

        /* renamed from: a */
        public final C3305c m16633a() {
            return C3305c.f14169j;
        }
    }

    public C3305c(int i6, int i7) {
        super(i6, i7, 1);
    }

    @Override // p124r4.C3303a
    public boolean equals(Object obj) {
        if (obj instanceof C3305c) {
            if (!isEmpty() || !((C3305c) obj).isEmpty()) {
                C3305c c3305c = (C3305c) obj;
                if (m16624a() != c3305c.m16624a() || m16625b() != c3305c.m16625b()) {
                }
            }
            return true;
        }
        return false;
    }

    /* renamed from: f */
    public boolean m16630f(int i6) {
        return m16624a() <= i6 && i6 <= m16625b();
    }

    /* renamed from: g */
    public Integer m16631g() {
        return Integer.valueOf(m16625b());
    }

    /* renamed from: h */
    public Integer m16632h() {
        return Integer.valueOf(m16624a());
    }

    @Override // p124r4.C3303a
    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (m16624a() * 31) + m16625b();
    }

    @Override // p124r4.C3303a
    public boolean isEmpty() {
        return m16624a() > m16625b();
    }

    @Override // p124r4.C3303a
    public String toString() {
        return m16624a() + ".." + m16625b();
    }
}
