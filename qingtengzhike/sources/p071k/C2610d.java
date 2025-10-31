package p071k;

/* renamed from: k.d */
/* loaded from: classes.dex */
public class C2610d<E> implements Cloneable {

    /* renamed from: i */
    private static final Object f12258i = new Object();

    /* renamed from: c */
    private boolean f12259c;

    /* renamed from: f */
    private long[] f12260f;

    /* renamed from: g */
    private Object[] f12261g;

    /* renamed from: h */
    private int f12262h;

    public C2610d() {
        this(10);
    }

    public C2610d(int i6) {
        this.f12259c = false;
        if (i6 == 0) {
            this.f12260f = C2609c.f12256b;
            this.f12261g = C2609c.f12257c;
        } else {
            int m13842f = C2609c.m13842f(i6);
            this.f12260f = new long[m13842f];
            this.f12261g = new Object[m13842f];
        }
    }

    /* renamed from: d */
    private void m13843d() {
        int i6 = this.f12262h;
        long[] jArr = this.f12260f;
        Object[] objArr = this.f12261g;
        int i7 = 0;
        for (int i8 = 0; i8 < i6; i8++) {
            Object obj = objArr[i8];
            if (obj != f12258i) {
                if (i8 != i7) {
                    jArr[i7] = jArr[i8];
                    objArr[i7] = obj;
                    objArr[i8] = null;
                }
                i7++;
            }
        }
        this.f12259c = false;
        this.f12262h = i7;
    }

    /* renamed from: a */
    public void m13844a(long j6, E e6) {
        int i6 = this.f12262h;
        if (i6 != 0 && j6 <= this.f12260f[i6 - 1]) {
            m13851j(j6, e6);
            return;
        }
        if (this.f12259c && i6 >= this.f12260f.length) {
            m13843d();
        }
        int i7 = this.f12262h;
        if (i7 >= this.f12260f.length) {
            int m13842f = C2609c.m13842f(i7 + 1);
            long[] jArr = new long[m13842f];
            Object[] objArr = new Object[m13842f];
            long[] jArr2 = this.f12260f;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr2 = this.f12261g;
            System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
            this.f12260f = jArr;
            this.f12261g = objArr;
        }
        this.f12260f[i7] = j6;
        this.f12261g[i7] = e6;
        this.f12262h = i7 + 1;
    }

    /* renamed from: b */
    public void m13845b() {
        int i6 = this.f12262h;
        Object[] objArr = this.f12261g;
        for (int i7 = 0; i7 < i6; i7++) {
            objArr[i7] = null;
        }
        this.f12262h = 0;
        this.f12259c = false;
    }

    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public C2610d<E> clone() {
        try {
            C2610d<E> c2610d = (C2610d) super.clone();
            c2610d.f12260f = (long[]) this.f12260f.clone();
            c2610d.f12261g = (Object[]) this.f12261g.clone();
            return c2610d;
        } catch (CloneNotSupportedException e6) {
            throw new AssertionError(e6);
        }
    }

    /* renamed from: e */
    public E m13847e(long j6) {
        return m13848g(j6, null);
    }

    /* renamed from: g */
    public E m13848g(long j6, E e6) {
        E e7;
        int m13838b = C2609c.m13838b(this.f12260f, this.f12262h, j6);
        return (m13838b < 0 || (e7 = (E) this.f12261g[m13838b]) == f12258i) ? e6 : e7;
    }

    /* renamed from: h */
    public int m13849h(long j6) {
        if (this.f12259c) {
            m13843d();
        }
        return C2609c.m13838b(this.f12260f, this.f12262h, j6);
    }

    /* renamed from: i */
    public long m13850i(int i6) {
        if (this.f12259c) {
            m13843d();
        }
        return this.f12260f[i6];
    }

    /* renamed from: j */
    public void m13851j(long j6, E e6) {
        int m13838b = C2609c.m13838b(this.f12260f, this.f12262h, j6);
        if (m13838b >= 0) {
            this.f12261g[m13838b] = e6;
            return;
        }
        int i6 = ~m13838b;
        int i7 = this.f12262h;
        if (i6 < i7) {
            Object[] objArr = this.f12261g;
            if (objArr[i6] == f12258i) {
                this.f12260f[i6] = j6;
                objArr[i6] = e6;
                return;
            }
        }
        if (this.f12259c && i7 >= this.f12260f.length) {
            m13843d();
            i6 = ~C2609c.m13838b(this.f12260f, this.f12262h, j6);
        }
        int i8 = this.f12262h;
        if (i8 >= this.f12260f.length) {
            int m13842f = C2609c.m13842f(i8 + 1);
            long[] jArr = new long[m13842f];
            Object[] objArr2 = new Object[m13842f];
            long[] jArr2 = this.f12260f;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr3 = this.f12261g;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f12260f = jArr;
            this.f12261g = objArr2;
        }
        int i9 = this.f12262h;
        if (i9 - i6 != 0) {
            long[] jArr3 = this.f12260f;
            int i10 = i6 + 1;
            System.arraycopy(jArr3, i6, jArr3, i10, i9 - i6);
            Object[] objArr4 = this.f12261g;
            System.arraycopy(objArr4, i6, objArr4, i10, this.f12262h - i6);
        }
        this.f12260f[i6] = j6;
        this.f12261g[i6] = e6;
        this.f12262h++;
    }

    /* renamed from: k */
    public void m13852k(long j6) {
        int m13838b = C2609c.m13838b(this.f12260f, this.f12262h, j6);
        if (m13838b >= 0) {
            Object[] objArr = this.f12261g;
            Object obj = objArr[m13838b];
            Object obj2 = f12258i;
            if (obj != obj2) {
                objArr[m13838b] = obj2;
                this.f12259c = true;
            }
        }
    }

    /* renamed from: l */
    public void m13853l(int i6) {
        Object[] objArr = this.f12261g;
        Object obj = objArr[i6];
        Object obj2 = f12258i;
        if (obj != obj2) {
            objArr[i6] = obj2;
            this.f12259c = true;
        }
    }

    /* renamed from: m */
    public int m13854m() {
        if (this.f12259c) {
            m13843d();
        }
        return this.f12262h;
    }

    /* renamed from: n */
    public E m13855n(int i6) {
        if (this.f12259c) {
            m13843d();
        }
        return (E) this.f12261g[i6];
    }

    public String toString() {
        if (m13854m() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f12262h * 28);
        sb.append('{');
        for (int i6 = 0; i6 < this.f12262h; i6++) {
            if (i6 > 0) {
                sb.append(", ");
            }
            sb.append(m13850i(i6));
            sb.append('=');
            E m13855n = m13855n(i6);
            if (m13855n != this) {
                sb.append(m13855n);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
