package kotlin.collections;

import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.C2706h;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: kotlin.collections.q */
/* loaded from: classes.dex */
public class C2666q extends C2665p {
    /* renamed from: q */
    public static <T extends Comparable<? super T>> void m14102q(List<T> list) {
        C2706h.m14205f(list, "<this>");
        if (list.size() > 1) {
            Collections.sort(list);
        }
    }
}
