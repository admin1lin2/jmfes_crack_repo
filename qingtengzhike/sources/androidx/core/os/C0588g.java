package androidx.core.os;

import android.os.Build;
import android.os.Trace;
import android.util.Log;
import java.lang.reflect.Method;

@Deprecated
/* renamed from: androidx.core.os.g */
/* loaded from: classes.dex */
public final class C0588g {

    /* renamed from: a */
    private static long f3238a;

    /* renamed from: b */
    private static Method f3239b;

    /* renamed from: c */
    private static Method f3240c;

    /* renamed from: d */
    private static Method f3241d;

    /* renamed from: e */
    private static Method f3242e;

    /* renamed from: androidx.core.os.g$a */
    static class a {
        /* renamed from: a */
        static void m3247a(String str) {
            Trace.beginSection(str);
        }

        /* renamed from: b */
        static void m3248b() {
            Trace.endSection();
        }
    }

    static {
        if (Build.VERSION.SDK_INT < 29) {
            try {
                f3238a = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                Class cls = Long.TYPE;
                f3239b = Trace.class.getMethod("isTagEnabled", cls);
                Class cls2 = Integer.TYPE;
                f3240c = Trace.class.getMethod("asyncTraceBegin", cls, String.class, cls2);
                f3241d = Trace.class.getMethod("asyncTraceEnd", cls, String.class, cls2);
                f3242e = Trace.class.getMethod("traceCounter", cls, String.class, cls2);
            } catch (Exception e6) {
                Log.i("TraceCompat", "Unable to initialize via reflection.", e6);
            }
        }
    }

    /* renamed from: a */
    public static void m3245a(String str) {
        a.m3247a(str);
    }

    /* renamed from: b */
    public static void m3246b() {
        a.m3248b();
    }
}
