package p111p4;

import kotlin.jvm.internal.C2706h;
import kotlin.random.Random;

/* renamed from: p4.a */
/* loaded from: classes.dex */
public abstract class AbstractC3264a extends Random {
    /* renamed from: a */
    public abstract java.util.Random mo16521a();

    @Override // kotlin.random.Random
    public int nextBits(int i6) {
        return C3267d.m16529f(mo16521a().nextInt(), i6);
    }

    @Override // kotlin.random.Random
    public boolean nextBoolean() {
        return mo16521a().nextBoolean();
    }

    @Override // kotlin.random.Random
    public byte[] nextBytes(byte[] array) {
        C2706h.m14205f(array, "array");
        mo16521a().nextBytes(array);
        return array;
    }

    @Override // kotlin.random.Random
    public double nextDouble() {
        return mo16521a().nextDouble();
    }

    @Override // kotlin.random.Random
    public float nextFloat() {
        return mo16521a().nextFloat();
    }

    @Override // kotlin.random.Random
    public int nextInt() {
        return mo16521a().nextInt();
    }

    @Override // kotlin.random.Random
    public int nextInt(int i6) {
        return mo16521a().nextInt(i6);
    }

    @Override // kotlin.random.Random
    public long nextLong() {
        return mo16521a().nextLong();
    }
}
