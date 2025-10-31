package com.jmfes.digitalpen;

import android.annotation.SuppressLint;
import android.app.KeyguardManager;
import android.app.Notification;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.IBinder;
import android.util.Log;

/* loaded from: classes.dex */
public class LockScreenService extends Service {

    /* renamed from: f */
    private KeyguardManager f10120f;

    /* renamed from: g */
    private KeyguardManager.KeyguardLock f10121g;

    /* renamed from: c */
    private final String f10119c = getClass().getName();

    /* renamed from: h */
    private C2294t f10122h = C2294t.m12374d();

    /* renamed from: i */
    private BroadcastReceiver f10123i = new C2111a();

    /* renamed from: com.jmfes.digitalpen.LockScreenService$a */
    class C2111a extends BroadcastReceiver {

        /* renamed from: a */
        String f10124a = "android.intent.action.SCREEN_ON";

        /* renamed from: b */
        String f10125b = "android.intent.action.SCREEN_OFF";

        C2111a() {
        }

        @Override // android.content.BroadcastReceiver
        @SuppressLint({"InvalidWakeLockTag"})
        public void onReceive(Context context, Intent intent) {
            String str;
            String str2;
            Log.d(LockScreenService.this.f10119c, "onReceive: start");
            if (!this.f10124a.equals(intent.getAction())) {
                if (this.f10125b.equals(intent.getAction())) {
                    str = LockScreenService.this.f10119c;
                    str2 = this.f10125b;
                }
                ((KeyguardManager) context.getSystemService("keyguard")).newKeyguardLock("").disableKeyguard();
                Intent intent2 = new Intent();
                intent2.setClass(context, LockScreenActivity.class);
                intent2.setFlags(268435456);
                context.startActivity(intent2);
            }
            str = LockScreenService.this.f10119c;
            str2 = this.f10124a;
            Log.e(str, str2);
            ((KeyguardManager) context.getSystemService("keyguard")).newKeyguardLock("").disableKeyguard();
            Intent intent22 = new Intent();
            intent22.setClass(context, LockScreenActivity.class);
            intent22.setFlags(268435456);
            context.startActivity(intent22);
        }
    }

    @SuppressLint({"NotificationId0"})
    /* renamed from: b */
    private void m11764b() {
        Notification notification = new Notification(R.mipmap.ic_launcher, null, 0L);
        notification.flags |= 2;
        notification.defaults = notification.defaults | 1 | 4;
        notification.ledARGB = -16776961;
        notification.ledOnMS = 5000;
        new Intent(this, (Class<?>) MainActivity.class);
        startForeground(0, notification);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        KeyguardManager keyguardManager = (KeyguardManager) getSystemService("keyguard");
        this.f10120f = keyguardManager;
        KeyguardManager.KeyguardLock newKeyguardLock = keyguardManager.newKeyguardLock("");
        this.f10121g = newKeyguardLock;
        newKeyguardLock.disableKeyguard();
    }

    @Override // android.app.Service
    public void onDestroy() {
        this.f10121g.reenableKeyguard();
        unregisterReceiver(this.f10123i);
        super.onDestroy();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i6, int i7) {
        super.onStartCommand(intent, i6, i7);
        Log.d(this.f10119c, "onStart: ");
        m11764b();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        intentFilter.setPriority(1000);
        registerReceiver(this.f10123i, intentFilter);
        return 1;
    }
}
