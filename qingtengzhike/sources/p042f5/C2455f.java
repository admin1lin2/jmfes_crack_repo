package p042f5;

import java.util.logging.Handler;
import java.util.logging.LogRecord;
import kotlin.jvm.internal.C2706h;

/* renamed from: f5.f */
/* loaded from: classes.dex */
public final class C2455f extends Handler {

    /* renamed from: a */
    public static final C2455f f11836a = new C2455f();

    private C2455f() {
    }

    @Override // java.util.logging.Handler
    public void close() {
    }

    @Override // java.util.logging.Handler
    public void flush() {
    }

    @Override // java.util.logging.Handler
    public void publish(LogRecord record) {
        int m13292b;
        C2706h.m14205f(record, "record");
        C2454e c2454e = C2454e.f11833a;
        String loggerName = record.getLoggerName();
        C2706h.m14204e(loggerName, "record.loggerName");
        m13292b = C2456g.m13292b(record);
        String message = record.getMessage();
        C2706h.m14204e(message, "record.message");
        c2454e.m13289a(loggerName, m13292b, message, record.getThrown());
    }
}
