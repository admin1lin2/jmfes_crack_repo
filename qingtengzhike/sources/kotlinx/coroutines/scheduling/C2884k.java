package kotlinx.coroutines.scheduling;

import java.util.concurrent.TimeUnit;
import kotlinx.coroutines.internal.C2810a0;
import kotlinx.coroutines.internal.C2814c0;
import p124r4.C3308f;

/* renamed from: kotlinx.coroutines.scheduling.k */
/* loaded from: classes.dex */
public final class C2884k {

    /* renamed from: a */
    public static final long f12730a;

    /* renamed from: b */
    public static final int f12731b;

    /* renamed from: c */
    public static final int f12732c;

    /* renamed from: d */
    public static final long f12733d;

    /* renamed from: e */
    public static AbstractC2879f f12734e;

    /* renamed from: f */
    public static final InterfaceC2881h f12735f;

    /* renamed from: g */
    public static final InterfaceC2881h f12736g;

    static {
        long m14640e;
        int m16643b;
        int m14639d;
        int m14639d2;
        long m14640e2;
        m14640e = C2814c0.m14640e("kotlinx.coroutines.scheduler.resolution.ns", 100000L, 0L, 0L, 12, null);
        f12730a = m14640e;
        m16643b = C3308f.m16643b(C2810a0.m14622a(), 2);
        m14639d = C2814c0.m14639d("kotlinx.coroutines.scheduler.core.pool.size", m16643b, 1, 0, 8, null);
        f12731b = m14639d;
        m14639d2 = C2814c0.m14639d("kotlinx.coroutines.scheduler.max.pool.size", 2097150, 0, 2097150, 4, null);
        f12732c = m14639d2;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        m14640e2 = C2814c0.m14640e("kotlinx.coroutines.scheduler.keep.alive.sec", 60L, 0L, 0L, 12, null);
        f12733d = timeUnit.toNanos(m14640e2);
        f12734e = C2877d.f12720a;
        f12735f = new C2882i(0);
        f12736g = new C2882i(1);
    }
}
