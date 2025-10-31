package p070j5;

import kotlin.jvm.internal.C2706h;
import p063i5.C2557c;
import p063i5.C2569o;
import p063i5.C2573s;
import p063i5.C2580z;

/* renamed from: j5.a */
/* loaded from: classes.dex */
public final class C2604a {

    /* renamed from: a */
    private static final byte[] f12240a = C2580z.m13762a("0123456789abcdef");

    /* renamed from: a */
    public static final byte[] m13806a() {
        return f12240a;
    }

    /* renamed from: b */
    public static final String m13807b(C2557c c2557c, long j6) {
        C2706h.m14205f(c2557c, "<this>");
        if (j6 > 0) {
            long j7 = j6 - 1;
            if (c2557c.m13693p(j7) == 13) {
                String m13664I = c2557c.m13664I(j7);
                c2557c.skip(2L);
                return m13664I;
            }
        }
        String m13664I2 = c2557c.m13664I(j6);
        c2557c.skip(1L);
        return m13664I2;
    }

    /* renamed from: c */
    public static final int m13808c(C2557c c2557c, C2569o options, boolean z5) {
        int i6;
        int i7;
        int i8;
        int i9;
        C2573s c2573s;
        C2706h.m14205f(c2557c, "<this>");
        C2706h.m14205f(options, "options");
        C2573s c2573s2 = c2557c.f12142c;
        if (c2573s2 == null) {
            return z5 ? -2 : -1;
        }
        byte[] bArr = c2573s2.f12179a;
        int i10 = c2573s2.f12180b;
        int i11 = c2573s2.f12181c;
        int[] m13737d = options.m13737d();
        C2573s c2573s3 = c2573s2;
        int i12 = 0;
        int i13 = -1;
        loop0: while (true) {
            int i14 = i12 + 1;
            int i15 = m13737d[i12];
            int i16 = i14 + 1;
            int i17 = m13737d[i14];
            if (i17 != -1) {
                i13 = i17;
            }
            if (c2573s3 == null) {
                break;
            }
            if (i15 >= 0) {
                i6 = i10 + 1;
                int i18 = bArr[i10] & 255;
                int i19 = i16 + i15;
                while (i16 != i19) {
                    if (i18 == m13737d[i16]) {
                        i7 = m13737d[i16 + i15];
                        if (i6 == i11) {
                            c2573s3 = c2573s3.f12184f;
                            C2706h.m14202c(c2573s3);
                            i6 = c2573s3.f12180b;
                            bArr = c2573s3.f12179a;
                            i11 = c2573s3.f12181c;
                            if (c2573s3 == c2573s2) {
                                c2573s3 = null;
                            }
                        }
                    } else {
                        i16++;
                    }
                }
                return i13;
            }
            int i20 = i16 + (i15 * (-1));
            while (true) {
                int i21 = i10 + 1;
                int i22 = i16 + 1;
                if ((bArr[i10] & 255) != m13737d[i16]) {
                    return i13;
                }
                boolean z6 = i22 == i20;
                if (i21 == i11) {
                    C2706h.m14202c(c2573s3);
                    C2573s c2573s4 = c2573s3.f12184f;
                    C2706h.m14202c(c2573s4);
                    i9 = c2573s4.f12180b;
                    byte[] bArr2 = c2573s4.f12179a;
                    i8 = c2573s4.f12181c;
                    if (c2573s4 != c2573s2) {
                        c2573s = c2573s4;
                        bArr = bArr2;
                    } else {
                        if (!z6) {
                            break loop0;
                        }
                        bArr = bArr2;
                        c2573s = null;
                    }
                } else {
                    C2573s c2573s5 = c2573s3;
                    i8 = i11;
                    i9 = i21;
                    c2573s = c2573s5;
                }
                if (z6) {
                    i7 = m13737d[i22];
                    i6 = i9;
                    i11 = i8;
                    c2573s3 = c2573s;
                    break;
                }
                i10 = i9;
                i11 = i8;
                i16 = i22;
                c2573s3 = c2573s;
            }
            if (i7 >= 0) {
                return i7;
            }
            i12 = -i7;
            i10 = i6;
        }
        if (z5) {
            return -2;
        }
        return i13;
    }

    /* renamed from: d */
    public static /* synthetic */ int m13809d(C2557c c2557c, C2569o c2569o, boolean z5, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            z5 = false;
        }
        return m13808c(c2557c, c2569o, z5);
    }
}
