package kotlin.collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.internal.C2706h;
import kotlin.sequences.InterfaceC2720g;
import kotlin.text.C2742l;
import p041f4.C2447f;
import p097n4.InterfaceC3031l;
import p124r4.C3308f;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: kotlin.collections.u */
/* loaded from: classes.dex */
public class C2670u extends C2669t {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* renamed from: kotlin.collections.u$a */
    public static final class a<T> implements InterfaceC2720g<T> {

        /* renamed from: a */
        final /* synthetic */ Iterable f12422a;

        public a(Iterable iterable) {
            this.f12422a = iterable;
        }

        @Override // kotlin.sequences.InterfaceC2720g
        public Iterator<T> iterator() {
            return this.f12422a.iterator();
        }
    }

    /* renamed from: A */
    public static <T> boolean m14111A(Iterable<? extends T> iterable, T t5) {
        C2706h.m14205f(iterable, "<this>");
        return iterable instanceof Collection ? ((Collection) iterable).contains(t5) : m14115E(iterable, t5) >= 0;
    }

    /* renamed from: B */
    public static <T> List<T> m14112B(List<? extends T> list, int i6) {
        int m16643b;
        C2706h.m14205f(list, "<this>");
        if (i6 >= 0) {
            m16643b = C3308f.m16643b(list.size() - i6, 0);
            return m14131U(list, m16643b);
        }
        throw new IllegalArgumentException(("Requested element count " + i6 + " is less than zero.").toString());
    }

    /* renamed from: C */
    public static final <T> T m14113C(Iterable<? extends T> iterable) {
        C2706h.m14205f(iterable, "<this>");
        if (iterable instanceof List) {
            return (T) m14114D((List) iterable);
        }
        Iterator<? extends T> it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        throw new NoSuchElementException("Collection is empty.");
    }

    /* renamed from: D */
    public static <T> T m14114D(List<? extends T> list) {
        C2706h.m14205f(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(0);
    }

    /* renamed from: E */
    public static final <T> int m14115E(Iterable<? extends T> iterable, T t5) {
        C2706h.m14205f(iterable, "<this>");
        if (iterable instanceof List) {
            return ((List) iterable).indexOf(t5);
        }
        int i6 = 0;
        for (T t6 : iterable) {
            if (i6 < 0) {
                C2662m.m14100o();
            }
            if (C2706h.m14200a(t5, t6)) {
                return i6;
            }
            i6++;
        }
        return -1;
    }

    /* renamed from: F */
    public static <T> Set<T> m14116F(Iterable<? extends T> iterable, Iterable<? extends T> other) {
        C2706h.m14205f(iterable, "<this>");
        C2706h.m14205f(other, "other");
        Set<T> m14137a0 = m14137a0(iterable);
        C2667r.m14109x(m14137a0, other);
        return m14137a0;
    }

    /* renamed from: G */
    public static final <T, A extends Appendable> A m14117G(Iterable<? extends T> iterable, A buffer, CharSequence separator, CharSequence prefix, CharSequence postfix, int i6, CharSequence truncated, InterfaceC3031l<? super T, ? extends CharSequence> interfaceC3031l) {
        C2706h.m14205f(iterable, "<this>");
        C2706h.m14205f(buffer, "buffer");
        C2706h.m14205f(separator, "separator");
        C2706h.m14205f(prefix, "prefix");
        C2706h.m14205f(postfix, "postfix");
        C2706h.m14205f(truncated, "truncated");
        buffer.append(prefix);
        int i7 = 0;
        for (T t5 : iterable) {
            i7++;
            if (i7 > 1) {
                buffer.append(separator);
            }
            if (i6 >= 0 && i7 > i6) {
                break;
            }
            C2742l.m14424a(buffer, t5, interfaceC3031l);
        }
        if (i6 >= 0 && i7 > i6) {
            buffer.append(truncated);
        }
        buffer.append(postfix);
        return buffer;
    }

    /* renamed from: I */
    public static final <T> String m14119I(Iterable<? extends T> iterable, CharSequence separator, CharSequence prefix, CharSequence postfix, int i6, CharSequence truncated, InterfaceC3031l<? super T, ? extends CharSequence> interfaceC3031l) {
        C2706h.m14205f(iterable, "<this>");
        C2706h.m14205f(separator, "separator");
        C2706h.m14205f(prefix, "prefix");
        C2706h.m14205f(postfix, "postfix");
        C2706h.m14205f(truncated, "truncated");
        String sb = ((StringBuilder) m14117G(iterable, new StringBuilder(), separator, prefix, postfix, i6, truncated, interfaceC3031l)).toString();
        C2706h.m14204e(sb, "joinTo(StringBuilder(), …ed, transform).toString()");
        return sb;
    }

    /* renamed from: J */
    public static /* synthetic */ String m14120J(Iterable iterable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i6, CharSequence charSequence4, InterfaceC3031l interfaceC3031l, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            charSequence = ", ";
        }
        CharSequence charSequence5 = (i7 & 2) != 0 ? "" : charSequence2;
        CharSequence charSequence6 = (i7 & 4) == 0 ? charSequence3 : "";
        int i8 = (i7 & 8) != 0 ? -1 : i6;
        if ((i7 & 16) != 0) {
            charSequence4 = "...";
        }
        CharSequence charSequence7 = charSequence4;
        if ((i7 & 32) != 0) {
            interfaceC3031l = null;
        }
        return m14119I(iterable, charSequence, charSequence5, charSequence6, i8, charSequence7, interfaceC3031l);
    }

    /* renamed from: K */
    public static <T> T m14121K(List<? extends T> list) {
        C2706h.m14205f(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(C2662m.m14093h(list));
    }

    /* renamed from: L */
    public static <T> T m14122L(List<? extends T> list) {
        C2706h.m14205f(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.get(list.size() - 1);
    }

    /* renamed from: M */
    public static <T extends Comparable<? super T>> T m14123M(Iterable<? extends T> iterable) {
        C2706h.m14205f(iterable, "<this>");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        while (it.hasNext()) {
            T next2 = it.next();
            if (next.compareTo(next2) < 0) {
                next = next2;
            }
        }
        return next;
    }

    /* renamed from: N */
    public static <T extends Comparable<? super T>> T m14124N(Iterable<? extends T> iterable) {
        C2706h.m14205f(iterable, "<this>");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        while (it.hasNext()) {
            T next2 = it.next();
            if (next.compareTo(next2) > 0) {
                next = next2;
            }
        }
        return next;
    }

    /* renamed from: O */
    public static <T> List<T> m14125O(Iterable<? extends T> iterable, T t5) {
        C2706h.m14205f(iterable, "<this>");
        ArrayList arrayList = new ArrayList(C2663n.m14101p(iterable, 10));
        boolean z5 = false;
        for (T t6 : iterable) {
            boolean z6 = true;
            if (!z5 && C2706h.m14200a(t6, t5)) {
                z5 = true;
                z6 = false;
            }
            if (z6) {
                arrayList.add(t6);
            }
        }
        return arrayList;
    }

    /* renamed from: P */
    public static <T> List<T> m14126P(Collection<? extends T> collection, Iterable<? extends T> elements) {
        C2706h.m14205f(collection, "<this>");
        C2706h.m14205f(elements, "elements");
        if (!(elements instanceof Collection)) {
            ArrayList arrayList = new ArrayList(collection);
            C2667r.m14103r(arrayList, elements);
            return arrayList;
        }
        Collection collection2 = (Collection) elements;
        ArrayList arrayList2 = new ArrayList(collection.size() + collection2.size());
        arrayList2.addAll(collection);
        arrayList2.addAll(collection2);
        return arrayList2;
    }

    /* renamed from: Q */
    public static <T> List<T> m14127Q(Collection<? extends T> collection, T t5) {
        C2706h.m14205f(collection, "<this>");
        ArrayList arrayList = new ArrayList(collection.size() + 1);
        arrayList.addAll(collection);
        arrayList.add(t5);
        return arrayList;
    }

    /* renamed from: R */
    public static <T> List<T> m14128R(Iterable<? extends T> iterable) {
        C2706h.m14205f(iterable, "<this>");
        if ((iterable instanceof Collection) && ((Collection) iterable).size() <= 1) {
            return m14134X(iterable);
        }
        List<T> m14135Y = m14135Y(iterable);
        C2669t.m14110y(m14135Y);
        return m14135Y;
    }

    /* renamed from: S */
    public static <T> T m14129S(Iterable<? extends T> iterable) {
        C2706h.m14205f(iterable, "<this>");
        if (iterable instanceof List) {
            return (T) m14130T((List) iterable);
        }
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Collection is empty.");
        }
        T next = it.next();
        if (it.hasNext()) {
            throw new IllegalArgumentException("Collection has more than one element.");
        }
        return next;
    }

    /* renamed from: T */
    public static final <T> T m14130T(List<? extends T> list) {
        C2706h.m14205f(list, "<this>");
        int size = list.size();
        if (size == 0) {
            throw new NoSuchElementException("List is empty.");
        }
        if (size == 1) {
            return list.get(0);
        }
        throw new IllegalArgumentException("List has more than one element.");
    }

    /* renamed from: U */
    public static <T> List<T> m14131U(Iterable<? extends T> iterable, int i6) {
        C2706h.m14205f(iterable, "<this>");
        int i7 = 0;
        if (!(i6 >= 0)) {
            throw new IllegalArgumentException(("Requested element count " + i6 + " is less than zero.").toString());
        }
        if (i6 == 0) {
            return C2662m.m14091f();
        }
        if (iterable instanceof Collection) {
            if (i6 >= ((Collection) iterable).size()) {
                return m14134X(iterable);
            }
            if (i6 == 1) {
                return C2661l.m14087b(m14113C(iterable));
            }
        }
        ArrayList arrayList = new ArrayList(i6);
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
            i7++;
            if (i7 == i6) {
                break;
            }
        }
        return C2662m.m14097l(arrayList);
    }

    /* renamed from: V */
    public static final <T, C extends Collection<? super T>> C m14132V(Iterable<? extends T> iterable, C destination) {
        C2706h.m14205f(iterable, "<this>");
        C2706h.m14205f(destination, "destination");
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            destination.add(it.next());
        }
        return destination;
    }

    /* renamed from: W */
    public static int[] m14133W(Collection<Integer> collection) {
        C2706h.m14205f(collection, "<this>");
        int[] iArr = new int[collection.size()];
        Iterator<Integer> it = collection.iterator();
        int i6 = 0;
        while (it.hasNext()) {
            iArr[i6] = it.next().intValue();
            i6++;
        }
        return iArr;
    }

    /* renamed from: X */
    public static <T> List<T> m14134X(Iterable<? extends T> iterable) {
        C2706h.m14205f(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            return C2662m.m14097l(m14135Y(iterable));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return C2662m.m14091f();
        }
        if (size != 1) {
            return m14136Z(collection);
        }
        return C2661l.m14087b(iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next());
    }

    /* renamed from: Y */
    public static final <T> List<T> m14135Y(Iterable<? extends T> iterable) {
        C2706h.m14205f(iterable, "<this>");
        return iterable instanceof Collection ? m14136Z((Collection) iterable) : (List) m14132V(iterable, new ArrayList());
    }

    /* renamed from: Z */
    public static <T> List<T> m14136Z(Collection<? extends T> collection) {
        C2706h.m14205f(collection, "<this>");
        return new ArrayList(collection);
    }

    /* renamed from: a0 */
    public static final <T> Set<T> m14137a0(Iterable<? extends T> iterable) {
        C2706h.m14205f(iterable, "<this>");
        return iterable instanceof Collection ? new LinkedHashSet((Collection) iterable) : (Set) m14132V(iterable, new LinkedHashSet());
    }

    /* renamed from: b0 */
    public static <T> Set<T> m14138b0(Iterable<? extends T> iterable) {
        Set<T> m14023b;
        int m14149a;
        C2706h.m14205f(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            return C2654f0.m14024c((Set) m14132V(iterable, new LinkedHashSet()));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            m14023b = C2654f0.m14023b();
            return m14023b;
        }
        if (size == 1) {
            return C2652e0.m14020a(iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next());
        }
        m14149a = C2675z.m14149a(collection.size());
        return (Set) m14132V(iterable, new LinkedHashSet(m14149a));
    }

    /* renamed from: c0 */
    public static <T, R> List<Pair<T, R>> m14139c0(Iterable<? extends T> iterable, Iterable<? extends R> other) {
        C2706h.m14205f(iterable, "<this>");
        C2706h.m14205f(other, "other");
        Iterator<? extends T> it = iterable.iterator();
        Iterator<? extends R> it2 = other.iterator();
        ArrayList arrayList = new ArrayList(Math.min(C2663n.m14101p(iterable, 10), C2663n.m14101p(other, 10)));
        while (it.hasNext() && it2.hasNext()) {
            arrayList.add(C2447f.m13276a(it.next(), it2.next()));
        }
        return arrayList;
    }

    /* renamed from: z */
    public static <T> InterfaceC2720g<T> m14140z(Iterable<? extends T> iterable) {
        C2706h.m14205f(iterable, "<this>");
        return new a(iterable);
    }
}
