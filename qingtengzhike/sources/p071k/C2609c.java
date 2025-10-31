package p071k;

/* renamed from: k.c */
/* loaded from: classes.dex */
class C2609c {

    /* renamed from: a */
    static final int[] f12255a = new int[0];

    /* renamed from: b */
    static final long[] f12256b = new long[0];

    /* renamed from: c */
    static final Object[] f12257c = new Object[0];

    /* renamed from: a */
    static int m13837a(int[] iArr, int i6, int i7) {
        int i8 = i6 - 1;
        int i9 = 0;
        while (i9 <= i8) {
            int i10 = (i9 + i8) >>> 1;
            int i11 = iArr[i10];
            if (i11 < i7) {
                i9 = i10 + 1;
            } else {
                if (i11 <= i7) {
                    return i10;
                }
                i8 = i10 - 1;
            }
        }
        return ~i9;
    }

    /* renamed from: b */
    static int m13838b(long[] jArr, int i6, long j6) {
        int i7 = i6 - 1;
        int i8 = 0;
        while (i8 <= i7) {
            int i9 = (i8 + i7) >>> 1;
            long j7 = jArr[i9];
            if (j7 < j6) {
                i8 = i9 + 1;
            } else {
                if (j7 <= j6) {
                    return i9;
                }
                i7 = i9 - 1;
            }
        }
        return ~i8;
    }

    /* renamed from: c */
    public static boolean m13839c(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    /* renamed from: d */
    public static int m13840d(int i6) {
        for (int i7 = 4; i7 < 32; i7++) {
            int i8 = (1 << i7) - 12;
            if (i6 <= i8) {
                return i8;
            }
        }
        return i6;
    }

    /* renamed from: e */
    public static int m13841e(int i6) {
        return m13840d(i6 * 4) / 4;
    }

    /* renamed from: f */
    public static int m13842f(int i6) {
        return m13840d(i6 * 8) / 8;
    }
}
