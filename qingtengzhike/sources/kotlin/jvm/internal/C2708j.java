package kotlin.jvm.internal;

import p130s4.InterfaceC3327c;
import p130s4.InterfaceC3328d;
import p130s4.InterfaceC3329e;
import p130s4.InterfaceC3331g;

/* renamed from: kotlin.jvm.internal.j */
/* loaded from: classes.dex */
public class C2708j {

    /* renamed from: a */
    private static final C2709k f12454a;

    /* renamed from: b */
    private static final InterfaceC3327c[] f12455b;

    static {
        C2709k c2709k = null;
        try {
            c2709k = (C2709k) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (c2709k == null) {
            c2709k = new C2709k();
        }
        f12454a = c2709k;
        f12455b = new InterfaceC3327c[0];
    }

    /* renamed from: a */
    public static InterfaceC3329e m14218a(FunctionReference functionReference) {
        return f12454a.m14224a(functionReference);
    }

    /* renamed from: b */
    public static InterfaceC3327c m14219b(Class cls) {
        return f12454a.m14225b(cls);
    }

    /* renamed from: c */
    public static InterfaceC3328d m14220c(Class cls) {
        return f12454a.m14226c(cls, "");
    }

    /* renamed from: d */
    public static InterfaceC3331g m14221d(PropertyReference0 propertyReference0) {
        return f12454a.m14227d(propertyReference0);
    }

    /* renamed from: e */
    public static String m14222e(InterfaceC2705g interfaceC2705g) {
        return f12454a.m14228e(interfaceC2705g);
    }

    /* renamed from: f */
    public static String m14223f(Lambda lambda) {
        return f12454a.m14229f(lambda);
    }
}
