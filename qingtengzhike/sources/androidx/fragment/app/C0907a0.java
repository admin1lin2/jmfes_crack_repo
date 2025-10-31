package androidx.fragment.app;

import android.graphics.Rect;
import android.transition.Transition;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.os.C0586e;
import java.util.ArrayList;
import java.util.List;

/* renamed from: androidx.fragment.app.a0 */
/* loaded from: classes.dex */
class C0907a0 extends AbstractC0909b0 {

    /* renamed from: androidx.fragment.app.a0$a */
    class a extends Transition.EpicenterCallback {

        /* renamed from: a */
        final /* synthetic */ Rect f3985a;

        a(Rect rect) {
            this.f3985a = rect;
        }

        @Override // android.transition.Transition.EpicenterCallback
        public Rect onGetEpicenter(Transition transition) {
            return this.f3985a;
        }
    }

    /* renamed from: androidx.fragment.app.a0$b */
    class b implements Transition.TransitionListener {

        /* renamed from: a */
        final /* synthetic */ View f3987a;

        /* renamed from: b */
        final /* synthetic */ ArrayList f3988b;

        b(View view, ArrayList arrayList) {
            this.f3987a = view;
            this.f3988b = arrayList;
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionCancel(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionEnd(Transition transition) {
            f.m4922b(transition, this);
            this.f3987a.setVisibility(8);
            int size = this.f3988b.size();
            for (int i6 = 0; i6 < size; i6++) {
                ((View) this.f3988b.get(i6)).setVisibility(0);
            }
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionPause(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionResume(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionStart(Transition transition) {
            f.m4922b(transition, this);
            f.m4921a(transition, this);
        }
    }

    /* renamed from: androidx.fragment.app.a0$c */
    class c implements Transition.TransitionListener {

        /* renamed from: a */
        final /* synthetic */ Object f3990a;

        /* renamed from: b */
        final /* synthetic */ ArrayList f3991b;

        /* renamed from: c */
        final /* synthetic */ Object f3992c;

        /* renamed from: d */
        final /* synthetic */ ArrayList f3993d;

        /* renamed from: e */
        final /* synthetic */ Object f3994e;

        /* renamed from: f */
        final /* synthetic */ ArrayList f3995f;

        c(Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2, Object obj3, ArrayList arrayList3) {
            this.f3990a = obj;
            this.f3991b = arrayList;
            this.f3992c = obj2;
            this.f3993d = arrayList2;
            this.f3994e = obj3;
            this.f3995f = arrayList3;
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionCancel(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionEnd(Transition transition) {
            f.m4922b(transition, this);
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionPause(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionResume(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionStart(Transition transition) {
            Object obj = this.f3990a;
            if (obj != null) {
                C0907a0.this.m4920w(obj, this.f3991b, null);
            }
            Object obj2 = this.f3992c;
            if (obj2 != null) {
                C0907a0.this.m4920w(obj2, this.f3993d, null);
            }
            Object obj3 = this.f3994e;
            if (obj3 != null) {
                C0907a0.this.m4920w(obj3, this.f3995f, null);
            }
        }
    }

    /* renamed from: androidx.fragment.app.a0$d */
    class d implements Transition.TransitionListener {

        /* renamed from: a */
        final /* synthetic */ Runnable f3997a;

        d(Runnable runnable) {
            this.f3997a = runnable;
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionCancel(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionEnd(Transition transition) {
            this.f3997a.run();
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionPause(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionResume(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionStart(Transition transition) {
        }
    }

    /* renamed from: androidx.fragment.app.a0$e */
    class e extends Transition.EpicenterCallback {

        /* renamed from: a */
        final /* synthetic */ Rect f3999a;

        e(Rect rect) {
            this.f3999a = rect;
        }

        @Override // android.transition.Transition.EpicenterCallback
        public Rect onGetEpicenter(Transition transition) {
            Rect rect = this.f3999a;
            if (rect == null || rect.isEmpty()) {
                return null;
            }
            return this.f3999a;
        }
    }

    /* renamed from: androidx.fragment.app.a0$f */
    static class f {
        /* renamed from: a */
        static void m4921a(Transition transition, Transition.TransitionListener transitionListener) {
            transition.addListener(transitionListener);
        }

        /* renamed from: b */
        static void m4922b(Transition transition, Transition.TransitionListener transitionListener) {
            transition.removeListener(transitionListener);
        }
    }

    C0907a0() {
    }

    /* renamed from: v */
    private static boolean m4904v(Transition transition) {
        return (AbstractC0909b0.m4943i(transition.getTargetIds()) && AbstractC0909b0.m4943i(transition.getTargetNames()) && AbstractC0909b0.m4943i(transition.getTargetTypes())) ? false : true;
    }

    @Override // androidx.fragment.app.AbstractC0909b0
    /* renamed from: a */
    public void mo4905a(Object obj, View view) {
        if (obj != null) {
            ((Transition) obj).addTarget(view);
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
            int transitionCount = transitionSet.getTransitionCount();
            while (i6 < transitionCount) {
                mo4906b(transitionSet.getTransitionAt(i6), arrayList);
                i6++;
            }
            return;
        }
        if (m4904v(transition) || !AbstractC0909b0.m4943i(transition.getTargets())) {
            return;
        }
        int size = arrayList.size();
        while (i6 < size) {
            transition.addTarget(arrayList.get(i6));
            i6++;
        }
    }

    @Override // androidx.fragment.app.AbstractC0909b0
    /* renamed from: c */
    public void mo4907c(ViewGroup viewGroup, Object obj) {
        TransitionManager.beginDelayedTransition(viewGroup, (Transition) obj);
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
            transition = new TransitionSet().addTransition(transition).addTransition(transition2).setOrdering(1);
        } else if (transition == null) {
            transition = transition2 != null ? transition2 : null;
        }
        if (transition3 == null) {
            return transition;
        }
        TransitionSet transitionSet = new TransitionSet();
        if (transition != null) {
            transitionSet.addTransition(transition);
        }
        transitionSet.addTransition(transition3);
        return transitionSet;
    }

    @Override // androidx.fragment.app.AbstractC0909b0
    /* renamed from: k */
    public Object mo4911k(Object obj, Object obj2, Object obj3) {
        TransitionSet transitionSet = new TransitionSet();
        if (obj != null) {
            transitionSet.addTransition((Transition) obj);
        }
        if (obj2 != null) {
            transitionSet.addTransition((Transition) obj2);
        }
        if (obj3 != null) {
            transitionSet.addTransition((Transition) obj3);
        }
        return transitionSet;
    }

    @Override // androidx.fragment.app.AbstractC0909b0
    /* renamed from: m */
    public void mo4912m(Object obj, View view, ArrayList<View> arrayList) {
        ((Transition) obj).addListener(new b(view, arrayList));
    }

    @Override // androidx.fragment.app.AbstractC0909b0
    /* renamed from: n */
    public void mo4913n(Object obj, Object obj2, ArrayList<View> arrayList, Object obj3, ArrayList<View> arrayList2, Object obj4, ArrayList<View> arrayList3) {
        ((Transition) obj).addListener(new c(obj2, arrayList, obj3, arrayList2, obj4, arrayList3));
    }

    @Override // androidx.fragment.app.AbstractC0909b0
    /* renamed from: o */
    public void mo4914o(Object obj, Rect rect) {
        if (obj != null) {
            ((Transition) obj).setEpicenterCallback(new e(rect));
        }
    }

    @Override // androidx.fragment.app.AbstractC0909b0
    /* renamed from: p */
    public void mo4915p(Object obj, View view) {
        if (view != null) {
            Rect rect = new Rect();
            m4944h(view, rect);
            ((Transition) obj).setEpicenterCallback(new a(rect));
        }
    }

    @Override // androidx.fragment.app.AbstractC0909b0
    /* renamed from: q */
    public void mo4916q(Fragment fragment, Object obj, C0586e c0586e, Runnable runnable) {
        ((Transition) obj).addListener(new d(runnable));
    }

    @Override // androidx.fragment.app.AbstractC0909b0
    /* renamed from: s */
    public void mo4917s(Object obj, View view, ArrayList<View> arrayList) {
        TransitionSet transitionSet = (TransitionSet) obj;
        List<View> targets = transitionSet.getTargets();
        targets.clear();
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            AbstractC0909b0.m4941d(targets, arrayList.get(i6));
        }
        targets.add(view);
        arrayList.add(view);
        mo4906b(transitionSet, arrayList);
    }

    @Override // androidx.fragment.app.AbstractC0909b0
    /* renamed from: t */
    public void mo4918t(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        TransitionSet transitionSet = (TransitionSet) obj;
        if (transitionSet != null) {
            transitionSet.getTargets().clear();
            transitionSet.getTargets().addAll(arrayList2);
            m4920w(transitionSet, arrayList, arrayList2);
        }
    }

    @Override // androidx.fragment.app.AbstractC0909b0
    /* renamed from: u */
    public Object mo4919u(Object obj) {
        if (obj == null) {
            return null;
        }
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.addTransition((Transition) obj);
        return transitionSet;
    }

    /* renamed from: w */
    public void m4920w(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        List<View> targets;
        Transition transition = (Transition) obj;
        int i6 = 0;
        if (transition instanceof TransitionSet) {
            TransitionSet transitionSet = (TransitionSet) transition;
            int transitionCount = transitionSet.getTransitionCount();
            while (i6 < transitionCount) {
                m4920w(transitionSet.getTransitionAt(i6), arrayList, arrayList2);
                i6++;
            }
            return;
        }
        if (m4904v(transition) || (targets = transition.getTargets()) == null || targets.size() != arrayList.size() || !targets.containsAll(arrayList)) {
            return;
        }
        int size = arrayList2 == null ? 0 : arrayList2.size();
        while (i6 < size) {
            transition.addTarget(arrayList2.get(i6));
            i6++;
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            transition.removeTarget(arrayList.get(size2));
        }
    }
}
