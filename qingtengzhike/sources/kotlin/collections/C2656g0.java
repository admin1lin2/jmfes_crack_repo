package kotlin.collections;

import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.C2706h;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: kotlin.collections.g0 */
/* loaded from: classes.dex */
public class C2656g0 extends C2654f0 {
    /* renamed from: d */
    public static <T> Set<T> m14025d(Set<? extends T> set, T t5) {
        int m14149a;
        C2706h.m14205f(set, "<this>");
        m14149a = C2675z.m14149a(set.size());
        LinkedHashSet linkedHashSet = new LinkedHashSet(m14149a);
        boolean z5 = false;
        for (T t6 : set) {
            boolean z6 = true;
            if (!z5 && C2706h.m14200a(t6, t5)) {
                z5 = true;
                z6 = false;
            }
            if (z6) {
                linkedHashSet.add(t6);
            }
        }
        return linkedHashSet;
    }
}
