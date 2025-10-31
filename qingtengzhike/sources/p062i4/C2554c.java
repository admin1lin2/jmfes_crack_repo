package p062i4;

/* renamed from: i4.c */
/* loaded from: classes.dex */
public final class C2554c {
    /* renamed from: a */
    private static final int m13617a(int i6, int i7, int i8) {
        return m13619c(m13619c(i6, i8) - m13619c(i7, i8), i8);
    }

    /* renamed from: b */
    public static final int m13618b(int i6, int i7, int i8) {
        if (i8 > 0) {
            return i6 >= i7 ? i7 : i7 - m13617a(i7, i6, i8);
        }
        if (i8 < 0) {
            return i6 <= i7 ? i7 : i7 + m13617a(i6, i7, -i8);
        }
        throw new IllegalArgumentException("Step is zero.");
    }

    /* renamed from: c */
    private static final int m13619c(int i6, int i7) {
        int i8 = i6 % i7;
        return i8 >= 0 ? i8 : i8 + i7;
    }
}
