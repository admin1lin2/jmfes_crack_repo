package p081l2;

import com.github.barteksc.pdfviewer.util.FitPolicy;
import com.shockwave.pdfium.util.Size;
import p123r3.C3302a;

/* renamed from: l2.c */
/* loaded from: classes.dex */
public class C2937c {

    /* renamed from: a */
    private FitPolicy f12867a;

    /* renamed from: b */
    private final Size f12868b;

    /* renamed from: c */
    private final Size f12869c;

    /* renamed from: d */
    private final Size f12870d;

    /* renamed from: e */
    private C3302a f12871e;

    /* renamed from: f */
    private C3302a f12872f;

    /* renamed from: g */
    private float f12873g;

    /* renamed from: h */
    private float f12874h;

    /* renamed from: i */
    private boolean f12875i;

    /* renamed from: l2.c$a */
    static /* synthetic */ class a {

        /* renamed from: a */
        static final /* synthetic */ int[] f12876a;

        static {
            int[] iArr = new int[FitPolicy.values().length];
            f12876a = iArr;
            try {
                iArr[FitPolicy.HEIGHT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12876a[FitPolicy.BOTH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public C2937c(FitPolicy fitPolicy, Size size, Size size2, Size size3, boolean z5) {
        this.f12867a = fitPolicy;
        this.f12868b = size;
        this.f12869c = size2;
        this.f12870d = size3;
        this.f12875i = z5;
        m15056b();
    }

    /* renamed from: b */
    private void m15056b() {
        int i6 = a.f12876a[this.f12867a.ordinal()];
        if (i6 == 1) {
            C3302a m15058d = m15058d(this.f12869c, this.f12870d.m12473a());
            this.f12872f = m15058d;
            this.f12874h = m15058d.m16622a() / this.f12869c.m12473a();
            this.f12871e = m15058d(this.f12868b, r0.m12473a() * this.f12874h);
            return;
        }
        if (i6 != 2) {
            C3302a m15059e = m15059e(this.f12868b, this.f12870d.m12474b());
            this.f12871e = m15059e;
            this.f12873g = m15059e.m16623b() / this.f12868b.m12474b();
            this.f12872f = m15059e(this.f12869c, r0.m12474b() * this.f12873g);
            return;
        }
        float m16623b = m15057c(this.f12868b, this.f12870d.m12474b(), this.f12870d.m12473a()).m16623b() / this.f12868b.m12474b();
        C3302a m15057c = m15057c(this.f12869c, r1.m12474b() * m16623b, this.f12870d.m12473a());
        this.f12872f = m15057c;
        this.f12874h = m15057c.m16622a() / this.f12869c.m12473a();
        C3302a m15057c2 = m15057c(this.f12868b, this.f12870d.m12474b(), this.f12868b.m12473a() * this.f12874h);
        this.f12871e = m15057c2;
        this.f12873g = m15057c2.m16623b() / this.f12868b.m12474b();
    }

    /* renamed from: c */
    private C3302a m15057c(Size size, float f6, float f7) {
        float m12474b = size.m12474b() / size.m12473a();
        float floor = (float) Math.floor(f6 / m12474b);
        if (floor > f7) {
            f6 = (float) Math.floor(m12474b * f7);
        } else {
            f7 = floor;
        }
        return new C3302a(f6, f7);
    }

    /* renamed from: d */
    private C3302a m15058d(Size size, float f6) {
        return new C3302a((float) Math.floor(f6 / (size.m12473a() / size.m12474b())), f6);
    }

    /* renamed from: e */
    private C3302a m15059e(Size size, float f6) {
        return new C3302a(f6, (float) Math.floor(f6 / (size.m12474b() / size.m12473a())));
    }

    /* renamed from: a */
    public C3302a m15060a(Size size) {
        if (size.m12474b() <= 0 || size.m12473a() <= 0) {
            return new C3302a(0.0f, 0.0f);
        }
        float m12474b = this.f12875i ? this.f12870d.m12474b() : size.m12474b() * this.f12873g;
        float m12473a = this.f12875i ? this.f12870d.m12473a() : size.m12473a() * this.f12874h;
        int i6 = a.f12876a[this.f12867a.ordinal()];
        return i6 != 1 ? i6 != 2 ? m15059e(size, m12474b) : m15057c(size, m12474b, m12473a) : m15058d(size, m12473a);
    }

    /* renamed from: f */
    public C3302a m15061f() {
        return this.f12872f;
    }

    /* renamed from: g */
    public C3302a m15062g() {
        return this.f12871e;
    }
}
