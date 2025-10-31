package kotlin.jvm.internal;

import p130s4.InterfaceC3327c;
import p130s4.InterfaceC3328d;

/* loaded from: classes.dex */
public class FunctionReferenceImpl extends FunctionReference {
    public FunctionReferenceImpl(int i6, Class cls, String str, String str2, int i7) {
        super(i6, CallableReference.NO_RECEIVER, cls, str, str2, i7);
    }

    public FunctionReferenceImpl(int i6, Object obj, Class cls, String str, String str2, int i7) {
        super(i6, obj, cls, str, str2, i7);
    }

    public FunctionReferenceImpl(int i6, InterfaceC3328d interfaceC3328d, String str, String str2) {
        super(i6, CallableReference.NO_RECEIVER, ((InterfaceC2701c) interfaceC3328d).mo14194b(), str, str2, !(interfaceC3328d instanceof InterfaceC3327c) ? 1 : 0);
    }
}
