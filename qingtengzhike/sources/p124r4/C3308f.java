package p124r4;

import kotlin.jvm.internal.C2706h;
import p124r4.C3303a;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: r4.f */
/* loaded from: classes.dex */
public class C3308f extends C3307e {
    /* renamed from: b */
    public static int m16643b(int i6, int i7) {
        return i6 < i7 ? i7 : i6;
    }

    /* renamed from: c */
    public static long m16644c(long j6, long j7) {
        return j6 < j7 ? j7 : j6;
    }

    /* renamed from: d */
    public static int m16645d(int i6, int i7) {
        return i6 > i7 ? i7 : i6;
    }

    /* renamed from: e */
    public static long m16646e(long j6, long j7) {
        return j6 > j7 ? j7 : j6;
    }

    /* renamed from: f */
    public static int m16647f(int i6, int i7, int i8) {
        if (i7 <= i8) {
            return i6 < i7 ? i7 : i6 > i8 ? i8 : i6;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i8 + " is less than minimum " + i7 + '.');
    }

    /* renamed from: g */
    public static C3303a m16648g(int i6, int i7) {
        return C3303a.f14160h.m16628a(i6, i7, -1);
    }

    /* renamed from: h */
    public static C3303a m16649h(C3303a c3303a, int i6) {
        C2706h.m14205f(c3303a, "<this>");
        C3307e.m16642a(i6 > 0, Integer.valueOf(i6));
        C3303a.a aVar = C3303a.f14160h;
        int m16624a = c3303a.m16624a();
        int m16625b = c3303a.m16625b();
        if (c3303a.m16626c() <= 0) {
            i6 = -i6;
        }
        return aVar.m16628a(m16624a, m16625b, i6);
    }

    /* renamed from: i */
    public static C3305c m16650i(int i6, int i7) {
        return i7 <= Integer.MIN_VALUE ? C3305c.f14168i.m16633a() : new C3305c(i6, i7 - 1);
    }
}
