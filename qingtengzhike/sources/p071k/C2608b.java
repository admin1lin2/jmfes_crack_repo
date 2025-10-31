package p071k;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* renamed from: k.b */
/* loaded from: classes.dex */
public final class C2608b<E> implements Collection<E>, Set<E> {

    /* renamed from: i */
    private static final int[] f12244i = new int[0];

    /* renamed from: j */
    private static final Object[] f12245j = new Object[0];

    /* renamed from: k */
    private static Object[] f12246k;

    /* renamed from: l */
    private static int f12247l;

    /* renamed from: m */
    private static Object[] f12248m;

    /* renamed from: n */
    private static int f12249n;

    /* renamed from: c */
    private int[] f12250c;

    /* renamed from: f */
    Object[] f12251f;

    /* renamed from: g */
    int f12252g;

    /* renamed from: h */
    private AbstractC2612f<E, E> f12253h;

    /* renamed from: k.b$a */
    class a extends AbstractC2612f<E, E> {
        a() {
        }

        @Override // p071k.AbstractC2612f
        /* renamed from: a */
        protected void mo13820a() {
            C2608b.this.clear();
        }

        @Override // p071k.AbstractC2612f
        /* renamed from: b */
        protected Object mo13821b(int i6, int i7) {
            return C2608b.this.f12251f[i6];
        }

        @Override // p071k.AbstractC2612f
        /* renamed from: c */
        protected Map<E, E> mo13822c() {
            throw new UnsupportedOperationException("not a map");
        }

        @Override // p071k.AbstractC2612f
        /* renamed from: d */
        protected int mo13823d() {
            return C2608b.this.f12252g;
        }

        @Override // p071k.AbstractC2612f
        /* renamed from: e */
        protected int mo13824e(Object obj) {
            return C2608b.this.indexOf(obj);
        }

        @Override // p071k.AbstractC2612f
        /* renamed from: f */
        protected int mo13825f(Object obj) {
            return C2608b.this.indexOf(obj);
        }

        @Override // p071k.AbstractC2612f
        /* renamed from: g */
        protected void mo13826g(E e6, E e7) {
            C2608b.this.add(e6);
        }

        @Override // p071k.AbstractC2612f
        /* renamed from: h */
        protected void mo13827h(int i6) {
            C2608b.this.m13835g(i6);
        }

        @Override // p071k.AbstractC2612f
        /* renamed from: i */
        protected E mo13828i(int i6, E e6) {
            throw new UnsupportedOperationException("not a map");
        }
    }

    public C2608b() {
        this(0);
    }

    public C2608b(int i6) {
        if (i6 == 0) {
            this.f12250c = f12244i;
            this.f12251f = f12245j;
        } else {
            m13829a(i6);
        }
        this.f12252g = 0;
    }

    /* renamed from: a */
    private void m13829a(int i6) {
        if (i6 == 8) {
            synchronized (C2608b.class) {
                Object[] objArr = f12248m;
                if (objArr != null) {
                    this.f12251f = objArr;
                    f12248m = (Object[]) objArr[0];
                    this.f12250c = (int[]) objArr[1];
                    objArr[1] = null;
                    objArr[0] = null;
                    f12249n--;
                    return;
                }
            }
        } else if (i6 == 4) {
            synchronized (C2608b.class) {
                Object[] objArr2 = f12246k;
                if (objArr2 != null) {
                    this.f12251f = objArr2;
                    f12246k = (Object[]) objArr2[0];
                    this.f12250c = (int[]) objArr2[1];
                    objArr2[1] = null;
                    objArr2[0] = null;
                    f12247l--;
                    return;
                }
            }
        }
        this.f12250c = new int[i6];
        this.f12251f = new Object[i6];
    }

    /* renamed from: c */
    private static void m13830c(int[] iArr, Object[] objArr, int i6) {
        if (iArr.length == 8) {
            synchronized (C2608b.class) {
                if (f12249n < 10) {
                    objArr[0] = f12248m;
                    objArr[1] = iArr;
                    for (int i7 = i6 - 1; i7 >= 2; i7--) {
                        objArr[i7] = null;
                    }
                    f12248m = objArr;
                    f12249n++;
                }
            }
            return;
        }
        if (iArr.length == 4) {
            synchronized (C2608b.class) {
                if (f12247l < 10) {
                    objArr[0] = f12246k;
                    objArr[1] = iArr;
                    for (int i8 = i6 - 1; i8 >= 2; i8--) {
                        objArr[i8] = null;
                    }
                    f12246k = objArr;
                    f12247l++;
                }
            }
        }
    }

    /* renamed from: d */
    private AbstractC2612f<E, E> m13831d() {
        if (this.f12253h == null) {
            this.f12253h = new a();
        }
        return this.f12253h;
    }

    /* renamed from: e */
    private int m13832e(Object obj, int i6) {
        int i7 = this.f12252g;
        if (i7 == 0) {
            return -1;
        }
        int m13837a = C2609c.m13837a(this.f12250c, i7, i6);
        if (m13837a < 0 || obj.equals(this.f12251f[m13837a])) {
            return m13837a;
        }
        int i8 = m13837a + 1;
        while (i8 < i7 && this.f12250c[i8] == i6) {
            if (obj.equals(this.f12251f[i8])) {
                return i8;
            }
            i8++;
        }
        for (int i9 = m13837a - 1; i9 >= 0 && this.f12250c[i9] == i6; i9--) {
            if (obj.equals(this.f12251f[i9])) {
                return i9;
            }
        }
        return ~i8;
    }

    /* renamed from: f */
    private int m13833f() {
        int i6 = this.f12252g;
        if (i6 == 0) {
            return -1;
        }
        int m13837a = C2609c.m13837a(this.f12250c, i6, 0);
        if (m13837a < 0 || this.f12251f[m13837a] == null) {
            return m13837a;
        }
        int i7 = m13837a + 1;
        while (i7 < i6 && this.f12250c[i7] == 0) {
            if (this.f12251f[i7] == null) {
                return i7;
            }
            i7++;
        }
        for (int i8 = m13837a - 1; i8 >= 0 && this.f12250c[i8] == 0; i8--) {
            if (this.f12251f[i8] == null) {
                return i8;
            }
        }
        return ~i7;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean add(E e6) {
        int i6;
        int m13832e;
        if (e6 == null) {
            m13832e = m13833f();
            i6 = 0;
        } else {
            int hashCode = e6.hashCode();
            i6 = hashCode;
            m13832e = m13832e(e6, hashCode);
        }
        if (m13832e >= 0) {
            return false;
        }
        int i7 = ~m13832e;
        int i8 = this.f12252g;
        int[] iArr = this.f12250c;
        if (i8 >= iArr.length) {
            int i9 = 8;
            if (i8 >= 8) {
                i9 = (i8 >> 1) + i8;
            } else if (i8 < 4) {
                i9 = 4;
            }
            Object[] objArr = this.f12251f;
            m13829a(i9);
            int[] iArr2 = this.f12250c;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr, 0, this.f12251f, 0, objArr.length);
            }
            m13830c(iArr, objArr, this.f12252g);
        }
        int i10 = this.f12252g;
        if (i7 < i10) {
            int[] iArr3 = this.f12250c;
            int i11 = i7 + 1;
            System.arraycopy(iArr3, i7, iArr3, i11, i10 - i7);
            Object[] objArr2 = this.f12251f;
            System.arraycopy(objArr2, i7, objArr2, i11, this.f12252g - i7);
        }
        this.f12250c[i7] = i6;
        this.f12251f[i7] = e6;
        this.f12252g++;
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean addAll(Collection<? extends E> collection) {
        m13834b(this.f12252g + collection.size());
        Iterator<? extends E> it = collection.iterator();
        boolean z5 = false;
        while (it.hasNext()) {
            z5 |= add(it.next());
        }
        return z5;
    }

    /* renamed from: b */
    public void m13834b(int i6) {
        int[] iArr = this.f12250c;
        if (iArr.length < i6) {
            Object[] objArr = this.f12251f;
            m13829a(i6);
            int i7 = this.f12252g;
            if (i7 > 0) {
                System.arraycopy(iArr, 0, this.f12250c, 0, i7);
                System.arraycopy(objArr, 0, this.f12251f, 0, this.f12252g);
            }
            m13830c(iArr, objArr, this.f12252g);
        }
    }

    @Override // java.util.Collection, java.util.Set
    public void clear() {
        int i6 = this.f12252g;
        if (i6 != 0) {
            m13830c(this.f12250c, this.f12251f, i6);
            this.f12250c = f12244i;
            this.f12251f = f12245j;
            this.f12252g = 0;
        }
    }

    @Override // java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean containsAll(Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            if (size() != set.size()) {
                return false;
            }
            for (int i6 = 0; i6 < this.f12252g; i6++) {
                try {
                    if (!set.contains(m13836h(i6))) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                }
            }
            return true;
        }
        return false;
    }

    /* renamed from: g */
    public E m13835g(int i6) {
        Object[] objArr = this.f12251f;
        E e6 = (E) objArr[i6];
        int i7 = this.f12252g;
        if (i7 <= 1) {
            m13830c(this.f12250c, objArr, i7);
            this.f12250c = f12244i;
            this.f12251f = f12245j;
            this.f12252g = 0;
        } else {
            int[] iArr = this.f12250c;
            if (iArr.length <= 8 || i7 >= iArr.length / 3) {
                int i8 = i7 - 1;
                this.f12252g = i8;
                if (i6 < i8) {
                    int i9 = i6 + 1;
                    System.arraycopy(iArr, i9, iArr, i6, i8 - i6);
                    Object[] objArr2 = this.f12251f;
                    System.arraycopy(objArr2, i9, objArr2, i6, this.f12252g - i6);
                }
                this.f12251f[this.f12252g] = null;
            } else {
                m13829a(i7 > 8 ? i7 + (i7 >> 1) : 8);
                this.f12252g--;
                if (i6 > 0) {
                    System.arraycopy(iArr, 0, this.f12250c, 0, i6);
                    System.arraycopy(objArr, 0, this.f12251f, 0, i6);
                }
                int i10 = this.f12252g;
                if (i6 < i10) {
                    int i11 = i6 + 1;
                    System.arraycopy(iArr, i11, this.f12250c, i6, i10 - i6);
                    System.arraycopy(objArr, i11, this.f12251f, i6, this.f12252g - i6);
                }
            }
        }
        return e6;
    }

    /* renamed from: h */
    public E m13836h(int i6) {
        return (E) this.f12251f[i6];
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        int[] iArr = this.f12250c;
        int i6 = this.f12252g;
        int i7 = 0;
        for (int i8 = 0; i8 < i6; i8++) {
            i7 += iArr[i8];
        }
        return i7;
    }

    public int indexOf(Object obj) {
        return obj == null ? m13833f() : m13832e(obj, obj.hashCode());
    }

    @Override // java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return this.f12252g <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<E> iterator() {
        return m13831d().m13868m().iterator();
    }

    @Override // java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        int indexOf = indexOf(obj);
        if (indexOf < 0) {
            return false;
        }
        m13835g(indexOf);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean removeAll(Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        boolean z5 = false;
        while (it.hasNext()) {
            z5 |= remove(it.next());
        }
        return z5;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean retainAll(Collection<?> collection) {
        boolean z5 = false;
        for (int i6 = this.f12252g - 1; i6 >= 0; i6--) {
            if (!collection.contains(this.f12251f[i6])) {
                m13835g(i6);
                z5 = true;
            }
        }
        return z5;
    }

    @Override // java.util.Collection, java.util.Set
    public int size() {
        return this.f12252g;
    }

    @Override // java.util.Collection, java.util.Set
    public Object[] toArray() {
        int i6 = this.f12252g;
        Object[] objArr = new Object[i6];
        System.arraycopy(this.f12251f, 0, objArr, 0, i6);
        return objArr;
    }

    @Override // java.util.Collection, java.util.Set
    public <T> T[] toArray(T[] tArr) {
        if (tArr.length < this.f12252g) {
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), this.f12252g));
        }
        System.arraycopy(this.f12251f, 0, tArr, 0, this.f12252g);
        int length = tArr.length;
        int i6 = this.f12252g;
        if (length > i6) {
            tArr[i6] = null;
        }
        return tArr;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f12252g * 14);
        sb.append('{');
        for (int i6 = 0; i6 < this.f12252g; i6++) {
            if (i6 > 0) {
                sb.append(", ");
            }
            E m13836h = m13836h(i6);
            if (m13836h != this) {
                sb.append(m13836h);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
