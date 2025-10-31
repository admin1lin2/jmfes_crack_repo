package p105o5;

import java.util.Locale;

/* renamed from: o5.a */
/* loaded from: classes.dex */
public final class C3067a {
    /* renamed from: a */
    public static String m15322a(String str) {
        return str != null ? str.toLowerCase(Locale.ENGLISH) : "";
    }

    /* renamed from: b */
    public static String m15323b(String str) {
        return m15322a(str).trim();
    }

    /* renamed from: c */
    public static String m15324c(String str, boolean z5) {
        return z5 ? m15322a(str) : m15323b(str);
    }
}
