package kotlinx.coroutines.internal;

/* renamed from: kotlinx.coroutines.internal.n */
/* loaded from: classes.dex */
public final class C2828n {

    /* renamed from: a */
    private static final Object f12632a = new C2840z("CONDITION_FALSE");

    /* renamed from: b */
    private static final Object f12633b = new C2840z("LIST_EMPTY");

    /* renamed from: a */
    public static final Object m14685a() {
        return f12632a;
    }

    /* renamed from: b */
    public static final LockFreeLinkedListNode m14686b(Object obj) {
        C2836v c2836v = obj instanceof C2836v ? (C2836v) obj : null;
        LockFreeLinkedListNode lockFreeLinkedListNode = c2836v != null ? c2836v.f12650a : null;
        return lockFreeLinkedListNode == null ? (LockFreeLinkedListNode) obj : lockFreeLinkedListNode;
    }
}
