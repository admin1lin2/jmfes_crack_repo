package kotlinx.coroutines.internal;

import java.util.ArrayList;
import kotlin.jvm.internal.C2704f;

/* renamed from: kotlinx.coroutines.internal.j */
/* loaded from: classes.dex */
public final class C2824j<E> {
    /* renamed from: a */
    public static <E> Object m14679a(Object obj) {
        return obj;
    }

    /* renamed from: b */
    public static /* synthetic */ Object m14680b(Object obj, int i6, C2704f c2704f) {
        if ((i6 & 1) != 0) {
            obj = null;
        }
        return m14679a(obj);
    }

    /* renamed from: c */
    public static final Object m14681c(Object obj, E e6) {
        if (obj == null) {
            return m14679a(e6);
        }
        if (obj instanceof ArrayList) {
            ((ArrayList) obj).add(e6);
            return m14679a(obj);
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(obj);
        arrayList.add(e6);
        return m14679a(arrayList);
    }
}
