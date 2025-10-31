package com.bumptech.glide.load.resource.bitmap;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.util.Log;
import java.io.File;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.bumptech.glide.load.resource.bitmap.s */
/* loaded from: classes.dex */
public final class C1477s {

    /* renamed from: g */
    public static final boolean f6582g;

    /* renamed from: h */
    public static final boolean f6583h;

    /* renamed from: i */
    private static final File f6584i;

    /* renamed from: j */
    private static volatile C1477s f6585j;

    /* renamed from: k */
    private static volatile int f6586k;

    /* renamed from: b */
    private final int f6588b;

    /* renamed from: c */
    private final int f6589c;

    /* renamed from: d */
    private int f6590d;

    /* renamed from: e */
    private boolean f6591e = true;

    /* renamed from: f */
    private final AtomicBoolean f6592f = new AtomicBoolean(false);

    /* renamed from: a */
    private final boolean f6587a = m8027f();

    static {
        int i6 = Build.VERSION.SDK_INT;
        f6582g = i6 < 29;
        f6583h = i6 >= 26;
        f6584i = new File("/proc/self/fd");
        f6586k = -1;
    }

    C1477s() {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f6588b = 20000;
            this.f6589c = 0;
        } else {
            this.f6588b = 700;
            this.f6589c = 128;
        }
    }

    /* renamed from: a */
    private boolean m8023a() {
        return f6582g && !this.f6592f.get();
    }

    /* renamed from: b */
    public static C1477s m8024b() {
        if (f6585j == null) {
            synchronized (C1477s.class) {
                if (f6585j == null) {
                    f6585j = new C1477s();
                }
            }
        }
        return f6585j;
    }

    /* renamed from: c */
    private int m8025c() {
        return f6586k != -1 ? f6586k : this.f6588b;
    }

    /* renamed from: d */
    private synchronized boolean m8026d() {
        boolean z5 = true;
        int i6 = this.f6590d + 1;
        this.f6590d = i6;
        if (i6 >= 50) {
            this.f6590d = 0;
            int length = f6584i.list().length;
            long m8025c = m8025c();
            if (length >= m8025c) {
                z5 = false;
            }
            this.f6591e = z5;
            if (!z5 && Log.isLoggable("Downsampler", 5)) {
                Log.w("Downsampler", "Excluding HARDWARE bitmap config because we're over the file descriptor limit, file descriptors " + length + ", limit " + m8025c);
            }
        }
        return this.f6591e;
    }

    /* renamed from: f */
    private static boolean m8027f() {
        return (m8028g() || m8029h()) ? false : true;
    }

    /* renamed from: g */
    private static boolean m8028g() {
        if (Build.VERSION.SDK_INT != 26) {
            return false;
        }
        Iterator it = Arrays.asList("SC-04J", "SM-N935", "SM-J720", "SM-G570F", "SM-G570M", "SM-G960", "SM-G965", "SM-G935", "SM-G930", "SM-A520", "SM-A720F", "moto e5", "moto e5 play", "moto e5 plus", "moto e5 cruise", "moto g(6) forge", "moto g(6) play").iterator();
        while (it.hasNext()) {
            if (Build.MODEL.startsWith((String) it.next())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: h */
    private static boolean m8029h() {
        if (Build.VERSION.SDK_INT != 27) {
            return false;
        }
        return Arrays.asList("LG-M250", "LG-M320", "LG-Q710AL", "LG-Q710PL", "LGM-K121K", "LGM-K121L", "LGM-K121S", "LGM-X320K", "LGM-X320L", "LGM-X320S", "LGM-X401L", "LGM-X401S", "LM-Q610.FG", "LM-Q610.FGN", "LM-Q617.FG", "LM-Q617.FGN", "LM-Q710.FG", "LM-Q710.FGN", "LM-X220PM", "LM-X220QMA", "LM-X410PM").contains(Build.MODEL);
    }

    /* renamed from: e */
    public boolean m8030e(int i6, int i7, boolean z5, boolean z6) {
        if (!z5) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed by caller");
            }
            return false;
        }
        if (!this.f6587a) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed by device model");
            }
            return false;
        }
        if (!f6583h) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed by sdk");
            }
            return false;
        }
        if (m8023a()) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed by app state");
            }
            return false;
        }
        if (z6) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed because exif orientation is required");
            }
            return false;
        }
        int i8 = this.f6589c;
        if (i6 < i8) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed because width is too small");
            }
            return false;
        }
        if (i7 < i8) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed because height is too small");
            }
            return false;
        }
        if (m8026d()) {
            return true;
        }
        if (Log.isLoggable("HardwareConfig", 2)) {
            Log.v("HardwareConfig", "Hardware config disallowed because there are insufficient FDs");
        }
        return false;
    }

    @TargetApi(26)
    /* renamed from: i */
    boolean m8031i(int i6, int i7, BitmapFactory.Options options, boolean z5, boolean z6) {
        Bitmap.Config config;
        boolean m8030e = m8030e(i6, i7, z5, z6);
        if (m8030e) {
            config = Bitmap.Config.HARDWARE;
            options.inPreferredConfig = config;
            options.inMutable = false;
        }
        return m8030e;
    }
}
