package androidx.transition;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.os.C0586e;
import androidx.fragment.app.AbstractC0909b0;
import androidx.fragment.app.Fragment;
import androidx.transition.Transition;
import java.util.ArrayList;
import java.util.List;

@SuppressLint({"RestrictedApi"})
/* renamed from: androidx.transition.d */
/* loaded from: classes.dex */
public class C1206d extends AbstractC0909b0 {

    /* renamed from: androidx.transition.d$a */
    class a extends Transition.AbstractC1193e {

        /* renamed from: a */
        final /* synthetic */ Rect f5523a;

        a(Rect rect) {
            this.f5523a = rect;
        }

        @Override // androidx.transition.Transition.AbstractC1193e
        /* renamed from: a */
        public Rect mo6924a(Transition transition) {
            return this.f5523a;
        }
    }

    /* renamed from: androidx.transition.d$b */
    class b implements Transition.InterfaceC1194f {

        /* renamed from: a */
        final /* synthetic */ View f5525a;

        /* renamed from: b */
        final /* synthetic */ ArrayList f5526b;

        b(View view, ArrayList arrayList) {
            this.f5525a = view;
            this.f5526b = arrayList;
        }

        @Override // androidx.transition.Transition.InterfaceC1194f
        /* renamed from: a */
        public void mo6925a(Transition transition) {
            transition.mo6893U(this);
            transition.mo6898a(this);
        }

        @Override // androidx.transition.Transition.InterfaceC1194f
        /* renamed from: b */
        public void mo6820b(Transition transition) {
        }

        @Override // androidx.transition.Transition.InterfaceC1194f
        /* renamed from: c */
        public void mo6821c(Transition transition) {
        }

        @Override // androidx.transition.Transition.InterfaceC1194f
        /* renamed from: d */
        public void mo6822d(Transition transition) {
        }

        @Override // androidx.transition.Transition.InterfaceC1194f
        /* renamed from: e */
        public void mo6823e(Transition transition) {
            transition.mo6893U(this);
            this.f5525a.setVisibility(8);
            int size = this.f5526b.size();
            for (int i6 = 0; i6 < size; i6++) {
                ((View) this.f5526b.get(i6)).setVisibility(0);
            }
        }
    }

    /* renamed from: androidx.transition.d$c */
    class c extends C1226q {

        /* renamed from: a */
        final /* synthetic */ Object f5528a;

        /* renamed from: b */
        final /* synthetic */ ArrayList f5529b;

        /* renamed from: c */
        final /* synthetic */ Object f5530c;

        /* renamed from: d */
        final /* synthetic */ ArrayList f5531d;

        /* renamed from: e */
        final /* synthetic */ Object f5532e;

        /* renamed from: f */
        final /* synthetic */ ArrayList f5533f;

        c(Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2, Object obj3, ArrayList arrayList3) {
            this.f5528a = obj;
            this.f5529b = arrayList;
            this.f5530c = obj2;
            this.f5531d = arrayList2;
            this.f5532e = obj3;
            this.f5533f = arrayList3;
        }

        @Override // androidx.transition.C1226q, androidx.transition.Transition.InterfaceC1194f
        /* renamed from: a */
        public void mo6925a(Transition transition) {
            Object obj = this.f5528a;
            if (obj != null) {
                C1206d.this.m6974w(obj, this.f5529b, null);
            }
            Object obj2 = this.f5530c;
            if (obj2 != null) {
                C1206d.this.m6974w(obj2, this.f5531d, null);
            }
            Object obj3 = this.f5532e;
            if (obj3 != null) {
                C1206d.this.m6974w(obj3, this.f5533f, null);
            }
        }

        @Override // androidx.transition.Transition.InterfaceC1194f
        /* renamed from: e */
        public void mo6823e(Transition transition) {
            transition.mo6893U(this);
        }
    }

    /* renamed from: androidx.transition.d$d */
    class d implements C0586e.b {

        /* renamed from: a */
        final /* synthetic */ Transition f5535a;

        d(Transition transition) {
            this.f5535a = transition;
        }

        @Override // androidx.core.os.C0586e.b
        public void onCancel() {
            this.f5535a.mo6908h();
        }
    }

    /* renamed from: androidx.transition.d$e */
    class e implements Transition.InterfaceC1194f {

        /* renamed from: a */
        final /* synthetic */ Runnable f5537a;

        e(Runnable runnable) {
            this.f5537a = runnable;
        }

        @Override // androidx.transition.Transition.InterfaceC1194f
        /* renamed from: a */
        public void mo6925a(Transition transition) {
        }

        @Override // androidx.transition.Transition.InterfaceC1194f
        /* renamed from: b */
        public void mo6820b(Transition transition) {
        }

        @Override // androidx.transition.Transition.InterfaceC1194f
        /* renamed from: c */
        public void mo6821c(Transition transition) {
        }

        @Override // androidx.transition.Transition.InterfaceC1194f
        /* renamed from: d */
        public void mo6822d(Transition transition) {
        }

        @Override // androidx.transition.Transition.InterfaceC1194f
        /* renamed from: e */
        public void mo6823e(Transition transition) {
            this.f5537a.run();
        }
    }

    /* renamed from: androidx.transition.d$f */
    class f extends Transition.AbstractC1193e {

        /* renamed from: a */
        final /* synthetic */ Rect f5539a;

        f(Rect rect) {
            this.f5539a = rect;
        }

        @Override // androidx.transition.Transition.AbstractC1193e
        /* renamed from: a */
        public Rect mo6924a(Transition transition) {
            Rect rect = this.f5539a;
            if (rect == null || rect.isEmpty()) {
                return null;
            }
            return this.f5539a;
        }
    }

    /* renamed from: v */
    private static boolean m6973v(Transition transition) {
        return (AbstractC0909b0.m4943i(transition.m6884C()) && AbstractC0909b0.m4943i(transition.m6885D()) && AbstractC0909b0.m4943i(transition.m6886E())) ? false : true;
    }

    @Override // androidx.fragment.app.AbstractC0909b0
    /* renamed from: a */
    public void mo4905a(Object obj, View view) {
        if (obj != null) {
            ((Transition) obj).mo6900b(view);
        }
    }

    @Override // androidx.fragment.app.AbstractC0909b0
    /* renamed from: b */
    public void mo4906b(Object obj, ArrayList<View> arrayList) {
        Transition transition = (Transition) obj;
        if (transition == null) {
            return;
        }
        int i6 = 0;
        if (transition instanceof TransitionSet) {
            TransitionSet transitionSet = (TransitionSet) transition;
            int m6932n0 = transitionSet.m6932n0();
            while (i6 < m6932n0) {
                mo4906b(transitionSet.m6931m0(i6), arrayList);
                i6++;
            }
            return;
        }
        if (m6973v(transition) || !AbstractC0909b0.m4943i(transition.m6887F())) {
            return;
        }
        int size = arrayList.size();
        while (i6 < size) {
            transition.mo6900b(arrayList.get(i6));
            i6++;
        }
    }

    @Override // androidx.fragment.app.AbstractC0909b0
    /* renamed from: c */
    public void mo4907c(ViewGroup viewGroup, Object obj) {
        C1227r.m7012a(viewGroup, (Transition) obj);
    }

    @Override // androidx.fragment.app.AbstractC0909b0
    /* renamed from: e */
    public boolean mo4908e(Object obj) {
        return obj instanceof Transition;
    }

    @Override // androidx.fragment.app.AbstractC0909b0
    /* renamed from: f */
    public Object mo4909f(Object obj) {
        if (obj != null) {
            return ((Transition) obj).clone();
        }
        return null;
    }

    @Override // androidx.fragment.app.AbstractC0909b0
    /* renamed from: j */
    public Object mo4910j(Object obj, Object obj2, Object obj3) {
        Transition transition = (Transition) obj;
        Transition transition2 = (Transition) obj2;
        Transition transition3 = (Transition) obj3;
        if (transition != null && transition2 != null) {
            transition = new TransitionSet().m6930k0(transition).m6930k0(transition2).m6937s0(1);
        } else if (transition == null) {
            transition = transition2 != null ? transition2 : null;
        }
        if (transition3 == null) {
            return transition;
        }
        TransitionSet transitionSet = new TransitionSet();
        if (transition != null) {
            transitionSet.m6930k0(transition);
        }
        transitionSet.m6930k0(transition3);
        return transitionSet;
    }

    @Override // androidx.fragment.app.AbstractC0909b0
    /* renamed from: k */
    public Object mo4911k(Object obj, Object obj2, Object obj3) {
        TransitionSet transitionSet = new TransitionSet();
        if (obj != null) {
            transitionSet.m6930k0((Transition) obj);
        }
        if (obj2 != null) {
            transitionSet.m6930k0((Transition) obj2);
        }
        if (obj3 != null) {
            transitionSet.m6930k0((Transition) obj3);
        }
        return transitionSet;
    }

    @Override // androidx.fragment.app.AbstractC0909b0
    /* renamed from: m */
    public void mo4912m(Object obj, View view, ArrayList<View> arrayList) {
        ((Transition) obj).mo6898a(new b(view, arrayList));
    }

    @Override // androidx.fragment.app.AbstractC0909b0
    /* renamed from: n */
    public void mo4913n(Object obj, Object obj2, ArrayList<View> arrayList, Object obj3, ArrayList<View> arrayList2, Object obj4, ArrayList<View> arrayList3) {
        ((Transition) obj).mo6898a(new c(obj2, arrayList, obj3, arrayList2, obj4, arrayList3));
    }

    @Override // androidx.fragment.app.AbstractC0909b0
    /* renamed from: o */
    public void mo4914o(Object obj, Rect rect) {
        if (obj != null) {
            ((Transition) obj).mo6899a0(new f(rect));
        }
    }

    @Override // androidx.fragment.app.AbstractC0909b0
    /* renamed from: p */
    public void mo4915p(Object obj, View view) {
        if (view != null) {
            Rect rect = new Rect();
            m4944h(view, rect);
            ((Transition) obj).mo6899a0(new a(rect));
        }
    }

    @Override // androidx.fragment.app.AbstractC0909b0
    /* renamed from: q */
    public void mo4916q(Fragment fragment, Object obj, C0586e c0586e, Runnable runnable) {
        Transition transition = (Transition) obj;
        c0586e.m3241b(new d(transition));
        transition.mo6898a(new e(runnable));
    }

    @Override // androidx.fragment.app.AbstractC0909b0
    /* renamed from: s */
    public void mo4917s(Object obj, View view, ArrayList<View> arrayList) {
        TransitionSet transitionSet = (TransitionSet) obj;
        List<View> m6887F = transitionSet.m6887F();
        m6887F.clear();
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            AbstractC0909b0.m4941d(m6887F, arrayList.get(i6));
        }
        m6887F.add(view);
        arrayList.add(view);
        mo4906b(transitionSet, arrayList);
    }

    @Override // androidx.fragment.app.AbstractC0909b0
    /* renamed from: t */
    public void mo4918t(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        TransitionSet transitionSet = (TransitionSet) obj;
        if (transitionSet != null) {
            transitionSet.m6887F().clear();
            transitionSet.m6887F().addAll(arrayList2);
            m6974w(transitionSet, arrayList, arrayList2);
        }
    }

    @Override // androidx.fragment.app.AbstractC0909b0
    /* renamed from: u */
    public Object mo4919u(Object obj) {
        if (obj == null) {
            return null;
        }
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.m6930k0((Transition) obj);
        return transitionSet;
    }

    /* renamed from: w */
    public void m6974w(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        Transition transition = (Transition) obj;
        int i6 = 0;
        if (transition instanceof TransitionSet) {
            TransitionSet transitionSet = (TransitionSet) transition;
            int m6932n0 = transitionSet.m6932n0();
            while (i6 < m6932n0) {
                m6974w(transitionSet.m6931m0(i6), arrayList, arrayList2);
                i6++;
            }
            return;
        }
        if (m6973v(transition)) {
            return;
        }
        List<View> m6887F = transition.m6887F();
        if (m6887F.size() == arrayList.size() && m6887F.containsAll(arrayList)) {
            int size = arrayList2 == null ? 0 : arrayList2.size();
            while (i6 < size) {
                transition.mo6900b(arrayList2.get(i6));
                i6++;
            }
            for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                transition.mo6894V(arrayList.get(size2));
            }
        }
    }
}
