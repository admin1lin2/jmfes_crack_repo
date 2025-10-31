package p147v3;

/* renamed from: v3.d */
/* loaded from: classes.dex */
public class C3437d {
    /* renamed from: a */
    static long m17009a(long j6, int i6) {
        long j7 = 0;
        for (int i7 = i6 - 1; i7 >= 0; i7--) {
            j7 |= (1 & j6) << i7;
            j6 >>= 1;
        }
        return j7;
    }
}
