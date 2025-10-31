package androidx.transition;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.core.content.res.C0523n;
import androidx.core.view.C0664b1;
import org.xmlpull.v1.XmlPullParser;
import p132t0.C3340f;

/* loaded from: classes.dex */
public class Slide extends Visibility {

    /* renamed from: R */
    private static final TimeInterpolator f5436R = new DecelerateInterpolator();

    /* renamed from: S */
    private static final TimeInterpolator f5437S = new AccelerateInterpolator();

    /* renamed from: T */
    private static final InterfaceC1186g f5438T = new C1180a();

    /* renamed from: U */
    private static final InterfaceC1186g f5439U = new C1181b();

    /* renamed from: V */
    private static final InterfaceC1186g f5440V = new C1182c();

    /* renamed from: W */
    private static final InterfaceC1186g f5441W = new C1183d();

    /* renamed from: X */
    private static final InterfaceC1186g f5442X = new C1184e();

    /* renamed from: Y */
    private static final InterfaceC1186g f5443Y = new C1185f();

    /* renamed from: P */
    private InterfaceC1186g f5444P;

    /* renamed from: Q */
    private int f5445Q;

    /* renamed from: androidx.transition.Slide$a */
    class C1180a extends AbstractC1187h {
        C1180a() {
            super(null);
        }

        @Override // androidx.transition.Slide.InterfaceC1186g
        /* renamed from: b */
        public float mo6867b(ViewGroup viewGroup, View view) {
            return view.getTranslationX() - viewGroup.getWidth();
        }
    }

    /* renamed from: androidx.transition.Slide$b */
    class C1181b extends AbstractC1187h {
        C1181b() {
            super(null);
        }

        @Override // androidx.transition.Slide.InterfaceC1186g
        /* renamed from: b */
        public float mo6867b(ViewGroup viewGroup, View view) {
            boolean z5 = C0664b1.m3557E(viewGroup) == 1;
            float translationX = view.getTranslationX();
            float width = viewGroup.getWidth();
            return z5 ? translationX + width : translationX - width;
        }
    }

    /* renamed from: androidx.transition.Slide$c */
    class C1182c extends AbstractC1188i {
        C1182c() {
            super(null);
        }

        @Override // androidx.transition.Slide.InterfaceC1186g
        /* renamed from: a */
        public float mo6868a(ViewGroup viewGroup, View view) {
            return view.getTranslationY() - viewGroup.getHeight();
        }
    }

    /* renamed from: androidx.transition.Slide$d */
    class C1183d extends AbstractC1187h {
        C1183d() {
            super(null);
        }

        @Override // androidx.transition.Slide.InterfaceC1186g
        /* renamed from: b */
        public float mo6867b(ViewGroup viewGroup, View view) {
            return view.getTranslationX() + viewGroup.getWidth();
        }
    }

    /* renamed from: androidx.transition.Slide$e */
    class C1184e extends AbstractC1187h {
        C1184e() {
            super(null);
        }

        @Override // androidx.transition.Slide.InterfaceC1186g
        /* renamed from: b */
        public float mo6867b(ViewGroup viewGroup, View view) {
            boolean z5 = C0664b1.m3557E(viewGroup) == 1;
            float translationX = view.getTranslationX();
            float width = viewGroup.getWidth();
            return z5 ? translationX - width : translationX + width;
        }
    }

    /* renamed from: androidx.transition.Slide$f */
    class C1185f extends AbstractC1188i {
        C1185f() {
            super(null);
        }

        @Override // androidx.transition.Slide.InterfaceC1186g
        /* renamed from: a */
        public float mo6868a(ViewGroup viewGroup, View view) {
            return view.getTranslationY() + viewGroup.getHeight();
        }
    }

    /* renamed from: androidx.transition.Slide$g */
    private interface InterfaceC1186g {
        /* renamed from: a */
        float mo6868a(ViewGroup viewGroup, View view);

        /* renamed from: b */
        float mo6867b(ViewGroup viewGroup, View view);
    }

    /* renamed from: androidx.transition.Slide$h */
    private static abstract class AbstractC1187h implements InterfaceC1186g {
        private AbstractC1187h() {
        }

        /* synthetic */ AbstractC1187h(C1180a c1180a) {
            this();
        }

        @Override // androidx.transition.Slide.InterfaceC1186g
        /* renamed from: a */
        public float mo6868a(ViewGroup viewGroup, View view) {
            return view.getTranslationY();
        }
    }

    /* renamed from: androidx.transition.Slide$i */
    private static abstract class AbstractC1188i implements InterfaceC1186g {
        private AbstractC1188i() {
        }

        /* synthetic */ AbstractC1188i(C1180a c1180a) {
            this();
        }

        @Override // androidx.transition.Slide.InterfaceC1186g
        /* renamed from: b */
        public float mo6867b(ViewGroup viewGroup, View view) {
            return view.getTranslationX();
        }
    }

    public Slide() {
        this.f5444P = f5443Y;
        this.f5445Q = 80;
        m6866q0(80);
    }

    @SuppressLint({"RestrictedApi"})
    public Slide(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5444P = f5443Y;
        this.f5445Q = 80;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1225p.f5579h);
        int m3032g = C0523n.m3032g(obtainStyledAttributes, (XmlPullParser) attributeSet, "slideEdge", 0, 80);
        obtainStyledAttributes.recycle();
        m6866q0(m3032g);
    }

    /* renamed from: i0 */
    private void m6865i0(C1229t c1229t) {
        int[] iArr = new int[2];
        c1229t.f5597b.getLocationOnScreen(iArr);
        c1229t.f5596a.put("android:slide:screenPosition", iArr);
    }

    @Override // androidx.transition.Visibility, androidx.transition.Transition
    /* renamed from: i */
    public void mo6804i(C1229t c1229t) {
        super.mo6804i(c1229t);
        m6865i0(c1229t);
    }

    @Override // androidx.transition.Visibility, androidx.transition.Transition
    /* renamed from: l */
    public void mo6806l(C1229t c1229t) {
        super.mo6806l(c1229t);
        m6865i0(c1229t);
    }

    @Override // androidx.transition.Visibility
    /* renamed from: l0 */
    public Animator mo6859l0(ViewGroup viewGroup, View view, C1229t c1229t, C1229t c1229t2) {
        if (c1229t2 == null) {
            return null;
        }
        int[] iArr = (int[]) c1229t2.f5596a.get("android:slide:screenPosition");
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        return C1231v.m7021a(view, c1229t2, iArr[0], iArr[1], this.f5444P.mo6867b(viewGroup, view), this.f5444P.mo6868a(viewGroup, view), translationX, translationY, f5436R, this);
    }

    @Override // androidx.transition.Visibility
    /* renamed from: n0 */
    public Animator mo6860n0(ViewGroup viewGroup, View view, C1229t c1229t, C1229t c1229t2) {
        if (c1229t == null) {
            return null;
        }
        int[] iArr = (int[]) c1229t.f5596a.get("android:slide:screenPosition");
        return C1231v.m7021a(view, c1229t, iArr[0], iArr[1], view.getTranslationX(), view.getTranslationY(), this.f5444P.mo6867b(viewGroup, view), this.f5444P.mo6868a(viewGroup, view), f5437S, this);
    }

    /* renamed from: q0 */
    public void m6866q0(int i6) {
        InterfaceC1186g interfaceC1186g;
        if (i6 == 3) {
            interfaceC1186g = f5438T;
        } else if (i6 == 5) {
            interfaceC1186g = f5441W;
        } else if (i6 == 48) {
            interfaceC1186g = f5440V;
        } else if (i6 == 80) {
            interfaceC1186g = f5443Y;
        } else if (i6 == 8388611) {
            interfaceC1186g = f5439U;
        } else {
            if (i6 != 8388613) {
                throw new IllegalArgumentException("Invalid slide direction");
            }
            interfaceC1186g = f5442X;
        }
        this.f5444P = interfaceC1186g;
        this.f5445Q = i6;
        C3340f c3340f = new C3340f();
        c3340f.m16836j(i6);
        mo6904e0(c3340f);
    }
}
