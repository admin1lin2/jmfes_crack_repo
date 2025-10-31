package androidx.window.layout;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import androidx.core.util.InterfaceC0615a;
import androidx.window.core.Version;
import androidx.window.layout.C1316o;
import androidx.window.layout.InterfaceC1311j;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.collections.C2662m;
import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;
import p041f4.C2449h;

/* renamed from: androidx.window.layout.o */
/* loaded from: classes.dex */
public final class C1316o implements InterfaceC1318q {

    /* renamed from: d */
    private static volatile C1316o f6003d;

    /* renamed from: a */
    private InterfaceC1311j f6005a;

    /* renamed from: b */
    private final CopyOnWriteArrayList<c> f6006b = new CopyOnWriteArrayList<>();

    /* renamed from: c */
    public static final a f6002c = new a(null);

    /* renamed from: e */
    private static final ReentrantLock f6004e = new ReentrantLock();

    /* renamed from: androidx.window.layout.o$a */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(C2704f c2704f) {
            this();
        }

        /* renamed from: a */
        public final C1316o m7403a(Context context) {
            C2706h.m14205f(context, "context");
            if (C1316o.f6003d == null) {
                ReentrantLock reentrantLock = C1316o.f6004e;
                reentrantLock.lock();
                try {
                    if (C1316o.f6003d == null) {
                        C1316o.f6003d = new C1316o(C1316o.f6002c.m7404b(context));
                    }
                    C2449h c2449h = C2449h.f11828a;
                } finally {
                    reentrantLock.unlock();
                }
            }
            C1316o c1316o = C1316o.f6003d;
            C2706h.m14202c(c1316o);
            return c1316o;
        }

        /* renamed from: b */
        public final InterfaceC1311j m7404b(Context context) {
            C2706h.m14205f(context, "context");
            try {
                if (!m7405c(SidecarCompat.f5950f.m7362c())) {
                    return null;
                }
                SidecarCompat sidecarCompat = new SidecarCompat(context);
                if (sidecarCompat.m7359l()) {
                    return sidecarCompat;
                }
                return null;
            } catch (Throwable unused) {
                return null;
            }
        }

        /* renamed from: c */
        public final boolean m7405c(Version version) {
            return version != null && version.compareTo(Version.f5917j.m7305a()) >= 0;
        }
    }

    /* renamed from: androidx.window.layout.o$b */
    public final class b implements InterfaceC1311j.a {

        /* renamed from: a */
        final /* synthetic */ C1316o f6007a;

        public b(C1316o this$0) {
            C2706h.m14205f(this$0, "this$0");
            this.f6007a = this$0;
        }

        @Override // androidx.window.layout.InterfaceC1311j.a
        @SuppressLint({"SyntheticAccessor"})
        /* renamed from: a */
        public void mo7363a(Activity activity, C1324w newLayout) {
            C2706h.m14205f(activity, "activity");
            C2706h.m14205f(newLayout, "newLayout");
            Iterator<c> it = this.f6007a.m7402h().iterator();
            while (it.hasNext()) {
                c next = it.next();
                if (C2706h.m14200a(next.m7409d(), activity)) {
                    next.m7408b(newLayout);
                }
            }
        }
    }

    /* renamed from: androidx.window.layout.o$c */
    public static final class c {

        /* renamed from: a */
        private final Activity f6008a;

        /* renamed from: b */
        private final Executor f6009b;

        /* renamed from: c */
        private final InterfaceC0615a<C1324w> f6010c;

        /* renamed from: d */
        private C1324w f6011d;

        public c(Activity activity, Executor executor, InterfaceC0615a<C1324w> callback) {
            C2706h.m14205f(activity, "activity");
            C2706h.m14205f(executor, "executor");
            C2706h.m14205f(callback, "callback");
            this.f6008a = activity;
            this.f6009b = executor;
            this.f6010c = callback;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c */
        public static final void m7407c(c this$0, C1324w newLayoutInfo) {
            C2706h.m14205f(this$0, "this$0");
            C2706h.m14205f(newLayoutInfo, "$newLayoutInfo");
            this$0.f6010c.accept(newLayoutInfo);
        }

        /* renamed from: b */
        public final void m7408b(final C1324w newLayoutInfo) {
            C2706h.m14205f(newLayoutInfo, "newLayoutInfo");
            this.f6011d = newLayoutInfo;
            this.f6009b.execute(new Runnable() { // from class: androidx.window.layout.p
                @Override // java.lang.Runnable
                public final void run() {
                    C1316o.c.m7407c(C1316o.c.this, newLayoutInfo);
                }
            });
        }

        /* renamed from: d */
        public final Activity m7409d() {
            return this.f6008a;
        }

        /* renamed from: e */
        public final InterfaceC0615a<C1324w> m7410e() {
            return this.f6010c;
        }

        /* renamed from: f */
        public final C1324w m7411f() {
            return this.f6011d;
        }
    }

    public C1316o(InterfaceC1311j interfaceC1311j) {
        this.f6005a = interfaceC1311j;
        InterfaceC1311j interfaceC1311j2 = this.f6005a;
        if (interfaceC1311j2 == null) {
            return;
        }
        interfaceC1311j2.mo7354b(new b(this));
    }

    /* renamed from: f */
    private final void m7399f(Activity activity) {
        InterfaceC1311j interfaceC1311j;
        CopyOnWriteArrayList<c> copyOnWriteArrayList = this.f6006b;
        boolean z5 = false;
        if (!(copyOnWriteArrayList instanceof Collection) || !copyOnWriteArrayList.isEmpty()) {
            Iterator<T> it = copyOnWriteArrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (C2706h.m14200a(((c) it.next()).m7409d(), activity)) {
                    z5 = true;
                    break;
                }
            }
        }
        if (z5 || (interfaceC1311j = this.f6005a) == null) {
            return;
        }
        interfaceC1311j.mo7355c(activity);
    }

    /* renamed from: i */
    private final boolean m7400i(Activity activity) {
        CopyOnWriteArrayList<c> copyOnWriteArrayList = this.f6006b;
        if ((copyOnWriteArrayList instanceof Collection) && copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        Iterator<T> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            if (C2706h.m14200a(((c) it.next()).m7409d(), activity)) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.window.layout.InterfaceC1318q
    /* renamed from: a */
    public void mo7379a(InterfaceC0615a<C1324w> callback) {
        C2706h.m14205f(callback, "callback");
        synchronized (f6004e) {
            if (m7401g() == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            Iterator<c> it = m7402h().iterator();
            while (it.hasNext()) {
                c callbackWrapper = it.next();
                if (callbackWrapper.m7410e() == callback) {
                    C2706h.m14204e(callbackWrapper, "callbackWrapper");
                    arrayList.add(callbackWrapper);
                }
            }
            m7402h().removeAll(arrayList);
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                m7399f(((c) it2.next()).m7409d());
            }
            C2449h c2449h = C2449h.f11828a;
        }
    }

    @Override // androidx.window.layout.InterfaceC1318q
    /* renamed from: b */
    public void mo7380b(Activity activity, Executor executor, InterfaceC0615a<C1324w> callback) {
        C1324w c1324w;
        Object obj;
        C2706h.m14205f(activity, "activity");
        C2706h.m14205f(executor, "executor");
        C2706h.m14205f(callback, "callback");
        ReentrantLock reentrantLock = f6004e;
        reentrantLock.lock();
        try {
            InterfaceC1311j m7401g = m7401g();
            if (m7401g == null) {
                callback.accept(new C1324w(C2662m.m14091f()));
                return;
            }
            boolean m7400i = m7400i(activity);
            c cVar = new c(activity, executor, callback);
            m7402h().add(cVar);
            if (m7400i) {
                Iterator<T> it = m7402h().iterator();
                while (true) {
                    c1324w = null;
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    } else {
                        obj = it.next();
                        if (C2706h.m14200a(activity, ((c) obj).m7409d())) {
                            break;
                        }
                    }
                }
                c cVar2 = (c) obj;
                if (cVar2 != null) {
                    c1324w = cVar2.m7411f();
                }
                if (c1324w != null) {
                    cVar.m7408b(c1324w);
                }
            } else {
                m7401g.mo7353a(activity);
            }
            C2449h c2449h = C2449h.f11828a;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* renamed from: g */
    public final InterfaceC1311j m7401g() {
        return this.f6005a;
    }

    /* renamed from: h */
    public final CopyOnWriteArrayList<c> m7402h() {
        return this.f6006b;
    }
}
