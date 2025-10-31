package p080l1;

import android.util.Base64;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.InterfaceC1400d;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import p045g1.C2470d;
import p080l1.InterfaceC2924n;
import p163y1.C3487b;

/* renamed from: l1.e */
/* loaded from: classes.dex */
public final class C2915e<Model, Data> implements InterfaceC2924n<Model, Data> {

    /* renamed from: a */
    private final a<Data> f12777a;

    /* renamed from: l1.e$a */
    public interface a<Data> {
        /* renamed from: a */
        Class<Data> mo14982a();

        /* renamed from: b */
        void mo14983b(Data data);

        /* renamed from: c */
        Data mo14984c(String str);
    }

    /* renamed from: l1.e$b */
    private static final class b<Data> implements InterfaceC1400d<Data> {

        /* renamed from: c */
        private final String f12778c;

        /* renamed from: f */
        private final a<Data> f12779f;

        /* renamed from: g */
        private Data f12780g;

        b(String str, a<Data> aVar) {
            this.f12778c = str;
            this.f12779f = aVar;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC1400d
        /* renamed from: a */
        public Class<Data> mo7734a() {
            return this.f12779f.mo14982a();
        }

        @Override // com.bumptech.glide.load.data.InterfaceC1400d
        /* renamed from: b */
        public void mo7739b() {
            try {
                this.f12779f.mo14983b(this.f12780g);
            } catch (IOException unused) {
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

        /* JADX WARN: Type inference failed for: r2v3, types: [Data, java.lang.Object] */
        @Override // com.bumptech.glide.load.data.InterfaceC1400d
        /* renamed from: f */
        public void mo7743f(Priority priority, InterfaceC1400d.a<? super Data> aVar) {
            try {
                Data mo14984c = this.f12779f.mo14984c(this.f12778c);
                this.f12780g = mo14984c;
                aVar.mo7748d(mo14984c);
            } catch (IllegalArgumentException e6) {
                aVar.mo7747c(e6);
            }
        }
    }

    /* renamed from: l1.e$c */
    public static final class c<Model> implements InterfaceC2925o<Model, InputStream> {

        /* renamed from: a */
        private final a<InputStream> f12781a = new a();

        /* renamed from: l1.e$c$a */
        class a implements a<InputStream> {
            a() {
            }

            @Override // p080l1.C2915e.a
            /* renamed from: a */
            public Class<InputStream> mo14982a() {
                return InputStream.class;
            }

            @Override // p080l1.C2915e.a
            /* renamed from: d, reason: merged with bridge method [inline-methods] */
            public void mo14983b(InputStream inputStream) {
                inputStream.close();
            }

            @Override // p080l1.C2915e.a
            /* renamed from: e, reason: merged with bridge method [inline-methods] */
            public InputStream mo14984c(String str) {
                if (!str.startsWith("data:image")) {
                    throw new IllegalArgumentException("Not a valid image data URL.");
                }
                int indexOf = str.indexOf(44);
                if (indexOf == -1) {
                    throw new IllegalArgumentException("Missing comma in data URL.");
                }
                if (str.substring(0, indexOf).endsWith(";base64")) {
                    return new ByteArrayInputStream(Base64.decode(str.substring(indexOf + 1), 0));
                }
                throw new IllegalArgumentException("Not a base64 image data URL.");
            }
        }

        @Override // p080l1.InterfaceC2925o
        /* renamed from: a */
        public InterfaceC2924n<Model, InputStream> mo14972a(C2928r c2928r) {
            return new C2915e(this.f12781a);
        }
    }

    public C2915e(a<Data> aVar) {
        this.f12777a = aVar;
    }

    @Override // p080l1.InterfaceC2924n
    /* renamed from: a */
    public InterfaceC2924n.a<Data> mo14967a(Model model, int i6, int i7, C2470d c2470d) {
        return new InterfaceC2924n.a<>(new C3487b(model), new b(model.toString(), this.f12777a));
    }

    @Override // p080l1.InterfaceC2924n
    /* renamed from: b */
    public boolean mo14968b(Model model) {
        return model.toString().startsWith("data:image");
    }
}
