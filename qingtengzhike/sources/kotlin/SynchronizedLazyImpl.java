package kotlin;

import java.io.Serializable;
import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;
import p041f4.C2448g;
import p041f4.InterfaceC2445d;
import p097n4.InterfaceC3020a;

/* loaded from: classes.dex */
final class SynchronizedLazyImpl<T> implements InterfaceC2445d<T>, Serializable {
    private volatile Object _value;
    private InterfaceC3020a<? extends T> initializer;
    private final Object lock;

    public SynchronizedLazyImpl(InterfaceC3020a<? extends T> initializer, Object obj) {
        C2706h.m14205f(initializer, "initializer");
        this.initializer = initializer;
        this._value = C2448g.f11827a;
        this.lock = obj == null ? this : obj;
    }

    public /* synthetic */ SynchronizedLazyImpl(InterfaceC3020a interfaceC3020a, Object obj, int i6, C2704f c2704f) {
        this(interfaceC3020a, (i6 & 2) != 0 ? null : obj);
    }

    private final Object writeReplace() {
        return new InitializedLazyImpl(getValue());
    }

    @Override // p041f4.InterfaceC2445d
    public T getValue() {
        T t5;
        T t6 = (T) this._value;
        C2448g c2448g = C2448g.f11827a;
        if (t6 != c2448g) {
            return t6;
        }
        synchronized (this.lock) {
            t5 = (T) this._value;
            if (t5 == c2448g) {
                InterfaceC3020a<? extends T> interfaceC3020a = this.initializer;
                C2706h.m14202c(interfaceC3020a);
                t5 = interfaceC3020a.invoke();
                this._value = t5;
                this.initializer = null;
            }
        }
        return t5;
    }

    public boolean isInitialized() {
        return this._value != C2448g.f11827a;
    }

    public String toString() {
        return isInitialized() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
