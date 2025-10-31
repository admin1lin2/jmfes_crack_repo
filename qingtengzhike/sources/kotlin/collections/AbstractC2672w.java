package kotlin.collections;

import java.util.Iterator;
import p104o4.InterfaceC3064a;

/* renamed from: kotlin.collections.w */
/* loaded from: classes.dex */
public abstract class AbstractC2672w implements Iterator<Integer>, InterfaceC3064a {
    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ Integer next() {
        return Integer.valueOf(nextInt());
    }

    public abstract int nextInt();

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
