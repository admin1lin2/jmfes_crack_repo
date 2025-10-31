package p077k5;

import java.util.ArrayList;
import java.util.List;

/* renamed from: k5.i */
/* loaded from: classes.dex */
final class C2631i {

    /* renamed from: d */
    private static final List<C2631i> f12378d = new ArrayList();

    /* renamed from: a */
    Object f12379a;

    /* renamed from: b */
    C2638p f12380b;

    /* renamed from: c */
    C2631i f12381c;

    private C2631i(Object obj, C2638p c2638p) {
        this.f12379a = obj;
        this.f12380b = c2638p;
    }

    /* renamed from: a */
    static C2631i m13953a(C2638p c2638p, Object obj) {
        List<C2631i> list = f12378d;
        synchronized (list) {
            int size = list.size();
            if (size <= 0) {
                return new C2631i(obj, c2638p);
            }
            C2631i remove = list.remove(size - 1);
            remove.f12379a = obj;
            remove.f12380b = c2638p;
            remove.f12381c = null;
            return remove;
        }
    }

    /* renamed from: b */
    static void m13954b(C2631i c2631i) {
        c2631i.f12379a = null;
        c2631i.f12380b = null;
        c2631i.f12381c = null;
        List<C2631i> list = f12378d;
        synchronized (list) {
            if (list.size() < 10000) {
                list.add(c2631i);
            }
        }
    }
}
