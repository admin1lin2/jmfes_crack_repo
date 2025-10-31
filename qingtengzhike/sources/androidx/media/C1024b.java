package androidx.media;

import android.content.Context;
import android.content.Intent;
import android.media.browse.MediaBrowser;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.service.media.MediaBrowserService;
import android.support.v4.media.session.MediaSessionCompat;
import java.util.ArrayList;
import java.util.List;

/* renamed from: androidx.media.b */
/* loaded from: classes.dex */
class C1024b {

    /* renamed from: androidx.media.b$a */
    static class a {

        /* renamed from: a */
        final String f4496a;

        /* renamed from: b */
        final Bundle f4497b;
    }

    /* renamed from: androidx.media.b$b */
    static class b extends MediaBrowserService {

        /* renamed from: c */
        final d f4498c;

        b(Context context, d dVar) {
            attachBaseContext(context);
            this.f4498c = dVar;
        }

        @Override // android.service.media.MediaBrowserService
        public MediaBrowserService.BrowserRoot onGetRoot(String str, int i6, Bundle bundle) {
            MediaSessionCompat.ensureClassLoader(bundle);
            a mo5389f = this.f4498c.mo5389f(str, i6, bundle == null ? null : new Bundle(bundle));
            if (mo5389f == null) {
                return null;
            }
            return new MediaBrowserService.BrowserRoot(mo5389f.f4496a, mo5389f.f4497b);
        }

        @Override // android.service.media.MediaBrowserService
        public void onLoadChildren(String str, MediaBrowserService.Result<List<MediaBrowser.MediaItem>> result) {
            this.f4498c.mo5388b(str, new c<>(result));
        }
    }

    /* renamed from: androidx.media.b$c */
    static class c<T> {

        /* renamed from: a */
        MediaBrowserService.Result f4499a;

        c(MediaBrowserService.Result result) {
            this.f4499a = result;
        }

        /* renamed from: a */
        List<MediaBrowser.MediaItem> m5417a(List<Parcel> list) {
            if (list == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (Parcel parcel : list) {
                parcel.setDataPosition(0);
                arrayList.add(MediaBrowser.MediaItem.CREATOR.createFromParcel(parcel));
                parcel.recycle();
            }
            return arrayList;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: b */
        public void m5418b(T t5) {
            if (t5 instanceof List) {
                this.f4499a.sendResult(m5417a((List) t5));
                return;
            }
            if (!(t5 instanceof Parcel)) {
                this.f4499a.sendResult(null);
                return;
            }
            Parcel parcel = (Parcel) t5;
            parcel.setDataPosition(0);
            this.f4499a.sendResult(MediaBrowser.MediaItem.CREATOR.createFromParcel(parcel));
            parcel.recycle();
        }
    }

    /* renamed from: androidx.media.b$d */
    public interface d {
        /* renamed from: b */
        void mo5388b(String str, c<List<Parcel>> cVar);

        /* renamed from: f */
        a mo5389f(String str, int i6, Bundle bundle);
    }

    /* renamed from: a */
    public static Object m5414a(Context context, d dVar) {
        return new b(context, dVar);
    }

    /* renamed from: b */
    public static IBinder m5415b(Object obj, Intent intent) {
        return ((MediaBrowserService) obj).onBind(intent);
    }

    /* renamed from: c */
    public static void m5416c(Object obj) {
        ((MediaBrowserService) obj).onCreate();
    }
}
