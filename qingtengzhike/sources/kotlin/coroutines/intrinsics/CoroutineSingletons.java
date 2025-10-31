package kotlin.coroutines.intrinsics;

import kotlin.enums.C2698a;
import p055h4.InterfaceC2512a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class CoroutineSingletons {

    /* renamed from: c */
    private static final /* synthetic */ CoroutineSingletons[] f12428c;

    /* renamed from: f */
    private static final /* synthetic */ InterfaceC2512a f12429f;
    public static final CoroutineSingletons COROUTINE_SUSPENDED = new CoroutineSingletons("COROUTINE_SUSPENDED", 0);
    public static final CoroutineSingletons UNDECIDED = new CoroutineSingletons("UNDECIDED", 1);
    public static final CoroutineSingletons RESUMED = new CoroutineSingletons("RESUMED", 2);

    static {
        CoroutineSingletons[] m14168a = m14168a();
        f12428c = m14168a;
        f12429f = C2698a.m14192a(m14168a);
    }

    private CoroutineSingletons(String str, int i6) {
    }

    /* renamed from: a */
    private static final /* synthetic */ CoroutineSingletons[] m14168a() {
        return new CoroutineSingletons[]{COROUTINE_SUSPENDED, UNDECIDED, RESUMED};
    }

    public static InterfaceC2512a<CoroutineSingletons> getEntries() {
        return f12429f;
    }

    public static CoroutineSingletons valueOf(String str) {
        return (CoroutineSingletons) Enum.valueOf(CoroutineSingletons.class, str);
    }

    public static CoroutineSingletons[] values() {
        return (CoroutineSingletons[]) f12428c.clone();
    }
}
