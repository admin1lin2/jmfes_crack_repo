package p101o1;

import com.bumptech.glide.load.engine.InterfaceC1436s;
import p169z1.C3505j;

/* renamed from: o1.b */
/* loaded from: classes.dex */
public class C3056b implements InterfaceC1436s<byte[]> {

    /* renamed from: c */
    private final byte[] f13187c;

    public C3056b(byte[] bArr) {
        this.f13187c = (byte[]) C3505j.m17337d(bArr);
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC1436s
    /* renamed from: a */
    public void mo7900a() {
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC1436s
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public byte[] get() {
        return this.f13187c;
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC1436s
    /* renamed from: c */
    public int mo7902c() {
        return this.f13187c.length;
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC1436s
    /* renamed from: e */
    public Class<byte[]> mo7904e() {
        return byte[].class;
    }
}
