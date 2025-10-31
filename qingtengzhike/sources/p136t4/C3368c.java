package p136t4;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import kotlin.Result;
import p041f4.C2446e;

/* renamed from: t4.c */
/* loaded from: classes.dex */
public final class C3368c {

    /* renamed from: a */
    public static final AbstractC3367b f14302a;
    private static volatile Choreographer choreographer;

    static {
        Object m17391constructorimpl;
        try {
            Result.C2639a c2639a = Result.Companion;
            m17391constructorimpl = Result.m17391constructorimpl(new C3366a(m16884a(Looper.getMainLooper(), true), null, 2, null));
        } catch (Throwable th) {
            Result.C2639a c2639a2 = Result.Companion;
            m17391constructorimpl = Result.m17391constructorimpl(C2446e.m13274a(th));
        }
        f14302a = (AbstractC3367b) (Result.m17396isFailureimpl(m17391constructorimpl) ? null : m17391constructorimpl);
    }

    /* renamed from: a */
    public static final Handler m16884a(Looper looper, boolean z5) {
        if (!z5) {
            return new Handler(looper);
        }
        if (Build.VERSION.SDK_INT < 28) {
            try {
                return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
            } catch (NoSuchMethodException unused) {
                return new Handler(looper);
            }
        }
        Object invoke = Handler.class.getDeclaredMethod("createAsync", Looper.class).invoke(null, looper);
        if (invoke != null) {
            return (Handler) invoke;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.os.Handler");
    }
}
