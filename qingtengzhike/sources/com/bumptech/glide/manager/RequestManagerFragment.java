package com.bumptech.glide.manager;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Fragment;
import android.util.Log;
import com.bumptech.glide.ComponentCallbacks2C1388b;
import com.bumptech.glide.ComponentCallbacks2C1393g;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import p133t1.InterfaceC3360h;

@Deprecated
/* loaded from: classes.dex */
public class RequestManagerFragment extends Fragment {

    /* renamed from: c */
    private final C1486a f6614c;

    /* renamed from: f */
    private final InterfaceC3360h f6615f;

    /* renamed from: g */
    private final Set<RequestManagerFragment> f6616g;

    /* renamed from: h */
    private ComponentCallbacks2C1393g f6617h;

    /* renamed from: i */
    private RequestManagerFragment f6618i;

    /* renamed from: j */
    private Fragment f6619j;

    /* renamed from: com.bumptech.glide.manager.RequestManagerFragment$a */
    private class C1485a implements InterfaceC3360h {
        C1485a() {
        }

        @Override // p133t1.InterfaceC3360h
        /* renamed from: a */
        public Set<ComponentCallbacks2C1393g> mo8066a() {
            Set<RequestManagerFragment> m8060b = RequestManagerFragment.this.m8060b();
            HashSet hashSet = new HashSet(m8060b.size());
            for (RequestManagerFragment requestManagerFragment : m8060b) {
                if (requestManagerFragment.m8062e() != null) {
                    hashSet.add(requestManagerFragment.m8062e());
                }
            }
            return hashSet;
        }

        public String toString() {
            return super.toString() + "{fragment=" + RequestManagerFragment.this + "}";
        }
    }

    public RequestManagerFragment() {
        this(new C1486a());
    }

    @SuppressLint({"ValidFragment"})
    RequestManagerFragment(C1486a c1486a) {
        this.f6615f = new C1485a();
        this.f6616g = new HashSet();
        this.f6614c = c1486a;
    }

    /* renamed from: a */
    private void m8054a(RequestManagerFragment requestManagerFragment) {
        this.f6616g.add(requestManagerFragment);
    }

    @TargetApi(17)
    /* renamed from: d */
    private Fragment m8055d() {
        Fragment parentFragment = getParentFragment();
        return parentFragment != null ? parentFragment : this.f6619j;
    }

    @TargetApi(17)
    /* renamed from: g */
    private boolean m8056g(Fragment fragment) {
        Fragment parentFragment = getParentFragment();
        while (true) {
            Fragment parentFragment2 = fragment.getParentFragment();
            if (parentFragment2 == null) {
                return false;
            }
            if (parentFragment2.equals(parentFragment)) {
                return true;
            }
            fragment = fragment.getParentFragment();
        }
    }

    /* renamed from: h */
    private void m8057h(Activity activity) {
        m8059l();
        RequestManagerFragment m8085i = ComponentCallbacks2C1388b.m7647c(activity).m7661k().m8085i(activity);
        this.f6618i = m8085i;
        if (equals(m8085i)) {
            return;
        }
        this.f6618i.m8054a(this);
    }

    /* renamed from: i */
    private void m8058i(RequestManagerFragment requestManagerFragment) {
        this.f6616g.remove(requestManagerFragment);
    }

    /* renamed from: l */
    private void m8059l() {
        RequestManagerFragment requestManagerFragment = this.f6618i;
        if (requestManagerFragment != null) {
            requestManagerFragment.m8058i(this);
            this.f6618i = null;
        }
    }

    @TargetApi(17)
    /* renamed from: b */
    Set<RequestManagerFragment> m8060b() {
        if (equals(this.f6618i)) {
            return Collections.unmodifiableSet(this.f6616g);
        }
        if (this.f6618i == null) {
            return Collections.emptySet();
        }
        HashSet hashSet = new HashSet();
        for (RequestManagerFragment requestManagerFragment : this.f6618i.m8060b()) {
            if (m8056g(requestManagerFragment.getParentFragment())) {
                hashSet.add(requestManagerFragment);
            }
        }
        return Collections.unmodifiableSet(hashSet);
    }

    /* renamed from: c */
    C1486a m8061c() {
        return this.f6614c;
    }

    /* renamed from: e */
    public ComponentCallbacks2C1393g m8062e() {
        return this.f6617h;
    }

    /* renamed from: f */
    public InterfaceC3360h m8063f() {
        return this.f6615f;
    }

    /* renamed from: j */
    void m8064j(Fragment fragment) {
        this.f6619j = fragment;
        if (fragment == null || fragment.getActivity() == null) {
            return;
        }
        m8057h(fragment.getActivity());
    }

    /* renamed from: k */
    public void m8065k(ComponentCallbacks2C1393g componentCallbacks2C1393g) {
        this.f6617h = componentCallbacks2C1393g;
    }

    @Override // android.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        try {
            m8057h(activity);
        } catch (IllegalStateException e6) {
            if (Log.isLoggable("RMFragment", 5)) {
                Log.w("RMFragment", "Unable to register fragment with root", e6);
            }
        }
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.f6614c.m8069c();
        m8059l();
    }

    @Override // android.app.Fragment
    public void onDetach() {
        super.onDetach();
        m8059l();
    }

    @Override // android.app.Fragment
    public void onStart() {
        super.onStart();
        this.f6614c.m8070d();
    }

    @Override // android.app.Fragment
    public void onStop() {
        super.onStop();
        this.f6614c.m8071e();
    }

    @Override // android.app.Fragment
    public String toString() {
        return super.toString() + "{parent=" + m8055d() + "}";
    }
}
