package kotlinx.coroutines.internal;

import java.util.Iterator;
import java.util.List;
import java.util.ServiceLoader;
import kotlin.sequences.InterfaceC2720g;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlinx.coroutines.AbstractC2861p1;

/* renamed from: kotlinx.coroutines.internal.r */
/* loaded from: classes.dex */
public final class C2832r {

    /* renamed from: a */
    public static final C2832r f12644a;

    /* renamed from: b */
    private static final boolean f12645b;

    /* renamed from: c */
    public static final AbstractC2861p1 f12646c;

    static {
        C2832r c2832r = new C2832r();
        f12644a = c2832r;
        f12645b = C2810a0.m14626e("kotlinx.coroutines.fast.service.loader", true);
        f12646c = c2832r.m14706a();
    }

    private C2832r() {
    }

    /* renamed from: a */
    private final AbstractC2861p1 m14706a() {
        InterfaceC2720g m14244c;
        List<InterfaceC2831q> m14261t;
        Object next;
        try {
            if (f12645b) {
                m14261t = C2822h.f12625a.m14676c();
            } else {
                m14244c = SequencesKt__SequencesKt.m14244c(ServiceLoader.load(InterfaceC2831q.class, InterfaceC2831q.class.getClassLoader()).iterator());
                m14261t = SequencesKt___SequencesKt.m14261t(m14244c);
            }
            Iterator<T> it = m14261t.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    int loadPriority = ((InterfaceC2831q) next).getLoadPriority();
                    do {
                        Object next2 = it.next();
                        int loadPriority2 = ((InterfaceC2831q) next2).getLoadPriority();
                        if (loadPriority < loadPriority2) {
                            next = next2;
                            loadPriority = loadPriority2;
                        }
                    } while (it.hasNext());
                }
            } else {
                next = null;
            }
            InterfaceC2831q interfaceC2831q = (InterfaceC2831q) next;
            AbstractC2861p1 m14711e = interfaceC2831q == null ? null : C2833s.m14711e(interfaceC2831q, m14261t);
            return m14711e == null ? C2833s.m14708b(null, null, 3, null) : m14711e;
        } catch (Throwable th) {
            return C2833s.m14708b(th, null, 2, null);
        }
    }
}
