package androidx.media;

import android.content.Context;
import android.media.browse.MediaBrowser;
import android.os.Bundle;
import android.os.Parcel;
import android.service.media.MediaBrowserService;
import android.support.v4.media.session.MediaSessionCompat;
import android.util.Log;
import androidx.media.C1025c;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

/* renamed from: androidx.media.d */
/* loaded from: classes.dex */
class C1026d {

    /* renamed from: a */
    static Field f4500a;

    /* renamed from: androidx.media.d$a */
    static class a extends C1025c.a {
        a(Context context, c cVar) {
            super(context, cVar);
        }

        @Override // android.service.media.MediaBrowserService
        public void onLoadChildren(String str, MediaBrowserService.Result<List<MediaBrowser.MediaItem>> result, Bundle bundle) {
            MediaSessionCompat.ensureClassLoader(bundle);
            ((c) this.f4498c).mo5393e(str, new b(result), bundle);
        }
    }

    /* renamed from: androidx.media.d$b */
    static class b {

        /* renamed from: a */
        MediaBrowserService.Result f4501a;

        b(MediaBrowserService.Result result) {
            this.f4501a = result;
        }

        /* renamed from: a */
        List<MediaBrowser.MediaItem> m5421a(List<Parcel> list) {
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

        /* renamed from: b */
        public void m5422b(List<Parcel> list, int i6) {
            try {
                C1026d.f4500a.setInt(this.f4501a, i6);
            } catch (IllegalAccessException e6) {
                Log.w("MBSCompatApi26", e6);
            }
            this.f4501a.sendResult(m5421a(list));
        }
    }

    /* renamed from: androidx.media.d$c */
    public interface c extends C1025c.b {
        /* renamed from: e */
        void mo5393e(String str, b bVar, Bundle bundle);
    }

    static {
        try {
            Field declaredField = MediaBrowserService.Result.class.getDeclaredField("mFlags");
            f4500a = declaredField;
            declaredField.setAccessible(true);
        } catch (NoSuchFieldException e6) {
            Log.w("MBSCompatApi26", e6);
        }
    }

    /* renamed from: a */
    public static Object m5420a(Context context, c cVar) {
        return new a(context, cVar);
    }
}
