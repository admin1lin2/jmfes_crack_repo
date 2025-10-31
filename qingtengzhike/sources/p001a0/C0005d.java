package p001a0;

import android.os.Looper;
import android.util.AndroidRuntimeException;
import p001a0.AbstractC0003b;

/* renamed from: a0.d */
/* loaded from: classes.dex */
public final class C0005d extends AbstractC0003b<C0005d> {

    /* renamed from: A */
    private C0006e f43A;

    /* renamed from: B */
    private float f44B;

    /* renamed from: C */
    private boolean f45C;

    public <K> C0005d(K k6, AbstractC0004c<K> abstractC0004c) {
        super(k6, abstractC0004c);
        this.f43A = null;
        this.f44B = Float.MAX_VALUE;
        this.f45C = false;
    }

    /* renamed from: o */
    private void m56o() {
        C0006e c0006e = this.f43A;
        if (c0006e == null) {
            throw new UnsupportedOperationException("Incomplete SpringAnimation: Either final position or a spring force needs to be set.");
        }
        double m63a = c0006e.m63a();
        if (m63a > this.f34g) {
            throw new UnsupportedOperationException("Final position of the spring cannot be greater than the max value.");
        }
        if (m63a < this.f35h) {
            throw new UnsupportedOperationException("Final position of the spring cannot be less than the min value.");
        }
    }

    @Override // p001a0.AbstractC0003b
    /* renamed from: i */
    public void mo22i() {
        m56o();
        this.f43A.m68g(m18d());
        super.mo22i();
    }

    @Override // p001a0.AbstractC0003b
    /* renamed from: k */
    boolean mo23k(long j6) {
        C0006e c0006e;
        double d6;
        double d7;
        long j7;
        if (this.f45C) {
            float f6 = this.f44B;
            if (f6 != Float.MAX_VALUE) {
                this.f43A.m66e(f6);
                this.f44B = Float.MAX_VALUE;
            }
            this.f29b = this.f43A.m63a();
            this.f28a = 0.0f;
            this.f45C = false;
            return true;
        }
        if (this.f44B != Float.MAX_VALUE) {
            this.f43A.m63a();
            j7 = j6 / 2;
            AbstractC0003b.o m69h = this.f43A.m69h(this.f29b, this.f28a, j7);
            this.f43A.m66e(this.f44B);
            this.f44B = Float.MAX_VALUE;
            c0006e = this.f43A;
            d6 = m69h.f40a;
            d7 = m69h.f41b;
        } else {
            c0006e = this.f43A;
            d6 = this.f29b;
            d7 = this.f28a;
            j7 = j6;
        }
        AbstractC0003b.o m69h2 = c0006e.m69h(d6, d7, j7);
        this.f29b = m69h2.f40a;
        this.f28a = m69h2.f41b;
        float max = Math.max(this.f29b, this.f35h);
        this.f29b = max;
        float min = Math.min(max, this.f34g);
        this.f29b = min;
        if (!m59n(min, this.f28a)) {
            return false;
        }
        this.f29b = this.f43A.m63a();
        this.f28a = 0.0f;
        return true;
    }

    /* renamed from: l */
    public void m57l(float f6) {
        if (m19e()) {
            this.f44B = f6;
            return;
        }
        if (this.f43A == null) {
            this.f43A = new C0006e(f6);
        }
        this.f43A.m66e(f6);
        mo22i();
    }

    /* renamed from: m */
    public boolean m58m() {
        return this.f43A.f47b > 0.0d;
    }

    /* renamed from: n */
    boolean m59n(float f6, float f7) {
        return this.f43A.m64c(f6, f7);
    }

    /* renamed from: p */
    public C0005d m60p(C0006e c0006e) {
        this.f43A = c0006e;
        return this;
    }

    /* renamed from: q */
    public void m61q() {
        if (!m58m()) {
            throw new UnsupportedOperationException("Spring animations can only come to an end when there is damping");
        }
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be started on the main thread");
        }
        if (this.f33f) {
            this.f45C = true;
        }
    }
}
