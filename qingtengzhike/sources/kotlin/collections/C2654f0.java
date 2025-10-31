package kotlin.collections;

import java.util.Set;
import kotlin.jvm.internal.C2706h;

/* renamed from: kotlin.collections.f0 */
/* loaded from: classes.dex */
class C2654f0 extends C2652e0 {
    /* renamed from: b */
    public static <T> Set<T> m14023b() {
        return EmptySet.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public static final <T> Set<T> m14024c(Set<? extends T> set) {
        Set<T> m14023b;
        C2706h.m14205f(set, "<this>");
        int size = set.size();
        if (size != 0) {
            return size != 1 ? set : C2652e0.m14020a(set.iterator().next());
        }
        m14023b = m14023b();
        return m14023b;
    }
}
