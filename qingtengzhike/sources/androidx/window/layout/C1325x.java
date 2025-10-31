package androidx.window.layout;

import android.graphics.Rect;
import androidx.window.core.C1291b;
import kotlin.jvm.internal.C2706h;

/* renamed from: androidx.window.layout.x */
/* loaded from: classes.dex */
public final class C1325x {

    /* renamed from: a */
    private final C1291b f6021a;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1325x(Rect bounds) {
        this(new C1291b(bounds));
        C2706h.m14205f(bounds, "bounds");
    }

    public C1325x(C1291b _bounds) {
        C2706h.m14205f(_bounds, "_bounds");
        this.f6021a = _bounds;
    }

    /* renamed from: a */
    public final Rect m7416a() {
        return this.f6021a.m7313f();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !C2706h.m14200a(C1325x.class, obj.getClass())) {
            return false;
        }
        return C2706h.m14200a(this.f6021a, ((C1325x) obj).f6021a);
    }

    public int hashCode() {
        return this.f6021a.hashCode();
    }

    public String toString() {
        return "WindowMetrics { bounds: " + m7416a() + " }";
    }
}
