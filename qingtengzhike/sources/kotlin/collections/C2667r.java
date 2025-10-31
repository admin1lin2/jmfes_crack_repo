package kotlin.collections;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C2706h;
import p097n4.InterfaceC3031l;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: kotlin.collections.r */
/* loaded from: classes.dex */
public class C2667r extends C2666q {
    /* renamed from: r */
    public static <T> boolean m14103r(Collection<? super T> collection, Iterable<? extends T> elements) {
        C2706h.m14205f(collection, "<this>");
        C2706h.m14205f(elements, "elements");
        if (elements instanceof Collection) {
            return collection.addAll((Collection) elements);
        }
        Iterator<? extends T> it = elements.iterator();
        boolean z5 = false;
        while (it.hasNext()) {
            if (collection.add(it.next())) {
                z5 = true;
            }
        }
        return z5;
    }

    /* renamed from: s */
    public static <T> boolean m14104s(Collection<? super T> collection, T[] elements) {
        List m14026c;
        C2706h.m14205f(collection, "<this>");
        C2706h.m14205f(elements, "elements");
        m14026c = C2657h.m14026c(elements);
        return collection.addAll(m14026c);
    }

    /* renamed from: t */
    public static final <T> Collection<T> m14105t(Iterable<? extends T> iterable) {
        C2706h.m14205f(iterable, "<this>");
        return iterable instanceof Collection ? (Collection) iterable : C2670u.m14134X(iterable);
    }

    /* renamed from: u */
    private static final <T> boolean m14106u(Iterable<? extends T> iterable, InterfaceC3031l<? super T, Boolean> interfaceC3031l, boolean z5) {
        Iterator<? extends T> it = iterable.iterator();
        boolean z6 = false;
        while (it.hasNext()) {
            if (interfaceC3031l.invoke(it.next()).booleanValue() == z5) {
                it.remove();
                z6 = true;
            }
        }
        return z6;
    }

    /* renamed from: v */
    public static <T> boolean m14107v(Iterable<? extends T> iterable, InterfaceC3031l<? super T, Boolean> predicate) {
        C2706h.m14205f(iterable, "<this>");
        C2706h.m14205f(predicate, "predicate");
        return m14106u(iterable, predicate, true);
    }

    /* renamed from: w */
    public static <T> boolean m14108w(Iterable<? extends T> iterable, InterfaceC3031l<? super T, Boolean> predicate) {
        C2706h.m14205f(iterable, "<this>");
        C2706h.m14205f(predicate, "predicate");
        return m14106u(iterable, predicate, false);
    }

    /* renamed from: x */
    public static final <T> boolean m14109x(Collection<? super T> collection, Iterable<? extends T> elements) {
        C2706h.m14205f(collection, "<this>");
        C2706h.m14205f(elements, "elements");
        return collection.retainAll(m14105t(elements));
    }
}
