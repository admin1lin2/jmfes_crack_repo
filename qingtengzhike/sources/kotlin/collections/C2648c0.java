package kotlin.collections;

import java.util.Map;
import kotlin.jvm.internal.C2706h;
import kotlin.sequences.InterfaceC2720g;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: kotlin.collections.c0 */
/* loaded from: classes.dex */
public class C2648c0 extends C2646b0 {
    /* renamed from: k */
    public static <K, V> InterfaceC2720g<Map.Entry<K, V>> m13991k(Map<? extends K, ? extends V> map) {
        InterfaceC2720g<Map.Entry<K, V>> m14140z;
        C2706h.m14205f(map, "<this>");
        m14140z = C2670u.m14140z(map.entrySet());
        return m14140z;
    }
}
