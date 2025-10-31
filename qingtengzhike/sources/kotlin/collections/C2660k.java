package kotlin.collections;

import p097n4.InterfaceC3031l;

/* renamed from: kotlin.collections.k */
/* loaded from: classes.dex */
public final class C2660k extends C2670u {
    /* renamed from: H */
    public static /* bridge */ /* synthetic */ Appendable m14052H(Iterable iterable, Appendable appendable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i6, CharSequence charSequence4, InterfaceC3031l interfaceC3031l, int i7, Object obj) {
        Appendable m14117G;
        m14117G = C2670u.m14117G(iterable, appendable, (r14 & 2) != 0 ? ", " : charSequence, (r14 & 4) != 0 ? "" : charSequence2, (r14 & 8) == 0 ? charSequence3 : "", (r14 & 16) != 0 ? -1 : i6, (r14 & 32) != 0 ? "..." : charSequence4, (r14 & 64) != 0 ? null : interfaceC3031l);
        return m14117G;
    }
}
