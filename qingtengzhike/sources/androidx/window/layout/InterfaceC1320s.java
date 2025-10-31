package androidx.window.layout;

import android.app.Activity;
import android.content.Context;
import android.util.Log;
import androidx.window.extensions.layout.WindowLayoutComponent;
import kotlin.jvm.internal.C2706h;
import kotlin.jvm.internal.C2708j;
import kotlinx.coroutines.flow.InterfaceC2776a;

/* renamed from: androidx.window.layout.s */
/* loaded from: classes.dex */
public interface InterfaceC1320s {

    /* renamed from: a */
    public static final a f6014a = a.f6015a;

    /* renamed from: androidx.window.layout.s$a */
    public static final class a {

        /* renamed from: b */
        private static final boolean f6016b = false;

        /* renamed from: a */
        static final /* synthetic */ a f6015a = new a();

        /* renamed from: c */
        private static final String f6017c = C2708j.m14219b(InterfaceC1320s.class).mo14196a();

        /* renamed from: d */
        private static InterfaceC1321t f6018d = C1310i.f5976a;

        private a() {
        }

        /* renamed from: a */
        public final InterfaceC1320s m7413a(Context context) {
            C2706h.m14205f(context, "context");
            return f6018d.mo7378a(new WindowInfoTrackerImpl(C1327z.f6022a, m7414b(context)));
        }

        /* renamed from: b */
        public final InterfaceC1318q m7414b(Context context) {
            C2706h.m14205f(context, "context");
            C1312k c1312k = null;
            try {
                WindowLayoutComponent m7336m = SafeWindowLayoutComponentProvider.f5945a.m7336m();
                if (m7336m != null) {
                    c1312k = new C1312k(m7336m);
                }
            } catch (Throwable unused) {
                if (f6016b) {
                    Log.d(f6017c, "Failed to load WindowExtensions");
                }
            }
            return c1312k == null ? C1316o.f6002c.m7403a(context) : c1312k;
        }
    }

    /* renamed from: a */
    InterfaceC2776a<C1324w> mo7365a(Activity activity);
}
