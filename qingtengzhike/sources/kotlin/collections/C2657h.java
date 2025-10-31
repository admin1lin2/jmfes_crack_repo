package kotlin.collections;

import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.C2706h;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: kotlin.collections.h */
/* loaded from: classes.dex */
public class C2657h extends C2655g {
    /* renamed from: c */
    public static <T> List<T> m14026c(T[] tArr) {
        C2706h.m14205f(tArr, "<this>");
        List<T> m14047a = C2659j.m14047a(tArr);
        C2706h.m14204e(m14047a, "asList(this)");
        return m14047a;
    }

    /* renamed from: d */
    public static byte[] m14027d(byte[] bArr, byte[] destination, int i6, int i7, int i8) {
        C2706h.m14205f(bArr, "<this>");
        C2706h.m14205f(destination, "destination");
        System.arraycopy(bArr, i7, destination, i6, i8 - i7);
        return destination;
    }

    /* renamed from: e */
    public static final <T> T[] m14028e(T[] tArr, T[] destination, int i6, int i7, int i8) {
        C2706h.m14205f(tArr, "<this>");
        C2706h.m14205f(destination, "destination");
        System.arraycopy(tArr, i7, destination, i6, i8 - i7);
        return destination;
    }

    /* renamed from: f */
    public static /* synthetic */ byte[] m14029f(byte[] bArr, byte[] bArr2, int i6, int i7, int i8, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            i6 = 0;
        }
        if ((i9 & 4) != 0) {
            i7 = 0;
        }
        if ((i9 & 8) != 0) {
            i8 = bArr.length;
        }
        return m14027d(bArr, bArr2, i6, i7, i8);
    }

    /* renamed from: g */
    public static /* synthetic */ Object[] m14030g(Object[] objArr, Object[] objArr2, int i6, int i7, int i8, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            i6 = 0;
        }
        if ((i9 & 4) != 0) {
            i7 = 0;
        }
        if ((i9 & 8) != 0) {
            i8 = objArr.length;
        }
        return m14028e(objArr, objArr2, i6, i7, i8);
    }

    /* renamed from: h */
    public static byte[] m14031h(byte[] bArr, int i6, int i7) {
        C2706h.m14205f(bArr, "<this>");
        C2653f.m14022b(i7, bArr.length);
        byte[] copyOfRange = Arrays.copyOfRange(bArr, i6, i7);
        C2706h.m14204e(copyOfRange, "copyOfRange(this, fromIndex, toIndex)");
        return copyOfRange;
    }

    /* renamed from: i */
    public static <T> T[] m14032i(T[] tArr, int i6, int i7) {
        C2706h.m14205f(tArr, "<this>");
        C2653f.m14022b(i7, tArr.length);
        T[] tArr2 = (T[]) Arrays.copyOfRange(tArr, i6, i7);
        C2706h.m14204e(tArr2, "copyOfRange(this, fromIndex, toIndex)");
        return tArr2;
    }

    /* renamed from: j */
    public static <T> void m14033j(T[] tArr, T t5, int i6, int i7) {
        C2706h.m14205f(tArr, "<this>");
        Arrays.fill(tArr, i6, i7, t5);
    }

    /* renamed from: k */
    public static /* synthetic */ void m14034k(Object[] objArr, Object obj, int i6, int i7, int i8, Object obj2) {
        if ((i8 & 2) != 0) {
            i6 = 0;
        }
        if ((i8 & 4) != 0) {
            i7 = objArr.length;
        }
        m14033j(objArr, obj, i6, i7);
    }
}
