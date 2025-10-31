package p089m3;

import p089m3.C2982c;
import p096n3.C3019a;

/* renamed from: m3.b */
/* loaded from: classes.dex */
public class C2981b {

    /* renamed from: c */
    private static volatile C2981b f13093c;

    /* renamed from: a */
    private C2980a f13094a;

    /* renamed from: b */
    private C3019a f13095b = null;

    private C2981b(C2980a c2980a) {
        this.f13094a = c2980a;
    }

    /* renamed from: a */
    public static C2981b m15207a(C2980a c2980a) {
        if (f13093c == null) {
            f13093c = new C2981b(c2980a);
        }
        return f13093c;
    }

    /* renamed from: c */
    private void m15208c(C3019a c3019a) {
        this.f13095b = c3019a;
    }

    /* renamed from: b */
    public C2982c<C3019a> m15209b(String str, String str2) {
        C2982c<C3019a> m15206a = this.f13094a.m15206a(str, str2);
        if (m15206a instanceof C2982c.c) {
            m15208c((C3019a) ((C2982c.c) m15206a).m15211a());
        }
        return m15206a;
    }
}
