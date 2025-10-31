package okhttp3;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.C2644a0;
import kotlin.collections.C2662m;
import kotlin.jvm.internal.C2706h;
import kotlin.text.C2749s;
import okhttp3.C3112t;
import p013b5.C1352f;
import p160x4.C3479d;

/* renamed from: okhttp3.y */
/* loaded from: classes.dex */
public final class C3117y {

    /* renamed from: a */
    private final C3113u f13805a;

    /* renamed from: b */
    private final String f13806b;

    /* renamed from: c */
    private final C3112t f13807c;

    /* renamed from: d */
    private final AbstractC3118z f13808d;

    /* renamed from: e */
    private final Map<Class<?>, Object> f13809e;

    /* renamed from: f */
    private C3080d f13810f;

    /* renamed from: okhttp3.y$a */
    public static class a {

        /* renamed from: a */
        private C3113u f13811a;

        /* renamed from: b */
        private String f13812b;

        /* renamed from: c */
        private C3112t.a f13813c;

        /* renamed from: d */
        private AbstractC3118z f13814d;

        /* renamed from: e */
        private Map<Class<?>, Object> f13815e;

        public a() {
            this.f13815e = new LinkedHashMap();
            this.f13812b = "GET";
            this.f13813c = new C3112t.a();
        }

        public a(C3117y request) {
            C2706h.m14205f(request, "request");
            this.f13815e = new LinkedHashMap();
            this.f13811a = request.m15963i();
            this.f13812b = request.m15961g();
            this.f13814d = request.m15955a();
            this.f13815e = request.m15957c().isEmpty() ? new LinkedHashMap<>() : C2644a0.m13987j(request.m15957c());
            this.f13813c = request.m15959e().m15807c();
        }

        /* renamed from: a */
        public a m15964a(String name, String value) {
            C2706h.m14205f(name, "name");
            C2706h.m14205f(value, "value");
            this.f13813c.m15810a(name, value);
            return this;
        }

        /* renamed from: b */
        public C3117y m15965b() {
            C3113u c3113u = this.f13811a;
            if (c3113u != null) {
                return new C3117y(c3113u, this.f13812b, this.f13813c.m15813d(), this.f13814d, C3479d.m17143S(this.f13815e));
            }
            throw new IllegalStateException("url == null".toString());
        }

        /* renamed from: c */
        public a m15966c(String name, String value) {
            C2706h.m14205f(name, "name");
            C2706h.m14205f(value, "value");
            this.f13813c.m15816g(name, value);
            return this;
        }

        /* renamed from: d */
        public a m15967d(C3112t headers) {
            C2706h.m14205f(headers, "headers");
            this.f13813c = headers.m15807c();
            return this;
        }

        /* renamed from: e */
        public a m15968e(String method, AbstractC3118z abstractC3118z) {
            C2706h.m14205f(method, "method");
            if (!(method.length() > 0)) {
                throw new IllegalArgumentException("method.isEmpty() == true".toString());
            }
            if (abstractC3118z == null) {
                if (!(true ^ C1352f.m7496d(method))) {
                    throw new IllegalArgumentException(("method " + method + " must have a request body.").toString());
                }
            } else if (!C1352f.m7495a(method)) {
                throw new IllegalArgumentException(("method " + method + " must not have a request body.").toString());
            }
            this.f13812b = method;
            this.f13814d = abstractC3118z;
            return this;
        }

        /* renamed from: f */
        public a m15969f(AbstractC3118z body) {
            C2706h.m14205f(body, "body");
            return m15968e("POST", body);
        }

        /* renamed from: g */
        public a m15970g(String name) {
            C2706h.m14205f(name, "name");
            this.f13813c.m15815f(name);
            return this;
        }

        /* renamed from: h */
        public a m15971h(String url) {
            StringBuilder sb;
            int i6;
            C2706h.m14205f(url, "url");
            if (!C2749s.m14429A(url, "ws:", true)) {
                if (C2749s.m14429A(url, "wss:", true)) {
                    sb = new StringBuilder();
                    sb.append("https:");
                    i6 = 4;
                }
                return m15972i(C3113u.f13716k.m15879d(url));
            }
            sb = new StringBuilder();
            sb.append("http:");
            i6 = 3;
            String substring = url.substring(i6);
            C2706h.m14204e(substring, "this as java.lang.String).substring(startIndex)");
            sb.append(substring);
            url = sb.toString();
            return m15972i(C3113u.f13716k.m15879d(url));
        }

        /* renamed from: i */
        public a m15972i(C3113u url) {
            C2706h.m14205f(url, "url");
            this.f13811a = url;
            return this;
        }
    }

    public C3117y(C3113u url, String method, C3112t headers, AbstractC3118z abstractC3118z, Map<Class<?>, ? extends Object> tags) {
        C2706h.m14205f(url, "url");
        C2706h.m14205f(method, "method");
        C2706h.m14205f(headers, "headers");
        C2706h.m14205f(tags, "tags");
        this.f13805a = url;
        this.f13806b = method;
        this.f13807c = headers;
        this.f13808d = abstractC3118z;
        this.f13809e = tags;
    }

    /* renamed from: a */
    public final AbstractC3118z m15955a() {
        return this.f13808d;
    }

    /* renamed from: b */
    public final C3080d m15956b() {
        C3080d c3080d = this.f13810f;
        if (c3080d != null) {
            return c3080d;
        }
        C3080d m15438b = C3080d.f13297n.m15438b(this.f13807c);
        this.f13810f = m15438b;
        return m15438b;
    }

    /* renamed from: c */
    public final Map<Class<?>, Object> m15957c() {
        return this.f13809e;
    }

    /* renamed from: d */
    public final String m15958d(String name) {
        C2706h.m14205f(name, "name");
        return this.f13807c.m15805a(name);
    }

    /* renamed from: e */
    public final C3112t m15959e() {
        return this.f13807c;
    }

    /* renamed from: f */
    public final boolean m15960f() {
        return this.f13805a.m15832i();
    }

    /* renamed from: g */
    public final String m15961g() {
        return this.f13806b;
    }

    /* renamed from: h */
    public final a m15962h() {
        return new a(this);
    }

    /* renamed from: i */
    public final C3113u m15963i() {
        return this.f13805a;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Request{method=");
        sb.append(this.f13806b);
        sb.append(", url=");
        sb.append(this.f13805a);
        if (this.f13807c.size() != 0) {
            sb.append(", headers=[");
            int i6 = 0;
            for (Pair<? extends String, ? extends String> pair : this.f13807c) {
                int i7 = i6 + 1;
                if (i6 < 0) {
                    C2662m.m14100o();
                }
                Pair<? extends String, ? extends String> pair2 = pair;
                String component1 = pair2.component1();
                String component2 = pair2.component2();
                if (i6 > 0) {
                    sb.append(", ");
                }
                sb.append(component1);
                sb.append(':');
                sb.append(component2);
                i6 = i7;
            }
            sb.append(']');
        }
        if (!this.f13809e.isEmpty()) {
            sb.append(", tags=");
            sb.append(this.f13809e);
        }
        sb.append('}');
        String sb2 = sb.toString();
        C2706h.m14204e(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }
}
