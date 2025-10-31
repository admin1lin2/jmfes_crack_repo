package p066j1;

import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.text.format.Formatter;
import android.util.DisplayMetrics;
import android.util.Log;

/* renamed from: j1.i */
/* loaded from: classes.dex */
public final class C2599i {

    /* renamed from: a */
    private final int f12218a;

    /* renamed from: b */
    private final int f12219b;

    /* renamed from: c */
    private final Context f12220c;

    /* renamed from: d */
    private final int f12221d;

    /* renamed from: j1.i$a */
    public static final class a {

        /* renamed from: i */
        static final int f12222i;

        /* renamed from: a */
        final Context f12223a;

        /* renamed from: b */
        ActivityManager f12224b;

        /* renamed from: c */
        c f12225c;

        /* renamed from: e */
        float f12227e;

        /* renamed from: d */
        float f12226d = 2.0f;

        /* renamed from: f */
        float f12228f = 0.4f;

        /* renamed from: g */
        float f12229g = 0.33f;

        /* renamed from: h */
        int f12230h = 4194304;

        static {
            f12222i = Build.VERSION.SDK_INT < 26 ? 4 : 1;
        }

        public a(Context context) {
            this.f12227e = f12222i;
            this.f12223a = context;
            this.f12224b = (ActivityManager) context.getSystemService("activity");
            this.f12225c = new b(context.getResources().getDisplayMetrics());
            if (Build.VERSION.SDK_INT < 26 || !C2599i.m13790e(this.f12224b)) {
                return;
            }
            this.f12227e = 0.0f;
        }

        /* renamed from: a */
        public C2599i m13795a() {
            return new C2599i(this);
        }
    }

    /* renamed from: j1.i$b */
    private static final class b implements c {

        /* renamed from: a */
        private final DisplayMetrics f12231a;

        b(DisplayMetrics displayMetrics) {
            this.f12231a = displayMetrics;
        }

        @Override // p066j1.C2599i.c
        /* renamed from: a */
        public int mo13796a() {
            return this.f12231a.heightPixels;
        }

        @Override // p066j1.C2599i.c
        /* renamed from: b */
        public int mo13797b() {
            return this.f12231a.widthPixels;
        }
    }

    /* renamed from: j1.i$c */
    interface c {
        /* renamed from: a */
        int mo13796a();

        /* renamed from: b */
        int mo13797b();
    }

    C2599i(a aVar) {
        this.f12220c = aVar.f12223a;
        int i6 = m13790e(aVar.f12224b) ? aVar.f12230h / 2 : aVar.f12230h;
        this.f12221d = i6;
        int m13789c = m13789c(aVar.f12224b, aVar.f12228f, aVar.f12229g);
        float mo13797b = aVar.f12225c.mo13797b() * aVar.f12225c.mo13796a() * 4;
        int round = Math.round(aVar.f12227e * mo13797b);
        int round2 = Math.round(mo13797b * aVar.f12226d);
        int i7 = m13789c - i6;
        int i8 = round2 + round;
        if (i8 <= i7) {
            this.f12219b = round2;
            this.f12218a = round;
        } else {
            float f6 = i7;
            float f7 = aVar.f12227e;
            float f8 = aVar.f12226d;
            float f9 = f6 / (f7 + f8);
            this.f12219b = Math.round(f8 * f9);
            this.f12218a = Math.round(f9 * aVar.f12227e);
        }
        if (Log.isLoggable("MemorySizeCalculator", 3)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Calculation complete, Calculated memory cache size: ");
            sb.append(m13791f(this.f12219b));
            sb.append(", pool size: ");
            sb.append(m13791f(this.f12218a));
            sb.append(", byte array size: ");
            sb.append(m13791f(i6));
            sb.append(", memory class limited? ");
            sb.append(i8 > m13789c);
            sb.append(", max size: ");
            sb.append(m13791f(m13789c));
            sb.append(", memoryClass: ");
            sb.append(aVar.f12224b.getMemoryClass());
            sb.append(", isLowMemoryDevice: ");
            sb.append(m13790e(aVar.f12224b));
            Log.d("MemorySizeCalculator", sb.toString());
        }
    }

    /* renamed from: c */
    private static int m13789c(ActivityManager activityManager, float f6, float f7) {
        float memoryClass = activityManager.getMemoryClass() * 1024 * 1024;
        if (m13790e(activityManager)) {
            f6 = f7;
        }
        return Math.round(memoryClass * f6);
    }

    @TargetApi(19)
    /* renamed from: e */
    static boolean m13790e(ActivityManager activityManager) {
        return activityManager.isLowRamDevice();
    }

    /* renamed from: f */
    private String m13791f(int i6) {
        return Formatter.formatFileSize(this.f12220c, i6);
    }

    /* renamed from: a */
    public int m13792a() {
        return this.f12221d;
    }

    /* renamed from: b */
    public int m13793b() {
        return this.f12218a;
    }

    /* renamed from: d */
    public int m13794d() {
        return this.f12219b;
    }
}
