package p026d3;

/* renamed from: d3.g */
/* loaded from: classes.dex */
public final class C2364g extends C2363f {

    /* renamed from: c */
    private final float f11415c;

    public C2364g(float f6) {
        this.f11415c = f6 - 0.001f;
    }

    @Override // p026d3.C2363f
    /* renamed from: a */
    boolean mo12738a() {
        return true;
    }

    @Override // p026d3.C2363f
    /* renamed from: b */
    public void mo8716b(float f6, float f7, float f8, C2372o c2372o) {
        float sqrt = (float) ((this.f11415c * Math.sqrt(2.0d)) / 2.0d);
        float sqrt2 = (float) Math.sqrt(Math.pow(this.f11415c, 2.0d) - Math.pow(sqrt, 2.0d));
        c2372o.m12909n(f7 - sqrt, ((float) (-((this.f11415c * Math.sqrt(2.0d)) - this.f11415c))) + sqrt2);
        c2372o.m12908m(f7, (float) (-((this.f11415c * Math.sqrt(2.0d)) - this.f11415c)));
        c2372o.m12908m(f7 + sqrt, ((float) (-((this.f11415c * Math.sqrt(2.0d)) - this.f11415c))) + sqrt2);
    }
}
