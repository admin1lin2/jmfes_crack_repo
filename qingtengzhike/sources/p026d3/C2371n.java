package p026d3;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;

/* renamed from: d3.n */
/* loaded from: classes.dex */
public class C2371n {

    /* renamed from: a */
    private final C2372o[] f11495a = new C2372o[4];

    /* renamed from: b */
    private final Matrix[] f11496b = new Matrix[4];

    /* renamed from: c */
    private final Matrix[] f11497c = new Matrix[4];

    /* renamed from: d */
    private final PointF f11498d = new PointF();

    /* renamed from: e */
    private final Path f11499e = new Path();

    /* renamed from: f */
    private final Path f11500f = new Path();

    /* renamed from: g */
    private final C2372o f11501g = new C2372o();

    /* renamed from: h */
    private final float[] f11502h = new float[2];

    /* renamed from: i */
    private final float[] f11503i = new float[2];

    /* renamed from: j */
    private final Path f11504j = new Path();

    /* renamed from: k */
    private final Path f11505k = new Path();

    /* renamed from: l */
    private boolean f11506l = true;

    /* renamed from: d3.n$a */
    private static class a {

        /* renamed from: a */
        static final C2371n f11507a = new C2371n();
    }

    /* renamed from: d3.n$b */
    public interface b {
        /* renamed from: a */
        void mo12805a(C2372o c2372o, Matrix matrix, int i6);

        /* renamed from: b */
        void mo12806b(C2372o c2372o, Matrix matrix, int i6);
    }

    /* renamed from: d3.n$c */
    static final class c {

        /* renamed from: a */
        public final C2370m f11508a;

        /* renamed from: b */
        public final Path f11509b;

        /* renamed from: c */
        public final RectF f11510c;

        /* renamed from: d */
        public final b f11511d;

        /* renamed from: e */
        public final float f11512e;

        c(C2370m c2370m, float f6, RectF rectF, b bVar, Path path) {
            this.f11511d = bVar;
            this.f11508a = c2370m;
            this.f11512e = f6;
            this.f11510c = rectF;
            this.f11509b = path;
        }
    }

    public C2371n() {
        for (int i6 = 0; i6 < 4; i6++) {
            this.f11495a[i6] = new C2372o();
            this.f11496b[i6] = new Matrix();
            this.f11497c[i6] = new Matrix();
        }
    }

    /* renamed from: a */
    private float m12876a(int i6) {
        return ((i6 + 1) % 4) * 90;
    }

    /* renamed from: b */
    private void m12877b(c cVar, int i6) {
        this.f11502h[0] = this.f11495a[i6].m12906k();
        this.f11502h[1] = this.f11495a[i6].m12907l();
        this.f11496b[i6].mapPoints(this.f11502h);
        Path path = cVar.f11509b;
        float[] fArr = this.f11502h;
        if (i6 == 0) {
            path.moveTo(fArr[0], fArr[1]);
        } else {
            path.lineTo(fArr[0], fArr[1]);
        }
        this.f11495a[i6].m12901d(this.f11496b[i6], cVar.f11509b);
        b bVar = cVar.f11511d;
        if (bVar != null) {
            bVar.mo12806b(this.f11495a[i6], this.f11496b[i6], i6);
        }
    }

    /* renamed from: c */
    private void m12878c(c cVar, int i6) {
        C2372o c2372o;
        Matrix matrix;
        Path path;
        int i7 = (i6 + 1) % 4;
        this.f11502h[0] = this.f11495a[i6].m12904i();
        this.f11502h[1] = this.f11495a[i6].m12905j();
        this.f11496b[i6].mapPoints(this.f11502h);
        this.f11503i[0] = this.f11495a[i7].m12906k();
        this.f11503i[1] = this.f11495a[i7].m12907l();
        this.f11496b[i7].mapPoints(this.f11503i);
        float f6 = this.f11502h[0];
        float[] fArr = this.f11503i;
        float max = Math.max(((float) Math.hypot(f6 - fArr[0], r1[1] - fArr[1])) - 0.001f, 0.0f);
        float m12882i = m12882i(cVar.f11510c, i6);
        this.f11501g.m12909n(0.0f, 0.0f);
        C2363f m12883j = m12883j(i6, cVar.f11508a);
        m12883j.mo8716b(max, m12882i, cVar.f11512e, this.f11501g);
        this.f11504j.reset();
        this.f11501g.m12901d(this.f11497c[i6], this.f11504j);
        if (this.f11506l && (m12883j.mo12738a() || m12885l(this.f11504j, i6) || m12885l(this.f11504j, i7))) {
            Path path2 = this.f11504j;
            path2.op(path2, this.f11500f, Path.Op.DIFFERENCE);
            this.f11502h[0] = this.f11501g.m12906k();
            this.f11502h[1] = this.f11501g.m12907l();
            this.f11497c[i6].mapPoints(this.f11502h);
            Path path3 = this.f11499e;
            float[] fArr2 = this.f11502h;
            path3.moveTo(fArr2[0], fArr2[1]);
            c2372o = this.f11501g;
            matrix = this.f11497c[i6];
            path = this.f11499e;
        } else {
            c2372o = this.f11501g;
            matrix = this.f11497c[i6];
            path = cVar.f11509b;
        }
        c2372o.m12901d(matrix, path);
        b bVar = cVar.f11511d;
        if (bVar != null) {
            bVar.mo12805a(this.f11501g, this.f11497c[i6], i6);
        }
    }

    /* renamed from: f */
    private void m12879f(int i6, RectF rectF, PointF pointF) {
        float f6;
        float f7;
        if (i6 == 1) {
            f6 = rectF.right;
        } else {
            if (i6 != 2) {
                f6 = i6 != 3 ? rectF.right : rectF.left;
                f7 = rectF.top;
                pointF.set(f6, f7);
            }
            f6 = rectF.left;
        }
        f7 = rectF.bottom;
        pointF.set(f6, f7);
    }

    /* renamed from: g */
    private InterfaceC2360c m12880g(int i6, C2370m c2370m) {
        return i6 != 1 ? i6 != 2 ? i6 != 3 ? c2370m.m12834t() : c2370m.m12832r() : c2370m.m12825j() : c2370m.m12827l();
    }

    /* renamed from: h */
    private C2361d m12881h(int i6, C2370m c2370m) {
        return i6 != 1 ? i6 != 2 ? i6 != 3 ? c2370m.m12833s() : c2370m.m12831q() : c2370m.m12824i() : c2370m.m12826k();
    }

    /* renamed from: i */
    private float m12882i(RectF rectF, int i6) {
        float centerX;
        float f6;
        float[] fArr = this.f11502h;
        C2372o c2372o = this.f11495a[i6];
        fArr[0] = c2372o.f11515c;
        fArr[1] = c2372o.f11516d;
        this.f11496b[i6].mapPoints(fArr);
        if (i6 == 1 || i6 == 3) {
            centerX = rectF.centerX();
            f6 = this.f11502h[0];
        } else {
            centerX = rectF.centerY();
            f6 = this.f11502h[1];
        }
        return Math.abs(centerX - f6);
    }

    /* renamed from: j */
    private C2363f m12883j(int i6, C2370m c2370m) {
        return i6 != 1 ? i6 != 2 ? i6 != 3 ? c2370m.m12829o() : c2370m.m12830p() : c2370m.m12828n() : c2370m.m12823h();
    }

    /* renamed from: k */
    public static C2371n m12884k() {
        return a.f11507a;
    }

    /* renamed from: l */
    private boolean m12885l(Path path, int i6) {
        this.f11505k.reset();
        this.f11495a[i6].m12901d(this.f11496b[i6], this.f11505k);
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        this.f11505k.computeBounds(rectF, true);
        path.op(this.f11505k, Path.Op.INTERSECT);
        path.computeBounds(rectF, true);
        if (rectF.isEmpty()) {
            return rectF.width() > 1.0f && rectF.height() > 1.0f;
        }
        return true;
    }

    /* renamed from: m */
    private void m12886m(c cVar, int i6) {
        m12881h(i6, cVar.f11508a).m12737b(this.f11495a[i6], 90.0f, cVar.f11512e, cVar.f11510c, m12880g(i6, cVar.f11508a));
        float m12876a = m12876a(i6);
        this.f11496b[i6].reset();
        m12879f(i6, cVar.f11510c, this.f11498d);
        Matrix matrix = this.f11496b[i6];
        PointF pointF = this.f11498d;
        matrix.setTranslate(pointF.x, pointF.y);
        this.f11496b[i6].preRotate(m12876a);
    }

    /* renamed from: n */
    private void m12887n(int i6) {
        this.f11502h[0] = this.f11495a[i6].m12904i();
        this.f11502h[1] = this.f11495a[i6].m12905j();
        this.f11496b[i6].mapPoints(this.f11502h);
        float m12876a = m12876a(i6);
        this.f11497c[i6].reset();
        Matrix matrix = this.f11497c[i6];
        float[] fArr = this.f11502h;
        matrix.setTranslate(fArr[0], fArr[1]);
        this.f11497c[i6].preRotate(m12876a);
    }

    /* renamed from: d */
    public void m12888d(C2370m c2370m, float f6, RectF rectF, Path path) {
        m12889e(c2370m, f6, rectF, null, path);
    }

    /* renamed from: e */
    public void m12889e(C2370m c2370m, float f6, RectF rectF, b bVar, Path path) {
        path.rewind();
        this.f11499e.rewind();
        this.f11500f.rewind();
        this.f11500f.addRect(rectF, Path.Direction.CW);
        c cVar = new c(c2370m, f6, rectF, bVar, path);
        for (int i6 = 0; i6 < 4; i6++) {
            m12886m(cVar, i6);
            m12887n(i6);
        }
        for (int i7 = 0; i7 < 4; i7++) {
            m12877b(cVar, i7);
            m12878c(cVar, i7);
        }
        path.close();
        this.f11499e.close();
        if (this.f11499e.isEmpty()) {
            return;
        }
        path.op(this.f11499e, Path.Op.UNION);
    }
}
