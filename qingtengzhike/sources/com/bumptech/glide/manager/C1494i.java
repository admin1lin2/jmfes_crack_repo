package com.bumptech.glide.manager;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.Log;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bumptech.glide.ComponentCallbacks2C1388b;
import com.bumptech.glide.ComponentCallbacks2C1393g;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import p133t1.InterfaceC3360h;

/* renamed from: com.bumptech.glide.manager.i */
/* loaded from: classes.dex */
public class C1494i extends Fragment {

    /* renamed from: g0 */
    private final C1486a f6634g0;

    /* renamed from: h0 */
    private final InterfaceC3360h f6635h0;

    /* renamed from: i0 */
    private final Set<C1494i> f6636i0;

    /* renamed from: j0 */
    private C1494i f6637j0;

    /* renamed from: k0 */
    private ComponentCallbacks2C1393g f6638k0;

    /* renamed from: l0 */
    private Fragment f6639l0;

    /* renamed from: com.bumptech.glide.manager.i$a */
    private class a implements InterfaceC3360h {
        a() {
        }

        @Override // p133t1.InterfaceC3360h
        /* renamed from: a */
        public Set<ComponentCallbacks2C1393g> mo8066a() {
            Set<C1494i> m8095G1 = C1494i.this.m8095G1();
            HashSet hashSet = new HashSet(m8095G1.size());
            for (C1494i c1494i : m8095G1) {
                if (c1494i.m8097J1() != null) {
                    hashSet.add(c1494i.m8097J1());
                }
            }
            return hashSet;
        }

        public String toString() {
            return super.toString() + "{fragment=" + C1494i.this + "}";
        }
    }

    public C1494i() {
        this(new C1486a());
    }

    @SuppressLint({"ValidFragment"})
    public C1494i(C1486a c1486a) {
        this.f6635h0 = new a();
        this.f6636i0 = new HashSet();
        this.f6634g0 = c1486a;
    }

    /* renamed from: F1 */
    private void m8088F1(C1494i c1494i) {
        this.f6636i0.add(c1494i);
    }

    /* renamed from: I1 */
    private Fragment m8089I1() {
        Fragment m4565F = m4565F();
        return m4565F != null ? m4565F : this.f6639l0;
    }

    /* renamed from: L1 */
    private static FragmentManager m8090L1(Fragment fragment) {
        while (fragment.m4565F() != null) {
            fragment = fragment.m4565F();
        }
        return fragment.m4670z();
    }

    /* renamed from: M1 */
    private boolean m8091M1(Fragment fragment) {
        Fragment m8089I1 = m8089I1();
        while (true) {
            Fragment m4565F = fragment.m4565F();
            if (m4565F == null) {
                return false;
            }
            if (m4565F.equals(m8089I1)) {
                return true;
            }
            fragment = fragment.m4565F();
        }
    }

    /* renamed from: N1 */
    private void m8092N1(Context context, FragmentManager fragmentManager) {
        m8094R1();
        C1494i m8086k = ComponentCallbacks2C1388b.m7647c(context).m7661k().m8086k(fragmentManager);
        this.f6637j0 = m8086k;
        if (equals(m8086k)) {
            return;
        }
        this.f6637j0.m8088F1(this);
    }

    /* renamed from: O1 */
    private void m8093O1(C1494i c1494i) {
        this.f6636i0.remove(c1494i);
    }

    /* renamed from: R1 */
    private void m8094R1() {
        C1494i c1494i = this.f6637j0;
        if (c1494i != null) {
            c1494i.m8093O1(this);
            this.f6637j0 = null;
        }
    }

    /* renamed from: G1 */
    Set<C1494i> m8095G1() {
        C1494i c1494i = this.f6637j0;
        if (c1494i == null) {
            return Collections.emptySet();
        }
        if (equals(c1494i)) {
            return Collections.unmodifiableSet(this.f6636i0);
        }
        HashSet hashSet = new HashSet();
        for (C1494i c1494i2 : this.f6637j0.m8095G1()) {
            if (m8091M1(c1494i2.m8089I1())) {
                hashSet.add(c1494i2);
            }
        }
        return Collections.unmodifiableSet(hashSet);
    }

    /* renamed from: H1 */
    C1486a m8096H1() {
        return this.f6634g0;
    }

    /* renamed from: J1 */
    public ComponentCallbacks2C1393g m8097J1() {
        return this.f6638k0;
    }

    /* renamed from: K1 */
    public InterfaceC3360h m8098K1() {
        return this.f6635h0;
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: M0 */
    public void mo4580M0() {
        super.mo4580M0();
        this.f6634g0.m8070d();
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: N0 */
    public void mo4582N0() {
        super.mo4582N0();
        this.f6634g0.m8071e();
    }

    /* renamed from: P1 */
    void m8099P1(Fragment fragment) {
        FragmentManager m8090L1;
        this.f6639l0 = fragment;
        if (fragment == null || fragment.m4645q() == null || (m8090L1 = m8090L1(fragment)) == null) {
            return;
        }
        m8092N1(fragment.m4645q(), m8090L1);
    }

    /* renamed from: Q1 */
    public void m8100Q1(ComponentCallbacks2C1393g componentCallbacks2C1393g) {
        this.f6638k0 = componentCallbacks2C1393g;
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: m0 */
    public void mo4636m0(Context context) {
        super.mo4636m0(context);
        FragmentManager m8090L1 = m8090L1(this);
        if (m8090L1 == null) {
            if (Log.isLoggable("SupportRMFragment", 5)) {
                Log.w("SupportRMFragment", "Unable to register fragment with root, ancestor detached");
            }
        } else {
            try {
                m8092N1(m4645q(), m8090L1);
            } catch (IllegalStateException e6) {
                if (Log.isLoggable("SupportRMFragment", 5)) {
                    Log.w("SupportRMFragment", "Unable to register fragment with root", e6);
                }
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public String toString() {
        return super.toString() + "{parent=" + m8089I1() + "}";
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: u0 */
    public void mo4656u0() {
        super.mo4656u0();
        this.f6634g0.m8069c();
        m8094R1();
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: x0 */
    public void mo4665x0() {
        super.mo4665x0();
        this.f6639l0 = null;
        m8094R1();
    }
}
