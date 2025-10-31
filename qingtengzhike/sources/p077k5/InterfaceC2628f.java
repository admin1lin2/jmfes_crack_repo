package p077k5;

import android.os.Looper;
import java.util.logging.Level;
import p084l5.C2942a;

/* renamed from: k5.f */
/* loaded from: classes.dex */
public interface InterfaceC2628f {

    /* renamed from: k5.f$a */
    public static class a {
        /* renamed from: a */
        public static InterfaceC2628f m13949a() {
            return (!C2942a.m15102c() || m13950b() == null) ? new b() : new C2942a("EventBus");
        }

        /* renamed from: b */
        static Object m13950b() {
            try {
                return Looper.getMainLooper();
            } catch (RuntimeException unused) {
                return null;
            }
        }
    }

    /* renamed from: k5.f$b */
    public static class b implements InterfaceC2628f {
        @Override // p077k5.InterfaceC2628f
        /* renamed from: a */
        public void mo13947a(Level level, String str) {
            System.out.println("[" + level + "] " + str);
        }

        @Override // p077k5.InterfaceC2628f
        /* renamed from: b */
        public void mo13948b(Level level, String str, Throwable th) {
            System.out.println("[" + level + "] " + str);
            th.printStackTrace(System.out);
        }
    }

    /* renamed from: a */
    void mo13947a(Level level, String str);

    /* renamed from: b */
    void mo13948b(Level level, String str, Throwable th);
}
