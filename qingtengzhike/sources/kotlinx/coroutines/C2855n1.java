package kotlinx.coroutines;

import kotlinx.coroutines.internal.C2840z;

/* renamed from: kotlinx.coroutines.n1 */
/* loaded from: classes.dex */
public final class C2855n1 {

    /* renamed from: a */
    private static final C2840z f12674a = new C2840z("COMPLETING_ALREADY");

    /* renamed from: b */
    public static final C2840z f12675b = new C2840z("COMPLETING_WAITING_CHILDREN");

    /* renamed from: c */
    private static final C2840z f12676c = new C2840z("COMPLETING_RETRY");

    /* renamed from: d */
    private static final C2840z f12677d = new C2840z("TOO_LATE_TO_CANCEL");

    /* renamed from: e */
    private static final C2840z f12678e = new C2840z("SEALED");

    /* renamed from: f */
    private static final C2866r0 f12679f = new C2866r0(false);

    /* renamed from: g */
    private static final C2866r0 f12680g = new C2866r0(true);

    /* renamed from: g */
    public static final Object m14847g(Object obj) {
        return obj instanceof InterfaceC2761b1 ? new C2764c1((InterfaceC2761b1) obj) : obj;
    }

    /* renamed from: h */
    public static final Object m14848h(Object obj) {
        InterfaceC2761b1 interfaceC2761b1;
        C2764c1 c2764c1 = obj instanceof C2764c1 ? (C2764c1) obj : null;
        return (c2764c1 == null || (interfaceC2761b1 = c2764c1.f12533a) == null) ? obj : interfaceC2761b1;
    }
}
