package kotlin.collections;

import java.lang.reflect.Array;
import kotlin.jvm.internal.C2706h;

/* renamed from: kotlin.collections.f */
/* loaded from: classes.dex */
class C2653f {
    /* renamed from: a */
    public static final <T> T[] m14021a(T[] reference, int i6) {
        C2706h.m14205f(reference, "reference");
        Object newInstance = Array.newInstance(reference.getClass().getComponentType(), i6);
        C2706h.m14203d(newInstance, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.arrayOfNulls>");
        return (T[]) ((Object[]) newInstance);
    }

    /* renamed from: b */
    public static final void m14022b(int i6, int i7) {
        if (i6 <= i7) {
            return;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i6 + ") is greater than size (" + i7 + ").");
    }
}
