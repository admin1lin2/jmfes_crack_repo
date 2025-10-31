package p080l1;

import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.InterfaceC1400d;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;
import p045g1.C2470d;
import p080l1.InterfaceC2924n;
import p163y1.C3487b;

/* renamed from: l1.b */
/* loaded from: classes.dex */
public class C2912b<Data> implements InterfaceC2924n<byte[], Data> {

    /* renamed from: a */
    private final b<Data> f12771a;

    /* renamed from: l1.b$a */
    public static class a implements InterfaceC2925o<byte[], ByteBuffer> {

        /* renamed from: l1.b$a$a, reason: collision with other inner class name */
        class C3534a implements b<ByteBuffer> {
            C3534a() {
            }

            @Override // p080l1.C2912b.b
            /* renamed from: a */
            public Class<ByteBuffer> mo14975a() {
                return ByteBuffer.class;
            }

            @Override // p080l1.C2912b.b
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public ByteBuffer mo14976b(byte[] bArr) {
                return ByteBuffer.wrap(bArr);
            }
        }

        @Override // p080l1.InterfaceC2925o
        /* renamed from: a */
        public InterfaceC2924n<byte[], ByteBuffer> mo14972a(C2928r c2928r) {
            return new C2912b(new C3534a());
        }
    }

    /* renamed from: l1.b$b */
    public interface b<Data> {
        /* renamed from: a */
        Class<Data> mo14975a();

        /* renamed from: b */
        Data mo14976b(byte[] bArr);
    }

    /* renamed from: l1.b$c */
    private static class c<Data> implements InterfaceC1400d<Data> {

        /* renamed from: c */
        private final byte[] f12773c;

        /* renamed from: f */
        private final b<Data> f12774f;

        c(byte[] bArr, b<Data> bVar) {
            this.f12773c = bArr;
            this.f12774f = bVar;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC1400d
        /* renamed from: a */
        public Class<Data> mo7734a() {
            return this.f12774f.mo14975a();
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
        public void mo7743f(Priority priority, InterfaceC1400d.a<? super Data> aVar) {
            aVar.mo7748d(this.f12774f.mo14976b(this.f12773c));
        }
    }

    /* renamed from: l1.b$d */
    public static class d implements InterfaceC2925o<byte[], InputStream> {

        /* renamed from: l1.b$d$a */
        class a implements b<InputStream> {
            a() {
            }

            @Override // p080l1.C2912b.b
            /* renamed from: a */
            public Class<InputStream> mo14975a() {
                return InputStream.class;
            }

            @Override // p080l1.C2912b.b
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public InputStream mo14976b(byte[] bArr) {
                return new ByteArrayInputStream(bArr);
            }
        }

        @Override // p080l1.InterfaceC2925o
        /* renamed from: a */
        public InterfaceC2924n<byte[], InputStream> mo14972a(C2928r c2928r) {
            return new C2912b(new a());
        }
    }

    public C2912b(b<Data> bVar) {
        this.f12771a = bVar;
    }

    @Override // p080l1.InterfaceC2924n
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC2924n.a<Data> mo14967a(byte[] bArr, int i6, int i7, C2470d c2470d) {
        return new InterfaceC2924n.a<>(new C3487b(bArr), new c(bArr, this.f12771a));
    }

    @Override // p080l1.InterfaceC2924n
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo14968b(byte[] bArr) {
        return true;
    }
}
