package com.tstudy.blepenlib.utils;

import android.util.Log;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* renamed from: com.tstudy.blepenlib.utils.e */
/* loaded from: classes.dex */
public class C2344e {
    /* renamed from: a */
    private static String m12563a(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer();
        for (byte b6 : bArr) {
            String hexString = Integer.toHexString(b6 & 255);
            if (hexString.length() == 1) {
                stringBuffer.append("0");
            }
            stringBuffer.append(hexString);
        }
        return stringBuffer.toString();
    }

    /* renamed from: b */
    public static String m12564b() {
        return "ED4ECA9609658692EEF4140483977781ED4ECA9609658692";
    }

    /* renamed from: c */
    public static String m12565c(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.update(str.getBytes("UTF-8"));
            return m12563a(messageDigest.digest());
        } catch (UnsupportedEncodingException | NoSuchAlgorithmException e6) {
            e6.printStackTrace();
            return "";
        }
    }

    /* renamed from: d */
    public static String m12566d(String str) {
        byte[] m12558g = C2342c.m12558g(m12565c(str));
        return C2342c.m12555d(new byte[]{m12558g[1], m12558g[6], m12558g[10], m12558g[14], m12558g[19], m12558g[21], m12558g[24], m12558g[26]});
    }

    /* renamed from: e */
    public static String m12567e(String str, String str2) {
        byte[] bArr = new byte[24];
        byte[] m12558g = C2342c.m12558g(str);
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        while (i7 < m12558g.length) {
            bArr[i8] = m12558g[i7];
            i7++;
            i8++;
        }
        byte[] bytes = str2.getBytes();
        int length = bytes.length;
        Log.d("_Tag", "getTDESKey penmSyncNum: " + str2);
        Log.d("_Tag", "getTDESKey penSyncNunBytes: " + length);
        int i9 = 0;
        while (i9 < 8) {
            length--;
            bArr[23 - i8] = bytes[length];
            i9++;
            i8++;
        }
        while (i6 < m12558g.length) {
            bArr[i8] = m12558g[i6];
            i6++;
            i8++;
        }
        String m12555d = C2342c.m12555d(bArr);
        Log.d("_Tag", "getTDESKey penSyncNunBytes: " + m12555d);
        return m12555d;
    }

    /* renamed from: f */
    public static byte[] m12568f() {
        byte[] bArr = new byte[32];
        int i6 = 16;
        int i7 = 16;
        for (int i8 = 0; i8 < 32; i8++) {
            byte random = (byte) (Math.random() * 2.0d);
            if (i6 == 0) {
                random = 1;
            }
            if (i7 == 0) {
                random = 0;
            }
            if (random == 0) {
                i6--;
            } else {
                i7--;
            }
            bArr[i8] = random;
        }
        Log.d("_tag", "=============random32=============" + C2342c.m12553b(bArr));
        return bArr;
    }

    /* renamed from: g */
    public static byte[] m12569g(byte[] bArr) {
        long parseLong = Long.parseLong(C2342c.m12553b(bArr), 2);
        byte[] bArr2 = new byte[4];
        for (int i6 = 0; i6 < 4; i6++) {
            bArr2[i6] = new Long(255 & parseLong).byteValue();
            parseLong >>= 8;
        }
        return bArr2;
    }
}
