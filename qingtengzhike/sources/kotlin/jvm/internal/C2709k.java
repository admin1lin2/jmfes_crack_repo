package kotlin.jvm.internal;

import p130s4.InterfaceC3327c;
import p130s4.InterfaceC3328d;
import p130s4.InterfaceC3329e;
import p130s4.InterfaceC3331g;

/* renamed from: kotlin.jvm.internal.k */
/* loaded from: classes.dex */
public class C2709k {
    /* renamed from: a */
    public InterfaceC3329e m14224a(FunctionReference functionReference) {
        return functionReference;
    }

    /* renamed from: b */
    public InterfaceC3327c m14225b(Class cls) {
        return new C2702d(cls);
    }

    /* renamed from: c */
    public InterfaceC3328d m14226c(Class cls, String str) {
        return new C2707i(cls, str);
    }

    /* renamed from: d */
    public InterfaceC3331g m14227d(PropertyReference0 propertyReference0) {
        return propertyReference0;
    }

    /* renamed from: e */
    public String m14228e(InterfaceC2705g interfaceC2705g) {
        String obj = interfaceC2705g.getClass().getGenericInterfaces()[0].toString();
        return obj.startsWith("kotlin.jvm.functions.") ? obj.substring(21) : obj;
    }

    /* renamed from: f */
    public String m14229f(Lambda lambda) {
        return m14228e(lambda);
    }
}
