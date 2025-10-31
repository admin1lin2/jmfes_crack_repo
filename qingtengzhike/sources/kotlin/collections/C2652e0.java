package kotlin.collections;

import java.util.Collections;
import java.util.Set;
import kotlin.jvm.internal.C2706h;

/* renamed from: kotlin.collections.e0 */
/* loaded from: classes.dex */
class C2652e0 {
    /* renamed from: a */
    public static final <T> Set<T> m14020a(T t5) {
        Set<T> singleton = Collections.singleton(t5);
        C2706h.m14204e(singleton, "singleton(element)");
        return singleton;
    }
}
