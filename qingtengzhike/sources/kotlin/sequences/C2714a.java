package kotlin.sequences;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.C2706h;

/* renamed from: kotlin.sequences.a */
/* loaded from: classes.dex */
public final class C2714a<T> implements InterfaceC2720g<T> {

    /* renamed from: a */
    private final AtomicReference<InterfaceC2720g<T>> f12462a;

    public C2714a(InterfaceC2720g<? extends T> sequence) {
        C2706h.m14205f(sequence, "sequence");
        this.f12462a = new AtomicReference<>(sequence);
    }

    @Override // kotlin.sequences.InterfaceC2720g
    public Iterator<T> iterator() {
        InterfaceC2720g<T> andSet = this.f12462a.getAndSet(null);
        if (andSet != null) {
            return andSet.iterator();
        }
        throw new IllegalStateException("This sequence can be consumed only once.");
    }
}
