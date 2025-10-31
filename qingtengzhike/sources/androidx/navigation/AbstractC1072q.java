package androidx.navigation;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.collections.C2654f0;
import kotlin.collections.C2656g0;
import kotlin.collections.C2662m;
import kotlin.collections.C2670u;
import kotlin.jvm.internal.C2706h;
import kotlinx.coroutines.flow.C2778c;
import kotlinx.coroutines.flow.C2796o;
import kotlinx.coroutines.flow.InterfaceC2782g;
import kotlinx.coroutines.flow.InterfaceC2795n;
import p041f4.C2449h;

/* renamed from: androidx.navigation.q */
/* loaded from: classes.dex */
public abstract class AbstractC1072q {

    /* renamed from: a */
    private final ReentrantLock f4705a = new ReentrantLock(true);

    /* renamed from: b */
    private final InterfaceC2782g<List<NavBackStackEntry>> f4706b;

    /* renamed from: c */
    private final InterfaceC2782g<Set<NavBackStackEntry>> f4707c;

    /* renamed from: d */
    private boolean f4708d;

    /* renamed from: e */
    private final InterfaceC2795n<List<NavBackStackEntry>> f4709e;

    /* renamed from: f */
    private final InterfaceC2795n<Set<NavBackStackEntry>> f4710f;

    public AbstractC1072q() {
        Set m14023b;
        InterfaceC2782g<List<NavBackStackEntry>> m14555a = C2796o.m14555a(C2662m.m14091f());
        this.f4706b = m14555a;
        m14023b = C2654f0.m14023b();
        InterfaceC2782g<Set<NavBackStackEntry>> m14555a2 = C2796o.m14555a(m14023b);
        this.f4707c = m14555a2;
        this.f4709e = C2778c.m14527b(m14555a);
        this.f4710f = C2778c.m14527b(m14555a2);
    }

    /* renamed from: a */
    public abstract NavBackStackEntry mo5533a(NavDestination navDestination, Bundle bundle);

    /* renamed from: b */
    public final InterfaceC2795n<List<NavBackStackEntry>> m5743b() {
        return this.f4709e;
    }

    /* renamed from: c */
    public final InterfaceC2795n<Set<NavBackStackEntry>> m5744c() {
        return this.f4710f;
    }

    /* renamed from: d */
    public final boolean m5745d() {
        return this.f4708d;
    }

    /* renamed from: e */
    public void mo5534e(NavBackStackEntry entry) {
        Set<NavBackStackEntry> m14025d;
        C2706h.m14205f(entry, "entry");
        InterfaceC2782g<Set<NavBackStackEntry>> interfaceC2782g = this.f4707c;
        m14025d = C2656g0.m14025d(interfaceC2782g.getValue(), entry);
        interfaceC2782g.setValue(m14025d);
    }

    /* renamed from: f */
    public void m5746f(NavBackStackEntry backStackEntry) {
        Object m14121K;
        List m14125O;
        List<NavBackStackEntry> m14127Q;
        C2706h.m14205f(backStackEntry, "backStackEntry");
        InterfaceC2782g<List<NavBackStackEntry>> interfaceC2782g = this.f4706b;
        List<NavBackStackEntry> value = interfaceC2782g.getValue();
        m14121K = C2670u.m14121K(this.f4706b.getValue());
        m14125O = C2670u.m14125O(value, m14121K);
        m14127Q = C2670u.m14127Q(m14125O, backStackEntry);
        interfaceC2782g.setValue(m14127Q);
    }

    /* renamed from: g */
    public void mo5535g(NavBackStackEntry popUpTo, boolean z5) {
        C2706h.m14205f(popUpTo, "popUpTo");
        ReentrantLock reentrantLock = this.f4705a;
        reentrantLock.lock();
        try {
            InterfaceC2782g<List<NavBackStackEntry>> interfaceC2782g = this.f4706b;
            List<NavBackStackEntry> value = interfaceC2782g.getValue();
            ArrayList arrayList = new ArrayList();
            for (Object obj : value) {
                if (!(!C2706h.m14200a((NavBackStackEntry) obj, popUpTo))) {
                    break;
                } else {
                    arrayList.add(obj);
                }
            }
            interfaceC2782g.setValue(arrayList);
            C2449h c2449h = C2449h.f11828a;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* renamed from: h */
    public void mo5536h(NavBackStackEntry backStackEntry) {
        List<NavBackStackEntry> m14127Q;
        C2706h.m14205f(backStackEntry, "backStackEntry");
        ReentrantLock reentrantLock = this.f4705a;
        reentrantLock.lock();
        try {
            InterfaceC2782g<List<NavBackStackEntry>> interfaceC2782g = this.f4706b;
            m14127Q = C2670u.m14127Q(interfaceC2782g.getValue(), backStackEntry);
            interfaceC2782g.setValue(m14127Q);
            C2449h c2449h = C2449h.f11828a;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* renamed from: i */
    public final void m5747i(boolean z5) {
        this.f4708d = z5;
    }
}
