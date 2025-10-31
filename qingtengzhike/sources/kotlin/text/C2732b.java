package kotlin.text;

import p124r4.C3305c;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: kotlin.text.b */
/* loaded from: classes.dex */
public class C2732b {
    /* renamed from: a */
    public static int m14368a(int i6) {
        if (new C3305c(2, 36).m16630f(i6)) {
            return i6;
        }
        throw new IllegalArgumentException("radix " + i6 + " was not in valid range " + new C3305c(2, 36));
    }

    /* renamed from: b */
    public static final int m14369b(char c6, int i6) {
        return Character.digit((int) c6, i6);
    }

    /* renamed from: c */
    public static final boolean m14370c(char c6) {
        return Character.isWhitespace(c6) || Character.isSpaceChar(c6);
    }
}
