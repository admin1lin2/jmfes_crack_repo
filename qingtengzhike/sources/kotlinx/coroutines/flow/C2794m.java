package kotlinx.coroutines.flow;

import kotlin.coroutines.InterfaceC2681c;
import kotlinx.coroutines.flow.internal.AbstractC2787c;
import p041f4.C2449h;

/* renamed from: kotlinx.coroutines.flow.m */
/* loaded from: classes.dex */
public final class C2794m extends AbstractC2787c<SharedFlowImpl<?>> {

    /* renamed from: a */
    public long f12583a = -1;

    /* renamed from: b */
    public InterfaceC2681c<? super C2449h> f12584b;

    @Override // kotlinx.coroutines.flow.internal.AbstractC2787c
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean mo14545a(SharedFlowImpl<?> sharedFlowImpl) {
        if (this.f12583a >= 0) {
            return false;
        }
        this.f12583a = sharedFlowImpl.m14516T();
        return true;
    }

    @Override // kotlinx.coroutines.flow.internal.AbstractC2787c
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public InterfaceC2681c<C2449h>[] mo14546b(SharedFlowImpl<?> sharedFlowImpl) {
        long j6 = this.f12583a;
        this.f12583a = -1L;
        this.f12584b = null;
        return sharedFlowImpl.m14515S(j6);
    }
}
