package com.tstudy.blepenlib.utils;

import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESedeKeySpec;

/* renamed from: com.tstudy.blepenlib.utils.b */
/* loaded from: classes.dex */
public class C2341b {
    /* renamed from: a */
    public static byte[] m12549a(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[0];
        try {
            Key m12551c = m12551c(bArr2);
            Cipher cipher = Cipher.getInstance("DESede/ECB/NoPadding");
            cipher.init(2, m12551c);
            return cipher.doFinal(bArr);
        } catch (Exception unused) {
            return bArr3;
        }
    }

    /* renamed from: b */
    public static byte[] m12550b(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[0];
        try {
            Key m12551c = m12551c(bArr2);
            Cipher cipher = Cipher.getInstance("DESede/ECB/NoPadding");
            cipher.init(1, m12551c);
            return cipher.doFinal(bArr);
        } catch (Exception unused) {
            return bArr3;
        }
    }

    /* renamed from: c */
    public static Key m12551c(byte[] bArr) {
        return SecretKeyFactory.getInstance("DESede").generateSecret(new DESedeKeySpec(bArr));
    }
}
