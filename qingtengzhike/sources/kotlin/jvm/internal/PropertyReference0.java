package kotlin.jvm.internal;

import p130s4.InterfaceC3326b;
import p130s4.InterfaceC3330f;
import p130s4.InterfaceC3331g;

/* loaded from: classes.dex */
public abstract class PropertyReference0 extends PropertyReference implements InterfaceC3331g {
    public PropertyReference0() {
    }

    public PropertyReference0(Object obj) {
        super(obj);
    }

    public PropertyReference0(Object obj, Class cls, String str, String str2, int i6) {
        super(obj, cls, str, str2, i6);
    }

    @Override // kotlin.jvm.internal.CallableReference
    protected InterfaceC3326b computeReflected() {
        return C2708j.m14221d(this);
    }

    public abstract /* synthetic */ Object get();

    @Override // p130s4.InterfaceC3331g
    public Object getDelegate() {
        return ((InterfaceC3331g) getReflected()).getDelegate();
    }

    @Override // kotlin.jvm.internal.PropertyReference
    public /* bridge */ /* synthetic */ InterfaceC3330f.a getGetter() {
        getGetter();
        return null;
    }

    @Override // kotlin.jvm.internal.PropertyReference
    public InterfaceC3331g.a getGetter() {
        ((InterfaceC3331g) getReflected()).getGetter();
        return null;
    }

    @Override // p097n4.InterfaceC3020a
    public Object invoke() {
        return get();
    }
}
