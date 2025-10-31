package p133t1;

import android.content.Context;
import android.util.Log;
import androidx.core.content.C0502a;
import p133t1.InterfaceC3353a;

/* renamed from: t1.d */
/* loaded from: classes.dex */
public class C3356d implements InterfaceC3354b {
    @Override // p133t1.InterfaceC3354b
    /* renamed from: a */
    public InterfaceC3353a mo16853a(Context context, InterfaceC3353a.a aVar) {
        boolean z5 = C0502a.m2896a(context, "android.permission.ACCESS_NETWORK_STATE") == 0;
        if (Log.isLoggable("ConnectivityMonitor", 3)) {
            Log.d("ConnectivityMonitor", z5 ? "ACCESS_NETWORK_STATE permission granted, registering connectivity monitor" : "ACCESS_NETWORK_STATE permission missing, cannot register connectivity monitor");
        }
        return z5 ? new C3355c(context, aVar) : new C3359g();
    }
}
