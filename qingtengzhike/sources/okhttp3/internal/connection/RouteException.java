package okhttp3.internal.connection;

import java.io.IOException;
import kotlin.jvm.internal.C2706h;
import p041f4.C2443b;

/* loaded from: classes.dex */
public final class RouteException extends RuntimeException {
    private final IOException firstConnectException;
    private IOException lastConnectException;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RouteException(IOException firstConnectException) {
        super(firstConnectException);
        C2706h.m14205f(firstConnectException, "firstConnectException");
        this.firstConnectException = firstConnectException;
        this.lastConnectException = firstConnectException;
    }

    public final void addConnectException(IOException e6) {
        C2706h.m14205f(e6, "e");
        C2443b.m13273a(this.firstConnectException, e6);
        this.lastConnectException = e6;
    }

    public final IOException getFirstConnectException() {
        return this.firstConnectException;
    }

    public final IOException getLastConnectException() {
        return this.lastConnectException;
    }
}
