package androidx.fragment.app;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.os.C0586e;
import androidx.core.view.C0664b1;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import p030e0.C2403b;

/* loaded from: classes.dex */
abstract class SpecialEffectsController {

    /* renamed from: a */
    private final ViewGroup f3959a;

    /* renamed from: b */
    final ArrayList<Operation> f3960b = new ArrayList<>();

    /* renamed from: c */
    final ArrayList<Operation> f3961c = new ArrayList<>();

    /* renamed from: d */
    boolean f3962d = false;

    /* renamed from: e */
    boolean f3963e = false;

    static class Operation {

        /* renamed from: a */
        private State f3964a;

        /* renamed from: b */
        private LifecycleImpact f3965b;

        /* renamed from: c */
        private final Fragment f3966c;

        /* renamed from: d */
        private final List<Runnable> f3967d = new ArrayList();

        /* renamed from: e */
        private final HashSet<C0586e> f3968e = new HashSet<>();

        /* renamed from: f */
        private boolean f3969f = false;

        /* renamed from: g */
        private boolean f3970g = false;

        enum LifecycleImpact {
            NONE,
            ADDING,
            REMOVING
        }

        enum State {
            REMOVED,
            VISIBLE,
            GONE,
            INVISIBLE;

            static State from(int i6) {
                if (i6 == 0) {
                    return VISIBLE;
                }
                if (i6 == 4) {
                    return INVISIBLE;
                }
                if (i6 == 8) {
                    return GONE;
                }
                throw new IllegalArgumentException("Unknown visibility " + i6);
            }

            static State from(View view) {
                return (view.getAlpha() == 0.0f && view.getVisibility() == 0) ? INVISIBLE : from(view.getVisibility());
            }

            void applyState(View view) {
                int i6;
                int i7 = C0904c.f3978a[ordinal()];
                if (i7 == 1) {
                    ViewGroup viewGroup = (ViewGroup) view.getParent();
                    if (viewGroup != null) {
                        if (FragmentManager.m4705J0(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Removing view " + view + " from container " + viewGroup);
                        }
                        viewGroup.removeView(view);
                        return;
                    }
                    return;
                }
                if (i7 == 2) {
                    if (FragmentManager.m4705J0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to VISIBLE");
                    }
                    i6 = 0;
                } else {
                    if (i7 != 3) {
                        if (i7 != 4) {
                            return;
                        }
                        if (FragmentManager.m4705J0(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to INVISIBLE");
                        }
                        view.setVisibility(4);
                        return;
                    }
                    if (FragmentManager.m4705J0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to GONE");
                    }
                    i6 = 8;
                }
                view.setVisibility(i6);
            }
        }

        /* renamed from: androidx.fragment.app.SpecialEffectsController$Operation$a */
        class C0901a implements C0586e.b {
            C0901a() {
            }

            @Override // androidx.core.os.C0586e.b
            public void onCancel() {
                Operation.this.m4874b();
            }
        }

        Operation(State state, LifecycleImpact lifecycleImpact, Fragment fragment, C0586e c0586e) {
            this.f3964a = state;
            this.f3965b = lifecycleImpact;
            this.f3966c = fragment;
            c0586e.m3241b(new C0901a());
        }

        /* renamed from: a */
        final void m4873a(Runnable runnable) {
            this.f3967d.add(runnable);
        }

        /* renamed from: b */
        final void m4874b() {
            if (m4880h()) {
                return;
            }
            this.f3969f = true;
            if (this.f3968e.isEmpty()) {
                mo4875c();
                return;
            }
            Iterator it = new ArrayList(this.f3968e).iterator();
            while (it.hasNext()) {
                ((C0586e) it.next()).m3240a();
            }
        }

        /* renamed from: c */
        public void mo4875c() {
            if (this.f3970g) {
                return;
            }
            if (FragmentManager.m4705J0(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: " + this + " has called complete.");
            }
            this.f3970g = true;
            Iterator<Runnable> it = this.f3967d.iterator();
            while (it.hasNext()) {
                it.next().run();
            }
        }

        /* renamed from: d */
        public final void m4876d(C0586e c0586e) {
            if (this.f3968e.remove(c0586e) && this.f3968e.isEmpty()) {
                mo4875c();
            }
        }

        /* renamed from: e */
        public State m4877e() {
            return this.f3964a;
        }

        /* renamed from: f */
        public final Fragment m4878f() {
            return this.f3966c;
        }

        /* renamed from: g */
        LifecycleImpact m4879g() {
            return this.f3965b;
        }

        /* renamed from: h */
        final boolean m4880h() {
            return this.f3969f;
        }

        /* renamed from: i */
        final boolean m4881i() {
            return this.f3970g;
        }

        /* renamed from: j */
        public final void m4882j(C0586e c0586e) {
            mo4884l();
            this.f3968e.add(c0586e);
        }

        /* renamed from: k */
        final void m4883k(State state, LifecycleImpact lifecycleImpact) {
            LifecycleImpact lifecycleImpact2;
            int i6 = C0904c.f3979b[lifecycleImpact.ordinal()];
            if (i6 != 1) {
                if (i6 != 2) {
                    if (i6 == 3 && this.f3964a != State.REMOVED) {
                        if (FragmentManager.m4705J0(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: For fragment " + this.f3966c + " mFinalState = " + this.f3964a + " -> " + state + ". ");
                        }
                        this.f3964a = state;
                        return;
                    }
                    return;
                }
                if (FragmentManager.m4705J0(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + this.f3966c + " mFinalState = " + this.f3964a + " -> REMOVED. mLifecycleImpact  = " + this.f3965b + " to REMOVING.");
                }
                this.f3964a = State.REMOVED;
                lifecycleImpact2 = LifecycleImpact.REMOVING;
            } else {
                if (this.f3964a != State.REMOVED) {
                    return;
                }
                if (FragmentManager.m4705J0(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + this.f3966c + " mFinalState = REMOVED -> VISIBLE. mLifecycleImpact = " + this.f3965b + " to ADDING.");
                }
                this.f3964a = State.VISIBLE;
                lifecycleImpact2 = LifecycleImpact.ADDING;
            }
            this.f3965b = lifecycleImpact2;
        }

        /* renamed from: l */
        void mo4884l() {
        }

        public String toString() {
            return "Operation {" + Integer.toHexString(System.identityHashCode(this)) + "} {mFinalState = " + this.f3964a + "} {mLifecycleImpact = " + this.f3965b + "} {mFragment = " + this.f3966c + "}";
        }
    }

    /* renamed from: androidx.fragment.app.SpecialEffectsController$a */
    class RunnableC0902a implements Runnable {

        /* renamed from: c */
        final /* synthetic */ C0905d f3974c;

        RunnableC0902a(C0905d c0905d) {
            this.f3974c = c0905d;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (SpecialEffectsController.this.f3960b.contains(this.f3974c)) {
                this.f3974c.m4877e().applyState(this.f3974c.m4878f().f3777M);
            }
        }
    }

    /* renamed from: androidx.fragment.app.SpecialEffectsController$b */
    class RunnableC0903b implements Runnable {

        /* renamed from: c */
        final /* synthetic */ C0905d f3976c;

        RunnableC0903b(C0905d c0905d) {
            this.f3976c = c0905d;
        }

        @Override // java.lang.Runnable
        public void run() {
            SpecialEffectsController.this.f3960b.remove(this.f3976c);
            SpecialEffectsController.this.f3961c.remove(this.f3976c);
        }
    }

    /* renamed from: androidx.fragment.app.SpecialEffectsController$c */
    static /* synthetic */ class C0904c {

        /* renamed from: a */
        static final /* synthetic */ int[] f3978a;

        /* renamed from: b */
        static final /* synthetic */ int[] f3979b;

        static {
            int[] iArr = new int[Operation.LifecycleImpact.values().length];
            f3979b = iArr;
            try {
                iArr[Operation.LifecycleImpact.ADDING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3979b[Operation.LifecycleImpact.REMOVING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3979b[Operation.LifecycleImpact.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[Operation.State.values().length];
            f3978a = iArr2;
            try {
                iArr2[Operation.State.REMOVED.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f3978a[Operation.State.VISIBLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f3978a[Operation.State.GONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f3978a[Operation.State.INVISIBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* renamed from: androidx.fragment.app.SpecialEffectsController$d */
    private static class C0905d extends Operation {

        /* renamed from: h */
        private final C0935w f3980h;

        C0905d(Operation.State state, Operation.LifecycleImpact lifecycleImpact, C0935w c0935w, C0586e c0586e) {
            super(state, lifecycleImpact, c0935w.m5053k(), c0586e);
            this.f3980h = c0935w;
        }

        @Override // androidx.fragment.app.SpecialEffectsController.Operation
        /* renamed from: c */
        public void mo4875c() {
            super.mo4875c();
            this.f3980h.m5054m();
        }

        @Override // androidx.fragment.app.SpecialEffectsController.Operation
        /* renamed from: l */
        void mo4884l() {
            if (m4879g() != Operation.LifecycleImpact.ADDING) {
                if (m4879g() == Operation.LifecycleImpact.REMOVING) {
                    Fragment m5053k = this.f3980h.m5053k();
                    View m4650r1 = m5053k.m4650r1();
                    if (FragmentManager.m4705J0(2)) {
                        Log.v("FragmentManager", "Clearing focus " + m4650r1.findFocus() + " on view " + m4650r1 + " for Fragment " + m5053k);
                    }
                    m4650r1.clearFocus();
                    return;
                }
                return;
            }
            Fragment m5053k2 = this.f3980h.m5053k();
            View findFocus = m5053k2.f3777M.findFocus();
            if (findFocus != null) {
                m5053k2.m4666x1(findFocus);
                if (FragmentManager.m4705J0(2)) {
                    Log.v("FragmentManager", "requestFocus: Saved focused view " + findFocus + " for Fragment " + m5053k2);
                }
            }
            View m4650r12 = m4878f().m4650r1();
            if (m4650r12.getParent() == null) {
                this.f3980h.m5044b();
                m4650r12.setAlpha(0.0f);
            }
            if (m4650r12.getAlpha() == 0.0f && m4650r12.getVisibility() == 0) {
                m4650r12.setVisibility(4);
            }
            m4650r12.setAlpha(m5053k2.m4575K());
        }
    }

    SpecialEffectsController(ViewGroup viewGroup) {
        this.f3959a = viewGroup;
    }

    /* renamed from: a */
    private void m4855a(Operation.State state, Operation.LifecycleImpact lifecycleImpact, C0935w c0935w) {
        synchronized (this.f3960b) {
            C0586e c0586e = new C0586e();
            Operation m4856h = m4856h(c0935w.m5053k());
            if (m4856h != null) {
                m4856h.m4883k(state, lifecycleImpact);
                return;
            }
            C0905d c0905d = new C0905d(state, lifecycleImpact, c0935w, c0586e);
            this.f3960b.add(c0905d);
            c0905d.m4873a(new RunnableC0902a(c0905d));
            c0905d.m4873a(new RunnableC0903b(c0905d));
        }
    }

    /* renamed from: h */
    private Operation m4856h(Fragment fragment) {
        Iterator<Operation> it = this.f3960b.iterator();
        while (it.hasNext()) {
            Operation next = it.next();
            if (next.m4878f().equals(fragment) && !next.m4880h()) {
                return next;
            }
        }
        return null;
    }

    /* renamed from: i */
    private Operation m4857i(Fragment fragment) {
        Iterator<Operation> it = this.f3961c.iterator();
        while (it.hasNext()) {
            Operation next = it.next();
            if (next.m4878f().equals(fragment) && !next.m4880h()) {
                return next;
            }
        }
        return null;
    }

    /* renamed from: n */
    static SpecialEffectsController m4858n(ViewGroup viewGroup, FragmentManager fragmentManager) {
        return m4859o(viewGroup, fragmentManager.m4751B0());
    }

    /* renamed from: o */
    static SpecialEffectsController m4859o(ViewGroup viewGroup, InterfaceC0915e0 interfaceC0915e0) {
        int i6 = C2403b.special_effects_controller_view_tag;
        Object tag = viewGroup.getTag(i6);
        if (tag instanceof SpecialEffectsController) {
            return (SpecialEffectsController) tag;
        }
        SpecialEffectsController mo4837a = interfaceC0915e0.mo4837a(viewGroup);
        viewGroup.setTag(i6, mo4837a);
        return mo4837a;
    }

    /* renamed from: q */
    private void m4860q() {
        Iterator<Operation> it = this.f3960b.iterator();
        while (it.hasNext()) {
            Operation next = it.next();
            if (next.m4879g() == Operation.LifecycleImpact.ADDING) {
                next.m4883k(Operation.State.from(next.m4878f().m4650r1().getVisibility()), Operation.LifecycleImpact.NONE);
            }
        }
    }

    /* renamed from: b */
    void m4861b(Operation.State state, C0935w c0935w) {
        if (FragmentManager.m4705J0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing add operation for fragment " + c0935w.m5053k());
        }
        m4855a(state, Operation.LifecycleImpact.ADDING, c0935w);
    }

    /* renamed from: c */
    void m4862c(C0935w c0935w) {
        if (FragmentManager.m4705J0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing hide operation for fragment " + c0935w.m5053k());
        }
        m4855a(Operation.State.GONE, Operation.LifecycleImpact.NONE, c0935w);
    }

    /* renamed from: d */
    void m4863d(C0935w c0935w) {
        if (FragmentManager.m4705J0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing remove operation for fragment " + c0935w.m5053k());
        }
        m4855a(Operation.State.REMOVED, Operation.LifecycleImpact.REMOVING, c0935w);
    }

    /* renamed from: e */
    void m4864e(C0935w c0935w) {
        if (FragmentManager.m4705J0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing show operation for fragment " + c0935w.m5053k());
        }
        m4855a(Operation.State.VISIBLE, Operation.LifecycleImpact.NONE, c0935w);
    }

    /* renamed from: f */
    abstract void mo4865f(List<Operation> list, boolean z5);

    /* renamed from: g */
    void m4866g() {
        if (this.f3963e) {
            return;
        }
        if (!C0664b1.m3594X(this.f3959a)) {
            m4867j();
            this.f3962d = false;
            return;
        }
        synchronized (this.f3960b) {
            if (!this.f3960b.isEmpty()) {
                ArrayList arrayList = new ArrayList(this.f3961c);
                this.f3961c.clear();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Operation operation = (Operation) it.next();
                    if (FragmentManager.m4705J0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Cancelling operation " + operation);
                    }
                    operation.m4874b();
                    if (!operation.m4881i()) {
                        this.f3961c.add(operation);
                    }
                }
                m4860q();
                ArrayList arrayList2 = new ArrayList(this.f3960b);
                this.f3960b.clear();
                this.f3961c.addAll(arrayList2);
                if (FragmentManager.m4705J0(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Executing pending operations");
                }
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    ((Operation) it2.next()).mo4884l();
                }
                mo4865f(arrayList2, this.f3962d);
                this.f3962d = false;
                if (FragmentManager.m4705J0(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Finished executing pending operations");
                }
            }
        }
    }

    /* renamed from: j */
    void m4867j() {
        String str;
        String str2;
        if (FragmentManager.m4705J0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Forcing all operations to complete");
        }
        boolean m3594X = C0664b1.m3594X(this.f3959a);
        synchronized (this.f3960b) {
            m4860q();
            Iterator<Operation> it = this.f3960b.iterator();
            while (it.hasNext()) {
                it.next().mo4884l();
            }
            Iterator it2 = new ArrayList(this.f3961c).iterator();
            while (it2.hasNext()) {
                Operation operation = (Operation) it2.next();
                if (FragmentManager.m4705J0(2)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("SpecialEffectsController: ");
                    if (m3594X) {
                        str2 = "";
                    } else {
                        str2 = "Container " + this.f3959a + " is not attached to window. ";
                    }
                    sb.append(str2);
                    sb.append("Cancelling running operation ");
                    sb.append(operation);
                    Log.v("FragmentManager", sb.toString());
                }
                operation.m4874b();
            }
            Iterator it3 = new ArrayList(this.f3960b).iterator();
            while (it3.hasNext()) {
                Operation operation2 = (Operation) it3.next();
                if (FragmentManager.m4705J0(2)) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("SpecialEffectsController: ");
                    if (m3594X) {
                        str = "";
                    } else {
                        str = "Container " + this.f3959a + " is not attached to window. ";
                    }
                    sb2.append(str);
                    sb2.append("Cancelling pending operation ");
                    sb2.append(operation2);
                    Log.v("FragmentManager", sb2.toString());
                }
                operation2.m4874b();
            }
        }
    }

    /* renamed from: k */
    void m4868k() {
        if (this.f3963e) {
            if (FragmentManager.m4705J0(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: Forcing postponed operations");
            }
            this.f3963e = false;
            m4866g();
        }
    }

    /* renamed from: l */
    Operation.LifecycleImpact m4869l(C0935w c0935w) {
        Operation m4856h = m4856h(c0935w.m5053k());
        Operation.LifecycleImpact m4879g = m4856h != null ? m4856h.m4879g() : null;
        Operation m4857i = m4857i(c0935w.m5053k());
        return (m4857i == null || !(m4879g == null || m4879g == Operation.LifecycleImpact.NONE)) ? m4879g : m4857i.m4879g();
    }

    /* renamed from: m */
    public ViewGroup m4870m() {
        return this.f3959a;
    }

    /* renamed from: p */
    void m4871p() {
        synchronized (this.f3960b) {
            m4860q();
            this.f3963e = false;
            int size = this.f3960b.size() - 1;
            while (true) {
                if (size < 0) {
                    break;
                }
                Operation operation = this.f3960b.get(size);
                Operation.State from = Operation.State.from(operation.m4878f().f3777M);
                Operation.State m4877e = operation.m4877e();
                Operation.State state = Operation.State.VISIBLE;
                if (m4877e == state && from != state) {
                    this.f3963e = operation.m4878f().m4619g0();
                    break;
                }
                size--;
            }
        }
    }

    /* renamed from: r */
    void m4872r(boolean z5) {
        this.f3962d = z5;
    }
}
