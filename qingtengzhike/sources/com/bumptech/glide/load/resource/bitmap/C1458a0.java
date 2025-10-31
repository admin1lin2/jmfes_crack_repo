package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import com.bumptech.glide.load.engine.InterfaceC1436s;
import p045g1.C2470d;
import p045g1.InterfaceC2471e;
import p169z1.C3506k;

/* renamed from: com.bumptech.glide.load.resource.bitmap.a0 */
/* loaded from: classes.dex */
public final class C1458a0 implements InterfaceC2471e<Bitmap, Bitmap> {

    /* renamed from: com.bumptech.glide.load.resource.bitmap.a0$a */
    private static final class a implements InterfaceC1436s<Bitmap> {

        /* renamed from: c */
        private final Bitmap f6554c;

        a(Bitmap bitmap) {
            this.f6554c = bitmap;
        }

        @Override // com.bumptech.glide.load.engine.InterfaceC1436s
        /* renamed from: a */
        public void mo7900a() {
        }

        @Override // com.bumptech.glide.load.engine.InterfaceC1436s
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Bitmap get() {
            return this.f6554c;
        }

        @Override // com.bumptech.glide.load.engine.InterfaceC1436s
        /* renamed from: c */
        public int mo7902c() {
            return C3506k.m17345g(this.f6554c);
        }

        @Override // com.bumptech.glide.load.engine.InterfaceC1436s
        /* renamed from: e */
        public Class<Bitmap> mo7904e() {
            return Bitmap.class;
        }
    }

    @Override // p045g1.InterfaceC2471e
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC1436s<Bitmap> mo7957b(Bitmap bitmap, int i6, int i7, C2470d c2470d) {
        return new a(bitmap);
    }

    @Override // p045g1.InterfaceC2471e
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo7956a(Bitmap bitmap, C2470d c2470d) {
        return true;
    }
}
