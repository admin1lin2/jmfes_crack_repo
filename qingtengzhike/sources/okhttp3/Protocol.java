package okhttp3;

import java.io.IOException;
import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;

/* loaded from: classes.dex */
public enum Protocol {
    HTTP_1_0("http/1.0"),
    HTTP_1_1("http/1.1"),
    SPDY_3("spdy/3.1"),
    HTTP_2("h2"),
    H2_PRIOR_KNOWLEDGE("h2_prior_knowledge"),
    QUIC("quic");

    public static final C3072a Companion = new C3072a(null);
    private final String protocol;

    /* renamed from: okhttp3.Protocol$a */
    public static final class C3072a {
        private C3072a() {
        }

        public /* synthetic */ C3072a(C2704f c2704f) {
            this();
        }

        /* renamed from: a */
        public final Protocol m15360a(String protocol) {
            C2706h.m14205f(protocol, "protocol");
            Protocol protocol2 = Protocol.HTTP_1_0;
            if (!C2706h.m14200a(protocol, protocol2.protocol)) {
                protocol2 = Protocol.HTTP_1_1;
                if (!C2706h.m14200a(protocol, protocol2.protocol)) {
                    protocol2 = Protocol.H2_PRIOR_KNOWLEDGE;
                    if (!C2706h.m14200a(protocol, protocol2.protocol)) {
                        protocol2 = Protocol.HTTP_2;
                        if (!C2706h.m14200a(protocol, protocol2.protocol)) {
                            protocol2 = Protocol.SPDY_3;
                            if (!C2706h.m14200a(protocol, protocol2.protocol)) {
                                protocol2 = Protocol.QUIC;
                                if (!C2706h.m14200a(protocol, protocol2.protocol)) {
                                    throw new IOException("Unexpected protocol: " + protocol);
                                }
                            }
                        }
                    }
                }
            }
            return protocol2;
        }
    }

    Protocol(String str) {
        this.protocol = str;
    }

    public static final Protocol get(String str) {
        return Companion.m15360a(str);
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.protocol;
    }
}
