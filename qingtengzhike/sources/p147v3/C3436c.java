package p147v3;

/* renamed from: v3.c */
/* loaded from: classes.dex */
public class C3436c {

    /* renamed from: e */
    public static final byte[] f14381e = {49, 50, 51, 52, 53, 54, 55, 56, 57};

    /* renamed from: a */
    public C3434a f14382a;

    /* renamed from: b */
    public byte f14383b;

    /* renamed from: c */
    private long f14384c;

    /* renamed from: d */
    private long[] f14385d = new long[256];

    public C3436c(C3434a c3434a) {
        this.f14383b = (byte) 8;
        this.f14384c = -1L;
        this.f14382a = c3434a;
        byte b6 = (byte) c3434a.f14363b;
        this.f14383b = b6;
        if (b6 < 64) {
            this.f14384c = (1 << b6) - 1;
        }
        m17006c();
    }

    /* renamed from: b */
    private long m17005b(long j6, byte[] bArr, int i6, int i7) {
        if (this.f14382a.f14368g) {
            for (int i8 = i6; i8 < i6 + i7; i8++) {
                j6 = ((j6 >>> 8) ^ this.f14385d[(int) ((bArr[i8] ^ j6) & 255)]) & this.f14384c;
            }
        } else {
            int i9 = this.f14383b - 8;
            if (i9 < 0) {
                i9 = 0;
            }
            for (int i10 = i6; i10 < i6 + i7; i10++) {
                j6 = ((j6 << 8) ^ this.f14385d[(int) (((j6 >> i9) ^ bArr[i10]) & 255)]) & this.f14384c;
            }
        }
        return j6;
    }

    /* renamed from: c */
    private void m17006c() {
        int i6 = 0;
        while (true) {
            long[] jArr = this.f14385d;
            if (i6 >= jArr.length) {
                return;
            }
            jArr[i6] = m17007d(i6);
            i6++;
        }
    }

    /* renamed from: d */
    private long m17007d(int i6) {
        long j6 = i6;
        if (this.f14382a.f14367f) {
            j6 = C3437d.m17009a(j6, this.f14383b);
        } else {
            byte b6 = this.f14383b;
            if (b6 > 8) {
                j6 <<= b6 - 8;
            }
        }
        long j7 = 1 << (this.f14383b - 1);
        for (int i7 = 0; i7 < 8; i7++) {
            long j8 = j6 & j7;
            j6 <<= 1;
            if (j8 != 0) {
                j6 ^= this.f14382a.f14366e;
            }
        }
        if (this.f14382a.f14368g) {
            j6 = C3437d.m17009a(j6, this.f14383b);
        }
        return j6 & this.f14384c;
    }

    /* renamed from: a */
    public long m17008a(byte[] bArr, int i6, int i7) {
        C3434a c3434a = this.f14382a;
        return (m17005b(c3434a.f14368g ? C3437d.m17009a(c3434a.f14364c, this.f14383b) : c3434a.f14364c, bArr, i6, i7) ^ this.f14382a.f14369h) & this.f14384c;
    }
}
