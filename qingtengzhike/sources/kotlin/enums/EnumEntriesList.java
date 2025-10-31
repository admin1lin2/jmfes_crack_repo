package kotlin.enums;

import java.io.Serializable;
import java.lang.Enum;
import kotlin.collections.AbstractC2643a;
import kotlin.collections.C2658i;
import kotlin.jvm.internal.C2706h;
import p055h4.InterfaceC2512a;

/* loaded from: classes.dex */
final class EnumEntriesList<T extends Enum<T>> extends AbstractC2643a<T> implements InterfaceC2512a<T>, Serializable {
    private final T[] entries;

    public EnumEntriesList(T[] entries) {
        C2706h.m14205f(entries, "entries");
        this.entries = entries;
    }

    private final Object writeReplace() {
        return new EnumEntriesSerializationProxy(this.entries);
    }

    public boolean contains(T element) {
        Object m14040q;
        C2706h.m14205f(element, "element");
        m14040q = C2658i.m14040q(this.entries, element.ordinal());
        return ((Enum) m14040q) == element;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof Enum) {
            return contains((EnumEntriesList<T>) obj);
        }
        return false;
    }

    @Override // kotlin.collections.AbstractC2643a, java.util.List
    public T get(int i6) {
        AbstractC2643a.Companion.m13974b(i6, this.entries.length);
        return this.entries[i6];
    }

    @Override // kotlin.collections.AbstractC2643a, kotlin.collections.AbstractCollection
    public int getSize() {
        return this.entries.length;
    }

    public int indexOf(T element) {
        Object m14040q;
        C2706h.m14205f(element, "element");
        int ordinal = element.ordinal();
        m14040q = C2658i.m14040q(this.entries, ordinal);
        if (((Enum) m14040q) == element) {
            return ordinal;
        }
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.collections.AbstractC2643a, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof Enum) {
            return indexOf((EnumEntriesList<T>) obj);
        }
        return -1;
    }

    public int lastIndexOf(T element) {
        C2706h.m14205f(element, "element");
        return indexOf((Object) element);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.collections.AbstractC2643a, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof Enum) {
            return lastIndexOf((EnumEntriesList<T>) obj);
        }
        return -1;
    }
}
