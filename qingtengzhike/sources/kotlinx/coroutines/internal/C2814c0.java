package kotlinx.coroutines.internal;

import kotlin.text.C2748r;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: kotlinx.coroutines.internal.c0 */
/* loaded from: classes.dex */
public final /* synthetic */ class C2814c0 {
    /* renamed from: a */
    public static final int m14636a(String str, int i6, int i7, int i8) {
        return (int) C2810a0.m14624c(str, i6, i7, i8);
    }

    /* renamed from: b */
    public static final long m14637b(String str, long j6, long j7, long j8) {
        Long m14427k;
        String m14625d = C2810a0.m14625d(str);
        if (m14625d == null) {
            return j6;
        }
        m14427k = C2748r.m14427k(m14625d);
        if (m14427k == null) {
            throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + m14625d + '\'').toString());
        }
        long longValue = m14427k.longValue();
        boolean z5 = false;
        if (j7 <= longValue && longValue <= j8) {
            z5 = true;
        }
        if (z5) {
            return longValue;
        }
        throw new IllegalStateException(("System property '" + str + "' should be in range " + j7 + ".." + j8 + ", but is '" + longValue + '\'').toString());
    }

    /* renamed from: c */
    public static final boolean m14638c(String str, boolean z5) {
        String m14625d = C2810a0.m14625d(str);
        return m14625d == null ? z5 : Boolean.parseBoolean(m14625d);
    }

    /* renamed from: d */
    public static /* synthetic */ int m14639d(String str, int i6, int i7, int i8, int i9, Object obj) {
        if ((i9 & 4) != 0) {
            i7 = 1;
        }
        if ((i9 & 8) != 0) {
            i8 = Integer.MAX_VALUE;
        }
        return C2810a0.m14623b(str, i6, i7, i8);
    }

    /* renamed from: e */
    public static /* synthetic */ long m14640e(String str, long j6, long j7, long j8, int i6, Object obj) {
        if ((i6 & 4) != 0) {
            j7 = 1;
        }
        long j9 = j7;
        if ((i6 & 8) != 0) {
            j8 = Long.MAX_VALUE;
        }
        return C2810a0.m14624c(str, j6, j9, j8);
    }
}
