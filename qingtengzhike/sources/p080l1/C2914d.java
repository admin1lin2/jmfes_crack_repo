package p080l1;

import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.InterfaceC1400d;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import p045g1.C2470d;
import p080l1.InterfaceC2924n;
import p163y1.C3487b;
import p169z1.C3496a;

/* renamed from: l1.d */
/* loaded from: classes.dex */
public class C2914d implements InterfaceC2924n<File, ByteBuffer> {

    /* renamed from: l1.d$a */
    private static final class a implements InterfaceC1400d<ByteBuffer> {

        /* renamed from: c */
        private final File f12776c;

        a(File file) {
            this.f12776c = file;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC1400d
        /* renamed from: a */
        public Class<ByteBuffer> mo7734a() {
            return ByteBuffer.class;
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
        public void mo7743f(Priority priority, InterfaceC1400d.a<? super ByteBuffer> aVar) {
            try {
                aVar.mo7748d(C3496a.m17308a(this.f12776c));
            } catch (IOException e6) {
                if (Log.isLoggable("ByteBufferFileLoader", 3)) {
                    Log.d("ByteBufferFileLoader", "Failed to obtain ByteBuffer for file", e6);
                }
                aVar.mo7747c(e6);
            }
        }
    }

    /* renamed from: l1.d$b */
    public static class b implements InterfaceC2925o<File, ByteBuffer> {
        @Override // p080l1.InterfaceC2925o
        /* renamed from: a */
        public InterfaceC2924n<File, ByteBuffer> mo14972a(C2928r c2928r) {
            return new C2914d();
        }
    }

    @Override // p080l1.InterfaceC2924n
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC2924n.a<ByteBuffer> mo14967a(File file, int i6, int i7, C2470d c2470d) {
        return new InterfaceC2924n.a<>(new C3487b(file), new a(file));
    }

    @Override // p080l1.InterfaceC2924n
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo14968b(File file) {
        return true;
    }
}
