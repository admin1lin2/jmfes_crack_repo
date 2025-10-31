package p071k;

import java.util.ConcurrentModificationException;
import java.util.Map;

/* renamed from: k.g */
/* loaded from: classes.dex */
public class C2613g<K, V> {

    /* renamed from: h */
    static Object[] f12286h;

    /* renamed from: i */
    static int f12287i;

    /* renamed from: j */
    static Object[] f12288j;

    /* renamed from: k */
    static int f12289k;

    /* renamed from: c */
    int[] f12290c;

    /* renamed from: f */
    Object[] f12291f;

    /* renamed from: g */
    int f12292g;

    public C2613g() {
        this.f12290c = C2609c.f12255a;
        this.f12291f = C2609c.f12257c;
        this.f12292g = 0;
    }

    public C2613g(int i6) {
        if (i6 == 0) {
            this.f12290c = C2609c.f12255a;
            this.f12291f = C2609c.f12257c;
        } else {
            m13874a(i6);
        }
        this.f12292g = 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2613g(C2613g<K, V> c2613g) {
        this();
        if (c2613g != 0) {
            mo13883j(c2613g);
        }
    }

    /* renamed from: a */
    private void m13874a(int i6) {
        if (i6 == 8) {
            synchronized (C2613g.class) {
                Object[] objArr = f12288j;
                if (objArr != null) {
                    this.f12291f = objArr;
                    f12288j = (Object[]) objArr[0];
                    this.f12290c = (int[]) objArr[1];
                    objArr[1] = null;
                    objArr[0] = null;
                    f12289k--;
                    return;
                }
            }
        } else if (i6 == 4) {
            synchronized (C2613g.class) {
                Object[] objArr2 = f12286h;
                if (objArr2 != null) {
                    this.f12291f = objArr2;
                    f12286h = (Object[]) objArr2[0];
                    this.f12290c = (int[]) objArr2[1];
                    objArr2[1] = null;
                    objArr2[0] = null;
                    f12287i--;
                    return;
                }
            }
        }
        this.f12290c = new int[i6];
        this.f12291f = new Object[i6 << 1];
    }

    /* renamed from: b */
    private static int m13875b(int[] iArr, int i6, int i7) {
        try {
            return C2609c.m13837a(iArr, i6, i7);
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    /* renamed from: d */
    private static void m13876d(int[] iArr, Object[] objArr, int i6) {
        if (iArr.length == 8) {
            synchronized (C2613g.class) {
                if (f12289k < 10) {
                    objArr[0] = f12288j;
                    objArr[1] = iArr;
                    for (int i7 = (i6 << 1) - 1; i7 >= 2; i7--) {
                        objArr[i7] = null;
                    }
                    f12288j = objArr;
                    f12289k++;
                }
            }
            return;
        }
        if (iArr.length == 4) {
            synchronized (C2613g.class) {
                if (f12287i < 10) {
                    objArr[0] = f12286h;
                    objArr[1] = iArr;
                    for (int i8 = (i6 << 1) - 1; i8 >= 2; i8--) {
                        objArr[i8] = null;
                    }
                    f12286h = objArr;
                    f12287i++;
                }
            }
        }
    }

    /* renamed from: c */
    public void m13877c(int i6) {
        int i7 = this.f12292g;
        int[] iArr = this.f12290c;
        if (iArr.length < i6) {
            Object[] objArr = this.f12291f;
            m13874a(i6);
            if (this.f12292g > 0) {
                System.arraycopy(iArr, 0, this.f12290c, 0, i7);
                System.arraycopy(objArr, 0, this.f12291f, 0, i7 << 1);
            }
            m13876d(iArr, objArr, i7);
        }
        if (this.f12292g != i7) {
            throw new ConcurrentModificationException();
        }
    }

    public void clear() {
        int i6 = this.f12292g;
        if (i6 > 0) {
            int[] iArr = this.f12290c;
            Object[] objArr = this.f12291f;
            this.f12290c = C2609c.f12255a;
            this.f12291f = C2609c.f12257c;
            this.f12292g = 0;
            m13876d(iArr, objArr, i6);
        }
        if (this.f12292g > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public boolean containsKey(Object obj) {
        return m13879f(obj) >= 0;
    }

    public boolean containsValue(Object obj) {
        return m13881h(obj) >= 0;
    }

    /* renamed from: e */
    int m13878e(Object obj, int i6) {
        int i7 = this.f12292g;
        if (i7 == 0) {
            return -1;
        }
        int m13875b = m13875b(this.f12290c, i7, i6);
        if (m13875b < 0 || obj.equals(this.f12291f[m13875b << 1])) {
            return m13875b;
        }
        int i8 = m13875b + 1;
        while (i8 < i7 && this.f12290c[i8] == i6) {
            if (obj.equals(this.f12291f[i8 << 1])) {
                return i8;
            }
            i8++;
        }
        for (int i9 = m13875b - 1; i9 >= 0 && this.f12290c[i9] == i6; i9--) {
            if (obj.equals(this.f12291f[i9 << 1])) {
                return i9;
            }
        }
        return ~i8;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2613g) {
            C2613g c2613g = (C2613g) obj;
            if (size() != c2613g.size()) {
                return false;
            }
            for (int i6 = 0; i6 < this.f12292g; i6++) {
                try {
                    K m13882i = m13882i(i6);
                    V m13886m = m13886m(i6);
                    Object obj2 = c2613g.get(m13882i);
                    if (m13886m == null) {
                        if (obj2 != null || !c2613g.containsKey(m13882i)) {
                            return false;
                        }
                    } else if (!m13886m.equals(obj2)) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                    return false;
                }
            }
            return true;
        }
        if (obj instanceof Map) {
            Map map = (Map) obj;
            if (size() != map.size()) {
                return false;
            }
            for (int i7 = 0; i7 < this.f12292g; i7++) {
                try {
                    K m13882i2 = m13882i(i7);
                    V m13886m2 = m13886m(i7);
                    Object obj3 = map.get(m13882i2);
                    if (m13886m2 == null) {
                        if (obj3 != null || !map.containsKey(m13882i2)) {
                            return false;
                        }
                    } else if (!m13886m2.equals(obj3)) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused2) {
                }
            }
            return true;
        }
        return false;
    }

    /* renamed from: f */
    public int m13879f(Object obj) {
        return obj == null ? m13880g() : m13878e(obj, obj.hashCode());
    }

    /* renamed from: g */
    int m13880g() {
        int i6 = this.f12292g;
        if (i6 == 0) {
            return -1;
        }
        int m13875b = m13875b(this.f12290c, i6, 0);
        if (m13875b < 0 || this.f12291f[m13875b << 1] == null) {
            return m13875b;
        }
        int i7 = m13875b + 1;
        while (i7 < i6 && this.f12290c[i7] == 0) {
            if (this.f12291f[i7 << 1] == null) {
                return i7;
            }
            i7++;
        }
        for (int i8 = m13875b - 1; i8 >= 0 && this.f12290c[i8] == 0; i8--) {
            if (this.f12291f[i8 << 1] == null) {
                return i8;
            }
        }
        return ~i7;
    }

    public V get(Object obj) {
        return getOrDefault(obj, null);
    }

    public V getOrDefault(Object obj, V v5) {
        int m13879f = m13879f(obj);
        return m13879f >= 0 ? (V) this.f12291f[(m13879f << 1) + 1] : v5;
    }

    /* renamed from: h */
    int m13881h(Object obj) {
        int i6 = this.f12292g * 2;
        Object[] objArr = this.f12291f;
        if (obj == null) {
            for (int i7 = 1; i7 < i6; i7 += 2) {
                if (objArr[i7] == null) {
                    return i7 >> 1;
                }
            }
            return -1;
        }
        for (int i8 = 1; i8 < i6; i8 += 2) {
            if (obj.equals(objArr[i8])) {
                return i8 >> 1;
            }
        }
        return -1;
    }

    public int hashCode() {
        int[] iArr = this.f12290c;
        Object[] objArr = this.f12291f;
        int i6 = this.f12292g;
        int i7 = 1;
        int i8 = 0;
        int i9 = 0;
        while (i8 < i6) {
            Object obj = objArr[i7];
            i9 += (obj == null ? 0 : obj.hashCode()) ^ iArr[i8];
            i8++;
            i7 += 2;
        }
        return i9;
    }

    /* renamed from: i */
    public K m13882i(int i6) {
        return (K) this.f12291f[i6 << 1];
    }

    public boolean isEmpty() {
        return this.f12292g <= 0;
    }

    /* renamed from: j */
    public void mo13883j(C2613g<? extends K, ? extends V> c2613g) {
        int i6 = c2613g.f12292g;
        m13877c(this.f12292g + i6);
        if (this.f12292g != 0) {
            for (int i7 = 0; i7 < i6; i7++) {
                put(c2613g.m13882i(i7), c2613g.m13886m(i7));
            }
        } else if (i6 > 0) {
            System.arraycopy(c2613g.f12290c, 0, this.f12290c, 0, i6);
            System.arraycopy(c2613g.f12291f, 0, this.f12291f, 0, i6 << 1);
            this.f12292g = i6;
        }
    }

    /* renamed from: k */
    public V mo13884k(int i6) {
        Object[] objArr = this.f12291f;
        int i7 = i6 << 1;
        V v5 = (V) objArr[i7 + 1];
        int i8 = this.f12292g;
        int i9 = 0;
        if (i8 <= 1) {
            m13876d(this.f12290c, objArr, i8);
            this.f12290c = C2609c.f12255a;
            this.f12291f = C2609c.f12257c;
        } else {
            int i10 = i8 - 1;
            int[] iArr = this.f12290c;
            if (iArr.length <= 8 || i8 >= iArr.length / 3) {
                if (i6 < i10) {
                    int i11 = i6 + 1;
                    int i12 = i10 - i6;
                    System.arraycopy(iArr, i11, iArr, i6, i12);
                    Object[] objArr2 = this.f12291f;
                    System.arraycopy(objArr2, i11 << 1, objArr2, i7, i12 << 1);
                }
                Object[] objArr3 = this.f12291f;
                int i13 = i10 << 1;
                objArr3[i13] = null;
                objArr3[i13 + 1] = null;
            } else {
                m13874a(i8 > 8 ? i8 + (i8 >> 1) : 8);
                if (i8 != this.f12292g) {
                    throw new ConcurrentModificationException();
                }
                if (i6 > 0) {
                    System.arraycopy(iArr, 0, this.f12290c, 0, i6);
                    System.arraycopy(objArr, 0, this.f12291f, 0, i7);
                }
                if (i6 < i10) {
                    int i14 = i6 + 1;
                    int i15 = i10 - i6;
                    System.arraycopy(iArr, i14, this.f12290c, i6, i15);
                    System.arraycopy(objArr, i14 << 1, this.f12291f, i7, i15 << 1);
                }
            }
            i9 = i10;
        }
        if (i8 != this.f12292g) {
            throw new ConcurrentModificationException();
        }
        this.f12292g = i9;
        return v5;
    }

    /* renamed from: l */
    public V mo13885l(int i6, V v5) {
        int i7 = (i6 << 1) + 1;
        Object[] objArr = this.f12291f;
        V v6 = (V) objArr[i7];
        objArr[i7] = v5;
        return v6;
    }

    /* renamed from: m */
    public V m13886m(int i6) {
        return (V) this.f12291f[(i6 << 1) + 1];
    }

    public V put(K k6, V v5) {
        int i6;
        int m13878e;
        int i7 = this.f12292g;
        if (k6 == null) {
            m13878e = m13880g();
            i6 = 0;
        } else {
            int hashCode = k6.hashCode();
            i6 = hashCode;
            m13878e = m13878e(k6, hashCode);
        }
        if (m13878e >= 0) {
            int i8 = (m13878e << 1) + 1;
            Object[] objArr = this.f12291f;
            V v6 = (V) objArr[i8];
            objArr[i8] = v5;
            return v6;
        }
        int i9 = ~m13878e;
        int[] iArr = this.f12290c;
        if (i7 >= iArr.length) {
            int i10 = 8;
            if (i7 >= 8) {
                i10 = (i7 >> 1) + i7;
            } else if (i7 < 4) {
                i10 = 4;
            }
            Object[] objArr2 = this.f12291f;
            m13874a(i10);
            if (i7 != this.f12292g) {
                throw new ConcurrentModificationException();
            }
            int[] iArr2 = this.f12290c;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr2, 0, this.f12291f, 0, objArr2.length);
            }
            m13876d(iArr, objArr2, i7);
        }
        if (i9 < i7) {
            int[] iArr3 = this.f12290c;
            int i11 = i9 + 1;
            System.arraycopy(iArr3, i9, iArr3, i11, i7 - i9);
            Object[] objArr3 = this.f12291f;
            System.arraycopy(objArr3, i9 << 1, objArr3, i11 << 1, (this.f12292g - i9) << 1);
        }
        int i12 = this.f12292g;
        if (i7 == i12) {
            int[] iArr4 = this.f12290c;
            if (i9 < iArr4.length) {
                iArr4[i9] = i6;
                Object[] objArr4 = this.f12291f;
                int i13 = i9 << 1;
                objArr4[i13] = k6;
                objArr4[i13 + 1] = v5;
                this.f12292g = i12 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public V putIfAbsent(K k6, V v5) {
        V v6 = get(k6);
        return v6 == null ? put(k6, v5) : v6;
    }

    public V remove(Object obj) {
        int m13879f = m13879f(obj);
        if (m13879f >= 0) {
            return mo13884k(m13879f);
        }
        return null;
    }

    public boolean remove(Object obj, Object obj2) {
        int m13879f = m13879f(obj);
        if (m13879f < 0) {
            return false;
        }
        V m13886m = m13886m(m13879f);
        if (obj2 != m13886m && (obj2 == null || !obj2.equals(m13886m))) {
            return false;
        }
        mo13884k(m13879f);
        return true;
    }

    public V replace(K k6, V v5) {
        int m13879f = m13879f(k6);
        if (m13879f >= 0) {
            return mo13885l(m13879f, v5);
        }
        return null;
    }

    public boolean replace(K k6, V v5, V v6) {
        int m13879f = m13879f(k6);
        if (m13879f < 0) {
            return false;
        }
        V m13886m = m13886m(m13879f);
        if (m13886m != v5 && (v5 == null || !v5.equals(m13886m))) {
            return false;
        }
        mo13885l(m13879f, v6);
        return true;
    }

    public int size() {
        return this.f12292g;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f12292g * 28);
        sb.append('{');
        for (int i6 = 0; i6 < this.f12292g; i6++) {
            if (i6 > 0) {
                sb.append(", ");
            }
            K m13882i = m13882i(i6);
            if (m13882i != this) {
                sb.append(m13882i);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            V m13886m = m13886m(i6);
            if (m13886m != this) {
                sb.append(m13886m);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
