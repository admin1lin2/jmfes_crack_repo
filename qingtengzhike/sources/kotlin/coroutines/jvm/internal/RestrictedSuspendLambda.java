package kotlin.coroutines.jvm.internal;

import kotlin.coroutines.InterfaceC2681c;
import kotlin.jvm.internal.C2706h;
import kotlin.jvm.internal.C2708j;
import kotlin.jvm.internal.InterfaceC2705g;

/* loaded from: classes.dex */
public abstract class RestrictedSuspendLambda extends RestrictedContinuationImpl implements InterfaceC2705g<Object> {
    private final int arity;

    public RestrictedSuspendLambda(int i6) {
        this(i6, null);
    }

    public RestrictedSuspendLambda(int i6, InterfaceC2681c<Object> interfaceC2681c) {
        super(interfaceC2681c);
        this.arity = i6;
    }

    @Override // kotlin.jvm.internal.InterfaceC2705g
    public int getArity() {
        return this.arity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        String m14222e = C2708j.m14222e(this);
        C2706h.m14204e(m14222e, "renderLambdaToString(this)");
        return m14222e;
    }
}
