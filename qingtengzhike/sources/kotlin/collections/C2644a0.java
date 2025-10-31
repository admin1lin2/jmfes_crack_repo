package kotlin.collections;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.C2706h;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: kotlin.collections.a0 */
/* loaded from: classes.dex */
public class C2644a0 extends C2675z {
    /* renamed from: d */
    public static <K, V> Map<K, V> m13981d() {
        EmptyMap emptyMap = EmptyMap.INSTANCE;
        C2706h.m14203d(emptyMap, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.emptyMap, V of kotlin.collections.MapsKt__MapsKt.emptyMap>");
        return emptyMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: e */
    public static final <K, V> Map<K, V> m13982e(Map<K, ? extends V> map) {
        Map<K, V> m13981d;
        C2706h.m14205f(map, "<this>");
        int size = map.size();
        if (size != 0) {
            return size != 1 ? map : C2675z.m14151c(map);
        }
        m13981d = m13981d();
        return m13981d;
    }

    /* renamed from: f */
    public static final <K, V> void m13983f(Map<? super K, ? super V> map, Iterable<? extends Pair<? extends K, ? extends V>> pairs) {
        C2706h.m14205f(map, "<this>");
        C2706h.m14205f(pairs, "pairs");
        for (Pair<? extends K, ? extends V> pair : pairs) {
            map.put(pair.component1(), pair.component2());
        }
    }

    /* renamed from: g */
    public static <K, V> Map<K, V> m13984g(Iterable<? extends Pair<? extends K, ? extends V>> iterable) {
        Map<K, V> m13981d;
        int m14149a;
        C2706h.m14205f(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            return m13982e(m13985h(iterable, new LinkedHashMap()));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            m13981d = m13981d();
            return m13981d;
        }
        if (size == 1) {
            return C2675z.m14150b(iterable instanceof List ? (Pair<? extends K, ? extends V>) ((List) iterable).get(0) : iterable.iterator().next());
        }
        m14149a = C2675z.m14149a(collection.size());
        return m13985h(iterable, new LinkedHashMap(m14149a));
    }

    /* renamed from: h */
    public static final <K, V, M extends Map<? super K, ? super V>> M m13985h(Iterable<? extends Pair<? extends K, ? extends V>> iterable, M destination) {
        C2706h.m14205f(iterable, "<this>");
        C2706h.m14205f(destination, "destination");
        m13983f(destination, iterable);
        return destination;
    }

    /* renamed from: i */
    public static <K, V> Map<K, V> m13986i(Map<? extends K, ? extends V> map) {
        Map<K, V> m13981d;
        Map<K, V> m13987j;
        C2706h.m14205f(map, "<this>");
        int size = map.size();
        if (size == 0) {
            m13981d = m13981d();
            return m13981d;
        }
        if (size == 1) {
            return C2675z.m14151c(map);
        }
        m13987j = m13987j(map);
        return m13987j;
    }

    /* renamed from: j */
    public static <K, V> Map<K, V> m13987j(Map<? extends K, ? extends V> map) {
        C2706h.m14205f(map, "<this>");
        return new LinkedHashMap(map);
    }
}
