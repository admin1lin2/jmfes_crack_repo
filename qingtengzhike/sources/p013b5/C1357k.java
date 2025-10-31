package p013b5;

import java.net.ProtocolException;
import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;
import kotlin.text.C2749s;
import okhttp3.Protocol;

/* renamed from: b5.k */
/* loaded from: classes.dex */
public final class C1357k {

    /* renamed from: d */
    public static final a f6075d = new a(null);

    /* renamed from: a */
    public final Protocol f6076a;

    /* renamed from: b */
    public final int f6077b;

    /* renamed from: c */
    public final String f6078c;

    /* renamed from: b5.k$a */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(C2704f c2704f) {
            this();
        }

        /* renamed from: a */
        public final C1357k m7522a(String statusLine) {
            Protocol protocol;
            int i6;
            String str;
            C2706h.m14205f(statusLine, "statusLine");
            if (C2749s.m14431C(statusLine, "HTTP/1.", false, 2, null)) {
                i6 = 9;
                if (statusLine.length() < 9 || statusLine.charAt(8) != ' ') {
                    throw new ProtocolException("Unexpected status line: " + statusLine);
                }
                int charAt = statusLine.charAt(7) - '0';
                if (charAt == 0) {
                    protocol = Protocol.HTTP_1_0;
                } else {
                    if (charAt != 1) {
                        throw new ProtocolException("Unexpected status line: " + statusLine);
                    }
                    protocol = Protocol.HTTP_1_1;
                }
            } else {
                if (!C2749s.m14431C(statusLine, "ICY ", false, 2, null)) {
                    throw new ProtocolException("Unexpected status line: " + statusLine);
                }
                protocol = Protocol.HTTP_1_0;
                i6 = 4;
            }
            int i7 = i6 + 3;
            if (statusLine.length() < i7) {
                throw new ProtocolException("Unexpected status line: " + statusLine);
            }
            try {
                String substring = statusLine.substring(i6, i7);
                C2706h.m14204e(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                int parseInt = Integer.parseInt(substring);
                if (statusLine.length() <= i7) {
                    str = "";
                } else {
                    if (statusLine.charAt(i7) != ' ') {
                        throw new ProtocolException("Unexpected status line: " + statusLine);
                    }
                    str = statusLine.substring(i6 + 4);
                    C2706h.m14204e(str, "this as java.lang.String).substring(startIndex)");
                }
                return new C1357k(protocol, parseInt, str);
            } catch (NumberFormatException unused) {
                throw new ProtocolException("Unexpected status line: " + statusLine);
            }
        }
    }

    public C1357k(Protocol protocol, int i6, String message) {
        C2706h.m14205f(protocol, "protocol");
        C2706h.m14205f(message, "message");
        this.f6076a = protocol;
        this.f6077b = i6;
        this.f6078c = message;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f6076a == Protocol.HTTP_1_0 ? "HTTP/1.0" : "HTTP/1.1");
        sb.append(' ');
        sb.append(this.f6077b);
        sb.append(' ');
        sb.append(this.f6078c);
        String sb2 = sb.toString();
        C2706h.m14204e(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }
}
