package kotlinx.coroutines.flow.internal;

import java.util.Arrays;
import kotlin.Result;
import kotlin.coroutines.InterfaceC2681c;
import kotlin.jvm.internal.C2706h;
import kotlinx.coroutines.flow.internal.AbstractC2787c;
import p041f4.C2449h;

/* renamed from: kotlinx.coroutines.flow.internal.a */
/* loaded from: classes.dex */
public abstract class AbstractC2785a<S extends AbstractC2787c<?>> {

    /* renamed from: c */
    private S[] f12570c;

    /* renamed from: f */
    private int f12571f;

    /* renamed from: g */
    private int f12572g;

    /* renamed from: e */
    protected final S m14541e() {
        S s5;
        synchronized (this) {
            S[] m14544j = m14544j();
            if (m14544j == null) {
                m14544j = mo14519g(2);
                this.f12570c = m14544j;
            } else if (m14543i() >= m14544j.length) {
                Object[] copyOf = Arrays.copyOf(m14544j, m14544j.length * 2);
                C2706h.m14204e(copyOf, "copyOf(this, newSize)");
                this.f12570c = (S[]) ((AbstractC2787c[]) copyOf);
                m14544j = (S[]) ((AbstractC2787c[]) copyOf);
            }
            int i6 = this.f12572g;
            do {
                s5 = m14544j[i6];
                if (s5 == null) {
                    s5 = mo14518f();
                    m14544j[i6] = s5;
                }
                i6++;
                if (i6 >= m14544j.length) {
                    i6 = 0;
                }
            } while (!s5.mo14545a(this));
            this.f12572g = i6;
            this.f12571f = m14543i() + 1;
        }
        return s5;
    }

    /* renamed from: f */
    protected abstract S mo14518f();

    /* renamed from: g */
    protected abstract S[] mo14519g(int i6);

    /* renamed from: h */
    protected final void m14542h(S s5) {
        int i6;
        InterfaceC2681c<C2449h>[] mo14546b;
        synchronized (this) {
            this.f12571f = m14543i() - 1;
            i6 = 0;
            if (m14543i() == 0) {
                this.f12572g = 0;
            }
            mo14546b = s5.mo14546b(this);
        }
        int length = mo14546b.length;
        while (i6 < length) {
            InterfaceC2681c<C2449h> interfaceC2681c = mo14546b[i6];
            i6++;
            if (interfaceC2681c != null) {
                Result.C2639a c2639a = Result.Companion;
                interfaceC2681c.resumeWith(Result.m17391constructorimpl(C2449h.f11828a));
            }
        }
    }

    /* renamed from: i */
    protected final int m14543i() {
        return this.f12571f;
    }

    /* renamed from: j */
    protected final S[] m14544j() {
        return this.f12570c;
    }
}
