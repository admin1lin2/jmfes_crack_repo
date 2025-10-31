package kotlin.coroutines.jvm.internal;

import java.lang.reflect.Field;
import kotlin.jvm.internal.C2706h;

/* renamed from: kotlin.coroutines.jvm.internal.e */
/* loaded from: classes.dex */
public final class C2694e {
    /* renamed from: a */
    private static final void m14183a(int i6, int i7) {
        if (i7 <= i6) {
            return;
        }
        throw new IllegalStateException(("Debug metadata version mismatch. Expected: " + i6 + ", got " + i7 + ". Please update the Kotlin standard library.").toString());
    }

    /* renamed from: b */
    private static final InterfaceC2693d m14184b(BaseContinuationImpl baseContinuationImpl) {
        return (InterfaceC2693d) baseContinuationImpl.getClass().getAnnotation(InterfaceC2693d.class);
    }

    /* renamed from: c */
    private static final int m14185c(BaseContinuationImpl baseContinuationImpl) {
        try {
            Field declaredField = baseContinuationImpl.getClass().getDeclaredField("label");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(baseContinuationImpl);
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            return (num != null ? num.intValue() : 0) - 1;
        } catch (Exception unused) {
            return -1;
        }
    }

    /* renamed from: d */
    public static final StackTraceElement m14186d(BaseContinuationImpl baseContinuationImpl) {
        String str;
        C2706h.m14205f(baseContinuationImpl, "<this>");
        InterfaceC2693d m14184b = m14184b(baseContinuationImpl);
        if (m14184b == null) {
            return null;
        }
        m14183a(1, m14184b.m14182v());
        int m14185c = m14185c(baseContinuationImpl);
        int i6 = m14185c < 0 ? -1 : m14184b.m14180l()[m14185c];
        String m14191b = C2696g.f12432a.m14191b(baseContinuationImpl);
        if (m14191b == null) {
            str = m14184b.m14178c();
        } else {
            str = m14191b + '/' + m14184b.m14178c();
        }
        return new StackTraceElement(str, m14184b.m14181m(), m14184b.m14179f(), i6);
    }
}
