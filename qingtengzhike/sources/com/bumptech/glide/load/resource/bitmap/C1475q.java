package com.bumptech.glide.load.resource.bitmap;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.ComponentCallbacks2C1388b;
import com.bumptech.glide.load.engine.InterfaceC1436s;
import java.security.MessageDigest;
import p045g1.InterfaceC2473g;
import p059i1.InterfaceC2524d;

/* renamed from: com.bumptech.glide.load.resource.bitmap.q */
/* loaded from: classes.dex */
public class C1475q implements InterfaceC2473g<Drawable> {

    /* renamed from: b */
    private final InterfaceC2473g<Bitmap> f6580b;

    /* renamed from: c */
    private final boolean f6581c;

    public C1475q(InterfaceC2473g<Bitmap> interfaceC2473g, boolean z5) {
        this.f6580b = interfaceC2473g;
        this.f6581c = z5;
    }

    /* renamed from: d */
    private InterfaceC1436s<Drawable> m8020d(Context context, InterfaceC1436s<Bitmap> interfaceC1436s) {
        return C1480v.m8038f(context.getResources(), interfaceC1436s);
    }

    @Override // p045g1.InterfaceC2473g
    /* renamed from: a */
    public InterfaceC1436s<Drawable> mo8021a(Context context, InterfaceC1436s<Drawable> interfaceC1436s, int i6, int i7) {
        InterfaceC2524d m7656f = ComponentCallbacks2C1388b.m7647c(context).m7656f();
        Drawable drawable = interfaceC1436s.get();
        InterfaceC1436s<Bitmap> m8017a = C1474p.m8017a(m7656f, drawable, i6, i7);
        if (m8017a != null) {
            InterfaceC1436s<Bitmap> mo8021a = this.f6580b.mo8021a(context, m8017a, i6, i7);
            if (!mo8021a.equals(m8017a)) {
                return m8020d(context, mo8021a);
            }
            mo8021a.mo7900a();
            return interfaceC1436s;
        }
        if (!this.f6581c) {
            return interfaceC1436s;
        }
        throw new IllegalArgumentException("Unable to convert " + drawable + " to a Bitmap");
    }

    @Override // p045g1.InterfaceC2468b
    /* renamed from: b */
    public void mo7828b(MessageDigest messageDigest) {
        this.f6580b.mo7828b(messageDigest);
    }

    /* renamed from: c */
    public InterfaceC2473g<BitmapDrawable> m8022c() {
        return this;
    }

    @Override // p045g1.InterfaceC2468b
    public boolean equals(Object obj) {
        if (obj instanceof C1475q) {
            return this.f6580b.equals(((C1475q) obj).f6580b);
        }
        return false;
    }

    @Override // p045g1.InterfaceC2468b
    public int hashCode() {
        return this.f6580b.hashCode();
    }
}
