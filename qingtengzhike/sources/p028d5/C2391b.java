package p028d5;

import kotlin.jvm.internal.C2706h;
import kotlin.text.C2749s;
import okio.ByteString;
import p160x4.C3479d;

/* renamed from: d5.b */
/* loaded from: classes.dex */
public final class C2391b {

    /* renamed from: a */
    public static final C2391b f11554a = new C2391b();

    /* renamed from: b */
    public static final ByteString f11555b = ByteString.Companion.m15989d("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");

    /* renamed from: c */
    private static final String[] f11556c = {"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};

    /* renamed from: d */
    private static final String[] f11557d = new String[64];

    /* renamed from: e */
    private static final String[] f11558e;

    static {
        String m14443x;
        String[] strArr = new String[256];
        for (int i6 = 0; i6 < 256; i6++) {
            String binaryString = Integer.toBinaryString(i6);
            C2706h.m14204e(binaryString, "toBinaryString(it)");
            m14443x = C2749s.m14443x(C3479d.m17168s("%8s", binaryString), ' ', '0', false, 4, null);
            strArr[i6] = m14443x;
        }
        f11558e = strArr;
        String[] strArr2 = f11557d;
        strArr2[0] = "";
        strArr2[1] = "END_STREAM";
        int[] iArr = {1};
        strArr2[8] = "PADDED";
        strArr2[1 | 8] = strArr2[1] + "|PADDED";
        strArr2[4] = "END_HEADERS";
        strArr2[32] = "PRIORITY";
        strArr2[36] = "END_HEADERS|PRIORITY";
        int[] iArr2 = {4, 32, 36};
        for (int i7 = 0; i7 < 3; i7++) {
            int i8 = iArr2[i7];
            int i9 = iArr[0];
            String[] strArr3 = f11557d;
            int i10 = i9 | i8;
            strArr3[i10] = strArr3[i9] + '|' + strArr3[i8];
            strArr3[i10 | 8] = strArr3[i9] + '|' + strArr3[i8] + "|PADDED";
        }
        int length = f11557d.length;
        for (int i11 = 0; i11 < length; i11++) {
            String[] strArr4 = f11557d;
            if (strArr4[i11] == null) {
                strArr4[i11] = f11558e[i11];
            }
        }
    }

    private C2391b() {
    }

    /* renamed from: a */
    public final String m12965a(int i6, int i7) {
        String str;
        String str2;
        String str3;
        String m14444y;
        if (i7 == 0) {
            return "";
        }
        if (i6 != 2 && i6 != 3) {
            if (i6 == 4 || i6 == 6) {
                return i7 == 1 ? "ACK" : f11558e[i7];
            }
            if (i6 != 7 && i6 != 8) {
                String[] strArr = f11557d;
                if (i7 < strArr.length) {
                    str = strArr[i7];
                    C2706h.m14202c(str);
                } else {
                    str = f11558e[i7];
                }
                String str4 = str;
                if (i6 == 5 && (i7 & 4) != 0) {
                    str2 = "HEADERS";
                    str3 = "PUSH_PROMISE";
                } else {
                    if (i6 != 0 || (i7 & 32) == 0) {
                        return str4;
                    }
                    str2 = "PRIORITY";
                    str3 = "COMPRESSED";
                }
                m14444y = C2749s.m14444y(str4, str2, str3, false, 4, null);
                return m14444y;
            }
        }
        return f11558e[i7];
    }

    /* renamed from: b */
    public final String m12966b(int i6) {
        String[] strArr = f11556c;
        return i6 < strArr.length ? strArr[i6] : C3479d.m17168s("0x%02x", Integer.valueOf(i6));
    }

    /* renamed from: c */
    public final String m12967c(boolean z5, int i6, int i7, int i8, int i9) {
        return C3479d.m17168s("%s 0x%08x %5d %-13s %s", z5 ? "<<" : ">>", Integer.valueOf(i6), Integer.valueOf(i7), m12966b(i8), m12965a(i8, i9));
    }
}
