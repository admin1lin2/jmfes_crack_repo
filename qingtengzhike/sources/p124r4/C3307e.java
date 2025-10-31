package p124r4;

import kotlin.jvm.internal.C2706h;

/* renamed from: r4.e */
/* loaded from: classes.dex */
class C3307e {
    /* renamed from: a */
    public static final void m16642a(boolean z5, Number step) {
        C2706h.m14205f(step, "step");
        if (z5) {
            return;
        }
        throw new IllegalArgumentException("Step must be positive, was: " + step + '.');
    }
}
