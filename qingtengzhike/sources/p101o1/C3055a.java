package p101o1;

import com.bumptech.glide.load.data.InterfaceC1401e;
import java.nio.ByteBuffer;

/* renamed from: o1.a */
/* loaded from: classes.dex */
public class C3055a implements InterfaceC1401e<ByteBuffer> {

    /* renamed from: a */
    private final ByteBuffer f13186a;

    /* renamed from: o1.a$a */
    public static class a implements InterfaceC1401e.a<ByteBuffer> {
        @Override // com.bumptech.glide.load.data.InterfaceC1401e.a
        /* renamed from: a */
        public Class<ByteBuffer> mo7731a() {
            return ByteBuffer.class;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC1401e.a
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public InterfaceC1401e<ByteBuffer> mo7732b(ByteBuffer byteBuffer) {
            return new C3055a(byteBuffer);
        }
    }

    public C3055a(ByteBuffer byteBuffer) {
        this.f13186a = byteBuffer;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC1401e
    /* renamed from: b */
    public void mo7729b() {
    }

    @Override // com.bumptech.glide.load.data.InterfaceC1401e
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public ByteBuffer mo7728a() {
        this.f13186a.position(0);
        return this.f13186a;
    }
}
