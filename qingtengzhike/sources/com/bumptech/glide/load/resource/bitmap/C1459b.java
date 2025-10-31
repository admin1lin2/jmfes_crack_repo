package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import com.bumptech.glide.load.EncodeStrategy;
import com.bumptech.glide.load.engine.InterfaceC1436s;
import java.io.File;
import p045g1.C2470d;
import p045g1.InterfaceC2472f;
import p059i1.InterfaceC2524d;

/* renamed from: com.bumptech.glide.load.resource.bitmap.b */
/* loaded from: classes.dex */
public class C1459b implements InterfaceC2472f<BitmapDrawable> {

    /* renamed from: a */
    private final InterfaceC2524d f6555a;

    /* renamed from: b */
    private final InterfaceC2472f<Bitmap> f6556b;

    public C1459b(InterfaceC2524d interfaceC2524d, InterfaceC2472f<Bitmap> interfaceC2472f) {
        this.f6555a = interfaceC2524d;
        this.f6556b = interfaceC2472f;
    }

    @Override // p045g1.InterfaceC2472f
    /* renamed from: a */
    public EncodeStrategy mo7969a(C2470d c2470d) {
        return this.f6556b.mo7969a(c2470d);
    }

    @Override // p045g1.InterfaceC2467a
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean mo7970b(InterfaceC1436s<BitmapDrawable> interfaceC1436s, File file, C2470d c2470d) {
        return this.f6556b.mo7970b(new C1464f(interfaceC1436s.get().getBitmap(), this.f6555a), file, c2470d);
    }
}
