package kotlin.enums;

import kotlin.jvm.internal.C2706h;
import p055h4.InterfaceC2512a;

/* renamed from: kotlin.enums.a */
/* loaded from: classes.dex */
public final class C2698a {
    /* renamed from: a */
    public static final <E extends Enum<E>> InterfaceC2512a<E> m14192a(E[] entries) {
        C2706h.m14205f(entries, "entries");
        return new EnumEntriesList(entries);
    }
}
