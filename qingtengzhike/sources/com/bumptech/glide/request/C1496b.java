package com.bumptech.glide.request;

import com.bumptech.glide.request.RequestCoordinator;

/* renamed from: com.bumptech.glide.request.b */
/* loaded from: classes.dex */
public final class C1496b implements RequestCoordinator, InterfaceC1497c {

    /* renamed from: a */
    private final Object f6699a;

    /* renamed from: b */
    private final RequestCoordinator f6700b;

    /* renamed from: c */
    private volatile InterfaceC1497c f6701c;

    /* renamed from: d */
    private volatile InterfaceC1497c f6702d;

    /* renamed from: e */
    private RequestCoordinator.RequestState f6703e;

    /* renamed from: f */
    private RequestCoordinator.RequestState f6704f;

    public C1496b(Object obj, RequestCoordinator requestCoordinator) {
        RequestCoordinator.RequestState requestState = RequestCoordinator.RequestState.CLEARED;
        this.f6703e = requestState;
        this.f6704f = requestState;
        this.f6699a = obj;
        this.f6700b = requestCoordinator;
    }

    /* renamed from: k */
    private boolean m8175k(InterfaceC1497c interfaceC1497c) {
        return interfaceC1497c.equals(this.f6701c) || (this.f6703e == RequestCoordinator.RequestState.FAILED && interfaceC1497c.equals(this.f6702d));
    }

    /* renamed from: l */
    private boolean m8176l() {
        RequestCoordinator requestCoordinator = this.f6700b;
        return requestCoordinator == null || requestCoordinator.mo8106j(this);
    }

    /* renamed from: m */
    private boolean m8177m() {
        RequestCoordinator requestCoordinator = this.f6700b;
        return requestCoordinator == null || requestCoordinator.mo8103c(this);
    }

    /* renamed from: n */
    private boolean m8178n() {
        RequestCoordinator requestCoordinator = this.f6700b;
        return requestCoordinator == null || requestCoordinator.mo8104f(this);
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    /* renamed from: a */
    public void mo8101a(InterfaceC1497c interfaceC1497c) {
        synchronized (this.f6699a) {
            if (interfaceC1497c.equals(this.f6702d)) {
                this.f6704f = RequestCoordinator.RequestState.FAILED;
                RequestCoordinator requestCoordinator = this.f6700b;
                if (requestCoordinator != null) {
                    requestCoordinator.mo8101a(this);
                }
                return;
            }
            this.f6703e = RequestCoordinator.RequestState.FAILED;
            RequestCoordinator.RequestState requestState = this.f6704f;
            RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.RUNNING;
            if (requestState != requestState2) {
                this.f6704f = requestState2;
                this.f6702d.mo8130g();
            }
        }
    }

    @Override // com.bumptech.glide.request.RequestCoordinator, com.bumptech.glide.request.InterfaceC1497c
    /* renamed from: b */
    public boolean mo8102b() {
        boolean z5;
        synchronized (this.f6699a) {
            z5 = this.f6701c.mo8102b() || this.f6702d.mo8102b();
        }
        return z5;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    /* renamed from: c */
    public boolean mo8103c(InterfaceC1497c interfaceC1497c) {
        boolean z5;
        synchronized (this.f6699a) {
            z5 = m8177m() && m8175k(interfaceC1497c);
        }
        return z5;
    }

    @Override // com.bumptech.glide.request.InterfaceC1497c
    public void clear() {
        synchronized (this.f6699a) {
            RequestCoordinator.RequestState requestState = RequestCoordinator.RequestState.CLEARED;
            this.f6703e = requestState;
            this.f6701c.clear();
            if (this.f6704f != requestState) {
                this.f6704f = requestState;
                this.f6702d.clear();
            }
        }
    }

    @Override // com.bumptech.glide.request.InterfaceC1497c
    /* renamed from: d */
    public boolean mo8127d(InterfaceC1497c interfaceC1497c) {
        if (!(interfaceC1497c instanceof C1496b)) {
            return false;
        }
        C1496b c1496b = (C1496b) interfaceC1497c;
        return this.f6701c.mo8127d(c1496b.f6701c) && this.f6702d.mo8127d(c1496b.f6702d);
    }

    @Override // com.bumptech.glide.request.InterfaceC1497c
    /* renamed from: e */
    public boolean mo8128e() {
        boolean z5;
        synchronized (this.f6699a) {
            RequestCoordinator.RequestState requestState = this.f6703e;
            RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.CLEARED;
            z5 = requestState == requestState2 && this.f6704f == requestState2;
        }
        return z5;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    /* renamed from: f */
    public boolean mo8104f(InterfaceC1497c interfaceC1497c) {
        boolean z5;
        synchronized (this.f6699a) {
            z5 = m8178n() && m8175k(interfaceC1497c);
        }
        return z5;
    }

    @Override // com.bumptech.glide.request.InterfaceC1497c
    /* renamed from: g */
    public void mo8130g() {
        synchronized (this.f6699a) {
            RequestCoordinator.RequestState requestState = this.f6703e;
            RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.RUNNING;
            if (requestState != requestState2) {
                this.f6703e = requestState2;
                this.f6701c.mo8130g();
            }
        }
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public RequestCoordinator getRoot() {
        RequestCoordinator root;
        synchronized (this.f6699a) {
            RequestCoordinator requestCoordinator = this.f6700b;
            root = requestCoordinator != null ? requestCoordinator.getRoot() : this;
        }
        return root;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    /* renamed from: h */
    public void mo8105h(InterfaceC1497c interfaceC1497c) {
        synchronized (this.f6699a) {
            if (interfaceC1497c.equals(this.f6701c)) {
                this.f6703e = RequestCoordinator.RequestState.SUCCESS;
            } else if (interfaceC1497c.equals(this.f6702d)) {
                this.f6704f = RequestCoordinator.RequestState.SUCCESS;
            }
            RequestCoordinator requestCoordinator = this.f6700b;
            if (requestCoordinator != null) {
                requestCoordinator.mo8105h(this);
            }
        }
    }

    @Override // com.bumptech.glide.request.InterfaceC1497c
    /* renamed from: i */
    public boolean mo8132i() {
        boolean z5;
        synchronized (this.f6699a) {
            RequestCoordinator.RequestState requestState = this.f6703e;
            RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.SUCCESS;
            z5 = requestState == requestState2 || this.f6704f == requestState2;
        }
        return z5;
    }

    @Override // com.bumptech.glide.request.InterfaceC1497c
    public boolean isRunning() {
        boolean z5;
        synchronized (this.f6699a) {
            RequestCoordinator.RequestState requestState = this.f6703e;
            RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.RUNNING;
            z5 = requestState == requestState2 || this.f6704f == requestState2;
        }
        return z5;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    /* renamed from: j */
    public boolean mo8106j(InterfaceC1497c interfaceC1497c) {
        boolean z5;
        synchronized (this.f6699a) {
            z5 = m8176l() && m8175k(interfaceC1497c);
        }
        return z5;
    }

    /* renamed from: o */
    public void m8179o(InterfaceC1497c interfaceC1497c, InterfaceC1497c interfaceC1497c2) {
        this.f6701c = interfaceC1497c;
        this.f6702d = interfaceC1497c2;
    }

    @Override // com.bumptech.glide.request.InterfaceC1497c
    public void pause() {
        synchronized (this.f6699a) {
            RequestCoordinator.RequestState requestState = this.f6703e;
            RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.RUNNING;
            if (requestState == requestState2) {
                this.f6703e = RequestCoordinator.RequestState.PAUSED;
                this.f6701c.pause();
            }
            if (this.f6704f == requestState2) {
                this.f6704f = RequestCoordinator.RequestState.PAUSED;
                this.f6702d.pause();
            }
        }
    }
}
