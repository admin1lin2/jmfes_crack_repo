package androidx.constraintlayout.widget;

import android.util.SparseIntArray;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* renamed from: androidx.constraintlayout.widget.f */
/* loaded from: classes.dex */
public class C0452f {

    /* renamed from: a */
    private SparseIntArray f2968a = new SparseIntArray();

    /* renamed from: b */
    private HashMap<Integer, HashSet<WeakReference<a>>> f2969b = new HashMap<>();

    /* renamed from: androidx.constraintlayout.widget.f$a */
    public interface a {
    }

    /* renamed from: a */
    public void m2671a(int i6, a aVar) {
        HashSet<WeakReference<a>> hashSet = this.f2969b.get(Integer.valueOf(i6));
        if (hashSet == null) {
            hashSet = new HashSet<>();
            this.f2969b.put(Integer.valueOf(i6), hashSet);
        }
        hashSet.add(new WeakReference<>(aVar));
    }

    /* renamed from: b */
    public void m2672b(int i6, a aVar) {
        HashSet<WeakReference<a>> hashSet = this.f2969b.get(Integer.valueOf(i6));
        if (hashSet == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<WeakReference<a>> it = hashSet.iterator();
        while (it.hasNext()) {
            WeakReference<a> next = it.next();
            a aVar2 = next.get();
            if (aVar2 == null || aVar2 == aVar) {
                arrayList.add(next);
            }
        }
        hashSet.removeAll(arrayList);
    }
}
