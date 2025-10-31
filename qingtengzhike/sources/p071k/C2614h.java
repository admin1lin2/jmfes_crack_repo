package p071k;

/* renamed from: k.h */
/* loaded from: classes.dex */
public class C2614h<E> implements Cloneable {

    /* renamed from: i */
    private static final Object f12293i = new Object();

    /* renamed from: c */
    private boolean f12294c;

    /* renamed from: f */
    private int[] f12295f;

    /* renamed from: g */
    private Object[] f12296g;

    /* renamed from: h */
    private int f12297h;

    public C2614h() {
        this(10);
    }

    public C2614h(int i6) {
        this.f12294c = false;
        if (i6 == 0) {
            this.f12295f = C2609c.f12255a;
            this.f12296g = C2609c.f12257c;
        } else {
            int m13841e = C2609c.m13841e(i6);
            this.f12295f = new int[m13841e];
            this.f12296g = new Object[m13841e];
        }
    }

    /* renamed from: e */
    private void m13887e() {
        int i6 = this.f12297h;
        int[] iArr = this.f12295f;
        Object[] objArr = this.f12296g;
        int i7 = 0;
        for (int i8 = 0; i8 < i6; i8++) {
            Object obj = objArr[i8];
            if (obj != f12293i) {
                if (i8 != i7) {
                    iArr[i7] = iArr[i8];
                    objArr[i7] = obj;
                    objArr[i8] = null;
                }
                i7++;
            }
        }
        this.f12294c = false;
        this.f12297h = i7;
    }

    /* renamed from: a */
    public void m13888a(int i6, E e6) {
        int i7 = this.f12297h;
        if (i7 != 0 && i6 <= this.f12295f[i7 - 1]) {
            m13898m(i6, e6);
            return;
        }
        if (this.f12294c && i7 >= this.f12295f.length) {
            m13887e();
        }
        int i8 = this.f12297h;
        if (i8 >= this.f12295f.length) {
            int m13841e = C2609c.m13841e(i8 + 1);
            int[] iArr = new int[m13841e];
            Object[] objArr = new Object[m13841e];
            int[] iArr2 = this.f12295f;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr2 = this.f12296g;
            System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
            this.f12295f = iArr;
            this.f12296g = objArr;
        }
        this.f12295f[i8] = i6;
        this.f12296g[i8] = e6;
        this.f12297h = i8 + 1;
    }

    /* renamed from: b */
    public void m13889b() {
        int i6 = this.f12297h;
        Object[] objArr = this.f12296g;
        for (int i7 = 0; i7 < i6; i7++) {
            objArr[i7] = null;
        }
        this.f12297h = 0;
        this.f12294c = false;
    }

    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public C2614h<E> clone() {
        try {
            C2614h<E> c2614h = (C2614h) super.clone();
            c2614h.f12295f = (int[]) this.f12295f.clone();
            c2614h.f12296g = (Object[]) this.f12296g.clone();
            return c2614h;
        } catch (CloneNotSupportedException e6) {
            throw new AssertionError(e6);
        }
    }

    /* renamed from: d */
    public boolean m13891d(E e6) {
        return m13895j(e6) >= 0;
    }

    /* renamed from: g */
    public E m13892g(int i6) {
        return m13893h(i6, null);
    }

    /* renamed from: h */
    public E m13893h(int i6, E e6) {
        E e7;
        int m13837a = C2609c.m13837a(this.f12295f, this.f12297h, i6);
        return (m13837a < 0 || (e7 = (E) this.f12296g[m13837a]) == f12293i) ? e6 : e7;
    }

    /* renamed from: i */
    public int m13894i(int i6) {
        if (this.f12294c) {
            m13887e();
        }
        return C2609c.m13837a(this.f12295f, this.f12297h, i6);
    }

    /* renamed from: j */
    public int m13895j(E e6) {
        if (this.f12294c) {
            m13887e();
        }
        for (int i6 = 0; i6 < this.f12297h; i6++) {
            if (this.f12296g[i6] == e6) {
                return i6;
            }
        }
        return -1;
    }

    /* renamed from: k */
    public boolean m13896k() {
        return m13901p() == 0;
    }

    /* renamed from: l */
    public int m13897l(int i6) {
        if (this.f12294c) {
            m13887e();
        }
        return this.f12295f[i6];
    }

    /* renamed from: m */
    public void m13898m(int i6, E e6) {
        int m13837a = C2609c.m13837a(this.f12295f, this.f12297h, i6);
        if (m13837a >= 0) {
            this.f12296g[m13837a] = e6;
            return;
        }
        int i7 = ~m13837a;
        int i8 = this.f12297h;
        if (i7 < i8) {
            Object[] objArr = this.f12296g;
            if (objArr[i7] == f12293i) {
                this.f12295f[i7] = i6;
                objArr[i7] = e6;
                return;
            }
        }
        if (this.f12294c && i8 >= this.f12295f.length) {
            m13887e();
            i7 = ~C2609c.m13837a(this.f12295f, this.f12297h, i6);
        }
        int i9 = this.f12297h;
        if (i9 >= this.f12295f.length) {
            int m13841e = C2609c.m13841e(i9 + 1);
            int[] iArr = new int[m13841e];
            Object[] objArr2 = new Object[m13841e];
            int[] iArr2 = this.f12295f;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr3 = this.f12296g;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f12295f = iArr;
            this.f12296g = objArr2;
        }
        int i10 = this.f12297h;
        if (i10 - i7 != 0) {
            int[] iArr3 = this.f12295f;
            int i11 = i7 + 1;
            System.arraycopy(iArr3, i7, iArr3, i11, i10 - i7);
            Object[] objArr4 = this.f12296g;
            System.arraycopy(objArr4, i7, objArr4, i11, this.f12297h - i7);
        }
        this.f12295f[i7] = i6;
        this.f12296g[i7] = e6;
        this.f12297h++;
    }

    /* renamed from: n */
    public void m13899n(int i6) {
        Object[] objArr = this.f12296g;
        Object obj = objArr[i6];
        Object obj2 = f12293i;
        if (obj != obj2) {
            objArr[i6] = obj2;
            this.f12294c = true;
        }
    }

    /* renamed from: o */
    public E m13900o(int i6, E e6) {
        int m13894i = m13894i(i6);
        if (m13894i < 0) {
            return null;
        }
        Object[] objArr = this.f12296g;
        E e7 = (E) objArr[m13894i];
        objArr[m13894i] = e6;
        return e7;
    }

    /* renamed from: p */
    public int m13901p() {
        if (this.f12294c) {
            m13887e();
        }
        return this.f12297h;
    }

    /* renamed from: q */
    public E m13902q(int i6) {
        if (this.f12294c) {
            m13887e();
        }
        return (E) this.f12296g[i6];
    }

    public String toString() {
        if (m13901p() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f12297h * 28);
        sb.append('{');
        for (int i6 = 0; i6 < this.f12297h; i6++) {
            if (i6 > 0) {
                sb.append(", ");
            }
            sb.append(m13897l(i6));
            sb.append('=');
            E m13902q = m13902q(i6);
            if (m13902q != this) {
                sb.append(m13902q);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
