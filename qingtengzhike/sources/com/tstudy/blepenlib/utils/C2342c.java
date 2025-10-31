package com.tstudy.blepenlib.utils;

import java.util.Locale;

/* renamed from: com.tstudy.blepenlib.utils.c */
/* loaded from: classes.dex */
public class C2342c {

    /* renamed from: a */
    private static final char[] f11240a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* renamed from: b */
    private static final char[] f11241b = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: a */
    public static byte m12552a(char c6) {
        return (byte) "0123456789ABCDEF".indexOf(c6);
    }

    /* renamed from: b */
    public static String m12553b(byte[] bArr) {
        if (bArr == null || bArr.length < 1) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (byte b6 : bArr) {
            sb.append(Integer.toHexString(b6 & 255));
        }
        return sb.toString().trim();
    }

    /* renamed from: c */
    public static String m12554c(int i6) {
        String hexString = Integer.toHexString(i6 & 255);
        if (hexString.length() != 1) {
            return hexString;
        }
        return '0' + hexString;
    }

    /* renamed from: d */
    public static String m12555d(byte[] bArr) {
        return m12556e(bArr, false);
    }

    /* renamed from: e */
    public static String m12556e(byte[] bArr, boolean z5) {
        if (bArr == null || bArr.length < 1) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (byte b6 : bArr) {
            String hexString = Integer.toHexString(b6 & 255);
            if (hexString.length() == 1) {
                hexString = '0' + hexString;
            }
            sb.append(hexString);
            if (z5) {
                sb.append(" ");
            }
        }
        return sb.toString().trim();
    }

    /* renamed from: f */
    public static String m12557f(String str) {
        if (str == null || str.length() % 2 != 0) {
            return null;
        }
        String str2 = "";
        int i6 = 0;
        while (i6 < str.length()) {
            StringBuilder sb = new StringBuilder();
            sb.append("0000");
            int i7 = i6 + 1;
            sb.append(Integer.toBinaryString(Integer.parseInt(str.substring(i6, i7), 16)));
            str2 = str2 + sb.toString().substring(r1.length() - 4);
            i6 = i7;
        }
        return str2;
    }

    /* renamed from: g */
    public static byte[] m12558g(String str) {
        if (str == null || str.equals("")) {
            return null;
        }
        String upperCase = str.toUpperCase(Locale.getDefault());
        int length = upperCase.length() / 2;
        char[] charArray = upperCase.toCharArray();
        byte[] bArr = new byte[length];
        for (int i6 = 0; i6 < length; i6++) {
            int i7 = i6 * 2;
            bArr[i6] = (byte) (m12552a(charArray[i7 + 1]) | (m12552a(charArray[i7]) << 4));
        }
        return bArr;
    }

    /* renamed from: h */
    public static byte[] m12559h(byte[] bArr, int i6, int i7) {
        byte[] bArr2 = new byte[i7];
        System.arraycopy(bArr, i6, bArr2, 0, i7);
        return bArr2;
    }
}
