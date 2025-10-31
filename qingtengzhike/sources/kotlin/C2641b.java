package kotlin;

import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;
import p041f4.InterfaceC2445d;
import p097n4.InterfaceC3020a;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: kotlin.b */
/* loaded from: classes.dex */
public class C2641b {
    /* renamed from: a */
    public static <T> InterfaceC2445d<T> m13972a(InterfaceC3020a<? extends T> initializer) {
        C2706h.m14205f(initializer, "initializer");
        C2704f c2704f = null;
        return new SynchronizedLazyImpl(initializer, c2704f, 2, c2704f);
    }
}
