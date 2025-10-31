package p080l1;

import android.os.ParcelFileDescriptor;
import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.InterfaceC1400d;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import p045g1.C2470d;
import p080l1.InterfaceC2924n;
import p163y1.C3487b;

/* renamed from: l1.f */
/* loaded from: classes.dex */
public class C2916f<Data> implements InterfaceC2924n<File, Data> {

    /* renamed from: a */
    private final d<Data> f12783a;

    /* renamed from: l1.f$a */
    public static class a<Data> implements InterfaceC2925o<File, Data> {

        /* renamed from: a */
        private final d<Data> f12784a;

        public a(d<Data> dVar) {
            this.f12784a = dVar;
        }

        @Override // p080l1.InterfaceC2925o
        /* renamed from: a */
        public final InterfaceC2924n<File, Data> mo14972a(C2928r c2928r) {
            return new C2916f(this.f12784a);
        }
    }

    /* renamed from: l1.f$b */
    public static class b extends a<ParcelFileDescriptor> {

        /* renamed from: l1.f$b$a */
        class a implements d<ParcelFileDescriptor> {
            a() {
            }

            @Override // p080l1.C2916f.d
            /* renamed from: a */
            public Class<ParcelFileDescriptor> mo14989a() {
                return ParcelFileDescriptor.class;
            }

            @Override // p080l1.C2916f.d
            /* renamed from: d, reason: merged with bridge method [inline-methods] */
            public void mo14990b(ParcelFileDescriptor parcelFileDescriptor) {
                parcelFileDescriptor.close();
            }

            @Override // p080l1.C2916f.d
            /* renamed from: e, reason: merged with bridge method [inline-methods] */
            public ParcelFileDescriptor mo14991c(File file) {
                return ParcelFileDescriptor.open(file, 268435456);
            }
        }

        public b() {
            super(new a());
        }
    }

    /* renamed from: l1.f$c */
    private static final class c<Data> implements InterfaceC1400d<Data> {

        /* renamed from: c */
        private final File f12785c;

        /* renamed from: f */
        private final d<Data> f12786f;

        /* renamed from: g */
        private Data f12787g;

        c(File file, d<Data> dVar) {
            this.f12785c = file;
            this.f12786f = dVar;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC1400d
        /* renamed from: a */
        public Class<Data> mo7734a() {
            return this.f12786f.mo14989a();
        }

        @Override // com.bumptech.glide.load.data.InterfaceC1400d
        /* renamed from: b */
        public void mo7739b() {
            Data data = this.f12787g;
            if (data != null) {
                try {
                    this.f12786f.mo14990b(data);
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

        /* JADX WARN: Type inference failed for: r3v3, types: [Data, java.lang.Object] */
        @Override // com.bumptech.glide.load.data.InterfaceC1400d
        /* renamed from: f */
        public void mo7743f(Priority priority, InterfaceC1400d.a<? super Data> aVar) {
            try {
                Data mo14991c = this.f12786f.mo14991c(this.f12785c);
                this.f12787g = mo14991c;
                aVar.mo7748d(mo14991c);
            } catch (FileNotFoundException e6) {
                if (Log.isLoggable("FileLoader", 3)) {
                    Log.d("FileLoader", "Failed to open file", e6);
                }
                aVar.mo7747c(e6);
            }
        }
    }

    /* renamed from: l1.f$d */
    public interface d<Data> {
        /* renamed from: a */
        Class<Data> mo14989a();

        /* renamed from: b */
        void mo14990b(Data data);

        /* renamed from: c */
        Data mo14991c(File file);
    }

    /* renamed from: l1.f$e */
    public static class e extends a<InputStream> {

        /* renamed from: l1.f$e$a */
        class a implements d<InputStream> {
            a() {
            }

            @Override // p080l1.C2916f.d
            /* renamed from: a */
            public Class<InputStream> mo14989a() {
                return InputStream.class;
            }

            @Override // p080l1.C2916f.d
            /* renamed from: d, reason: merged with bridge method [inline-methods] */
            public void mo14990b(InputStream inputStream) {
                inputStream.close();
            }

            @Override // p080l1.C2916f.d
            /* renamed from: e, reason: merged with bridge method [inline-methods] */
            public InputStream mo14991c(File file) {
                return new FileInputStream(file);
            }
        }

        public e() {
            super(new a());
        }
    }

    public C2916f(d<Data> dVar) {
        this.f12783a = dVar;
    }

    @Override // p080l1.InterfaceC2924n
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC2924n.a<Data> mo14967a(File file, int i6, int i7, C2470d c2470d) {
        return new InterfaceC2924n.a<>(new C3487b(file), new c(file, this.f12783a));
    }

    @Override // p080l1.InterfaceC2924n
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo14968b(File file) {
        return true;
    }
}
