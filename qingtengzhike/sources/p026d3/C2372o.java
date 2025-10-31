package p026d3;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p018c3.C1380a;

/* renamed from: d3.o */
/* loaded from: classes.dex */
public class C2372o {

    /* renamed from: a */
    @Deprecated
    public float f11513a;

    /* renamed from: b */
    @Deprecated
    public float f11514b;

    /* renamed from: c */
    @Deprecated
    public float f11515c;

    /* renamed from: d */
    @Deprecated
    public float f11516d;

    /* renamed from: e */
    @Deprecated
    public float f11517e;

    /* renamed from: f */
    @Deprecated
    public float f11518f;

    /* renamed from: g */
    private final List<f> f11519g = new ArrayList();

    /* renamed from: h */
    private final List<g> f11520h = new ArrayList();

    /* renamed from: i */
    private boolean f11521i;

    /* renamed from: d3.o$a */
    class a extends g {

        /* renamed from: c */
        final /* synthetic */ List f11522c;

        /* renamed from: d */
        final /* synthetic */ Matrix f11523d;

        a(List list, Matrix matrix) {
            this.f11522c = list;
            this.f11523d = matrix;
        }

        @Override // p026d3.C2372o.g
        /* renamed from: a */
        public void mo12911a(Matrix matrix, C1380a c1380a, int i6, Canvas canvas) {
            Iterator it = this.f11522c.iterator();
            while (it.hasNext()) {
                ((g) it.next()).mo12911a(this.f11523d, c1380a, i6, canvas);
            }
        }
    }

    /* renamed from: d3.o$b */
    static class b extends g {

        /* renamed from: c */
        private final d f11525c;

        public b(d dVar) {
            this.f11525c = dVar;
        }

        @Override // p026d3.C2372o.g
        /* renamed from: a */
        public void mo12911a(Matrix matrix, C1380a c1380a, int i6, Canvas canvas) {
            c1380a.m7574a(canvas, matrix, new RectF(this.f11525c.m12922k(), this.f11525c.m12926o(), this.f11525c.m12923l(), this.f11525c.m12921j()), i6, this.f11525c.m12924m(), this.f11525c.m12925n());
        }
    }

    /* renamed from: d3.o$c */
    static class c extends g {

        /* renamed from: c */
        private final e f11526c;

        /* renamed from: d */
        private final float f11527d;

        /* renamed from: e */
        private final float f11528e;

        public c(e eVar, float f6, float f7) {
            this.f11526c = eVar;
            this.f11527d = f6;
            this.f11528e = f7;
        }

        @Override // p026d3.C2372o.g
        /* renamed from: a */
        public void mo12911a(Matrix matrix, C1380a c1380a, int i6, Canvas canvas) {
            RectF rectF = new RectF(0.0f, 0.0f, (float) Math.hypot(this.f11526c.f11537c - this.f11528e, this.f11526c.f11536b - this.f11527d), 0.0f);
            this.f11540a.set(matrix);
            this.f11540a.preTranslate(this.f11527d, this.f11528e);
            this.f11540a.preRotate(m12912c());
            c1380a.m7575b(canvas, this.f11540a, rectF, i6);
        }

        /* renamed from: c */
        float m12912c() {
            return (float) Math.toDegrees(Math.atan((this.f11526c.f11537c - this.f11528e) / (this.f11526c.f11536b - this.f11527d)));
        }
    }

    /* renamed from: d3.o$d */
    public static class d extends f {

        /* renamed from: h */
        private static final RectF f11529h = new RectF();

        /* renamed from: b */
        @Deprecated
        public float f11530b;

        /* renamed from: c */
        @Deprecated
        public float f11531c;

        /* renamed from: d */
        @Deprecated
        public float f11532d;

        /* renamed from: e */
        @Deprecated
        public float f11533e;

        /* renamed from: f */
        @Deprecated
        public float f11534f;

        /* renamed from: g */
        @Deprecated
        public float f11535g;

        public d(float f6, float f7, float f8, float f9) {
            m12928q(f6);
            m12932u(f7);
            m12929r(f8);
            m12927p(f9);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: j */
        public float m12921j() {
            return this.f11533e;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: k */
        public float m12922k() {
            return this.f11530b;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: l */
        public float m12923l() {
            return this.f11532d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: m */
        public float m12924m() {
            return this.f11534f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: n */
        public float m12925n() {
            return this.f11535g;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: o */
        public float m12926o() {
            return this.f11531c;
        }

        /* renamed from: p */
        private void m12927p(float f6) {
            this.f11533e = f6;
        }

        /* renamed from: q */
        private void m12928q(float f6) {
            this.f11530b = f6;
        }

        /* renamed from: r */
        private void m12929r(float f6) {
            this.f11532d = f6;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: s */
        public void m12930s(float f6) {
            this.f11534f = f6;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: t */
        public void m12931t(float f6) {
            this.f11535g = f6;
        }

        /* renamed from: u */
        private void m12932u(float f6) {
            this.f11531c = f6;
        }

        @Override // p026d3.C2372o.f
        /* renamed from: a */
        public void mo12933a(Matrix matrix, Path path) {
            Matrix matrix2 = this.f11538a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            RectF rectF = f11529h;
            rectF.set(m12922k(), m12926o(), m12923l(), m12921j());
            path.arcTo(rectF, m12924m(), m12925n(), false);
            path.transform(matrix);
        }
    }

    /* renamed from: d3.o$e */
    public static class e extends f {

        /* renamed from: b */
        private float f11536b;

        /* renamed from: c */
        private float f11537c;

        @Override // p026d3.C2372o.f
        /* renamed from: a */
        public void mo12933a(Matrix matrix, Path path) {
            Matrix matrix2 = this.f11538a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            path.lineTo(this.f11536b, this.f11537c);
            path.transform(matrix);
        }
    }

    /* renamed from: d3.o$f */
    public static abstract class f {

        /* renamed from: a */
        protected final Matrix f11538a = new Matrix();

        /* renamed from: a */
        public abstract void mo12933a(Matrix matrix, Path path);
    }

    /* renamed from: d3.o$g */
    static abstract class g {

        /* renamed from: b */
        static final Matrix f11539b = new Matrix();

        /* renamed from: a */
        final Matrix f11540a = new Matrix();

        g() {
        }

        /* renamed from: a */
        public abstract void mo12911a(Matrix matrix, C1380a c1380a, int i6, Canvas canvas);

        /* renamed from: b */
        public final void m12938b(C1380a c1380a, int i6, Canvas canvas) {
            mo12911a(f11539b, c1380a, i6, canvas);
        }
    }

    public C2372o() {
        m12909n(0.0f, 0.0f);
    }

    /* renamed from: b */
    private void m12890b(float f6) {
        if (m12892g() == f6) {
            return;
        }
        float m12892g = ((f6 - m12892g()) + 360.0f) % 360.0f;
        if (m12892g > 180.0f) {
            return;
        }
        d dVar = new d(m12904i(), m12905j(), m12904i(), m12905j());
        dVar.m12930s(m12892g());
        dVar.m12931t(m12892g);
        this.f11520h.add(new b(dVar));
        m12894p(f6);
    }

    /* renamed from: c */
    private void m12891c(g gVar, float f6, float f7) {
        m12890b(f6);
        this.f11520h.add(gVar);
        m12894p(f7);
    }

    /* renamed from: g */
    private float m12892g() {
        return this.f11517e;
    }

    /* renamed from: h */
    private float m12893h() {
        return this.f11518f;
    }

    /* renamed from: p */
    private void m12894p(float f6) {
        this.f11517e = f6;
    }

    /* renamed from: q */
    private void m12895q(float f6) {
        this.f11518f = f6;
    }

    /* renamed from: r */
    private void m12896r(float f6) {
        this.f11515c = f6;
    }

    /* renamed from: s */
    private void m12897s(float f6) {
        this.f11516d = f6;
    }

    /* renamed from: t */
    private void m12898t(float f6) {
        this.f11513a = f6;
    }

    /* renamed from: u */
    private void m12899u(float f6) {
        this.f11514b = f6;
    }

    /* renamed from: a */
    public void m12900a(float f6, float f7, float f8, float f9, float f10, float f11) {
        d dVar = new d(f6, f7, f8, f9);
        dVar.m12930s(f10);
        dVar.m12931t(f11);
        this.f11519g.add(dVar);
        b bVar = new b(dVar);
        float f12 = f10 + f11;
        boolean z5 = f11 < 0.0f;
        if (z5) {
            f10 = (f10 + 180.0f) % 360.0f;
        }
        m12891c(bVar, f10, z5 ? (180.0f + f12) % 360.0f : f12);
        double d6 = f12;
        m12896r(((f6 + f8) * 0.5f) + (((f8 - f6) / 2.0f) * ((float) Math.cos(Math.toRadians(d6)))));
        m12897s(((f7 + f9) * 0.5f) + (((f9 - f7) / 2.0f) * ((float) Math.sin(Math.toRadians(d6)))));
    }

    /* renamed from: d */
    public void m12901d(Matrix matrix, Path path) {
        int size = this.f11519g.size();
        for (int i6 = 0; i6 < size; i6++) {
            this.f11519g.get(i6).mo12933a(matrix, path);
        }
    }

    /* renamed from: e */
    boolean m12902e() {
        return this.f11521i;
    }

    /* renamed from: f */
    g m12903f(Matrix matrix) {
        m12890b(m12893h());
        return new a(new ArrayList(this.f11520h), new Matrix(matrix));
    }

    /* renamed from: i */
    float m12904i() {
        return this.f11515c;
    }

    /* renamed from: j */
    float m12905j() {
        return this.f11516d;
    }

    /* renamed from: k */
    float m12906k() {
        return this.f11513a;
    }

    /* renamed from: l */
    float m12907l() {
        return this.f11514b;
    }

    /* renamed from: m */
    public void m12908m(float f6, float f7) {
        e eVar = new e();
        eVar.f11536b = f6;
        eVar.f11537c = f7;
        this.f11519g.add(eVar);
        c cVar = new c(eVar, m12904i(), m12905j());
        m12891c(cVar, cVar.m12912c() + 270.0f, cVar.m12912c() + 270.0f);
        m12896r(f6);
        m12897s(f7);
    }

    /* renamed from: n */
    public void m12909n(float f6, float f7) {
        m12910o(f6, f7, 270.0f, 0.0f);
    }

    /* renamed from: o */
    public void m12910o(float f6, float f7, float f8, float f9) {
        m12898t(f6);
        m12899u(f7);
        m12896r(f6);
        m12897s(f7);
        m12894p(f8);
        m12895q((f8 + f9) % 360.0f);
        this.f11519g.clear();
        this.f11520h.clear();
        this.f11521i = false;
    }
}
