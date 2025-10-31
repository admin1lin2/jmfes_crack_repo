package kotlin.coroutines;

import java.io.Serializable;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;
import kotlin.jvm.internal.Ref$IntRef;
import p041f4.C2449h;
import p097n4.InterfaceC3035p;

/* loaded from: classes.dex */
public final class CombinedContext implements CoroutineContext, Serializable {
    private final CoroutineContext.InterfaceC2677a element;
    private final CoroutineContext left;

    private static final class Serialized implements Serializable {
        public static final C2676a Companion = new C2676a(null);
        private static final long serialVersionUID = 0;
        private final CoroutineContext[] elements;

        /* renamed from: kotlin.coroutines.CombinedContext$Serialized$a */
        public static final class C2676a {
            private C2676a() {
            }

            public /* synthetic */ C2676a(C2704f c2704f) {
                this();
            }
        }

        public Serialized(CoroutineContext[] elements) {
            C2706h.m14205f(elements, "elements");
            this.elements = elements;
        }

        private final Object readResolve() {
            CoroutineContext[] coroutineContextArr = this.elements;
            CoroutineContext coroutineContext = EmptyCoroutineContext.INSTANCE;
            for (CoroutineContext coroutineContext2 : coroutineContextArr) {
                coroutineContext = coroutineContext.plus(coroutineContext2);
            }
            return coroutineContext;
        }

        public final CoroutineContext[] getElements() {
            return this.elements;
        }
    }

    public CombinedContext(CoroutineContext left, CoroutineContext.InterfaceC2677a element) {
        C2706h.m14205f(left, "left");
        C2706h.m14205f(element, "element");
        this.left = left;
        this.element = element;
    }

    /* renamed from: a */
    private final boolean m14152a(CoroutineContext.InterfaceC2677a interfaceC2677a) {
        return C2706h.m14200a(get(interfaceC2677a.getKey()), interfaceC2677a);
    }

    /* renamed from: b */
    private final boolean m14153b(CombinedContext combinedContext) {
        while (m14152a(combinedContext.element)) {
            CoroutineContext coroutineContext = combinedContext.left;
            if (!(coroutineContext instanceof CombinedContext)) {
                C2706h.m14203d(coroutineContext, "null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element");
                return m14152a((CoroutineContext.InterfaceC2677a) coroutineContext);
            }
            combinedContext = (CombinedContext) coroutineContext;
        }
        return false;
    }

    /* renamed from: d */
    private final int m14154d() {
        int i6 = 2;
        CombinedContext combinedContext = this;
        while (true) {
            CoroutineContext coroutineContext = combinedContext.left;
            combinedContext = coroutineContext instanceof CombinedContext ? (CombinedContext) coroutineContext : null;
            if (combinedContext == null) {
                return i6;
            }
            i6++;
        }
    }

    private final Object writeReplace() {
        int m14154d = m14154d();
        final CoroutineContext[] coroutineContextArr = new CoroutineContext[m14154d];
        final Ref$IntRef ref$IntRef = new Ref$IntRef();
        fold(C2449h.f11828a, new InterfaceC3035p<C2449h, CoroutineContext.InterfaceC2677a, C2449h>() { // from class: kotlin.coroutines.CombinedContext$writeReplace$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // p097n4.InterfaceC3035p
            public /* bridge */ /* synthetic */ C2449h invoke(C2449h c2449h, CoroutineContext.InterfaceC2677a interfaceC2677a) {
                invoke2(c2449h, interfaceC2677a);
                return C2449h.f11828a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(C2449h c2449h, CoroutineContext.InterfaceC2677a element) {
                C2706h.m14205f(c2449h, "<anonymous parameter 0>");
                C2706h.m14205f(element, "element");
                CoroutineContext[] coroutineContextArr2 = coroutineContextArr;
                Ref$IntRef ref$IntRef2 = ref$IntRef;
                int i6 = ref$IntRef2.element;
                ref$IntRef2.element = i6 + 1;
                coroutineContextArr2[i6] = element;
            }
        });
        if (ref$IntRef.element == m14154d) {
            return new Serialized(coroutineContextArr);
        }
        throw new IllegalStateException("Check failed.".toString());
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CombinedContext) {
                CombinedContext combinedContext = (CombinedContext) obj;
                if (combinedContext.m14154d() != m14154d() || !combinedContext.m14153b(this)) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // kotlin.coroutines.CoroutineContext
    public <R> R fold(R r5, InterfaceC3035p<? super R, ? super CoroutineContext.InterfaceC2677a, ? extends R> operation) {
        C2706h.m14205f(operation, "operation");
        return operation.invoke((Object) this.left.fold(r5, operation), this.element);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public <E extends CoroutineContext.InterfaceC2677a> E get(CoroutineContext.InterfaceC2678b<E> key) {
        C2706h.m14205f(key, "key");
        CombinedContext combinedContext = this;
        while (true) {
            E e6 = (E) combinedContext.element.get(key);
            if (e6 != null) {
                return e6;
            }
            CoroutineContext coroutineContext = combinedContext.left;
            if (!(coroutineContext instanceof CombinedContext)) {
                return (E) coroutineContext.get(key);
            }
            combinedContext = (CombinedContext) coroutineContext;
        }
    }

    public int hashCode() {
        return this.left.hashCode() + this.element.hashCode();
    }

    @Override // kotlin.coroutines.CoroutineContext
    public CoroutineContext minusKey(CoroutineContext.InterfaceC2678b<?> key) {
        C2706h.m14205f(key, "key");
        if (this.element.get(key) != null) {
            return this.left;
        }
        CoroutineContext minusKey = this.left.minusKey(key);
        return minusKey == this.left ? this : minusKey == EmptyCoroutineContext.INSTANCE ? this.element : new CombinedContext(minusKey, this.element);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public CoroutineContext plus(CoroutineContext coroutineContext) {
        return CoroutineContext.DefaultImpls.m14155a(this, coroutineContext);
    }

    public String toString() {
        return '[' + ((String) fold("", new InterfaceC3035p<String, CoroutineContext.InterfaceC2677a, String>() { // from class: kotlin.coroutines.CombinedContext$toString$1
            @Override // p097n4.InterfaceC3035p
            public final String invoke(String acc, CoroutineContext.InterfaceC2677a element) {
                C2706h.m14205f(acc, "acc");
                C2706h.m14205f(element, "element");
                if (acc.length() == 0) {
                    return element.toString();
                }
                return acc + ", " + element;
            }
        })) + ']';
    }
}
