package kotlin.coroutines;

import kotlin.Result;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.jvm.internal.C2706h;
import p041f4.C2449h;
import p097n4.InterfaceC3031l;
import p097n4.InterfaceC3035p;

/* renamed from: kotlin.coroutines.e */
/* loaded from: classes.dex */
public final class C2683e {
    /* renamed from: a */
    public static final <T> void m14166a(InterfaceC3031l<? super InterfaceC2681c<? super T>, ? extends Object> interfaceC3031l, InterfaceC2681c<? super T> completion) {
        InterfaceC2681c m14169a;
        InterfaceC2681c m14171c;
        C2706h.m14205f(interfaceC3031l, "<this>");
        C2706h.m14205f(completion, "completion");
        m14169a = IntrinsicsKt__IntrinsicsJvmKt.m14169a(interfaceC3031l, completion);
        m14171c = IntrinsicsKt__IntrinsicsJvmKt.m14171c(m14169a);
        Result.C2639a c2639a = Result.Companion;
        m14171c.resumeWith(Result.m17391constructorimpl(C2449h.f11828a));
    }

    /* renamed from: b */
    public static final <R, T> void m14167b(InterfaceC3035p<? super R, ? super InterfaceC2681c<? super T>, ? extends Object> interfaceC3035p, R r5, InterfaceC2681c<? super T> completion) {
        InterfaceC2681c m14170b;
        InterfaceC2681c m14171c;
        C2706h.m14205f(interfaceC3035p, "<this>");
        C2706h.m14205f(completion, "completion");
        m14170b = IntrinsicsKt__IntrinsicsJvmKt.m14170b(interfaceC3035p, r5, completion);
        m14171c = IntrinsicsKt__IntrinsicsJvmKt.m14171c(m14170b);
        Result.C2639a c2639a = Result.Companion;
        m14171c.resumeWith(Result.m17391constructorimpl(C2449h.f11828a));
    }
}
