package p052h1;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import android.util.Log;
import com.bumptech.glide.ComponentCallbacks2C1388b;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.C1403g;
import com.bumptech.glide.load.data.InterfaceC1400d;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: h1.c */
/* loaded from: classes.dex */
public class C2494c implements InterfaceC1400d<InputStream> {

    /* renamed from: c */
    private final Uri f11906c;

    /* renamed from: f */
    private final C2496e f11907f;

    /* renamed from: g */
    private InputStream f11908g;

    /* renamed from: h1.c$a */
    static class a implements InterfaceC2495d {

        /* renamed from: b */
        private static final String[] f11909b = {"_data"};

        /* renamed from: a */
        private final ContentResolver f11910a;

        a(ContentResolver contentResolver) {
            this.f11910a = contentResolver;
        }

        @Override // p052h1.InterfaceC2495d
        /* renamed from: a */
        public Cursor mo13363a(Uri uri) {
            return this.f11910a.query(MediaStore.Images.Thumbnails.EXTERNAL_CONTENT_URI, f11909b, "kind = 1 AND image_id = ?", new String[]{uri.getLastPathSegment()}, null);
        }
    }

    /* renamed from: h1.c$b */
    static class b implements InterfaceC2495d {

        /* renamed from: b */
        private static final String[] f11911b = {"_data"};

        /* renamed from: a */
        private final ContentResolver f11912a;

        b(ContentResolver contentResolver) {
            this.f11912a = contentResolver;
        }

        @Override // p052h1.InterfaceC2495d
        /* renamed from: a */
        public Cursor mo13363a(Uri uri) {
            return this.f11912a.query(MediaStore.Video.Thumbnails.EXTERNAL_CONTENT_URI, f11911b, "kind = 1 AND video_id = ?", new String[]{uri.getLastPathSegment()}, null);
        }
    }

    C2494c(Uri uri, C2496e c2496e) {
        this.f11906c = uri;
        this.f11907f = c2496e;
    }

    /* renamed from: c */
    private static C2494c m13359c(Context context, Uri uri, InterfaceC2495d interfaceC2495d) {
        return new C2494c(uri, new C2496e(ComponentCallbacks2C1388b.m7647c(context).m7660j().m7634g(), interfaceC2495d, ComponentCallbacks2C1388b.m7647c(context).m7655e(), context.getContentResolver()));
    }

    /* renamed from: d */
    public static C2494c m13360d(Context context, Uri uri) {
        return m13359c(context, uri, new a(context.getContentResolver()));
    }

    /* renamed from: g */
    public static C2494c m13361g(Context context, Uri uri) {
        return m13359c(context, uri, new b(context.getContentResolver()));
    }

    /* renamed from: h */
    private InputStream m13362h() {
        InputStream m13367d = this.f11907f.m13367d(this.f11906c);
        int m13366a = m13367d != null ? this.f11907f.m13366a(this.f11906c) : -1;
        return m13366a != -1 ? new C1403g(m13367d, m13366a) : m13367d;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC1400d
    /* renamed from: a */
    public Class<InputStream> mo7734a() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC1400d
    /* renamed from: b */
    public void mo7739b() {
        InputStream inputStream = this.f11908g;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    @Override // com.bumptech.glide.load.data.InterfaceC1400d
    public void cancel() {
    }

    @Override // com.bumptech.glide.load.data.InterfaceC1400d
    /* renamed from: e */
    public DataSource mo7742e() {
        return DataSource.LOCAL;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC1400d
    /* renamed from: f */
    public void mo7743f(Priority priority, InterfaceC1400d.a<? super InputStream> aVar) {
        try {
            InputStream m13362h = m13362h();
            this.f11908g = m13362h;
            aVar.mo7748d(m13362h);
        } catch (FileNotFoundException e6) {
            if (Log.isLoggable("MediaStoreThumbFetcher", 3)) {
                Log.d("MediaStoreThumbFetcher", "Failed to find thumbnail file", e6);
            }
            aVar.mo7747c(e6);
        }
    }
}
