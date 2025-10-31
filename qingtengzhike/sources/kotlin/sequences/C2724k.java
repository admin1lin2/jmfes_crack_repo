package kotlin.sequences;

import java.util.Iterator;
import kotlin.coroutines.InterfaceC2681c;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.jvm.internal.C2706h;
import p041f4.C2449h;
import p097n4.InterfaceC3035p;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: kotlin.sequences.k */
/* loaded from: classes.dex */
public class C2724k {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* renamed from: kotlin.sequences.k$a */
    public static final class a<T> implements InterfaceC2720g<T> {

        /* renamed from: a */
        final /* synthetic */ InterfaceC3035p f12484a;

        public a(InterfaceC3035p interfaceC3035p) {
            this.f12484a = interfaceC3035p;
        }

        @Override // kotlin.sequences.InterfaceC2720g
        public Iterator<T> iterator() {
            return C2724k.m14294a(this.f12484a);
        }
    }

    /* renamed from: a */
    public static final <T> Iterator<T> m14294a(InterfaceC3035p<? super AbstractC2722i<? super T>, ? super InterfaceC2681c<? super C2449h>, ? extends Object> block) {
        InterfaceC2681c<? super C2449h> m14170b;
        C2706h.m14205f(block, "block");
        C2721h c2721h = new C2721h();
        m14170b = IntrinsicsKt__IntrinsicsJvmKt.m14170b(block, c2721h, c2721h);
        c2721h.m14278g(m14170b);
        return c2721h;
    }

    /* renamed from: b */
    public static <T> InterfaceC2720g<T> m14295b(InterfaceC3035p<? super AbstractC2722i<? super T>, ? super InterfaceC2681c<? super C2449h>, ? extends Object> block) {
        C2706h.m14205f(block, "block");
        return new a(block);
    }
}
