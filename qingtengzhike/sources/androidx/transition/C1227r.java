package androidx.transition;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.core.view.C0664b1;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import p071k.C2607a;

/* renamed from: androidx.transition.r */
/* loaded from: classes.dex */
public class C1227r {

    /* renamed from: a */
    private static Transition f5583a = new AutoTransition();

    /* renamed from: b */
    private static ThreadLocal<WeakReference<C2607a<ViewGroup, ArrayList<Transition>>>> f5584b = new ThreadLocal<>();

    /* renamed from: c */
    static ArrayList<ViewGroup> f5585c = new ArrayList<>();

    /* renamed from: androidx.transition.r$a */
    private static class a implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

        /* renamed from: c */
        Transition f5586c;

        /* renamed from: f */
        ViewGroup f5587f;

        /* renamed from: androidx.transition.r$a$a, reason: collision with other inner class name */
        class C3519a extends C1226q {

            /* renamed from: a */
            final /* synthetic */ C2607a f5588a;

            C3519a(C2607a c2607a) {
                this.f5588a = c2607a;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.transition.Transition.InterfaceC1194f
            /* renamed from: e */
            public void mo6823e(Transition transition) {
                ((ArrayList) this.f5588a.get(a.this.f5587f)).remove(transition);
                transition.mo6893U(this);
            }
        }

        a(Transition transition, ViewGroup viewGroup) {
            this.f5586c = transition;
            this.f5587f = viewGroup;
        }

        /* renamed from: a */
        private void m7016a() {
            this.f5587f.getViewTreeObserver().removeOnPreDrawListener(this);
            this.f5587f.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            m7016a();
            if (!C1227r.f5585c.remove(this.f5587f)) {
                return true;
            }
            C2607a<ViewGroup, ArrayList<Transition>> m7013b = C1227r.m7013b();
            ArrayList<Transition> arrayList = m7013b.get(this.f5587f);
            ArrayList arrayList2 = null;
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                m7013b.put(this.f5587f, arrayList);
            } else if (arrayList.size() > 0) {
                arrayList2 = new ArrayList(arrayList);
            }
            arrayList.add(this.f5586c);
            this.f5586c.mo6898a(new C3519a(m7013b));
            this.f5586c.m6911m(this.f5587f, false);
            if (arrayList2 != null) {
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    ((Transition) it.next()).mo6895W(this.f5587f);
                }
            }
            this.f5586c.m6892T(this.f5587f);
            return true;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            m7016a();
            C1227r.f5585c.remove(this.f5587f);
            ArrayList<Transition> arrayList = C1227r.m7013b().get(this.f5587f);
            if (arrayList != null && arrayList.size() > 0) {
                Iterator<Transition> it = arrayList.iterator();
                while (it.hasNext()) {
                    it.next().mo6895W(this.f5587f);
                }
            }
            this.f5586c.m6912n(true);
        }
    }

    /* renamed from: a */
    public static void m7012a(ViewGroup viewGroup, Transition transition) {
        if (f5585c.contains(viewGroup) || !C0664b1.m3595Y(viewGroup)) {
            return;
        }
        f5585c.add(viewGroup);
        if (transition == null) {
            transition = f5583a;
        }
        Transition clone = transition.clone();
        m7015d(viewGroup, clone);
        C1224o.m7010c(viewGroup, null);
        m7014c(viewGroup, clone);
    }

    /* renamed from: b */
    static C2607a<ViewGroup, ArrayList<Transition>> m7013b() {
        C2607a<ViewGroup, ArrayList<Transition>> c2607a;
        WeakReference<C2607a<ViewGroup, ArrayList<Transition>>> weakReference = f5584b.get();
        if (weakReference != null && (c2607a = weakReference.get()) != null) {
            return c2607a;
        }
        C2607a<ViewGroup, ArrayList<Transition>> c2607a2 = new C2607a<>();
        f5584b.set(new WeakReference<>(c2607a2));
        return c2607a2;
    }

    /* renamed from: c */
    private static void m7014c(ViewGroup viewGroup, Transition transition) {
        if (transition == null || viewGroup == null) {
            return;
        }
        a aVar = new a(transition, viewGroup);
        viewGroup.addOnAttachStateChangeListener(aVar);
        viewGroup.getViewTreeObserver().addOnPreDrawListener(aVar);
    }

    /* renamed from: d */
    private static void m7015d(ViewGroup viewGroup, Transition transition) {
        ArrayList<Transition> arrayList = m7013b().get(viewGroup);
        if (arrayList != null && arrayList.size() > 0) {
            Iterator<Transition> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().mo6891S(viewGroup);
            }
        }
        if (transition != null) {
            transition.m6911m(viewGroup, true);
        }
        C1224o m7009b = C1224o.m7009b(viewGroup);
        if (m7009b != null) {
            m7009b.m7011a();
        }
    }
}
