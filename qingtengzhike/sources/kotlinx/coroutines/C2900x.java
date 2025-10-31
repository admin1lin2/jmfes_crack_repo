package kotlinx.coroutines;

import kotlin.jvm.internal.C2706h;
import p041f4.C2449h;
import p097n4.InterfaceC3031l;

/* renamed from: kotlinx.coroutines.x */
/* loaded from: classes.dex */
public final class C2900x {

    /* renamed from: a */
    public final Object f12760a;

    /* renamed from: b */
    public final InterfaceC3031l<Throwable, C2449h> f12761b;

    /* JADX WARN: Multi-variable type inference failed */
    public C2900x(Object obj, InterfaceC3031l<? super Throwable, C2449h> interfaceC3031l) {
        this.f12760a = obj;
        this.f12761b = interfaceC3031l;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2900x)) {
            return false;
        }
        C2900x c2900x = (C2900x) obj;
        return C2706h.m14200a(this.f12760a, c2900x.f12760a) && C2706h.m14200a(this.f12761b, c2900x.f12761b);
    }

    public int hashCode() {
        Object obj = this.f12760a;
        return ((obj == null ? 0 : obj.hashCode()) * 31) + this.f12761b.hashCode();
    }

    public String toString() {
        return "CompletedWithCancellation(result=" + this.f12760a + ", onCancellation=" + this.f12761b + ')';
    }
}
