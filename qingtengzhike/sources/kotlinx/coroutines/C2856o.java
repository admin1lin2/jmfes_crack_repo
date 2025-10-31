package kotlinx.coroutines;

import kotlin.coroutines.InterfaceC2681c;
import kotlinx.coroutines.internal.C2819f;

/* renamed from: kotlinx.coroutines.o */
/* loaded from: classes.dex */
public final class C2856o {
    /* renamed from: a */
    public static final void m14849a(InterfaceC2844k<?> interfaceC2844k, InterfaceC2860p0 interfaceC2860p0) {
        interfaceC2844k.mo14731d(new C2863q0(interfaceC2860p0));
    }

    /* renamed from: b */
    public static final <T> C2850m<T> m14850b(InterfaceC2681c<? super T> interfaceC2681c) {
        if (!(interfaceC2681c instanceof C2819f)) {
            return new C2850m<>(interfaceC2681c, 1);
        }
        C2850m<T> m14662n = ((C2819f) interfaceC2681c).m14662n();
        if (m14662n == null || !m14662n.m14769I()) {
            m14662n = null;
        }
        return m14662n == null ? new C2850m<>(interfaceC2681c, 2) : m14662n;
    }
}
