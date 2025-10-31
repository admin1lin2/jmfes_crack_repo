package p048g4;

import java.util.Comparator;
import kotlin.jvm.internal.C2706h;

/* renamed from: g4.f */
/* loaded from: classes.dex */
final class C2482f implements Comparator<Comparable<? super Object>> {

    /* renamed from: a */
    public static final C2482f f11889a = new C2482f();

    private C2482f() {
    }

    @Override // java.util.Comparator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(Comparable<Object> a6, Comparable<Object> b6) {
        C2706h.m14205f(a6, "a");
        C2706h.m14205f(b6, "b");
        return b6.compareTo(a6);
    }

    @Override // java.util.Comparator
    public final Comparator<Comparable<? super Object>> reversed() {
        return C2481e.f11888a;
    }
}
