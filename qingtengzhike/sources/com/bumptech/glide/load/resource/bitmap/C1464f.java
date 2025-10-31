package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import com.bumptech.glide.load.engine.InterfaceC1432o;
import com.bumptech.glide.load.engine.InterfaceC1436s;
import p059i1.InterfaceC2524d;
import p169z1.C3505j;
import p169z1.C3506k;

/* renamed from: com.bumptech.glide.load.resource.bitmap.f */
/* loaded from: classes.dex */
public class C1464f implements InterfaceC1436s<Bitmap>, InterfaceC1432o {

    /* renamed from: c */
    private final Bitmap f6561c;

    /* renamed from: f */
    private final InterfaceC2524d f6562f;

    public C1464f(Bitmap bitmap, InterfaceC2524d interfaceC2524d) {
        this.f6561c = (Bitmap) C3505j.m17338e(bitmap, "Bitmap must not be null");
        this.f6562f = (InterfaceC2524d) C3505j.m17338e(interfaceC2524d, "BitmapPool must not be null");
    }

    /* renamed from: f */
    public static C1464f m7977f(Bitmap bitmap, InterfaceC2524d interfaceC2524d) {
        if (bitmap == null) {
            return null;
        }
        return new C1464f(bitmap, interfaceC2524d);
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC1436s
    /* renamed from: a */
    public void mo7900a() {
        this.f6562f.mo8019d(this.f6561c);
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC1432o
    /* renamed from: b */
    public void mo7907b() {
        this.f6561c.prepareToDraw();
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC1436s
    /* renamed from: c */
    public int mo7902c() {
        return C3506k.m17345g(this.f6561c);
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC1436s
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public Bitmap get() {
        return this.f6561c;
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC1436s
    /* renamed from: e */
    public Class<Bitmap> mo7904e() {
        return Bitmap.class;
    }
}
