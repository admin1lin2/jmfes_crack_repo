package kotlin.reflect;

import kotlin.enums.C2698a;
import p055h4.InterfaceC2512a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class KVisibility {

    /* renamed from: c */
    private static final /* synthetic */ KVisibility[] f12458c;

    /* renamed from: f */
    private static final /* synthetic */ InterfaceC2512a f12459f;
    public static final KVisibility PUBLIC = new KVisibility("PUBLIC", 0);
    public static final KVisibility PROTECTED = new KVisibility("PROTECTED", 1);
    public static final KVisibility INTERNAL = new KVisibility("INTERNAL", 2);
    public static final KVisibility PRIVATE = new KVisibility("PRIVATE", 3);

    static {
        KVisibility[] m14243a = m14243a();
        f12458c = m14243a;
        f12459f = C2698a.m14192a(m14243a);
    }

    private KVisibility(String str, int i6) {
    }

    /* renamed from: a */
    private static final /* synthetic */ KVisibility[] m14243a() {
        return new KVisibility[]{PUBLIC, PROTECTED, INTERNAL, PRIVATE};
    }

    public static InterfaceC2512a<KVisibility> getEntries() {
        return f12459f;
    }

    public static KVisibility valueOf(String str) {
        return (KVisibility) Enum.valueOf(KVisibility.class, str);
    }

    public static KVisibility[] values() {
        return (KVisibility[]) f12458c.clone();
    }
}
