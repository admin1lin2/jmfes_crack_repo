package p065j0;

import androidx.lifecycle.AbstractC0974c0;
import androidx.lifecycle.C0976d0;
import androidx.lifecycle.C0978e0;
import kotlin.jvm.internal.C2706h;

/* renamed from: j0.b */
/* loaded from: classes.dex */
public final class C2586b implements C0976d0.b {

    /* renamed from: a */
    private final C2590f<?>[] f12199a;

    public C2586b(C2590f<?>... initializers) {
        C2706h.m14205f(initializers, "initializers");
        this.f12199a = initializers;
    }

    @Override // androidx.lifecycle.C0976d0.b
    /* renamed from: a */
    public /* synthetic */ AbstractC0974c0 mo5039a(Class cls) {
        return C0978e0.m5298a(this, cls);
    }

    @Override // androidx.lifecycle.C0976d0.b
    /* renamed from: b */
    public <T extends AbstractC0974c0> T mo5040b(Class<T> modelClass, AbstractC2585a extras) {
        C2706h.m14205f(modelClass, "modelClass");
        C2706h.m14205f(extras, "extras");
        T t5 = null;
        for (C2590f<?> c2590f : this.f12199a) {
            if (C2706h.m14200a(c2590f.m13769a(), modelClass)) {
                Object invoke = c2590f.m13770b().invoke(extras);
                t5 = invoke instanceof AbstractC0974c0 ? (T) invoke : null;
            }
        }
        if (t5 != null) {
            return t5;
        }
        throw new IllegalArgumentException("No initializer set for given class " + modelClass.getName());
    }
}
