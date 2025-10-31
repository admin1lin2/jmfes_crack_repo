package p063i5;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.C2706h;

/* renamed from: i5.t */
/* loaded from: classes.dex */
public final class C2574t {

    /* renamed from: a */
    public static final C2574t f12186a = new C2574t();

    /* renamed from: b */
    private static final int f12187b = 65536;

    /* renamed from: c */
    private static final C2573s f12188c = new C2573s(new byte[0], 0, 0, false, false);

    /* renamed from: d */
    private static final int f12189d;

    /* renamed from: e */
    private static final AtomicReference<C2573s>[] f12190e;

    static {
        int highestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        f12189d = highestOneBit;
        AtomicReference<C2573s>[] atomicReferenceArr = new AtomicReference[highestOneBit];
        for (int i6 = 0; i6 < highestOneBit; i6++) {
            atomicReferenceArr[i6] = new AtomicReference<>();
        }
        f12190e = atomicReferenceArr;
    }

    private C2574t() {
    }

    /* renamed from: a */
    private final AtomicReference<C2573s> m13756a() {
        return f12190e[(int) (Thread.currentThread().getId() & (f12189d - 1))];
    }

    /* renamed from: b */
    public static final void m13757b(C2573s segment) {
        AtomicReference<C2573s> m13756a;
        C2573s c2573s;
        C2573s andSet;
        C2706h.m14205f(segment, "segment");
        if (!(segment.f12184f == null && segment.f12185g == null)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (segment.f12182d || (andSet = (m13756a = f12186a.m13756a()).getAndSet((c2573s = f12188c))) == c2573s) {
            return;
        }
        int i6 = andSet != null ? andSet.f12181c : 0;
        if (i6 >= f12187b) {
            m13756a.set(andSet);
            return;
        }
        segment.f12184f = andSet;
        segment.f12180b = 0;
        segment.f12181c = i6 + 8192;
        m13756a.set(segment);
    }

    /* renamed from: c */
    public static final C2573s m13758c() {
        AtomicReference<C2573s> m13756a = f12186a.m13756a();
        C2573s c2573s = f12188c;
        C2573s andSet = m13756a.getAndSet(c2573s);
        if (andSet == c2573s) {
            return new C2573s();
        }
        if (andSet == null) {
            m13756a.set(null);
            return new C2573s();
        }
        m13756a.set(andSet.f12184f);
        andSet.f12184f = null;
        andSet.f12181c = 0;
        return andSet;
    }
}
