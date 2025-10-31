package p121r1;

import android.content.Context;
import android.graphics.Bitmap;
import com.bumptech.glide.ComponentCallbacks2C1388b;
import com.bumptech.glide.load.engine.InterfaceC1436s;
import com.bumptech.glide.load.resource.bitmap.C1464f;
import java.security.MessageDigest;
import p045g1.InterfaceC2473g;
import p169z1.C3505j;

/* renamed from: r1.f */
/* loaded from: classes.dex */
public class C3296f implements InterfaceC2473g<C3293c> {

    /* renamed from: b */
    private final InterfaceC2473g<Bitmap> f14127b;

    public C3296f(InterfaceC2473g<Bitmap> interfaceC2473g) {
        this.f14127b = (InterfaceC2473g) C3505j.m17337d(interfaceC2473g);
    }

    @Override // p045g1.InterfaceC2473g
    /* renamed from: a */
    public InterfaceC1436s<C3293c> mo8021a(Context context, InterfaceC1436s<C3293c> interfaceC1436s, int i6, int i7) {
        C3293c c3293c = interfaceC1436s.get();
        InterfaceC1436s<Bitmap> c1464f = new C1464f(c3293c.m16587e(), ComponentCallbacks2C1388b.m7647c(context).m7656f());
        InterfaceC1436s<Bitmap> mo8021a = this.f14127b.mo8021a(context, c1464f, i6, i7);
        if (!c1464f.equals(mo8021a)) {
            c1464f.mo7900a();
        }
        c3293c.m16592m(this.f14127b, mo8021a.get());
        return interfaceC1436s;
    }

    @Override // p045g1.InterfaceC2468b
    /* renamed from: b */
    public void mo7828b(MessageDigest messageDigest) {
        this.f14127b.mo7828b(messageDigest);
    }

    @Override // p045g1.InterfaceC2468b
    public boolean equals(Object obj) {
        if (obj instanceof C3296f) {
            return this.f14127b.equals(((C3296f) obj).f14127b);
        }
        return false;
    }

    @Override // p045g1.InterfaceC2468b
    public int hashCode() {
        return this.f14127b.hashCode();
    }
}
