package p118q4;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import kotlin.jvm.internal.C2706h;
import p111p4.AbstractC3264a;

/* renamed from: q4.a */
/* loaded from: classes.dex */
public final class C3285a extends AbstractC3264a {
    @Override // p111p4.AbstractC3264a
    /* renamed from: a */
    public Random mo16521a() {
        ThreadLocalRandom current = ThreadLocalRandom.current();
        C2706h.m14204e(current, "current()");
        return current;
    }

    @Override // kotlin.random.Random
    public double nextDouble(double d6) {
        return ThreadLocalRandom.current().nextDouble(d6);
    }

    @Override // kotlin.random.Random
    public int nextInt(int i6, int i7) {
        return ThreadLocalRandom.current().nextInt(i6, i7);
    }

    @Override // kotlin.random.Random
    public long nextLong(long j6) {
        return ThreadLocalRandom.current().nextLong(j6);
    }

    @Override // kotlin.random.Random
    public long nextLong(long j6, long j7) {
        return ThreadLocalRandom.current().nextLong(j6, j7);
    }
}
