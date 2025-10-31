package kotlin.text;

import kotlin.jvm.internal.C2706h;
import kotlin.jvm.internal.FunctionReferenceImpl;
import p097n4.InterfaceC3031l;

/* loaded from: classes.dex */
/* synthetic */ class Regex$findAll$2 extends FunctionReferenceImpl implements InterfaceC3031l<InterfaceC2739i, InterfaceC2739i> {
    public static final Regex$findAll$2 INSTANCE = new Regex$findAll$2();

    Regex$findAll$2() {
        super(1, InterfaceC2739i.class, "next", "next()Lkotlin/text/MatchResult;", 0);
    }

    @Override // p097n4.InterfaceC3031l
    public final InterfaceC2739i invoke(InterfaceC2739i p02) {
        C2706h.m14205f(p02, "p0");
        return p02.next();
    }
}
