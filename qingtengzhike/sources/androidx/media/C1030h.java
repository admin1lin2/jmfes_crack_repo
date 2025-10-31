package androidx.media;

import android.media.session.MediaSessionManager;
import androidx.core.util.C0617c;

/* renamed from: androidx.media.h */
/* loaded from: classes.dex */
final class C1030h implements InterfaceC1028f {

    /* renamed from: a */
    final MediaSessionManager.RemoteUserInfo f4503a;

    C1030h(MediaSessionManager.RemoteUserInfo remoteUserInfo) {
        this.f4503a = remoteUserInfo;
    }

    C1030h(String str, int i6, int i7) {
        this.f4503a = new MediaSessionManager.RemoteUserInfo(str, i6, i7);
    }

    public boolean equals(Object obj) {
        boolean equals;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1030h)) {
            return false;
        }
        equals = this.f4503a.equals(((C1030h) obj).f4503a);
        return equals;
    }

    public int hashCode() {
        return C0617c.m3350b(this.f4503a);
    }
}
