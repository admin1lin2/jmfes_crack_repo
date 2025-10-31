package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.core.view.C0664b1;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: androidx.recyclerview.widget.c */
/* loaded from: classes.dex */
public class C1118c extends AbstractC1128m {

    /* renamed from: s */
    private static TimeInterpolator f5051s;

    /* renamed from: h */
    private ArrayList<RecyclerView.AbstractC1086b0> f5052h = new ArrayList<>();

    /* renamed from: i */
    private ArrayList<RecyclerView.AbstractC1086b0> f5053i = new ArrayList<>();

    /* renamed from: j */
    private ArrayList<j> f5054j = new ArrayList<>();

    /* renamed from: k */
    private ArrayList<i> f5055k = new ArrayList<>();

    /* renamed from: l */
    ArrayList<ArrayList<RecyclerView.AbstractC1086b0>> f5056l = new ArrayList<>();

    /* renamed from: m */
    ArrayList<ArrayList<j>> f5057m = new ArrayList<>();

    /* renamed from: n */
    ArrayList<ArrayList<i>> f5058n = new ArrayList<>();

    /* renamed from: o */
    ArrayList<RecyclerView.AbstractC1086b0> f5059o = new ArrayList<>();

    /* renamed from: p */
    ArrayList<RecyclerView.AbstractC1086b0> f5060p = new ArrayList<>();

    /* renamed from: q */
    ArrayList<RecyclerView.AbstractC1086b0> f5061q = new ArrayList<>();

    /* renamed from: r */
    ArrayList<RecyclerView.AbstractC1086b0> f5062r = new ArrayList<>();

    /* renamed from: androidx.recyclerview.widget.c$a */
    class a implements Runnable {

        /* renamed from: c */
        final /* synthetic */ ArrayList f5063c;

        a(ArrayList arrayList) {
            this.f5063c = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = this.f5063c.iterator();
            while (it.hasNext()) {
                j jVar = (j) it.next();
                C1118c.this.m6536X(jVar.f5097a, jVar.f5098b, jVar.f5099c, jVar.f5100d, jVar.f5101e);
            }
            this.f5063c.clear();
            C1118c.this.f5057m.remove(this.f5063c);
        }
    }

    /* renamed from: androidx.recyclerview.widget.c$b */
    class b implements Runnable {

        /* renamed from: c */
        final /* synthetic */ ArrayList f5065c;

        b(ArrayList arrayList) {
            this.f5065c = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = this.f5065c.iterator();
            while (it.hasNext()) {
                C1118c.this.m6535W((i) it.next());
            }
            this.f5065c.clear();
            C1118c.this.f5058n.remove(this.f5065c);
        }
    }

    /* renamed from: androidx.recyclerview.widget.c$c */
    class c implements Runnable {

        /* renamed from: c */
        final /* synthetic */ ArrayList f5067c;

        c(ArrayList arrayList) {
            this.f5067c = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = this.f5067c.iterator();
            while (it.hasNext()) {
                C1118c.this.m6534V((RecyclerView.AbstractC1086b0) it.next());
            }
            this.f5067c.clear();
            C1118c.this.f5056l.remove(this.f5067c);
        }
    }

    /* renamed from: androidx.recyclerview.widget.c$d */
    class d extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ RecyclerView.AbstractC1086b0 f5069a;

        /* renamed from: b */
        final /* synthetic */ ViewPropertyAnimator f5070b;

        /* renamed from: c */
        final /* synthetic */ View f5071c;

        d(RecyclerView.AbstractC1086b0 abstractC1086b0, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.f5069a = abstractC1086b0;
            this.f5070b = viewPropertyAnimator;
            this.f5071c = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f5070b.setListener(null);
            this.f5071c.setAlpha(1.0f);
            C1118c.this.m6637K(this.f5069a);
            C1118c.this.f5061q.remove(this.f5069a);
            C1118c.this.m6538a0();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C1118c.this.m6638L(this.f5069a);
        }
    }

    /* renamed from: androidx.recyclerview.widget.c$e */
    class e extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ RecyclerView.AbstractC1086b0 f5073a;

        /* renamed from: b */
        final /* synthetic */ View f5074b;

        /* renamed from: c */
        final /* synthetic */ ViewPropertyAnimator f5075c;

        e(RecyclerView.AbstractC1086b0 abstractC1086b0, View view, ViewPropertyAnimator viewPropertyAnimator) {
            this.f5073a = abstractC1086b0;
            this.f5074b = view;
            this.f5075c = viewPropertyAnimator;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f5074b.setAlpha(1.0f);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f5075c.setListener(null);
            C1118c.this.m6631E(this.f5073a);
            C1118c.this.f5059o.remove(this.f5073a);
            C1118c.this.m6538a0();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C1118c.this.m6632F(this.f5073a);
        }
    }

    /* renamed from: androidx.recyclerview.widget.c$f */
    class f extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ RecyclerView.AbstractC1086b0 f5077a;

        /* renamed from: b */
        final /* synthetic */ int f5078b;

        /* renamed from: c */
        final /* synthetic */ View f5079c;

        /* renamed from: d */
        final /* synthetic */ int f5080d;

        /* renamed from: e */
        final /* synthetic */ ViewPropertyAnimator f5081e;

        f(RecyclerView.AbstractC1086b0 abstractC1086b0, int i6, View view, int i7, ViewPropertyAnimator viewPropertyAnimator) {
            this.f5077a = abstractC1086b0;
            this.f5078b = i6;
            this.f5079c = view;
            this.f5080d = i7;
            this.f5081e = viewPropertyAnimator;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            if (this.f5078b != 0) {
                this.f5079c.setTranslationX(0.0f);
            }
            if (this.f5080d != 0) {
                this.f5079c.setTranslationY(0.0f);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f5081e.setListener(null);
            C1118c.this.m6635I(this.f5077a);
            C1118c.this.f5060p.remove(this.f5077a);
            C1118c.this.m6538a0();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C1118c.this.m6636J(this.f5077a);
        }
    }

    /* renamed from: androidx.recyclerview.widget.c$g */
    class g extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ i f5083a;

        /* renamed from: b */
        final /* synthetic */ ViewPropertyAnimator f5084b;

        /* renamed from: c */
        final /* synthetic */ View f5085c;

        g(i iVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.f5083a = iVar;
            this.f5084b = viewPropertyAnimator;
            this.f5085c = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f5084b.setListener(null);
            this.f5085c.setAlpha(1.0f);
            this.f5085c.setTranslationX(0.0f);
            this.f5085c.setTranslationY(0.0f);
            C1118c.this.m6633G(this.f5083a.f5091a, true);
            C1118c.this.f5062r.remove(this.f5083a.f5091a);
            C1118c.this.m6538a0();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C1118c.this.m6634H(this.f5083a.f5091a, true);
        }
    }

    /* renamed from: androidx.recyclerview.widget.c$h */
    class h extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ i f5087a;

        /* renamed from: b */
        final /* synthetic */ ViewPropertyAnimator f5088b;

        /* renamed from: c */
        final /* synthetic */ View f5089c;

        h(i iVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.f5087a = iVar;
            this.f5088b = viewPropertyAnimator;
            this.f5089c = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f5088b.setListener(null);
            this.f5089c.setAlpha(1.0f);
            this.f5089c.setTranslationX(0.0f);
            this.f5089c.setTranslationY(0.0f);
            C1118c.this.m6633G(this.f5087a.f5092b, false);
            C1118c.this.f5062r.remove(this.f5087a.f5092b);
            C1118c.this.m6538a0();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C1118c.this.m6634H(this.f5087a.f5092b, false);
        }
    }

    /* renamed from: androidx.recyclerview.widget.c$i */
    private static class i {

        /* renamed from: a */
        public RecyclerView.AbstractC1086b0 f5091a;

        /* renamed from: b */
        public RecyclerView.AbstractC1086b0 f5092b;

        /* renamed from: c */
        public int f5093c;

        /* renamed from: d */
        public int f5094d;

        /* renamed from: e */
        public int f5095e;

        /* renamed from: f */
        public int f5096f;

        private i(RecyclerView.AbstractC1086b0 abstractC1086b0, RecyclerView.AbstractC1086b0 abstractC1086b02) {
            this.f5091a = abstractC1086b0;
            this.f5092b = abstractC1086b02;
        }

        i(RecyclerView.AbstractC1086b0 abstractC1086b0, RecyclerView.AbstractC1086b0 abstractC1086b02, int i6, int i7, int i8, int i9) {
            this(abstractC1086b0, abstractC1086b02);
            this.f5093c = i6;
            this.f5094d = i7;
            this.f5095e = i8;
            this.f5096f = i9;
        }

        public String toString() {
            return "ChangeInfo{oldHolder=" + this.f5091a + ", newHolder=" + this.f5092b + ", fromX=" + this.f5093c + ", fromY=" + this.f5094d + ", toX=" + this.f5095e + ", toY=" + this.f5096f + '}';
        }
    }

    /* renamed from: androidx.recyclerview.widget.c$j */
    private static class j {

        /* renamed from: a */
        public RecyclerView.AbstractC1086b0 f5097a;

        /* renamed from: b */
        public int f5098b;

        /* renamed from: c */
        public int f5099c;

        /* renamed from: d */
        public int f5100d;

        /* renamed from: e */
        public int f5101e;

        j(RecyclerView.AbstractC1086b0 abstractC1086b0, int i6, int i7, int i8, int i9) {
            this.f5097a = abstractC1086b0;
            this.f5098b = i6;
            this.f5099c = i7;
            this.f5100d = i8;
            this.f5101e = i9;
        }
    }

    /* renamed from: Y */
    private void m6525Y(RecyclerView.AbstractC1086b0 abstractC1086b0) {
        View view = abstractC1086b0.f4873a;
        ViewPropertyAnimator animate = view.animate();
        this.f5061q.add(abstractC1086b0);
        animate.setDuration(m6143o()).alpha(0.0f).setListener(new d(abstractC1086b0, animate, view)).start();
    }

    /* renamed from: b0 */
    private void m6526b0(List<i> list, RecyclerView.AbstractC1086b0 abstractC1086b0) {
        for (int size = list.size() - 1; size >= 0; size--) {
            i iVar = list.get(size);
            if (m6528d0(iVar, abstractC1086b0) && iVar.f5091a == null && iVar.f5092b == null) {
                list.remove(iVar);
            }
        }
    }

    /* renamed from: c0 */
    private void m6527c0(i iVar) {
        RecyclerView.AbstractC1086b0 abstractC1086b0 = iVar.f5091a;
        if (abstractC1086b0 != null) {
            m6528d0(iVar, abstractC1086b0);
        }
        RecyclerView.AbstractC1086b0 abstractC1086b02 = iVar.f5092b;
        if (abstractC1086b02 != null) {
            m6528d0(iVar, abstractC1086b02);
        }
    }

    /* renamed from: d0 */
    private boolean m6528d0(i iVar, RecyclerView.AbstractC1086b0 abstractC1086b0) {
        boolean z5 = false;
        if (iVar.f5092b == abstractC1086b0) {
            iVar.f5092b = null;
        } else {
            if (iVar.f5091a != abstractC1086b0) {
                return false;
            }
            iVar.f5091a = null;
            z5 = true;
        }
        abstractC1086b0.f4873a.setAlpha(1.0f);
        abstractC1086b0.f4873a.setTranslationX(0.0f);
        abstractC1086b0.f4873a.setTranslationY(0.0f);
        m6633G(abstractC1086b0, z5);
        return true;
    }

    /* renamed from: e0 */
    private void m6529e0(RecyclerView.AbstractC1086b0 abstractC1086b0) {
        if (f5051s == null) {
            f5051s = new ValueAnimator().getInterpolator();
        }
        abstractC1086b0.f4873a.animate().setInterpolator(f5051s);
        mo6138j(abstractC1086b0);
    }

    @Override // androidx.recyclerview.widget.AbstractC1128m
    /* renamed from: A */
    public boolean mo6530A(RecyclerView.AbstractC1086b0 abstractC1086b0) {
        m6529e0(abstractC1086b0);
        abstractC1086b0.f4873a.setAlpha(0.0f);
        this.f5053i.add(abstractC1086b0);
        return true;
    }

    @Override // androidx.recyclerview.widget.AbstractC1128m
    /* renamed from: B */
    public boolean mo6531B(RecyclerView.AbstractC1086b0 abstractC1086b0, RecyclerView.AbstractC1086b0 abstractC1086b02, int i6, int i7, int i8, int i9) {
        if (abstractC1086b0 == abstractC1086b02) {
            return mo6532C(abstractC1086b0, i6, i7, i8, i9);
        }
        float translationX = abstractC1086b0.f4873a.getTranslationX();
        float translationY = abstractC1086b0.f4873a.getTranslationY();
        float alpha = abstractC1086b0.f4873a.getAlpha();
        m6529e0(abstractC1086b0);
        int i10 = (int) ((i8 - i6) - translationX);
        int i11 = (int) ((i9 - i7) - translationY);
        abstractC1086b0.f4873a.setTranslationX(translationX);
        abstractC1086b0.f4873a.setTranslationY(translationY);
        abstractC1086b0.f4873a.setAlpha(alpha);
        if (abstractC1086b02 != null) {
            m6529e0(abstractC1086b02);
            abstractC1086b02.f4873a.setTranslationX(-i10);
            abstractC1086b02.f4873a.setTranslationY(-i11);
            abstractC1086b02.f4873a.setAlpha(0.0f);
        }
        this.f5055k.add(new i(abstractC1086b0, abstractC1086b02, i6, i7, i8, i9));
        return true;
    }

    @Override // androidx.recyclerview.widget.AbstractC1128m
    /* renamed from: C */
    public boolean mo6532C(RecyclerView.AbstractC1086b0 abstractC1086b0, int i6, int i7, int i8, int i9) {
        View view = abstractC1086b0.f4873a;
        int translationX = i6 + ((int) view.getTranslationX());
        int translationY = i7 + ((int) abstractC1086b0.f4873a.getTranslationY());
        m6529e0(abstractC1086b0);
        int i10 = i8 - translationX;
        int i11 = i9 - translationY;
        if (i10 == 0 && i11 == 0) {
            m6635I(abstractC1086b0);
            return false;
        }
        if (i10 != 0) {
            view.setTranslationX(-i10);
        }
        if (i11 != 0) {
            view.setTranslationY(-i11);
        }
        this.f5054j.add(new j(abstractC1086b0, translationX, translationY, i8, i9));
        return true;
    }

    @Override // androidx.recyclerview.widget.AbstractC1128m
    /* renamed from: D */
    public boolean mo6533D(RecyclerView.AbstractC1086b0 abstractC1086b0) {
        m6529e0(abstractC1086b0);
        this.f5052h.add(abstractC1086b0);
        return true;
    }

    /* renamed from: V */
    void m6534V(RecyclerView.AbstractC1086b0 abstractC1086b0) {
        View view = abstractC1086b0.f4873a;
        ViewPropertyAnimator animate = view.animate();
        this.f5059o.add(abstractC1086b0);
        animate.alpha(1.0f).setDuration(m6140l()).setListener(new e(abstractC1086b0, view, animate)).start();
    }

    /* renamed from: W */
    void m6535W(i iVar) {
        RecyclerView.AbstractC1086b0 abstractC1086b0 = iVar.f5091a;
        View view = abstractC1086b0 == null ? null : abstractC1086b0.f4873a;
        RecyclerView.AbstractC1086b0 abstractC1086b02 = iVar.f5092b;
        View view2 = abstractC1086b02 != null ? abstractC1086b02.f4873a : null;
        if (view != null) {
            ViewPropertyAnimator duration = view.animate().setDuration(m6141m());
            this.f5062r.add(iVar.f5091a);
            duration.translationX(iVar.f5095e - iVar.f5093c);
            duration.translationY(iVar.f5096f - iVar.f5094d);
            duration.alpha(0.0f).setListener(new g(iVar, duration, view)).start();
        }
        if (view2 != null) {
            ViewPropertyAnimator animate = view2.animate();
            this.f5062r.add(iVar.f5092b);
            animate.translationX(0.0f).translationY(0.0f).setDuration(m6141m()).alpha(1.0f).setListener(new h(iVar, animate, view2)).start();
        }
    }

    /* renamed from: X */
    void m6536X(RecyclerView.AbstractC1086b0 abstractC1086b0, int i6, int i7, int i8, int i9) {
        View view = abstractC1086b0.f4873a;
        int i10 = i8 - i6;
        int i11 = i9 - i7;
        if (i10 != 0) {
            view.animate().translationX(0.0f);
        }
        if (i11 != 0) {
            view.animate().translationY(0.0f);
        }
        ViewPropertyAnimator animate = view.animate();
        this.f5060p.add(abstractC1086b0);
        animate.setDuration(m6142n()).setListener(new f(abstractC1086b0, i10, view, i11, animate)).start();
    }

    /* renamed from: Z */
    void m6537Z(List<RecyclerView.AbstractC1086b0> list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            list.get(size).f4873a.animate().cancel();
        }
    }

    /* renamed from: a0 */
    void m6538a0() {
        if (mo6144p()) {
            return;
        }
        m6137i();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1096l
    /* renamed from: g */
    public boolean mo6135g(RecyclerView.AbstractC1086b0 abstractC1086b0, List<Object> list) {
        return !list.isEmpty() || super.mo6135g(abstractC1086b0, list);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1096l
    /* renamed from: j */
    public void mo6138j(RecyclerView.AbstractC1086b0 abstractC1086b0) {
        View view = abstractC1086b0.f4873a;
        view.animate().cancel();
        int size = this.f5054j.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (this.f5054j.get(size).f5097a == abstractC1086b0) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                m6635I(abstractC1086b0);
                this.f5054j.remove(size);
            }
        }
        m6526b0(this.f5055k, abstractC1086b0);
        if (this.f5052h.remove(abstractC1086b0)) {
            view.setAlpha(1.0f);
            m6637K(abstractC1086b0);
        }
        if (this.f5053i.remove(abstractC1086b0)) {
            view.setAlpha(1.0f);
            m6631E(abstractC1086b0);
        }
        for (int size2 = this.f5058n.size() - 1; size2 >= 0; size2--) {
            ArrayList<i> arrayList = this.f5058n.get(size2);
            m6526b0(arrayList, abstractC1086b0);
            if (arrayList.isEmpty()) {
                this.f5058n.remove(size2);
            }
        }
        for (int size3 = this.f5057m.size() - 1; size3 >= 0; size3--) {
            ArrayList<j> arrayList2 = this.f5057m.get(size3);
            int size4 = arrayList2.size() - 1;
            while (true) {
                if (size4 < 0) {
                    break;
                }
                if (arrayList2.get(size4).f5097a == abstractC1086b0) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    m6635I(abstractC1086b0);
                    arrayList2.remove(size4);
                    if (arrayList2.isEmpty()) {
                        this.f5057m.remove(size3);
                    }
                } else {
                    size4--;
                }
            }
        }
        for (int size5 = this.f5056l.size() - 1; size5 >= 0; size5--) {
            ArrayList<RecyclerView.AbstractC1086b0> arrayList3 = this.f5056l.get(size5);
            if (arrayList3.remove(abstractC1086b0)) {
                view.setAlpha(1.0f);
                m6631E(abstractC1086b0);
                if (arrayList3.isEmpty()) {
                    this.f5056l.remove(size5);
                }
            }
        }
        this.f5061q.remove(abstractC1086b0);
        this.f5059o.remove(abstractC1086b0);
        this.f5062r.remove(abstractC1086b0);
        this.f5060p.remove(abstractC1086b0);
        m6538a0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1096l
    /* renamed from: k */
    public void mo6139k() {
        int size = this.f5054j.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            j jVar = this.f5054j.get(size);
            View view = jVar.f5097a.f4873a;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            m6635I(jVar.f5097a);
            this.f5054j.remove(size);
        }
        for (int size2 = this.f5052h.size() - 1; size2 >= 0; size2--) {
            m6637K(this.f5052h.get(size2));
            this.f5052h.remove(size2);
        }
        int size3 = this.f5053i.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            RecyclerView.AbstractC1086b0 abstractC1086b0 = this.f5053i.get(size3);
            abstractC1086b0.f4873a.setAlpha(1.0f);
            m6631E(abstractC1086b0);
            this.f5053i.remove(size3);
        }
        for (int size4 = this.f5055k.size() - 1; size4 >= 0; size4--) {
            m6527c0(this.f5055k.get(size4));
        }
        this.f5055k.clear();
        if (mo6144p()) {
            for (int size5 = this.f5057m.size() - 1; size5 >= 0; size5--) {
                ArrayList<j> arrayList = this.f5057m.get(size5);
                for (int size6 = arrayList.size() - 1; size6 >= 0; size6--) {
                    j jVar2 = arrayList.get(size6);
                    View view2 = jVar2.f5097a.f4873a;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    m6635I(jVar2.f5097a);
                    arrayList.remove(size6);
                    if (arrayList.isEmpty()) {
                        this.f5057m.remove(arrayList);
                    }
                }
            }
            for (int size7 = this.f5056l.size() - 1; size7 >= 0; size7--) {
                ArrayList<RecyclerView.AbstractC1086b0> arrayList2 = this.f5056l.get(size7);
                for (int size8 = arrayList2.size() - 1; size8 >= 0; size8--) {
                    RecyclerView.AbstractC1086b0 abstractC1086b02 = arrayList2.get(size8);
                    abstractC1086b02.f4873a.setAlpha(1.0f);
                    m6631E(abstractC1086b02);
                    arrayList2.remove(size8);
                    if (arrayList2.isEmpty()) {
                        this.f5056l.remove(arrayList2);
                    }
                }
            }
            for (int size9 = this.f5058n.size() - 1; size9 >= 0; size9--) {
                ArrayList<i> arrayList3 = this.f5058n.get(size9);
                for (int size10 = arrayList3.size() - 1; size10 >= 0; size10--) {
                    m6527c0(arrayList3.get(size10));
                    if (arrayList3.isEmpty()) {
                        this.f5058n.remove(arrayList3);
                    }
                }
            }
            m6537Z(this.f5061q);
            m6537Z(this.f5060p);
            m6537Z(this.f5059o);
            m6537Z(this.f5062r);
            m6137i();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1096l
    /* renamed from: p */
    public boolean mo6144p() {
        return (this.f5053i.isEmpty() && this.f5055k.isEmpty() && this.f5054j.isEmpty() && this.f5052h.isEmpty() && this.f5060p.isEmpty() && this.f5061q.isEmpty() && this.f5059o.isEmpty() && this.f5062r.isEmpty() && this.f5057m.isEmpty() && this.f5056l.isEmpty() && this.f5058n.isEmpty()) ? false : true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1096l
    /* renamed from: u */
    public void mo6149u() {
        boolean z5 = !this.f5052h.isEmpty();
        boolean z6 = !this.f5054j.isEmpty();
        boolean z7 = !this.f5055k.isEmpty();
        boolean z8 = !this.f5053i.isEmpty();
        if (z5 || z6 || z8 || z7) {
            Iterator<RecyclerView.AbstractC1086b0> it = this.f5052h.iterator();
            while (it.hasNext()) {
                m6525Y(it.next());
            }
            this.f5052h.clear();
            if (z6) {
                ArrayList<j> arrayList = new ArrayList<>();
                arrayList.addAll(this.f5054j);
                this.f5057m.add(arrayList);
                this.f5054j.clear();
                a aVar = new a(arrayList);
                if (z5) {
                    C0664b1.m3624n0(arrayList.get(0).f5097a.f4873a, aVar, m6143o());
                } else {
                    aVar.run();
                }
            }
            if (z7) {
                ArrayList<i> arrayList2 = new ArrayList<>();
                arrayList2.addAll(this.f5055k);
                this.f5058n.add(arrayList2);
                this.f5055k.clear();
                b bVar = new b(arrayList2);
                if (z5) {
                    C0664b1.m3624n0(arrayList2.get(0).f5091a.f4873a, bVar, m6143o());
                } else {
                    bVar.run();
                }
            }
            if (z8) {
                ArrayList<RecyclerView.AbstractC1086b0> arrayList3 = new ArrayList<>();
                arrayList3.addAll(this.f5053i);
                this.f5056l.add(arrayList3);
                this.f5053i.clear();
                c cVar = new c(arrayList3);
                if (z5 || z6 || z7) {
                    C0664b1.m3624n0(arrayList3.get(0).f4873a, cVar, (z5 ? m6143o() : 0L) + Math.max(z6 ? m6142n() : 0L, z7 ? m6141m() : 0L));
                } else {
                    cVar.run();
                }
            }
        }
    }
}
