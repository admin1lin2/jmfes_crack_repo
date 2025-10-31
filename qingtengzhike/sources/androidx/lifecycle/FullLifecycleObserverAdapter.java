package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;

/* loaded from: classes.dex */
class FullLifecycleObserverAdapter implements InterfaceC0990l {

    /* renamed from: c */
    private final InterfaceC0981g f4267c;

    /* renamed from: f */
    private final InterfaceC0990l f4268f;

    /* renamed from: androidx.lifecycle.FullLifecycleObserverAdapter$a */
    static /* synthetic */ class C0955a {

        /* renamed from: a */
        static final /* synthetic */ int[] f4269a;

        static {
            int[] iArr = new int[Lifecycle.Event.values().length];
            f4269a = iArr;
            try {
                iArr[Lifecycle.Event.ON_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4269a[Lifecycle.Event.ON_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f4269a[Lifecycle.Event.ON_RESUME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f4269a[Lifecycle.Event.ON_PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f4269a[Lifecycle.Event.ON_STOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f4269a[Lifecycle.Event.ON_DESTROY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f4269a[Lifecycle.Event.ON_ANY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    FullLifecycleObserverAdapter(InterfaceC0981g interfaceC0981g, InterfaceC0990l interfaceC0990l) {
        this.f4267c = interfaceC0981g;
        this.f4268f = interfaceC0990l;
    }

    @Override // androidx.lifecycle.InterfaceC0990l
    /* renamed from: d */
    public void mo217d(InterfaceC0992n interfaceC0992n, Lifecycle.Event event) {
        switch (C0955a.f4269a[event.ordinal()]) {
            case 1:
                this.f4267c.mo4399c(interfaceC0992n);
                break;
            case 2:
                this.f4267c.mo4401g(interfaceC0992n);
                break;
            case 3:
                this.f4267c.mo4397a(interfaceC0992n);
                break;
            case 4:
                this.f4267c.mo4400f(interfaceC0992n);
                break;
            case 5:
                this.f4267c.mo4402h(interfaceC0992n);
                break;
            case 6:
                this.f4267c.mo4398b(interfaceC0992n);
                break;
            case 7:
                throw new IllegalArgumentException("ON_ANY must not been send by anybody");
        }
        InterfaceC0990l interfaceC0990l = this.f4268f;
        if (interfaceC0990l != null) {
            interfaceC0990l.mo217d(interfaceC0992n, event);
        }
    }
}
