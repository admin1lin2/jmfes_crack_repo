package p133t1;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.util.Log;
import p133t1.InterfaceC3353a;
import p169z1.C3505j;

/* renamed from: t1.c */
/* loaded from: classes.dex */
final class C3355c implements InterfaceC3353a {

    /* renamed from: c */
    private final Context f14281c;

    /* renamed from: f */
    final InterfaceC3353a.a f14282f;

    /* renamed from: g */
    boolean f14283g;

    /* renamed from: h */
    private boolean f14284h;

    /* renamed from: i */
    private final BroadcastReceiver f14285i = new a();

    /* renamed from: t1.c$a */
    class a extends BroadcastReceiver {
        a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            C3355c c3355c = C3355c.this;
            boolean z5 = c3355c.f14283g;
            c3355c.f14283g = c3355c.m16856k(context);
            if (z5 != C3355c.this.f14283g) {
                if (Log.isLoggable("ConnectivityMonitor", 3)) {
                    Log.d("ConnectivityMonitor", "connectivity changed, isConnected: " + C3355c.this.f14283g);
                }
                C3355c c3355c2 = C3355c.this;
                c3355c2.f14282f.mo7712a(c3355c2.f14283g);
            }
        }
    }

    C3355c(Context context, InterfaceC3353a.a aVar) {
        this.f14281c = context.getApplicationContext();
        this.f14282f = aVar;
    }

    /* renamed from: l */
    private void m16854l() {
        if (this.f14284h) {
            return;
        }
        this.f14283g = m16856k(this.f14281c);
        try {
            this.f14281c.registerReceiver(this.f14285i, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
            this.f14284h = true;
        } catch (SecurityException e6) {
            if (Log.isLoggable("ConnectivityMonitor", 5)) {
                Log.w("ConnectivityMonitor", "Failed to register", e6);
            }
        }
    }

    /* renamed from: m */
    private void m16855m() {
        if (this.f14284h) {
            this.f14281c.unregisterReceiver(this.f14285i);
            this.f14284h = false;
        }
    }

    @Override // p133t1.InterfaceC3358f
    /* renamed from: b */
    public void mo7697b() {
        m16854l();
    }

    @Override // p133t1.InterfaceC3358f
    /* renamed from: j */
    public void mo7698j() {
    }

    @SuppressLint({"MissingPermission"})
    /* renamed from: k */
    boolean m16856k(Context context) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) C3505j.m17337d((ConnectivityManager) context.getSystemService("connectivity"))).getActiveNetworkInfo();
            return activeNetworkInfo != null && activeNetworkInfo.isConnected();
        } catch (RuntimeException e6) {
            if (Log.isLoggable("ConnectivityMonitor", 5)) {
                Log.w("ConnectivityMonitor", "Failed to determine connectivity status when connectivity changed", e6);
            }
            return true;
        }
    }

    @Override // p133t1.InterfaceC3358f
    public void onStop() {
        m16855m();
    }
}
