package p127s1;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import com.bumptech.glide.load.engine.InterfaceC1436s;
import com.bumptech.glide.load.resource.bitmap.C1480v;
import p045g1.C2470d;
import p169z1.C3505j;

/* renamed from: s1.b */
/* loaded from: classes.dex */
public class C3316b implements InterfaceC3319e<Bitmap, BitmapDrawable> {

    /* renamed from: a */
    private final Resources f14174a;

    public C3316b(Resources resources) {
        this.f14174a = (Resources) C3505j.m17337d(resources);
    }

    @Override // p127s1.InterfaceC3319e
    /* renamed from: a */
    public InterfaceC1436s<BitmapDrawable> mo16659a(InterfaceC1436s<Bitmap> interfaceC1436s, C2470d c2470d) {
        return C1480v.m8038f(this.f14174a, interfaceC1436s);
    }
}
