package androidx.lifecycle;

import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public abstract class Lifecycle {

    /* renamed from: a */
    AtomicReference<Object> f4272a = new AtomicReference<>();

    public enum Event {
        ON_CREATE,
        ON_START,
        ON_RESUME,
        ON_PAUSE,
        ON_STOP,
        ON_DESTROY,
        ON_ANY;

        public static Event downFrom(State state) {
            int i6 = C0958a.f4274a[state.ordinal()];
            if (i6 == 1) {
                return ON_DESTROY;
            }
            if (i6 == 2) {
                return ON_STOP;
            }
            if (i6 != 3) {
                return null;
            }
            return ON_PAUSE;
        }

        public static Event downTo(State state) {
            int i6 = C0958a.f4274a[state.ordinal()];
            if (i6 == 1) {
                return ON_STOP;
            }
            if (i6 == 2) {
                return ON_PAUSE;
            }
            if (i6 != 4) {
                return null;
            }
            return ON_DESTROY;
        }

        public static Event upFrom(State state) {
            int i6 = C0958a.f4274a[state.ordinal()];
            if (i6 == 1) {
                return ON_START;
            }
            if (i6 == 2) {
                return ON_RESUME;
            }
            if (i6 != 5) {
                return null;
            }
            return ON_CREATE;
        }

        public static Event upTo(State state) {
            int i6 = C0958a.f4274a[state.ordinal()];
            if (i6 == 1) {
                return ON_CREATE;
            }
            if (i6 == 2) {
                return ON_START;
            }
            if (i6 != 3) {
                return null;
            }
            return ON_RESUME;
        }

        public State getTargetState() {
            switch (C0958a.f4275b[ordinal()]) {
                case 1:
                case 2:
                    return State.CREATED;
                case 3:
                case 4:
                    return State.STARTED;
                case 5:
                    return State.RESUMED;
                case 6:
                    return State.DESTROYED;
                default:
                    throw new IllegalArgumentException(this + " has no target state");
            }
        }
    }

    public enum State {
        DESTROYED,
        INITIALIZED,
        CREATED,
        STARTED,
        RESUMED;

        public boolean isAtLeast(State state) {
            return compareTo(state) >= 0;
        }
    }

    /* renamed from: androidx.lifecycle.Lifecycle$a */
    static /* synthetic */ class C0958a {

        /* renamed from: a */
        static final /* synthetic */ int[] f4274a;

        /* renamed from: b */
        static final /* synthetic */ int[] f4275b;

        static {
            int[] iArr = new int[Event.values().length];
            f4275b = iArr;
            try {
                iArr[Event.ON_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4275b[Event.ON_STOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f4275b[Event.ON_START.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f4275b[Event.ON_PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f4275b[Event.ON_RESUME.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f4275b[Event.ON_DESTROY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f4275b[Event.ON_ANY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            int[] iArr2 = new int[State.values().length];
            f4274a = iArr2;
            try {
                iArr2[State.CREATED.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f4274a[State.STARTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f4274a[State.RESUMED.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f4274a[State.DESTROYED.ordinal()] = 4;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f4274a[State.INITIALIZED.ordinal()] = 5;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    /* renamed from: a */
    public abstract void mo5221a(InterfaceC0991m interfaceC0991m);

    /* renamed from: b */
    public abstract State mo5222b();

    /* renamed from: c */
    public abstract void mo5223c(InterfaceC0991m interfaceC0991m);
}
