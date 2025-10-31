package androidx.window.core;

import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;
import p097n4.InterfaceC3031l;

/* loaded from: classes.dex */
public abstract class SpecificationComputer<T> {

    /* renamed from: a */
    public static final C1288a f5915a = new C1288a(null);

    public enum VerificationMode {
        STRICT,
        LOG,
        QUIET
    }

    /* renamed from: androidx.window.core.SpecificationComputer$a */
    public static final class C1288a {
        private C1288a() {
        }

        public /* synthetic */ C1288a(C2704f c2704f) {
            this();
        }

        /* renamed from: b */
        public static /* synthetic */ SpecificationComputer m7297b(C1288a c1288a, Object obj, String str, VerificationMode verificationMode, InterfaceC1294e interfaceC1294e, int i6, Object obj2) {
            if ((i6 & 2) != 0) {
                verificationMode = C1292c.f5932a.m7314a();
            }
            if ((i6 & 4) != 0) {
                interfaceC1294e = C1290a.f5927a;
            }
            return c1288a.m7298a(obj, str, verificationMode, interfaceC1294e);
        }

        /* renamed from: a */
        public final <T> SpecificationComputer<T> m7298a(T t5, String tag, VerificationMode verificationMode, InterfaceC1294e logger) {
            C2706h.m14205f(t5, "<this>");
            C2706h.m14205f(tag, "tag");
            C2706h.m14205f(verificationMode, "verificationMode");
            C2706h.m14205f(logger, "logger");
            return new C1295f(t5, tag, verificationMode, logger);
        }
    }

    /* renamed from: a */
    public abstract T mo7293a();

    /* renamed from: b */
    protected final String m7294b(Object value, String message) {
        C2706h.m14205f(value, "value");
        C2706h.m14205f(message, "message");
        return message + " value: " + value;
    }

    /* renamed from: c */
    public abstract SpecificationComputer<T> mo7295c(String str, InterfaceC3031l<? super T, Boolean> interfaceC3031l);
}
