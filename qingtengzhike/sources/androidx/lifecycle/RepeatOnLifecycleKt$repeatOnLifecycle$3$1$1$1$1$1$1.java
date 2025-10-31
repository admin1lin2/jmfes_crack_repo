package androidx.lifecycle;

import kotlin.coroutines.InterfaceC2681c;
import kotlin.coroutines.intrinsics.C2689b;
import kotlin.coroutines.jvm.internal.InterfaceC2693d;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.InterfaceC2769e0;
import p041f4.C2446e;
import p041f4.C2449h;
import p097n4.InterfaceC3035p;

@InterfaceC2693d(m14178c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1", m14179f = "RepeatOnLifecycle.kt", m14180l = {111}, m14181m = "invokeSuspend")
/* loaded from: classes.dex */
final class RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1 extends SuspendLambda implements InterfaceC3035p<InterfaceC2769e0, InterfaceC2681c<? super C2449h>, Object> {
    final /* synthetic */ InterfaceC3035p<InterfaceC2769e0, InterfaceC2681c<? super C2449h>, Object> $block;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1(InterfaceC3035p<? super InterfaceC2769e0, ? super InterfaceC2681c<? super C2449h>, ? extends Object> interfaceC3035p, InterfaceC2681c<? super RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1> interfaceC2681c) {
        super(2, interfaceC2681c);
        this.$block = interfaceC3035p;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final InterfaceC2681c<C2449h> create(Object obj, InterfaceC2681c<?> interfaceC2681c) {
        RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1 repeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1 = new RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1(this.$block, interfaceC2681c);
        repeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1.L$0 = obj;
        return repeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1;
    }

    @Override // p097n4.InterfaceC3035p
    public final Object invoke(InterfaceC2769e0 interfaceC2769e0, InterfaceC2681c<? super C2449h> interfaceC2681c) {
        return ((RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1) create(interfaceC2769e0, interfaceC2681c)).invokeSuspend(C2449h.f11828a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object m14176d;
        m14176d = C2689b.m14176d();
        int i6 = this.label;
        if (i6 == 0) {
            C2446e.m13275b(obj);
            InterfaceC2769e0 interfaceC2769e0 = (InterfaceC2769e0) this.L$0;
            InterfaceC3035p<InterfaceC2769e0, InterfaceC2681c<? super C2449h>, Object> interfaceC3035p = this.$block;
            this.label = 1;
            if (interfaceC3035p.invoke(interfaceC2769e0, this) == m14176d) {
                return m14176d;
            }
        } else {
            if (i6 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C2446e.m13275b(obj);
        }
        return C2449h.f11828a;
    }
}
