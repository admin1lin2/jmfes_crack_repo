package p065j0;

import androidx.lifecycle.AbstractC0974c0;
import androidx.lifecycle.C0976d0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.C2706h;
import p090m4.C2983a;
import p097n4.InterfaceC3031l;
import p130s4.InterfaceC3327c;

/* renamed from: j0.c */
/* loaded from: classes.dex */
public final class C2587c {

    /* renamed from: a */
    private final List<C2590f<?>> f12200a = new ArrayList();

    /* renamed from: a */
    public final <T extends AbstractC0974c0> void m13766a(InterfaceC3327c<T> clazz, InterfaceC3031l<? super AbstractC2585a, ? extends T> initializer) {
        C2706h.m14205f(clazz, "clazz");
        C2706h.m14205f(initializer, "initializer");
        this.f12200a.add(new C2590f<>(C2983a.m15212a(clazz), initializer));
    }

    /* renamed from: b */
    public final C0976d0.b m13767b() {
        Object[] array = this.f12200a.toArray(new C2590f[0]);
        if (array == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        }
        C2590f[] c2590fArr = (C2590f[]) array;
        return new C2586b((C2590f[]) Arrays.copyOf(c2590fArr, c2590fArr.length));
    }
}
