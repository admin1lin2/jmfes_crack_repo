package kotlin.collections;

import java.util.AbstractList;
import java.util.List;
import p104o4.InterfaceC3066c;

/* renamed from: kotlin.collections.b */
/* loaded from: classes.dex */
public abstract class AbstractC2645b<E> extends AbstractList<E> implements List<E>, InterfaceC3066c {
    protected AbstractC2645b() {
    }

    /* renamed from: a */
    public abstract int mo13988a();

    /* renamed from: b */
    public abstract E mo13989b(int i6);

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ E remove(int i6) {
        return mo13989b(i6);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return mo13988a();
    }
}
