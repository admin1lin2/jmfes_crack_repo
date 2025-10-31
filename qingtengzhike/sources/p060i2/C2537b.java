package p060i2;

import android.graphics.Bitmap;
import android.graphics.RectF;

/* renamed from: i2.b */
/* loaded from: classes.dex */
public class C2537b {

    /* renamed from: a */
    private int f11988a;

    /* renamed from: b */
    private Bitmap f11989b;

    /* renamed from: c */
    private RectF f11990c;

    /* renamed from: d */
    private boolean f11991d;

    /* renamed from: e */
    private int f11992e;

    public C2537b(int i6, Bitmap bitmap, RectF rectF, boolean z5, int i7) {
        this.f11988a = i6;
        this.f11989b = bitmap;
        this.f11990c = rectF;
        this.f11991d = z5;
        this.f11992e = i7;
    }

    /* renamed from: a */
    public int m13486a() {
        return this.f11992e;
    }

    /* renamed from: b */
    public int m13487b() {
        return this.f11988a;
    }

    /* renamed from: c */
    public RectF m13488c() {
        return this.f11990c;
    }

    /* renamed from: d */
    public Bitmap m13489d() {
        return this.f11989b;
    }

    /* renamed from: e */
    public boolean m13490e() {
        return this.f11991d;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C2537b)) {
            return false;
        }
        C2537b c2537b = (C2537b) obj;
        return c2537b.m13487b() == this.f11988a && c2537b.m13488c().left == this.f11990c.left && c2537b.m13488c().right == this.f11990c.right && c2537b.m13488c().top == this.f11990c.top && c2537b.m13488c().bottom == this.f11990c.bottom;
    }

    /* renamed from: f */
    public void m13491f(int i6) {
        this.f11992e = i6;
    }
}
