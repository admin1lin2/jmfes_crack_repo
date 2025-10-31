package p159x3;

import java.util.UUID;

/* renamed from: x3.b */
/* loaded from: classes.dex */
public class C3474b {

    /* renamed from: a */
    private UUID[] f14451a = null;

    /* renamed from: b */
    private String[] f14452b = null;

    /* renamed from: c */
    private String f14453c = null;

    /* renamed from: d */
    private boolean f14454d = false;

    /* renamed from: e */
    private boolean f14455e = false;

    /* renamed from: f */
    private long f14456f = 10000;

    /* renamed from: x3.b$a */
    public static class a {

        /* renamed from: a */
        private UUID[] f14457a = null;

        /* renamed from: b */
        private String[] f14458b = null;

        /* renamed from: c */
        private String f14459c = null;

        /* renamed from: d */
        private boolean f14460d = false;

        /* renamed from: e */
        private boolean f14461e = false;

        /* renamed from: f */
        private long f14462f = 10000;

        /* renamed from: a */
        void m17109a(C3474b c3474b) {
            c3474b.f14451a = this.f14457a;
            c3474b.f14452b = this.f14458b;
            c3474b.f14453c = this.f14459c;
            c3474b.f14454d = this.f14460d;
            c3474b.f14455e = this.f14461e;
            c3474b.f14456f = this.f14462f;
        }

        /* renamed from: b */
        public C3474b m17110b() {
            C3474b c3474b = new C3474b();
            m17109a(c3474b);
            return c3474b;
        }

        /* renamed from: c */
        public a m17111c(String str) {
            this.f14459c = str;
            return this;
        }

        /* renamed from: d */
        public a m17112d(boolean z5, String... strArr) {
            this.f14461e = z5;
            this.f14458b = strArr;
            return this;
        }
    }

    /* renamed from: g */
    public String m17103g() {
        return this.f14453c;
    }

    /* renamed from: h */
    public String[] m17104h() {
        return this.f14452b;
    }

    /* renamed from: i */
    public long m17105i() {
        return this.f14456f;
    }

    /* renamed from: j */
    public UUID[] m17106j() {
        return this.f14451a;
    }

    /* renamed from: k */
    public boolean m17107k() {
        return this.f14454d;
    }

    /* renamed from: l */
    public boolean m17108l() {
        return this.f14455e;
    }
}
