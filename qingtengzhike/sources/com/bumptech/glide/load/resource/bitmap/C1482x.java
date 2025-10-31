package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.bumptech.glide.load.engine.InterfaceC1436s;
import p045g1.C2470d;
import p045g1.InterfaceC2471e;
import p059i1.InterfaceC2524d;
import p108p1.C3260d;

/* renamed from: com.bumptech.glide.load.resource.bitmap.x */
/* loaded from: classes.dex */
public class C1482x implements InterfaceC2471e<Uri, Bitmap> {

    /* renamed from: a */
    private final C3260d f6603a;

    /* renamed from: b */
    private final InterfaceC2524d f6604b;

    public C1482x(C3260d c3260d, InterfaceC2524d interfaceC2524d) {
        this.f6603a = c3260d;
        this.f6604b = interfaceC2524d;
    }

    @Override // p045g1.InterfaceC2471e
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC1436s<Bitmap> mo7957b(Uri uri, int i6, int i7, C2470d c2470d) {
        InterfaceC1436s<Drawable> mo7957b = this.f6603a.mo7957b(uri, i6, i7, c2470d);
        if (mo7957b == null) {
            return null;
        }
        return C1474p.m8017a(this.f6604b, mo7957b.get(), i6, i7);
    }

    @Override // p045g1.InterfaceC2471e
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo7956a(Uri uri, C2470d c2470d) {
        return "android.resource".equals(uri.getScheme());
    }
}
