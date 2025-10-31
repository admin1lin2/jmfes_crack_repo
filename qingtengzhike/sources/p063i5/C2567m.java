package p063i5;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.logging.Logger;
import kotlin.jvm.internal.C2706h;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: i5.m */
/* loaded from: classes.dex */
final /* synthetic */ class C2567m {

    /* renamed from: a */
    private static final Logger f12165a = Logger.getLogger("okio.Okio");

    /* renamed from: b */
    public static final boolean m13728b(AssertionError assertionError) {
        C2706h.m14205f(assertionError, "<this>");
        if (assertionError.getCause() == null) {
            return false;
        }
        String message = assertionError.getMessage();
        return message != null ? StringsKt__StringsKt.m14322H(message, "getsockname failed", false, 2, null) : false;
    }

    /* renamed from: c */
    public static final InterfaceC2575u m13729c(Socket socket) {
        C2706h.m14205f(socket, "<this>");
        C2576v c2576v = new C2576v(socket);
        OutputStream outputStream = socket.getOutputStream();
        C2706h.m14204e(outputStream, "getOutputStream(...)");
        return c2576v.m13646z(new C2570p(outputStream, c2576v));
    }

    /* renamed from: d */
    public static final InterfaceC2577w m13730d(InputStream inputStream) {
        C2706h.m14205f(inputStream, "<this>");
        return new C2565k(inputStream, new C2578x());
    }

    /* renamed from: e */
    public static final InterfaceC2577w m13731e(Socket socket) {
        C2706h.m14205f(socket, "<this>");
        C2576v c2576v = new C2576v(socket);
        InputStream inputStream = socket.getInputStream();
        C2706h.m14204e(inputStream, "getInputStream(...)");
        return c2576v.m13642A(new C2565k(inputStream, c2576v));
    }
}
