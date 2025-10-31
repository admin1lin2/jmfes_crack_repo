package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import com.bumptech.glide.load.engine.InterfaceC1436s;
import java.nio.ByteBuffer;
import p045g1.C2470d;
import p045g1.InterfaceC2471e;
import p169z1.C3496a;

/* renamed from: com.bumptech.glide.load.resource.bitmap.g */
/* loaded from: classes.dex */
public class C1465g implements InterfaceC2471e<ByteBuffer, Bitmap> {

    /* renamed from: a */
    private final C1473o f6563a;

    public C1465g(C1473o c1473o) {
        this.f6563a = c1473o;
    }

    @Override // p045g1.InterfaceC2471e
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC1436s<Bitmap> mo7957b(ByteBuffer byteBuffer, int i6, int i7, C2470d c2470d) {
        return this.f6563a.m8010f(C3496a.m17313f(byteBuffer), i6, i7, c2470d);
    }

    @Override // p045g1.InterfaceC2471e
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo7956a(ByteBuffer byteBuffer, C2470d c2470d) {
        return this.f6563a.m8014q(byteBuffer);
    }
}
