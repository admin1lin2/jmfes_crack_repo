package androidx.coordinatorlayout.widget;

import androidx.core.util.C0620f;
import androidx.core.util.InterfaceC0619e;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import p071k.C2613g;

/* renamed from: androidx.coordinatorlayout.widget.a */
/* loaded from: classes.dex */
public final class C0462a<T> {

    /* renamed from: a */
    private final InterfaceC0619e<ArrayList<T>> f3032a = new C0620f(10);

    /* renamed from: b */
    private final C2613g<T, ArrayList<T>> f3033b = new C2613g<>();

    /* renamed from: c */
    private final ArrayList<T> f3034c = new ArrayList<>();

    /* renamed from: d */
    private final HashSet<T> f3035d = new HashSet<>();

    /* renamed from: e */
    private void m2778e(T t5, ArrayList<T> arrayList, HashSet<T> hashSet) {
        if (arrayList.contains(t5)) {
            return;
        }
        if (hashSet.contains(t5)) {
            throw new RuntimeException("This graph contains cyclic dependencies");
        }
        hashSet.add(t5);
        ArrayList<T> arrayList2 = this.f3033b.get(t5);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            for (int i6 = 0; i6 < size; i6++) {
                m2778e(arrayList2.get(i6), arrayList, hashSet);
            }
        }
        hashSet.remove(t5);
        arrayList.add(t5);
    }

    /* renamed from: f */
    private ArrayList<T> m2779f() {
        ArrayList<T> mo81b = this.f3032a.mo81b();
        return mo81b == null ? new ArrayList<>() : mo81b;
    }

    /* renamed from: k */
    private void m2780k(ArrayList<T> arrayList) {
        arrayList.clear();
        this.f3032a.mo80a(arrayList);
    }

    /* renamed from: a */
    public void m2781a(T t5, T t6) {
        if (!this.f3033b.containsKey(t5) || !this.f3033b.containsKey(t6)) {
            throw new IllegalArgumentException("All nodes must be present in the graph before being added as an edge");
        }
        ArrayList<T> arrayList = this.f3033b.get(t5);
        if (arrayList == null) {
            arrayList = m2779f();
            this.f3033b.put(t5, arrayList);
        }
        arrayList.add(t6);
    }

    /* renamed from: b */
    public void m2782b(T t5) {
        if (this.f3033b.containsKey(t5)) {
            return;
        }
        this.f3033b.put(t5, null);
    }

    /* renamed from: c */
    public void m2783c() {
        int size = this.f3033b.size();
        for (int i6 = 0; i6 < size; i6++) {
            ArrayList<T> m13886m = this.f3033b.m13886m(i6);
            if (m13886m != null) {
                m2780k(m13886m);
            }
        }
        this.f3033b.clear();
    }

    /* renamed from: d */
    public boolean m2784d(T t5) {
        return this.f3033b.containsKey(t5);
    }

    /* renamed from: g */
    public List m2785g(T t5) {
        return this.f3033b.get(t5);
    }

    /* renamed from: h */
    public List<T> m2786h(T t5) {
        int size = this.f3033b.size();
        ArrayList arrayList = null;
        for (int i6 = 0; i6 < size; i6++) {
            ArrayList<T> m13886m = this.f3033b.m13886m(i6);
            if (m13886m != null && m13886m.contains(t5)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(this.f3033b.m13882i(i6));
            }
        }
        return arrayList;
    }

    /* renamed from: i */
    public ArrayList<T> m2787i() {
        this.f3034c.clear();
        this.f3035d.clear();
        int size = this.f3033b.size();
        for (int i6 = 0; i6 < size; i6++) {
            m2778e(this.f3033b.m13882i(i6), this.f3034c, this.f3035d);
        }
        return this.f3034c;
    }

    /* renamed from: j */
    public boolean m2788j(T t5) {
        int size = this.f3033b.size();
        for (int i6 = 0; i6 < size; i6++) {
            ArrayList<T> m13886m = this.f3033b.m13886m(i6);
            if (m13886m != null && m13886m.contains(t5)) {
                return true;
            }
        }
        return false;
    }
}
