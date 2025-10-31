package androidx.media;

import android.content.Context;
import android.media.browse.MediaBrowser;
import android.os.Parcel;
import android.service.media.MediaBrowserService;
import androidx.media.C1024b;

/* renamed from: androidx.media.c */
/* loaded from: classes.dex */
class C1025c {

    /* renamed from: androidx.media.c$a */
    static class a extends C1024b.b {
        a(Context context, b bVar) {
            super(context, bVar);
        }

        @Override // android.service.media.MediaBrowserService
        public void onLoadItem(String str, MediaBrowserService.Result<MediaBrowser.MediaItem> result) {
            ((b) this.f4498c).mo5391c(str, new C1024b.c<>(result));
        }
    }

    /* renamed from: androidx.media.c$b */
    public interface b extends C1024b.d {
        /* renamed from: c */
        void mo5391c(String str, C1024b.c<Parcel> cVar);
    }

    /* renamed from: a */
    public static Object m5419a(Context context, b bVar) {
        return new a(context, bVar);
    }
}
