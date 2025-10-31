package p127s1;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.engine.InterfaceC1436s;
import com.bumptech.glide.load.resource.bitmap.C1464f;
import p045g1.C2470d;
import p059i1.InterfaceC2524d;
import p121r1.C3293c;

/* renamed from: s1.c */
/* loaded from: classes.dex */
public final class C3317c implements InterfaceC3319e<Drawable, byte[]> {

    /* renamed from: a */
    private final InterfaceC2524d f14175a;

    /* renamed from: b */
    private final InterfaceC3319e<Bitmap, byte[]> f14176b;

    /* renamed from: c */
    private final InterfaceC3319e<C3293c, byte[]> f14177c;

    public C3317c(InterfaceC2524d interfaceC2524d, InterfaceC3319e<Bitmap, byte[]> interfaceC3319e, InterfaceC3319e<C3293c, byte[]> interfaceC3319e2) {
        this.f14175a = interfaceC2524d;
        this.f14176b = interfaceC3319e;
        this.f14177c = interfaceC3319e2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    private static InterfaceC1436s<C3293c> m16660b(InterfaceC1436s<Drawable> interfaceC1436s) {
        return interfaceC1436s;
    }

    @Override // p127s1.InterfaceC3319e
    /* renamed from: a */
    public InterfaceC1436s<byte[]> mo16659a(InterfaceC1436s<Drawable> interfaceC1436s, C2470d c2470d) {
        Drawable drawable = interfaceC1436s.get();
        if (drawable instanceof BitmapDrawable) {
            return this.f14176b.mo16659a(C1464f.m7977f(((BitmapDrawable) drawable).getBitmap(), this.f14175a), c2470d);
        }
        if (drawable instanceof C3293c) {
            return this.f14177c.mo16659a(m16660b(interfaceC1436s), c2470d);
        }
        return null;
    }
}
