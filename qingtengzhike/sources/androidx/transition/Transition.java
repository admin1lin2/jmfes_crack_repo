package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Path;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.InflateException;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.ListView;
import androidx.core.content.res.C0523n;
import androidx.core.view.C0664b1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;
import p071k.C2607a;
import p071k.C2610d;
import p132t0.AbstractC3341g;

/* loaded from: classes.dex */
public abstract class Transition implements Cloneable {

    /* renamed from: K */
    private static final int[] f5446K = {2, 1, 3, 4};

    /* renamed from: L */
    private static final PathMotion f5447L = new C1189a();

    /* renamed from: M */
    private static ThreadLocal<C2607a<Animator, C1192d>> f5448M = new ThreadLocal<>();

    /* renamed from: G */
    AbstractC3341g f5455G;

    /* renamed from: H */
    private AbstractC1193e f5456H;

    /* renamed from: I */
    private C2607a<String, String> f5457I;

    /* renamed from: x */
    private ArrayList<C1229t> f5478x;

    /* renamed from: y */
    private ArrayList<C1229t> f5479y;

    /* renamed from: c */
    private String f5459c = getClass().getName();

    /* renamed from: f */
    private long f5460f = -1;

    /* renamed from: g */
    long f5461g = -1;

    /* renamed from: h */
    private TimeInterpolator f5462h = null;

    /* renamed from: i */
    ArrayList<Integer> f5463i = new ArrayList<>();

    /* renamed from: j */
    ArrayList<View> f5464j = new ArrayList<>();

    /* renamed from: k */
    private ArrayList<String> f5465k = null;

    /* renamed from: l */
    private ArrayList<Class<?>> f5466l = null;

    /* renamed from: m */
    private ArrayList<Integer> f5467m = null;

    /* renamed from: n */
    private ArrayList<View> f5468n = null;

    /* renamed from: o */
    private ArrayList<Class<?>> f5469o = null;

    /* renamed from: p */
    private ArrayList<String> f5470p = null;

    /* renamed from: q */
    private ArrayList<Integer> f5471q = null;

    /* renamed from: r */
    private ArrayList<View> f5472r = null;

    /* renamed from: s */
    private ArrayList<Class<?>> f5473s = null;

    /* renamed from: t */
    private C1230u f5474t = new C1230u();

    /* renamed from: u */
    private C1230u f5475u = new C1230u();

    /* renamed from: v */
    TransitionSet f5476v = null;

    /* renamed from: w */
    private int[] f5477w = f5446K;

    /* renamed from: z */
    boolean f5480z = false;

    /* renamed from: A */
    ArrayList<Animator> f5449A = new ArrayList<>();

    /* renamed from: B */
    private int f5450B = 0;

    /* renamed from: C */
    private boolean f5451C = false;

    /* renamed from: D */
    private boolean f5452D = false;

    /* renamed from: E */
    private ArrayList<InterfaceC1194f> f5453E = null;

    /* renamed from: F */
    private ArrayList<Animator> f5454F = new ArrayList<>();

    /* renamed from: J */
    private PathMotion f5458J = f5447L;

    /* renamed from: androidx.transition.Transition$a */
    class C1189a extends PathMotion {
        C1189a() {
        }

        @Override // androidx.transition.PathMotion
        /* renamed from: a */
        public Path mo6796a(float f6, float f7, float f8, float f9) {
            Path path = new Path();
            path.moveTo(f6, f7);
            path.lineTo(f8, f9);
            return path;
        }
    }

    /* renamed from: androidx.transition.Transition$b */
    class C1190b extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ C2607a f5481a;

        C1190b(C2607a c2607a) {
            this.f5481a = c2607a;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f5481a.remove(animator);
            Transition.this.f5449A.remove(animator);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            Transition.this.f5449A.add(animator);
        }
    }

    /* renamed from: androidx.transition.Transition$c */
    class C1191c extends AnimatorListenerAdapter {
        C1191c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            Transition.this.m6915r();
            animator.removeListener(this);
        }
    }

    /* renamed from: androidx.transition.Transition$d */
    private static class C1192d {

        /* renamed from: a */
        View f5484a;

        /* renamed from: b */
        String f5485b;

        /* renamed from: c */
        C1229t f5486c;

        /* renamed from: d */
        InterfaceC1219j0 f5487d;

        /* renamed from: e */
        Transition f5488e;

        C1192d(View view, String str, Transition transition, InterfaceC1219j0 interfaceC1219j0, C1229t c1229t) {
            this.f5484a = view;
            this.f5485b = str;
            this.f5486c = c1229t;
            this.f5487d = interfaceC1219j0;
            this.f5488e = transition;
        }
    }

    /* renamed from: androidx.transition.Transition$e */
    public static abstract class AbstractC1193e {
        /* renamed from: a */
        public abstract Rect mo6924a(Transition transition);
    }

    /* renamed from: androidx.transition.Transition$f */
    public interface InterfaceC1194f {
        /* renamed from: a */
        void mo6925a(Transition transition);

        /* renamed from: b */
        void mo6820b(Transition transition);

        /* renamed from: c */
        void mo6821c(Transition transition);

        /* renamed from: d */
        void mo6822d(Transition transition);

        /* renamed from: e */
        void mo6823e(Transition transition);
    }

    public Transition() {
    }

    @SuppressLint({"RestrictedApi"})
    public Transition(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1225p.f5574c);
        XmlResourceParser xmlResourceParser = (XmlResourceParser) attributeSet;
        long m3032g = C0523n.m3032g(obtainStyledAttributes, xmlResourceParser, "duration", 1, -1);
        if (m3032g >= 0) {
            mo6897Z(m3032g);
        }
        long m3032g2 = C0523n.m3032g(obtainStyledAttributes, xmlResourceParser, "startDelay", 2, -1);
        if (m3032g2 > 0) {
            mo6905f0(m3032g2);
        }
        int m3033h = C0523n.m3033h(obtainStyledAttributes, xmlResourceParser, "interpolator", 0, 0);
        if (m3033h > 0) {
            mo6901b0(AnimationUtils.loadInterpolator(context, m3033h));
        }
        String m3034i = C0523n.m3034i(obtainStyledAttributes, xmlResourceParser, "matchOrder", 3);
        if (m3034i != null) {
            m6902c0(m6877R(m3034i));
        }
        obtainStyledAttributes.recycle();
    }

    /* renamed from: A */
    private static C2607a<Animator, C1192d> m6869A() {
        C2607a<Animator, C1192d> c2607a = f5448M.get();
        if (c2607a != null) {
            return c2607a;
        }
        C2607a<Animator, C1192d> c2607a2 = new C2607a<>();
        f5448M.set(c2607a2);
        return c2607a2;
    }

    /* renamed from: J */
    private static boolean m6870J(int i6) {
        return i6 >= 1 && i6 <= 4;
    }

    /* renamed from: L */
    private static boolean m6871L(C1229t c1229t, C1229t c1229t2, String str) {
        Object obj = c1229t.f5596a.get(str);
        Object obj2 = c1229t2.f5596a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return !obj.equals(obj2);
    }

    /* renamed from: M */
    private void m6872M(C2607a<View, C1229t> c2607a, C2607a<View, C1229t> c2607a2, SparseArray<View> sparseArray, SparseArray<View> sparseArray2) {
        View view;
        int size = sparseArray.size();
        for (int i6 = 0; i6 < size; i6++) {
            View valueAt = sparseArray.valueAt(i6);
            if (valueAt != null && m6890K(valueAt) && (view = sparseArray2.get(sparseArray.keyAt(i6))) != null && m6890K(view)) {
                C1229t c1229t = c2607a.get(valueAt);
                C1229t c1229t2 = c2607a2.get(view);
                if (c1229t != null && c1229t2 != null) {
                    this.f5478x.add(c1229t);
                    this.f5479y.add(c1229t2);
                    c2607a.remove(valueAt);
                    c2607a2.remove(view);
                }
            }
        }
    }

    /* renamed from: N */
    private void m6873N(C2607a<View, C1229t> c2607a, C2607a<View, C1229t> c2607a2) {
        C1229t remove;
        for (int size = c2607a.size() - 1; size >= 0; size--) {
            View m13882i = c2607a.m13882i(size);
            if (m13882i != null && m6890K(m13882i) && (remove = c2607a2.remove(m13882i)) != null && m6890K(remove.f5597b)) {
                this.f5478x.add(c2607a.mo13884k(size));
                this.f5479y.add(remove);
            }
        }
    }

    /* renamed from: O */
    private void m6874O(C2607a<View, C1229t> c2607a, C2607a<View, C1229t> c2607a2, C2610d<View> c2610d, C2610d<View> c2610d2) {
        View m13847e;
        int m13854m = c2610d.m13854m();
        for (int i6 = 0; i6 < m13854m; i6++) {
            View m13855n = c2610d.m13855n(i6);
            if (m13855n != null && m6890K(m13855n) && (m13847e = c2610d2.m13847e(c2610d.m13850i(i6))) != null && m6890K(m13847e)) {
                C1229t c1229t = c2607a.get(m13855n);
                C1229t c1229t2 = c2607a2.get(m13847e);
                if (c1229t != null && c1229t2 != null) {
                    this.f5478x.add(c1229t);
                    this.f5479y.add(c1229t2);
                    c2607a.remove(m13855n);
                    c2607a2.remove(m13847e);
                }
            }
        }
    }

    /* renamed from: P */
    private void m6875P(C2607a<View, C1229t> c2607a, C2607a<View, C1229t> c2607a2, C2607a<String, View> c2607a3, C2607a<String, View> c2607a4) {
        View view;
        int size = c2607a3.size();
        for (int i6 = 0; i6 < size; i6++) {
            View m13886m = c2607a3.m13886m(i6);
            if (m13886m != null && m6890K(m13886m) && (view = c2607a4.get(c2607a3.m13882i(i6))) != null && m6890K(view)) {
                C1229t c1229t = c2607a.get(m13886m);
                C1229t c1229t2 = c2607a2.get(view);
                if (c1229t != null && c1229t2 != null) {
                    this.f5478x.add(c1229t);
                    this.f5479y.add(c1229t2);
                    c2607a.remove(m13886m);
                    c2607a2.remove(view);
                }
            }
        }
    }

    /* renamed from: Q */
    private void m6876Q(C1230u c1230u, C1230u c1230u2) {
        C2607a<View, C1229t> c2607a = new C2607a<>(c1230u.f5599a);
        C2607a<View, C1229t> c2607a2 = new C2607a<>(c1230u2.f5599a);
        int i6 = 0;
        while (true) {
            int[] iArr = this.f5477w;
            if (i6 >= iArr.length) {
                m6879c(c2607a, c2607a2);
                return;
            }
            int i7 = iArr[i6];
            if (i7 == 1) {
                m6873N(c2607a, c2607a2);
            } else if (i7 == 2) {
                m6875P(c2607a, c2607a2, c1230u.f5602d, c1230u2.f5602d);
            } else if (i7 == 3) {
                m6872M(c2607a, c2607a2, c1230u.f5600b, c1230u2.f5600b);
            } else if (i7 == 4) {
                m6874O(c2607a, c2607a2, c1230u.f5601c, c1230u2.f5601c);
            }
            i6++;
        }
    }

    /* renamed from: R */
    private static int[] m6877R(String str) {
        StringTokenizer stringTokenizer = new StringTokenizer(str, ",");
        int[] iArr = new int[stringTokenizer.countTokens()];
        int i6 = 0;
        while (stringTokenizer.hasMoreTokens()) {
            String trim = stringTokenizer.nextToken().trim();
            if ("id".equalsIgnoreCase(trim)) {
                iArr[i6] = 3;
            } else if ("instance".equalsIgnoreCase(trim)) {
                iArr[i6] = 1;
            } else if ("name".equalsIgnoreCase(trim)) {
                iArr[i6] = 2;
            } else if ("itemId".equalsIgnoreCase(trim)) {
                iArr[i6] = 4;
            } else {
                if (!trim.isEmpty()) {
                    throw new InflateException("Unknown match type in matchOrder: '" + trim + "'");
                }
                int[] iArr2 = new int[iArr.length - 1];
                System.arraycopy(iArr, 0, iArr2, 0, i6);
                i6--;
                iArr = iArr2;
            }
            i6++;
        }
        return iArr;
    }

    /* renamed from: X */
    private void m6878X(Animator animator, C2607a<Animator, C1192d> c2607a) {
        if (animator != null) {
            animator.addListener(new C1190b(c2607a));
            m6906g(animator);
        }
    }

    /* renamed from: c */
    private void m6879c(C2607a<View, C1229t> c2607a, C2607a<View, C1229t> c2607a2) {
        for (int i6 = 0; i6 < c2607a.size(); i6++) {
            C1229t m13886m = c2607a.m13886m(i6);
            if (m6890K(m13886m.f5597b)) {
                this.f5478x.add(m13886m);
                this.f5479y.add(null);
            }
        }
        for (int i7 = 0; i7 < c2607a2.size(); i7++) {
            C1229t m13886m2 = c2607a2.m13886m(i7);
            if (m6890K(m13886m2.f5597b)) {
                this.f5479y.add(m13886m2);
                this.f5478x.add(null);
            }
        }
    }

    /* renamed from: d */
    private static void m6880d(C1230u c1230u, View view, C1229t c1229t) {
        c1230u.f5599a.put(view, c1229t);
        int id = view.getId();
        if (id >= 0) {
            if (c1230u.f5600b.indexOfKey(id) >= 0) {
                c1230u.f5600b.put(id, null);
            } else {
                c1230u.f5600b.put(id, view);
            }
        }
        String m3575N = C0664b1.m3575N(view);
        if (m3575N != null) {
            if (c1230u.f5602d.containsKey(m3575N)) {
                c1230u.f5602d.put(m3575N, null);
            } else {
                c1230u.f5602d.put(m3575N, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                if (c1230u.f5601c.m13849h(itemIdAtPosition) < 0) {
                    C0664b1.m3558E0(view, true);
                    c1230u.f5601c.m13851j(itemIdAtPosition, view);
                    return;
                }
                View m13847e = c1230u.f5601c.m13847e(itemIdAtPosition);
                if (m13847e != null) {
                    C0664b1.m3558E0(m13847e, false);
                    c1230u.f5601c.m13851j(itemIdAtPosition, null);
                }
            }
        }
    }

    /* renamed from: e */
    private static boolean m6881e(int[] iArr, int i6) {
        int i7 = iArr[i6];
        for (int i8 = 0; i8 < i6; i8++) {
            if (iArr[i8] == i7) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: j */
    private void m6882j(View view, boolean z5) {
        if (view == null) {
            return;
        }
        int id = view.getId();
        ArrayList<Integer> arrayList = this.f5467m;
        if (arrayList == null || !arrayList.contains(Integer.valueOf(id))) {
            ArrayList<View> arrayList2 = this.f5468n;
            if (arrayList2 == null || !arrayList2.contains(view)) {
                ArrayList<Class<?>> arrayList3 = this.f5469o;
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    for (int i6 = 0; i6 < size; i6++) {
                        if (this.f5469o.get(i6).isInstance(view)) {
                            return;
                        }
                    }
                }
                if (view.getParent() instanceof ViewGroup) {
                    C1229t c1229t = new C1229t(view);
                    if (z5) {
                        mo6806l(c1229t);
                    } else {
                        mo6804i(c1229t);
                    }
                    c1229t.f5598c.add(this);
                    mo6910k(c1229t);
                    m6880d(z5 ? this.f5474t : this.f5475u, view, c1229t);
                }
                if (view instanceof ViewGroup) {
                    ArrayList<Integer> arrayList4 = this.f5471q;
                    if (arrayList4 == null || !arrayList4.contains(Integer.valueOf(id))) {
                        ArrayList<View> arrayList5 = this.f5472r;
                        if (arrayList5 == null || !arrayList5.contains(view)) {
                            ArrayList<Class<?>> arrayList6 = this.f5473s;
                            if (arrayList6 != null) {
                                int size2 = arrayList6.size();
                                for (int i7 = 0; i7 < size2; i7++) {
                                    if (this.f5473s.get(i7).isInstance(view)) {
                                        return;
                                    }
                                }
                            }
                            ViewGroup viewGroup = (ViewGroup) view;
                            for (int i8 = 0; i8 < viewGroup.getChildCount(); i8++) {
                                m6882j(viewGroup.getChildAt(i8), z5);
                            }
                        }
                    }
                }
            }
        }
    }

    /* renamed from: B */
    public long m6883B() {
        return this.f5460f;
    }

    /* renamed from: C */
    public List<Integer> m6884C() {
        return this.f5463i;
    }

    /* renamed from: D */
    public List<String> m6885D() {
        return this.f5465k;
    }

    /* renamed from: E */
    public List<Class<?>> m6886E() {
        return this.f5466l;
    }

    /* renamed from: F */
    public List<View> m6887F() {
        return this.f5464j;
    }

    /* renamed from: G */
    public String[] mo6803G() {
        return null;
    }

    /* renamed from: H */
    public C1229t m6888H(View view, boolean z5) {
        TransitionSet transitionSet = this.f5476v;
        if (transitionSet != null) {
            return transitionSet.m6888H(view, z5);
        }
        return (z5 ? this.f5474t : this.f5475u).f5599a.get(view);
    }

    /* renamed from: I */
    public boolean mo6889I(C1229t c1229t, C1229t c1229t2) {
        if (c1229t == null || c1229t2 == null) {
            return false;
        }
        String[] mo6803G = mo6803G();
        if (mo6803G == null) {
            Iterator<String> it = c1229t.f5596a.keySet().iterator();
            while (it.hasNext()) {
                if (m6871L(c1229t, c1229t2, it.next())) {
                }
            }
            return false;
        }
        for (String str : mo6803G) {
            if (!m6871L(c1229t, c1229t2, str)) {
            }
        }
        return false;
        return true;
    }

    /* renamed from: K */
    boolean m6890K(View view) {
        ArrayList<Class<?>> arrayList;
        ArrayList<String> arrayList2;
        int id = view.getId();
        ArrayList<Integer> arrayList3 = this.f5467m;
        if (arrayList3 != null && arrayList3.contains(Integer.valueOf(id))) {
            return false;
        }
        ArrayList<View> arrayList4 = this.f5468n;
        if (arrayList4 != null && arrayList4.contains(view)) {
            return false;
        }
        ArrayList<Class<?>> arrayList5 = this.f5469o;
        if (arrayList5 != null) {
            int size = arrayList5.size();
            for (int i6 = 0; i6 < size; i6++) {
                if (this.f5469o.get(i6).isInstance(view)) {
                    return false;
                }
            }
        }
        if (this.f5470p != null && C0664b1.m3575N(view) != null && this.f5470p.contains(C0664b1.m3575N(view))) {
            return false;
        }
        if ((this.f5463i.size() == 0 && this.f5464j.size() == 0 && (((arrayList = this.f5466l) == null || arrayList.isEmpty()) && ((arrayList2 = this.f5465k) == null || arrayList2.isEmpty()))) || this.f5463i.contains(Integer.valueOf(id)) || this.f5464j.contains(view)) {
            return true;
        }
        ArrayList<String> arrayList6 = this.f5465k;
        if (arrayList6 != null && arrayList6.contains(C0664b1.m3575N(view))) {
            return true;
        }
        if (this.f5466l != null) {
            for (int i7 = 0; i7 < this.f5466l.size(); i7++) {
                if (this.f5466l.get(i7).isInstance(view)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: S */
    public void mo6891S(View view) {
        if (this.f5452D) {
            return;
        }
        for (int size = this.f5449A.size() - 1; size >= 0; size--) {
            C1200a.m6948b(this.f5449A.get(size));
        }
        ArrayList<InterfaceC1194f> arrayList = this.f5453E;
        if (arrayList != null && arrayList.size() > 0) {
            ArrayList arrayList2 = (ArrayList) this.f5453E.clone();
            int size2 = arrayList2.size();
            for (int i6 = 0; i6 < size2; i6++) {
                ((InterfaceC1194f) arrayList2.get(i6)).mo6821c(this);
            }
        }
        this.f5451C = true;
    }

    /* renamed from: T */
    void m6892T(ViewGroup viewGroup) {
        C1192d c1192d;
        this.f5478x = new ArrayList<>();
        this.f5479y = new ArrayList<>();
        m6876Q(this.f5474t, this.f5475u);
        C2607a<Animator, C1192d> m6869A = m6869A();
        int size = m6869A.size();
        InterfaceC1219j0 m6956d = C1203b0.m6956d(viewGroup);
        for (int i6 = size - 1; i6 >= 0; i6--) {
            Animator m13882i = m6869A.m13882i(i6);
            if (m13882i != null && (c1192d = m6869A.get(m13882i)) != null && c1192d.f5484a != null && m6956d.equals(c1192d.f5487d)) {
                C1229t c1229t = c1192d.f5486c;
                View view = c1192d.f5484a;
                C1229t m6888H = m6888H(view, true);
                C1229t m6920w = m6920w(view, true);
                if (m6888H == null && m6920w == null) {
                    m6920w = this.f5475u.f5599a.get(view);
                }
                if (!(m6888H == null && m6920w == null) && c1192d.f5488e.mo6889I(c1229t, m6920w)) {
                    if (m13882i.isRunning() || m13882i.isStarted()) {
                        m13882i.cancel();
                    } else {
                        m6869A.remove(m13882i);
                    }
                }
            }
        }
        mo6914q(viewGroup, this.f5474t, this.f5475u, this.f5478x, this.f5479y);
        mo6896Y();
    }

    /* renamed from: U */
    public Transition mo6893U(InterfaceC1194f interfaceC1194f) {
        ArrayList<InterfaceC1194f> arrayList = this.f5453E;
        if (arrayList == null) {
            return this;
        }
        arrayList.remove(interfaceC1194f);
        if (this.f5453E.size() == 0) {
            this.f5453E = null;
        }
        return this;
    }

    /* renamed from: V */
    public Transition mo6894V(View view) {
        this.f5464j.remove(view);
        return this;
    }

    /* renamed from: W */
    public void mo6895W(View view) {
        if (this.f5451C) {
            if (!this.f5452D) {
                for (int size = this.f5449A.size() - 1; size >= 0; size--) {
                    C1200a.m6949c(this.f5449A.get(size));
                }
                ArrayList<InterfaceC1194f> arrayList = this.f5453E;
                if (arrayList != null && arrayList.size() > 0) {
                    ArrayList arrayList2 = (ArrayList) this.f5453E.clone();
                    int size2 = arrayList2.size();
                    for (int i6 = 0; i6 < size2; i6++) {
                        ((InterfaceC1194f) arrayList2.get(i6)).mo6822d(this);
                    }
                }
            }
            this.f5451C = false;
        }
    }

    /* renamed from: Y */
    protected void mo6896Y() {
        m6907g0();
        C2607a<Animator, C1192d> m6869A = m6869A();
        Iterator<Animator> it = this.f5454F.iterator();
        while (it.hasNext()) {
            Animator next = it.next();
            if (m6869A.containsKey(next)) {
                m6907g0();
                m6878X(next, m6869A);
            }
        }
        this.f5454F.clear();
        m6915r();
    }

    /* renamed from: Z */
    public Transition mo6897Z(long j6) {
        this.f5461g = j6;
        return this;
    }

    /* renamed from: a */
    public Transition mo6898a(InterfaceC1194f interfaceC1194f) {
        if (this.f5453E == null) {
            this.f5453E = new ArrayList<>();
        }
        this.f5453E.add(interfaceC1194f);
        return this;
    }

    /* renamed from: a0 */
    public void mo6899a0(AbstractC1193e abstractC1193e) {
        this.f5456H = abstractC1193e;
    }

    /* renamed from: b */
    public Transition mo6900b(View view) {
        this.f5464j.add(view);
        return this;
    }

    /* renamed from: b0 */
    public Transition mo6901b0(TimeInterpolator timeInterpolator) {
        this.f5462h = timeInterpolator;
        return this;
    }

    /* renamed from: c0 */
    public void m6902c0(int... iArr) {
        if (iArr == null || iArr.length == 0) {
            this.f5477w = f5446K;
            return;
        }
        for (int i6 = 0; i6 < iArr.length; i6++) {
            if (!m6870J(iArr[i6])) {
                throw new IllegalArgumentException("matches contains invalid value");
            }
            if (m6881e(iArr, i6)) {
                throw new IllegalArgumentException("matches contains a duplicate value");
            }
        }
        this.f5477w = (int[]) iArr.clone();
    }

    /* renamed from: d0 */
    public void mo6903d0(PathMotion pathMotion) {
        if (pathMotion == null) {
            pathMotion = f5447L;
        }
        this.f5458J = pathMotion;
    }

    /* renamed from: e0 */
    public void mo6904e0(AbstractC3341g abstractC3341g) {
        this.f5455G = abstractC3341g;
    }

    /* renamed from: f0 */
    public Transition mo6905f0(long j6) {
        this.f5460f = j6;
        return this;
    }

    /* renamed from: g */
    protected void m6906g(Animator animator) {
        if (animator == null) {
            m6915r();
            return;
        }
        if (m6916s() >= 0) {
            animator.setDuration(m6916s());
        }
        if (m6883B() >= 0) {
            animator.setStartDelay(m6883B() + animator.getStartDelay());
        }
        if (m6919v() != null) {
            animator.setInterpolator(m6919v());
        }
        animator.addListener(new C1191c());
        animator.start();
    }

    /* renamed from: g0 */
    protected void m6907g0() {
        if (this.f5450B == 0) {
            ArrayList<InterfaceC1194f> arrayList = this.f5453E;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.f5453E.clone();
                int size = arrayList2.size();
                for (int i6 = 0; i6 < size; i6++) {
                    ((InterfaceC1194f) arrayList2.get(i6)).mo6925a(this);
                }
            }
            this.f5452D = false;
        }
        this.f5450B++;
    }

    /* renamed from: h */
    protected void mo6908h() {
        for (int size = this.f5449A.size() - 1; size >= 0; size--) {
            this.f5449A.get(size).cancel();
        }
        ArrayList<InterfaceC1194f> arrayList = this.f5453E;
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        ArrayList arrayList2 = (ArrayList) this.f5453E.clone();
        int size2 = arrayList2.size();
        for (int i6 = 0; i6 < size2; i6++) {
            ((InterfaceC1194f) arrayList2.get(i6)).mo6820b(this);
        }
    }

    /* renamed from: h0 */
    String mo6909h0(String str) {
        String str2 = str + getClass().getSimpleName() + "@" + Integer.toHexString(hashCode()) + ": ";
        if (this.f5461g != -1) {
            str2 = str2 + "dur(" + this.f5461g + ") ";
        }
        if (this.f5460f != -1) {
            str2 = str2 + "dly(" + this.f5460f + ") ";
        }
        if (this.f5462h != null) {
            str2 = str2 + "interp(" + this.f5462h + ") ";
        }
        if (this.f5463i.size() <= 0 && this.f5464j.size() <= 0) {
            return str2;
        }
        String str3 = str2 + "tgts(";
        if (this.f5463i.size() > 0) {
            for (int i6 = 0; i6 < this.f5463i.size(); i6++) {
                if (i6 > 0) {
                    str3 = str3 + ", ";
                }
                str3 = str3 + this.f5463i.get(i6);
            }
        }
        if (this.f5464j.size() > 0) {
            for (int i7 = 0; i7 < this.f5464j.size(); i7++) {
                if (i7 > 0) {
                    str3 = str3 + ", ";
                }
                str3 = str3 + this.f5464j.get(i7);
            }
        }
        return str3 + ")";
    }

    /* renamed from: i */
    public abstract void mo6804i(C1229t c1229t);

    /* renamed from: k */
    void mo6910k(C1229t c1229t) {
        String[] mo16838b;
        if (this.f5455G == null || c1229t.f5596a.isEmpty() || (mo16838b = this.f5455G.mo16838b()) == null) {
            return;
        }
        boolean z5 = false;
        int i6 = 0;
        while (true) {
            if (i6 >= mo16838b.length) {
                z5 = true;
                break;
            } else if (!c1229t.f5596a.containsKey(mo16838b[i6])) {
                break;
            } else {
                i6++;
            }
        }
        if (z5) {
            return;
        }
        this.f5455G.mo16837a(c1229t);
    }

    /* renamed from: l */
    public abstract void mo6806l(C1229t c1229t);

    /* renamed from: m */
    void m6911m(ViewGroup viewGroup, boolean z5) {
        ArrayList<String> arrayList;
        ArrayList<Class<?>> arrayList2;
        C2607a<String, String> c2607a;
        m6912n(z5);
        if ((this.f5463i.size() > 0 || this.f5464j.size() > 0) && (((arrayList = this.f5465k) == null || arrayList.isEmpty()) && ((arrayList2 = this.f5466l) == null || arrayList2.isEmpty()))) {
            for (int i6 = 0; i6 < this.f5463i.size(); i6++) {
                View findViewById = viewGroup.findViewById(this.f5463i.get(i6).intValue());
                if (findViewById != null) {
                    C1229t c1229t = new C1229t(findViewById);
                    if (z5) {
                        mo6806l(c1229t);
                    } else {
                        mo6804i(c1229t);
                    }
                    c1229t.f5598c.add(this);
                    mo6910k(c1229t);
                    m6880d(z5 ? this.f5474t : this.f5475u, findViewById, c1229t);
                }
            }
            for (int i7 = 0; i7 < this.f5464j.size(); i7++) {
                View view = this.f5464j.get(i7);
                C1229t c1229t2 = new C1229t(view);
                if (z5) {
                    mo6806l(c1229t2);
                } else {
                    mo6804i(c1229t2);
                }
                c1229t2.f5598c.add(this);
                mo6910k(c1229t2);
                m6880d(z5 ? this.f5474t : this.f5475u, view, c1229t2);
            }
        } else {
            m6882j(viewGroup, z5);
        }
        if (z5 || (c2607a = this.f5457I) == null) {
            return;
        }
        int size = c2607a.size();
        ArrayList arrayList3 = new ArrayList(size);
        for (int i8 = 0; i8 < size; i8++) {
            arrayList3.add(this.f5474t.f5602d.remove(this.f5457I.m13882i(i8)));
        }
        for (int i9 = 0; i9 < size; i9++) {
            View view2 = (View) arrayList3.get(i9);
            if (view2 != null) {
                this.f5474t.f5602d.put(this.f5457I.m13886m(i9), view2);
            }
        }
    }

    /* renamed from: n */
    void m6912n(boolean z5) {
        C1230u c1230u;
        if (z5) {
            this.f5474t.f5599a.clear();
            this.f5474t.f5600b.clear();
            c1230u = this.f5474t;
        } else {
            this.f5475u.f5599a.clear();
            this.f5475u.f5600b.clear();
            c1230u = this.f5475u;
        }
        c1230u.f5601c.m13845b();
    }

    @Override // 
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public Transition clone() {
        try {
            Transition transition = (Transition) super.clone();
            transition.f5454F = new ArrayList<>();
            transition.f5474t = new C1230u();
            transition.f5475u = new C1230u();
            transition.f5478x = null;
            transition.f5479y = null;
            return transition;
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    /* renamed from: p */
    public Animator mo6807p(ViewGroup viewGroup, C1229t c1229t, C1229t c1229t2) {
        return null;
    }

    /* renamed from: q */
    protected void mo6914q(ViewGroup viewGroup, C1230u c1230u, C1230u c1230u2, ArrayList<C1229t> arrayList, ArrayList<C1229t> arrayList2) {
        Animator mo6807p;
        int i6;
        View view;
        Animator animator;
        C1229t c1229t;
        Animator animator2;
        C1229t c1229t2;
        C2607a<Animator, C1192d> m6869A = m6869A();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        long j6 = Long.MAX_VALUE;
        int i7 = 0;
        while (i7 < size) {
            C1229t c1229t3 = arrayList.get(i7);
            C1229t c1229t4 = arrayList2.get(i7);
            if (c1229t3 != null && !c1229t3.f5598c.contains(this)) {
                c1229t3 = null;
            }
            if (c1229t4 != null && !c1229t4.f5598c.contains(this)) {
                c1229t4 = null;
            }
            if (c1229t3 != null || c1229t4 != null) {
                if ((c1229t3 == null || c1229t4 == null || mo6889I(c1229t3, c1229t4)) && (mo6807p = mo6807p(viewGroup, c1229t3, c1229t4)) != null) {
                    if (c1229t4 != null) {
                        view = c1229t4.f5597b;
                        String[] mo6803G = mo6803G();
                        if (mo6803G != null && mo6803G.length > 0) {
                            c1229t2 = new C1229t(view);
                            i6 = size;
                            C1229t c1229t5 = c1230u2.f5599a.get(view);
                            if (c1229t5 != null) {
                                int i8 = 0;
                                while (i8 < mo6803G.length) {
                                    Map<String, Object> map = c1229t2.f5596a;
                                    String str = mo6803G[i8];
                                    map.put(str, c1229t5.f5596a.get(str));
                                    i8++;
                                    mo6803G = mo6803G;
                                }
                            }
                            int size2 = m6869A.size();
                            int i9 = 0;
                            while (true) {
                                if (i9 >= size2) {
                                    animator2 = mo6807p;
                                    break;
                                }
                                C1192d c1192d = m6869A.get(m6869A.m13882i(i9));
                                if (c1192d.f5486c != null && c1192d.f5484a == view && c1192d.f5485b.equals(m6921x()) && c1192d.f5486c.equals(c1229t2)) {
                                    animator2 = null;
                                    break;
                                }
                                i9++;
                            }
                        } else {
                            i6 = size;
                            animator2 = mo6807p;
                            c1229t2 = null;
                        }
                        animator = animator2;
                        c1229t = c1229t2;
                    } else {
                        i6 = size;
                        view = c1229t3.f5597b;
                        animator = mo6807p;
                        c1229t = null;
                    }
                    if (animator != null) {
                        AbstractC3341g abstractC3341g = this.f5455G;
                        if (abstractC3341g != null) {
                            long mo16832c = abstractC3341g.mo16832c(viewGroup, this, c1229t3, c1229t4);
                            sparseIntArray.put(this.f5454F.size(), (int) mo16832c);
                            j6 = Math.min(mo16832c, j6);
                        }
                        m6869A.put(animator, new C1192d(view, m6921x(), this, C1203b0.m6956d(viewGroup), c1229t));
                        this.f5454F.add(animator);
                        j6 = j6;
                    }
                    i7++;
                    size = i6;
                }
            }
            i6 = size;
            i7++;
            size = i6;
        }
        if (sparseIntArray.size() != 0) {
            for (int i10 = 0; i10 < sparseIntArray.size(); i10++) {
                Animator animator3 = this.f5454F.get(sparseIntArray.keyAt(i10));
                animator3.setStartDelay((sparseIntArray.valueAt(i10) - j6) + animator3.getStartDelay());
            }
        }
    }

    /* renamed from: r */
    protected void m6915r() {
        int i6 = this.f5450B - 1;
        this.f5450B = i6;
        if (i6 == 0) {
            ArrayList<InterfaceC1194f> arrayList = this.f5453E;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.f5453E.clone();
                int size = arrayList2.size();
                for (int i7 = 0; i7 < size; i7++) {
                    ((InterfaceC1194f) arrayList2.get(i7)).mo6823e(this);
                }
            }
            for (int i8 = 0; i8 < this.f5474t.f5601c.m13854m(); i8++) {
                View m13855n = this.f5474t.f5601c.m13855n(i8);
                if (m13855n != null) {
                    C0664b1.m3558E0(m13855n, false);
                }
            }
            for (int i9 = 0; i9 < this.f5475u.f5601c.m13854m(); i9++) {
                View m13855n2 = this.f5475u.f5601c.m13855n(i9);
                if (m13855n2 != null) {
                    C0664b1.m3558E0(m13855n2, false);
                }
            }
            this.f5452D = true;
        }
    }

    /* renamed from: s */
    public long m6916s() {
        return this.f5461g;
    }

    /* renamed from: t */
    public Rect m6917t() {
        AbstractC1193e abstractC1193e = this.f5456H;
        if (abstractC1193e == null) {
            return null;
        }
        return abstractC1193e.mo6924a(this);
    }

    public String toString() {
        return mo6909h0("");
    }

    /* renamed from: u */
    public AbstractC1193e m6918u() {
        return this.f5456H;
    }

    /* renamed from: v */
    public TimeInterpolator m6919v() {
        return this.f5462h;
    }

    /* renamed from: w */
    C1229t m6920w(View view, boolean z5) {
        TransitionSet transitionSet = this.f5476v;
        if (transitionSet != null) {
            return transitionSet.m6920w(view, z5);
        }
        ArrayList<C1229t> arrayList = z5 ? this.f5478x : this.f5479y;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i6 = 0;
        while (true) {
            if (i6 >= size) {
                i6 = -1;
                break;
            }
            C1229t c1229t = arrayList.get(i6);
            if (c1229t == null) {
                return null;
            }
            if (c1229t.f5597b == view) {
                break;
            }
            i6++;
        }
        if (i6 >= 0) {
            return (z5 ? this.f5479y : this.f5478x).get(i6);
        }
        return null;
    }

    /* renamed from: x */
    public String m6921x() {
        return this.f5459c;
    }

    /* renamed from: y */
    public PathMotion m6922y() {
        return this.f5458J;
    }

    /* renamed from: z */
    public AbstractC3341g m6923z() {
        return this.f5455G;
    }
}
