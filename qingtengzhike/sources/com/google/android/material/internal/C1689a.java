package com.google.android.material.internal;

import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.internal.InterfaceC1703j;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: com.google.android.material.internal.a */
/* loaded from: classes.dex */
public class C1689a<T extends InterfaceC1703j<T>> {

    /* renamed from: a */
    private final Map<Integer, T> f7976a = new HashMap();

    /* renamed from: b */
    private final Set<Integer> f7977b = new HashSet();

    /* renamed from: c */
    private b f7978c;

    /* renamed from: d */
    private boolean f7979d;

    /* renamed from: e */
    private boolean f7980e;

    /* renamed from: com.google.android.material.internal.a$a */
    class a implements InterfaceC1703j.a<T> {
        a() {
        }

        @Override // com.google.android.material.internal.InterfaceC1703j.a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo9668a(T t5, boolean z5) {
            if (!z5) {
                C1689a c1689a = C1689a.this;
                if (!c1689a.m9656r(t5, c1689a.f7980e)) {
                    return;
                }
            } else if (!C1689a.this.m9654g(t5)) {
                return;
            }
            C1689a.this.m9655m();
        }
    }

    /* renamed from: com.google.android.material.internal.a$b */
    public interface b {
        /* renamed from: a */
        void mo9040a(Set<Integer> set);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public boolean m9654g(InterfaceC1703j<T> interfaceC1703j) {
        int id = interfaceC1703j.getId();
        if (this.f7977b.contains(Integer.valueOf(id))) {
            return false;
        }
        T t5 = this.f7976a.get(Integer.valueOf(m9662k()));
        if (t5 != null) {
            m9656r(t5, false);
        }
        boolean add = this.f7977b.add(Integer.valueOf(id));
        if (!interfaceC1703j.isChecked()) {
            interfaceC1703j.setChecked(true);
        }
        return add;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m */
    public void m9655m() {
        b bVar = this.f7978c;
        if (bVar != null) {
            bVar.mo9040a(m9660i());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r */
    public boolean m9656r(InterfaceC1703j<T> interfaceC1703j, boolean z5) {
        int id = interfaceC1703j.getId();
        if (!this.f7977b.contains(Integer.valueOf(id))) {
            return false;
        }
        if (z5 && this.f7977b.size() == 1 && this.f7977b.contains(Integer.valueOf(id))) {
            interfaceC1703j.setChecked(true);
            return false;
        }
        boolean remove = this.f7977b.remove(Integer.valueOf(id));
        if (interfaceC1703j.isChecked()) {
            interfaceC1703j.setChecked(false);
        }
        return remove;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: e */
    public void m9657e(T t5) {
        this.f7976a.put(Integer.valueOf(t5.getId()), t5);
        if (t5.isChecked()) {
            m9654g(t5);
        }
        t5.setInternalOnCheckedChangeListener(new a());
    }

    /* renamed from: f */
    public void m9658f(int i6) {
        T t5 = this.f7976a.get(Integer.valueOf(i6));
        if (t5 != null && m9654g(t5)) {
            m9655m();
        }
    }

    /* renamed from: h */
    public void m9659h() {
        boolean z5 = !this.f7977b.isEmpty();
        Iterator<T> it = this.f7976a.values().iterator();
        while (it.hasNext()) {
            m9656r(it.next(), false);
        }
        if (z5) {
            m9655m();
        }
    }

    /* renamed from: i */
    public Set<Integer> m9660i() {
        return new HashSet(this.f7977b);
    }

    /* renamed from: j */
    public List<Integer> m9661j(ViewGroup viewGroup) {
        Set<Integer> m9660i = m9660i();
        ArrayList arrayList = new ArrayList();
        for (int i6 = 0; i6 < viewGroup.getChildCount(); i6++) {
            View childAt = viewGroup.getChildAt(i6);
            if ((childAt instanceof InterfaceC1703j) && m9660i.contains(Integer.valueOf(childAt.getId()))) {
                arrayList.add(Integer.valueOf(childAt.getId()));
            }
        }
        return arrayList;
    }

    /* renamed from: k */
    public int m9662k() {
        if (!this.f7979d || this.f7977b.isEmpty()) {
            return -1;
        }
        return this.f7977b.iterator().next().intValue();
    }

    /* renamed from: l */
    public boolean m9663l() {
        return this.f7979d;
    }

    /* renamed from: n */
    public void m9664n(T t5) {
        t5.setInternalOnCheckedChangeListener(null);
        this.f7976a.remove(Integer.valueOf(t5.getId()));
        this.f7977b.remove(Integer.valueOf(t5.getId()));
    }

    /* renamed from: o */
    public void m9665o(b bVar) {
        this.f7978c = bVar;
    }

    /* renamed from: p */
    public void m9666p(boolean z5) {
        this.f7980e = z5;
    }

    /* renamed from: q */
    public void m9667q(boolean z5) {
        if (this.f7979d != z5) {
            this.f7979d = z5;
            m9659h();
        }
    }
}
