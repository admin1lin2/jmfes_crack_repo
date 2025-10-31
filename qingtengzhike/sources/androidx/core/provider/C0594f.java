package androidx.core.provider;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import androidx.core.graphics.C0562g;
import androidx.core.provider.C0595g;
import androidx.core.util.InterfaceC0615a;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import p071k.C2611e;
import p071k.C2613g;

/* renamed from: androidx.core.provider.f */
/* loaded from: classes.dex */
class C0594f {

    /* renamed from: a */
    static final C2611e<String, Typeface> f3258a = new C2611e<>(16);

    /* renamed from: b */
    private static final ExecutorService f3259b = C0596h.m3291a("fonts-androidx", 10, 10000);

    /* renamed from: c */
    static final Object f3260c = new Object();

    /* renamed from: d */
    static final C2613g<String, ArrayList<InterfaceC0615a<e>>> f3261d = new C2613g<>();

    /* renamed from: androidx.core.provider.f$a */
    class a implements Callable<e> {

        /* renamed from: a */
        final /* synthetic */ String f3262a;

        /* renamed from: b */
        final /* synthetic */ Context f3263b;

        /* renamed from: c */
        final /* synthetic */ C0593e f3264c;

        /* renamed from: d */
        final /* synthetic */ int f3265d;

        a(String str, Context context, C0593e c0593e, int i6) {
            this.f3262a = str;
            this.f3263b = context;
            this.f3264c = c0593e;
            this.f3265d = i6;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public e call() {
            return C0594f.m3271c(this.f3262a, this.f3263b, this.f3264c, this.f3265d);
        }
    }

    /* renamed from: androidx.core.provider.f$b */
    class b implements InterfaceC0615a<e> {

        /* renamed from: a */
        final /* synthetic */ C0589a f3266a;

        b(C0589a c0589a) {
            this.f3266a = c0589a;
        }

        @Override // androidx.core.util.InterfaceC0615a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(e eVar) {
            if (eVar == null) {
                eVar = new e(-3);
            }
            this.f3266a.m3251b(eVar);
        }
    }

    /* renamed from: androidx.core.provider.f$c */
    class c implements Callable<e> {

        /* renamed from: a */
        final /* synthetic */ String f3267a;

        /* renamed from: b */
        final /* synthetic */ Context f3268b;

        /* renamed from: c */
        final /* synthetic */ C0593e f3269c;

        /* renamed from: d */
        final /* synthetic */ int f3270d;

        c(String str, Context context, C0593e c0593e, int i6) {
            this.f3267a = str;
            this.f3268b = context;
            this.f3269c = c0593e;
            this.f3270d = i6;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public e call() {
            try {
                return C0594f.m3271c(this.f3267a, this.f3268b, this.f3269c, this.f3270d);
            } catch (Throwable unused) {
                return new e(-3);
            }
        }
    }

    /* renamed from: androidx.core.provider.f$d */
    class d implements InterfaceC0615a<e> {

        /* renamed from: a */
        final /* synthetic */ String f3271a;

        d(String str) {
            this.f3271a = str;
        }

        @Override // androidx.core.util.InterfaceC0615a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(e eVar) {
            synchronized (C0594f.f3260c) {
                C2613g<String, ArrayList<InterfaceC0615a<e>>> c2613g = C0594f.f3261d;
                ArrayList<InterfaceC0615a<e>> arrayList = c2613g.get(this.f3271a);
                if (arrayList == null) {
                    return;
                }
                c2613g.remove(this.f3271a);
                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                    arrayList.get(i6).accept(eVar);
                }
            }
        }
    }

    /* renamed from: androidx.core.provider.f$e */
    static final class e {

        /* renamed from: a */
        final Typeface f3272a;

        /* renamed from: b */
        final int f3273b;

        e(int i6) {
            this.f3272a = null;
            this.f3273b = i6;
        }

        @SuppressLint({"WrongConstant"})
        e(Typeface typeface) {
            this.f3272a = typeface;
            this.f3273b = 0;
        }

        @SuppressLint({"WrongConstant"})
        /* renamed from: a */
        boolean m3278a() {
            return this.f3273b == 0;
        }
    }

    /* renamed from: a */
    private static String m3269a(C0593e c0593e, int i6) {
        return c0593e.m3265d() + "-" + i6;
    }

    @SuppressLint({"WrongConstant"})
    /* renamed from: b */
    private static int m3270b(C0595g.a aVar) {
        int i6 = 1;
        if (aVar.m3284c() != 0) {
            return aVar.m3284c() != 1 ? -3 : -2;
        }
        C0595g.b[] m3283b = aVar.m3283b();
        if (m3283b != null && m3283b.length != 0) {
            i6 = 0;
            for (C0595g.b bVar : m3283b) {
                int m3286b = bVar.m3286b();
                if (m3286b != 0) {
                    if (m3286b < 0) {
                        return -3;
                    }
                    return m3286b;
                }
            }
        }
        return i6;
    }

    /* renamed from: c */
    static e m3271c(String str, Context context, C0593e c0593e, int i6) {
        C2611e<String, Typeface> c2611e = f3258a;
        Typeface m13859c = c2611e.m13859c(str);
        if (m13859c != null) {
            return new e(m13859c);
        }
        try {
            C0595g.a m3257e = C0592d.m3257e(context, c0593e, null);
            int m3270b = m3270b(m3257e);
            if (m3270b != 0) {
                return new e(m3270b);
            }
            Typeface m3188b = C0562g.m3188b(context, null, m3257e.m3283b(), i6);
            if (m3188b == null) {
                return new e(-3);
            }
            c2611e.m13860d(str, m3188b);
            return new e(m3188b);
        } catch (PackageManager.NameNotFoundException unused) {
            return new e(-1);
        }
    }

    /* renamed from: d */
    static Typeface m3272d(Context context, C0593e c0593e, int i6, Executor executor, C0589a c0589a) {
        String m3269a = m3269a(c0593e, i6);
        Typeface m13859c = f3258a.m13859c(m3269a);
        if (m13859c != null) {
            c0589a.m3251b(new e(m13859c));
            return m13859c;
        }
        b bVar = new b(c0589a);
        synchronized (f3260c) {
            C2613g<String, ArrayList<InterfaceC0615a<e>>> c2613g = f3261d;
            ArrayList<InterfaceC0615a<e>> arrayList = c2613g.get(m3269a);
            if (arrayList != null) {
                arrayList.add(bVar);
                return null;
            }
            ArrayList<InterfaceC0615a<e>> arrayList2 = new ArrayList<>();
            arrayList2.add(bVar);
            c2613g.put(m3269a, arrayList2);
            c cVar = new c(m3269a, context, c0593e, i6);
            if (executor == null) {
                executor = f3259b;
            }
            C0596h.m3292b(executor, cVar, new d(m3269a));
            return null;
        }
    }

    /* renamed from: e */
    static Typeface m3273e(Context context, C0593e c0593e, C0589a c0589a, int i6, int i7) {
        String m3269a = m3269a(c0593e, i6);
        Typeface m13859c = f3258a.m13859c(m3269a);
        if (m13859c != null) {
            c0589a.m3251b(new e(m13859c));
            return m13859c;
        }
        if (i7 == -1) {
            e m3271c = m3271c(m3269a, context, c0593e, i6);
            c0589a.m3251b(m3271c);
            return m3271c.f3272a;
        }
        try {
            e eVar = (e) C0596h.m3293c(f3259b, new a(m3269a, context, c0593e, i6), i7);
            c0589a.m3251b(eVar);
            return eVar.f3272a;
        } catch (InterruptedException unused) {
            c0589a.m3251b(new e(-3));
            return null;
        }
    }
}
