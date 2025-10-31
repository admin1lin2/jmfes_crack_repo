package com.tstudy.blepenlib.utils;

import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: com.tstudy.blepenlib.utils.g */
/* loaded from: classes.dex */
public class C2346g {

    /* renamed from: a */
    private static a f11245a;

    /* renamed from: com.tstudy.blepenlib.utils.g$a */
    public static class a {

        /* renamed from: a */
        private ThreadPoolExecutor f11246a;

        /* renamed from: b */
        private int f11247b;

        /* renamed from: c */
        private int f11248c;

        /* renamed from: d */
        private long f11249d;

        public a(int i6, int i7, long j6) {
            this.f11247b = i6;
            this.f11248c = i7;
            this.f11249d = j6;
        }

        /* renamed from: a */
        public void m12574a(Runnable runnable) {
            ThreadPoolExecutor threadPoolExecutor = this.f11246a;
            if (threadPoolExecutor == null || threadPoolExecutor.isShutdown()) {
                this.f11246a = new ThreadPoolExecutor(this.f11247b, this.f11248c, this.f11249d, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), Executors.defaultThreadFactory());
            }
            this.f11246a.execute(runnable);
        }
    }

    /* renamed from: a */
    public static a m12573a() {
        synchronized (a.class) {
            if (f11245a == null) {
                f11245a = new a(3, 6, 1000L);
            }
        }
        return f11245a;
    }
}
