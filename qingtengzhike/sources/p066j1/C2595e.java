package p066j1;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import p031e1.C2406b;
import p045g1.InterfaceC2468b;
import p066j1.InterfaceC2591a;

/* renamed from: j1.e */
/* loaded from: classes.dex */
public class C2595e implements InterfaceC2591a {

    /* renamed from: b */
    private final File f12211b;

    /* renamed from: c */
    private final long f12212c;

    /* renamed from: e */
    private C2406b f12214e;

    /* renamed from: d */
    private final C2593c f12213d = new C2593c();

    /* renamed from: a */
    private final C2600j f12210a = new C2600j();

    @Deprecated
    protected C2595e(File file, long j6) {
        this.f12211b = file;
        this.f12212c = j6;
    }

    /* renamed from: c */
    public static InterfaceC2591a m13778c(File file, long j6) {
        return new C2595e(file, j6);
    }

    /* renamed from: d */
    private synchronized C2406b m13779d() {
        if (this.f12214e == null) {
            this.f12214e = C2406b.m13113J(this.f12211b, 1, 1, this.f12212c);
        }
        return this.f12214e;
    }

    @Override // p066j1.InterfaceC2591a
    /* renamed from: a */
    public void mo13771a(InterfaceC2468b interfaceC2468b, InterfaceC2591a.b bVar) {
        C2406b m13779d;
        String m13799b = this.f12210a.m13799b(interfaceC2468b);
        this.f12213d.m13773a(m13799b);
        try {
            if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
                Log.v("DiskLruCacheWrapper", "Put: Obtained: " + m13799b + " for for Key: " + interfaceC2468b);
            }
            try {
                m13779d = m13779d();
            } catch (IOException e6) {
                if (Log.isLoggable("DiskLruCacheWrapper", 5)) {
                    Log.w("DiskLruCacheWrapper", "Unable to put to disk cache", e6);
                }
            }
            if (m13779d.m13133H(m13799b) != null) {
                return;
            }
            C2406b.c m13132E = m13779d.m13132E(m13799b);
            if (m13132E == null) {
                throw new IllegalStateException("Had two simultaneous puts for: " + m13799b);
            }
            try {
                if (bVar.mo7829a(m13132E.m13141f(0))) {
                    m13132E.m13140e();
                }
                m13132E.m13139b();
            } catch (Throwable th) {
                m13132E.m13139b();
                throw th;
            }
        } finally {
            this.f12213d.m13774b(m13799b);
        }
    }

    @Override // p066j1.InterfaceC2591a
    /* renamed from: b */
    public File mo13772b(InterfaceC2468b interfaceC2468b) {
        String m13799b = this.f12210a.m13799b(interfaceC2468b);
        if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
            Log.v("DiskLruCacheWrapper", "Get: Obtained: " + m13799b + " for for Key: " + interfaceC2468b);
        }
        try {
            C2406b.e m13133H = m13779d().m13133H(m13799b);
            if (m13133H != null) {
                return m13133H.m13156a(0);
            }
            return null;
        } catch (IOException e6) {
            if (!Log.isLoggable("DiskLruCacheWrapper", 5)) {
                return null;
            }
            Log.w("DiskLruCacheWrapper", "Unable to get from disk cache", e6);
            return null;
        }
    }
}
