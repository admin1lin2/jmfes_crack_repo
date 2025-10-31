package androidx.appcompat.app;

import android.annotation.SuppressLint;
import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.util.Log;
import androidx.core.content.C0508g;
import java.util.Calendar;

/* renamed from: androidx.appcompat.app.p */
/* loaded from: classes.dex */
class C0145p {

    /* renamed from: d */
    private static C0145p f498d;

    /* renamed from: a */
    private final Context f499a;

    /* renamed from: b */
    private final LocationManager f500b;

    /* renamed from: c */
    private final a f501c = new a();

    /* renamed from: androidx.appcompat.app.p$a */
    private static class a {

        /* renamed from: a */
        boolean f502a;

        /* renamed from: b */
        long f503b;

        /* renamed from: c */
        long f504c;

        /* renamed from: d */
        long f505d;

        /* renamed from: e */
        long f506e;

        /* renamed from: f */
        long f507f;

        a() {
        }
    }

    C0145p(Context context, LocationManager locationManager) {
        this.f499a = context;
        this.f500b = locationManager;
    }

    /* renamed from: a */
    static C0145p m514a(Context context) {
        if (f498d == null) {
            Context applicationContext = context.getApplicationContext();
            f498d = new C0145p(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
        }
        return f498d;
    }

    @SuppressLint({"MissingPermission"})
    /* renamed from: b */
    private Location m515b() {
        Location m516c = C0508g.m2923b(this.f499a, "android.permission.ACCESS_COARSE_LOCATION") == 0 ? m516c("network") : null;
        Location m516c2 = C0508g.m2923b(this.f499a, "android.permission.ACCESS_FINE_LOCATION") == 0 ? m516c("gps") : null;
        return (m516c2 == null || m516c == null) ? m516c2 != null ? m516c2 : m516c : m516c2.getTime() > m516c.getTime() ? m516c2 : m516c;
    }

    /* renamed from: c */
    private Location m516c(String str) {
        try {
            if (this.f500b.isProviderEnabled(str)) {
                return this.f500b.getLastKnownLocation(str);
            }
            return null;
        } catch (Exception e6) {
            Log.d("TwilightManager", "Failed to get last known location", e6);
            return null;
        }
    }

    /* renamed from: e */
    private boolean m517e() {
        return this.f501c.f507f > System.currentTimeMillis();
    }

    /* renamed from: f */
    private void m518f(Location location) {
        long j6;
        a aVar = this.f501c;
        long currentTimeMillis = System.currentTimeMillis();
        C0144o m512b = C0144o.m512b();
        m512b.m513a(currentTimeMillis - 86400000, location.getLatitude(), location.getLongitude());
        long j7 = m512b.f495a;
        m512b.m513a(currentTimeMillis, location.getLatitude(), location.getLongitude());
        boolean z5 = m512b.f497c == 1;
        long j8 = m512b.f496b;
        long j9 = m512b.f495a;
        boolean z6 = z5;
        m512b.m513a(86400000 + currentTimeMillis, location.getLatitude(), location.getLongitude());
        long j10 = m512b.f496b;
        if (j8 == -1 || j9 == -1) {
            j6 = 43200000 + currentTimeMillis;
        } else {
            j6 = (currentTimeMillis > j9 ? 0 + j10 : currentTimeMillis > j8 ? 0 + j9 : 0 + j8) + 60000;
        }
        aVar.f502a = z6;
        aVar.f503b = j7;
        aVar.f504c = j8;
        aVar.f505d = j9;
        aVar.f506e = j10;
        aVar.f507f = j6;
    }

    /* renamed from: d */
    boolean m519d() {
        a aVar = this.f501c;
        if (m517e()) {
            return aVar.f502a;
        }
        Location m515b = m515b();
        if (m515b != null) {
            m518f(m515b);
            return aVar.f502a;
        }
        Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
        int i6 = Calendar.getInstance().get(11);
        return i6 < 6 || i6 >= 22;
    }
}
