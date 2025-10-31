package kotlinx.coroutines.internal;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.C2706h;
import kotlinx.coroutines.InterfaceC2896v1;

/* renamed from: kotlinx.coroutines.internal.f0 */
/* loaded from: classes.dex */
final class C2820f0 {

    /* renamed from: a */
    public final CoroutineContext f12619a;

    /* renamed from: b */
    private final Object[] f12620b;

    /* renamed from: c */
    private final InterfaceC2896v1<Object>[] f12621c;

    /* renamed from: d */
    private int f12622d;

    public C2820f0(CoroutineContext coroutineContext, int i6) {
        this.f12619a = coroutineContext;
        this.f12620b = new Object[i6];
        this.f12621c = new InterfaceC2896v1[i6];
    }

    /* renamed from: a */
    public final void m14667a(InterfaceC2896v1<?> interfaceC2896v1, Object obj) {
        Object[] objArr = this.f12620b;
        int i6 = this.f12622d;
        objArr[i6] = obj;
        InterfaceC2896v1<Object>[] interfaceC2896v1Arr = this.f12621c;
        this.f12622d = i6 + 1;
        interfaceC2896v1Arr[i6] = interfaceC2896v1;
    }

    /* renamed from: b */
    public final void m14668b(CoroutineContext coroutineContext) {
        int length = this.f12621c.length - 1;
        if (length < 0) {
            return;
        }
        while (true) {
            int i6 = length - 1;
            InterfaceC2896v1<Object> interfaceC2896v1 = this.f12621c[length];
            C2706h.m14202c(interfaceC2896v1);
            interfaceC2896v1.m14947j(coroutineContext, this.f12620b[length]);
            if (i6 < 0) {
                return;
            } else {
                length = i6;
            }
        }
    }
}
