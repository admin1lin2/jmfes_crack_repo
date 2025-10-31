package p048g4;

import java.util.Comparator;
import kotlin.jvm.internal.C2706h;

/* renamed from: g4.e */
/* loaded from: classes.dex */
final class C2481e implements Comparator<Comparable<? super Object>> {

    /* renamed from: a */
    public static final C2481e f11888a = new C2481e();

    private C2481e() {
    }

    @Override // java.util.Comparator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(Comparable<Object> a6, Comparable<Object> b6) {
        C2706h.m14205f(a6, "a");
        C2706h.m14205f(b6, "b");
        return a6.compareTo(b6);
    }

    @Override // java.util.Comparator
    public final Comparator<Comparable<? super Object>> reversed() {
        return C2482f.f11889a;
    }
}
