package androidx.core.content;

import android.accounts.AccountManager;
import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.app.AlarmManager;
import android.app.AppOpsManager;
import android.app.DownloadManager;
import android.app.KeyguardManager;
import android.app.NotificationManager;
import android.app.SearchManager;
import android.app.UiModeManager;
import android.app.WallpaperManager;
import android.app.admin.DevicePolicyManager;
import android.app.job.JobScheduler;
import android.app.usage.UsageStatsManager;
import android.appwidget.AppWidgetManager;
import android.bluetooth.BluetoothManager;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.RestrictionsManager;
import android.content.pm.LauncherApps;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.hardware.ConsumerIrManager;
import android.hardware.SensorManager;
import android.hardware.camera2.CameraManager;
import android.hardware.display.DisplayManager;
import android.hardware.input.InputManager;
import android.hardware.usb.UsbManager;
import android.location.LocationManager;
import android.media.AudioManager;
import android.media.MediaRouter;
import android.media.projection.MediaProjectionManager;
import android.media.session.MediaSessionManager;
import android.media.tv.TvInputManager;
import android.net.ConnectivityManager;
import android.net.nsd.NsdManager;
import android.net.wifi.WifiManager;
import android.net.wifi.p2p.WifiP2pManager;
import android.nfc.NfcManager;
import android.os.BatteryManager;
import android.os.Build;
import android.os.Bundle;
import android.os.DropBoxManager;
import android.os.Handler;
import android.os.PowerManager;
import android.os.Process;
import android.os.UserManager;
import android.os.Vibrator;
import android.os.storage.StorageManager;
import android.print.PrintManager;
import android.telecom.TelecomManager;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.view.LayoutInflater;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.CaptioningManager;
import android.view.inputmethod.InputMethodManager;
import android.view.textservice.TextServicesManager;
import androidx.core.content.res.C0517h;
import androidx.core.os.C0587f;
import androidx.core.util.C0617c;
import java.io.File;
import java.util.HashMap;
import java.util.concurrent.Executor;

@SuppressLint({"PrivateConstructorForUtilityClass"})
/* renamed from: androidx.core.content.a */
/* loaded from: classes.dex */
public class C0502a {

    /* renamed from: a */
    private static final Object f3112a = new Object();

    /* renamed from: b */
    private static final Object f3113b = new Object();

    /* renamed from: androidx.core.content.a$a */
    static class a {
        /* renamed from: a */
        static void m2907a(Context context, Intent[] intentArr, Bundle bundle) {
            context.startActivities(intentArr, bundle);
        }

        /* renamed from: b */
        static void m2908b(Context context, Intent intent, Bundle bundle) {
            context.startActivity(intent, bundle);
        }
    }

    /* renamed from: androidx.core.content.a$b */
    static class b {
        /* renamed from: a */
        static File[] m2909a(Context context) {
            return context.getExternalCacheDirs();
        }

        /* renamed from: b */
        static File[] m2910b(Context context, String str) {
            return context.getExternalFilesDirs(str);
        }

        /* renamed from: c */
        static File[] m2911c(Context context) {
            return context.getObbDirs();
        }
    }

    /* renamed from: androidx.core.content.a$c */
    static class c {
        /* renamed from: a */
        static File m2912a(Context context) {
            return context.getCodeCacheDir();
        }

        /* renamed from: b */
        static Drawable m2913b(Context context, int i6) {
            return context.getDrawable(i6);
        }

        /* renamed from: c */
        static File m2914c(Context context) {
            return context.getNoBackupFilesDir();
        }
    }

    /* renamed from: androidx.core.content.a$d */
    static class d {
        /* renamed from: a */
        static int m2915a(Context context, int i6) {
            int color;
            color = context.getColor(i6);
            return color;
        }

        /* renamed from: b */
        static <T> T m2916b(Context context, Class<T> cls) {
            Object systemService;
            systemService = context.getSystemService(cls);
            return (T) systemService;
        }

        /* renamed from: c */
        static String m2917c(Context context, Class<?> cls) {
            String systemServiceName;
            systemServiceName = context.getSystemServiceName(cls);
            return systemServiceName;
        }
    }

    /* renamed from: androidx.core.content.a$e */
    static class e {
        /* renamed from: a */
        static Executor m2918a(Context context) {
            Executor mainExecutor;
            mainExecutor = context.getMainExecutor();
            return mainExecutor;
        }
    }

    /* renamed from: androidx.core.content.a$f */
    private static final class f {

        /* renamed from: a */
        static final HashMap<Class<?>, String> f3114a;

        static {
            HashMap<Class<?>, String> hashMap = new HashMap<>();
            f3114a = hashMap;
            if (Build.VERSION.SDK_INT >= 22) {
                hashMap.put(SubscriptionManager.class, "telephony_subscription_service");
                hashMap.put(UsageStatsManager.class, "usagestats");
            }
            hashMap.put(AppWidgetManager.class, "appwidget");
            hashMap.put(BatteryManager.class, "batterymanager");
            hashMap.put(CameraManager.class, "camera");
            hashMap.put(JobScheduler.class, "jobscheduler");
            hashMap.put(LauncherApps.class, "launcherapps");
            hashMap.put(MediaProjectionManager.class, "media_projection");
            hashMap.put(MediaSessionManager.class, "media_session");
            hashMap.put(RestrictionsManager.class, "restrictions");
            hashMap.put(TelecomManager.class, "telecom");
            hashMap.put(TvInputManager.class, "tv_input");
            hashMap.put(AppOpsManager.class, "appops");
            hashMap.put(CaptioningManager.class, "captioning");
            hashMap.put(ConsumerIrManager.class, "consumer_ir");
            hashMap.put(PrintManager.class, "print");
            hashMap.put(BluetoothManager.class, "bluetooth");
            hashMap.put(DisplayManager.class, "display");
            hashMap.put(UserManager.class, "user");
            hashMap.put(InputManager.class, "input");
            hashMap.put(MediaRouter.class, "media_router");
            hashMap.put(NsdManager.class, "servicediscovery");
            hashMap.put(AccessibilityManager.class, "accessibility");
            hashMap.put(AccountManager.class, "account");
            hashMap.put(ActivityManager.class, "activity");
            hashMap.put(AlarmManager.class, "alarm");
            hashMap.put(AudioManager.class, "audio");
            hashMap.put(ClipboardManager.class, "clipboard");
            hashMap.put(ConnectivityManager.class, "connectivity");
            hashMap.put(DevicePolicyManager.class, "device_policy");
            hashMap.put(DownloadManager.class, "download");
            hashMap.put(DropBoxManager.class, "dropbox");
            hashMap.put(InputMethodManager.class, "input_method");
            hashMap.put(KeyguardManager.class, "keyguard");
            hashMap.put(LayoutInflater.class, "layout_inflater");
            hashMap.put(LocationManager.class, "location");
            hashMap.put(NfcManager.class, "nfc");
            hashMap.put(NotificationManager.class, "notification");
            hashMap.put(PowerManager.class, "power");
            hashMap.put(SearchManager.class, "search");
            hashMap.put(SensorManager.class, "sensor");
            hashMap.put(StorageManager.class, "storage");
            hashMap.put(TelephonyManager.class, "phone");
            hashMap.put(TextServicesManager.class, "textservices");
            hashMap.put(UiModeManager.class, "uimode");
            hashMap.put(UsbManager.class, "usb");
            hashMap.put(Vibrator.class, "vibrator");
            hashMap.put(WallpaperManager.class, "wallpaper");
            hashMap.put(WifiP2pManager.class, "wifip2p");
            hashMap.put(WifiManager.class, "wifi");
            hashMap.put(WindowManager.class, "window");
        }
    }

    /* renamed from: a */
    public static int m2896a(Context context, String str) {
        C0617c.m3351c(str, "permission must be non-null");
        return context.checkPermission(str, Process.myPid(), Process.myUid());
    }

    /* renamed from: b */
    public static int m2897b(Context context, int i6) {
        return Build.VERSION.SDK_INT >= 23 ? d.m2915a(context, i6) : context.getResources().getColor(i6);
    }

    /* renamed from: c */
    public static ColorStateList m2898c(Context context, int i6) {
        return C0517h.m2998d(context.getResources(), i6, context.getTheme());
    }

    /* renamed from: d */
    public static Drawable m2899d(Context context, int i6) {
        return c.m2913b(context, i6);
    }

    /* renamed from: e */
    public static File[] m2900e(Context context) {
        return b.m2909a(context);
    }

    /* renamed from: f */
    public static File[] m2901f(Context context, String str) {
        return b.m2910b(context, str);
    }

    /* renamed from: g */
    public static Executor m2902g(Context context) {
        return Build.VERSION.SDK_INT >= 28 ? e.m2918a(context) : C0587f.m3244a(new Handler(context.getMainLooper()));
    }

    /* renamed from: h */
    public static <T> T m2903h(Context context, Class<T> cls) {
        if (Build.VERSION.SDK_INT >= 23) {
            return (T) d.m2916b(context, cls);
        }
        String m2904i = m2904i(context, cls);
        if (m2904i != null) {
            return (T) context.getSystemService(m2904i);
        }
        return null;
    }

    /* renamed from: i */
    public static String m2904i(Context context, Class<?> cls) {
        return Build.VERSION.SDK_INT >= 23 ? d.m2917c(context, cls) : f.f3114a.get(cls);
    }

    /* renamed from: j */
    public static boolean m2905j(Context context, Intent[] intentArr, Bundle bundle) {
        a.m2907a(context, intentArr, bundle);
        return true;
    }

    /* renamed from: k */
    public static void m2906k(Context context, Intent intent, Bundle bundle) {
        a.m2908b(context, intent, bundle);
    }
}
