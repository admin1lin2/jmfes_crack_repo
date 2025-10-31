package androidx.lifecycle;

import androidx.lifecycle.C0976d0;
import kotlin.jvm.internal.C2706h;
import p065j0.AbstractC2585a;

/* renamed from: androidx.lifecycle.e0 */
/* loaded from: classes.dex */
public final /* synthetic */ class C0978e0 {
    /* renamed from: a */
    public static AbstractC0974c0 m5298a(C0976d0.b bVar, Class modelClass) {
        C2706h.m14205f(modelClass, "modelClass");
        throw new UnsupportedOperationException("Factory.create(String) is unsupported.  This Factory requires `CreationExtras` to be passed into `create` method.");
    }

    /* renamed from: b */
    public static AbstractC0974c0 m5299b(C0976d0.b bVar, Class modelClass, AbstractC2585a extras) {
        C2706h.m14205f(modelClass, "modelClass");
        C2706h.m14205f(extras, "extras");
        return bVar.mo5039a(modelClass);
    }
}
