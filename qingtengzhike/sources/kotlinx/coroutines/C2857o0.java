package kotlinx.coroutines;

import kotlinx.coroutines.internal.C2832r;
import kotlinx.coroutines.scheduling.C2875b;
import kotlinx.coroutines.scheduling.ExecutorC2874a;

/* renamed from: kotlinx.coroutines.o0 */
/* loaded from: classes.dex */
public final class C2857o0 {

    /* renamed from: a */
    public static final C2857o0 f12681a = new C2857o0();

    /* renamed from: b */
    private static final CoroutineDispatcher f12682b = C2875b.f12719l;

    /* renamed from: c */
    private static final CoroutineDispatcher f12683c = C2902x1.f12762f;

    /* renamed from: d */
    private static final CoroutineDispatcher f12684d = ExecutorC2874a.f12717g;

    private C2857o0() {
    }

    /* renamed from: a */
    public static final CoroutineDispatcher m14851a() {
        return f12682b;
    }

    /* renamed from: b */
    public static final CoroutineDispatcher m14852b() {
        return f12684d;
    }

    /* renamed from: c */
    public static final AbstractC2861p1 m14853c() {
        return C2832r.f12646c;
    }
}
