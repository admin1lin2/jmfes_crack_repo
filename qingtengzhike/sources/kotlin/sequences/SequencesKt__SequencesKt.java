package kotlin.sequences;

import java.util.Iterator;
import kotlin.jvm.internal.C2706h;
import p097n4.InterfaceC3020a;
import p097n4.InterfaceC3031l;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class SequencesKt__SequencesKt extends C2725l {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* renamed from: kotlin.sequences.SequencesKt__SequencesKt$a */
    public static final class C2712a<T> implements InterfaceC2720g<T> {

        /* renamed from: a */
        final /* synthetic */ Iterator f12460a;

        public C2712a(Iterator it) {
            this.f12460a = it;
        }

        @Override // kotlin.sequences.InterfaceC2720g
        public Iterator<T> iterator() {
            return this.f12460a;
        }
    }

    /* renamed from: c */
    public static <T> InterfaceC2720g<T> m14244c(Iterator<? extends T> it) {
        C2706h.m14205f(it, "<this>");
        return m14245d(new C2712a(it));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d */
    public static final <T> InterfaceC2720g<T> m14245d(InterfaceC2720g<? extends T> interfaceC2720g) {
        C2706h.m14205f(interfaceC2720g, "<this>");
        return interfaceC2720g instanceof C2714a ? interfaceC2720g : new C2714a(interfaceC2720g);
    }

    /* renamed from: e */
    public static <T> InterfaceC2720g<T> m14246e(final T t5, InterfaceC3031l<? super T, ? extends T> nextFunction) {
        C2706h.m14205f(nextFunction, "nextFunction");
        return t5 == null ? C2717d.f12467a : new C2719f(new InterfaceC3020a<T>() { // from class: kotlin.sequences.SequencesKt__SequencesKt$generateSequence$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p097n4.InterfaceC3020a
            public final T invoke() {
                return t5;
            }
        }, nextFunction);
    }

    /* renamed from: f */
    public static <T> InterfaceC2720g<T> m14247f(InterfaceC3020a<? extends T> seedFunction, InterfaceC3031l<? super T, ? extends T> nextFunction) {
        C2706h.m14205f(seedFunction, "seedFunction");
        C2706h.m14205f(nextFunction, "nextFunction");
        return new C2719f(seedFunction, nextFunction);
    }
}
