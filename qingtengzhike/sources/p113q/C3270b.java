package p113q;

import androidx.constraintlayout.motion.widget.AbstractInterpolatorC0427n;
import p085m.C2953k;
import p085m.C2956n;
import p085m.InterfaceC2955m;

/* renamed from: q.b */
/* loaded from: classes.dex */
public class C3270b extends AbstractInterpolatorC0427n {

    /* renamed from: a */
    private C2956n f14071a;

    /* renamed from: b */
    private C2953k f14072b;

    /* renamed from: c */
    private InterfaceC2955m f14073c;

    public C3270b() {
        C2956n c2956n = new C2956n();
        this.f14071a = c2956n;
        this.f14073c = c2956n;
    }

    @Override // androidx.constraintlayout.motion.widget.AbstractInterpolatorC0427n
    /* renamed from: a */
    public float mo2106a() {
        return this.f14073c.mo15166b();
    }

    /* renamed from: b */
    public void m16532b(float f6, float f7, float f8, float f9, float f10, float f11) {
        C2956n c2956n = this.f14071a;
        this.f14073c = c2956n;
        c2956n.m15171d(f6, f7, f8, f9, f10, f11);
    }

    /* renamed from: c */
    public boolean m16533c() {
        return this.f14073c.mo15165a();
    }

    /* renamed from: d */
    public void m16534d(float f6, float f7, float f8, float f9, float f10, float f11, float f12, int i6) {
        if (this.f14072b == null) {
            this.f14072b = new C2953k();
        }
        C2953k c2953k = this.f14072b;
        this.f14073c = c2953k;
        c2953k.m15167d(f6, f7, f8, f9, f10, f11, f12, i6);
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f6) {
        return this.f14073c.getInterpolation(f6);
    }
}
