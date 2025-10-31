package kotlin.text;

import kotlin.jvm.internal.C2706h;
import p124r4.C3308f;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: kotlin.text.u */
/* loaded from: classes.dex */
public class C2751u extends C2750t {
    /* renamed from: C0 */
    public static final String m14446C0(String str, int i6) {
        int m16645d;
        C2706h.m14205f(str, "<this>");
        if (i6 >= 0) {
            m16645d = C3308f.m16645d(i6, str.length());
            String substring = str.substring(m16645d);
            C2706h.m14204e(substring, "this as java.lang.String).substring(startIndex)");
            return substring;
        }
        throw new IllegalArgumentException(("Requested character count " + i6 + " is less than zero.").toString());
    }

    /* renamed from: D0 */
    public static String m14447D0(String str, int i6) {
        int m16645d;
        C2706h.m14205f(str, "<this>");
        if (i6 >= 0) {
            m16645d = C3308f.m16645d(i6, str.length());
            String substring = str.substring(0, m16645d);
            C2706h.m14204e(substring, "this as java.lang.String…ing(startIndex, endIndex)");
            return substring;
        }
        throw new IllegalArgumentException(("Requested character count " + i6 + " is less than zero.").toString());
    }
}
