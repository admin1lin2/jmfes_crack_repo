package p087m1;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.InterfaceC1400d;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;
import p045g1.C2470d;
import p052h1.C2493b;
import p080l1.C2928r;
import p080l1.InterfaceC2924n;
import p080l1.InterfaceC2925o;
import p163y1.C3487b;

/* renamed from: m1.d */
/* loaded from: classes.dex */
public final class C2963d<DataT> implements InterfaceC2924n<Uri, DataT> {

    /* renamed from: a */
    private final Context f13045a;

    /* renamed from: b */
    private final InterfaceC2924n<File, DataT> f13046b;

    /* renamed from: c */
    private final InterfaceC2924n<Uri, DataT> f13047c;

    /* renamed from: d */
    private final Class<DataT> f13048d;

    /* renamed from: m1.d$a */
    private static abstract class a<DataT> implements InterfaceC2925o<Uri, DataT> {

        /* renamed from: a */
        private final Context f13049a;

        /* renamed from: b */
        private final Class<DataT> f13050b;

        a(Context context, Class<DataT> cls) {
            this.f13049a = context;
            this.f13050b = cls;
        }

        @Override // p080l1.InterfaceC2925o
        /* renamed from: a */
        public final InterfaceC2924n<Uri, DataT> mo14972a(C2928r c2928r) {
            return new C2963d(this.f13049a, c2928r.m15031d(File.class, this.f13050b), c2928r.m15031d(Uri.class, this.f13050b), this.f13050b);
        }
    }

    /* renamed from: m1.d$b */
    public static final class b extends a<ParcelFileDescriptor> {
        public b(Context context) {
            super(context, ParcelFileDescriptor.class);
        }
    }

    /* renamed from: m1.d$c */
    public static final class c extends a<InputStream> {
        public c(Context context) {
            super(context, InputStream.class);
        }
    }

    /* renamed from: m1.d$d */
    private static final class d<DataT> implements InterfaceC1400d<DataT> {

        /* renamed from: o */
        private static final String[] f13051o = {"_data"};

        /* renamed from: c */
        private final Context f13052c;

        /* renamed from: f */
        private final InterfaceC2924n<File, DataT> f13053f;

        /* renamed from: g */
        private final InterfaceC2924n<Uri, DataT> f13054g;

        /* renamed from: h */
        private final Uri f13055h;

        /* renamed from: i */
        private final int f13056i;

        /* renamed from: j */
        private final int f13057j;

        /* renamed from: k */
        private final C2470d f13058k;

        /* renamed from: l */
        private final Class<DataT> f13059l;

        /* renamed from: m */
        private volatile boolean f13060m;

        /* renamed from: n */
        private volatile InterfaceC1400d<DataT> f13061n;

        d(Context context, InterfaceC2924n<File, DataT> interfaceC2924n, InterfaceC2924n<Uri, DataT> interfaceC2924n2, Uri uri, int i6, int i7, C2470d c2470d, Class<DataT> cls) {
            this.f13052c = context.getApplicationContext();
            this.f13053f = interfaceC2924n;
            this.f13054g = interfaceC2924n2;
            this.f13055h = uri;
            this.f13056i = i6;
            this.f13057j = i7;
            this.f13058k = c2470d;
            this.f13059l = cls;
        }

        /* renamed from: c */
        private InterfaceC2924n.a<DataT> m15198c() {
            boolean isExternalStorageLegacy;
            isExternalStorageLegacy = Environment.isExternalStorageLegacy();
            if (isExternalStorageLegacy) {
                return this.f13053f.mo14967a(m15201h(this.f13055h), this.f13056i, this.f13057j, this.f13058k);
            }
            return this.f13054g.mo14967a(m15200g() ? MediaStore.setRequireOriginal(this.f13055h) : this.f13055h, this.f13056i, this.f13057j, this.f13058k);
        }

        /* renamed from: d */
        private InterfaceC1400d<DataT> m15199d() {
            InterfaceC2924n.a<DataT> m15198c = m15198c();
            if (m15198c != null) {
                return m15198c.f12818c;
            }
            return null;
        }

        /* renamed from: g */
        private boolean m15200g() {
            int checkSelfPermission;
            checkSelfPermission = this.f13052c.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION");
            return checkSelfPermission == 0;
        }

        /* renamed from: h */
        private File m15201h(Uri uri) {
            Cursor cursor = null;
            try {
                Cursor query = this.f13052c.getContentResolver().query(uri, f13051o, null, null, null);
                if (query == null || !query.moveToFirst()) {
                    throw new FileNotFoundException("Failed to media store entry for: " + uri);
                }
                String string = query.getString(query.getColumnIndexOrThrow("_data"));
                if (!TextUtils.isEmpty(string)) {
                    File file = new File(string);
                    query.close();
                    return file;
                }
                throw new FileNotFoundException("File path was empty in media store for: " + uri);
            } catch (Throwable th) {
                if (0 != 0) {
                    cursor.close();
                }
                throw th;
            }
        }

        @Override // com.bumptech.glide.load.data.InterfaceC1400d
        /* renamed from: a */
        public Class<DataT> mo7734a() {
            return this.f13059l;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC1400d
        /* renamed from: b */
        public void mo7739b() {
            InterfaceC1400d<DataT> interfaceC1400d = this.f13061n;
            if (interfaceC1400d != null) {
                interfaceC1400d.mo7739b();
            }
        }

        @Override // com.bumptech.glide.load.data.InterfaceC1400d
        public void cancel() {
            this.f13060m = true;
            InterfaceC1400d<DataT> interfaceC1400d = this.f13061n;
            if (interfaceC1400d != null) {
                interfaceC1400d.cancel();
            }
        }

        @Override // com.bumptech.glide.load.data.InterfaceC1400d
        /* renamed from: e */
        public DataSource mo7742e() {
            return DataSource.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC1400d
        /* renamed from: f */
        public void mo7743f(Priority priority, InterfaceC1400d.a<? super DataT> aVar) {
            try {
                InterfaceC1400d<DataT> m15199d = m15199d();
                if (m15199d == null) {
                    aVar.mo7747c(new IllegalArgumentException("Failed to build fetcher for: " + this.f13055h));
                    return;
                }
                this.f13061n = m15199d;
                if (this.f13060m) {
                    cancel();
                } else {
                    m15199d.mo7743f(priority, aVar);
                }
            } catch (FileNotFoundException e6) {
                aVar.mo7747c(e6);
            }
        }
    }

    C2963d(Context context, InterfaceC2924n<File, DataT> interfaceC2924n, InterfaceC2924n<Uri, DataT> interfaceC2924n2, Class<DataT> cls) {
        this.f13045a = context.getApplicationContext();
        this.f13046b = interfaceC2924n;
        this.f13047c = interfaceC2924n2;
        this.f13048d = cls;
    }

    @Override // p080l1.InterfaceC2924n
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC2924n.a<DataT> mo14967a(Uri uri, int i6, int i7, C2470d c2470d) {
        return new InterfaceC2924n.a<>(new C3487b(uri), new d(this.f13045a, this.f13046b, this.f13047c, uri, i6, i7, c2470d, this.f13048d));
    }

    @Override // p080l1.InterfaceC2924n
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo14968b(Uri uri) {
        return Build.VERSION.SDK_INT >= 29 && C2493b.m13355b(uri);
    }
}
