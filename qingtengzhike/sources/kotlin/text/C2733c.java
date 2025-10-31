package kotlin.text;

/* renamed from: kotlin.text.c */
/* loaded from: classes.dex */
class C2733c extends C2732b {
    /* renamed from: d */
    public static final boolean m14371d(char c6, char c7, boolean z5) {
        if (c6 == c7) {
            return true;
        }
        if (!z5) {
            return false;
        }
        char upperCase = Character.toUpperCase(c6);
        char upperCase2 = Character.toUpperCase(c7);
        return upperCase == upperCase2 || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2);
    }
}
