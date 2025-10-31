package kotlinx.coroutines.internal;

import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlinx.coroutines.AbstractC2861p1;

/* renamed from: kotlinx.coroutines.internal.s */
/* loaded from: classes.dex */
public final class C2833s {

    /* renamed from: a */
    private static final boolean f12647a = true;

    /* renamed from: a */
    private static final C2834t m14707a(Throwable th, String str) {
        if (f12647a) {
            return new C2834t(th, str);
        }
        if (th != null) {
            throw th;
        }
        m14710d();
        throw new KotlinNothingValueException();
    }

    /* renamed from: b */
    static /* synthetic */ C2834t m14708b(Throwable th, String str, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            th = null;
        }
        if ((i6 & 2) != 0) {
            str = null;
        }
        return m14707a(th, str);
    }

    /* renamed from: c */
    public static final boolean m14709c(AbstractC2861p1 abstractC2861p1) {
        return abstractC2861p1.mo14713G() instanceof C2834t;
    }

    /* renamed from: d */
    public static final Void m14710d() {
        throw new IllegalStateException("Module with the Main dispatcher is missing. Add dependency providing the Main dispatcher, e.g. 'kotlinx-coroutines-android' and ensure it has the same version as 'kotlinx-coroutines-core'");
    }

    /* renamed from: e */
    public static final AbstractC2861p1 m14711e(InterfaceC2831q interfaceC2831q, List<? extends InterfaceC2831q> list) {
        try {
            return interfaceC2831q.createDispatcher(list);
        } catch (Throwable th) {
            return m14707a(th, interfaceC2831q.hintOnError());
        }
    }
}
