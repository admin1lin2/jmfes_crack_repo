package kotlin.jvm.internal;

import p130s4.InterfaceC3326b;
import p130s4.InterfaceC3329e;

/* loaded from: classes.dex */
public class FunctionReference extends CallableReference implements InterfaceC2705g, InterfaceC3329e {
    private final int arity;
    private final int flags;

    public FunctionReference(int i6) {
        this(i6, CallableReference.NO_RECEIVER, null, null, null, 0);
    }

    public FunctionReference(int i6, Object obj) {
        this(i6, obj, null, null, null, 0);
    }

    public FunctionReference(int i6, Object obj, Class cls, String str, String str2, int i7) {
        super(obj, cls, str, str2, (i7 & 1) == 1);
        this.arity = i6;
        this.flags = i7 >> 1;
    }

    @Override // kotlin.jvm.internal.CallableReference
    protected InterfaceC3326b computeReflected() {
        return C2708j.m14218a(this);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof FunctionReference) {
            FunctionReference functionReference = (FunctionReference) obj;
            return getName().equals(functionReference.getName()) && getSignature().equals(functionReference.getSignature()) && this.flags == functionReference.flags && this.arity == functionReference.arity && C2706h.m14200a(getBoundReceiver(), functionReference.getBoundReceiver()) && C2706h.m14200a(getOwner(), functionReference.getOwner());
        }
        if (obj instanceof InterfaceC3329e) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.InterfaceC2705g
    public int getArity() {
        return this.arity;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.jvm.internal.CallableReference
    public InterfaceC3329e getReflected() {
        return (InterfaceC3329e) super.getReflected();
    }

    public int hashCode() {
        return (((getOwner() == null ? 0 : getOwner().hashCode() * 31) + getName().hashCode()) * 31) + getSignature().hashCode();
    }

    @Override // p130s4.InterfaceC3329e
    public boolean isExternal() {
        return getReflected().isExternal();
    }

    @Override // p130s4.InterfaceC3329e
    public boolean isInfix() {
        return getReflected().isInfix();
    }

    @Override // p130s4.InterfaceC3329e
    public boolean isInline() {
        return getReflected().isInline();
    }

    @Override // p130s4.InterfaceC3329e
    public boolean isOperator() {
        return getReflected().isOperator();
    }

    @Override // kotlin.jvm.internal.CallableReference, p130s4.InterfaceC3326b
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public String toString() {
        InterfaceC3326b compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        if ("<init>".equals(getName())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getName() + " (Kotlin reflection is not available)";
    }
}
