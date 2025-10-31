package kotlin.random;

import java.io.Serializable;
import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;
import p062i4.C2553b;
import p111p4.C3266c;
import p111p4.C3267d;
import p124r4.C3305c;

/* loaded from: classes.dex */
public abstract class Random {
    public static final Default Default = new Default(null);

    /* renamed from: c */
    private static final Random f12457c = C2553b.f12126a.mo13616b();

    public static final class Default extends Random implements Serializable {

        private static final class Serialized implements Serializable {
            public static final Serialized INSTANCE = new Serialized();
            private static final long serialVersionUID = 0;

            private Serialized() {
            }

            private final Object readResolve() {
                return Random.Default;
            }
        }

        private Default() {
        }

        public /* synthetic */ Default(C2704f c2704f) {
            this();
        }

        private final Object writeReplace() {
            return Serialized.INSTANCE;
        }

        @Override // kotlin.random.Random
        public int nextBits(int i6) {
            return Random.f12457c.nextBits(i6);
        }

        @Override // kotlin.random.Random
        public boolean nextBoolean() {
            return Random.f12457c.nextBoolean();
        }

        @Override // kotlin.random.Random
        public byte[] nextBytes(int i6) {
            return Random.f12457c.nextBytes(i6);
        }

        @Override // kotlin.random.Random
        public byte[] nextBytes(byte[] array) {
            C2706h.m14205f(array, "array");
            return Random.f12457c.nextBytes(array);
        }

        @Override // kotlin.random.Random
        public byte[] nextBytes(byte[] array, int i6, int i7) {
            C2706h.m14205f(array, "array");
            return Random.f12457c.nextBytes(array, i6, i7);
        }

        @Override // kotlin.random.Random
        public double nextDouble() {
            return Random.f12457c.nextDouble();
        }

        @Override // kotlin.random.Random
        public double nextDouble(double d6) {
            return Random.f12457c.nextDouble(d6);
        }

        @Override // kotlin.random.Random
        public double nextDouble(double d6, double d7) {
            return Random.f12457c.nextDouble(d6, d7);
        }

        @Override // kotlin.random.Random
        public float nextFloat() {
            return Random.f12457c.nextFloat();
        }

        @Override // kotlin.random.Random
        public int nextInt() {
            return Random.f12457c.nextInt();
        }

        @Override // kotlin.random.Random
        public int nextInt(int i6) {
            return Random.f12457c.nextInt(i6);
        }

        @Override // kotlin.random.Random
        public int nextInt(int i6, int i7) {
            return Random.f12457c.nextInt(i6, i7);
        }

        @Override // kotlin.random.Random
        public long nextLong() {
            return Random.f12457c.nextLong();
        }

        @Override // kotlin.random.Random
        public long nextLong(long j6) {
            return Random.f12457c.nextLong(j6);
        }

        @Override // kotlin.random.Random
        public long nextLong(long j6, long j7) {
            return Random.f12457c.nextLong(j6, j7);
        }
    }

    public static /* synthetic */ byte[] nextBytes$default(Random random, byte[] bArr, int i6, int i7, int i8, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: nextBytes");
        }
        if ((i8 & 2) != 0) {
            i6 = 0;
        }
        if ((i8 & 4) != 0) {
            i7 = bArr.length;
        }
        return random.nextBytes(bArr, i6, i7);
    }

    public abstract int nextBits(int i6);

    public boolean nextBoolean() {
        return nextBits(1) != 0;
    }

    public byte[] nextBytes(int i6) {
        return nextBytes(new byte[i6]);
    }

    public byte[] nextBytes(byte[] array) {
        C2706h.m14205f(array, "array");
        return nextBytes(array, 0, array.length);
    }

    public byte[] nextBytes(byte[] array, int i6, int i7) {
        C2706h.m14205f(array, "array");
        if (!(new C3305c(0, array.length).m16630f(i6) && new C3305c(0, array.length).m16630f(i7))) {
            throw new IllegalArgumentException(("fromIndex (" + i6 + ") or toIndex (" + i7 + ") are out of range: 0.." + array.length + '.').toString());
        }
        if (!(i6 <= i7)) {
            throw new IllegalArgumentException(("fromIndex (" + i6 + ") must be not greater than toIndex (" + i7 + ").").toString());
        }
        int i8 = (i7 - i6) / 4;
        for (int i9 = 0; i9 < i8; i9++) {
            int nextInt = nextInt();
            array[i6] = (byte) nextInt;
            array[i6 + 1] = (byte) (nextInt >>> 8);
            array[i6 + 2] = (byte) (nextInt >>> 16);
            array[i6 + 3] = (byte) (nextInt >>> 24);
            i6 += 4;
        }
        int i10 = i7 - i6;
        int nextBits = nextBits(i10 * 8);
        for (int i11 = 0; i11 < i10; i11++) {
            array[i6 + i11] = (byte) (nextBits >>> (i11 * 8));
        }
        return array;
    }

    public double nextDouble() {
        return C3266c.m16523a(nextBits(26), nextBits(27));
    }

    public double nextDouble(double d6) {
        return nextDouble(0.0d, d6);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public double nextDouble(double r7, double r9) {
        /*
            r6 = this;
            p111p4.C3267d.m16525b(r7, r9)
            double r0 = r9 - r7
            boolean r2 = java.lang.Double.isInfinite(r0)
            if (r2 == 0) goto L3e
            boolean r2 = java.lang.Double.isInfinite(r7)
            r3 = 1
            r4 = 0
            if (r2 != 0) goto L1b
            boolean r2 = java.lang.Double.isNaN(r7)
            if (r2 != 0) goto L1b
            r2 = 1
            goto L1c
        L1b:
            r2 = 0
        L1c:
            if (r2 == 0) goto L3e
            boolean r2 = java.lang.Double.isInfinite(r9)
            if (r2 != 0) goto L2b
            boolean r2 = java.lang.Double.isNaN(r9)
            if (r2 != 0) goto L2b
            goto L2c
        L2b:
            r3 = 0
        L2c:
            if (r3 == 0) goto L3e
            double r0 = r6.nextDouble()
            r2 = 2
            double r2 = (double) r2
            double r4 = r9 / r2
            double r2 = r7 / r2
            double r4 = r4 - r2
            double r0 = r0 * r4
            double r7 = r7 + r0
            double r7 = r7 + r0
            goto L45
        L3e:
            double r2 = r6.nextDouble()
            double r2 = r2 * r0
            double r7 = r7 + r2
        L45:
            int r0 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r0 < 0) goto L4f
            r7 = -4503599627370496(0xfff0000000000000, double:-Infinity)
            double r7 = java.lang.Math.nextAfter(r9, r7)
        L4f:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.random.Random.nextDouble(double, double):double");
    }

    public float nextFloat() {
        return nextBits(24) / 1.6777216E7f;
    }

    public int nextInt() {
        return nextBits(32);
    }

    public int nextInt(int i6) {
        return nextInt(0, i6);
    }

    public int nextInt(int i6, int i7) {
        int nextInt;
        int i8;
        int i9;
        int nextInt2;
        boolean z5;
        C3267d.m16526c(i6, i7);
        int i10 = i7 - i6;
        if (i10 > 0 || i10 == Integer.MIN_VALUE) {
            if (((-i10) & i10) == i10) {
                i9 = nextBits(C3267d.m16528e(i10));
            } else {
                do {
                    nextInt = nextInt() >>> 1;
                    i8 = nextInt % i10;
                } while ((nextInt - i8) + (i10 - 1) < 0);
                i9 = i8;
            }
            return i6 + i9;
        }
        do {
            nextInt2 = nextInt();
            z5 = false;
            if (i6 <= nextInt2 && nextInt2 < i7) {
                z5 = true;
            }
        } while (!z5);
        return nextInt2;
    }

    public long nextLong() {
        return (nextInt() << 32) + nextInt();
    }

    public long nextLong(long j6) {
        return nextLong(0L, j6);
    }

    public long nextLong(long j6, long j7) {
        long nextLong;
        boolean z5;
        long nextLong2;
        long j8;
        long j9;
        int nextInt;
        C3267d.m16527d(j6, j7);
        long j10 = j7 - j6;
        if (j10 <= 0) {
            do {
                nextLong = nextLong();
                z5 = false;
                if (j6 <= nextLong && nextLong < j7) {
                    z5 = true;
                }
            } while (!z5);
            return nextLong;
        }
        if (((-j10) & j10) == j10) {
            int i6 = (int) j10;
            int i7 = (int) (j10 >>> 32);
            if (i6 != 0) {
                nextInt = nextBits(C3267d.m16528e(i6));
            } else if (i7 == 1) {
                nextInt = nextInt();
            } else {
                j9 = (nextBits(C3267d.m16528e(i7)) << 32) + (nextInt() & 4294967295L);
            }
            j9 = nextInt & 4294967295L;
        } else {
            do {
                nextLong2 = nextLong() >>> 1;
                j8 = nextLong2 % j10;
            } while ((nextLong2 - j8) + (j10 - 1) < 0);
            j9 = j8;
        }
        return j6 + j9;
    }
}
