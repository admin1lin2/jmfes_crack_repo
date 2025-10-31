package kotlin.collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.C2706h;
import p048g4.C2478b;
import p124r4.C3305c;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: kotlin.collections.m */
/* loaded from: classes.dex */
public class C2662m extends C2661l {
    /* renamed from: c */
    public static final <T> Collection<T> m14088c(T[] tArr) {
        C2706h.m14205f(tArr, "<this>");
        return new C2647c(tArr, false);
    }

    /* renamed from: d */
    public static final <T extends Comparable<? super T>> int m14089d(List<? extends T> list, T t5, int i6, int i7) {
        int m13341a;
        C2706h.m14205f(list, "<this>");
        m14098m(list.size(), i6, i7);
        int i8 = i7 - 1;
        while (i6 <= i8) {
            int i9 = (i6 + i8) >>> 1;
            m13341a = C2478b.m13341a(list.get(i9), t5);
            if (m13341a < 0) {
                i6 = i9 + 1;
            } else {
                if (m13341a <= 0) {
                    return i9;
                }
                i8 = i9 - 1;
            }
        }
        return -(i6 + 1);
    }

    /* renamed from: e */
    public static /* synthetic */ int m14090e(List list, Comparable comparable, int i6, int i7, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            i6 = 0;
        }
        if ((i8 & 4) != 0) {
            i7 = list.size();
        }
        return m14089d(list, comparable, i6, i7);
    }

    /* renamed from: f */
    public static <T> List<T> m14091f() {
        return EmptyList.INSTANCE;
    }

    /* renamed from: g */
    public static C3305c m14092g(Collection<?> collection) {
        C2706h.m14205f(collection, "<this>");
        return new C3305c(0, collection.size() - 1);
    }

    /* renamed from: h */
    public static <T> int m14093h(List<? extends T> list) {
        C2706h.m14205f(list, "<this>");
        return list.size() - 1;
    }

    /* renamed from: i */
    public static <T> List<T> m14094i(T... elements) {
        List<T> m14026c;
        C2706h.m14205f(elements, "elements");
        if (elements.length <= 0) {
            return m14091f();
        }
        m14026c = C2657h.m14026c(elements);
        return m14026c;
    }

    /* renamed from: j */
    public static <T> List<T> m14095j(T... elements) {
        List<T> m14037n;
        C2706h.m14205f(elements, "elements");
        m14037n = C2658i.m14037n(elements);
        return m14037n;
    }

    /* renamed from: k */
    public static <T> List<T> m14096k(T... elements) {
        C2706h.m14205f(elements, "elements");
        return elements.length == 0 ? new ArrayList() : new ArrayList(new C2647c(elements, true));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: l */
    public static final <T> List<T> m14097l(List<? extends T> list) {
        C2706h.m14205f(list, "<this>");
        int size = list.size();
        return size != 0 ? size != 1 ? list : C2661l.m14087b(list.get(0)) : m14091f();
    }

    /* renamed from: m */
    private static final void m14098m(int i6, int i7, int i8) {
        if (i7 > i8) {
            throw new IllegalArgumentException("fromIndex (" + i7 + ") is greater than toIndex (" + i8 + ").");
        }
        if (i7 < 0) {
            throw new IndexOutOfBoundsException("fromIndex (" + i7 + ") is less than zero.");
        }
        if (i8 <= i6) {
            return;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i8 + ") is greater than size (" + i6 + ").");
    }

    /* renamed from: n */
    public static void m14099n() {
        throw new ArithmeticException("Count overflow has happened.");
    }

    /* renamed from: o */
    public static void m14100o() {
        throw new ArithmeticException("Index overflow has happened.");
    }
}
