package p126s0;

import android.annotation.SuppressLint;
import android.os.Trace;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: s0.b */
/* loaded from: classes.dex */
public final class C3313b {

    /* renamed from: a */
    private static long f14170a;

    /* renamed from: b */
    private static Method f14171b;

    /* renamed from: a */
    public static void m16652a(String str) {
        C3314c.m16657a(str);
    }

    /* renamed from: b */
    public static void m16653b() {
        C3314c.m16658b();
    }

    /* renamed from: c */
    private static void m16654c(String str, Exception exc) {
        if (exc instanceof InvocationTargetException) {
            Throwable cause = exc.getCause();
            if (!(cause instanceof RuntimeException)) {
                throw new RuntimeException(cause);
            }
            throw ((RuntimeException) cause);
        }
        Log.v("Trace", "Unable to call " + str + " via reflection", exc);
    }

    @SuppressLint({"NewApi"})
    /* renamed from: d */
    public static boolean m16655d() {
        boolean isEnabled;
        try {
            if (f14171b == null) {
                isEnabled = Trace.isEnabled();
                return isEnabled;
            }
        } catch (NoClassDefFoundError | NoSuchMethodError unused) {
        }
        return m16656e();
    }

    /* renamed from: e */
    private static boolean m16656e() {
        try {
            if (f14171b == null) {
                f14170a = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                f14171b = Trace.class.getMethod("isTagEnabled", Long.TYPE);
            }
            return ((Boolean) f14171b.invoke(null, Long.valueOf(f14170a))).booleanValue();
        } catch (Exception e6) {
            m16654c("isTagEnabled", e6);
            return false;
        }
    }
}
