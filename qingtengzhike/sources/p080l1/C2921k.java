package p080l1;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.InterfaceC1400d;
import java.io.File;
import java.io.FileNotFoundException;
import p045g1.C2470d;
import p052h1.C2493b;
import p080l1.InterfaceC2924n;
import p163y1.C3487b;

/* renamed from: l1.k */
/* loaded from: classes.dex */
public final class C2921k implements InterfaceC2924n<Uri, File> {

    /* renamed from: a */
    private final Context f12805a;

    /* renamed from: l1.k$a */
    public static final class a implements InterfaceC2925o<Uri, File> {

        /* renamed from: a */
        private final Context f12806a;

        public a(Context context) {
            this.f12806a = context;
        }

        @Override // p080l1.InterfaceC2925o
        /* renamed from: a */
        public InterfaceC2924n<Uri, File> mo14972a(C2928r c2928r) {
            return new C2921k(this.f12806a);
        }
    }

    /* renamed from: l1.k$b */
    private static class b implements InterfaceC1400d<File> {

        /* renamed from: g */
        private static final String[] f12807g = {"_data"};

        /* renamed from: c */
        private final Context f12808c;

        /* renamed from: f */
        private final Uri f12809f;

        b(Context context, Uri uri) {
            this.f12808c = context;
            this.f12809f = uri;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC1400d
        /* renamed from: a */
        public Class<File> mo7734a() {
            return File.class;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC1400d
        /* renamed from: b */
        public void mo7739b() {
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
        public void mo7743f(Priority priority, InterfaceC1400d.a<? super File> aVar) {
            Cursor query = this.f12808c.getContentResolver().query(this.f12809f, f12807g, null, null, null);
            if (query != null) {
                try {
                    r0 = query.moveToFirst() ? query.getString(query.getColumnIndexOrThrow("_data")) : null;
                } finally {
                    query.close();
                }
            }
            if (!TextUtils.isEmpty(r0)) {
                aVar.mo7748d(new File(r0));
                return;
            }
            aVar.mo7747c(new FileNotFoundException("Failed to find file path for: " + this.f12809f));
        }
    }

    public C2921k(Context context) {
        this.f12805a = context;
    }

    @Override // p080l1.InterfaceC2924n
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC2924n.a<File> mo14967a(Uri uri, int i6, int i7, C2470d c2470d) {
        return new InterfaceC2924n.a<>(new C3487b(uri), new b(this.f12805a, uri));
    }

    @Override // p080l1.InterfaceC2924n
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo14968b(Uri uri) {
        return C2493b.m13355b(uri);
    }
}
