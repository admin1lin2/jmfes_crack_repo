package androidx.core.app;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;

/* renamed from: androidx.core.app.s */
/* loaded from: classes.dex */
public final class C0492s {

    /* renamed from: androidx.core.app.s$a */
    static class a {
        /* renamed from: a */
        static Intent m2871a(Activity activity) {
            return activity.getParentActivityIntent();
        }

        /* renamed from: b */
        static boolean m2872b(Activity activity, Intent intent) {
            return activity.navigateUpTo(intent);
        }

        /* renamed from: c */
        static boolean m2873c(Activity activity, Intent intent) {
            return activity.shouldUpRecreateTask(intent);
        }
    }

    /* renamed from: a */
    public static Intent m2865a(Activity activity) {
        Intent m2871a = a.m2871a(activity);
        if (m2871a != null) {
            return m2871a;
        }
        String m2867c = m2867c(activity);
        if (m2867c == null) {
            return null;
        }
        ComponentName componentName = new ComponentName(activity, m2867c);
        try {
            return m2868d(activity, componentName) == null ? Intent.makeMainActivity(componentName) : new Intent().setComponent(componentName);
        } catch (PackageManager.NameNotFoundException unused) {
            Log.e("NavUtils", "getParentActivityIntent: bad parentActivityName '" + m2867c + "' in manifest");
            return null;
        }
    }

    /* renamed from: b */
    public static Intent m2866b(Context context, ComponentName componentName) {
        String m2868d = m2868d(context, componentName);
        if (m2868d == null) {
            return null;
        }
        ComponentName componentName2 = new ComponentName(componentName.getPackageName(), m2868d);
        return m2868d(context, componentName2) == null ? Intent.makeMainActivity(componentName2) : new Intent().setComponent(componentName2);
    }

    /* renamed from: c */
    public static String m2867c(Activity activity) {
        try {
            return m2868d(activity, activity.getComponentName());
        } catch (PackageManager.NameNotFoundException e6) {
            throw new IllegalArgumentException(e6);
        }
    }

    /* renamed from: d */
    public static String m2868d(Context context, ComponentName componentName) {
        String string;
        PackageManager packageManager = context.getPackageManager();
        int i6 = Build.VERSION.SDK_INT;
        ActivityInfo activityInfo = packageManager.getActivityInfo(componentName, i6 >= 29 ? 269222528 : i6 >= 24 ? 787072 : 640);
        String str = activityInfo.parentActivityName;
        if (str != null) {
            return str;
        }
        Bundle bundle = activityInfo.metaData;
        if (bundle == null || (string = bundle.getString("android.support.PARENT_ACTIVITY")) == null) {
            return null;
        }
        if (string.charAt(0) != '.') {
            return string;
        }
        return context.getPackageName() + string;
    }

    /* renamed from: e */
    public static void m2869e(Activity activity, Intent intent) {
        a.m2872b(activity, intent);
    }

    /* renamed from: f */
    public static boolean m2870f(Activity activity, Intent intent) {
        return a.m2873c(activity, intent);
    }
}
