package androidx.core.app;

import android.app.Activity;
import android.app.SharedElementCallback;
import android.content.Intent;
import android.content.IntentSender;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import androidx.core.content.C0502a;
import java.util.Arrays;

/* renamed from: androidx.core.app.b */
/* loaded from: classes.dex */
public class C0475b extends C0502a {

    /* renamed from: androidx.core.app.b$a */
    class a implements Runnable {

        /* renamed from: c */
        final /* synthetic */ String[] f3075c;

        /* renamed from: f */
        final /* synthetic */ Activity f3076f;

        /* renamed from: g */
        final /* synthetic */ int f3077g;

        a(String[] strArr, Activity activity, int i6) {
            this.f3075c = strArr;
            this.f3076f = activity;
            this.f3077g = i6;
        }

        @Override // java.lang.Runnable
        public void run() {
            int[] iArr = new int[this.f3075c.length];
            PackageManager packageManager = this.f3076f.getPackageManager();
            String packageName = this.f3076f.getPackageName();
            int length = this.f3075c.length;
            for (int i6 = 0; i6 < length; i6++) {
                iArr[i6] = packageManager.checkPermission(this.f3075c[i6], packageName);
            }
            ((e) this.f3076f).onRequestPermissionsResult(this.f3077g, this.f3075c, iArr);
        }
    }

    /* renamed from: androidx.core.app.b$b */
    static class b {
        /* renamed from: a */
        static void m2822a(Activity activity) {
            activity.finishAffinity();
        }

        /* renamed from: b */
        static void m2823b(Activity activity, Intent intent, int i6, Bundle bundle) {
            activity.startActivityForResult(intent, i6, bundle);
        }

        /* renamed from: c */
        static void m2824c(Activity activity, IntentSender intentSender, int i6, Intent intent, int i7, int i8, int i9, Bundle bundle) {
            activity.startIntentSenderForResult(intentSender, i6, intent, i7, i8, i9, bundle);
        }
    }

    /* renamed from: androidx.core.app.b$c */
    static class c {
        /* renamed from: a */
        static void m2825a(Object obj) {
            ((SharedElementCallback.OnSharedElementsReadyListener) obj).onSharedElementsReady();
        }

        /* renamed from: b */
        static void m2826b(Activity activity, String[] strArr, int i6) {
            activity.requestPermissions(strArr, i6);
        }

        /* renamed from: c */
        static boolean m2827c(Activity activity, String str) {
            boolean shouldShowRequestPermissionRationale;
            shouldShowRequestPermissionRationale = activity.shouldShowRequestPermissionRationale(str);
            return shouldShowRequestPermissionRationale;
        }
    }

    /* renamed from: androidx.core.app.b$d */
    static class d {
        /* renamed from: a */
        static <T> T m2828a(Activity activity, int i6) {
            KeyEvent.Callback requireViewById;
            requireViewById = activity.requireViewById(i6);
            return (T) requireViewById;
        }
    }

    /* renamed from: androidx.core.app.b$e */
    public interface e {
        void onRequestPermissionsResult(int i6, String[] strArr, int[] iArr);
    }

    /* renamed from: androidx.core.app.b$f */
    public interface f {
        /* renamed from: b */
        void mo2829b(int i6);
    }

    /* renamed from: m */
    public static void m2816m(Activity activity) {
        b.m2822a(activity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public static /* synthetic */ void m2817n(Activity activity) {
        if (activity.isFinishing() || C0481h.m2842i(activity)) {
            return;
        }
        activity.recreate();
    }

    /* renamed from: o */
    public static void m2818o(final Activity activity) {
        if (Build.VERSION.SDK_INT >= 28) {
            activity.recreate();
        } else {
            new Handler(activity.getMainLooper()).post(new Runnable() { // from class: androidx.core.app.a
                @Override // java.lang.Runnable
                public final void run() {
                    C0475b.m2817n(activity);
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: p */
    public static void m2819p(Activity activity, String[] strArr, int i6) {
        for (String str : strArr) {
            if (TextUtils.isEmpty(str)) {
                throw new IllegalArgumentException("Permission request for permissions " + Arrays.toString(strArr) + " must not contain null or empty values");
            }
        }
        if (Build.VERSION.SDK_INT >= 23) {
            if (activity instanceof f) {
                ((f) activity).mo2829b(i6);
            }
            c.m2826b(activity, strArr, i6);
        } else if (activity instanceof e) {
            new Handler(Looper.getMainLooper()).post(new a(strArr, activity, i6));
        }
    }

    /* renamed from: q */
    public static <T extends View> T m2820q(Activity activity, int i6) {
        if (Build.VERSION.SDK_INT >= 28) {
            return (T) d.m2828a(activity, i6);
        }
        T t5 = (T) activity.findViewById(i6);
        if (t5 != null) {
            return t5;
        }
        throw new IllegalArgumentException("ID does not reference a View inside this Activity");
    }

    /* renamed from: r */
    public static boolean m2821r(Activity activity, String str) {
        if (Build.VERSION.SDK_INT >= 23) {
            return c.m2827c(activity, str);
        }
        return false;
    }
}
