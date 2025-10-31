package androidx.window.core;

import androidx.window.core.SpecificationComputer;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C2658i;
import kotlin.jvm.internal.C2706h;
import p097n4.InterfaceC3031l;

/* renamed from: androidx.window.core.d */
/* loaded from: classes.dex */
final class C1293d<T> extends SpecificationComputer<T> {

    /* renamed from: b */
    private final T f5934b;

    /* renamed from: c */
    private final String f5935c;

    /* renamed from: d */
    private final String f5936d;

    /* renamed from: e */
    private final InterfaceC1294e f5937e;

    /* renamed from: f */
    private final SpecificationComputer.VerificationMode f5938f;

    /* renamed from: g */
    private final WindowStrictModeException f5939g;

    /* renamed from: androidx.window.core.d$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f5940a;

        static {
            int[] iArr = new int[SpecificationComputer.VerificationMode.values().length];
            iArr[SpecificationComputer.VerificationMode.STRICT.ordinal()] = 1;
            iArr[SpecificationComputer.VerificationMode.LOG.ordinal()] = 2;
            iArr[SpecificationComputer.VerificationMode.QUIET.ordinal()] = 3;
            f5940a = iArr;
        }
    }

    public C1293d(T value, String tag, String message, InterfaceC1294e logger, SpecificationComputer.VerificationMode verificationMode) {
        List m14036m;
        C2706h.m14205f(value, "value");
        C2706h.m14205f(tag, "tag");
        C2706h.m14205f(message, "message");
        C2706h.m14205f(logger, "logger");
        C2706h.m14205f(verificationMode, "verificationMode");
        this.f5934b = value;
        this.f5935c = tag;
        this.f5936d = message;
        this.f5937e = logger;
        this.f5938f = verificationMode;
        WindowStrictModeException windowStrictModeException = new WindowStrictModeException(m7294b(value, message));
        StackTraceElement[] stackTrace = windowStrictModeException.getStackTrace();
        C2706h.m14204e(stackTrace, "stackTrace");
        m14036m = C2658i.m14036m(stackTrace, 2);
        Object[] array = m14036m.toArray(new StackTraceElement[0]);
        if (array == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        }
        windowStrictModeException.setStackTrace((StackTraceElement[]) array);
        this.f5939g = windowStrictModeException;
    }

    @Override // androidx.window.core.SpecificationComputer
    /* renamed from: a */
    public T mo7293a() {
        int i6 = a.f5940a[this.f5938f.ordinal()];
        if (i6 == 1) {
            throw this.f5939g;
        }
        if (i6 == 2) {
            this.f5937e.mo7307a(this.f5935c, m7294b(this.f5934b, this.f5936d));
            return null;
        }
        if (i6 == 3) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // androidx.window.core.SpecificationComputer
    /* renamed from: c */
    public SpecificationComputer<T> mo7295c(String message, InterfaceC3031l<? super T, Boolean> condition) {
        C2706h.m14205f(message, "message");
        C2706h.m14205f(condition, "condition");
        return this;
    }
}
