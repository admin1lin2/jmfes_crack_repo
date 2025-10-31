package kotlin.collections;

import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;
import p124r4.C3308f;

/* renamed from: kotlin.collections.d */
/* loaded from: classes.dex */
public final class C2649d<E> extends AbstractC2645b<E> {

    /* renamed from: h */
    public static final a f12417h = new a(null);

    /* renamed from: i */
    private static final Object[] f12418i = new Object[0];

    /* renamed from: c */
    private int f12419c;

    /* renamed from: f */
    private Object[] f12420f;

    /* renamed from: g */
    private int f12421g;

    /* renamed from: kotlin.collections.d$a */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(C2704f c2704f) {
            this();
        }

        /* renamed from: a */
        public final int m14001a(int i6, int i7) {
            int i8 = i6 + (i6 >> 1);
            if (i8 - i7 < 0) {
                i8 = i7;
            }
            return i8 - 2147483639 > 0 ? i7 > 2147483639 ? Integer.MAX_VALUE : 2147483639 : i8;
        }
    }

    public C2649d() {
        this.f12420f = f12418i;
    }

    public C2649d(int i6) {
        Object[] objArr;
        if (i6 == 0) {
            objArr = f12418i;
        } else {
            if (i6 <= 0) {
                throw new IllegalArgumentException("Illegal Capacity: " + i6);
            }
            objArr = new Object[i6];
        }
        this.f12420f = objArr;
    }

    /* renamed from: c */
    private final void m13992c(int i6, Collection<? extends E> collection) {
        Iterator<? extends E> it = collection.iterator();
        int length = this.f12420f.length;
        while (i6 < length && it.hasNext()) {
            this.f12420f[i6] = it.next();
            i6++;
        }
        int i7 = this.f12419c;
        for (int i8 = 0; i8 < i7 && it.hasNext(); i8++) {
            this.f12420f[i8] = it.next();
        }
        this.f12421g = size() + collection.size();
    }

    /* renamed from: d */
    private final void m13993d(int i6) {
        Object[] objArr = new Object[i6];
        Object[] objArr2 = this.f12420f;
        C2657h.m14028e(objArr2, objArr, 0, this.f12419c, objArr2.length);
        Object[] objArr3 = this.f12420f;
        int length = objArr3.length;
        int i7 = this.f12419c;
        C2657h.m14028e(objArr3, objArr, length - i7, 0, i7);
        this.f12419c = 0;
        this.f12420f = objArr;
    }

    /* renamed from: e */
    private final int m13994e(int i6) {
        int m14039p;
        if (i6 != 0) {
            return i6 - 1;
        }
        m14039p = C2658i.m14039p(this.f12420f);
        return m14039p;
    }

    /* renamed from: f */
    private final void m13995f(int i6) {
        int m16643b;
        if (i6 < 0) {
            throw new IllegalStateException("Deque is too big.");
        }
        Object[] objArr = this.f12420f;
        if (i6 <= objArr.length) {
            return;
        }
        if (objArr != f12418i) {
            m13993d(f12417h.m14001a(objArr.length, i6));
        } else {
            m16643b = C3308f.m16643b(i6, 10);
            this.f12420f = new Object[m16643b];
        }
    }

    /* renamed from: h */
    private final int m13996h(int i6) {
        int m14039p;
        m14039p = C2658i.m14039p(this.f12420f);
        if (i6 == m14039p) {
            return 0;
        }
        return i6 + 1;
    }

    /* renamed from: j */
    private final int m13997j(int i6) {
        return i6 < 0 ? i6 + this.f12420f.length : i6;
    }

    /* renamed from: k */
    private final int m13998k(int i6) {
        Object[] objArr = this.f12420f;
        return i6 >= objArr.length ? i6 - objArr.length : i6;
    }

    @Override // kotlin.collections.AbstractC2645b
    /* renamed from: a */
    public int mo13988a() {
        return this.f12421g;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i6, E e6) {
        AbstractC2643a.Companion.m13975c(i6, size());
        if (i6 == size()) {
            addLast(e6);
            return;
        }
        if (i6 == 0) {
            addFirst(e6);
            return;
        }
        m13995f(size() + 1);
        int m13998k = m13998k(this.f12419c + i6);
        if (i6 < ((size() + 1) >> 1)) {
            int m13994e = m13994e(m13998k);
            int m13994e2 = m13994e(this.f12419c);
            int i7 = this.f12419c;
            if (m13994e >= i7) {
                Object[] objArr = this.f12420f;
                objArr[m13994e2] = objArr[i7];
                C2657h.m14028e(objArr, objArr, i7, i7 + 1, m13994e + 1);
            } else {
                Object[] objArr2 = this.f12420f;
                C2657h.m14028e(objArr2, objArr2, i7 - 1, i7, objArr2.length);
                Object[] objArr3 = this.f12420f;
                objArr3[objArr3.length - 1] = objArr3[0];
                C2657h.m14028e(objArr3, objArr3, 0, 1, m13994e + 1);
            }
            this.f12420f[m13994e] = e6;
            this.f12419c = m13994e2;
        } else {
            int m13998k2 = m13998k(this.f12419c + size());
            Object[] objArr4 = this.f12420f;
            if (m13998k < m13998k2) {
                C2657h.m14028e(objArr4, objArr4, m13998k + 1, m13998k, m13998k2);
            } else {
                C2657h.m14028e(objArr4, objArr4, 1, 0, m13998k2);
                Object[] objArr5 = this.f12420f;
                objArr5[0] = objArr5[objArr5.length - 1];
                C2657h.m14028e(objArr5, objArr5, m13998k + 1, m13998k, objArr5.length - 1);
            }
            this.f12420f[m13998k] = e6;
        }
        this.f12421g = size() + 1;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(E e6) {
        addLast(e6);
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i6, Collection<? extends E> elements) {
        C2706h.m14205f(elements, "elements");
        AbstractC2643a.Companion.m13975c(i6, size());
        if (elements.isEmpty()) {
            return false;
        }
        if (i6 == size()) {
            return addAll(elements);
        }
        m13995f(size() + elements.size());
        int m13998k = m13998k(this.f12419c + size());
        int m13998k2 = m13998k(this.f12419c + i6);
        int size = elements.size();
        if (i6 < ((size() + 1) >> 1)) {
            int i7 = this.f12419c;
            int i8 = i7 - size;
            if (m13998k2 < i7) {
                Object[] objArr = this.f12420f;
                C2657h.m14028e(objArr, objArr, i8, i7, objArr.length);
                Object[] objArr2 = this.f12420f;
                if (size >= m13998k2) {
                    C2657h.m14028e(objArr2, objArr2, objArr2.length - size, 0, m13998k2);
                } else {
                    C2657h.m14028e(objArr2, objArr2, objArr2.length - size, 0, size);
                    Object[] objArr3 = this.f12420f;
                    C2657h.m14028e(objArr3, objArr3, 0, size, m13998k2);
                }
            } else if (i8 >= 0) {
                Object[] objArr4 = this.f12420f;
                C2657h.m14028e(objArr4, objArr4, i8, i7, m13998k2);
            } else {
                Object[] objArr5 = this.f12420f;
                i8 += objArr5.length;
                int i9 = m13998k2 - i7;
                int length = objArr5.length - i8;
                if (length >= i9) {
                    C2657h.m14028e(objArr5, objArr5, i8, i7, m13998k2);
                } else {
                    C2657h.m14028e(objArr5, objArr5, i8, i7, i7 + length);
                    Object[] objArr6 = this.f12420f;
                    C2657h.m14028e(objArr6, objArr6, 0, this.f12419c + length, m13998k2);
                }
            }
            this.f12419c = i8;
            m13992c(m13997j(m13998k2 - size), elements);
        } else {
            int i10 = m13998k2 + size;
            if (m13998k2 < m13998k) {
                int i11 = size + m13998k;
                Object[] objArr7 = this.f12420f;
                if (i11 > objArr7.length) {
                    if (i10 >= objArr7.length) {
                        i10 -= objArr7.length;
                    } else {
                        int length2 = m13998k - (i11 - objArr7.length);
                        C2657h.m14028e(objArr7, objArr7, 0, length2, m13998k);
                        Object[] objArr8 = this.f12420f;
                        C2657h.m14028e(objArr8, objArr8, i10, m13998k2, length2);
                    }
                }
                C2657h.m14028e(objArr7, objArr7, i10, m13998k2, m13998k);
            } else {
                Object[] objArr9 = this.f12420f;
                C2657h.m14028e(objArr9, objArr9, size, 0, m13998k);
                Object[] objArr10 = this.f12420f;
                if (i10 >= objArr10.length) {
                    C2657h.m14028e(objArr10, objArr10, i10 - objArr10.length, m13998k2, objArr10.length);
                } else {
                    C2657h.m14028e(objArr10, objArr10, 0, objArr10.length - size, objArr10.length);
                    Object[] objArr11 = this.f12420f;
                    C2657h.m14028e(objArr11, objArr11, i10, m13998k2, objArr11.length - size);
                }
            }
            m13992c(m13998k2, elements);
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends E> elements) {
        C2706h.m14205f(elements, "elements");
        if (elements.isEmpty()) {
            return false;
        }
        m13995f(size() + elements.size());
        m13992c(m13998k(this.f12419c + size()), elements);
        return true;
    }

    public final void addFirst(E e6) {
        m13995f(size() + 1);
        int m13994e = m13994e(this.f12419c);
        this.f12419c = m13994e;
        this.f12420f[m13994e] = e6;
        this.f12421g = size() + 1;
    }

    public final void addLast(E e6) {
        m13995f(size() + 1);
        this.f12420f[m13998k(this.f12419c + size())] = e6;
        this.f12421g = size() + 1;
    }

    @Override // kotlin.collections.AbstractC2645b
    /* renamed from: b */
    public E mo13989b(int i6) {
        AbstractC2643a.Companion.m13974b(i6, size());
        if (i6 == C2662m.m14093h(this)) {
            return removeLast();
        }
        if (i6 == 0) {
            return removeFirst();
        }
        int m13998k = m13998k(this.f12419c + i6);
        E e6 = (E) this.f12420f[m13998k];
        if (i6 < (size() >> 1)) {
            int i7 = this.f12419c;
            if (m13998k >= i7) {
                Object[] objArr = this.f12420f;
                C2657h.m14028e(objArr, objArr, i7 + 1, i7, m13998k);
            } else {
                Object[] objArr2 = this.f12420f;
                C2657h.m14028e(objArr2, objArr2, 1, 0, m13998k);
                Object[] objArr3 = this.f12420f;
                objArr3[0] = objArr3[objArr3.length - 1];
                int i8 = this.f12419c;
                C2657h.m14028e(objArr3, objArr3, i8 + 1, i8, objArr3.length - 1);
            }
            Object[] objArr4 = this.f12420f;
            int i9 = this.f12419c;
            objArr4[i9] = null;
            this.f12419c = m13996h(i9);
        } else {
            int m13998k2 = m13998k(this.f12419c + C2662m.m14093h(this));
            Object[] objArr5 = this.f12420f;
            if (m13998k <= m13998k2) {
                C2657h.m14028e(objArr5, objArr5, m13998k, m13998k + 1, m13998k2 + 1);
            } else {
                C2657h.m14028e(objArr5, objArr5, m13998k, m13998k + 1, objArr5.length);
                Object[] objArr6 = this.f12420f;
                objArr6[objArr6.length - 1] = objArr6[0];
                C2657h.m14028e(objArr6, objArr6, 0, 1, m13998k2 + 1);
            }
            this.f12420f[m13998k2] = null;
        }
        this.f12421g = size() - 1;
        return e6;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        int m13998k = m13998k(this.f12419c + size());
        int i6 = this.f12419c;
        if (i6 < m13998k) {
            C2657h.m14033j(this.f12420f, null, i6, m13998k);
        } else if (!isEmpty()) {
            Object[] objArr = this.f12420f;
            C2657h.m14033j(objArr, null, this.f12419c, objArr.length);
            C2657h.m14033j(this.f12420f, null, 0, m13998k);
        }
        this.f12419c = 0;
        this.f12421g = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final E first() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        return (E) this.f12420f[this.f12419c];
    }

    /* renamed from: g */
    public final E m13999g() {
        if (isEmpty()) {
            return null;
        }
        return (E) this.f12420f[this.f12419c];
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int i6) {
        AbstractC2643a.Companion.m13974b(i6, size());
        return (E) this.f12420f[m13998k(this.f12419c + i6)];
    }

    /* renamed from: i */
    public final E m14000i() {
        if (isEmpty()) {
            return null;
        }
        return (E) this.f12420f[m13998k(this.f12419c + C2662m.m14093h(this))];
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        int m13998k = m13998k(this.f12419c + size());
        int i6 = this.f12419c;
        if (i6 < m13998k) {
            while (i6 < m13998k) {
                if (!C2706h.m14200a(obj, this.f12420f[i6])) {
                    i6++;
                }
            }
            return -1;
        }
        if (i6 < m13998k) {
            return -1;
        }
        int length = this.f12420f.length;
        while (true) {
            if (i6 >= length) {
                for (int i7 = 0; i7 < m13998k; i7++) {
                    if (C2706h.m14200a(obj, this.f12420f[i7])) {
                        i6 = i7 + this.f12420f.length;
                    }
                }
                return -1;
            }
            if (C2706h.m14200a(obj, this.f12420f[i6])) {
                break;
            }
            i6++;
        }
        return i6 - this.f12419c;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return size() == 0;
    }

    public final E last() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        return (E) this.f12420f[m13998k(this.f12419c + C2662m.m14093h(this))];
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object obj) {
        int m14039p;
        int m13998k = m13998k(this.f12419c + size());
        int i6 = this.f12419c;
        if (i6 < m13998k) {
            m14039p = m13998k - 1;
            if (i6 <= m14039p) {
                while (!C2706h.m14200a(obj, this.f12420f[m14039p])) {
                    if (m14039p != i6) {
                        m14039p--;
                    }
                }
                return m14039p - this.f12419c;
            }
            return -1;
        }
        if (i6 > m13998k) {
            int i7 = m13998k - 1;
            while (true) {
                if (-1 >= i7) {
                    m14039p = C2658i.m14039p(this.f12420f);
                    int i8 = this.f12419c;
                    if (i8 <= m14039p) {
                        while (!C2706h.m14200a(obj, this.f12420f[m14039p])) {
                            if (m14039p != i8) {
                                m14039p--;
                            }
                        }
                    }
                } else {
                    if (C2706h.m14200a(obj, this.f12420f[i7])) {
                        m14039p = i7 + this.f12420f.length;
                        break;
                    }
                    i7--;
                }
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        int indexOf = indexOf(obj);
        if (indexOf == -1) {
            return false;
        }
        remove(indexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(Collection<? extends Object> elements) {
        int m13998k;
        C2706h.m14205f(elements, "elements");
        boolean z5 = false;
        z5 = false;
        z5 = false;
        if (!isEmpty()) {
            if (!(this.f12420f.length == 0)) {
                int m13998k2 = m13998k(this.f12419c + size());
                int i6 = this.f12419c;
                if (i6 < m13998k2) {
                    m13998k = i6;
                    while (i6 < m13998k2) {
                        Object obj = this.f12420f[i6];
                        if (!elements.contains(obj)) {
                            this.f12420f[m13998k] = obj;
                            m13998k++;
                        } else {
                            z5 = true;
                        }
                        i6++;
                    }
                    C2657h.m14033j(this.f12420f, null, m13998k, m13998k2);
                } else {
                    int length = this.f12420f.length;
                    int i7 = i6;
                    boolean z6 = false;
                    while (i6 < length) {
                        Object[] objArr = this.f12420f;
                        Object obj2 = objArr[i6];
                        objArr[i6] = null;
                        if (!elements.contains(obj2)) {
                            this.f12420f[i7] = obj2;
                            i7++;
                        } else {
                            z6 = true;
                        }
                        i6++;
                    }
                    m13998k = m13998k(i7);
                    for (int i8 = 0; i8 < m13998k2; i8++) {
                        Object[] objArr2 = this.f12420f;
                        Object obj3 = objArr2[i8];
                        objArr2[i8] = null;
                        if (!elements.contains(obj3)) {
                            this.f12420f[m13998k] = obj3;
                            m13998k = m13996h(m13998k);
                        } else {
                            z6 = true;
                        }
                    }
                    z5 = z6;
                }
                if (z5) {
                    this.f12421g = m13997j(m13998k - this.f12419c);
                }
            }
        }
        return z5;
    }

    public final E removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        Object[] objArr = this.f12420f;
        int i6 = this.f12419c;
        E e6 = (E) objArr[i6];
        objArr[i6] = null;
        this.f12419c = m13996h(i6);
        this.f12421g = size() - 1;
        return e6;
    }

    public final E removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        int m13998k = m13998k(this.f12419c + C2662m.m14093h(this));
        Object[] objArr = this.f12420f;
        E e6 = (E) objArr[m13998k];
        objArr[m13998k] = null;
        this.f12421g = size() - 1;
        return e6;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(Collection<? extends Object> elements) {
        int m13998k;
        C2706h.m14205f(elements, "elements");
        boolean z5 = false;
        z5 = false;
        z5 = false;
        if (!isEmpty()) {
            if (!(this.f12420f.length == 0)) {
                int m13998k2 = m13998k(this.f12419c + size());
                int i6 = this.f12419c;
                if (i6 < m13998k2) {
                    m13998k = i6;
                    while (i6 < m13998k2) {
                        Object obj = this.f12420f[i6];
                        if (elements.contains(obj)) {
                            this.f12420f[m13998k] = obj;
                            m13998k++;
                        } else {
                            z5 = true;
                        }
                        i6++;
                    }
                    C2657h.m14033j(this.f12420f, null, m13998k, m13998k2);
                } else {
                    int length = this.f12420f.length;
                    int i7 = i6;
                    boolean z6 = false;
                    while (i6 < length) {
                        Object[] objArr = this.f12420f;
                        Object obj2 = objArr[i6];
                        objArr[i6] = null;
                        if (elements.contains(obj2)) {
                            this.f12420f[i7] = obj2;
                            i7++;
                        } else {
                            z6 = true;
                        }
                        i6++;
                    }
                    m13998k = m13998k(i7);
                    for (int i8 = 0; i8 < m13998k2; i8++) {
                        Object[] objArr2 = this.f12420f;
                        Object obj3 = objArr2[i8];
                        objArr2[i8] = null;
                        if (elements.contains(obj3)) {
                            this.f12420f[m13998k] = obj3;
                            m13998k = m13996h(m13998k);
                        } else {
                            z6 = true;
                        }
                    }
                    z5 = z6;
                }
                if (z5) {
                    this.f12421g = m13997j(m13998k - this.f12419c);
                }
            }
        }
        return z5;
    }

    @Override // java.util.AbstractList, java.util.List
    public E set(int i6, E e6) {
        AbstractC2643a.Companion.m13974b(i6, size());
        int m13998k = m13998k(this.f12419c + i6);
        Object[] objArr = this.f12420f;
        E e7 = (E) objArr[m13998k];
        objArr[m13998k] = e6;
        return e7;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray() {
        return toArray(new Object[size()]);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public <T> T[] toArray(T[] array) {
        C2706h.m14205f(array, "array");
        if (array.length < size()) {
            array = (T[]) C2653f.m14021a(array, size());
        }
        int m13998k = m13998k(this.f12419c + size());
        int i6 = this.f12419c;
        if (i6 < m13998k) {
            C2657h.m14030g(this.f12420f, array, 0, i6, m13998k, 2, null);
        } else if (!isEmpty()) {
            Object[] objArr = this.f12420f;
            C2657h.m14028e(objArr, array, 0, this.f12419c, objArr.length);
            Object[] objArr2 = this.f12420f;
            C2657h.m14028e(objArr2, array, objArr2.length - this.f12419c, 0, m13998k);
        }
        if (array.length > size()) {
            array[size()] = null;
        }
        return array;
    }
}
