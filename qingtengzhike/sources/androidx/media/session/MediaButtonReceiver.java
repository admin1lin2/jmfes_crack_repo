package androidx.media.session;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.RemoteException;
import android.support.v4.media.MediaBrowserCompat;
import android.support.v4.media.session.MediaControllerCompat;
import android.util.Log;
import android.view.KeyEvent;
import java.util.List;

/* loaded from: classes.dex */
public class MediaButtonReceiver extends BroadcastReceiver {

    /* renamed from: androidx.media.session.MediaButtonReceiver$a */
    private static class C1033a extends MediaBrowserCompat.ConnectionCallback {

        /* renamed from: a */
        private final Context f4507a;

        /* renamed from: b */
        private final Intent f4508b;

        /* renamed from: c */
        private final BroadcastReceiver.PendingResult f4509c;

        /* renamed from: d */
        private MediaBrowserCompat f4510d;

        C1033a(Context context, Intent intent, BroadcastReceiver.PendingResult pendingResult) {
            this.f4507a = context;
            this.f4508b = intent;
            this.f4509c = pendingResult;
        }

        /* renamed from: a */
        private void m5427a() {
            this.f4510d.disconnect();
            this.f4509c.finish();
        }

        /* renamed from: b */
        void m5428b(MediaBrowserCompat mediaBrowserCompat) {
            this.f4510d = mediaBrowserCompat;
        }

        @Override // android.support.v4.media.MediaBrowserCompat.ConnectionCallback
        public void onConnected() {
            try {
                new MediaControllerCompat(this.f4507a, this.f4510d.getSessionToken()).dispatchMediaButtonEvent((KeyEvent) this.f4508b.getParcelableExtra("android.intent.extra.KEY_EVENT"));
            } catch (RemoteException e6) {
                Log.e("MediaButtonReceiver", "Failed to create a media controller", e6);
            }
            m5427a();
        }

        @Override // android.support.v4.media.MediaBrowserCompat.ConnectionCallback
        public void onConnectionFailed() {
            m5427a();
        }

        @Override // android.support.v4.media.MediaBrowserCompat.ConnectionCallback
        public void onConnectionSuspended() {
            m5427a();
        }
    }

    /* renamed from: a */
    public static ComponentName m5424a(Context context) {
        Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
        intent.setPackage(context.getPackageName());
        List<ResolveInfo> queryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 0);
        if (queryBroadcastReceivers.size() == 1) {
            ActivityInfo activityInfo = queryBroadcastReceivers.get(0).activityInfo;
            return new ComponentName(activityInfo.packageName, activityInfo.name);
        }
        if (queryBroadcastReceivers.size() <= 1) {
            return null;
        }
        Log.w("MediaButtonReceiver", "More than one BroadcastReceiver that handles android.intent.action.MEDIA_BUTTON was found, returning null.");
        return null;
    }

    /* renamed from: b */
    private static ComponentName m5425b(Context context, String str) {
        PackageManager packageManager = context.getPackageManager();
        Intent intent = new Intent(str);
        intent.setPackage(context.getPackageName());
        List<ResolveInfo> queryIntentServices = packageManager.queryIntentServices(intent, 0);
        if (queryIntentServices.size() == 1) {
            ServiceInfo serviceInfo = queryIntentServices.get(0).serviceInfo;
            return new ComponentName(serviceInfo.packageName, serviceInfo.name);
        }
        if (queryIntentServices.isEmpty()) {
            return null;
        }
        throw new IllegalStateException("Expected 1 service that handles " + str + ", found " + queryIntentServices.size());
    }

    /* renamed from: c */
    private static void m5426c(Context context, Intent intent) {
        if (Build.VERSION.SDK_INT >= 26) {
            context.startForegroundService(intent);
        } else {
            context.startService(intent);
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null || !"android.intent.action.MEDIA_BUTTON".equals(intent.getAction()) || !intent.hasExtra("android.intent.extra.KEY_EVENT")) {
            Log.d("MediaButtonReceiver", "Ignore unsupported intent: " + intent);
            return;
        }
        ComponentName m5425b = m5425b(context, "android.intent.action.MEDIA_BUTTON");
        if (m5425b != null) {
            intent.setComponent(m5425b);
            m5426c(context, intent);
            return;
        }
        ComponentName m5425b2 = m5425b(context, "android.media.browse.MediaBrowserService");
        if (m5425b2 == null) {
            throw new IllegalStateException("Could not find any Service that handles android.intent.action.MEDIA_BUTTON or implements a media browser service.");
        }
        BroadcastReceiver.PendingResult goAsync = goAsync();
        Context applicationContext = context.getApplicationContext();
        C1033a c1033a = new C1033a(applicationContext, intent, goAsync);
        MediaBrowserCompat mediaBrowserCompat = new MediaBrowserCompat(applicationContext, m5425b2, c1033a, null);
        c1033a.m5428b(mediaBrowserCompat);
        mediaBrowserCompat.connect();
    }
}
