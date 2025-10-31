package com.bumptech.glide.request;

import com.bumptech.glide.request.RequestCoordinator;

/* renamed from: com.bumptech.glide.request.g */
/* loaded from: classes.dex */
public class C1501g implements RequestCoordinator, InterfaceC1497c {

    /* renamed from: a */
    private final RequestCoordinator f6705a;

    /* renamed from: b */
    private final Object f6706b;

    /* renamed from: c */
    private volatile InterfaceC1497c f6707c;

    /* renamed from: d */
    private volatile InterfaceC1497c f6708d;

    /* renamed from: e */
    private RequestCoordinator.RequestState f6709e;

    /* renamed from: f */
    private RequestCoordinator.RequestState f6710f;

    /* renamed from: g */
    private boolean f6711g;

    public C1501g(Object obj, RequestCoordinator requestCoordinator) {
        RequestCoordinator.RequestState requestState = RequestCoordinator.RequestState.CLEARED;
        this.f6709e = requestState;
        this.f6710f = requestState;
        this.f6706b = obj;
        this.f6705a = requestCoordinator;
    }

    /* renamed from: k */
    private boolean m8185k() {
        RequestCoordinator requestCoordinator = this.f6705a;
        return requestCoordinator == null || requestCoordinator.mo8106j(this);
    }

    /* renamed from: l */
    private boolean m8186l() {
        RequestCoordinator requestCoordinator = this.f6705a;
        return requestCoordinator == null || requestCoordinator.mo8103c(this);
    }

    /* renamed from: m */
    private boolean m8187m() {
        RequestCoordinator requestCoordinator = this.f6705a;
        return requestCoordinator == null || requestCoordinator.mo8104f(this);
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    /* renamed from: a */
    public void mo8101a(InterfaceC1497c interfaceC1497c) {
        synchronized (this.f6706b) {
            if (!interfaceC1497c.equals(this.f6707c)) {
                this.f6710f = RequestCoordinator.RequestState.FAILED;
                return;
            }
            this.f6709e = RequestCoordinator.RequestState.FAILED;
            RequestCoordinator requestCoordinator = this.f6705a;
            if (requestCoordinator != null) {
                requestCoordinator.mo8101a(this);
            }
        }
    }

    @Override // com.bumptech.glide.request.RequestCoordinator, com.bumptech.glide.request.InterfaceC1497c
    /* renamed from: b */
    public boolean mo8102b() {
        boolean z5;
        synchronized (this.f6706b) {
            z5 = this.f6708d.mo8102b() || this.f6707c.mo8102b();
        }
        return z5;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    /* renamed from: c */
    public boolean mo8103c(InterfaceC1497c interfaceC1497c) {
        boolean z5;
        synchronized (this.f6706b) {
            z5 = m8186l() && interfaceC1497c.equals(this.f6707c) && !mo8102b();
        }
        return z5;
    }

    @Override // com.bumptech.glide.request.InterfaceC1497c
    public void clear() {
        synchronized (this.f6706b) {
            this.f6711g = false;
            RequestCoordinator.RequestState requestState = RequestCoordinator.RequestState.CLEARED;
            this.f6709e = requestState;
            this.f6710f = requestState;
            this.f6708d.clear();
            this.f6707c.clear();
        }
    }

    @Override // com.bumptech.glide.request.InterfaceC1497c
    /* renamed from: d */
    public boolean mo8127d(InterfaceC1497c interfaceC1497c) {
        if (!(interfaceC1497c instanceof C1501g)) {
            return false;
        }
        C1501g c1501g = (C1501g) interfaceC1497c;
        if (this.f6707c == null) {
            if (c1501g.f6707c != null) {
                return false;
            }
        } else if (!this.f6707c.mo8127d(c1501g.f6707c)) {
            return false;
        }
        if (this.f6708d == null) {
            if (c1501g.f6708d != null) {
                return false;
            }
        } else if (!this.f6708d.mo8127d(c1501g.f6708d)) {
            return false;
        }
        return true;
    }

    @Override // com.bumptech.glide.request.InterfaceC1497c
    /* renamed from: e */
    public boolean mo8128e() {
        boolean z5;
        synchronized (this.f6706b) {
            z5 = this.f6709e == RequestCoordinator.RequestState.CLEARED;
        }
        return z5;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    /* renamed from: f */
    public boolean mo8104f(InterfaceC1497c interfaceC1497c) {
        boolean z5;
        synchronized (this.f6706b) {
            z5 = m8187m() && (interfaceC1497c.equals(this.f6707c) || this.f6709e != RequestCoordinator.RequestState.SUCCESS);
        }
        return z5;
    }

    @Override // com.bumptech.glide.request.InterfaceC1497c
    /* renamed from: g */
    public void mo8130g() {
        synchronized (this.f6706b) {
            this.f6711g = true;
            try {
                if (this.f6709e != RequestCoordinator.RequestState.SUCCESS) {
                    RequestCoordinator.RequestState requestState = this.f6710f;
                    RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.RUNNING;
                    if (requestState != requestState2) {
                        this.f6710f = requestState2;
                        this.f6708d.mo8130g();
                    }
                }
                if (this.f6711g) {
                    RequestCoordinator.RequestState requestState3 = this.f6709e;
                    RequestCoordinator.RequestState requestState4 = RequestCoordinator.RequestState.RUNNING;
                    if (requestState3 != requestState4) {
                        this.f6709e = requestState4;
                        this.f6707c.mo8130g();
                    }
                }
            } finally {
                this.f6711g = false;
            }
        }
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public RequestCoordinator getRoot() {
        RequestCoordinator root;
        synchronized (this.f6706b) {
            RequestCoordinator requestCoordinator = this.f6705a;
            root = requestCoordinator != null ? requestCoordinator.getRoot() : this;
        }
        return root;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    /* renamed from: h */
    public void mo8105h(InterfaceC1497c interfaceC1497c) {
        synchronized (this.f6706b) {
            if (interfaceC1497c.equals(this.f6708d)) {
                this.f6710f = RequestCoordinator.RequestState.SUCCESS;
                return;
            }
            this.f6709e = RequestCoordinator.RequestState.SUCCESS;
            RequestCoordinator requestCoordinator = this.f6705a;
            if (requestCoordinator != null) {
                requestCoordinator.mo8105h(this);
            }
            if (!this.f6710f.isComplete()) {
                this.f6708d.clear();
            }
        }
    }

    @Override // com.bumptech.glide.request.InterfaceC1497c
    /* renamed from: i */
    public boolean mo8132i() {
        boolean z5;
        synchronized (this.f6706b) {
            z5 = this.f6709e == RequestCoordinator.RequestState.SUCCESS;
        }
        return z5;
    }

    @Override // com.bumptech.glide.request.InterfaceC1497c
    public boolean isRunning() {
        boolean z5;
        synchronized (this.f6706b) {
            z5 = this.f6709e == RequestCoordinator.RequestState.RUNNING;
        }
        return z5;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    /* renamed from: j */
    public boolean mo8106j(InterfaceC1497c interfaceC1497c) {
        boolean z5;
        synchronized (this.f6706b) {
            z5 = m8185k() && interfaceC1497c.equals(this.f6707c) && this.f6709e != RequestCoordinator.RequestState.PAUSED;
        }
        return z5;
    }

    /* renamed from: n */
    public void m8188n(InterfaceC1497c interfaceC1497c, InterfaceC1497c interfaceC1497c2) {
        this.f6707c = interfaceC1497c;
        this.f6708d = interfaceC1497c2;
    }

    @Override // com.bumptech.glide.request.InterfaceC1497c
    public void pause() {
        synchronized (this.f6706b) {
            if (!this.f6710f.isComplete()) {
                this.f6710f = RequestCoordinator.RequestState.PAUSED;
                this.f6708d.pause();
            }
            if (!this.f6709e.isComplete()) {
                this.f6709e = RequestCoordinator.RequestState.PAUSED;
                this.f6707c.pause();
            }
        }
    }
}
