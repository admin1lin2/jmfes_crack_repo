package kotlinx.coroutines.internal;

import java.lang.Comparable;
import java.util.Arrays;
import kotlin.jvm.internal.C2706h;
import kotlinx.coroutines.internal.InterfaceC2818e0;

/* renamed from: kotlinx.coroutines.internal.d0 */
/* loaded from: classes.dex */
public class C2816d0<T extends InterfaceC2818e0 & Comparable<? super T>> {
    private volatile /* synthetic */ int _size = 0;

    /* renamed from: a */
    private T[] f12612a;

    /* renamed from: f */
    private final T[] m14642f() {
        T[] tArr = this.f12612a;
        if (tArr == null) {
            T[] tArr2 = (T[]) new InterfaceC2818e0[4];
            this.f12612a = tArr2;
            return tArr2;
        }
        if (m14649c() < tArr.length) {
            return tArr;
        }
        Object[] copyOf = Arrays.copyOf(tArr, m14649c() * 2);
        C2706h.m14204e(copyOf, "copyOf(this, newSize)");
        T[] tArr3 = (T[]) ((InterfaceC2818e0[]) copyOf);
        this.f12612a = tArr3;
        return tArr3;
    }

    /* renamed from: j */
    private final void m14643j(int i6) {
        this._size = i6;
    }

    /* renamed from: k */
    private final void m14644k(int i6) {
        while (true) {
            int i7 = (i6 * 2) + 1;
            if (i7 >= m14649c()) {
                return;
            }
            T[] tArr = this.f12612a;
            C2706h.m14202c(tArr);
            int i8 = i7 + 1;
            if (i8 < m14649c()) {
                T t5 = tArr[i8];
                C2706h.m14202c(t5);
                T t6 = tArr[i7];
                C2706h.m14202c(t6);
                if (((Comparable) t5).compareTo(t6) < 0) {
                    i7 = i8;
                }
            }
            T t7 = tArr[i6];
            C2706h.m14202c(t7);
            T t8 = tArr[i7];
            C2706h.m14202c(t8);
            if (((Comparable) t7).compareTo(t8) <= 0) {
                return;
            }
            m14646m(i6, i7);
            i6 = i7;
        }
    }

    /* renamed from: l */
    private final void m14645l(int i6) {
        while (i6 > 0) {
            T[] tArr = this.f12612a;
            C2706h.m14202c(tArr);
            int i7 = (i6 - 1) / 2;
            T t5 = tArr[i7];
            C2706h.m14202c(t5);
            T t6 = tArr[i6];
            C2706h.m14202c(t6);
            if (((Comparable) t5).compareTo(t6) <= 0) {
                return;
            }
            m14646m(i6, i7);
            i6 = i7;
        }
    }

    /* renamed from: m */
    private final void m14646m(int i6, int i7) {
        T[] tArr = this.f12612a;
        C2706h.m14202c(tArr);
        T t5 = tArr[i7];
        C2706h.m14202c(t5);
        T t6 = tArr[i6];
        C2706h.m14202c(t6);
        tArr[i6] = t5;
        tArr[i7] = t6;
        t5.setIndex(i6);
        t6.setIndex(i7);
    }

    /* renamed from: a */
    public final void m14647a(T t5) {
        t5.mo14655b(this);
        T[] m14642f = m14642f();
        int m14649c = m14649c();
        m14643j(m14649c + 1);
        m14642f[m14649c] = t5;
        t5.setIndex(m14649c);
        m14645l(m14649c);
    }

    /* renamed from: b */
    public final T m14648b() {
        T[] tArr = this.f12612a;
        if (tArr == null) {
            return null;
        }
        return tArr[0];
    }

    /* renamed from: c */
    public final int m14649c() {
        return this._size;
    }

    /* renamed from: d */
    public final boolean m14650d() {
        return m14649c() == 0;
    }

    /* renamed from: e */
    public final T m14651e() {
        T m14648b;
        synchronized (this) {
            m14648b = m14648b();
        }
        return m14648b;
    }

    /* renamed from: g */
    public final boolean m14652g(T t5) {
        boolean z5;
        synchronized (this) {
            if (t5.mo14656c() == null) {
                z5 = false;
            } else {
                m14653h(t5.getIndex());
                z5 = true;
            }
        }
        return z5;
    }

    /* renamed from: h */
    public final T m14653h(int i6) {
        T[] tArr = this.f12612a;
        C2706h.m14202c(tArr);
        m14643j(m14649c() - 1);
        if (i6 < m14649c()) {
            m14646m(i6, m14649c());
            int i7 = (i6 - 1) / 2;
            if (i6 > 0) {
                T t5 = tArr[i6];
                C2706h.m14202c(t5);
                T t6 = tArr[i7];
                C2706h.m14202c(t6);
                if (((Comparable) t5).compareTo(t6) < 0) {
                    m14646m(i6, i7);
                    m14645l(i7);
                }
            }
            m14644k(i6);
        }
        T t7 = tArr[m14649c()];
        C2706h.m14202c(t7);
        t7.mo14655b(null);
        t7.setIndex(-1);
        tArr[m14649c()] = null;
        return t7;
    }

    /* renamed from: i */
    public final T m14654i() {
        T m14653h;
        synchronized (this) {
            m14653h = m14649c() > 0 ? m14653h(0) : null;
        }
        return m14653h;
    }
}
