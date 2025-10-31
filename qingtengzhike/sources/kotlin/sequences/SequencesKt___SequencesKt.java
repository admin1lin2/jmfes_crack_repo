package kotlin.sequences;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.collections.C2661l;
import kotlin.collections.C2662m;
import kotlin.jvm.internal.C2706h;
import kotlin.text.C2742l;
import p097n4.InterfaceC3031l;
import p104o4.InterfaceC3064a;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class SequencesKt___SequencesKt extends C2726m {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* renamed from: kotlin.sequences.SequencesKt___SequencesKt$a */
    public static final class C2713a<T> implements Iterable<T>, InterfaceC3064a {

        /* renamed from: c */
        final /* synthetic */ InterfaceC2720g f12461c;

        public C2713a(InterfaceC2720g interfaceC2720g) {
            this.f12461c = interfaceC2720g;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return this.f12461c.iterator();
        }
    }

    /* renamed from: g */
    public static <T> Iterable<T> m14248g(InterfaceC2720g<? extends T> interfaceC2720g) {
        C2706h.m14205f(interfaceC2720g, "<this>");
        return new C2713a(interfaceC2720g);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: h */
    public static <T> InterfaceC2720g<T> m14249h(InterfaceC2720g<? extends T> interfaceC2720g, int i6) {
        C2706h.m14205f(interfaceC2720g, "<this>");
        if (i6 >= 0) {
            return i6 == 0 ? interfaceC2720g : interfaceC2720g instanceof InterfaceC2716c ? ((InterfaceC2716c) interfaceC2720g).mo14265a(i6) : new C2715b(interfaceC2720g, i6);
        }
        throw new IllegalArgumentException(("Requested element count " + i6 + " is less than zero.").toString());
    }

    /* renamed from: i */
    public static final <T> InterfaceC2720g<T> m14250i(InterfaceC2720g<? extends T> interfaceC2720g, InterfaceC3031l<? super T, Boolean> predicate) {
        C2706h.m14205f(interfaceC2720g, "<this>");
        C2706h.m14205f(predicate, "predicate");
        return new C2718e(interfaceC2720g, false, predicate);
    }

    /* renamed from: j */
    public static <T> InterfaceC2720g<T> m14251j(InterfaceC2720g<? extends T> interfaceC2720g) {
        C2706h.m14205f(interfaceC2720g, "<this>");
        InterfaceC2720g<T> m14250i = m14250i(interfaceC2720g, new InterfaceC3031l<T, Boolean>() { // from class: kotlin.sequences.SequencesKt___SequencesKt$filterNotNull$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // p097n4.InterfaceC3031l
            public final Boolean invoke(T t5) {
                return Boolean.valueOf(t5 == null);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p097n4.InterfaceC3031l
            public /* bridge */ /* synthetic */ Boolean invoke(Object obj) {
                return invoke((SequencesKt___SequencesKt$filterNotNull$1<T>) obj);
            }
        });
        C2706h.m14203d(m14250i, "null cannot be cast to non-null type kotlin.sequences.Sequence<T of kotlin.sequences.SequencesKt___SequencesKt.filterNotNull>");
        return m14250i;
    }

    /* renamed from: k */
    public static <T> T m14252k(InterfaceC2720g<? extends T> interfaceC2720g) {
        C2706h.m14205f(interfaceC2720g, "<this>");
        Iterator<? extends T> it = interfaceC2720g.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    /* renamed from: l */
    public static final <T, A extends Appendable> A m14253l(InterfaceC2720g<? extends T> interfaceC2720g, A buffer, CharSequence separator, CharSequence prefix, CharSequence postfix, int i6, CharSequence truncated, InterfaceC3031l<? super T, ? extends CharSequence> interfaceC3031l) {
        C2706h.m14205f(interfaceC2720g, "<this>");
        C2706h.m14205f(buffer, "buffer");
        C2706h.m14205f(separator, "separator");
        C2706h.m14205f(prefix, "prefix");
        C2706h.m14205f(postfix, "postfix");
        C2706h.m14205f(truncated, "truncated");
        buffer.append(prefix);
        int i7 = 0;
        for (T t5 : interfaceC2720g) {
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

    /* renamed from: m */
    public static final <T> String m14254m(InterfaceC2720g<? extends T> interfaceC2720g, CharSequence separator, CharSequence prefix, CharSequence postfix, int i6, CharSequence truncated, InterfaceC3031l<? super T, ? extends CharSequence> interfaceC3031l) {
        C2706h.m14205f(interfaceC2720g, "<this>");
        C2706h.m14205f(separator, "separator");
        C2706h.m14205f(prefix, "prefix");
        C2706h.m14205f(postfix, "postfix");
        C2706h.m14205f(truncated, "truncated");
        String sb = ((StringBuilder) m14253l(interfaceC2720g, new StringBuilder(), separator, prefix, postfix, i6, truncated, interfaceC3031l)).toString();
        C2706h.m14204e(sb, "joinTo(StringBuilder(), …ed, transform).toString()");
        return sb;
    }

    /* renamed from: n */
    public static /* synthetic */ String m14255n(InterfaceC2720g interfaceC2720g, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i6, CharSequence charSequence4, InterfaceC3031l interfaceC3031l, int i7, Object obj) {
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
        return m14254m(interfaceC2720g, charSequence, charSequence5, charSequence6, i8, charSequence7, interfaceC3031l);
    }

    /* renamed from: o */
    public static <T> T m14256o(InterfaceC2720g<? extends T> interfaceC2720g) {
        T next;
        C2706h.m14205f(interfaceC2720g, "<this>");
        Iterator<? extends T> it = interfaceC2720g.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Sequence is empty.");
        }
        do {
            next = it.next();
        } while (it.hasNext());
        return next;
    }

    /* renamed from: p */
    public static <T, R> InterfaceC2720g<R> m14257p(InterfaceC2720g<? extends T> interfaceC2720g, InterfaceC3031l<? super T, ? extends R> transform) {
        C2706h.m14205f(interfaceC2720g, "<this>");
        C2706h.m14205f(transform, "transform");
        return new C2728o(interfaceC2720g, transform);
    }

    /* renamed from: q */
    public static <T, R> InterfaceC2720g<R> m14258q(InterfaceC2720g<? extends T> interfaceC2720g, InterfaceC3031l<? super T, ? extends R> transform) {
        C2706h.m14205f(interfaceC2720g, "<this>");
        C2706h.m14205f(transform, "transform");
        return m14251j(new C2728o(interfaceC2720g, transform));
    }

    /* renamed from: r */
    public static <T> InterfaceC2720g<T> m14259r(InterfaceC2720g<? extends T> interfaceC2720g, InterfaceC3031l<? super T, Boolean> predicate) {
        C2706h.m14205f(interfaceC2720g, "<this>");
        C2706h.m14205f(predicate, "predicate");
        return new C2727n(interfaceC2720g, predicate);
    }

    /* renamed from: s */
    public static final <T, C extends Collection<? super T>> C m14260s(InterfaceC2720g<? extends T> interfaceC2720g, C destination) {
        C2706h.m14205f(interfaceC2720g, "<this>");
        C2706h.m14205f(destination, "destination");
        Iterator<? extends T> it = interfaceC2720g.iterator();
        while (it.hasNext()) {
            destination.add(it.next());
        }
        return destination;
    }

    /* renamed from: t */
    public static <T> List<T> m14261t(InterfaceC2720g<? extends T> interfaceC2720g) {
        C2706h.m14205f(interfaceC2720g, "<this>");
        Iterator<? extends T> it = interfaceC2720g.iterator();
        if (!it.hasNext()) {
            return C2662m.m14091f();
        }
        T next = it.next();
        if (!it.hasNext()) {
            return C2661l.m14087b(next);
        }
        ArrayList arrayList = new ArrayList();
        while (true) {
            arrayList.add(next);
            if (!it.hasNext()) {
                return arrayList;
            }
            next = it.next();
        }
    }

    /* renamed from: u */
    public static <T> List<T> m14262u(InterfaceC2720g<? extends T> interfaceC2720g) {
        C2706h.m14205f(interfaceC2720g, "<this>");
        return (List) m14260s(interfaceC2720g, new ArrayList());
    }
}
