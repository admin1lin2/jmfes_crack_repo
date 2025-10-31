package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.core.os.C0586e;
import androidx.core.util.C0622h;
import androidx.core.view.C0664b1;
import androidx.core.view.C0795z2;
import androidx.core.view.ViewTreeObserverOnPreDrawListenerC0773v0;
import androidx.fragment.app.C0918h;
import androidx.fragment.app.SpecialEffectsController;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p071k.C2607a;

/* renamed from: androidx.fragment.app.b */
/* loaded from: classes.dex */
class C0908b extends SpecialEffectsController {

    /* renamed from: androidx.fragment.app.b$a */
    static /* synthetic */ class a {

        /* renamed from: a */
        static final /* synthetic */ int[] f4001a;

        static {
            int[] iArr = new int[SpecialEffectsController.Operation.State.values().length];
            f4001a = iArr;
            try {
                iArr[SpecialEffectsController.Operation.State.GONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4001a[SpecialEffectsController.Operation.State.INVISIBLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f4001a[SpecialEffectsController.Operation.State.REMOVED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f4001a[SpecialEffectsController.Operation.State.VISIBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: androidx.fragment.app.b$b */
    class b implements Runnable {

        /* renamed from: c */
        final /* synthetic */ List f4002c;

        /* renamed from: f */
        final /* synthetic */ SpecialEffectsController.Operation f4003f;

        b(List list, SpecialEffectsController.Operation operation) {
            this.f4002c = list;
            this.f4003f = operation;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f4002c.contains(this.f4003f)) {
                this.f4002c.remove(this.f4003f);
                C0908b.this.m4926s(this.f4003f);
            }
        }
    }

    /* renamed from: androidx.fragment.app.b$c */
    class c extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ ViewGroup f4005a;

        /* renamed from: b */
        final /* synthetic */ View f4006b;

        /* renamed from: c */
        final /* synthetic */ boolean f4007c;

        /* renamed from: d */
        final /* synthetic */ SpecialEffectsController.Operation f4008d;

        /* renamed from: e */
        final /* synthetic */ k f4009e;

        c(ViewGroup viewGroup, View view, boolean z5, SpecialEffectsController.Operation operation, k kVar) {
            this.f4005a = viewGroup;
            this.f4006b = view;
            this.f4007c = z5;
            this.f4008d = operation;
            this.f4009e = kVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f4005a.endViewTransition(this.f4006b);
            if (this.f4007c) {
                this.f4008d.m4877e().applyState(this.f4006b);
            }
            this.f4009e.m4931a();
            if (FragmentManager.m4705J0(2)) {
                Log.v("FragmentManager", "Animator from operation " + this.f4008d + " has ended.");
            }
        }
    }

    /* renamed from: androidx.fragment.app.b$d */
    class d implements C0586e.b {

        /* renamed from: a */
        final /* synthetic */ Animator f4011a;

        /* renamed from: b */
        final /* synthetic */ SpecialEffectsController.Operation f4012b;

        d(Animator animator, SpecialEffectsController.Operation operation) {
            this.f4011a = animator;
            this.f4012b = operation;
        }

        @Override // androidx.core.os.C0586e.b
        public void onCancel() {
            this.f4011a.end();
            if (FragmentManager.m4705J0(2)) {
                Log.v("FragmentManager", "Animator from operation " + this.f4012b + " has been canceled.");
            }
        }
    }

    /* renamed from: androidx.fragment.app.b$e */
    class e implements Animation.AnimationListener {

        /* renamed from: a */
        final /* synthetic */ SpecialEffectsController.Operation f4014a;

        /* renamed from: b */
        final /* synthetic */ ViewGroup f4015b;

        /* renamed from: c */
        final /* synthetic */ View f4016c;

        /* renamed from: d */
        final /* synthetic */ k f4017d;

        /* renamed from: androidx.fragment.app.b$e$a */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                e eVar = e.this;
                eVar.f4015b.endViewTransition(eVar.f4016c);
                e.this.f4017d.m4931a();
            }
        }

        e(SpecialEffectsController.Operation operation, ViewGroup viewGroup, View view, k kVar) {
            this.f4014a = operation;
            this.f4015b = viewGroup;
            this.f4016c = view;
            this.f4017d = kVar;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            this.f4015b.post(new a());
            if (FragmentManager.m4705J0(2)) {
                Log.v("FragmentManager", "Animation from operation " + this.f4014a + " has ended.");
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            if (FragmentManager.m4705J0(2)) {
                Log.v("FragmentManager", "Animation from operation " + this.f4014a + " has reached onAnimationStart.");
            }
        }
    }

    /* renamed from: androidx.fragment.app.b$f */
    class f implements C0586e.b {

        /* renamed from: a */
        final /* synthetic */ View f4020a;

        /* renamed from: b */
        final /* synthetic */ ViewGroup f4021b;

        /* renamed from: c */
        final /* synthetic */ k f4022c;

        /* renamed from: d */
        final /* synthetic */ SpecialEffectsController.Operation f4023d;

        f(View view, ViewGroup viewGroup, k kVar, SpecialEffectsController.Operation operation) {
            this.f4020a = view;
            this.f4021b = viewGroup;
            this.f4022c = kVar;
            this.f4023d = operation;
        }

        @Override // androidx.core.os.C0586e.b
        public void onCancel() {
            this.f4020a.clearAnimation();
            this.f4021b.endViewTransition(this.f4020a);
            this.f4022c.m4931a();
            if (FragmentManager.m4705J0(2)) {
                Log.v("FragmentManager", "Animation from operation " + this.f4023d + " has been cancelled.");
            }
        }
    }

    /* renamed from: androidx.fragment.app.b$g */
    class g implements Runnable {

        /* renamed from: c */
        final /* synthetic */ SpecialEffectsController.Operation f4025c;

        /* renamed from: f */
        final /* synthetic */ SpecialEffectsController.Operation f4026f;

        /* renamed from: g */
        final /* synthetic */ boolean f4027g;

        /* renamed from: h */
        final /* synthetic */ C2607a f4028h;

        g(SpecialEffectsController.Operation operation, SpecialEffectsController.Operation operation2, boolean z5, C2607a c2607a) {
            this.f4025c = operation;
            this.f4026f = operation2;
            this.f4027g = z5;
            this.f4028h = c2607a;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0938z.m5103a(this.f4025c.m4878f(), this.f4026f.m4878f(), this.f4027g, this.f4028h, false);
        }
    }

    /* renamed from: androidx.fragment.app.b$h */
    class h implements Runnable {

        /* renamed from: c */
        final /* synthetic */ AbstractC0909b0 f4030c;

        /* renamed from: f */
        final /* synthetic */ View f4031f;

        /* renamed from: g */
        final /* synthetic */ Rect f4032g;

        h(AbstractC0909b0 abstractC0909b0, View view, Rect rect) {
            this.f4030c = abstractC0909b0;
            this.f4031f = view;
            this.f4032g = rect;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f4030c.m4944h(this.f4031f, this.f4032g);
        }
    }

    /* renamed from: androidx.fragment.app.b$i */
    class i implements Runnable {

        /* renamed from: c */
        final /* synthetic */ ArrayList f4034c;

        i(ArrayList arrayList) {
            this.f4034c = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0938z.m5106d(this.f4034c, 4);
        }
    }

    /* renamed from: androidx.fragment.app.b$j */
    class j implements Runnable {

        /* renamed from: c */
        final /* synthetic */ m f4036c;

        /* renamed from: f */
        final /* synthetic */ SpecialEffectsController.Operation f4037f;

        j(m mVar, SpecialEffectsController.Operation operation) {
            this.f4036c = mVar;
            this.f4037f = operation;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f4036c.m4931a();
            if (FragmentManager.m4705J0(2)) {
                Log.v("FragmentManager", "Transition for operation " + this.f4037f + "has completed");
            }
        }
    }

    /* renamed from: androidx.fragment.app.b$k */
    private static class k extends l {

        /* renamed from: c */
        private boolean f4039c;

        /* renamed from: d */
        private boolean f4040d;

        /* renamed from: e */
        private C0918h.a f4041e;

        k(SpecialEffectsController.Operation operation, C0586e c0586e, boolean z5) {
            super(operation, c0586e);
            this.f4040d = false;
            this.f4039c = z5;
        }

        /* renamed from: e */
        C0918h.a m4930e(Context context) {
            if (this.f4040d) {
                return this.f4041e;
            }
            C0918h.a m4971b = C0918h.m4971b(context, m4932b().m4878f(), m4932b().m4877e() == SpecialEffectsController.Operation.State.VISIBLE, this.f4039c);
            this.f4041e = m4971b;
            this.f4040d = true;
            return m4971b;
        }
    }

    /* renamed from: androidx.fragment.app.b$l */
    private static class l {

        /* renamed from: a */
        private final SpecialEffectsController.Operation f4042a;

        /* renamed from: b */
        private final C0586e f4043b;

        l(SpecialEffectsController.Operation operation, C0586e c0586e) {
            this.f4042a = operation;
            this.f4043b = c0586e;
        }

        /* renamed from: a */
        void m4931a() {
            this.f4042a.m4876d(this.f4043b);
        }

        /* renamed from: b */
        SpecialEffectsController.Operation m4932b() {
            return this.f4042a;
        }

        /* renamed from: c */
        C0586e m4933c() {
            return this.f4043b;
        }

        /* renamed from: d */
        boolean m4934d() {
            SpecialEffectsController.Operation.State state;
            SpecialEffectsController.Operation.State from = SpecialEffectsController.Operation.State.from(this.f4042a.m4878f().f3777M);
            SpecialEffectsController.Operation.State m4877e = this.f4042a.m4877e();
            return from == m4877e || !(from == (state = SpecialEffectsController.Operation.State.VISIBLE) || m4877e == state);
        }
    }

    /* renamed from: androidx.fragment.app.b$m */
    private static class m extends l {

        /* renamed from: c */
        private final Object f4044c;

        /* renamed from: d */
        private final boolean f4045d;

        /* renamed from: e */
        private final Object f4046e;

        m(SpecialEffectsController.Operation operation, C0586e c0586e, boolean z5, boolean z6) {
            super(operation, c0586e);
            boolean z7;
            Object obj;
            if (operation.m4877e() == SpecialEffectsController.Operation.State.VISIBLE) {
                Fragment m4878f = operation.m4878f();
                this.f4044c = z5 ? m4878f.m4577L() : m4878f.m4651s();
                Fragment m4878f2 = operation.m4878f();
                z7 = z5 ? m4878f2.m4630k() : m4878f2.m4627j();
            } else {
                Fragment m4878f3 = operation.m4878f();
                this.f4044c = z5 ? m4878f3.m4581N() : m4878f3.m4661w();
                z7 = true;
            }
            this.f4045d = z7;
            if (z6) {
                Fragment m4878f4 = operation.m4878f();
                obj = z5 ? m4878f4.m4585P() : m4878f4.m4583O();
            } else {
                obj = null;
            }
            this.f4046e = obj;
        }

        /* renamed from: f */
        private AbstractC0909b0 m4935f(Object obj) {
            if (obj == null) {
                return null;
            }
            AbstractC0909b0 abstractC0909b0 = C0938z.f4166a;
            if (abstractC0909b0 != null && abstractC0909b0.mo4908e(obj)) {
                return abstractC0909b0;
            }
            AbstractC0909b0 abstractC0909b02 = C0938z.f4167b;
            if (abstractC0909b02 != null && abstractC0909b02.mo4908e(obj)) {
                return abstractC0909b02;
            }
            throw new IllegalArgumentException("Transition " + obj + " for fragment " + m4932b().m4878f() + " is not a valid framework Transition or AndroidX Transition");
        }

        /* renamed from: e */
        AbstractC0909b0 m4936e() {
            AbstractC0909b0 m4935f = m4935f(this.f4044c);
            AbstractC0909b0 m4935f2 = m4935f(this.f4046e);
            if (m4935f == null || m4935f2 == null || m4935f == m4935f2) {
                return m4935f != null ? m4935f : m4935f2;
            }
            throw new IllegalArgumentException("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + m4932b().m4878f() + " returned Transition " + this.f4044c + " which uses a different Transition  type than its shared element transition " + this.f4046e);
        }

        /* renamed from: g */
        public Object m4937g() {
            return this.f4046e;
        }

        /* renamed from: h */
        Object m4938h() {
            return this.f4044c;
        }

        /* renamed from: i */
        public boolean m4939i() {
            return this.f4046e != null;
        }

        /* renamed from: j */
        boolean m4940j() {
            return this.f4045d;
        }
    }

    C0908b(ViewGroup viewGroup) {
        super(viewGroup);
    }

    /* renamed from: w */
    private void m4923w(List<k> list, List<SpecialEffectsController.Operation> list2, boolean z5, Map<SpecialEffectsController.Operation, Boolean> map) {
        int i6;
        StringBuilder sb;
        String str;
        boolean z6;
        Context context;
        View view;
        C0918h.a m4930e;
        SpecialEffectsController.Operation operation;
        ViewGroup m4870m = m4870m();
        Context context2 = m4870m.getContext();
        ArrayList arrayList = new ArrayList();
        Iterator<k> it = list.iterator();
        boolean z7 = false;
        while (true) {
            i6 = 2;
            if (!it.hasNext()) {
                break;
            }
            k next = it.next();
            if (next.m4934d() || (m4930e = next.m4930e(context2)) == null) {
                next.m4931a();
            } else {
                Animator animator = m4930e.f4087b;
                if (animator == null) {
                    arrayList.add(next);
                } else {
                    SpecialEffectsController.Operation m4932b = next.m4932b();
                    Fragment m4878f = m4932b.m4878f();
                    if (Boolean.TRUE.equals(map.get(m4932b))) {
                        if (FragmentManager.m4705J0(2)) {
                            Log.v("FragmentManager", "Ignoring Animator set on " + m4878f + " as this Fragment was involved in a Transition.");
                        }
                        next.m4931a();
                    } else {
                        boolean z8 = m4932b.m4877e() == SpecialEffectsController.Operation.State.GONE;
                        if (z8) {
                            list2.remove(m4932b);
                        }
                        View view2 = m4878f.f3777M;
                        m4870m.startViewTransition(view2);
                        animator.addListener(new c(m4870m, view2, z8, m4932b, next));
                        animator.setTarget(view2);
                        animator.start();
                        if (FragmentManager.m4705J0(2)) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("Animator from operation ");
                            operation = m4932b;
                            sb2.append(operation);
                            sb2.append(" has started.");
                            Log.v("FragmentManager", sb2.toString());
                        } else {
                            operation = m4932b;
                        }
                        next.m4933c().m3241b(new d(animator, operation));
                        z7 = true;
                    }
                }
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            k kVar = (k) it2.next();
            SpecialEffectsController.Operation m4932b2 = kVar.m4932b();
            Fragment m4878f2 = m4932b2.m4878f();
            if (z5) {
                if (FragmentManager.m4705J0(i6)) {
                    sb = new StringBuilder();
                    sb.append("Ignoring Animation set on ");
                    sb.append(m4878f2);
                    str = " as Animations cannot run alongside Transitions.";
                    sb.append(str);
                    Log.v("FragmentManager", sb.toString());
                }
                kVar.m4931a();
            } else if (z7) {
                if (FragmentManager.m4705J0(i6)) {
                    sb = new StringBuilder();
                    sb.append("Ignoring Animation set on ");
                    sb.append(m4878f2);
                    str = " as Animations cannot run alongside Animators.";
                    sb.append(str);
                    Log.v("FragmentManager", sb.toString());
                }
                kVar.m4931a();
            } else {
                View view3 = m4878f2.f3777M;
                Animation animation = (Animation) C0622h.m3361f(((C0918h.a) C0622h.m3361f(kVar.m4930e(context2))).f4086a);
                if (m4932b2.m4877e() != SpecialEffectsController.Operation.State.REMOVED) {
                    view3.startAnimation(animation);
                    kVar.m4931a();
                    z6 = z7;
                    context = context2;
                    view = view3;
                } else {
                    m4870m.startViewTransition(view3);
                    C0918h.b bVar = new C0918h.b(animation, m4870m, view3);
                    z6 = z7;
                    context = context2;
                    view = view3;
                    bVar.setAnimationListener(new e(m4932b2, m4870m, view3, kVar));
                    view.startAnimation(bVar);
                    if (FragmentManager.m4705J0(2)) {
                        Log.v("FragmentManager", "Animation from operation " + m4932b2 + " has started.");
                    }
                }
                kVar.m4933c().m3241b(new f(view, m4870m, kVar, m4932b2));
                z7 = z6;
                context2 = context;
                i6 = 2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: x */
    private Map<SpecialEffectsController.Operation, Boolean> m4924x(List<m> list, List<SpecialEffectsController.Operation> list2, boolean z5, SpecialEffectsController.Operation operation, SpecialEffectsController.Operation operation2) {
        String str;
        String str2;
        String str3;
        View view;
        Object obj;
        ArrayList<View> arrayList;
        Object obj2;
        ArrayList<View> arrayList2;
        HashMap hashMap;
        View view2;
        Object mo4911k;
        C2607a c2607a;
        ArrayList<View> arrayList3;
        SpecialEffectsController.Operation operation3;
        ArrayList<View> arrayList4;
        Rect rect;
        AbstractC0909b0 abstractC0909b0;
        HashMap hashMap2;
        SpecialEffectsController.Operation operation4;
        View view3;
        View view4;
        View view5;
        boolean z6 = z5;
        SpecialEffectsController.Operation operation5 = operation;
        SpecialEffectsController.Operation operation6 = operation2;
        HashMap hashMap3 = new HashMap();
        AbstractC0909b0 abstractC0909b02 = null;
        for (m mVar : list) {
            if (!mVar.m4934d()) {
                AbstractC0909b0 m4936e = mVar.m4936e();
                if (abstractC0909b02 == null) {
                    abstractC0909b02 = m4936e;
                } else if (m4936e != null && abstractC0909b02 != m4936e) {
                    throw new IllegalArgumentException("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + mVar.m4932b().m4878f() + " returned Transition " + mVar.m4938h() + " which uses a different Transition  type than other Fragments.");
                }
            }
        }
        if (abstractC0909b02 == null) {
            for (m mVar2 : list) {
                hashMap3.put(mVar2.m4932b(), Boolean.FALSE);
                mVar2.m4931a();
            }
            return hashMap3;
        }
        View view6 = new View(m4870m().getContext());
        Rect rect2 = new Rect();
        ArrayList<View> arrayList5 = new ArrayList<>();
        ArrayList<View> arrayList6 = new ArrayList<>();
        C2607a c2607a2 = new C2607a();
        Iterator<m> it = list.iterator();
        Object obj3 = null;
        View view7 = null;
        boolean z7 = false;
        while (true) {
            str = "FragmentManager";
            if (!it.hasNext()) {
                break;
            }
            m next = it.next();
            if (!next.m4939i() || operation5 == null || operation6 == null) {
                c2607a = c2607a2;
                arrayList3 = arrayList6;
                operation3 = operation5;
                arrayList4 = arrayList5;
                rect = rect2;
                abstractC0909b0 = abstractC0909b02;
                hashMap2 = hashMap3;
                View view8 = view6;
                operation4 = operation6;
                view3 = view8;
                view7 = view7;
            } else {
                Object mo4919u = abstractC0909b02.mo4919u(abstractC0909b02.mo4909f(next.m4937g()));
                ArrayList<String> m4587Q = operation2.m4878f().m4587Q();
                ArrayList<String> m4587Q2 = operation.m4878f().m4587Q();
                ArrayList<String> m4589R = operation.m4878f().m4589R();
                View view9 = view7;
                int i6 = 0;
                while (i6 < m4589R.size()) {
                    int indexOf = m4587Q.indexOf(m4589R.get(i6));
                    ArrayList<String> arrayList7 = m4589R;
                    if (indexOf != -1) {
                        m4587Q.set(indexOf, m4587Q2.get(i6));
                    }
                    i6++;
                    m4589R = arrayList7;
                }
                ArrayList<String> m4589R2 = operation2.m4878f().m4589R();
                Fragment m4878f = operation.m4878f();
                if (z6) {
                    m4878f.m4655u();
                    operation2.m4878f().m4664x();
                } else {
                    m4878f.m4664x();
                    operation2.m4878f().m4655u();
                }
                int i7 = 0;
                for (int size = m4587Q.size(); i7 < size; size = size) {
                    c2607a2.put(m4587Q.get(i7), m4589R2.get(i7));
                    i7++;
                }
                if (FragmentManager.m4705J0(2)) {
                    Log.v("FragmentManager", ">>> entering view names <<<");
                    for (Iterator<String> it2 = m4589R2.iterator(); it2.hasNext(); it2 = it2) {
                        Log.v("FragmentManager", "Name: " + it2.next());
                    }
                    Log.v("FragmentManager", ">>> exiting view names <<<");
                    for (Iterator<String> it3 = m4587Q.iterator(); it3.hasNext(); it3 = it3) {
                        Log.v("FragmentManager", "Name: " + it3.next());
                    }
                }
                C2607a<String, View> c2607a3 = new C2607a<>();
                m4928u(c2607a3, operation.m4878f().f3777M);
                c2607a3.m13819o(m4587Q);
                c2607a2.m13819o(c2607a3.keySet());
                C2607a<String, View> c2607a4 = new C2607a<>();
                m4928u(c2607a4, operation2.m4878f().f3777M);
                c2607a4.m13819o(m4589R2);
                c2607a4.m13819o(c2607a2.values());
                C0938z.m5105c(c2607a2, c2607a4);
                m4929v(c2607a3, c2607a2.keySet());
                m4929v(c2607a4, c2607a2.values());
                if (c2607a2.isEmpty()) {
                    arrayList5.clear();
                    arrayList6.clear();
                    c2607a = c2607a2;
                    arrayList3 = arrayList6;
                    operation3 = operation5;
                    arrayList4 = arrayList5;
                    rect = rect2;
                    view3 = view6;
                    abstractC0909b0 = abstractC0909b02;
                    view7 = view9;
                    obj3 = null;
                    operation4 = operation2;
                    hashMap2 = hashMap3;
                } else {
                    C0938z.m5103a(operation2.m4878f(), operation.m4878f(), z6, c2607a3, true);
                    HashMap hashMap4 = hashMap3;
                    View view10 = view6;
                    c2607a = c2607a2;
                    ArrayList<View> arrayList8 = arrayList6;
                    ViewTreeObserverOnPreDrawListenerC0773v0.m4076a(m4870m(), new g(operation2, operation, z5, c2607a4));
                    arrayList5.addAll(c2607a3.values());
                    if (m4587Q.isEmpty()) {
                        view7 = view9;
                    } else {
                        View view11 = (View) c2607a3.get(m4587Q.get(0));
                        abstractC0909b02.mo4915p(mo4919u, view11);
                        view7 = view11;
                    }
                    arrayList3 = arrayList8;
                    arrayList3.addAll(c2607a4.values());
                    if (m4589R2.isEmpty() || (view5 = (View) c2607a4.get(m4589R2.get(0))) == null) {
                        view4 = view10;
                    } else {
                        ViewTreeObserverOnPreDrawListenerC0773v0.m4076a(m4870m(), new h(abstractC0909b02, view5, rect2));
                        view4 = view10;
                        z7 = true;
                    }
                    abstractC0909b02.mo4917s(mo4919u, view4, arrayList5);
                    arrayList4 = arrayList5;
                    rect = rect2;
                    view3 = view4;
                    abstractC0909b0 = abstractC0909b02;
                    abstractC0909b02.mo4913n(mo4919u, null, null, null, null, mo4919u, arrayList3);
                    Boolean bool = Boolean.TRUE;
                    operation3 = operation;
                    hashMap2 = hashMap4;
                    hashMap2.put(operation3, bool);
                    operation4 = operation2;
                    hashMap2.put(operation4, bool);
                    obj3 = mo4919u;
                }
            }
            operation5 = operation3;
            arrayList5 = arrayList4;
            rect2 = rect;
            hashMap3 = hashMap2;
            c2607a2 = c2607a;
            z6 = z5;
            arrayList6 = arrayList3;
            abstractC0909b02 = abstractC0909b0;
            SpecialEffectsController.Operation operation7 = operation4;
            view6 = view3;
            operation6 = operation7;
        }
        View view12 = view7;
        C2607a c2607a5 = c2607a2;
        ArrayList<View> arrayList9 = arrayList6;
        SpecialEffectsController.Operation operation8 = operation5;
        ArrayList<View> arrayList10 = arrayList5;
        Rect rect3 = rect2;
        AbstractC0909b0 abstractC0909b03 = abstractC0909b02;
        HashMap hashMap5 = hashMap3;
        View view13 = view6;
        SpecialEffectsController.Operation operation9 = operation6;
        View view14 = view13;
        ArrayList arrayList11 = new ArrayList();
        Object obj4 = null;
        Object obj5 = null;
        for (m mVar3 : list) {
            if (mVar3.m4934d()) {
                hashMap5.put(mVar3.m4932b(), Boolean.FALSE);
                mVar3.m4931a();
            } else {
                Object mo4909f = abstractC0909b03.mo4909f(mVar3.m4938h());
                SpecialEffectsController.Operation m4932b = mVar3.m4932b();
                boolean z8 = obj3 != null && (m4932b == operation8 || m4932b == operation9);
                if (mo4909f == null) {
                    if (!z8) {
                        hashMap5.put(m4932b, Boolean.FALSE);
                        mVar3.m4931a();
                    }
                    arrayList2 = arrayList9;
                    str3 = str;
                    arrayList = arrayList10;
                    view = view14;
                    mo4911k = obj4;
                    hashMap = hashMap5;
                    view2 = view12;
                } else {
                    str3 = str;
                    ArrayList<View> arrayList12 = new ArrayList<>();
                    Object obj6 = obj4;
                    m4927t(arrayList12, m4932b.m4878f().f3777M);
                    if (z8) {
                        if (m4932b == operation8) {
                            arrayList12.removeAll(arrayList10);
                        } else {
                            arrayList12.removeAll(arrayList9);
                        }
                    }
                    if (arrayList12.isEmpty()) {
                        abstractC0909b03.mo4905a(mo4909f, view14);
                        arrayList2 = arrayList9;
                        arrayList = arrayList10;
                        view = view14;
                        obj2 = obj5;
                        hashMap = hashMap5;
                        obj = obj6;
                    } else {
                        abstractC0909b03.mo4906b(mo4909f, arrayList12);
                        view = view14;
                        obj = obj6;
                        arrayList = arrayList10;
                        obj2 = obj5;
                        arrayList2 = arrayList9;
                        hashMap = hashMap5;
                        abstractC0909b03.mo4913n(mo4909f, mo4909f, arrayList12, null, null, null, null);
                        if (m4932b.m4877e() == SpecialEffectsController.Operation.State.GONE) {
                            list2.remove(m4932b);
                            ArrayList<View> arrayList13 = new ArrayList<>(arrayList12);
                            arrayList13.remove(m4932b.m4878f().f3777M);
                            abstractC0909b03.mo4912m(mo4909f, m4932b.m4878f().f3777M, arrayList13);
                            ViewTreeObserverOnPreDrawListenerC0773v0.m4076a(m4870m(), new i(arrayList12));
                        }
                    }
                    if (m4932b.m4877e() == SpecialEffectsController.Operation.State.VISIBLE) {
                        arrayList11.addAll(arrayList12);
                        if (z7) {
                            abstractC0909b03.mo4914o(mo4909f, rect3);
                        }
                        view2 = view12;
                    } else {
                        view2 = view12;
                        abstractC0909b03.mo4915p(mo4909f, view2);
                    }
                    hashMap.put(m4932b, Boolean.TRUE);
                    if (mVar3.m4940j()) {
                        obj5 = abstractC0909b03.mo4911k(obj2, mo4909f, null);
                        mo4911k = obj;
                    } else {
                        mo4911k = abstractC0909b03.mo4911k(obj, mo4909f, null);
                        obj5 = obj2;
                    }
                }
                operation9 = operation2;
                hashMap5 = hashMap;
                obj4 = mo4911k;
                view12 = view2;
                str = str3;
                view14 = view;
                arrayList10 = arrayList;
                arrayList9 = arrayList2;
            }
        }
        ArrayList<View> arrayList14 = arrayList9;
        String str4 = str;
        ArrayList<View> arrayList15 = arrayList10;
        HashMap hashMap6 = hashMap5;
        Object mo4910j = abstractC0909b03.mo4910j(obj5, obj4, obj3);
        if (mo4910j == null) {
            return hashMap6;
        }
        for (m mVar4 : list) {
            if (!mVar4.m4934d()) {
                Object m4938h = mVar4.m4938h();
                SpecialEffectsController.Operation m4932b2 = mVar4.m4932b();
                HashMap hashMap7 = hashMap6;
                boolean z9 = obj3 != null && (m4932b2 == operation8 || m4932b2 == operation2);
                if (m4938h == null && !z9) {
                    str2 = str4;
                } else if (C0664b1.m3595Y(m4870m())) {
                    str2 = str4;
                    abstractC0909b03.mo4916q(mVar4.m4932b().m4878f(), mo4910j, mVar4.m4933c(), new j(mVar4, m4932b2));
                } else {
                    if (FragmentManager.m4705J0(2)) {
                        str2 = str4;
                        Log.v(str2, "SpecialEffectsController: Container " + m4870m() + " has not been laid out. Completing operation " + m4932b2);
                    } else {
                        str2 = str4;
                    }
                    mVar4.m4931a();
                }
                hashMap6 = hashMap7;
                str4 = str2;
            }
        }
        HashMap hashMap8 = hashMap6;
        String str5 = str4;
        if (!C0664b1.m3595Y(m4870m())) {
            return hashMap8;
        }
        C0938z.m5106d(arrayList11, 4);
        ArrayList<String> m4945l = abstractC0909b03.m4945l(arrayList14);
        if (FragmentManager.m4705J0(2)) {
            Log.v(str5, ">>>>> Beginning transition <<<<<");
            Log.v(str5, ">>>>> SharedElementFirstOutViews <<<<<");
            Iterator<View> it4 = arrayList15.iterator();
            while (it4.hasNext()) {
                View next2 = it4.next();
                Log.v(str5, "View: " + next2 + " Name: " + C0664b1.m3575N(next2));
            }
            Log.v(str5, ">>>>> SharedElementLastInViews <<<<<");
            Iterator<View> it5 = arrayList14.iterator();
            while (it5.hasNext()) {
                View next3 = it5.next();
                Log.v(str5, "View: " + next3 + " Name: " + C0664b1.m3575N(next3));
            }
        }
        abstractC0909b03.mo4907c(m4870m(), mo4910j);
        abstractC0909b03.m4946r(m4870m(), arrayList15, arrayList14, m4945l, c2607a5);
        C0938z.m5106d(arrayList11, 0);
        abstractC0909b03.mo4918t(obj3, arrayList15, arrayList14);
        return hashMap8;
    }

    /* renamed from: y */
    private void m4925y(List<SpecialEffectsController.Operation> list) {
        Fragment m4878f = list.get(list.size() - 1).m4878f();
        for (SpecialEffectsController.Operation operation : list) {
            operation.m4878f().f3780P.f3828c = m4878f.f3780P.f3828c;
            operation.m4878f().f3780P.f3829d = m4878f.f3780P.f3829d;
            operation.m4878f().f3780P.f3830e = m4878f.f3780P.f3830e;
            operation.m4878f().f3780P.f3831f = m4878f.f3780P.f3831f;
        }
    }

    @Override // androidx.fragment.app.SpecialEffectsController
    /* renamed from: f */
    void mo4865f(List<SpecialEffectsController.Operation> list, boolean z5) {
        SpecialEffectsController.Operation operation = null;
        SpecialEffectsController.Operation operation2 = null;
        for (SpecialEffectsController.Operation operation3 : list) {
            SpecialEffectsController.Operation.State from = SpecialEffectsController.Operation.State.from(operation3.m4878f().f3777M);
            int i6 = a.f4001a[operation3.m4877e().ordinal()];
            if (i6 == 1 || i6 == 2 || i6 == 3) {
                if (from == SpecialEffectsController.Operation.State.VISIBLE && operation == null) {
                    operation = operation3;
                }
            } else if (i6 == 4 && from != SpecialEffectsController.Operation.State.VISIBLE) {
                operation2 = operation3;
            }
        }
        if (FragmentManager.m4705J0(2)) {
            Log.v("FragmentManager", "Executing operations from " + operation + " to " + operation2);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList(list);
        m4925y(list);
        for (SpecialEffectsController.Operation operation4 : list) {
            C0586e c0586e = new C0586e();
            operation4.m4882j(c0586e);
            arrayList.add(new k(operation4, c0586e, z5));
            C0586e c0586e2 = new C0586e();
            operation4.m4882j(c0586e2);
            boolean z6 = false;
            if (z5) {
                if (operation4 != operation) {
                    arrayList2.add(new m(operation4, c0586e2, z5, z6));
                    operation4.m4873a(new b(arrayList3, operation4));
                }
                z6 = true;
                arrayList2.add(new m(operation4, c0586e2, z5, z6));
                operation4.m4873a(new b(arrayList3, operation4));
            } else {
                if (operation4 != operation2) {
                    arrayList2.add(new m(operation4, c0586e2, z5, z6));
                    operation4.m4873a(new b(arrayList3, operation4));
                }
                z6 = true;
                arrayList2.add(new m(operation4, c0586e2, z5, z6));
                operation4.m4873a(new b(arrayList3, operation4));
            }
        }
        Map<SpecialEffectsController.Operation, Boolean> m4924x = m4924x(arrayList2, arrayList3, z5, operation, operation2);
        m4923w(arrayList, arrayList3, m4924x.containsValue(Boolean.TRUE), m4924x);
        Iterator<SpecialEffectsController.Operation> it = arrayList3.iterator();
        while (it.hasNext()) {
            m4926s(it.next());
        }
        arrayList3.clear();
        if (FragmentManager.m4705J0(2)) {
            Log.v("FragmentManager", "Completed executing operations from " + operation + " to " + operation2);
        }
    }

    /* renamed from: s */
    void m4926s(SpecialEffectsController.Operation operation) {
        operation.m4877e().applyState(operation.m4878f().f3777M);
    }

    /* renamed from: t */
    void m4927t(ArrayList<View> arrayList, View view) {
        if (!(view instanceof ViewGroup)) {
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(view);
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        if (C0795z2.m4118b(viewGroup)) {
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(viewGroup);
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = viewGroup.getChildAt(i6);
            if (childAt.getVisibility() == 0) {
                m4927t(arrayList, childAt);
            }
        }
    }

    /* renamed from: u */
    void m4928u(Map<String, View> map, View view) {
        String m3575N = C0664b1.m3575N(view);
        if (m3575N != null) {
            map.put(m3575N, view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = viewGroup.getChildAt(i6);
                if (childAt.getVisibility() == 0) {
                    m4928u(map, childAt);
                }
            }
        }
    }

    /* renamed from: v */
    void m4929v(C2607a<String, View> c2607a, Collection<String> collection) {
        Iterator<Map.Entry<String, View>> it = c2607a.entrySet().iterator();
        while (it.hasNext()) {
            if (!collection.contains(C0664b1.m3575N(it.next().getValue()))) {
                it.remove();
            }
        }
    }
}
