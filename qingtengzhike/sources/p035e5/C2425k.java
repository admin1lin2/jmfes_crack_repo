package p035e5;

import java.util.List;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;
import okhttp3.Protocol;

/* renamed from: e5.k */
/* loaded from: classes.dex */
public class C2425k extends C2427m {

    /* renamed from: d */
    public static final a f11766d = new a(0 == true ? 1 : 0);

    /* renamed from: e */
    private static final boolean f11767e;

    /* renamed from: e5.k$a */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(C2704f c2704f) {
            this();
        }

        /* renamed from: a */
        public final C2425k m13199a() {
            if (m13200b()) {
                return new C2425k();
            }
            return null;
        }

        /* renamed from: b */
        public final boolean m13200b() {
            return C2425k.f11767e;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x001e, code lost:
    
        if (r1.intValue() >= 9) goto L12;
     */
    static {
        /*
            e5.k$a r0 = new e5.k$a
            r1 = 0
            r0.<init>(r1)
            p035e5.C2425k.f11766d = r0
            java.lang.String r0 = "java.specification.version"
            java.lang.String r0 = java.lang.System.getProperty(r0)
            if (r0 == 0) goto L14
            java.lang.Integer r1 = kotlin.text.C2741k.m14407i(r0)
        L14:
            r0 = 1
            r2 = 0
            if (r1 == 0) goto L23
            int r1 = r1.intValue()
            r3 = 9
            if (r1 < r3) goto L21
            goto L2c
        L21:
            r0 = 0
            goto L2c
        L23:
            java.lang.Class<javax.net.ssl.SSLSocket> r1 = javax.net.ssl.SSLSocket.class
            java.lang.String r3 = "getApplicationProtocol"
            java.lang.Class[] r4 = new java.lang.Class[r2]     // Catch: java.lang.NoSuchMethodException -> L21
            r1.getMethod(r3, r4)     // Catch: java.lang.NoSuchMethodException -> L21
        L2c:
            p035e5.C2425k.f11767e = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p035e5.C2425k.<clinit>():void");
    }

    @Override // p035e5.C2427m
    /* renamed from: e */
    public void mo13168e(SSLSocket sslSocket, String str, List<Protocol> protocols) {
        C2706h.m14205f(sslSocket, "sslSocket");
        C2706h.m14205f(protocols, "protocols");
        SSLParameters sSLParameters = sslSocket.getSSLParameters();
        sSLParameters.setApplicationProtocols((String[]) C2427m.f11771a.m13214b(protocols).toArray(new String[0]));
        sslSocket.setSSLParameters(sSLParameters);
    }

    @Override // p035e5.C2427m
    /* renamed from: g */
    public String mo13169g(SSLSocket sslSocket) {
        String applicationProtocol;
        C2706h.m14205f(sslSocket, "sslSocket");
        try {
            applicationProtocol = sslSocket.getApplicationProtocol();
            if (applicationProtocol == null ? true : C2706h.m14200a(applicationProtocol, "")) {
                return null;
            }
            return applicationProtocol;
        } catch (UnsupportedOperationException unused) {
            return null;
        }
    }
}
