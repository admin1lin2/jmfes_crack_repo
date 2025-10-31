package kotlinx.coroutines.scheduling;

import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;

/* renamed from: kotlinx.coroutines.scheduling.e */
/* loaded from: classes.dex */
public class C2878e extends ExecutorCoroutineDispatcher {

    /* renamed from: g */
    private final int f12721g;

    /* renamed from: h */
    private final int f12722h;

    /* renamed from: i */
    private final long f12723i;

    /* renamed from: j */
    private final String f12724j;

    /* renamed from: k */
    private CoroutineScheduler f12725k = m14907G();

    public C2878e(int i6, int i7, long j6, String str) {
        this.f12721g = i6;
        this.f12722h = i7;
        this.f12723i = j6;
        this.f12724j = str;
    }

    /* renamed from: G */
    private final CoroutineScheduler m14907G() {
        return new CoroutineScheduler(this.f12721g, this.f12722h, this.f12723i, this.f12724j);
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    /* renamed from: D */
    public void mo14454D(CoroutineContext coroutineContext, Runnable runnable) {
        CoroutineScheduler.m14874l(this.f12725k, runnable, null, false, 6, null);
    }

    /* renamed from: H */
    public final void m14908H(Runnable runnable, InterfaceC2881h interfaceC2881h, boolean z5) {
        this.f12725k.m14880j(runnable, interfaceC2881h, z5);
    }
}
