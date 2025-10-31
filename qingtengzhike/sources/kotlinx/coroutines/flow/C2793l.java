package kotlinx.coroutines.flow;

import kotlin.jvm.internal.C2706h;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.internal.C2840z;

/* renamed from: kotlinx.coroutines.flow.l */
/* loaded from: classes.dex */
public final class C2793l {

    /* renamed from: a */
    public static final C2840z f12582a = new C2840z("NO_VALUE");

    /* renamed from: a */
    public static final <T> InterfaceC2781f<T> m14547a(int i6, int i7, BufferOverflow bufferOverflow) {
        boolean z5 = true;
        if (!(i6 >= 0)) {
            throw new IllegalArgumentException(C2706h.m14211l("replay cannot be negative, but was ", Integer.valueOf(i6)).toString());
        }
        if (!(i7 >= 0)) {
            throw new IllegalArgumentException(C2706h.m14211l("extraBufferCapacity cannot be negative, but was ", Integer.valueOf(i7)).toString());
        }
        if (i6 <= 0 && i7 <= 0 && bufferOverflow != BufferOverflow.SUSPEND) {
            z5 = false;
        }
        if (!z5) {
            throw new IllegalArgumentException(C2706h.m14211l("replay or extraBufferCapacity must be positive with non-default onBufferOverflow strategy ", bufferOverflow).toString());
        }
        int i8 = i7 + i6;
        if (i8 < 0) {
            i8 = Integer.MAX_VALUE;
        }
        return new SharedFlowImpl(i6, i8, bufferOverflow);
    }

    /* renamed from: b */
    public static /* synthetic */ InterfaceC2781f m14548b(int i6, int i7, BufferOverflow bufferOverflow, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            i6 = 0;
        }
        if ((i8 & 2) != 0) {
            i7 = 0;
        }
        if ((i8 & 4) != 0) {
            bufferOverflow = BufferOverflow.SUSPEND;
        }
        return m14547a(i6, i7, bufferOverflow);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public static final Object m14551e(Object[] objArr, long j6) {
        return objArr[(objArr.length - 1) & ((int) j6)];
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public static final void m14552f(Object[] objArr, long j6, Object obj) {
        objArr[(objArr.length - 1) & ((int) j6)] = obj;
    }
}
