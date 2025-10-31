package p169z1;

import android.annotation.TargetApi;
import android.os.SystemClock;

/* renamed from: z1.f */
/* loaded from: classes.dex */
public final class C3501f {

    /* renamed from: a */
    private static final double f14556a = 1.0d / Math.pow(10.0d, 6.0d);

    /* renamed from: a */
    public static double m17322a(long j6) {
        return (m17323b() - j6) * f14556a;
    }

    @TargetApi(17)
    /* renamed from: b */
    public static long m17323b() {
        return SystemClock.elapsedRealtimeNanos();
    }
}
