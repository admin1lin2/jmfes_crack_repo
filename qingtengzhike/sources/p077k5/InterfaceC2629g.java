package p077k5;

import android.os.Looper;

/* renamed from: k5.g */
/* loaded from: classes.dex */
public interface InterfaceC2629g {

    /* renamed from: k5.g$a */
    public static class a implements InterfaceC2629g {

        /* renamed from: a */
        private final Looper f12375a;

        public a(Looper looper) {
            this.f12375a = looper;
        }

        @Override // p077k5.InterfaceC2629g
        /* renamed from: a */
        public InterfaceC2633k mo13951a(C2625c c2625c) {
            return new HandlerC2627e(c2625c, this.f12375a, 10);
        }

        @Override // p077k5.InterfaceC2629g
        /* renamed from: b */
        public boolean mo13952b() {
            return this.f12375a == Looper.myLooper();
        }
    }

    /* renamed from: a */
    InterfaceC2633k mo13951a(C2625c c2625c);

    /* renamed from: b */
    boolean mo13952b();
}
