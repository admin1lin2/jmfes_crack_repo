package kotlinx.coroutines.flow.internal;

import kotlin.coroutines.InterfaceC2681c;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.flow.InterfaceC2777b;
import p041f4.C2449h;
import p097n4.InterfaceC3036q;

/* loaded from: classes.dex */
/* synthetic */ class SafeCollectorKt$emitFun$1 extends FunctionReferenceImpl implements InterfaceC3036q {
    public static final SafeCollectorKt$emitFun$1 INSTANCE = new SafeCollectorKt$emitFun$1();

    SafeCollectorKt$emitFun$1() {
        super(3, InterfaceC2777b.class, "emit", "emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
    }

    @Override // p097n4.InterfaceC3036q
    public final Object invoke(InterfaceC2777b<Object> interfaceC2777b, Object obj, InterfaceC2681c<? super C2449h> interfaceC2681c) {
        return interfaceC2777b.emit(obj, interfaceC2681c);
    }
}
