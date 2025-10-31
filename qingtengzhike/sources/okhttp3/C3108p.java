package okhttp3;

import java.nio.charset.Charset;
import kotlin.jvm.internal.C2706h;
import okio.ByteString;

/* renamed from: okhttp3.p */
/* loaded from: classes.dex */
public final class C3108p {

    /* renamed from: a */
    public static final C3108p f13700a = new C3108p();

    private C3108p() {
    }

    /* renamed from: a */
    public static final String m15767a(String username, String password, Charset charset) {
        C2706h.m14205f(username, "username");
        C2706h.m14205f(password, "password");
        C2706h.m14205f(charset, "charset");
        return "Basic " + ByteString.Companion.m15988c(username + ':' + password, charset).base64();
    }
}
