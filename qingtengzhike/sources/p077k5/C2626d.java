package p077k5;

import android.os.Looper;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import p077k5.InterfaceC2628f;
import p077k5.InterfaceC2629g;
import p084l5.C2942a;
import p091m5.InterfaceC2985b;

/* renamed from: k5.d */
/* loaded from: classes.dex */
public class C2626d {

    /* renamed from: m */
    private static final ExecutorService f12358m = Executors.newCachedThreadPool();

    /* renamed from: e */
    boolean f12363e;

    /* renamed from: g */
    boolean f12365g;

    /* renamed from: h */
    boolean f12366h;

    /* renamed from: j */
    List<InterfaceC2985b> f12368j;

    /* renamed from: k */
    InterfaceC2628f f12369k;

    /* renamed from: l */
    InterfaceC2629g f12370l;

    /* renamed from: a */
    boolean f12359a = true;

    /* renamed from: b */
    boolean f12360b = true;

    /* renamed from: c */
    boolean f12361c = true;

    /* renamed from: d */
    boolean f12362d = true;

    /* renamed from: f */
    boolean f12364f = true;

    /* renamed from: i */
    ExecutorService f12367i = f12358m;

    C2626d() {
    }

    /* renamed from: a */
    static Object m13944a() {
        try {
            return Looper.getMainLooper();
        } catch (RuntimeException unused) {
            return null;
        }
    }

    /* renamed from: b */
    InterfaceC2628f m13945b() {
        InterfaceC2628f interfaceC2628f = this.f12369k;
        return interfaceC2628f != null ? interfaceC2628f : InterfaceC2628f.a.m13949a();
    }

    /* renamed from: c */
    InterfaceC2629g m13946c() {
        Object m13944a;
        InterfaceC2629g interfaceC2629g = this.f12370l;
        if (interfaceC2629g != null) {
            return interfaceC2629g;
        }
        if (!C2942a.m15102c() || (m13944a = m13944a()) == null) {
            return null;
        }
        return new InterfaceC2629g.a((Looper) m13944a);
    }
}
