package okio;

import java.util.Arrays;
import kotlin.jvm.internal.C2706h;
import okio.ByteString;
import p063i5.C2580z;

/* renamed from: okio.a */
/* loaded from: classes.dex */
public final class C3120a {

    /* renamed from: a */
    private static final byte[] f13825a;

    /* renamed from: b */
    private static final byte[] f13826b;

    static {
        ByteString.C3119a c3119a = ByteString.Companion;
        f13825a = c3119a.m15989d("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/").getData$okio();
        f13826b = c3119a.m15989d("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_").getData$okio();
    }

    /* renamed from: a */
    public static final byte[] m15995a(String str) {
        int i6;
        char charAt;
        C2706h.m14205f(str, "<this>");
        int length = str.length();
        while (length > 0 && ((charAt = str.charAt(length - 1)) == '=' || charAt == '\n' || charAt == '\r' || charAt == ' ' || charAt == '\t')) {
            length--;
        }
        int i7 = (int) ((length * 6) / 8);
        byte[] bArr = new byte[i7];
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            if (i8 >= length) {
                int i12 = i9 % 4;
                if (i12 == 1) {
                    return null;
                }
                if (i12 == 2) {
                    bArr[i11] = (byte) ((i10 << 12) >> 16);
                    i11++;
                } else if (i12 == 3) {
                    int i13 = i10 << 6;
                    int i14 = i11 + 1;
                    bArr[i11] = (byte) (i13 >> 16);
                    i11 = i14 + 1;
                    bArr[i14] = (byte) (i13 >> 8);
                }
                if (i11 == i7) {
                    return bArr;
                }
                byte[] copyOf = Arrays.copyOf(bArr, i11);
                C2706h.m14204e(copyOf, "copyOf(this, newSize)");
                return copyOf;
            }
            char charAt2 = str.charAt(i8);
            if ('A' <= charAt2 && charAt2 < '[') {
                i6 = charAt2 - 'A';
            } else {
                if ('a' <= charAt2 && charAt2 < '{') {
                    i6 = charAt2 - 'G';
                } else {
                    if ('0' <= charAt2 && charAt2 < ':') {
                        i6 = charAt2 + 4;
                    } else if (charAt2 == '+' || charAt2 == '-') {
                        i6 = 62;
                    } else if (charAt2 == '/' || charAt2 == '_') {
                        i6 = 63;
                    } else {
                        if (charAt2 != '\n' && charAt2 != '\r' && charAt2 != ' ' && charAt2 != '\t') {
                            return null;
                        }
                        i8++;
                    }
                }
            }
            i10 = (i10 << 6) | i6;
            i9++;
            if (i9 % 4 == 0) {
                int i15 = i11 + 1;
                bArr[i11] = (byte) (i10 >> 16);
                int i16 = i15 + 1;
                bArr[i15] = (byte) (i10 >> 8);
                bArr[i16] = (byte) i10;
                i11 = i16 + 1;
            }
            i8++;
        }
    }

    /* renamed from: b */
    public static final String m15996b(byte[] bArr, byte[] map) {
        C2706h.m14205f(bArr, "<this>");
        C2706h.m14205f(map, "map");
        byte[] bArr2 = new byte[((bArr.length + 2) / 3) * 4];
        int length = bArr.length - (bArr.length % 3);
        int i6 = 0;
        int i7 = 0;
        while (i6 < length) {
            int i8 = i6 + 1;
            byte b6 = bArr[i6];
            int i9 = i8 + 1;
            byte b7 = bArr[i8];
            int i10 = i9 + 1;
            byte b8 = bArr[i9];
            int i11 = i7 + 1;
            bArr2[i7] = map[(b6 & 255) >> 2];
            int i12 = i11 + 1;
            bArr2[i11] = map[((b6 & 3) << 4) | ((b7 & 255) >> 4)];
            int i13 = i12 + 1;
            bArr2[i12] = map[((b7 & 15) << 2) | ((b8 & 255) >> 6)];
            i7 = i13 + 1;
            bArr2[i13] = map[b8 & 63];
            i6 = i10;
        }
        int length2 = bArr.length - length;
        if (length2 == 1) {
            byte b9 = bArr[i6];
            int i14 = i7 + 1;
            bArr2[i7] = map[(b9 & 255) >> 2];
            int i15 = i14 + 1;
            bArr2[i14] = map[(b9 & 3) << 4];
            bArr2[i15] = 61;
            bArr2[i15 + 1] = 61;
        } else if (length2 == 2) {
            int i16 = i6 + 1;
            byte b10 = bArr[i6];
            byte b11 = bArr[i16];
            int i17 = i7 + 1;
            bArr2[i7] = map[(b10 & 255) >> 2];
            int i18 = i17 + 1;
            bArr2[i17] = map[((b10 & 3) << 4) | ((b11 & 255) >> 4)];
            bArr2[i18] = map[(b11 & 15) << 2];
            bArr2[i18 + 1] = 61;
        }
        return C2580z.m13763b(bArr2);
    }

    /* renamed from: c */
    public static /* synthetic */ String m15997c(byte[] bArr, byte[] bArr2, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            bArr2 = f13825a;
        }
        return m15996b(bArr, bArr2);
    }

    /* renamed from: d */
    public static final byte[] m15998d() {
        return f13826b;
    }
}
