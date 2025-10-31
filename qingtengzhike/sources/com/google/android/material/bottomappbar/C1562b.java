package com.google.android.material.bottomappbar;

import p026d3.C2363f;
import p026d3.C2372o;

/* renamed from: com.google.android.material.bottomappbar.b */
/* loaded from: classes.dex */
public class C1562b extends C2363f implements Cloneable {

    /* renamed from: c */
    private float f7193c;

    /* renamed from: f */
    private float f7194f;

    /* renamed from: g */
    private float f7195g;

    /* renamed from: h */
    private float f7196h;

    /* renamed from: i */
    private float f7197i;

    /* renamed from: j */
    private float f7198j = -1.0f;

    public C1562b(float f6, float f7, float f8) {
        this.f7194f = f6;
        this.f7193c = f7;
        m8723j(f8);
        this.f7197i = 0.0f;
    }

    @Override // p026d3.C2363f
    /* renamed from: b */
    public void mo8716b(float f6, float f7, float f8, C2372o c2372o) {
        float f9;
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        float f16;
        float f17 = this.f7195g;
        if (f17 == 0.0f) {
            c2372o.m12908m(f6, 0.0f);
            return;
        }
        float f18 = ((this.f7194f * 2.0f) + f17) / 2.0f;
        float f19 = f8 * this.f7193c;
        float f20 = f7 + this.f7197i;
        float f21 = (this.f7196h * f8) + ((1.0f - f8) * f18);
        if (f21 / f18 >= 1.0f) {
            c2372o.m12908m(f6, 0.0f);
            return;
        }
        float f22 = this.f7198j;
        float f23 = f22 * f8;
        boolean z5 = f22 == -1.0f || Math.abs((f22 * 2.0f) - f17) < 0.1f;
        if (z5) {
            f9 = f21;
            f10 = 0.0f;
        } else {
            f10 = 1.75f;
            f9 = 0.0f;
        }
        float f24 = f18 + f19;
        float f25 = f9 + f19;
        float sqrt = (float) Math.sqrt((f24 * f24) - (f25 * f25));
        float f26 = f20 - sqrt;
        float f27 = f20 + sqrt;
        float degrees = (float) Math.toDegrees(Math.atan(sqrt / f25));
        float f28 = (90.0f - degrees) + f10;
        c2372o.m12908m(f26, 0.0f);
        float f29 = f19 * 2.0f;
        c2372o.m12900a(f26 - f19, 0.0f, f26 + f19, f29, 270.0f, degrees);
        if (z5) {
            f12 = f20 - f18;
            f13 = (-f18) - f9;
            f11 = f20 + f18;
            f14 = f18 - f9;
            f15 = 180.0f - f28;
            f16 = (f28 * 2.0f) - 180.0f;
        } else {
            float f30 = this.f7194f;
            float f31 = f23 * 2.0f;
            float f32 = f20 - f18;
            c2372o.m12900a(f32, -(f23 + f30), f32 + f30 + f31, f30 + f23, 180.0f - f28, ((f28 * 2.0f) - 180.0f) / 2.0f);
            f11 = f20 + f18;
            float f33 = this.f7194f;
            c2372o.m12908m(f11 - ((f33 / 2.0f) + f23), f33 + f23);
            float f34 = this.f7194f;
            f12 = f11 - (f31 + f34);
            f13 = -(f23 + f34);
            f14 = f34 + f23;
            f15 = 90.0f;
            f16 = f28 - 90.0f;
        }
        c2372o.m12900a(f12, f13, f11, f14, f15, f16);
        c2372o.m12900a(f27 - f19, 0.0f, f27 + f19, f29, 270.0f - degrees, degrees);
        c2372o.m12908m(f6, 0.0f);
    }

    /* renamed from: c */
    float m8717c() {
        return this.f7196h;
    }

    /* renamed from: d */
    public float m8718d() {
        return this.f7198j;
    }

    /* renamed from: e */
    float m8719e() {
        return this.f7194f;
    }

    /* renamed from: g */
    float m8720g() {
        return this.f7193c;
    }

    /* renamed from: h */
    public float m8721h() {
        return this.f7195g;
    }

    /* renamed from: i */
    public float m8722i() {
        return this.f7197i;
    }

    /* renamed from: j */
    void m8723j(float f6) {
        if (f6 < 0.0f) {
            throw new IllegalArgumentException("cradleVerticalOffset must be positive.");
        }
        this.f7196h = f6;
    }

    /* renamed from: k */
    public void m8724k(float f6) {
        this.f7198j = f6;
    }

    /* renamed from: l */
    void m8725l(float f6) {
        this.f7194f = f6;
    }

    /* renamed from: m */
    void m8726m(float f6) {
        this.f7193c = f6;
    }

    /* renamed from: n */
    public void m8727n(float f6) {
        this.f7195g = f6;
    }

    /* renamed from: o */
    void m8728o(float f6) {
        this.f7197i = f6;
    }
}
