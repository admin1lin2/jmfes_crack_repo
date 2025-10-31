package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicReferenceArray;
import p124r4.C3308f;

/* renamed from: kotlinx.coroutines.internal.w */
/* loaded from: classes.dex */
public final class C2837w<T> {
    private volatile AtomicReferenceArray<T> array;

    public C2837w(int i6) {
        this.array = new AtomicReferenceArray<>(i6);
    }

    /* renamed from: a */
    public final int m14716a() {
        return this.array.length();
    }

    /* renamed from: b */
    public final T m14717b(int i6) {
        AtomicReferenceArray<T> atomicReferenceArray = this.array;
        if (i6 < atomicReferenceArray.length()) {
            return atomicReferenceArray.get(i6);
        }
        return null;
    }

    /* renamed from: c */
    public final void m14718c(int i6, T t5) {
        int m16643b;
        AtomicReferenceArray<T> atomicReferenceArray = this.array;
        int length = atomicReferenceArray.length();
        if (i6 < length) {
            atomicReferenceArray.set(i6, t5);
            return;
        }
        m16643b = C3308f.m16643b(i6 + 1, length * 2);
        AtomicReferenceArray<T> atomicReferenceArray2 = new AtomicReferenceArray<>(m16643b);
        for (int i7 = 0; i7 < length; i7++) {
            atomicReferenceArray2.set(i7, atomicReferenceArray.get(i7));
        }
        atomicReferenceArray2.set(i6, t5);
        this.array = atomicReferenceArray2;
    }
}
