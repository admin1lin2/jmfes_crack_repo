package okhttp3.internal.http2;

import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;
import okhttp3.internal.http2.C3097a;
import p028d5.C2390a;
import p028d5.C2391b;
import p028d5.C2396g;
import p063i5.C2557c;
import p063i5.InterfaceC2558d;
import p160x4.C3479d;

/* renamed from: okhttp3.internal.http2.d */
/* loaded from: classes.dex */
public final class C3100d implements Closeable {

    /* renamed from: k */
    public static final a f13651k = new a(null);

    /* renamed from: l */
    private static final Logger f13652l = Logger.getLogger(C2391b.class.getName());

    /* renamed from: c */
    private final InterfaceC2558d f13653c;

    /* renamed from: f */
    private final boolean f13654f;

    /* renamed from: g */
    private final C2557c f13655g;

    /* renamed from: h */
    private int f13656h;

    /* renamed from: i */
    private boolean f13657i;

    /* renamed from: j */
    private final C3097a.b f13658j;

    /* renamed from: okhttp3.internal.http2.d$a */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(C2704f c2704f) {
            this();
        }
    }

    public C3100d(InterfaceC2558d sink, boolean z5) {
        C2706h.m14205f(sink, "sink");
        this.f13653c = sink;
        this.f13654f = z5;
        C2557c c2557c = new C2557c();
        this.f13655g = c2557c;
        this.f13656h = 16384;
        this.f13658j = new C3097a.b(0, false, c2557c, 3, null);
    }

    /* renamed from: E */
    private final void m15709E(int i6, long j6) {
        while (j6 > 0) {
            long min = Math.min(this.f13656h, j6);
            j6 -= min;
            m15716j(i6, (int) min, 9, j6 == 0 ? 4 : 0);
            this.f13653c.mo7624v(this.f13655g, min);
        }
    }

    /* renamed from: C */
    public final synchronized void m15710C(C2396g settings) {
        C2706h.m14205f(settings, "settings");
        if (this.f13657i) {
            throw new IOException("closed");
        }
        int i6 = 0;
        m15716j(0, settings.m13034i() * 6, 4, 0);
        while (i6 < 10) {
            if (settings.m13031f(i6)) {
                this.f13653c.writeShort(i6 != 4 ? i6 != 7 ? i6 : 4 : 3);
                this.f13653c.writeInt(settings.m13026a(i6));
            }
            i6++;
        }
        this.f13653c.flush();
    }

    /* renamed from: D */
    public final synchronized void m15711D(int i6, long j6) {
        if (this.f13657i) {
            throw new IOException("closed");
        }
        if (!(j6 != 0 && j6 <= 2147483647L)) {
            throw new IllegalArgumentException(("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: " + j6).toString());
        }
        m15716j(i6, 4, 8, 0);
        this.f13653c.writeInt((int) j6);
        this.f13653c.flush();
    }

    /* renamed from: c */
    public final synchronized void m15712c(C2396g peerSettings) {
        C2706h.m14205f(peerSettings, "peerSettings");
        if (this.f13657i) {
            throw new IOException("closed");
        }
        this.f13656h = peerSettings.m13030e(this.f13656h);
        if (peerSettings.m13027b() != -1) {
            this.f13658j.m15599e(peerSettings.m13027b());
        }
        m15716j(0, 0, 4, 1);
        this.f13653c.flush();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        this.f13657i = true;
        this.f13653c.close();
    }

    /* renamed from: f */
    public final synchronized void m15713f() {
        if (this.f13657i) {
            throw new IOException("closed");
        }
        if (this.f13654f) {
            Logger logger = f13652l;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(C3479d.m17168s(">> CONNECTION " + C2391b.f11555b.hex(), new Object[0]));
            }
            this.f13653c.mo13692o(C2391b.f11555b);
            this.f13653c.flush();
        }
    }

    public final synchronized void flush() {
        if (this.f13657i) {
            throw new IOException("closed");
        }
        this.f13653c.flush();
    }

    /* renamed from: g */
    public final synchronized void m15714g(boolean z5, int i6, C2557c c2557c, int i7) {
        if (this.f13657i) {
            throw new IOException("closed");
        }
        m15715h(i6, z5 ? 1 : 0, c2557c, i7);
    }

    /* renamed from: h */
    public final void m15715h(int i6, int i7, C2557c c2557c, int i8) {
        m15716j(i6, i8, 0, i7);
        if (i8 > 0) {
            InterfaceC2558d interfaceC2558d = this.f13653c;
            C2706h.m14202c(c2557c);
            interfaceC2558d.mo7624v(c2557c, i8);
        }
    }

    /* renamed from: j */
    public final void m15716j(int i6, int i7, int i8, int i9) {
        Logger logger = f13652l;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(C2391b.f11554a.m12967c(false, i6, i7, i8, i9));
        }
        if (!(i7 <= this.f13656h)) {
            throw new IllegalArgumentException(("FRAME_SIZE_ERROR length > " + this.f13656h + ": " + i7).toString());
        }
        if (!((Integer.MIN_VALUE & i6) == 0)) {
            throw new IllegalArgumentException(("reserved bit set: " + i6).toString());
        }
        C3479d.m17149Y(this.f13653c, i7);
        this.f13653c.writeByte(i8 & 255);
        this.f13653c.writeByte(i9 & 255);
        this.f13653c.writeInt(i6 & Integer.MAX_VALUE);
    }

    /* renamed from: l */
    public final synchronized void m15717l(int i6, ErrorCode errorCode, byte[] debugData) {
        C2706h.m14205f(errorCode, "errorCode");
        C2706h.m14205f(debugData, "debugData");
        if (this.f13657i) {
            throw new IOException("closed");
        }
        if (!(errorCode.getHttpCode() != -1)) {
            throw new IllegalArgumentException("errorCode.httpCode == -1".toString());
        }
        m15716j(0, debugData.length + 8, 7, 0);
        this.f13653c.writeInt(i6);
        this.f13653c.writeInt(errorCode.getHttpCode());
        if (!(debugData.length == 0)) {
            this.f13653c.write(debugData);
        }
        this.f13653c.flush();
    }

    /* renamed from: p */
    public final synchronized void m15718p(boolean z5, int i6, List<C2390a> headerBlock) {
        C2706h.m14205f(headerBlock, "headerBlock");
        if (this.f13657i) {
            throw new IOException("closed");
        }
        this.f13658j.m15601g(headerBlock);
        long size = this.f13655g.size();
        long min = Math.min(this.f13656h, size);
        int i7 = size == min ? 4 : 0;
        if (z5) {
            i7 |= 1;
        }
        m15716j(i6, (int) min, 1, i7);
        this.f13653c.mo7624v(this.f13655g, min);
        if (size > min) {
            m15709E(i6, size - min);
        }
    }

    /* renamed from: q */
    public final int m15719q() {
        return this.f13656h;
    }

    /* renamed from: s */
    public final synchronized void m15720s(boolean z5, int i6, int i7) {
        if (this.f13657i) {
            throw new IOException("closed");
        }
        m15716j(0, 8, 6, z5 ? 1 : 0);
        this.f13653c.writeInt(i6);
        this.f13653c.writeInt(i7);
        this.f13653c.flush();
    }

    /* renamed from: u */
    public final synchronized void m15721u(int i6, int i7, List<C2390a> requestHeaders) {
        C2706h.m14205f(requestHeaders, "requestHeaders");
        if (this.f13657i) {
            throw new IOException("closed");
        }
        this.f13658j.m15601g(requestHeaders);
        long size = this.f13655g.size();
        int min = (int) Math.min(this.f13656h - 4, size);
        long j6 = min;
        m15716j(i6, min + 4, 5, size == j6 ? 4 : 0);
        this.f13653c.writeInt(i7 & Integer.MAX_VALUE);
        this.f13653c.mo7624v(this.f13655g, j6);
        if (size > j6) {
            m15709E(i6, size - j6);
        }
    }

    /* renamed from: y */
    public final synchronized void m15722y(int i6, ErrorCode errorCode) {
        C2706h.m14205f(errorCode, "errorCode");
        if (this.f13657i) {
            throw new IOException("closed");
        }
        if (!(errorCode.getHttpCode() != -1)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        m15716j(i6, 4, 3, 0);
        this.f13653c.writeInt(errorCode.getHttpCode());
        this.f13653c.flush();
    }
}
