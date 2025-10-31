package androidx.core.content.res;

import java.lang.reflect.Array;

/* renamed from: androidx.core.content.res.g */
/* loaded from: classes.dex */
final class C0516g {
    /* renamed from: a */
    public static int[] m2992a(int[] iArr, int i6, int i7) {
        if (i6 + 1 > iArr.length) {
            int[] iArr2 = new int[m2994c(i6)];
            System.arraycopy(iArr, 0, iArr2, 0, i6);
            iArr = iArr2;
        }
        iArr[i6] = i7;
        return iArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, java.lang.Object[]] */
    /* renamed from: b */
    public static <T> T[] m2993b(T[] tArr, int i6, T t5) {
        if (i6 + 1 > tArr.length) {
            ?? r02 = (Object[]) Array.newInstance(tArr.getClass().getComponentType(), m2994c(i6));
            System.arraycopy(tArr, 0, r02, 0, i6);
            tArr = r02;
        }
        tArr[i6] = t5;
        return tArr;
    }

    /* renamed from: c */
    public static int m2994c(int i6) {
        if (i6 <= 4) {
            return 8;
        }
        return i6 * 2;
    }
}
