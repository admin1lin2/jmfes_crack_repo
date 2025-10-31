package androidx.core.app;

import android.app.AppOpsManager;
import android.content.Context;
import android.os.Binder;
import android.os.Build;

/* renamed from: androidx.core.app.l */
/* loaded from: classes.dex */
public final class C0485l {

    /* renamed from: androidx.core.app.l$a */
    static class a {
        /* renamed from: a */
        static <T> T m2849a(Context context, Class<T> cls) {
            Object systemService;
            systemService = context.getSystemService(cls);
            return (T) systemService;
        }

        /* renamed from: b */
        static int m2850b(AppOpsManager appOpsManager, String str, String str2) {
            int noteProxyOp;
            noteProxyOp = appOpsManager.noteProxyOp(str, str2);
            return noteProxyOp;
        }

        /* renamed from: c */
        static int m2851c(AppOpsManager appOpsManager, String str, String str2) {
            int noteProxyOpNoThrow;
            noteProxyOpNoThrow = appOpsManager.noteProxyOpNoThrow(str, str2);
            return noteProxyOpNoThrow;
        }

        /* renamed from: d */
        static String m2852d(String str) {
            String permissionToOp;
            permissionToOp = AppOpsManager.permissionToOp(str);
            return permissionToOp;
        }
    }

    /* renamed from: androidx.core.app.l$b */
    static class b {
        /* renamed from: a */
        static int m2853a(AppOpsManager appOpsManager, String str, int i6, String str2) {
            if (appOpsManager == null) {
                return 1;
            }
            return appOpsManager.checkOpNoThrow(str, i6, str2);
        }

        /* renamed from: b */
        static String m2854b(Context context) {
            String opPackageName;
            opPackageName = context.getOpPackageName();
            return opPackageName;
        }

        /* renamed from: c */
        static AppOpsManager m2855c(Context context) {
            Object systemService;
            systemService = context.getSystemService((Class<Object>) AppOpsManager.class);
            return (AppOpsManager) systemService;
        }
    }

    /* renamed from: a */
    public static int m2846a(Context context, int i6, String str, String str2) {
        if (Build.VERSION.SDK_INT < 29) {
            return m2847b(context, str, str2);
        }
        AppOpsManager m2855c = b.m2855c(context);
        int m2853a = b.m2853a(m2855c, str, Binder.getCallingUid(), str2);
        return m2853a != 0 ? m2853a : b.m2853a(m2855c, str, i6, b.m2854b(context));
    }

    /* renamed from: b */
    public static int m2847b(Context context, String str, String str2) {
        if (Build.VERSION.SDK_INT >= 23) {
            return a.m2851c((AppOpsManager) a.m2849a(context, AppOpsManager.class), str, str2);
        }
        return 1;
    }

    /* renamed from: c */
    public static String m2848c(String str) {
        if (Build.VERSION.SDK_INT >= 23) {
            return a.m2852d(str);
        }
        return null;
    }
}
