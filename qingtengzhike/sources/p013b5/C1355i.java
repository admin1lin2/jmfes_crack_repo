package p013b5;

import java.net.Proxy;
import kotlin.jvm.internal.C2706h;
import okhttp3.C3113u;
import okhttp3.C3117y;

/* renamed from: b5.i */
/* loaded from: classes.dex */
public final class C1355i {

    /* renamed from: a */
    public static final C1355i f6072a = new C1355i();

    private C1355i() {
    }

    /* renamed from: b */
    private final boolean m7513b(C3117y c3117y, Proxy.Type type) {
        return !c3117y.m15960f() && type == Proxy.Type.HTTP;
    }

    /* renamed from: a */
    public final String m7514a(C3117y request, Proxy.Type proxyType) {
        C2706h.m14205f(request, "request");
        C2706h.m14205f(proxyType, "proxyType");
        StringBuilder sb = new StringBuilder();
        sb.append(request.m15961g());
        sb.append(' ');
        C1355i c1355i = f6072a;
        boolean m7513b = c1355i.m7513b(request, proxyType);
        C3113u m15963i = request.m15963i();
        if (m7513b) {
            sb.append(m15963i);
        } else {
            sb.append(c1355i.m7515c(m15963i));
        }
        sb.append(" HTTP/1.1");
        String sb2 = sb.toString();
        C2706h.m14204e(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }

    /* renamed from: c */
    public final String m7515c(C3113u url) {
        C2706h.m14205f(url, "url");
        String m15827d = url.m15827d();
        String m15829f = url.m15829f();
        if (m15829f == null) {
            return m15827d;
        }
        return m15827d + '?' + m15829f;
    }
}
