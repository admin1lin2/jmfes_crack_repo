package kotlin.collections;

import java.util.Collection;
import kotlin.jvm.internal.C2706h;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: kotlin.collections.n */
/* loaded from: classes.dex */
public class C2663n extends C2662m {
    /* renamed from: p */
    public static <T> int m14101p(Iterable<? extends T> iterable, int i6) {
        C2706h.m14205f(iterable, "<this>");
        return iterable instanceof Collection ? ((Collection) iterable).size() : i6;
    }
}
