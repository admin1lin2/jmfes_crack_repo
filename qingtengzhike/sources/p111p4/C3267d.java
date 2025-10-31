package p111p4;

import kotlin.jvm.internal.C2706h;

/* renamed from: p4.d */
/* loaded from: classes.dex */
public final class C3267d {
    /* renamed from: a */
    public static final String m16524a(Object from, Object until) {
        C2706h.m14205f(from, "from");
        C2706h.m14205f(until, "until");
        return "Random range is empty: [" + from + ", " + until + ").";
    }

    /* renamed from: b */
    public static final void m16525b(double d6, double d7) {
        if (!(d7 > d6)) {
            throw new IllegalArgumentException(m16524a(Double.valueOf(d6), Double.valueOf(d7)).toString());
        }
    }

    /* renamed from: c */
    public static final void m16526c(int i6, int i7) {
        if (!(i7 > i6)) {
            throw new IllegalArgumentException(m16524a(Integer.valueOf(i6), Integer.valueOf(i7)).toString());
        }
    }

    /* renamed from: d */
    public static final void m16527d(long j6, long j7) {
        if (!(j7 > j6)) {
            throw new IllegalArgumentException(m16524a(Long.valueOf(j6), Long.valueOf(j7)).toString());
        }
    }

    /* renamed from: e */
    public static final int m16528e(int i6) {
        return 31 - Integer.numberOfLeadingZeros(i6);
    }

    /* renamed from: f */
    public static final int m16529f(int i6, int i7) {
        return (i6 >>> (32 - i7)) & ((-i7) >> 31);
    }
}
