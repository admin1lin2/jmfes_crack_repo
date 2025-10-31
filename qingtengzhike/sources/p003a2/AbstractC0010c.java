package p003a2;

/* renamed from: a2.c */
/* loaded from: classes.dex */
public abstract class AbstractC0010c {

    /* renamed from: a2.c$b */
    private static class b extends AbstractC0010c {

        /* renamed from: a */
        private volatile boolean f123a;

        b() {
            super();
        }

        @Override // p003a2.AbstractC0010c
        /* renamed from: b */
        public void mo88b(boolean z5) {
            this.f123a = z5;
        }

        @Override // p003a2.AbstractC0010c
        /* renamed from: c */
        public void mo89c() {
            if (this.f123a) {
                throw new IllegalStateException("Already released");
            }
        }
    }

    private AbstractC0010c() {
    }

    /* renamed from: a */
    public static AbstractC0010c m87a() {
        return new b();
    }

    /* renamed from: b */
    abstract void mo88b(boolean z5);

    /* renamed from: c */
    public abstract void mo89c();
}
