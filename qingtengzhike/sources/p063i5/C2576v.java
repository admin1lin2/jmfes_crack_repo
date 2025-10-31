package p063i5;

import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.jvm.internal.C2706h;

/* renamed from: i5.v */
/* loaded from: classes.dex */
final class C2576v extends C2556b {

    /* renamed from: o */
    private final Socket f12191o;

    public C2576v(Socket socket) {
        C2706h.m14205f(socket, "socket");
        this.f12191o = socket;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p063i5.C2556b
    /* renamed from: B */
    protected void mo13012B() {
        Logger logger;
        Level level;
        StringBuilder sb;
        Logger logger2;
        Exception exc;
        Logger logger3;
        try {
            this.f12191o.close();
        } catch (AssertionError e6) {
            if (!C2566l.m13723c(e6)) {
                throw e6;
            }
            logger3 = C2567m.f12165a;
            level = Level.WARNING;
            sb = new StringBuilder();
            exc = e6;
            logger2 = logger3;
            sb.append("Failed to close timed out socket ");
            sb.append(this.f12191o);
            logger2.log(level, sb.toString(), (Throwable) exc);
        } catch (Exception e7) {
            logger = C2567m.f12165a;
            level = Level.WARNING;
            sb = new StringBuilder();
            exc = e7;
            logger2 = logger;
            sb.append("Failed to close timed out socket ");
            sb.append(this.f12191o);
            logger2.log(level, sb.toString(), (Throwable) exc);
        }
    }

    @Override // p063i5.C2556b
    /* renamed from: x */
    protected IOException mo13014x(IOException iOException) {
        SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
        if (iOException != null) {
            socketTimeoutException.initCause(iOException);
        }
        return socketTimeoutException;
    }
}
