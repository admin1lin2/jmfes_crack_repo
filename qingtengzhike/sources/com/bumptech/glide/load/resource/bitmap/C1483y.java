package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import com.bumptech.glide.load.engine.InterfaceC1436s;
import com.bumptech.glide.load.resource.bitmap.C1473o;
import java.io.IOException;
import java.io.InputStream;
import p045g1.C2470d;
import p045g1.InterfaceC2471e;
import p059i1.InterfaceC2522b;
import p059i1.InterfaceC2524d;
import p169z1.C3499d;
import p169z1.C3503h;

/* renamed from: com.bumptech.glide.load.resource.bitmap.y */
/* loaded from: classes.dex */
public class C1483y implements InterfaceC2471e<InputStream, Bitmap> {

    /* renamed from: a */
    private final C1473o f6605a;

    /* renamed from: b */
    private final InterfaceC2522b f6606b;

    /* renamed from: com.bumptech.glide.load.resource.bitmap.y$a */
    static class a implements C1473o.b {

        /* renamed from: a */
        private final RecyclableBufferedInputStream f6607a;

        /* renamed from: b */
        private final C3499d f6608b;

        a(RecyclableBufferedInputStream recyclableBufferedInputStream, C3499d c3499d) {
            this.f6607a = recyclableBufferedInputStream;
            this.f6608b = c3499d;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.C1473o.b
        /* renamed from: a */
        public void mo8015a(InterfaceC2524d interfaceC2524d, Bitmap bitmap) {
            IOException m17317c = this.f6608b.m17317c();
            if (m17317c != null) {
                if (bitmap == null) {
                    throw m17317c;
                }
                interfaceC2524d.mo8019d(bitmap);
                throw m17317c;
            }
        }

        @Override // com.bumptech.glide.load.resource.bitmap.C1473o.b
        /* renamed from: b */
        public void mo8016b() {
            this.f6607a.m7948f();
        }
    }

    public C1483y(C1473o c1473o, InterfaceC2522b interfaceC2522b) {
        this.f6605a = c1473o;
        this.f6606b = interfaceC2522b;
    }

    @Override // p045g1.InterfaceC2471e
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC1436s<Bitmap> mo7957b(InputStream inputStream, int i6, int i7, C2470d c2470d) {
        RecyclableBufferedInputStream recyclableBufferedInputStream;
        boolean z5;
        if (inputStream instanceof RecyclableBufferedInputStream) {
            recyclableBufferedInputStream = (RecyclableBufferedInputStream) inputStream;
            z5 = false;
        } else {
            recyclableBufferedInputStream = new RecyclableBufferedInputStream(inputStream, this.f6606b);
            z5 = true;
        }
        C3499d m17316f = C3499d.m17316f(recyclableBufferedInputStream);
        try {
            return this.f6605a.m8011g(new C3503h(m17316f), i6, i7, c2470d, new a(recyclableBufferedInputStream, m17316f));
        } finally {
            m17316f.m17318g();
            if (z5) {
                recyclableBufferedInputStream.m7949g();
            }
        }
    }

    @Override // p045g1.InterfaceC2471e
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo7956a(InputStream inputStream, C2470d c2470d) {
        return this.f6605a.m8013p(inputStream);
    }
}
