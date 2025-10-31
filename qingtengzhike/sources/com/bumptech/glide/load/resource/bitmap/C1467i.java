package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import com.bumptech.glide.load.engine.InterfaceC1436s;
import java.nio.ByteBuffer;
import p045g1.C2470d;
import p045g1.InterfaceC2471e;

/* renamed from: com.bumptech.glide.load.resource.bitmap.i */
/* loaded from: classes.dex */
public final class C1467i implements InterfaceC2471e<ByteBuffer, Bitmap> {

    /* renamed from: a */
    private final C1463e f6564a = new C1463e();

    @Override // p045g1.InterfaceC2471e
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC1436s<Bitmap> mo7957b(ByteBuffer byteBuffer, int i6, int i7, C2470d c2470d) {
        ImageDecoder.Source createSource;
        createSource = ImageDecoder.createSource(byteBuffer);
        return this.f6564a.mo7957b(createSource, i6, i7, c2470d);
    }

    @Override // p045g1.InterfaceC2471e
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo7956a(ByteBuffer byteBuffer, C2470d c2470d) {
        return true;
    }
}
