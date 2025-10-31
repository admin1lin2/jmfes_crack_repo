package p085m;

/* renamed from: m.p */
/* loaded from: classes.dex */
public class C2958p {

    /* renamed from: a */
    float f13032a;

    /* renamed from: b */
    float f13033b;

    /* renamed from: c */
    float f13034c;

    /* renamed from: d */
    float f13035d;

    /* renamed from: e */
    float f13036e;

    /* renamed from: f */
    float f13037f;

    /* renamed from: a */
    public void m15181a(float f6, float f7, int i6, int i7, float[] fArr) {
        float f8 = fArr[0];
        float f9 = fArr[1];
        float f10 = (f7 - 0.5f) * 2.0f;
        float f11 = f8 + this.f13034c;
        float f12 = f9 + this.f13035d;
        float f13 = f11 + (this.f13032a * (f6 - 0.5f) * 2.0f);
        float f14 = f12 + (this.f13033b * f10);
        float radians = (float) Math.toRadians(this.f13037f);
        float radians2 = (float) Math.toRadians(this.f13036e);
        double d6 = radians;
        double d7 = i7 * f10;
        float sin = f13 + (((float) ((((-i6) * r7) * Math.sin(d6)) - (Math.cos(d6) * d7))) * radians2);
        float cos = f14 + (radians2 * ((float) (((i6 * r7) * Math.cos(d6)) - (d7 * Math.sin(d6)))));
        fArr[0] = sin;
        fArr[1] = cos;
    }

    /* renamed from: b */
    public void m15182b() {
        this.f13036e = 0.0f;
        this.f13035d = 0.0f;
        this.f13034c = 0.0f;
        this.f13033b = 0.0f;
        this.f13032a = 0.0f;
    }

    /* renamed from: c */
    public void m15183c(AbstractC2947e abstractC2947e, float f6) {
        if (abstractC2947e != null) {
            this.f13036e = abstractC2947e.m15131b(f6);
        }
    }

    /* renamed from: d */
    public void m15184d(AbstractC2952j abstractC2952j, float f6) {
        if (abstractC2952j != null) {
            this.f13036e = abstractC2952j.m15157b(f6);
            this.f13037f = abstractC2952j.m15156a(f6);
        }
    }

    /* renamed from: e */
    public void m15185e(AbstractC2947e abstractC2947e, AbstractC2947e abstractC2947e2, float f6) {
        if (abstractC2947e != null) {
            this.f13032a = abstractC2947e.m15131b(f6);
        }
        if (abstractC2947e2 != null) {
            this.f13033b = abstractC2947e2.m15131b(f6);
        }
    }

    /* renamed from: f */
    public void m15186f(AbstractC2952j abstractC2952j, AbstractC2952j abstractC2952j2, float f6) {
        if (abstractC2952j != null) {
            this.f13032a = abstractC2952j.m15157b(f6);
        }
        if (abstractC2952j2 != null) {
            this.f13033b = abstractC2952j2.m15157b(f6);
        }
    }

    /* renamed from: g */
    public void m15187g(AbstractC2947e abstractC2947e, AbstractC2947e abstractC2947e2, float f6) {
        if (abstractC2947e != null) {
            this.f13034c = abstractC2947e.m15131b(f6);
        }
        if (abstractC2947e2 != null) {
            this.f13035d = abstractC2947e2.m15131b(f6);
        }
    }

    /* renamed from: h */
    public void m15188h(AbstractC2952j abstractC2952j, AbstractC2952j abstractC2952j2, float f6) {
        if (abstractC2952j != null) {
            this.f13034c = abstractC2952j.m15157b(f6);
        }
        if (abstractC2952j2 != null) {
            this.f13035d = abstractC2952j2.m15157b(f6);
        }
    }
}
