package p068j3;

import java.util.TimeZone;

/* renamed from: j3.a */
/* loaded from: classes.dex */
public class C2602a {

    /* renamed from: a */
    private static final TimeZone f12237a = TimeZone.getTimeZone("UTC");

    /* renamed from: a */
    private static boolean m13801a(String str, int i6, char c6) {
        return i6 < str.length() && str.charAt(i6) == c6;
    }

    /* renamed from: b */
    private static int m13802b(String str, int i6) {
        while (i6 < str.length()) {
            char charAt = str.charAt(i6);
            if (charAt < '0' || charAt > '9') {
                return i6;
            }
            i6++;
        }
        return str.length();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00cd A[Catch: IllegalArgumentException | IndexOutOfBoundsException | NumberFormatException -> 0x01bc, NumberFormatException -> 0x01be, IndexOutOfBoundsException -> 0x01c0, TryCatch #2 {IllegalArgumentException | IndexOutOfBoundsException | NumberFormatException -> 0x01bc, blocks: (B:3:0x0006, B:5:0x0018, B:6:0x001a, B:8:0x0026, B:9:0x0028, B:11:0x0037, B:13:0x003d, B:18:0x0052, B:20:0x0062, B:21:0x0064, B:23:0x0070, B:24:0x0072, B:26:0x0078, B:30:0x0082, B:35:0x0092, B:37:0x009a, B:42:0x00c7, B:44:0x00cd, B:46:0x00d4, B:47:0x0182, B:53:0x00e0, B:54:0x00f9, B:55:0x00fa, B:58:0x0116, B:60:0x0123, B:63:0x012c, B:65:0x014b, B:68:0x015a, B:69:0x017c, B:71:0x017f, B:72:0x0105, B:73:0x01b4, B:74:0x01bb, B:75:0x00b2, B:76:0x00b5), top: B:2:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01b4 A[Catch: IllegalArgumentException | IndexOutOfBoundsException | NumberFormatException -> 0x01bc, NumberFormatException -> 0x01be, IndexOutOfBoundsException -> 0x01c0, TryCatch #2 {IllegalArgumentException | IndexOutOfBoundsException | NumberFormatException -> 0x01bc, blocks: (B:3:0x0006, B:5:0x0018, B:6:0x001a, B:8:0x0026, B:9:0x0028, B:11:0x0037, B:13:0x003d, B:18:0x0052, B:20:0x0062, B:21:0x0064, B:23:0x0070, B:24:0x0072, B:26:0x0078, B:30:0x0082, B:35:0x0092, B:37:0x009a, B:42:0x00c7, B:44:0x00cd, B:46:0x00d4, B:47:0x0182, B:53:0x00e0, B:54:0x00f9, B:55:0x00fa, B:58:0x0116, B:60:0x0123, B:63:0x012c, B:65:0x014b, B:68:0x015a, B:69:0x017c, B:71:0x017f, B:72:0x0105, B:73:0x01b4, B:74:0x01bb, B:75:0x00b2, B:76:0x00b5), top: B:2:0x0006 }] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.Date m13803c(java.lang.String r18, java.text.ParsePosition r19) {
        /*
            Method dump skipped, instructions count: 553
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p068j3.C2602a.m13803c(java.lang.String, java.text.ParsePosition):java.util.Date");
    }

    /* renamed from: d */
    private static int m13804d(String str, int i6, int i7) {
        int i8;
        int i9;
        if (i6 < 0 || i7 > str.length() || i6 > i7) {
            throw new NumberFormatException(str);
        }
        if (i6 < i7) {
            i9 = i6 + 1;
            int digit = Character.digit(str.charAt(i6), 10);
            if (digit < 0) {
                throw new NumberFormatException("Invalid number: " + str.substring(i6, i7));
            }
            i8 = -digit;
        } else {
            i8 = 0;
            i9 = i6;
        }
        while (i9 < i7) {
            int i10 = i9 + 1;
            int digit2 = Character.digit(str.charAt(i9), 10);
            if (digit2 < 0) {
                throw new NumberFormatException("Invalid number: " + str.substring(i6, i7));
            }
            i8 = (i8 * 10) - digit2;
            i9 = i10;
        }
        return -i8;
    }
}
