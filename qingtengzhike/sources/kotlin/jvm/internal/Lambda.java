package kotlin.jvm.internal;

import java.io.Serializable;

/* loaded from: classes.dex */
public abstract class Lambda<R> implements InterfaceC2705g<R>, Serializable {
    private final int arity;

    public Lambda(int i6) {
        this.arity = i6;
    }

    @Override // kotlin.jvm.internal.InterfaceC2705g
    public int getArity() {
        return this.arity;
    }

    public String toString() {
        String m14223f = C2708j.m14223f(this);
        C2706h.m14204e(m14223f, "renderLambdaToString(this)");
        return m14223f;
    }
}
