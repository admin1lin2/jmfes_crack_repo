package p142u4;

import kotlinx.coroutines.channels.BufferOverflow;
import p041f4.C2449h;
import p097n4.InterfaceC3031l;

/* renamed from: u4.g */
/* loaded from: classes.dex */
public final class C3414g {
    /* renamed from: a */
    public static final <E> InterfaceC3412e<E> m16960a(int i6, BufferOverflow bufferOverflow, InterfaceC3031l<? super E, C2449h> interfaceC3031l) {
        if (i6 == -2) {
            return new C3411d(bufferOverflow == BufferOverflow.SUSPEND ? InterfaceC3412e.f14330a.m16959a() : 1, bufferOverflow, interfaceC3031l);
        }
        if (i6 != -1) {
            return i6 != 0 ? i6 != Integer.MAX_VALUE ? (i6 == 1 && bufferOverflow == BufferOverflow.DROP_OLDEST) ? new C3417j(interfaceC3031l) : new C3411d(i6, bufferOverflow, interfaceC3031l) : new C3418k(interfaceC3031l) : bufferOverflow == BufferOverflow.SUSPEND ? new C3422o(interfaceC3031l) : new C3411d(1, bufferOverflow, interfaceC3031l);
        }
        if ((bufferOverflow != BufferOverflow.SUSPEND ? 0 : 1) != 0) {
            return new C3417j(interfaceC3031l);
        }
        throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow".toString());
    }

    /* renamed from: b */
    public static /* synthetic */ InterfaceC3412e m16961b(int i6, BufferOverflow bufferOverflow, InterfaceC3031l interfaceC3031l, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            i6 = 0;
        }
        if ((i7 & 2) != 0) {
            bufferOverflow = BufferOverflow.SUSPEND;
        }
        if ((i7 & 4) != 0) {
            interfaceC3031l = null;
        }
        return m16960a(i6, bufferOverflow, interfaceC3031l);
    }
}
