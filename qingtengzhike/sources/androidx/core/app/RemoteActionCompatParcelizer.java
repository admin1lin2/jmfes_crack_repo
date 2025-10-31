package androidx.core.app;

import android.app.PendingIntent;
import androidx.core.graphics.drawable.IconCompat;
import androidx.versionedparcelable.AbstractC1247a;

/* loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(AbstractC1247a abstractC1247a) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        remoteActionCompat.f3068a = (IconCompat) abstractC1247a.m7141v(remoteActionCompat.f3068a, 1);
        remoteActionCompat.f3069b = abstractC1247a.m7131l(remoteActionCompat.f3069b, 2);
        remoteActionCompat.f3070c = abstractC1247a.m7131l(remoteActionCompat.f3070c, 3);
        remoteActionCompat.f3071d = (PendingIntent) abstractC1247a.m7137r(remoteActionCompat.f3071d, 4);
        remoteActionCompat.f3072e = abstractC1247a.m7127h(remoteActionCompat.f3072e, 5);
        remoteActionCompat.f3073f = abstractC1247a.m7127h(remoteActionCompat.f3073f, 6);
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, AbstractC1247a abstractC1247a) {
        abstractC1247a.m7143x(false, false);
        abstractC1247a.m7122M(remoteActionCompat.f3068a, 1);
        abstractC1247a.m7113D(remoteActionCompat.f3069b, 2);
        abstractC1247a.m7113D(remoteActionCompat.f3070c, 3);
        abstractC1247a.m7117H(remoteActionCompat.f3071d, 4);
        abstractC1247a.m7145z(remoteActionCompat.f3072e, 5);
        abstractC1247a.m7145z(remoteActionCompat.f3073f, 6);
    }
}
