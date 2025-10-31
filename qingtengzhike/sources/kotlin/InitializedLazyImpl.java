package kotlin;

import java.io.Serializable;
import p041f4.InterfaceC2445d;

/* loaded from: classes.dex */
public final class InitializedLazyImpl<T> implements InterfaceC2445d<T>, Serializable {
    private final T value;

    public InitializedLazyImpl(T t5) {
        this.value = t5;
    }

    @Override // p041f4.InterfaceC2445d
    public T getValue() {
        return this.value;
    }

    public boolean isInitialized() {
        return true;
    }

    public String toString() {
        return String.valueOf(getValue());
    }
}
