package kotlin.collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.C2706h;
import p124r4.C3308f;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: kotlin.collections.i */
/* loaded from: classes.dex */
public class C2658i extends C2657h {
    /* renamed from: l */
    public static final <T> boolean m14035l(T[] tArr, T t5) {
        C2706h.m14205f(tArr, "<this>");
        return m14041r(tArr, t5) >= 0;
    }

    /* renamed from: m */
    public static <T> List<T> m14036m(T[] tArr, int i6) {
        int m16643b;
        C2706h.m14205f(tArr, "<this>");
        if (i6 >= 0) {
            m16643b = C3308f.m16643b(tArr.length - i6, 0);
            return m14044u(tArr, m16643b);
        }
        throw new IllegalArgumentException(("Requested element count " + i6 + " is less than zero.").toString());
    }

    /* renamed from: n */
    public static <T> List<T> m14037n(T[] tArr) {
        C2706h.m14205f(tArr, "<this>");
        return (List) m14038o(tArr, new ArrayList());
    }

    /* renamed from: o */
    public static final <C extends Collection<? super T>, T> C m14038o(T[] tArr, C destination) {
        C2706h.m14205f(tArr, "<this>");
        C2706h.m14205f(destination, "destination");
        for (T t5 : tArr) {
            if (t5 != null) {
                destination.add(t5);
            }
        }
        return destination;
    }

    /* renamed from: p */
    public static <T> int m14039p(T[] tArr) {
        C2706h.m14205f(tArr, "<this>");
        return tArr.length - 1;
    }

    /* renamed from: q */
    public static <T> T m14040q(T[] tArr, int i6) {
        int m14039p;
        C2706h.m14205f(tArr, "<this>");
        if (i6 >= 0) {
            m14039p = m14039p(tArr);
            if (i6 <= m14039p) {
                return tArr[i6];
            }
        }
        return null;
    }

    /* renamed from: r */
    public static final <T> int m14041r(T[] tArr, T t5) {
        C2706h.m14205f(tArr, "<this>");
        int i6 = 0;
        if (t5 == null) {
            int length = tArr.length;
            while (i6 < length) {
                if (tArr[i6] == null) {
                    return i6;
                }
                i6++;
            }
            return -1;
        }
        int length2 = tArr.length;
        while (i6 < length2) {
            if (C2706h.m14200a(t5, tArr[i6])) {
                return i6;
            }
            i6++;
        }
        return -1;
    }

    /* renamed from: s */
    public static char m14042s(char[] cArr) {
        C2706h.m14205f(cArr, "<this>");
        int length = cArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return cArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }

    /* renamed from: t */
    public static <T> T m14043t(T[] tArr) {
        C2706h.m14205f(tArr, "<this>");
        if (tArr.length == 1) {
            return tArr[0];
        }
        return null;
    }

    /* renamed from: u */
    public static final <T> List<T> m14044u(T[] tArr, int i6) {
        List<T> m14045v;
        C2706h.m14205f(tArr, "<this>");
        if (!(i6 >= 0)) {
            throw new IllegalArgumentException(("Requested element count " + i6 + " is less than zero.").toString());
        }
        if (i6 == 0) {
            return C2662m.m14091f();
        }
        int length = tArr.length;
        if (i6 >= length) {
            m14045v = m14045v(tArr);
            return m14045v;
        }
        if (i6 == 1) {
            return C2661l.m14087b(tArr[length - 1]);
        }
        ArrayList arrayList = new ArrayList(i6);
        for (int i7 = length - i6; i7 < length; i7++) {
            arrayList.add(tArr[i7]);
        }
        return arrayList;
    }

    /* renamed from: v */
    public static <T> List<T> m14045v(T[] tArr) {
        List<T> m14046w;
        C2706h.m14205f(tArr, "<this>");
        int length = tArr.length;
        if (length == 0) {
            return C2662m.m14091f();
        }
        if (length == 1) {
            return C2661l.m14087b(tArr[0]);
        }
        m14046w = m14046w(tArr);
        return m14046w;
    }

    /* renamed from: w */
    public static <T> List<T> m14046w(T[] tArr) {
        C2706h.m14205f(tArr, "<this>");
        return new ArrayList(C2662m.m14088c(tArr));
    }
}
