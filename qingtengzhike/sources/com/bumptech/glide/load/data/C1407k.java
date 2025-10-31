package com.bumptech.glide.load.data;

import com.bumptech.glide.load.data.InterfaceC1401e;
import com.bumptech.glide.load.resource.bitmap.RecyclableBufferedInputStream;
import java.io.InputStream;
import p059i1.InterfaceC2522b;

/* renamed from: com.bumptech.glide.load.data.k */
/* loaded from: classes.dex */
public final class C1407k implements InterfaceC1401e<InputStream> {

    /* renamed from: a */
    private final RecyclableBufferedInputStream f6297a;

    /* renamed from: com.bumptech.glide.load.data.k$a */
    public static final class a implements InterfaceC1401e.a<InputStream> {

        /* renamed from: a */
        private final InterfaceC2522b f6298a;

        public a(InterfaceC2522b interfaceC2522b) {
            this.f6298a = interfaceC2522b;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC1401e.a
        /* renamed from: a */
        public Class<InputStream> mo7731a() {
            return InputStream.class;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC1401e.a
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public InterfaceC1401e<InputStream> mo7732b(InputStream inputStream) {
            return new C1407k(inputStream, this.f6298a);
        }
    }

    public C1407k(InputStream inputStream, InterfaceC2522b interfaceC2522b) {
        RecyclableBufferedInputStream recyclableBufferedInputStream = new RecyclableBufferedInputStream(inputStream, interfaceC2522b);
        this.f6297a = recyclableBufferedInputStream;
        recyclableBufferedInputStream.mark(5242880);
    }

    @Override // com.bumptech.glide.load.data.InterfaceC1401e
    /* renamed from: b */
    public void mo7729b() {
        this.f6297a.m7949g();
    }

    /* renamed from: c */
    public void m7762c() {
        this.f6297a.m7948f();
    }

    @Override // com.bumptech.glide.load.data.InterfaceC1401e
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public InputStream mo7728a() {
        this.f6297a.reset();
        return this.f6297a;
    }
}
