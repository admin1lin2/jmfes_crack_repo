package com.jmfes.digitalpen;

import android.util.Log;
import com.google.gson.C1906d;
import java.io.IOException;
import java.util.HashMap;
import okhttp3.AbstractC3118z;
import okhttp3.C3075a0;
import okhttp3.C3115w;
import okhttp3.C3116x;
import okhttp3.C3117y;
import okhttp3.InterfaceC3081e;
import okhttp3.InterfaceC3082f;

/* renamed from: com.jmfes.digitalpen.c0 */
/* loaded from: classes.dex */
public class C2261c0 {

    /* renamed from: a */
    public static final C3115w f10914a = C3115w.m15887e("application/json; charset=utf-8");

    /* renamed from: b */
    static final C3116x f10915b = new C3116x();

    /* renamed from: com.jmfes.digitalpen.c0$a */
    class a implements InterfaceC3082f {
        a() {
        }

        @Override // okhttp3.InterfaceC3082f
        /* renamed from: a */
        public void mo11529a(InterfaceC3081e interfaceC3081e, C3075a0 c3075a0) {
        }

        @Override // okhttp3.InterfaceC3082f
        /* renamed from: b */
        public void mo11530b(InterfaceC3081e interfaceC3081e, IOException iOException) {
        }
    }

    /* renamed from: a */
    public static void m12264a(String str, String str2, String str3, String str4) {
        try {
            Log.i("LogUtils", "current thread is " + Thread.currentThread().getName());
            C1906d c1906d = new C1906d();
            HashMap hashMap = new HashMap();
            hashMap.put("maincode", str);
            hashMap.put("serialNumber", str2);
            hashMap.put("tag", str3);
            hashMap.put("content", str4);
            f10915b.m15917u(new C3117y.a().m15971h("https://www.jmfes.com//api/setDeviceLog").m15964a("Authorization", "bearer ").m15969f(AbstractC3118z.m15973c(c1906d.m11022r(hashMap), f10914a)).m15965b()).mo15439f(new a());
        } catch (Exception unused) {
        }
    }
}
