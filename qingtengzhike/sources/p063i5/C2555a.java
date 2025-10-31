package p063i5;

import kotlin.jvm.internal.C2706h;
import kotlin.text.C2749s;
import okio.ByteString;
import p063i5.C2557c;
import p070j5.C2605b;

/* renamed from: i5.a */
/* loaded from: classes.dex */
public final class C2555a {

    /* renamed from: a */
    private static final C2557c.a f12127a = new C2557c.a();

    /* renamed from: b */
    private static final int f12128b = -1234567890;

    /* renamed from: a */
    public static final boolean m13620a(byte[] a6, int i6, byte[] b6, int i7, int i8) {
        C2706h.m14205f(a6, "a");
        C2706h.m14205f(b6, "b");
        for (int i9 = 0; i9 < i8; i9++) {
            if (a6[i9 + i6] != b6[i9 + i7]) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: b */
    public static final void m13621b(long j6, long j7, long j8) {
        if ((j7 | j8) < 0 || j7 > j6 || j6 - j7 < j8) {
            throw new ArrayIndexOutOfBoundsException("size=" + j6 + " offset=" + j7 + " byteCount=" + j8);
        }
    }

    /* renamed from: c */
    public static final int m13622c() {
        return f12128b;
    }

    /* renamed from: d */
    public static final int m13623d(ByteString byteString, int i6) {
        C2706h.m14205f(byteString, "<this>");
        return i6 == f12128b ? byteString.size() : i6;
    }

    /* renamed from: e */
    public static final int m13624e(byte[] bArr, int i6) {
        C2706h.m14205f(bArr, "<this>");
        return i6 == f12128b ? bArr.length : i6;
    }

    /* renamed from: f */
    public static final int m13625f(int i6) {
        return ((i6 & 255) << 24) | (((-16777216) & i6) >>> 24) | ((16711680 & i6) >>> 8) | ((65280 & i6) << 8);
    }

    /* renamed from: g */
    public static final short m13626g(short s5) {
        int i6 = s5 & 65535;
        return (short) (((i6 & 255) << 8) | ((65280 & i6) >>> 8));
    }

    /* renamed from: h */
    public static final String m13627h(byte b6) {
        String m14432m;
        m14432m = C2749s.m14432m(new char[]{C2605b.m13815f()[(b6 >> 4) & 15], C2605b.m13815f()[b6 & 15]});
        return m14432m;
    }

    /* renamed from: i */
    public static final String m13628i(int i6) {
        String m14433n;
        if (i6 == 0) {
            return "0";
        }
        int i7 = 0;
        char[] cArr = {C2605b.m13815f()[(i6 >> 28) & 15], C2605b.m13815f()[(i6 >> 24) & 15], C2605b.m13815f()[(i6 >> 20) & 15], C2605b.m13815f()[(i6 >> 16) & 15], C2605b.m13815f()[(i6 >> 12) & 15], C2605b.m13815f()[(i6 >> 8) & 15], C2605b.m13815f()[(i6 >> 4) & 15], C2605b.m13815f()[i6 & 15]};
        while (i7 < 8 && cArr[i7] == '0') {
            i7++;
        }
        m14433n = C2749s.m14433n(cArr, i7, 8);
        return m14433n;
    }
}
