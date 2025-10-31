package kotlinx.coroutines.internal;

import kotlin.jvm.internal.C2706h;

/* renamed from: kotlinx.coroutines.internal.l */
/* loaded from: classes.dex */
public final class C2826l {
    /* renamed from: a */
    public static final void m14684a(int i6) {
        if (!(i6 >= 1)) {
            throw new IllegalArgumentException(C2706h.m14211l("Expected positive parallelism level, but got ", Integer.valueOf(i6)).toString());
        }
    }
}
