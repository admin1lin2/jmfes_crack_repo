package com.bumptech.glide.request;

/* loaded from: classes.dex */
public interface RequestCoordinator {

    public enum RequestState {
        RUNNING(false),
        PAUSED(false),
        CLEARED(false),
        SUCCESS(true),
        FAILED(true);

        private final boolean isComplete;

        RequestState(boolean z5) {
            this.isComplete = z5;
        }

        boolean isComplete() {
            return this.isComplete;
        }
    }

    /* renamed from: a */
    void mo8101a(InterfaceC1497c interfaceC1497c);

    /* renamed from: b */
    boolean mo8102b();

    /* renamed from: c */
    boolean mo8103c(InterfaceC1497c interfaceC1497c);

    /* renamed from: f */
    boolean mo8104f(InterfaceC1497c interfaceC1497c);

    RequestCoordinator getRoot();

    /* renamed from: h */
    void mo8105h(InterfaceC1497c interfaceC1497c);

    /* renamed from: j */
    boolean mo8106j(InterfaceC1497c interfaceC1497c);
}
