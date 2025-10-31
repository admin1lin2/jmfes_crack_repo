package p066j1;

import java.io.File;
import p066j1.InterfaceC2591a;

/* renamed from: j1.d */
/* loaded from: classes.dex */
public class C2594d implements InterfaceC2591a.a {

    /* renamed from: a */
    private final long f12208a;

    /* renamed from: b */
    private final a f12209b;

    /* renamed from: j1.d$a */
    public interface a {
        /* renamed from: a */
        File mo13777a();
    }

    public C2594d(a aVar, long j6) {
        this.f12208a = j6;
        this.f12209b = aVar;
    }

    @Override // p066j1.InterfaceC2591a.a
    public InterfaceC2591a build() {
        File mo13777a = this.f12209b.mo13777a();
        if (mo13777a == null) {
            return null;
        }
        if (mo13777a.isDirectory() || mo13777a.mkdirs()) {
            return C2595e.m13778c(mo13777a, this.f12208a);
        }
        return null;
    }
}
