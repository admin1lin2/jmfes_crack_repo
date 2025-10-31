package androidx.window.core;

import androidx.window.core.SpecificationComputer;
import kotlin.jvm.internal.C2706h;
import p097n4.InterfaceC3031l;

/* renamed from: androidx.window.core.f */
/* loaded from: classes.dex */
final class C1295f<T> extends SpecificationComputer<T> {

    /* renamed from: b */
    private final T f5941b;

    /* renamed from: c */
    private final String f5942c;

    /* renamed from: d */
    private final SpecificationComputer.VerificationMode f5943d;

    /* renamed from: e */
    private final InterfaceC1294e f5944e;

    public C1295f(T value, String tag, SpecificationComputer.VerificationMode verificationMode, InterfaceC1294e logger) {
        C2706h.m14205f(value, "value");
        C2706h.m14205f(tag, "tag");
        C2706h.m14205f(verificationMode, "verificationMode");
        C2706h.m14205f(logger, "logger");
        this.f5941b = value;
        this.f5942c = tag;
        this.f5943d = verificationMode;
        this.f5944e = logger;
    }

    @Override // androidx.window.core.SpecificationComputer
    /* renamed from: a */
    public T mo7293a() {
        return this.f5941b;
    }

    @Override // androidx.window.core.SpecificationComputer
    /* renamed from: c */
    public SpecificationComputer<T> mo7295c(String message, InterfaceC3031l<? super T, Boolean> condition) {
        C2706h.m14205f(message, "message");
        C2706h.m14205f(condition, "condition");
        return condition.invoke(this.f5941b).booleanValue() ? this : new C1293d(this.f5941b, this.f5942c, message, this.f5944e, this.f5943d);
    }
}
