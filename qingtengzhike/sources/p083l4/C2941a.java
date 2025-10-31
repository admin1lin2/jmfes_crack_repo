package p083l4;

import java.io.Closeable;
import p041f4.C2443b;

/* renamed from: l4.a */
/* loaded from: classes.dex */
public final class C2941a {
    /* renamed from: a */
    public static final void m15101a(Closeable closeable, Throwable th) {
        if (closeable != null) {
            if (th == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th2) {
                C2443b.m13273a(th, th2);
            }
        }
    }
}
