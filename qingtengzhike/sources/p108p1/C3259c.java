package p108p1;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.engine.InterfaceC1436s;

/* renamed from: p1.c */
/* loaded from: classes.dex */
final class C3259c extends AbstractC3258b<Drawable> {
    private C3259c(Drawable drawable) {
        super(drawable);
    }

    /* renamed from: f */
    static InterfaceC1436s<Drawable> m16511f(Drawable drawable) {
        if (drawable != null) {
            return new C3259c(drawable);
        }
        return null;
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC1436s
    /* renamed from: a */
    public void mo7900a() {
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC1436s
    /* renamed from: c */
    public int mo7902c() {
        return Math.max(1, this.f14065c.getIntrinsicWidth() * this.f14065c.getIntrinsicHeight() * 4);
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC1436s
    /* renamed from: e */
    public Class<Drawable> mo7904e() {
        return this.f14065c.getClass();
    }
}
