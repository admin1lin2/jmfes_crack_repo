package p059i1;

import android.graphics.Bitmap;

/* renamed from: i1.e */
/* loaded from: classes.dex */
public class C2525e implements InterfaceC2524d {
    @Override // p059i1.InterfaceC2524d
    /* renamed from: a */
    public void mo13423a(int i6) {
    }

    @Override // p059i1.InterfaceC2524d
    /* renamed from: b */
    public void mo13424b() {
    }

    @Override // p059i1.InterfaceC2524d
    /* renamed from: c */
    public Bitmap mo13425c(int i6, int i7, Bitmap.Config config) {
        return Bitmap.createBitmap(i6, i7, config);
    }

    @Override // p059i1.InterfaceC2524d
    /* renamed from: d */
    public void mo8019d(Bitmap bitmap) {
        bitmap.recycle();
    }

    @Override // p059i1.InterfaceC2524d
    /* renamed from: e */
    public Bitmap mo13426e(int i6, int i7, Bitmap.Config config) {
        return mo13425c(i6, i7, config);
    }
}
