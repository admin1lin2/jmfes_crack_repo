package kotlin.collections;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.C2706h;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: kotlin.collections.l */
/* loaded from: classes.dex */
public class C2661l {
    /* renamed from: a */
    public static final <T> Object[] m14086a(T[] tArr, boolean z5) {
        C2706h.m14205f(tArr, "<this>");
        if (z5 && C2706h.m14200a(tArr.getClass(), Object[].class)) {
            return tArr;
        }
        Object[] copyOf = Arrays.copyOf(tArr, tArr.length, Object[].class);
        C2706h.m14204e(copyOf, "copyOf(this, this.size, Array<Any?>::class.java)");
        return copyOf;
    }

    /* renamed from: b */
    public static <T> List<T> m14087b(T t5) {
        List<T> singletonList = Collections.singletonList(t5);
        C2706h.m14204e(singletonList, "singletonList(element)");
        return singletonList;
    }
}
