package p121r1;

import android.graphics.Bitmap;
import com.bumptech.glide.load.engine.InterfaceC1436s;
import com.bumptech.glide.load.resource.bitmap.C1464f;
import p038f1.InterfaceC2434a;
import p045g1.C2470d;
import p045g1.InterfaceC2471e;
import p059i1.InterfaceC2524d;

/* renamed from: r1.h */
/* loaded from: classes.dex */
public final class C3298h implements InterfaceC2471e<InterfaceC2434a, Bitmap> {

    /* renamed from: a */
    private final InterfaceC2524d f14151a;

    public C3298h(InterfaceC2524d interfaceC2524d) {
        this.f14151a = interfaceC2524d;
    }

    @Override // p045g1.InterfaceC2471e
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC1436s<Bitmap> mo7957b(InterfaceC2434a interfaceC2434a, int i6, int i7, C2470d c2470d) {
        return C1464f.m7977f(interfaceC2434a.mo13224b(), this.f14151a);
    }

    @Override // p045g1.InterfaceC2471e
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo7956a(InterfaceC2434a interfaceC2434a, C2470d c2470d) {
        return true;
    }
}
