package p013b5;

import kotlin.jvm.internal.C2706h;

/* renamed from: b5.f */
/* loaded from: classes.dex */
public final class C1352f {

    /* renamed from: a */
    public static final C1352f f6059a = new C1352f();

    private C1352f() {
    }

    /* renamed from: a */
    public static final boolean m7495a(String method) {
        C2706h.m14205f(method, "method");
        return (C2706h.m14200a(method, "GET") || C2706h.m14200a(method, "HEAD")) ? false : true;
    }

    /* renamed from: d */
    public static final boolean m7496d(String method) {
        C2706h.m14205f(method, "method");
        return C2706h.m14200a(method, "POST") || C2706h.m14200a(method, "PUT") || C2706h.m14200a(method, "PATCH") || C2706h.m14200a(method, "PROPPATCH") || C2706h.m14200a(method, "REPORT");
    }

    /* renamed from: b */
    public final boolean m7497b(String method) {
        C2706h.m14205f(method, "method");
        return !C2706h.m14200a(method, "PROPFIND");
    }

    /* renamed from: c */
    public final boolean m7498c(String method) {
        C2706h.m14205f(method, "method");
        return C2706h.m14200a(method, "PROPFIND");
    }
}
