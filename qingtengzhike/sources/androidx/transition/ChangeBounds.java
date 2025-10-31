package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.res.C0523n;
import androidx.core.view.C0664b1;
import java.util.Map;

/* loaded from: classes.dex */
public class ChangeBounds extends Transition {

    /* renamed from: Q */
    private static final String[] f5351Q = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};

    /* renamed from: R */
    private static final Property<Drawable, PointF> f5352R = new C1158b(PointF.class, "boundsOrigin");

    /* renamed from: S */
    private static final Property<C1167k, PointF> f5353S = new C1159c(PointF.class, "topLeft");

    /* renamed from: T */
    private static final Property<C1167k, PointF> f5354T = new C1160d(PointF.class, "bottomRight");

    /* renamed from: U */
    private static final Property<View, PointF> f5355U = new C1161e(PointF.class, "bottomRight");

    /* renamed from: V */
    private static final Property<View, PointF> f5356V = new C1162f(PointF.class, "topLeft");

    /* renamed from: W */
    private static final Property<View, PointF> f5357W = new C1163g(PointF.class, "position");

    /* renamed from: X */
    private static C1223n f5358X = new C1223n();

    /* renamed from: N */
    private int[] f5359N;

    /* renamed from: O */
    private boolean f5360O;

    /* renamed from: P */
    private boolean f5361P;

    /* renamed from: androidx.transition.ChangeBounds$a */
    class C1157a extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ ViewGroup f5362a;

        /* renamed from: b */
        final /* synthetic */ BitmapDrawable f5363b;

        /* renamed from: c */
        final /* synthetic */ View f5364c;

        /* renamed from: d */
        final /* synthetic */ float f5365d;

        C1157a(ViewGroup viewGroup, BitmapDrawable bitmapDrawable, View view, float f6) {
            this.f5362a = viewGroup;
            this.f5363b = bitmapDrawable;
            this.f5364c = view;
            this.f5365d = f6;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C1203b0.m6954b(this.f5362a).mo6951b(this.f5363b);
            C1203b0.m6960h(this.f5364c, this.f5365d);
        }
    }

    /* renamed from: androidx.transition.ChangeBounds$b */
    class C1158b extends Property<Drawable, PointF> {

        /* renamed from: a */
        private Rect f5367a;

        C1158b(Class cls, String str) {
            super(cls, str);
            this.f5367a = new Rect();
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(Drawable drawable) {
            drawable.copyBounds(this.f5367a);
            Rect rect = this.f5367a;
            return new PointF(rect.left, rect.top);
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(Drawable drawable, PointF pointF) {
            drawable.copyBounds(this.f5367a);
            this.f5367a.offsetTo(Math.round(pointF.x), Math.round(pointF.y));
            drawable.setBounds(this.f5367a);
        }
    }

    /* renamed from: androidx.transition.ChangeBounds$c */
    class C1159c extends Property<C1167k, PointF> {
        C1159c(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(C1167k c1167k) {
            return null;
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(C1167k c1167k, PointF pointF) {
            c1167k.m6826c(pointF);
        }
    }

    /* renamed from: androidx.transition.ChangeBounds$d */
    class C1160d extends Property<C1167k, PointF> {
        C1160d(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(C1167k c1167k) {
            return null;
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(C1167k c1167k, PointF pointF) {
            c1167k.m6825a(pointF);
        }
    }

    /* renamed from: androidx.transition.ChangeBounds$e */
    class C1161e extends Property<View, PointF> {
        C1161e(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, PointF pointF) {
            C1203b0.m6959g(view, view.getLeft(), view.getTop(), Math.round(pointF.x), Math.round(pointF.y));
        }
    }

    /* renamed from: androidx.transition.ChangeBounds$f */
    class C1162f extends Property<View, PointF> {
        C1162f(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, PointF pointF) {
            C1203b0.m6959g(view, Math.round(pointF.x), Math.round(pointF.y), view.getRight(), view.getBottom());
        }
    }

    /* renamed from: androidx.transition.ChangeBounds$g */
    class C1163g extends Property<View, PointF> {
        C1163g(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, PointF pointF) {
            int round = Math.round(pointF.x);
            int round2 = Math.round(pointF.y);
            C1203b0.m6959g(view, round, round2, view.getWidth() + round, view.getHeight() + round2);
        }
    }

    /* renamed from: androidx.transition.ChangeBounds$h */
    class C1164h extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ C1167k f5368a;
        private C1167k mViewBounds;

        C1164h(C1167k c1167k) {
            this.f5368a = c1167k;
            this.mViewBounds = c1167k;
        }
    }

    /* renamed from: androidx.transition.ChangeBounds$i */
    class C1165i extends AnimatorListenerAdapter {

        /* renamed from: a */
        private boolean f5370a;

        /* renamed from: b */
        final /* synthetic */ View f5371b;

        /* renamed from: c */
        final /* synthetic */ Rect f5372c;

        /* renamed from: d */
        final /* synthetic */ int f5373d;

        /* renamed from: e */
        final /* synthetic */ int f5374e;

        /* renamed from: f */
        final /* synthetic */ int f5375f;

        /* renamed from: g */
        final /* synthetic */ int f5376g;

        C1165i(View view, Rect rect, int i6, int i7, int i8, int i9) {
            this.f5371b = view;
            this.f5372c = rect;
            this.f5373d = i6;
            this.f5374e = i7;
            this.f5375f = i8;
            this.f5376g = i9;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f5370a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f5370a) {
                return;
            }
            C0664b1.m3552B0(this.f5371b, this.f5372c);
            C1203b0.m6959g(this.f5371b, this.f5373d, this.f5374e, this.f5375f, this.f5376g);
        }
    }

    /* renamed from: androidx.transition.ChangeBounds$j */
    class C1166j extends C1226q {

        /* renamed from: a */
        boolean f5378a = false;

        /* renamed from: b */
        final /* synthetic */ ViewGroup f5379b;

        C1166j(ViewGroup viewGroup) {
            this.f5379b = viewGroup;
        }

        @Override // androidx.transition.C1226q, androidx.transition.Transition.InterfaceC1194f
        /* renamed from: b */
        public void mo6820b(Transition transition) {
            C1234y.m7027d(this.f5379b, false);
            this.f5378a = true;
        }

        @Override // androidx.transition.C1226q, androidx.transition.Transition.InterfaceC1194f
        /* renamed from: c */
        public void mo6821c(Transition transition) {
            C1234y.m7027d(this.f5379b, false);
        }

        @Override // androidx.transition.C1226q, androidx.transition.Transition.InterfaceC1194f
        /* renamed from: d */
        public void mo6822d(Transition transition) {
            C1234y.m7027d(this.f5379b, true);
        }

        @Override // androidx.transition.Transition.InterfaceC1194f
        /* renamed from: e */
        public void mo6823e(Transition transition) {
            if (!this.f5378a) {
                C1234y.m7027d(this.f5379b, false);
            }
            transition.mo6893U(this);
        }
    }

    /* renamed from: androidx.transition.ChangeBounds$k */
    private static class C1167k {

        /* renamed from: a */
        private int f5381a;

        /* renamed from: b */
        private int f5382b;

        /* renamed from: c */
        private int f5383c;

        /* renamed from: d */
        private int f5384d;

        /* renamed from: e */
        private View f5385e;

        /* renamed from: f */
        private int f5386f;

        /* renamed from: g */
        private int f5387g;

        C1167k(View view) {
            this.f5385e = view;
        }

        /* renamed from: b */
        private void m6824b() {
            C1203b0.m6959g(this.f5385e, this.f5381a, this.f5382b, this.f5383c, this.f5384d);
            this.f5386f = 0;
            this.f5387g = 0;
        }

        /* renamed from: a */
        void m6825a(PointF pointF) {
            this.f5383c = Math.round(pointF.x);
            this.f5384d = Math.round(pointF.y);
            int i6 = this.f5387g + 1;
            this.f5387g = i6;
            if (this.f5386f == i6) {
                m6824b();
            }
        }

        /* renamed from: c */
        void m6826c(PointF pointF) {
            this.f5381a = Math.round(pointF.x);
            this.f5382b = Math.round(pointF.y);
            int i6 = this.f5386f + 1;
            this.f5386f = i6;
            if (i6 == this.f5387g) {
                m6824b();
            }
        }
    }

    public ChangeBounds() {
        this.f5359N = new int[2];
        this.f5360O = false;
        this.f5361P = false;
    }

    @SuppressLint({"RestrictedApi"})
    public ChangeBounds(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5359N = new int[2];
        this.f5360O = false;
        this.f5361P = false;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1225p.f5575d);
        boolean m3026a = C0523n.m3026a(obtainStyledAttributes, (XmlResourceParser) attributeSet, "resizeClip", 0, false);
        obtainStyledAttributes.recycle();
        m6805k0(m3026a);
    }

    /* renamed from: i0 */
    private void m6801i0(C1229t c1229t) {
        View view = c1229t.f5597b;
        if (!C0664b1.m3595Y(view) && view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        c1229t.f5596a.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
        c1229t.f5596a.put("android:changeBounds:parent", c1229t.f5597b.getParent());
        if (this.f5361P) {
            c1229t.f5597b.getLocationInWindow(this.f5359N);
            c1229t.f5596a.put("android:changeBounds:windowX", Integer.valueOf(this.f5359N[0]));
            c1229t.f5596a.put("android:changeBounds:windowY", Integer.valueOf(this.f5359N[1]));
        }
        if (this.f5360O) {
            c1229t.f5596a.put("android:changeBounds:clip", C0664b1.m3641w(view));
        }
    }

    /* renamed from: j0 */
    private boolean m6802j0(View view, View view2) {
        if (!this.f5361P) {
            return true;
        }
        C1229t m6920w = m6920w(view, true);
        if (m6920w == null) {
            if (view == view2) {
                return true;
            }
        } else if (view2 == m6920w.f5597b) {
            return true;
        }
        return false;
    }

    @Override // androidx.transition.Transition
    /* renamed from: G */
    public String[] mo6803G() {
        return f5351Q;
    }

    @Override // androidx.transition.Transition
    /* renamed from: i */
    public void mo6804i(C1229t c1229t) {
        m6801i0(c1229t);
    }

    /* renamed from: k0 */
    public void m6805k0(boolean z5) {
        this.f5360O = z5;
    }

    @Override // androidx.transition.Transition
    /* renamed from: l */
    public void mo6806l(C1229t c1229t) {
        m6801i0(c1229t);
    }

    @Override // androidx.transition.Transition
    /* renamed from: p */
    public Animator mo6807p(ViewGroup viewGroup, C1229t c1229t, C1229t c1229t2) {
        int i6;
        View view;
        int i7;
        Rect rect;
        ObjectAnimator objectAnimator;
        Animator m7019c;
        Path mo6796a;
        Property<View, PointF> property;
        if (c1229t == null || c1229t2 == null) {
            return null;
        }
        Map<String, Object> map = c1229t.f5596a;
        Map<String, Object> map2 = c1229t2.f5596a;
        ViewGroup viewGroup2 = (ViewGroup) map.get("android:changeBounds:parent");
        ViewGroup viewGroup3 = (ViewGroup) map2.get("android:changeBounds:parent");
        if (viewGroup2 == null || viewGroup3 == null) {
            return null;
        }
        View view2 = c1229t2.f5597b;
        if (!m6802j0(viewGroup2, viewGroup3)) {
            int intValue = ((Integer) c1229t.f5596a.get("android:changeBounds:windowX")).intValue();
            int intValue2 = ((Integer) c1229t.f5596a.get("android:changeBounds:windowY")).intValue();
            int intValue3 = ((Integer) c1229t2.f5596a.get("android:changeBounds:windowX")).intValue();
            int intValue4 = ((Integer) c1229t2.f5596a.get("android:changeBounds:windowY")).intValue();
            if (intValue == intValue3 && intValue2 == intValue4) {
                return null;
            }
            viewGroup.getLocationInWindow(this.f5359N);
            Bitmap createBitmap = Bitmap.createBitmap(view2.getWidth(), view2.getHeight(), Bitmap.Config.ARGB_8888);
            view2.draw(new Canvas(createBitmap));
            BitmapDrawable bitmapDrawable = new BitmapDrawable(createBitmap);
            float m6955c = C1203b0.m6955c(view2);
            C1203b0.m6960h(view2, 0.0f);
            C1203b0.m6954b(viewGroup).mo6950a(bitmapDrawable);
            PathMotion m6922y = m6922y();
            int[] iArr = this.f5359N;
            int i8 = iArr[0];
            int i9 = iArr[1];
            ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(bitmapDrawable, C1222m.m7007a(f5352R, m6922y.mo6796a(intValue - i8, intValue2 - i9, intValue3 - i8, intValue4 - i9)));
            ofPropertyValuesHolder.addListener(new C1157a(viewGroup, bitmapDrawable, view2, m6955c));
            return ofPropertyValuesHolder;
        }
        Rect rect2 = (Rect) c1229t.f5596a.get("android:changeBounds:bounds");
        Rect rect3 = (Rect) c1229t2.f5596a.get("android:changeBounds:bounds");
        int i10 = rect2.left;
        int i11 = rect3.left;
        int i12 = rect2.top;
        int i13 = rect3.top;
        int i14 = rect2.right;
        int i15 = rect3.right;
        int i16 = rect2.bottom;
        int i17 = rect3.bottom;
        int i18 = i14 - i10;
        int i19 = i16 - i12;
        int i20 = i15 - i11;
        int i21 = i17 - i13;
        Rect rect4 = (Rect) c1229t.f5596a.get("android:changeBounds:clip");
        Rect rect5 = (Rect) c1229t2.f5596a.get("android:changeBounds:clip");
        if ((i18 == 0 || i19 == 0) && (i20 == 0 || i21 == 0)) {
            i6 = 0;
        } else {
            i6 = (i10 == i11 && i12 == i13) ? 0 : 1;
            if (i14 != i15 || i16 != i17) {
                i6++;
            }
        }
        if ((rect4 != null && !rect4.equals(rect5)) || (rect4 == null && rect5 != null)) {
            i6++;
        }
        if (i6 <= 0) {
            return null;
        }
        if (this.f5360O) {
            view = view2;
            C1203b0.m6959g(view, i10, i12, Math.max(i18, i20) + i10, Math.max(i19, i21) + i12);
            ObjectAnimator m7006a = (i10 == i11 && i12 == i13) ? null : C1221l.m7006a(view, f5357W, m6922y().mo6796a(i10, i12, i11, i13));
            if (rect4 == null) {
                i7 = 0;
                rect = new Rect(0, 0, i18, i19);
            } else {
                i7 = 0;
                rect = rect4;
            }
            Rect rect6 = rect5 == null ? new Rect(i7, i7, i20, i21) : rect5;
            if (rect.equals(rect6)) {
                objectAnimator = null;
            } else {
                C0664b1.m3552B0(view, rect);
                C1223n c1223n = f5358X;
                Object[] objArr = new Object[2];
                objArr[i7] = rect;
                objArr[1] = rect6;
                ObjectAnimator ofObject = ObjectAnimator.ofObject(view, "clipBounds", c1223n, objArr);
                ofObject.addListener(new C1165i(view, rect5, i11, i13, i15, i17));
                objectAnimator = ofObject;
            }
            m7019c = C1228s.m7019c(m7006a, objectAnimator);
        } else {
            view = view2;
            C1203b0.m6959g(view, i10, i12, i14, i16);
            if (i6 == 2) {
                if (i18 == i20 && i19 == i21) {
                    mo6796a = m6922y().mo6796a(i10, i12, i11, i13);
                    property = f5357W;
                } else {
                    C1167k c1167k = new C1167k(view);
                    ObjectAnimator m7006a2 = C1221l.m7006a(c1167k, f5353S, m6922y().mo6796a(i10, i12, i11, i13));
                    ObjectAnimator m7006a3 = C1221l.m7006a(c1167k, f5354T, m6922y().mo6796a(i14, i16, i15, i17));
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.playTogether(m7006a2, m7006a3);
                    animatorSet.addListener(new C1164h(c1167k));
                    m7019c = animatorSet;
                }
            } else if (i10 == i11 && i12 == i13) {
                mo6796a = m6922y().mo6796a(i14, i16, i15, i17);
                property = f5355U;
            } else {
                mo6796a = m6922y().mo6796a(i10, i12, i11, i13);
                property = f5356V;
            }
            m7019c = C1221l.m7006a(view, property, mo6796a);
        }
        if (view.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup4 = (ViewGroup) view.getParent();
            C1234y.m7027d(viewGroup4, true);
            mo6898a(new C1166j(viewGroup4));
        }
        return m7019c;
    }
}
