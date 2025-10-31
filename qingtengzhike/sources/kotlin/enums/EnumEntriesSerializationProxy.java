package kotlin.enums;

import java.io.Serializable;
import java.lang.Enum;
import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;

/* loaded from: classes.dex */
public final class EnumEntriesSerializationProxy<E extends Enum<E>> implements Serializable {

    /* renamed from: f */
    private static final C2697a f12438f = new C2697a(null);
    private static final long serialVersionUID = 0;

    /* renamed from: c */
    private final Class<E> f12439c;

    /* renamed from: kotlin.enums.EnumEntriesSerializationProxy$a */
    private static final class C2697a {
        private C2697a() {
        }

        public /* synthetic */ C2697a(C2704f c2704f) {
            this();
        }
    }

    public EnumEntriesSerializationProxy(E[] entries) {
        C2706h.m14205f(entries, "entries");
        Class<E> cls = (Class<E>) entries.getClass().getComponentType();
        C2706h.m14202c(cls);
        this.f12439c = cls;
    }

    private final Object readResolve() {
        E[] enumConstants = this.f12439c.getEnumConstants();
        C2706h.m14204e(enumConstants, "c.enumConstants");
        return C2698a.m14192a(enumConstants);
    }
}
