package com.bumptech.glide.load.resource.bitmap;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import com.bumptech.glide.load.engine.InterfaceC1436s;
import p045g1.C2470d;
import p045g1.InterfaceC2471e;
import p169z1.C3505j;

/* renamed from: com.bumptech.glide.load.resource.bitmap.a */
/* loaded from: classes.dex */
public class C1457a<DataType> implements InterfaceC2471e<DataType, BitmapDrawable> {

    /* renamed from: a */
    private final InterfaceC2471e<DataType, Bitmap> f6552a;

    /* renamed from: b */
    private final Resources f6553b;

    public C1457a(Resources resources, InterfaceC2471e<DataType, Bitmap> interfaceC2471e) {
        this.f6553b = (Resources) C3505j.m17337d(resources);
        this.f6552a = (InterfaceC2471e) C3505j.m17337d(interfaceC2471e);
    }

    @Override // p045g1.InterfaceC2471e
    /* renamed from: a */
    public boolean mo7956a(DataType datatype, C2470d c2470d) {
        return this.f6552a.mo7956a(datatype, c2470d);
    }

    @Override // p045g1.InterfaceC2471e
    /* renamed from: b */
    public InterfaceC1436s<BitmapDrawable> mo7957b(DataType datatype, int i6, int i7, C2470d c2470d) {
        return C1480v.m8038f(this.f6553b, this.f6552a.mo7957b(datatype, i6, i7, c2470d));
    }
}
