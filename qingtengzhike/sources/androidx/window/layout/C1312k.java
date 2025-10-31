package androidx.window.layout;

import android.annotation.SuppressLint;
import android.app.Activity;
import androidx.core.util.InterfaceC0615a;
import androidx.window.extensions.layout.WindowLayoutComponent;
import androidx.window.extensions.layout.WindowLayoutInfo;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.Consumer;
import kotlin.jvm.internal.C2706h;
import p041f4.C2449h;

/* renamed from: androidx.window.layout.k */
/* loaded from: classes.dex */
public final class C1312k implements InterfaceC1318q {

    /* renamed from: a */
    private final WindowLayoutComponent f5977a;

    /* renamed from: b */
    private final ReentrantLock f5978b;

    /* renamed from: c */
    private final Map<Activity, a> f5979c;

    /* renamed from: d */
    private final Map<InterfaceC0615a<C1324w>, Activity> f5980d;

    @SuppressLint({"NewApi"})
    /* renamed from: androidx.window.layout.k$a */
    private static final class a implements Consumer<WindowLayoutInfo> {

        /* renamed from: a */
        private final Activity f5981a;

        /* renamed from: b */
        private final ReentrantLock f5982b;

        /* renamed from: c */
        private C1324w f5983c;

        /* renamed from: d */
        private final Set<InterfaceC0615a<C1324w>> f5984d;

        public a(Activity activity) {
            C2706h.m14205f(activity, "activity");
            this.f5981a = activity;
            this.f5982b = new ReentrantLock();
            this.f5984d = new LinkedHashSet();
        }

        @Override // java.util.function.Consumer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(WindowLayoutInfo value) {
            C2706h.m14205f(value, "value");
            ReentrantLock reentrantLock = this.f5982b;
            reentrantLock.lock();
            try {
                this.f5983c = C1313l.f5985a.m7387b(this.f5981a, value);
                Iterator<T> it = this.f5984d.iterator();
                while (it.hasNext()) {
                    ((InterfaceC0615a) it.next()).accept(this.f5983c);
                }
                C2449h c2449h = C2449h.f11828a;
            } finally {
                reentrantLock.unlock();
            }
        }

        /* renamed from: b */
        public final void m7382b(InterfaceC0615a<C1324w> listener) {
            C2706h.m14205f(listener, "listener");
            ReentrantLock reentrantLock = this.f5982b;
            reentrantLock.lock();
            try {
                C1324w c1324w = this.f5983c;
                if (c1324w != null) {
                    listener.accept(c1324w);
                }
                this.f5984d.add(listener);
            } finally {
                reentrantLock.unlock();
            }
        }

        /* renamed from: c */
        public final boolean m7383c() {
            return this.f5984d.isEmpty();
        }

        /* renamed from: d */
        public final void m7384d(InterfaceC0615a<C1324w> listener) {
            C2706h.m14205f(listener, "listener");
            ReentrantLock reentrantLock = this.f5982b;
            reentrantLock.lock();
            try {
                this.f5984d.remove(listener);
            } finally {
                reentrantLock.unlock();
            }
        }
    }

    public C1312k(WindowLayoutComponent component) {
        C2706h.m14205f(component, "component");
        this.f5977a = component;
        this.f5978b = new ReentrantLock();
        this.f5979c = new LinkedHashMap();
        this.f5980d = new LinkedHashMap();
    }

    @Override // androidx.window.layout.InterfaceC1318q
    /* renamed from: a */
    public void mo7379a(InterfaceC0615a<C1324w> callback) {
        C2706h.m14205f(callback, "callback");
        ReentrantLock reentrantLock = this.f5978b;
        reentrantLock.lock();
        try {
            Activity activity = this.f5980d.get(callback);
            if (activity == null) {
                return;
            }
            a aVar = this.f5979c.get(activity);
            if (aVar == null) {
                return;
            }
            aVar.m7384d(callback);
            if (aVar.m7383c()) {
                this.f5977a.removeWindowLayoutInfoListener(aVar);
            }
            C2449h c2449h = C2449h.f11828a;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // androidx.window.layout.InterfaceC1318q
    /* renamed from: b */
    public void mo7380b(Activity activity, Executor executor, InterfaceC0615a<C1324w> callback) {
        C2449h c2449h;
        C2706h.m14205f(activity, "activity");
        C2706h.m14205f(executor, "executor");
        C2706h.m14205f(callback, "callback");
        ReentrantLock reentrantLock = this.f5978b;
        reentrantLock.lock();
        try {
            a aVar = this.f5979c.get(activity);
            if (aVar == null) {
                c2449h = null;
            } else {
                aVar.m7382b(callback);
                this.f5980d.put(callback, activity);
                c2449h = C2449h.f11828a;
            }
            if (c2449h == null) {
                a aVar2 = new a(activity);
                this.f5979c.put(activity, aVar2);
                this.f5980d.put(callback, activity);
                aVar2.m7382b(callback);
                this.f5977a.addWindowLayoutInfoListener(activity, aVar2);
            }
            C2449h c2449h2 = C2449h.f11828a;
        } finally {
            reentrantLock.unlock();
        }
    }
}
