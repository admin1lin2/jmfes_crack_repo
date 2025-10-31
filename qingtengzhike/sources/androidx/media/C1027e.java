package androidx.media;

import android.media.session.MediaSessionManager;
import android.os.Build;

/* renamed from: androidx.media.e */
/* loaded from: classes.dex */
public final class C1027e {

    /* renamed from: a */
    InterfaceC1028f f4502a;

    public C1027e(MediaSessionManager.RemoteUserInfo remoteUserInfo) {
        this.f4502a = new C1030h(remoteUserInfo);
    }

    public C1027e(String str, int i6, int i7) {
        this.f4502a = Build.VERSION.SDK_INT >= 28 ? new C1030h(str, i6, i7) : new C1031i(str, i6, i7);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1027e) {
            return this.f4502a.equals(((C1027e) obj).f4502a);
        }
        return false;
    }

    public int hashCode() {
        return this.f4502a.hashCode();
    }
}
