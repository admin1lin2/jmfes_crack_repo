package com.bumptech.glide.load.resource.bitmap;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import com.bumptech.glide.load.engine.InterfaceC1432o;
import com.bumptech.glide.load.engine.InterfaceC1436s;
import p169z1.C3505j;

/* renamed from: com.bumptech.glide.load.resource.bitmap.v */
/* loaded from: classes.dex */
public final class C1480v implements InterfaceC1436s<BitmapDrawable>, InterfaceC1432o {

    /* renamed from: c */
    private final Resources f6600c;

    /* renamed from: f */
    private final InterfaceC1436s<Bitmap> f6601f;

    private C1480v(Resources resources, InterfaceC1436s<Bitmap> interfaceC1436s) {
        this.f6600c = (Resources) C3505j.m17337d(resources);
        this.f6601f = (InterfaceC1436s) C3505j.m17337d(interfaceC1436s);
    }

    /* renamed from: f */
    public static InterfaceC1436s<BitmapDrawable> m8038f(Resources resources, InterfaceC1436s<Bitmap> interfaceC1436s) {
        if (interfaceC1436s == null) {
            return null;
        }
        return new C1480v(resources, interfaceC1436s);
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC1436s
    /* renamed from: a */
    public void mo7900a() {
        this.f6601f.mo7900a();
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC1432o
    /* renamed from: b */
    public void mo7907b() {
        InterfaceC1436s<Bitmap> interfaceC1436s = this.f6601f;
        if (interfaceC1436s instanceof InterfaceC1432o) {
            ((InterfaceC1432o) interfaceC1436s).mo7907b();
        }
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC1436s
    /* renamed from: c */
    public int mo7902c() {
        return this.f6601f.mo7902c();
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC1436s
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public BitmapDrawable get() {
        return new BitmapDrawable(this.f6600c, this.f6601f.get());
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC1436s
    /* renamed from: e */
    public Class<BitmapDrawable> mo7904e() {
        return BitmapDrawable.class;
    }
}
