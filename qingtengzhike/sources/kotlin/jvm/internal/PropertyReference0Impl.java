package kotlin.jvm.internal;

import p130s4.InterfaceC3327c;
import p130s4.InterfaceC3328d;

/* loaded from: classes.dex */
public class PropertyReference0Impl extends PropertyReference0 {
    public PropertyReference0Impl(Class cls, String str, String str2, int i6) {
        super(CallableReference.NO_RECEIVER, cls, str, str2, i6);
    }

    public PropertyReference0Impl(Object obj, Class cls, String str, String str2, int i6) {
        super(obj, cls, str, str2, i6);
    }

    public PropertyReference0Impl(InterfaceC3328d interfaceC3328d, String str, String str2) {
        super(CallableReference.NO_RECEIVER, ((InterfaceC2701c) interfaceC3328d).mo14194b(), str, str2, !(interfaceC3328d instanceof InterfaceC3327c) ? 1 : 0);
    }

    @Override // kotlin.jvm.internal.PropertyReference0
    public Object get() {
        getGetter();
        throw null;
    }
}
