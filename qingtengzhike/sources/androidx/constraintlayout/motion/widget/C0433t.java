package androidx.constraintlayout.motion.widget;

import android.graphics.Rect;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import androidx.constraintlayout.motion.widget.C0432s;
import androidx.constraintlayout.widget.C0448b;
import androidx.constraintlayout.widget.C0452f;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* renamed from: androidx.constraintlayout.motion.widget.t */
/* loaded from: classes.dex */
public class C0433t {

    /* renamed from: a */
    private final MotionLayout f2529a;

    /* renamed from: c */
    private HashSet<View> f2531c;

    /* renamed from: e */
    ArrayList<C0432s.b> f2533e;

    /* renamed from: b */
    private ArrayList<C0432s> f2530b = new ArrayList<>();

    /* renamed from: d */
    private String f2532d = "ViewTransitionController";

    /* renamed from: f */
    ArrayList<C0432s.b> f2534f = new ArrayList<>();

    /* renamed from: androidx.constraintlayout.motion.widget.t$a */
    class a implements C0452f.a {

        /* renamed from: c */
        final /* synthetic */ C0432s f2535c;

        /* renamed from: f */
        final /* synthetic */ int f2536f;

        /* renamed from: g */
        final /* synthetic */ boolean f2537g;

        /* renamed from: h */
        final /* synthetic */ int f2538h;

        a(C0432s c0432s, int i6, boolean z5, int i7) {
            this.f2535c = c0432s;
            this.f2536f = i6;
            this.f2537g = z5;
            this.f2538h = i7;
        }
    }

    public C0433t(MotionLayout motionLayout) {
        this.f2529a = motionLayout;
    }

    /* renamed from: f */
    private void m2503f(C0432s c0432s, boolean z5) {
        ConstraintLayout.getSharedValues().m2671a(c0432s.m2494h(), new a(c0432s, c0432s.m2494h(), z5, c0432s.m2493g()));
    }

    /* renamed from: j */
    private void m2504j(C0432s c0432s, View... viewArr) {
        int currentState = this.f2529a.getCurrentState();
        if (c0432s.f2495e == 2) {
            c0432s.m2489c(this, this.f2529a, currentState, null, viewArr);
            return;
        }
        if (currentState != -1) {
            C0448b m2094l0 = this.f2529a.m2094l0(currentState);
            if (m2094l0 == null) {
                return;
            }
            c0432s.m2489c(this, this.f2529a, currentState, m2094l0, viewArr);
            return;
        }
        Log.w(this.f2532d, "No support for ViewTransition within transition yet. Currently: " + this.f2529a.toString());
    }

    /* renamed from: a */
    public void m2505a(C0432s c0432s) {
        boolean z5;
        this.f2530b.add(c0432s);
        this.f2531c = null;
        if (c0432s.m2495i() == 4) {
            z5 = true;
        } else if (c0432s.m2495i() != 5) {
            return;
        } else {
            z5 = false;
        }
        m2503f(c0432s, z5);
    }

    /* renamed from: b */
    void m2506b(C0432s.b bVar) {
        if (this.f2533e == null) {
            this.f2533e = new ArrayList<>();
        }
        this.f2533e.add(bVar);
    }

    /* renamed from: c */
    void m2507c() {
        ArrayList<C0432s.b> arrayList = this.f2533e;
        if (arrayList == null) {
            return;
        }
        Iterator<C0432s.b> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().m2498a();
        }
        this.f2533e.removeAll(this.f2534f);
        this.f2534f.clear();
        if (this.f2533e.isEmpty()) {
            this.f2533e = null;
        }
    }

    /* renamed from: d */
    boolean m2508d(int i6, C0426m c0426m) {
        Iterator<C0432s> it = this.f2530b.iterator();
        while (it.hasNext()) {
            C0432s next = it.next();
            if (next.m2491e() == i6) {
                next.f2496f.m2239a(c0426m);
                return true;
            }
        }
        return false;
    }

    /* renamed from: e */
    void m2509e() {
        this.f2529a.invalidate();
    }

    /* renamed from: g */
    void m2510g(C0432s.b bVar) {
        this.f2534f.add(bVar);
    }

    /* renamed from: h */
    void m2511h(MotionEvent motionEvent) {
        C0432s c0432s;
        int currentState = this.f2529a.getCurrentState();
        if (currentState == -1) {
            return;
        }
        if (this.f2531c == null) {
            this.f2531c = new HashSet<>();
            Iterator<C0432s> it = this.f2530b.iterator();
            while (it.hasNext()) {
                C0432s next = it.next();
                int childCount = this.f2529a.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    View childAt = this.f2529a.getChildAt(i6);
                    if (next.m2496k(childAt)) {
                        childAt.getId();
                        this.f2531c.add(childAt);
                    }
                }
            }
        }
        float x5 = motionEvent.getX();
        float y5 = motionEvent.getY();
        Rect rect = new Rect();
        int action = motionEvent.getAction();
        ArrayList<C0432s.b> arrayList = this.f2533e;
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator<C0432s.b> it2 = this.f2533e.iterator();
            while (it2.hasNext()) {
                it2.next().m2501d(action, x5, y5);
            }
        }
        if (action == 0 || action == 1) {
            C0448b m2094l0 = this.f2529a.m2094l0(currentState);
            Iterator<C0432s> it3 = this.f2530b.iterator();
            while (it3.hasNext()) {
                C0432s next2 = it3.next();
                if (next2.m2497m(action)) {
                    Iterator<View> it4 = this.f2531c.iterator();
                    while (it4.hasNext()) {
                        View next3 = it4.next();
                        if (next2.m2496k(next3)) {
                            next3.getHitRect(rect);
                            if (rect.contains((int) x5, (int) y5)) {
                                c0432s = next2;
                                next2.m2489c(this, this.f2529a, currentState, m2094l0, next3);
                            } else {
                                c0432s = next2;
                            }
                            next2 = c0432s;
                        }
                    }
                }
            }
        }
    }

    /* renamed from: i */
    void m2512i(int i6, View... viewArr) {
        ArrayList arrayList = new ArrayList();
        Iterator<C0432s> it = this.f2530b.iterator();
        C0432s c0432s = null;
        while (it.hasNext()) {
            C0432s next = it.next();
            if (next.m2491e() == i6) {
                for (View view : viewArr) {
                    if (next.m2490d(view)) {
                        arrayList.add(view);
                    }
                }
                if (!arrayList.isEmpty()) {
                    m2504j(next, (View[]) arrayList.toArray(new View[0]));
                    arrayList.clear();
                }
                c0432s = next;
            }
        }
        if (c0432s == null) {
            Log.e(this.f2532d, " Could not find ViewTransition");
        }
    }
}
