package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;
import kotlin.Result;
import kotlin.jvm.internal.C2706h;
import kotlinx.coroutines.InterfaceC2844k;
import p041f4.C2446e;
import p097n4.InterfaceC3020a;

/* renamed from: androidx.lifecycle.WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1 */
/* loaded from: classes.dex */
public final class C0968xfdb59cc4 implements InterfaceC0990l {

    /* renamed from: c */
    final /* synthetic */ Lifecycle.State f4320c;

    /* renamed from: f */
    final /* synthetic */ Lifecycle f4321f;

    /* renamed from: g */
    final /* synthetic */ InterfaceC2844k<Object> f4322g;

    /* renamed from: h */
    final /* synthetic */ InterfaceC3020a<Object> f4323h;

    @Override // androidx.lifecycle.InterfaceC0990l
    /* renamed from: d */
    public void mo217d(InterfaceC0992n source, Lifecycle.Event event) {
        InterfaceC2844k<Object> interfaceC2844k;
        LifecycleDestroyedException th;
        Object m17391constructorimpl;
        C2706h.m14205f(source, "source");
        C2706h.m14205f(event, "event");
        if (event == Lifecycle.Event.upTo(this.f4320c)) {
            this.f4321f.mo5223c(this);
            interfaceC2844k = this.f4322g;
            InterfaceC3020a<Object> interfaceC3020a = this.f4323h;
            try {
                Result.C2639a c2639a = Result.Companion;
                m17391constructorimpl = Result.m17391constructorimpl(interfaceC3020a.invoke());
            } catch (Throwable th2) {
                th = th2;
                Result.C2639a c2639a2 = Result.Companion;
            }
            interfaceC2844k.resumeWith(m17391constructorimpl);
        }
        if (event != Lifecycle.Event.ON_DESTROY) {
            return;
        }
        this.f4321f.mo5223c(this);
        interfaceC2844k = this.f4322g;
        Result.C2639a c2639a3 = Result.Companion;
        th = new LifecycleDestroyedException();
        m17391constructorimpl = Result.m17391constructorimpl(C2446e.m13274a(th));
        interfaceC2844k.resumeWith(m17391constructorimpl);
    }
}
