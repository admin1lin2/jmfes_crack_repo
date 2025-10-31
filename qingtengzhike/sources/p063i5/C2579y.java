package p063i5;

import kotlin.jvm.internal.C2706h;

/* renamed from: i5.y */
/* loaded from: classes.dex */
public final class C2579y {
    /* renamed from: a */
    public static final long m13760a(String str, int i6, int i7) {
        int i8;
        C2706h.m14205f(str, "<this>");
        if (!(i6 >= 0)) {
            throw new IllegalArgumentException(("beginIndex < 0: " + i6).toString());
        }
        if (!(i7 >= i6)) {
            throw new IllegalArgumentException(("endIndex < beginIndex: " + i7 + " < " + i6).toString());
        }
        if (!(i7 <= str.length())) {
            throw new IllegalArgumentException(("endIndex > string.length: " + i7 + " > " + str.length()).toString());
        }
        long j6 = 0;
        while (i6 < i7) {
            char charAt = str.charAt(i6);
            if (charAt < 128) {
                j6++;
            } else {
                if (charAt < 2048) {
                    i8 = 2;
                } else if (charAt < 55296 || charAt > 57343) {
                    i8 = 3;
                } else {
                    int i9 = i6 + 1;
                    char charAt2 = i9 < i7 ? str.charAt(i9) : (char) 0;
                    if (charAt > 56319 || charAt2 < 56320 || charAt2 > 57343) {
                        j6++;
                        i6 = i9;
                    } else {
                        j6 += 4;
                        i6 += 2;
                    }
                }
                j6 += i8;
            }
            i6++;
        }
        return j6;
    }

    /* renamed from: b */
    public static /* synthetic */ long m13761b(String str, int i6, int i7, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            i6 = 0;
        }
        if ((i8 & 2) != 0) {
            i7 = str.length();
        }
        return m13760a(str, i6, i7);
    }
}
