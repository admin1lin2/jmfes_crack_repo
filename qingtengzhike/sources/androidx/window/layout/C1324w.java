package androidx.window.layout;

import java.util.List;
import kotlin.collections.C2670u;
import kotlin.jvm.internal.C2706h;

/* renamed from: androidx.window.layout.w */
/* loaded from: classes.dex */
public final class C1324w {

    /* renamed from: a */
    private final List<InterfaceC1309h> f6020a;

    /* JADX WARN: Multi-variable type inference failed */
    public C1324w(List<? extends InterfaceC1309h> displayFeatures) {
        C2706h.m14205f(displayFeatures, "displayFeatures");
        this.f6020a = displayFeatures;
    }

    /* renamed from: a */
    public final List<InterfaceC1309h> m7415a() {
        return this.f6020a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !C2706h.m14200a(C1324w.class, obj.getClass())) {
            return false;
        }
        return C2706h.m14200a(this.f6020a, ((C1324w) obj).f6020a);
    }

    public int hashCode() {
        return this.f6020a.hashCode();
    }

    public String toString() {
        String m14120J;
        m14120J = C2670u.m14120J(this.f6020a, ", ", "WindowLayoutInfo{ DisplayFeatures[", "] }", 0, null, null, 56, null);
        return m14120J;
    }
}
