package androidx.loader.app;

import androidx.lifecycle.InterfaceC0984h0;
import androidx.lifecycle.InterfaceC0992n;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* renamed from: androidx.loader.app.a */
/* loaded from: classes.dex */
public abstract class AbstractC1005a {
    /* renamed from: b */
    public static <T extends InterfaceC0992n & InterfaceC0984h0> AbstractC1005a m5349b(T t5) {
        return new C1006b(t5, t5.mo214t());
    }

    @Deprecated
    /* renamed from: a */
    public abstract void mo5350a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

    /* renamed from: c */
    public abstract void mo5351c();
}
