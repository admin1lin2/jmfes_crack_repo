package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.engine.InterfaceC1436s;
import p045g1.C2470d;
import p045g1.InterfaceC2471e;

/* renamed from: com.bumptech.glide.load.resource.bitmap.w */
/* loaded from: classes.dex */
public final class C1481w implements InterfaceC2471e<ParcelFileDescriptor, Bitmap> {

    /* renamed from: a */
    private final C1473o f6602a;

    public C1481w(C1473o c1473o) {
        this.f6602a = c1473o;
    }

    @Override // p045g1.InterfaceC2471e
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC1436s<Bitmap> mo7957b(ParcelFileDescriptor parcelFileDescriptor, int i6, int i7, C2470d c2470d) {
        return this.f6602a.m8009d(parcelFileDescriptor, i6, i7, c2470d);
    }

    @Override // p045g1.InterfaceC2471e
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo7956a(ParcelFileDescriptor parcelFileDescriptor, C2470d c2470d) {
        return this.f6602a.m8012o(parcelFileDescriptor);
    }
}
