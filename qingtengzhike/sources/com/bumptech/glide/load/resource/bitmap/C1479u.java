package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import com.bumptech.glide.load.engine.InterfaceC1436s;
import java.io.InputStream;
import p045g1.C2470d;
import p045g1.InterfaceC2471e;
import p169z1.C3496a;

/* renamed from: com.bumptech.glide.load.resource.bitmap.u */
/* loaded from: classes.dex */
public final class C1479u implements InterfaceC2471e<InputStream, Bitmap> {

    /* renamed from: a */
    private final C1463e f6599a = new C1463e();

    @Override // p045g1.InterfaceC2471e
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC1436s<Bitmap> mo7957b(InputStream inputStream, int i6, int i7, C2470d c2470d) {
        ImageDecoder.Source createSource;
        createSource = ImageDecoder.createSource(C3496a.m17309b(inputStream));
        return this.f6599a.mo7957b(createSource, i6, i7, c2470d);
    }

    @Override // p045g1.InterfaceC2471e
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo7956a(InputStream inputStream, C2470d c2470d) {
        return true;
    }
}
