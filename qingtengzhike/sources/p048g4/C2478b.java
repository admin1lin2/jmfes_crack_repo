package p048g4;

import java.util.Comparator;
import kotlin.jvm.internal.C2706h;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: g4.b */
/* loaded from: classes.dex */
public class C2478b {
    /* renamed from: a */
    public static <T extends Comparable<?>> int m13341a(T t5, T t6) {
        if (t5 == t6) {
            return 0;
        }
        if (t5 == null) {
            return -1;
        }
        if (t6 == null) {
            return 1;
        }
        return t5.compareTo(t6);
    }

    /* renamed from: b */
    public static <T extends Comparable<? super T>> Comparator<T> m13342b() {
        C2481e c2481e = C2481e.f11888a;
        C2706h.m14203d(c2481e, "null cannot be cast to non-null type java.util.Comparator<T of kotlin.comparisons.ComparisonsKt__ComparisonsKt.naturalOrder>{ kotlin.TypeAliasesKt.Comparator<T of kotlin.comparisons.ComparisonsKt__ComparisonsKt.naturalOrder> }");
        return c2481e;
    }
}
