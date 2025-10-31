package androidx.transition;

import android.animation.TimeInterpolator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.res.C0523n;
import androidx.transition.Transition;
import java.util.ArrayList;
import java.util.Iterator;
import p132t0.AbstractC3341g;

/* loaded from: classes.dex */
public class TransitionSet extends Transition {

    /* renamed from: N */
    private ArrayList<Transition> f5489N;

    /* renamed from: O */
    private boolean f5490O;

    /* renamed from: P */
    int f5491P;

    /* renamed from: Q */
    boolean f5492Q;

    /* renamed from: R */
    private int f5493R;

    /* renamed from: androidx.transition.TransitionSet$a */
    class C1195a extends C1226q {

        /* renamed from: a */
        final /* synthetic */ Transition f5494a;

        C1195a(Transition transition) {
            this.f5494a = transition;
        }

        @Override // androidx.transition.Transition.InterfaceC1194f
        /* renamed from: e */
        public void mo6823e(Transition transition) {
            this.f5494a.mo6896Y();
            transition.mo6893U(this);
        }
    }

    /* renamed from: androidx.transition.TransitionSet$b */
    static class C1196b extends C1226q {

        /* renamed from: a */
        TransitionSet f5496a;

        C1196b(TransitionSet transitionSet) {
            this.f5496a = transitionSet;
        }

        @Override // androidx.transition.C1226q, androidx.transition.Transition.InterfaceC1194f
        /* renamed from: a */
        public void mo6925a(Transition transition) {
            TransitionSet transitionSet = this.f5496a;
            if (transitionSet.f5492Q) {
                return;
            }
            transitionSet.m6907g0();
            this.f5496a.f5492Q = true;
        }

        @Override // androidx.transition.Transition.InterfaceC1194f
        /* renamed from: e */
        public void mo6823e(Transition transition) {
            TransitionSet transitionSet = this.f5496a;
            int i6 = transitionSet.f5491P - 1;
            transitionSet.f5491P = i6;
            if (i6 == 0) {
                transitionSet.f5492Q = false;
                transitionSet.m6915r();
            }
            transition.mo6893U(this);
        }
    }

    public TransitionSet() {
        this.f5489N = new ArrayList<>();
        this.f5490O = true;
        this.f5492Q = false;
        this.f5493R = 0;
    }

    @SuppressLint({"RestrictedApi"})
    public TransitionSet(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5489N = new ArrayList<>();
        this.f5490O = true;
        this.f5492Q = false;
        this.f5493R = 0;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1225p.f5580i);
        m6937s0(C0523n.m3032g(obtainStyledAttributes, (XmlResourceParser) attributeSet, "transitionOrdering", 0, 0));
        obtainStyledAttributes.recycle();
    }

    /* renamed from: l0 */
    private void m6926l0(Transition transition) {
        this.f5489N.add(transition);
        transition.f5476v = this;
    }

    /* renamed from: u0 */
    private void m6927u0() {
        C1196b c1196b = new C1196b(this);
        Iterator<Transition> it = this.f5489N.iterator();
        while (it.hasNext()) {
            it.next().mo6898a(c1196b);
        }
        this.f5491P = this.f5489N.size();
    }

    @Override // androidx.transition.Transition
    /* renamed from: S */
    public void mo6891S(View view) {
        super.mo6891S(view);
        int size = this.f5489N.size();
        for (int i6 = 0; i6 < size; i6++) {
            this.f5489N.get(i6).mo6891S(view);
        }
    }

    @Override // androidx.transition.Transition
    /* renamed from: W */
    public void mo6895W(View view) {
        super.mo6895W(view);
        int size = this.f5489N.size();
        for (int i6 = 0; i6 < size; i6++) {
            this.f5489N.get(i6).mo6895W(view);
        }
    }

    @Override // androidx.transition.Transition
    /* renamed from: Y */
    protected void mo6896Y() {
        if (this.f5489N.isEmpty()) {
            m6907g0();
            m6915r();
            return;
        }
        m6927u0();
        if (this.f5490O) {
            Iterator<Transition> it = this.f5489N.iterator();
            while (it.hasNext()) {
                it.next().mo6896Y();
            }
            return;
        }
        for (int i6 = 1; i6 < this.f5489N.size(); i6++) {
            this.f5489N.get(i6 - 1).mo6898a(new C1195a(this.f5489N.get(i6)));
        }
        Transition transition = this.f5489N.get(0);
        if (transition != null) {
            transition.mo6896Y();
        }
    }

    @Override // androidx.transition.Transition
    /* renamed from: a0 */
    public void mo6899a0(Transition.AbstractC1193e abstractC1193e) {
        super.mo6899a0(abstractC1193e);
        this.f5493R |= 8;
        int size = this.f5489N.size();
        for (int i6 = 0; i6 < size; i6++) {
            this.f5489N.get(i6).mo6899a0(abstractC1193e);
        }
    }

    @Override // androidx.transition.Transition
    /* renamed from: d0 */
    public void mo6903d0(PathMotion pathMotion) {
        super.mo6903d0(pathMotion);
        this.f5493R |= 4;
        if (this.f5489N != null) {
            for (int i6 = 0; i6 < this.f5489N.size(); i6++) {
                this.f5489N.get(i6).mo6903d0(pathMotion);
            }
        }
    }

    @Override // androidx.transition.Transition
    /* renamed from: e0 */
    public void mo6904e0(AbstractC3341g abstractC3341g) {
        super.mo6904e0(abstractC3341g);
        this.f5493R |= 2;
        int size = this.f5489N.size();
        for (int i6 = 0; i6 < size; i6++) {
            this.f5489N.get(i6).mo6904e0(abstractC3341g);
        }
    }

    @Override // androidx.transition.Transition
    /* renamed from: h */
    protected void mo6908h() {
        super.mo6908h();
        int size = this.f5489N.size();
        for (int i6 = 0; i6 < size; i6++) {
            this.f5489N.get(i6).mo6908h();
        }
    }

    @Override // androidx.transition.Transition
    /* renamed from: h0 */
    String mo6909h0(String str) {
        String mo6909h0 = super.mo6909h0(str);
        for (int i6 = 0; i6 < this.f5489N.size(); i6++) {
            StringBuilder sb = new StringBuilder();
            sb.append(mo6909h0);
            sb.append("\n");
            sb.append(this.f5489N.get(i6).mo6909h0(str + "  "));
            mo6909h0 = sb.toString();
        }
        return mo6909h0;
    }

    @Override // androidx.transition.Transition
    /* renamed from: i */
    public void mo6804i(C1229t c1229t) {
        if (m6890K(c1229t.f5597b)) {
            Iterator<Transition> it = this.f5489N.iterator();
            while (it.hasNext()) {
                Transition next = it.next();
                if (next.m6890K(c1229t.f5597b)) {
                    next.mo6804i(c1229t);
                    c1229t.f5598c.add(next);
                }
            }
        }
    }

    @Override // androidx.transition.Transition
    /* renamed from: i0, reason: merged with bridge method [inline-methods] */
    public TransitionSet mo6898a(Transition.InterfaceC1194f interfaceC1194f) {
        return (TransitionSet) super.mo6898a(interfaceC1194f);
    }

    @Override // androidx.transition.Transition
    /* renamed from: j0, reason: merged with bridge method [inline-methods] */
    public TransitionSet mo6900b(View view) {
        for (int i6 = 0; i6 < this.f5489N.size(); i6++) {
            this.f5489N.get(i6).mo6900b(view);
        }
        return (TransitionSet) super.mo6900b(view);
    }

    @Override // androidx.transition.Transition
    /* renamed from: k */
    void mo6910k(C1229t c1229t) {
        super.mo6910k(c1229t);
        int size = this.f5489N.size();
        for (int i6 = 0; i6 < size; i6++) {
            this.f5489N.get(i6).mo6910k(c1229t);
        }
    }

    /* renamed from: k0 */
    public TransitionSet m6930k0(Transition transition) {
        m6926l0(transition);
        long j6 = this.f5461g;
        if (j6 >= 0) {
            transition.mo6897Z(j6);
        }
        if ((this.f5493R & 1) != 0) {
            transition.mo6901b0(m6919v());
        }
        if ((this.f5493R & 2) != 0) {
            transition.mo6904e0(m6923z());
        }
        if ((this.f5493R & 4) != 0) {
            transition.mo6903d0(m6922y());
        }
        if ((this.f5493R & 8) != 0) {
            transition.mo6899a0(m6918u());
        }
        return this;
    }

    @Override // androidx.transition.Transition
    /* renamed from: l */
    public void mo6806l(C1229t c1229t) {
        if (m6890K(c1229t.f5597b)) {
            Iterator<Transition> it = this.f5489N.iterator();
            while (it.hasNext()) {
                Transition next = it.next();
                if (next.m6890K(c1229t.f5597b)) {
                    next.mo6806l(c1229t);
                    c1229t.f5598c.add(next);
                }
            }
        }
    }

    /* renamed from: m0 */
    public Transition m6931m0(int i6) {
        if (i6 < 0 || i6 >= this.f5489N.size()) {
            return null;
        }
        return this.f5489N.get(i6);
    }

    /* renamed from: n0 */
    public int m6932n0() {
        return this.f5489N.size();
    }

    @Override // androidx.transition.Transition
    /* renamed from: o */
    public Transition clone() {
        TransitionSet transitionSet = (TransitionSet) super.clone();
        transitionSet.f5489N = new ArrayList<>();
        int size = this.f5489N.size();
        for (int i6 = 0; i6 < size; i6++) {
            transitionSet.m6926l0(this.f5489N.get(i6).clone());
        }
        return transitionSet;
    }

    @Override // androidx.transition.Transition
    /* renamed from: o0, reason: merged with bridge method [inline-methods] */
    public TransitionSet mo6893U(Transition.InterfaceC1194f interfaceC1194f) {
        return (TransitionSet) super.mo6893U(interfaceC1194f);
    }

    @Override // androidx.transition.Transition
    /* renamed from: p0, reason: merged with bridge method [inline-methods] */
    public TransitionSet mo6894V(View view) {
        for (int i6 = 0; i6 < this.f5489N.size(); i6++) {
            this.f5489N.get(i6).mo6894V(view);
        }
        return (TransitionSet) super.mo6894V(view);
    }

    @Override // androidx.transition.Transition
    /* renamed from: q */
    protected void mo6914q(ViewGroup viewGroup, C1230u c1230u, C1230u c1230u2, ArrayList<C1229t> arrayList, ArrayList<C1229t> arrayList2) {
        long m6883B = m6883B();
        int size = this.f5489N.size();
        for (int i6 = 0; i6 < size; i6++) {
            Transition transition = this.f5489N.get(i6);
            if (m6883B > 0 && (this.f5490O || i6 == 0)) {
                long m6883B2 = transition.m6883B();
                if (m6883B2 > 0) {
                    transition.mo6905f0(m6883B2 + m6883B);
                } else {
                    transition.mo6905f0(m6883B);
                }
            }
            transition.mo6914q(viewGroup, c1230u, c1230u2, arrayList, arrayList2);
        }
    }

    @Override // androidx.transition.Transition
    /* renamed from: q0, reason: merged with bridge method [inline-methods] */
    public TransitionSet mo6897Z(long j6) {
        ArrayList<Transition> arrayList;
        super.mo6897Z(j6);
        if (this.f5461g >= 0 && (arrayList = this.f5489N) != null) {
            int size = arrayList.size();
            for (int i6 = 0; i6 < size; i6++) {
                this.f5489N.get(i6).mo6897Z(j6);
            }
        }
        return this;
    }

    @Override // androidx.transition.Transition
    /* renamed from: r0, reason: merged with bridge method [inline-methods] */
    public TransitionSet mo6901b0(TimeInterpolator timeInterpolator) {
        this.f5493R |= 1;
        ArrayList<Transition> arrayList = this.f5489N;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i6 = 0; i6 < size; i6++) {
                this.f5489N.get(i6).mo6901b0(timeInterpolator);
            }
        }
        return (TransitionSet) super.mo6901b0(timeInterpolator);
    }

    /* renamed from: s0 */
    public TransitionSet m6937s0(int i6) {
        if (i6 == 0) {
            this.f5490O = true;
        } else {
            if (i6 != 1) {
                throw new AndroidRuntimeException("Invalid parameter for TransitionSet ordering: " + i6);
            }
            this.f5490O = false;
        }
        return this;
    }

    @Override // androidx.transition.Transition
    /* renamed from: t0, reason: merged with bridge method [inline-methods] */
    public TransitionSet mo6905f0(long j6) {
        return (TransitionSet) super.mo6905f0(j6);
    }
}
