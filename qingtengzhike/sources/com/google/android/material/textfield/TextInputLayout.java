package com.google.android.material.textfield;

import android.R;
import android.animation.ValueAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.view.accessibility.AccessibilityEvent;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.C0285g;
import androidx.appcompat.widget.C0327q1;
import androidx.core.content.C0502a;
import androidx.core.graphics.drawable.C0537a;
import androidx.core.text.C0597a;
import androidx.core.view.C0623a;
import androidx.core.view.C0664b1;
import androidx.core.view.C0767u;
import androidx.core.widget.C0828t;
import androidx.customview.view.AbsSavedState;
import androidx.transition.C1227r;
import androidx.transition.Fade;
import com.google.android.material.internal.C1691b;
import com.google.android.material.internal.C1695d;
import com.google.android.material.internal.C1698e0;
import com.google.android.material.internal.CheckableImageButton;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p004a3.C0014d;
import p022d.C2348a;
import p026d3.C2365h;
import p026d3.C2370m;
import p088m2.C2969c;
import p088m2.C2971e;
import p088m2.C2973g;
import p088m2.C2977k;
import p088m2.C2978l;
import p095n2.C3008b;
import p128s2.C3322a;
import p164y2.C3488a;

/* loaded from: classes.dex */
public class TextInputLayout extends LinearLayout {

    /* renamed from: C0 */
    private static final int f8762C0 = C2978l.Widget_Design_TextInputLayout;

    /* renamed from: D0 */
    private static final int[][] f8763D0 = {new int[]{R.attr.state_pressed}, new int[0]};

    /* renamed from: A */
    private Fade f8764A;

    /* renamed from: A0 */
    private boolean f8765A0;

    /* renamed from: B */
    private Fade f8766B;

    /* renamed from: B0 */
    private boolean f8767B0;

    /* renamed from: C */
    private ColorStateList f8768C;

    /* renamed from: D */
    private ColorStateList f8769D;

    /* renamed from: E */
    private boolean f8770E;

    /* renamed from: F */
    private CharSequence f8771F;

    /* renamed from: G */
    private boolean f8772G;

    /* renamed from: H */
    private C2365h f8773H;

    /* renamed from: I */
    private C2365h f8774I;

    /* renamed from: J */
    private StateListDrawable f8775J;

    /* renamed from: K */
    private boolean f8776K;

    /* renamed from: L */
    private C2365h f8777L;

    /* renamed from: M */
    private C2365h f8778M;

    /* renamed from: N */
    private C2370m f8779N;

    /* renamed from: O */
    private boolean f8780O;

    /* renamed from: P */
    private final int f8781P;

    /* renamed from: Q */
    private int f8782Q;

    /* renamed from: R */
    private int f8783R;

    /* renamed from: S */
    private int f8784S;

    /* renamed from: T */
    private int f8785T;

    /* renamed from: U */
    private int f8786U;

    /* renamed from: V */
    private int f8787V;

    /* renamed from: W */
    private int f8788W;

    /* renamed from: a0 */
    private final Rect f8789a0;

    /* renamed from: b0 */
    private final Rect f8790b0;

    /* renamed from: c */
    private final FrameLayout f8791c;

    /* renamed from: c0 */
    private final RectF f8792c0;

    /* renamed from: d0 */
    private Typeface f8793d0;

    /* renamed from: e0 */
    private Drawable f8794e0;

    /* renamed from: f */
    private final C1870z f8795f;

    /* renamed from: f0 */
    private int f8796f0;

    /* renamed from: g */
    private final C1863s f8797g;

    /* renamed from: g0 */
    private final LinkedHashSet<InterfaceC1836g> f8798g0;

    /* renamed from: h */
    EditText f8799h;

    /* renamed from: h0 */
    private Drawable f8800h0;

    /* renamed from: i */
    private CharSequence f8801i;

    /* renamed from: i0 */
    private int f8802i0;

    /* renamed from: j */
    private int f8803j;

    /* renamed from: j0 */
    private Drawable f8804j0;

    /* renamed from: k */
    private int f8805k;

    /* renamed from: k0 */
    private ColorStateList f8806k0;

    /* renamed from: l */
    private int f8807l;

    /* renamed from: l0 */
    private ColorStateList f8808l0;

    /* renamed from: m */
    private int f8809m;

    /* renamed from: m0 */
    private int f8810m0;

    /* renamed from: n */
    private final C1866v f8811n;

    /* renamed from: n0 */
    private int f8812n0;

    /* renamed from: o */
    boolean f8813o;

    /* renamed from: o0 */
    private int f8814o0;

    /* renamed from: p */
    private int f8815p;

    /* renamed from: p0 */
    private ColorStateList f8816p0;

    /* renamed from: q */
    private boolean f8817q;

    /* renamed from: q0 */
    private int f8818q0;

    /* renamed from: r */
    private InterfaceC1835f f8819r;

    /* renamed from: r0 */
    private int f8820r0;

    /* renamed from: s */
    private TextView f8821s;

    /* renamed from: s0 */
    private int f8822s0;

    /* renamed from: t */
    private int f8823t;

    /* renamed from: t0 */
    private int f8824t0;

    /* renamed from: u */
    private int f8825u;

    /* renamed from: u0 */
    private int f8826u0;

    /* renamed from: v */
    private CharSequence f8827v;

    /* renamed from: v0 */
    private boolean f8828v0;

    /* renamed from: w */
    private boolean f8829w;

    /* renamed from: w0 */
    final C1691b f8830w0;

    /* renamed from: x */
    private TextView f8831x;

    /* renamed from: x0 */
    private boolean f8832x0;

    /* renamed from: y */
    private ColorStateList f8833y;

    /* renamed from: y0 */
    private boolean f8834y0;

    /* renamed from: z */
    private int f8835z;

    /* renamed from: z0 */
    private ValueAnimator f8836z0;

    static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C1829a();

        /* renamed from: g */
        CharSequence f8837g;

        /* renamed from: h */
        boolean f8838h;

        /* renamed from: com.google.android.material.textfield.TextInputLayout$SavedState$a */
        class C1829a implements Parcelable.ClassLoaderCreator<SavedState> {
            C1829a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i6) {
                return new SavedState[i6];
            }
        }

        SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f8837g = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f8838h = parcel.readInt() == 1;
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "TextInputLayout.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " error=" + ((Object) this.f8837g) + "}";
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i6) {
            super.writeToParcel(parcel, i6);
            TextUtils.writeToParcel(this.f8837g, parcel, i6);
            parcel.writeInt(this.f8838h ? 1 : 0);
        }
    }

    /* renamed from: com.google.android.material.textfield.TextInputLayout$a */
    class C1830a implements TextWatcher {
        C1830a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            TextInputLayout.this.m10667q0(!r0.f8767B0);
            TextInputLayout textInputLayout = TextInputLayout.this;
            if (textInputLayout.f8813o) {
                textInputLayout.m10662h0(editable);
            }
            if (TextInputLayout.this.f8829w) {
                TextInputLayout.this.m10646u0(editable);
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
        }
    }

    /* renamed from: com.google.android.material.textfield.TextInputLayout$b */
    class RunnableC1831b implements Runnable {
        RunnableC1831b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TextInputLayout.this.f8797g.m10795h();
        }
    }

    /* renamed from: com.google.android.material.textfield.TextInputLayout$c */
    class RunnableC1832c implements Runnable {
        RunnableC1832c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TextInputLayout.this.f8799h.requestLayout();
        }
    }

    /* renamed from: com.google.android.material.textfield.TextInputLayout$d */
    class C1833d implements ValueAnimator.AnimatorUpdateListener {
        C1833d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            TextInputLayout.this.f8830w0.m9770y0(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    /* renamed from: com.google.android.material.textfield.TextInputLayout$e */
    public static class C1834e extends C0623a {

        /* renamed from: d */
        private final TextInputLayout f8843d;

        public C1834e(TextInputLayout textInputLayout) {
            this.f8843d = textInputLayout;
        }

        /* JADX WARN: Code restructure failed: missing block: B:45:0x008c, code lost:
        
            if (r3 != null) goto L26;
         */
        @Override // androidx.core.view.C0623a
        /* renamed from: g */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void mo3371g(android.view.View r14, androidx.core.view.accessibility.C0634c0 r15) {
            /*
                r13 = this;
                super.mo3371g(r14, r15)
                com.google.android.material.textfield.TextInputLayout r0 = r13.f8843d
                android.widget.EditText r0 = r0.getEditText()
                if (r0 == 0) goto L10
                android.text.Editable r0 = r0.getText()
                goto L11
            L10:
                r0 = 0
            L11:
                com.google.android.material.textfield.TextInputLayout r1 = r13.f8843d
                java.lang.CharSequence r1 = r1.getHint()
                com.google.android.material.textfield.TextInputLayout r2 = r13.f8843d
                java.lang.CharSequence r2 = r2.getError()
                com.google.android.material.textfield.TextInputLayout r3 = r13.f8843d
                java.lang.CharSequence r3 = r3.getPlaceholderText()
                com.google.android.material.textfield.TextInputLayout r4 = r13.f8843d
                int r4 = r4.getCounterMaxLength()
                com.google.android.material.textfield.TextInputLayout r5 = r13.f8843d
                java.lang.CharSequence r5 = r5.getCounterOverflowDescription()
                boolean r6 = android.text.TextUtils.isEmpty(r0)
                r7 = 1
                r6 = r6 ^ r7
                boolean r8 = android.text.TextUtils.isEmpty(r1)
                r8 = r8 ^ r7
                com.google.android.material.textfield.TextInputLayout r9 = r13.f8843d
                boolean r9 = r9.m10656O()
                r9 = r9 ^ r7
                boolean r10 = android.text.TextUtils.isEmpty(r2)
                r10 = r10 ^ r7
                if (r10 != 0) goto L51
                boolean r11 = android.text.TextUtils.isEmpty(r5)
                if (r11 != 0) goto L4f
                goto L51
            L4f:
                r11 = 0
                goto L52
            L51:
                r11 = 1
            L52:
                if (r8 == 0) goto L59
                java.lang.String r1 = r1.toString()
                goto L5b
            L59:
                java.lang.String r1 = ""
            L5b:
                com.google.android.material.textfield.TextInputLayout r8 = r13.f8843d
                com.google.android.material.textfield.z r8 = com.google.android.material.textfield.TextInputLayout.m10622f(r8)
                r8.m10913z(r15)
                java.lang.String r8 = ", "
                if (r6 == 0) goto L6c
                r15.m3430E0(r0)
                goto L91
            L6c:
                boolean r12 = android.text.TextUtils.isEmpty(r1)
                if (r12 != 0) goto L8c
                r15.m3430E0(r1)
                if (r9 == 0) goto L91
                if (r3 == 0) goto L91
                java.lang.StringBuilder r9 = new java.lang.StringBuilder
                r9.<init>()
                r9.append(r1)
                r9.append(r8)
                r9.append(r3)
                java.lang.String r3 = r9.toString()
                goto L8e
            L8c:
                if (r3 == 0) goto L91
            L8e:
                r15.m3430E0(r3)
            L91:
                boolean r3 = android.text.TextUtils.isEmpty(r1)
                if (r3 != 0) goto Lbd
                int r3 = android.os.Build.VERSION.SDK_INT
                r9 = 26
                if (r3 < r9) goto La1
                r15.m3470m0(r1)
                goto Lb8
            La1:
                if (r6 == 0) goto Lb5
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                r3.<init>()
                r3.append(r0)
                r3.append(r8)
                r3.append(r1)
                java.lang.String r1 = r3.toString()
            Lb5:
                r15.m3430E0(r1)
            Lb8:
                r1 = r6 ^ 1
                r15.m3422A0(r1)
            Lbd:
                if (r0 == 0) goto Lc6
                int r0 = r0.length()
                if (r0 != r4) goto Lc6
                goto Lc7
            Lc6:
                r4 = -1
            Lc7:
                r15.m3476p0(r4)
                if (r11 == 0) goto Ld3
                if (r10 == 0) goto Lcf
                goto Ld0
            Lcf:
                r2 = r5
            Ld0:
                r15.m3464i0(r2)
            Ld3:
                com.google.android.material.textfield.TextInputLayout r0 = r13.f8843d
                com.google.android.material.textfield.v r0 = com.google.android.material.textfield.TextInputLayout.m10624g(r0)
                android.view.View r0 = r0.m10877t()
                if (r0 == 0) goto Le2
                r15.m3472n0(r0)
            Le2:
                com.google.android.material.textfield.TextInputLayout r0 = r13.f8843d
                com.google.android.material.textfield.s r0 = com.google.android.material.textfield.TextInputLayout.m10620e(r0)
                com.google.android.material.textfield.t r0 = r0.m10803m()
                r0.mo10742o(r14, r15)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.C1834e.mo3371g(android.view.View, androidx.core.view.accessibility.c0):void");
        }

        @Override // androidx.core.view.C0623a
        /* renamed from: h */
        public void mo3372h(View view, AccessibilityEvent accessibilityEvent) {
            super.mo3372h(view, accessibilityEvent);
            this.f8843d.f8797g.m10803m().mo10743p(view, accessibilityEvent);
        }
    }

    /* renamed from: com.google.android.material.textfield.TextInputLayout$f */
    public interface InterfaceC1835f {
        /* renamed from: a */
        int mo10672a(Editable editable);
    }

    /* renamed from: com.google.android.material.textfield.TextInputLayout$g */
    public interface InterfaceC1836g {
        /* renamed from: a */
        void mo10673a(TextInputLayout textInputLayout);
    }

    /* renamed from: com.google.android.material.textfield.TextInputLayout$h */
    public interface InterfaceC1837h {
        /* renamed from: a */
        void m10674a(TextInputLayout textInputLayout, int i6);
    }

    public TextInputLayout(Context context) {
        this(context, null);
    }

    public TextInputLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2969c.textInputStyle);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v45 */
    /* JADX WARN: Type inference failed for: r3v46, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v66 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public TextInputLayout(android.content.Context r21, android.util.AttributeSet r22, int r23) {
        /*
            Method dump skipped, instructions count: 882
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    /* renamed from: A */
    private boolean m10594A() {
        return this.f8770E && !TextUtils.isEmpty(this.f8771F) && (this.f8773H instanceof C1852h);
    }

    /* renamed from: B */
    private void m10595B() {
        Iterator<InterfaceC1836g> it = this.f8798g0.iterator();
        while (it.hasNext()) {
            it.next().mo10673a(this);
        }
    }

    /* renamed from: C */
    private void m10596C(Canvas canvas) {
        C2365h c2365h;
        if (this.f8778M == null || (c2365h = this.f8777L) == null) {
            return;
        }
        c2365h.draw(canvas);
        if (this.f8799h.isFocused()) {
            Rect bounds = this.f8778M.getBounds();
            Rect bounds2 = this.f8777L.getBounds();
            float m9722F = this.f8830w0.m9722F();
            int centerX = bounds2.centerX();
            bounds.left = C3008b.m15246c(centerX, bounds2.left, m9722F);
            bounds.right = C3008b.m15246c(centerX, bounds2.right, m9722F);
            this.f8778M.draw(canvas);
        }
    }

    /* renamed from: D */
    private void m10597D(Canvas canvas) {
        if (this.f8770E) {
            this.f8830w0.m9752l(canvas);
        }
    }

    /* renamed from: E */
    private void m10598E(boolean z5) {
        ValueAnimator valueAnimator = this.f8836z0;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f8836z0.cancel();
        }
        if (z5 && this.f8834y0) {
            m10663k(0.0f);
        } else {
            this.f8830w0.m9770y0(0.0f);
        }
        if (m10594A() && ((C1852h) this.f8773H).m10707r0()) {
            m10650x();
        }
        this.f8828v0 = true;
        m10604K();
        this.f8795f.m10898k(true);
        this.f8797g.m10770G(true);
    }

    /* renamed from: F */
    private C2365h m10599F(boolean z5) {
        float dimensionPixelOffset = getResources().getDimensionPixelOffset(C2971e.mtrl_shape_corner_size_small_component);
        float f6 = z5 ? dimensionPixelOffset : 0.0f;
        EditText editText = this.f8799h;
        float popupElevation = editText instanceof MaterialAutoCompleteTextView ? ((MaterialAutoCompleteTextView) editText).getPopupElevation() : getResources().getDimensionPixelOffset(C2971e.m3_comp_outlined_autocomplete_menu_container_elevation);
        int dimensionPixelOffset2 = getResources().getDimensionPixelOffset(C2971e.mtrl_exposed_dropdown_menu_popup_vertical_padding);
        C2370m m12863m = C2370m.m12815a().m12857E(f6).m12861I(f6).m12871v(dimensionPixelOffset).m12875z(dimensionPixelOffset).m12863m();
        C2365h m12756m = C2365h.m12756m(getContext(), popupElevation);
        m12756m.setShapeAppearanceModel(m12863m);
        m12756m.m12785d0(0, dimensionPixelOffset2, 0, dimensionPixelOffset2);
        return m12756m;
    }

    /* renamed from: G */
    private static Drawable m10600G(C2365h c2365h, int i6, int i7, int[][] iArr) {
        return new RippleDrawable(new ColorStateList(iArr, new int[]{C3322a.m16675j(i7, i6, 0.1f), i6}), c2365h, c2365h);
    }

    /* renamed from: H */
    private int m10601H(int i6, boolean z5) {
        int compoundPaddingLeft = i6 + this.f8799h.getCompoundPaddingLeft();
        return (getPrefixText() == null || z5) ? compoundPaddingLeft : (compoundPaddingLeft - getPrefixTextView().getMeasuredWidth()) + getPrefixTextView().getPaddingLeft();
    }

    /* renamed from: I */
    private int m10602I(int i6, boolean z5) {
        int compoundPaddingRight = i6 - this.f8799h.getCompoundPaddingRight();
        return (getPrefixText() == null || !z5) ? compoundPaddingRight : compoundPaddingRight + (getPrefixTextView().getMeasuredWidth() - getPrefixTextView().getPaddingRight());
    }

    /* renamed from: J */
    private static Drawable m10603J(Context context, C2365h c2365h, int i6, int[][] iArr) {
        int m16668c = C3322a.m16668c(context, C2969c.colorSurface, "TextInputLayout");
        C2365h c2365h2 = new C2365h(c2365h.m12768E());
        int m16675j = C3322a.m16675j(i6, m16668c, 0.1f);
        c2365h2.m12783b0(new ColorStateList(iArr, new int[]{m16675j, 0}));
        c2365h2.setTint(m16668c);
        ColorStateList colorStateList = new ColorStateList(iArr, new int[]{m16675j, m16668c});
        C2365h c2365h3 = new C2365h(c2365h.m12768E());
        c2365h3.setTint(-1);
        return new LayerDrawable(new Drawable[]{new RippleDrawable(colorStateList, c2365h2, c2365h3), c2365h});
    }

    /* renamed from: K */
    private void m10604K() {
        TextView textView = this.f8831x;
        if (textView == null || !this.f8829w) {
            return;
        }
        textView.setText((CharSequence) null);
        C1227r.m7012a(this.f8791c, this.f8766B);
        this.f8831x.setVisibility(4);
    }

    /* renamed from: Q */
    private boolean m10605Q() {
        return this.f8782Q == 1 && this.f8799h.getMinLines() <= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: R */
    public static /* synthetic */ int m10606R(Editable editable) {
        if (editable != null) {
            return editable.length();
        }
        return 0;
    }

    /* renamed from: S */
    private void m10607S() {
        m10634o();
        m10666n0();
        m10668w0();
        m10621e0();
        m10628j();
        if (this.f8782Q != 0) {
            m10637p0();
        }
        m10612Y();
    }

    /* renamed from: T */
    private void m10608T() {
        if (m10594A()) {
            RectF rectF = this.f8792c0;
            this.f8830w0.m9755o(rectF, this.f8799h.getWidth(), this.f8799h.getGravity());
            if (rectF.width() <= 0.0f || rectF.height() <= 0.0f) {
                return;
            }
            m10633n(rectF);
            rectF.offset(-getPaddingLeft(), ((-getPaddingTop()) - (rectF.height() / 2.0f)) + this.f8784S);
            ((C1852h) this.f8773H).m10710u0(rectF);
        }
    }

    /* renamed from: U */
    private void m10609U() {
        if (!m10594A() || this.f8828v0) {
            return;
        }
        m10650x();
        m10608T();
    }

    /* renamed from: V */
    private static void m10610V(ViewGroup viewGroup, boolean z5) {
        int childCount = viewGroup.getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = viewGroup.getChildAt(i6);
            childAt.setEnabled(z5);
            if (childAt instanceof ViewGroup) {
                m10610V((ViewGroup) childAt, z5);
            }
        }
    }

    /* renamed from: X */
    private void m10611X() {
        TextView textView = this.f8831x;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    /* renamed from: Y */
    private void m10612Y() {
        Drawable orCreateFilledDropDownMenuBackground;
        EditText editText = this.f8799h;
        if (editText instanceof AutoCompleteTextView) {
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText;
            if (autoCompleteTextView.getDropDownBackground() == null) {
                int i6 = this.f8782Q;
                if (i6 == 2) {
                    orCreateFilledDropDownMenuBackground = getOrCreateOutlinedDropDownMenuBackground();
                } else if (i6 != 1) {
                    return;
                } else {
                    orCreateFilledDropDownMenuBackground = getOrCreateFilledDropDownMenuBackground();
                }
                autoCompleteTextView.setDropDownBackgroundDrawable(orCreateFilledDropDownMenuBackground);
            }
        }
    }

    /* renamed from: b0 */
    private boolean m10615b0() {
        return (this.f8797g.m10769F() || ((this.f8797g.m10821z() && m10653L()) || this.f8797g.m10817w() != null)) && this.f8797g.getMeasuredWidth() > 0;
    }

    /* renamed from: c0 */
    private boolean m10617c0() {
        return (getStartIconDrawable() != null || (getPrefixText() != null && getPrefixTextView().getVisibility() == 0)) && this.f8795f.getMeasuredWidth() > 0;
    }

    /* renamed from: d0 */
    private void m10619d0() {
        if (this.f8831x == null || !this.f8829w || TextUtils.isEmpty(this.f8827v)) {
            return;
        }
        this.f8831x.setText(this.f8827v);
        C1227r.m7012a(this.f8791c, this.f8764A);
        this.f8831x.setVisibility(0);
        this.f8831x.bringToFront();
        announceForAccessibility(this.f8827v);
    }

    /* renamed from: e0 */
    private void m10621e0() {
        Resources resources;
        int i6;
        if (this.f8782Q == 1) {
            if (C0014d.m111j(getContext())) {
                resources = getResources();
                i6 = C2971e.material_font_2_0_box_collapsed_padding_top;
            } else {
                if (!C0014d.m110i(getContext())) {
                    return;
                }
                resources = getResources();
                i6 = C2971e.material_font_1_3_box_collapsed_padding_top;
            }
            this.f8783R = resources.getDimensionPixelSize(i6);
        }
    }

    /* renamed from: f0 */
    private void m10623f0(Rect rect) {
        C2365h c2365h = this.f8777L;
        if (c2365h != null) {
            int i6 = rect.bottom;
            c2365h.setBounds(rect.left, i6 - this.f8785T, rect.right, i6);
        }
        C2365h c2365h2 = this.f8778M;
        if (c2365h2 != null) {
            int i7 = rect.bottom;
            c2365h2.setBounds(rect.left, i7 - this.f8786U, rect.right, i7);
        }
    }

    /* renamed from: g0 */
    private void m10625g0() {
        if (this.f8821s != null) {
            EditText editText = this.f8799h;
            m10662h0(editText == null ? null : editText.getText());
        }
    }

    private Drawable getEditTextBoxBackground() {
        EditText editText = this.f8799h;
        if (!(editText instanceof AutoCompleteTextView) || C1862r.m10745a(editText)) {
            return this.f8773H;
        }
        int m16669d = C3322a.m16669d(this.f8799h, C2969c.colorControlHighlight);
        int i6 = this.f8782Q;
        if (i6 == 2) {
            return m10603J(getContext(), this.f8773H, m16669d, f8763D0);
        }
        if (i6 == 1) {
            return m10600G(this.f8773H, this.f8788W, m16669d, f8763D0);
        }
        return null;
    }

    private Drawable getOrCreateFilledDropDownMenuBackground() {
        if (this.f8775J == null) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            this.f8775J = stateListDrawable;
            stateListDrawable.addState(new int[]{R.attr.state_above_anchor}, getOrCreateOutlinedDropDownMenuBackground());
            this.f8775J.addState(new int[0], m10599F(false));
        }
        return this.f8775J;
    }

    private Drawable getOrCreateOutlinedDropDownMenuBackground() {
        if (this.f8774I == null) {
            this.f8774I = m10599F(true);
        }
        return this.f8774I;
    }

    /* renamed from: i */
    private void m10626i() {
        TextView textView = this.f8831x;
        if (textView != null) {
            this.f8791c.addView(textView);
            this.f8831x.setVisibility(0);
        }
    }

    /* renamed from: i0 */
    private static void m10627i0(Context context, TextView textView, int i6, int i7, boolean z5) {
        textView.setContentDescription(context.getString(z5 ? C2977k.character_counter_overflowed_content_description : C2977k.character_counter_content_description, Integer.valueOf(i6), Integer.valueOf(i7)));
    }

    /* renamed from: j */
    private void m10628j() {
        EditText editText;
        int m3567J;
        int dimensionPixelSize;
        int m3565I;
        Resources resources;
        int i6;
        if (this.f8799h == null || this.f8782Q != 1) {
            return;
        }
        if (C0014d.m111j(getContext())) {
            editText = this.f8799h;
            m3567J = C0664b1.m3567J(editText);
            dimensionPixelSize = getResources().getDimensionPixelSize(C2971e.material_filled_edittext_font_2_0_padding_top);
            m3565I = C0664b1.m3565I(this.f8799h);
            resources = getResources();
            i6 = C2971e.material_filled_edittext_font_2_0_padding_bottom;
        } else {
            if (!C0014d.m110i(getContext())) {
                return;
            }
            editText = this.f8799h;
            m3567J = C0664b1.m3567J(editText);
            dimensionPixelSize = getResources().getDimensionPixelSize(C2971e.material_filled_edittext_font_1_3_padding_top);
            m3565I = C0664b1.m3565I(this.f8799h);
            resources = getResources();
            i6 = C2971e.material_filled_edittext_font_1_3_padding_bottom;
        }
        C0664b1.m3570K0(editText, m3567J, dimensionPixelSize, m3565I, resources.getDimensionPixelSize(i6));
    }

    /* renamed from: j0 */
    private void m10629j0() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        TextView textView = this.f8821s;
        if (textView != null) {
            m10659Z(textView, this.f8817q ? this.f8823t : this.f8825u);
            if (!this.f8817q && (colorStateList2 = this.f8768C) != null) {
                this.f8821s.setTextColor(colorStateList2);
            }
            if (!this.f8817q || (colorStateList = this.f8769D) == null) {
                return;
            }
            this.f8821s.setTextColor(colorStateList);
        }
    }

    @TargetApi(29)
    /* renamed from: k0 */
    private void m10630k0(boolean z5) {
        Drawable textCursorDrawable;
        Drawable textCursorDrawable2;
        ColorStateList m16672g = C3322a.m16672g(getContext(), C2969c.colorControlActivated);
        EditText editText = this.f8799h;
        if (editText != null) {
            textCursorDrawable = editText.getTextCursorDrawable();
            if (textCursorDrawable == null || m16672g == null) {
                return;
            }
            textCursorDrawable2 = this.f8799h.getTextCursorDrawable();
            if (z5) {
                ColorStateList colorStateList = this.f8816p0;
                if (colorStateList == null) {
                    colorStateList = ColorStateList.valueOf(this.f8787V);
                }
                m16672g = colorStateList;
            }
            C0537a.m3111o(textCursorDrawable2, m16672g);
        }
    }

    /* renamed from: l */
    private void m10631l() {
        C2365h c2365h = this.f8773H;
        if (c2365h == null) {
            return;
        }
        C2370m m12768E = c2365h.m12768E();
        C2370m c2370m = this.f8779N;
        if (m12768E != c2370m) {
            this.f8773H.setShapeAppearanceModel(c2370m);
        }
        if (m10647v()) {
            this.f8773H.m12792j0(this.f8784S, this.f8787V);
        }
        int m10636p = m10636p();
        this.f8788W = m10636p;
        this.f8773H.m12783b0(ColorStateList.valueOf(m10636p));
        m10632m();
        m10666n0();
    }

    /* renamed from: m */
    private void m10632m() {
        if (this.f8777L == null || this.f8778M == null) {
            return;
        }
        if (m10649w()) {
            this.f8777L.m12783b0(ColorStateList.valueOf(this.f8799h.isFocused() ? this.f8810m0 : this.f8787V));
            this.f8778M.m12783b0(ColorStateList.valueOf(this.f8787V));
        }
        invalidate();
    }

    /* renamed from: n */
    private void m10633n(RectF rectF) {
        float f6 = rectF.left;
        int i6 = this.f8781P;
        rectF.left = f6 - i6;
        rectF.right += i6;
    }

    /* renamed from: o */
    private void m10634o() {
        int i6 = this.f8782Q;
        if (i6 == 0) {
            this.f8773H = null;
        } else if (i6 == 1) {
            this.f8773H = new C2365h(this.f8779N);
            this.f8777L = new C2365h();
            this.f8778M = new C2365h();
            return;
        } else {
            if (i6 != 2) {
                throw new IllegalArgumentException(this.f8782Q + " is illegal; only @BoxBackgroundMode constants are supported.");
            }
            this.f8773H = (!this.f8770E || (this.f8773H instanceof C1852h)) ? new C2365h(this.f8779N) : C1852h.m10706q0(this.f8779N);
        }
        this.f8777L = null;
        this.f8778M = null;
    }

    /* renamed from: o0 */
    private boolean m10635o0() {
        int max;
        if (this.f8799h == null || this.f8799h.getMeasuredHeight() >= (max = Math.max(this.f8797g.getMeasuredHeight(), this.f8795f.getMeasuredHeight()))) {
            return false;
        }
        this.f8799h.setMinimumHeight(max);
        return true;
    }

    /* renamed from: p */
    private int m10636p() {
        return this.f8782Q == 1 ? C3322a.m16674i(C3322a.m16670e(this, C2969c.colorSurface, 0), this.f8788W) : this.f8788W;
    }

    /* renamed from: p0 */
    private void m10637p0() {
        if (this.f8782Q != 1) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f8791c.getLayoutParams();
            int m10645u = m10645u();
            if (m10645u != layoutParams.topMargin) {
                layoutParams.topMargin = m10645u;
                this.f8791c.requestLayout();
            }
        }
    }

    /* renamed from: q */
    private Rect m10638q(Rect rect) {
        int i6;
        int i7;
        if (this.f8799h == null) {
            throw new IllegalStateException();
        }
        Rect rect2 = this.f8790b0;
        boolean m9806n = C1698e0.m9806n(this);
        rect2.bottom = rect.bottom;
        int i8 = this.f8782Q;
        if (i8 == 1) {
            rect2.left = m10601H(rect.left, m9806n);
            i6 = rect.top + this.f8783R;
        } else {
            if (i8 == 2) {
                rect2.left = rect.left + this.f8799h.getPaddingLeft();
                rect2.top = rect.top - m10645u();
                i7 = rect.right - this.f8799h.getPaddingRight();
                rect2.right = i7;
                return rect2;
            }
            rect2.left = m10601H(rect.left, m9806n);
            i6 = getPaddingTop();
        }
        rect2.top = i6;
        i7 = m10602I(rect.right, m9806n);
        rect2.right = i7;
        return rect2;
    }

    /* renamed from: r */
    private int m10639r(Rect rect, Rect rect2, float f6) {
        return m10605Q() ? (int) (rect2.top + f6) : rect.bottom - this.f8799h.getCompoundPaddingBottom();
    }

    /* renamed from: r0 */
    private void m10640r0(boolean z5, boolean z6) {
        ColorStateList colorStateList;
        TextView textView;
        C1691b c1691b;
        ColorStateList textColors;
        boolean isEnabled = isEnabled();
        EditText editText = this.f8799h;
        boolean z7 = (editText == null || TextUtils.isEmpty(editText.getText())) ? false : true;
        EditText editText2 = this.f8799h;
        boolean z8 = editText2 != null && editText2.hasFocus();
        ColorStateList colorStateList2 = this.f8806k0;
        if (colorStateList2 != null) {
            this.f8830w0.m9745d0(colorStateList2);
        }
        if (isEnabled) {
            if (m10660a0()) {
                this.f8830w0.m9745d0(this.f8811n.m10875r());
            } else if (this.f8817q && (textView = this.f8821s) != null) {
                c1691b = this.f8830w0;
                textColors = textView.getTextColors();
            } else if (z8 && (colorStateList = this.f8808l0) != null) {
                this.f8830w0.m9749i0(colorStateList);
            }
            if (z7 && this.f8832x0 && (!isEnabled() || !z8)) {
                if (z6 || !this.f8828v0) {
                    m10598E(z5);
                    return;
                }
                return;
            }
            if (!z6 || this.f8828v0) {
                m10651y(z5);
            }
            return;
        }
        ColorStateList colorStateList3 = this.f8806k0;
        int colorForState = colorStateList3 != null ? colorStateList3.getColorForState(new int[]{-16842910}, this.f8826u0) : this.f8826u0;
        c1691b = this.f8830w0;
        textColors = ColorStateList.valueOf(colorForState);
        c1691b.m9745d0(textColors);
        if (z7) {
        }
        if (z6) {
        }
        m10651y(z5);
    }

    /* renamed from: s */
    private int m10641s(Rect rect, float f6) {
        return m10605Q() ? (int) (rect.centerY() - (f6 / 2.0f)) : rect.top + this.f8799h.getCompoundPaddingTop();
    }

    /* renamed from: s0 */
    private void m10642s0() {
        EditText editText;
        if (this.f8831x == null || (editText = this.f8799h) == null) {
            return;
        }
        this.f8831x.setGravity(editText.getGravity());
        this.f8831x.setPadding(this.f8799h.getCompoundPaddingLeft(), this.f8799h.getCompoundPaddingTop(), this.f8799h.getCompoundPaddingRight(), this.f8799h.getCompoundPaddingBottom());
    }

    private void setEditText(EditText editText) {
        if (this.f8799h != null) {
            throw new IllegalArgumentException("We already have an EditText, can only have one");
        }
        if (getEndIconMode() != 3 && !(editText instanceof TextInputEditText)) {
            Log.i("TextInputLayout", "EditText added is not a TextInputEditText. Please switch to using that class instead.");
        }
        this.f8799h = editText;
        int i6 = this.f8803j;
        if (i6 != -1) {
            setMinEms(i6);
        } else {
            setMinWidth(this.f8807l);
        }
        int i7 = this.f8805k;
        if (i7 != -1) {
            setMaxEms(i7);
        } else {
            setMaxWidth(this.f8809m);
        }
        this.f8776K = false;
        m10607S();
        setTextInputAccessibilityDelegate(new C1834e(this));
        this.f8830w0.m9738N0(this.f8799h.getTypeface());
        this.f8830w0.m9767v0(this.f8799h.getTextSize());
        this.f8830w0.m9760q0(this.f8799h.getLetterSpacing());
        int gravity = this.f8799h.getGravity();
        this.f8830w0.m9750j0((gravity & (-113)) | 48);
        this.f8830w0.m9765u0(gravity);
        this.f8799h.addTextChangedListener(new C1830a());
        if (this.f8806k0 == null) {
            this.f8806k0 = this.f8799h.getHintTextColors();
        }
        if (this.f8770E) {
            if (TextUtils.isEmpty(this.f8771F)) {
                CharSequence hint = this.f8799h.getHint();
                this.f8801i = hint;
                setHint(hint);
                this.f8799h.setHint((CharSequence) null);
            }
            this.f8772G = true;
        }
        if (this.f8821s != null) {
            m10662h0(this.f8799h.getText());
        }
        m10665m0();
        this.f8811n.m10868f();
        this.f8795f.bringToFront();
        this.f8797g.bringToFront();
        m10595B();
        this.f8797g.m10818w0();
        if (!isEnabled()) {
            editText.setEnabled(false);
        }
        m10640r0(false, true);
    }

    private void setHintInternal(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.f8771F)) {
            return;
        }
        this.f8771F = charSequence;
        this.f8830w0.m9733K0(charSequence);
        if (this.f8828v0) {
            return;
        }
        m10608T();
    }

    private void setPlaceholderTextEnabled(boolean z5) {
        if (this.f8829w == z5) {
            return;
        }
        if (z5) {
            m10626i();
        } else {
            m10611X();
            this.f8831x = null;
        }
        this.f8829w = z5;
    }

    /* renamed from: t */
    private Rect m10643t(Rect rect) {
        if (this.f8799h == null) {
            throw new IllegalStateException();
        }
        Rect rect2 = this.f8790b0;
        float m9717C = this.f8830w0.m9717C();
        rect2.left = rect.left + this.f8799h.getCompoundPaddingLeft();
        rect2.top = m10641s(rect, m9717C);
        rect2.right = rect.right - this.f8799h.getCompoundPaddingRight();
        rect2.bottom = m10639r(rect, rect2, m9717C);
        return rect2;
    }

    /* renamed from: t0 */
    private void m10644t0() {
        EditText editText = this.f8799h;
        m10646u0(editText == null ? null : editText.getText());
    }

    /* renamed from: u */
    private int m10645u() {
        float m9761r;
        if (!this.f8770E) {
            return 0;
        }
        int i6 = this.f8782Q;
        if (i6 == 0) {
            m9761r = this.f8830w0.m9761r();
        } else {
            if (i6 != 2) {
                return 0;
            }
            m9761r = this.f8830w0.m9761r() / 2.0f;
        }
        return (int) m9761r;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u0 */
    public void m10646u0(Editable editable) {
        if (this.f8819r.mo10672a(editable) != 0 || this.f8828v0) {
            m10604K();
        } else {
            m10619d0();
        }
    }

    /* renamed from: v */
    private boolean m10647v() {
        return this.f8782Q == 2 && m10649w();
    }

    /* renamed from: v0 */
    private void m10648v0(boolean z5, boolean z6) {
        int defaultColor = this.f8816p0.getDefaultColor();
        int colorForState = this.f8816p0.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, defaultColor);
        int colorForState2 = this.f8816p0.getColorForState(new int[]{R.attr.state_activated, R.attr.state_enabled}, defaultColor);
        if (z5) {
            this.f8787V = colorForState2;
        } else if (z6) {
            this.f8787V = colorForState;
        } else {
            this.f8787V = defaultColor;
        }
    }

    /* renamed from: w */
    private boolean m10649w() {
        return this.f8784S > -1 && this.f8787V != 0;
    }

    /* renamed from: x */
    private void m10650x() {
        if (m10594A()) {
            ((C1852h) this.f8773H).m10708s0();
        }
    }

    /* renamed from: y */
    private void m10651y(boolean z5) {
        ValueAnimator valueAnimator = this.f8836z0;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f8836z0.cancel();
        }
        if (z5 && this.f8834y0) {
            m10663k(1.0f);
        } else {
            this.f8830w0.m9770y0(1.0f);
        }
        this.f8828v0 = false;
        if (m10594A()) {
            m10608T();
        }
        m10644t0();
        this.f8795f.m10898k(false);
        this.f8797g.m10770G(false);
    }

    /* renamed from: z */
    private Fade m10652z() {
        Fade fade = new Fade();
        fade.mo6897Z(C3488a.m17280f(getContext(), C2969c.motionDurationShort2, 87));
        fade.mo6901b0(C3488a.m17281g(getContext(), C2969c.motionEasingLinearInterpolator, C3008b.f13144a));
        return fade;
    }

    /* renamed from: L */
    public boolean m10653L() {
        return this.f8797g.m10768E();
    }

    /* renamed from: M */
    public boolean m10654M() {
        return this.f8811n.m10853A();
    }

    /* renamed from: N */
    public boolean m10655N() {
        return this.f8811n.m10854B();
    }

    /* renamed from: O */
    final boolean m10656O() {
        return this.f8828v0;
    }

    /* renamed from: P */
    public boolean m10657P() {
        return this.f8772G;
    }

    /* renamed from: W */
    public void m10658W() {
        this.f8795f.m10899l();
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0015, code lost:
    
        if (r3.getTextColors().getDefaultColor() == (-65281)) goto L11;
     */
    /* renamed from: Z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void m10659Z(android.widget.TextView r3, int r4) {
        /*
            r2 = this;
            r0 = 1
            androidx.core.widget.C0828t.m4282o(r3, r4)     // Catch: java.lang.Exception -> L1b
            int r4 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Exception -> L1b
            r1 = 23
            if (r4 < r1) goto L18
            android.content.res.ColorStateList r4 = r3.getTextColors()     // Catch: java.lang.Exception -> L1b
            int r4 = r4.getDefaultColor()     // Catch: java.lang.Exception -> L1b
            r1 = -65281(0xffffffffffff00ff, float:NaN)
            if (r4 != r1) goto L18
            goto L1c
        L18:
            r4 = 0
            r0 = 0
            goto L1c
        L1b:
        L1c:
            if (r0 == 0) goto L30
            int r4 = p088m2.C2978l.TextAppearance_AppCompat_Caption
            androidx.core.widget.C0828t.m4282o(r3, r4)
            android.content.Context r4 = r2.getContext()
            int r0 = p088m2.C2970d.design_error
            int r4 = androidx.core.content.C0502a.m2897b(r4, r0)
            r3.setTextColor(r4)
        L30:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.m10659Z(android.widget.TextView, int):void");
    }

    /* renamed from: a0 */
    boolean m10660a0() {
        return this.f8811n.m10870l();
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i6, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof EditText)) {
            super.addView(view, i6, layoutParams);
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
        layoutParams2.gravity = (layoutParams2.gravity & (-113)) | 16;
        this.f8791c.addView(view, layoutParams2);
        this.f8791c.setLayoutParams(layoutParams);
        m10637p0();
        setEditText((EditText) view);
    }

    @Override // android.view.ViewGroup, android.view.View
    @TargetApi(26)
    public void dispatchProvideAutofillStructure(ViewStructure viewStructure, int i6) {
        ViewStructure newChild;
        EditText editText = this.f8799h;
        if (editText == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i6);
            return;
        }
        if (this.f8801i != null) {
            boolean z5 = this.f8772G;
            this.f8772G = false;
            CharSequence hint = editText.getHint();
            this.f8799h.setHint(this.f8801i);
            try {
                super.dispatchProvideAutofillStructure(viewStructure, i6);
                return;
            } finally {
                this.f8799h.setHint(hint);
                this.f8772G = z5;
            }
        }
        viewStructure.setAutofillId(getAutofillId());
        onProvideAutofillStructure(viewStructure, i6);
        onProvideAutofillVirtualStructure(viewStructure, i6);
        viewStructure.setChildCount(this.f8791c.getChildCount());
        for (int i7 = 0; i7 < this.f8791c.getChildCount(); i7++) {
            View childAt = this.f8791c.getChildAt(i7);
            newChild = viewStructure.newChild(i7);
            childAt.dispatchProvideAutofillStructure(newChild, i6);
            if (childAt == this.f8799h) {
                newChild.setHint(getHint());
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        this.f8767B0 = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.f8767B0 = false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        m10597D(canvas);
        m10596C(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        if (this.f8765A0) {
            return;
        }
        this.f8765A0 = true;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        C1691b c1691b = this.f8830w0;
        boolean m9729I0 = c1691b != null ? c1691b.m9729I0(drawableState) | false : false;
        if (this.f8799h != null) {
            m10667q0(C0664b1.m3595Y(this) && isEnabled());
        }
        m10665m0();
        m10668w0();
        if (m9729I0) {
            invalidate();
        }
        this.f8765A0 = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public int getBaseline() {
        EditText editText = this.f8799h;
        return editText != null ? editText.getBaseline() + getPaddingTop() + m10645u() : super.getBaseline();
    }

    C2365h getBoxBackground() {
        int i6 = this.f8782Q;
        if (i6 == 1 || i6 == 2) {
            return this.f8773H;
        }
        throw new IllegalStateException();
    }

    public int getBoxBackgroundColor() {
        return this.f8788W;
    }

    public int getBoxBackgroundMode() {
        return this.f8782Q;
    }

    public int getBoxCollapsedPaddingTop() {
        return this.f8783R;
    }

    public float getBoxCornerRadiusBottomEnd() {
        return (C1698e0.m9806n(this) ? this.f8779N.m12825j() : this.f8779N.m12827l()).mo12735a(this.f8792c0);
    }

    public float getBoxCornerRadiusBottomStart() {
        return (C1698e0.m9806n(this) ? this.f8779N.m12827l() : this.f8779N.m12825j()).mo12735a(this.f8792c0);
    }

    public float getBoxCornerRadiusTopEnd() {
        return (C1698e0.m9806n(this) ? this.f8779N.m12832r() : this.f8779N.m12834t()).mo12735a(this.f8792c0);
    }

    public float getBoxCornerRadiusTopStart() {
        return (C1698e0.m9806n(this) ? this.f8779N.m12834t() : this.f8779N.m12832r()).mo12735a(this.f8792c0);
    }

    public int getBoxStrokeColor() {
        return this.f8814o0;
    }

    public ColorStateList getBoxStrokeErrorColor() {
        return this.f8816p0;
    }

    public int getBoxStrokeWidth() {
        return this.f8785T;
    }

    public int getBoxStrokeWidthFocused() {
        return this.f8786U;
    }

    public int getCounterMaxLength() {
        return this.f8815p;
    }

    CharSequence getCounterOverflowDescription() {
        TextView textView;
        if (this.f8813o && this.f8817q && (textView = this.f8821s) != null) {
            return textView.getContentDescription();
        }
        return null;
    }

    public ColorStateList getCounterOverflowTextColor() {
        return this.f8769D;
    }

    public ColorStateList getCounterTextColor() {
        return this.f8768C;
    }

    public ColorStateList getDefaultHintTextColor() {
        return this.f8806k0;
    }

    public EditText getEditText() {
        return this.f8799h;
    }

    public CharSequence getEndIconContentDescription() {
        return this.f8797g.m10801l();
    }

    public Drawable getEndIconDrawable() {
        return this.f8797g.m10805n();
    }

    public int getEndIconMinSize() {
        return this.f8797g.m10807o();
    }

    public int getEndIconMode() {
        return this.f8797g.m10809p();
    }

    public ImageView.ScaleType getEndIconScaleType() {
        return this.f8797g.m10811q();
    }

    CheckableImageButton getEndIconView() {
        return this.f8797g.m10813r();
    }

    public CharSequence getError() {
        if (this.f8811n.m10853A()) {
            return this.f8811n.m10873p();
        }
        return null;
    }

    public int getErrorAccessibilityLiveRegion() {
        return this.f8811n.m10871n();
    }

    public CharSequence getErrorContentDescription() {
        return this.f8811n.m10872o();
    }

    public int getErrorCurrentTextColors() {
        return this.f8811n.m10874q();
    }

    public Drawable getErrorIconDrawable() {
        return this.f8797g.m10814s();
    }

    public CharSequence getHelperText() {
        if (this.f8811n.m10854B()) {
            return this.f8811n.m10876s();
        }
        return null;
    }

    public int getHelperTextCurrentTextColor() {
        return this.f8811n.m10878u();
    }

    public CharSequence getHint() {
        if (this.f8770E) {
            return this.f8771F;
        }
        return null;
    }

    final float getHintCollapsedTextHeight() {
        return this.f8830w0.m9761r();
    }

    final int getHintCurrentCollapsedTextColor() {
        return this.f8830w0.m9768w();
    }

    public ColorStateList getHintTextColor() {
        return this.f8808l0;
    }

    public InterfaceC1835f getLengthCounter() {
        return this.f8819r;
    }

    public int getMaxEms() {
        return this.f8805k;
    }

    public int getMaxWidth() {
        return this.f8809m;
    }

    public int getMinEms() {
        return this.f8803j;
    }

    public int getMinWidth() {
        return this.f8807l;
    }

    @Deprecated
    public CharSequence getPasswordVisibilityToggleContentDescription() {
        return this.f8797g.m10815u();
    }

    @Deprecated
    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.f8797g.m10816v();
    }

    public CharSequence getPlaceholderText() {
        if (this.f8829w) {
            return this.f8827v;
        }
        return null;
    }

    public int getPlaceholderTextAppearance() {
        return this.f8835z;
    }

    public ColorStateList getPlaceholderTextColor() {
        return this.f8833y;
    }

    public CharSequence getPrefixText() {
        return this.f8795f.m10890a();
    }

    public ColorStateList getPrefixTextColor() {
        return this.f8795f.m10891b();
    }

    public TextView getPrefixTextView() {
        return this.f8795f.m10892c();
    }

    public C2370m getShapeAppearanceModel() {
        return this.f8779N;
    }

    public CharSequence getStartIconContentDescription() {
        return this.f8795f.m10893d();
    }

    public Drawable getStartIconDrawable() {
        return this.f8795f.m10894e();
    }

    public int getStartIconMinSize() {
        return this.f8795f.m10895f();
    }

    public ImageView.ScaleType getStartIconScaleType() {
        return this.f8795f.m10896g();
    }

    public CharSequence getSuffixText() {
        return this.f8797g.m10817w();
    }

    public ColorStateList getSuffixTextColor() {
        return this.f8797g.m10819x();
    }

    public TextView getSuffixTextView() {
        return this.f8797g.m10820y();
    }

    public Typeface getTypeface() {
        return this.f8793d0;
    }

    /* renamed from: h */
    public void m10661h(InterfaceC1836g interfaceC1836g) {
        this.f8798g0.add(interfaceC1836g);
        if (this.f8799h != null) {
            interfaceC1836g.mo10673a(this);
        }
    }

    /* renamed from: h0 */
    void m10662h0(Editable editable) {
        int mo10672a = this.f8819r.mo10672a(editable);
        boolean z5 = this.f8817q;
        int i6 = this.f8815p;
        if (i6 == -1) {
            this.f8821s.setText(String.valueOf(mo10672a));
            this.f8821s.setContentDescription(null);
            this.f8817q = false;
        } else {
            this.f8817q = mo10672a > i6;
            m10627i0(getContext(), this.f8821s, mo10672a, this.f8815p, this.f8817q);
            if (z5 != this.f8817q) {
                m10629j0();
            }
            this.f8821s.setText(C0597a.m3296c().m3303j(getContext().getString(C2977k.character_counter_pattern, Integer.valueOf(mo10672a), Integer.valueOf(this.f8815p))));
        }
        if (this.f8799h == null || z5 == this.f8817q) {
            return;
        }
        m10667q0(false);
        m10668w0();
        m10665m0();
    }

    /* renamed from: k */
    void m10663k(float f6) {
        if (this.f8830w0.m9722F() == f6) {
            return;
        }
        if (this.f8836z0 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.f8836z0 = valueAnimator;
            valueAnimator.setInterpolator(C3488a.m17281g(getContext(), C2969c.motionEasingEmphasizedInterpolator, C3008b.f13145b));
            this.f8836z0.setDuration(C3488a.m17280f(getContext(), C2969c.motionDurationMedium4, 167));
            this.f8836z0.addUpdateListener(new C1833d());
        }
        this.f8836z0.setFloatValues(this.f8830w0.m9722F(), f6);
        this.f8836z0.start();
    }

    /* renamed from: l0 */
    boolean m10664l0() {
        boolean z5;
        Drawable drawable;
        EditText editText;
        Drawable drawable2;
        Drawable drawable3;
        Drawable drawable4;
        if (this.f8799h == null) {
            return false;
        }
        boolean z6 = true;
        if (m10617c0()) {
            int measuredWidth = this.f8795f.getMeasuredWidth() - this.f8799h.getPaddingLeft();
            if (this.f8794e0 == null || this.f8796f0 != measuredWidth) {
                ColorDrawable colorDrawable = new ColorDrawable();
                this.f8794e0 = colorDrawable;
                this.f8796f0 = measuredWidth;
                colorDrawable.setBounds(0, 0, measuredWidth, 1);
            }
            Drawable[] m4268a = C0828t.m4268a(this.f8799h);
            Drawable drawable5 = m4268a[0];
            Drawable drawable6 = this.f8794e0;
            if (drawable5 != drawable6) {
                C0828t.m4277j(this.f8799h, drawable6, m4268a[1], m4268a[2], m4268a[3]);
                z5 = true;
            }
            z5 = false;
        } else {
            if (this.f8794e0 != null) {
                Drawable[] m4268a2 = C0828t.m4268a(this.f8799h);
                C0828t.m4277j(this.f8799h, null, m4268a2[1], m4268a2[2], m4268a2[3]);
                this.f8794e0 = null;
                z5 = true;
            }
            z5 = false;
        }
        if (m10615b0()) {
            int measuredWidth2 = this.f8797g.m10820y().getMeasuredWidth() - this.f8799h.getPaddingRight();
            CheckableImageButton m10799k = this.f8797g.m10799k();
            if (m10799k != null) {
                measuredWidth2 = measuredWidth2 + m10799k.getMeasuredWidth() + C0767u.m4062b((ViewGroup.MarginLayoutParams) m10799k.getLayoutParams());
            }
            Drawable[] m4268a3 = C0828t.m4268a(this.f8799h);
            Drawable drawable7 = this.f8800h0;
            if (drawable7 == null || this.f8802i0 == measuredWidth2) {
                if (drawable7 == null) {
                    ColorDrawable colorDrawable2 = new ColorDrawable();
                    this.f8800h0 = colorDrawable2;
                    this.f8802i0 = measuredWidth2;
                    colorDrawable2.setBounds(0, 0, measuredWidth2, 1);
                }
                Drawable drawable8 = m4268a3[2];
                drawable = this.f8800h0;
                if (drawable8 != drawable) {
                    this.f8804j0 = drawable8;
                    editText = this.f8799h;
                    drawable2 = m4268a3[0];
                    drawable3 = m4268a3[1];
                    drawable4 = m4268a3[3];
                } else {
                    z6 = z5;
                }
            } else {
                this.f8802i0 = measuredWidth2;
                drawable7.setBounds(0, 0, measuredWidth2, 1);
                editText = this.f8799h;
                drawable2 = m4268a3[0];
                drawable3 = m4268a3[1];
                drawable = this.f8800h0;
                drawable4 = m4268a3[3];
            }
            C0828t.m4277j(editText, drawable2, drawable3, drawable, drawable4);
        } else {
            if (this.f8800h0 == null) {
                return z5;
            }
            Drawable[] m4268a4 = C0828t.m4268a(this.f8799h);
            if (m4268a4[2] == this.f8800h0) {
                C0828t.m4277j(this.f8799h, m4268a4[0], m4268a4[1], this.f8804j0, m4268a4[3]);
            } else {
                z6 = z5;
            }
            this.f8800h0 = null;
        }
        return z6;
    }

    /* renamed from: m0 */
    void m10665m0() {
        Drawable background;
        TextView textView;
        int currentTextColor;
        EditText editText = this.f8799h;
        if (editText == null || this.f8782Q != 0 || (background = editText.getBackground()) == null) {
            return;
        }
        if (C0327q1.m1416a(background)) {
            background = background.mutate();
        }
        if (m10660a0()) {
            currentTextColor = getErrorCurrentTextColors();
        } else {
            if (!this.f8817q || (textView = this.f8821s) == null) {
                C0537a.m3099c(background);
                this.f8799h.refreshDrawableState();
                return;
            }
            currentTextColor = textView.getCurrentTextColor();
        }
        background.setColorFilter(C0285g.m1218e(currentTextColor, PorterDuff.Mode.SRC_IN));
    }

    /* renamed from: n0 */
    void m10666n0() {
        EditText editText = this.f8799h;
        if (editText == null || this.f8773H == null) {
            return;
        }
        if ((this.f8776K || editText.getBackground() == null) && this.f8782Q != 0) {
            C0664b1.m3646y0(this.f8799h, getEditTextBoxBackground());
            this.f8776K = true;
        }
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f8830w0.m9742Y(configuration);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        super.onLayout(z5, i6, i7, i8, i9);
        EditText editText = this.f8799h;
        if (editText != null) {
            Rect rect = this.f8789a0;
            C1695d.m9784a(this, editText, rect);
            m10623f0(rect);
            if (this.f8770E) {
                this.f8830w0.m9767v0(this.f8799h.getTextSize());
                int gravity = this.f8799h.getGravity();
                this.f8830w0.m9750j0((gravity & (-113)) | 48);
                this.f8830w0.m9765u0(gravity);
                this.f8830w0.m9747f0(m10638q(rect));
                this.f8830w0.m9758p0(m10643t(rect));
                this.f8830w0.m9743a0();
                if (!m10594A() || this.f8828v0) {
                    return;
                }
                m10608T();
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i6, int i7) {
        super.onMeasure(i6, i7);
        boolean m10635o0 = m10635o0();
        boolean m10664l0 = m10664l0();
        if (m10635o0 || m10664l0) {
            this.f8799h.post(new RunnableC1832c());
        }
        m10642s0();
        this.f8797g.m10818w0();
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.m4322f());
        setError(savedState.f8837g);
        if (savedState.f8838h) {
            post(new RunnableC1831b());
        }
        requestLayout();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onRtlPropertiesChanged(int i6) {
        super.onRtlPropertiesChanged(i6);
        boolean z5 = i6 == 1;
        if (z5 != this.f8780O) {
            float mo12735a = this.f8779N.m12832r().mo12735a(this.f8792c0);
            float mo12735a2 = this.f8779N.m12834t().mo12735a(this.f8792c0);
            C2370m m12863m = C2370m.m12815a().m12856D(this.f8779N.m12833s()).m12860H(this.f8779N.m12831q()).m12870u(this.f8779N.m12826k()).m12874y(this.f8779N.m12824i()).m12857E(mo12735a2).m12861I(mo12735a).m12871v(this.f8779N.m12827l().mo12735a(this.f8792c0)).m12875z(this.f8779N.m12825j().mo12735a(this.f8792c0)).m12863m();
            this.f8780O = z5;
            setShapeAppearanceModel(m12863m);
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        if (m10660a0()) {
            savedState.f8837g = getError();
        }
        savedState.f8838h = this.f8797g.m10767D();
        return savedState;
    }

    /* renamed from: q0 */
    void m10667q0(boolean z5) {
        m10640r0(z5, false);
    }

    public void setBoxBackgroundColor(int i6) {
        if (this.f8788W != i6) {
            this.f8788W = i6;
            this.f8818q0 = i6;
            this.f8822s0 = i6;
            this.f8824t0 = i6;
            m10631l();
        }
    }

    public void setBoxBackgroundColorResource(int i6) {
        setBoxBackgroundColor(C0502a.m2897b(getContext(), i6));
    }

    public void setBoxBackgroundColorStateList(ColorStateList colorStateList) {
        int defaultColor = colorStateList.getDefaultColor();
        this.f8818q0 = defaultColor;
        this.f8788W = defaultColor;
        this.f8820r0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
        this.f8822s0 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        this.f8824t0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
        m10631l();
    }

    public void setBoxBackgroundMode(int i6) {
        if (i6 == this.f8782Q) {
            return;
        }
        this.f8782Q = i6;
        if (this.f8799h != null) {
            m10607S();
        }
    }

    public void setBoxCollapsedPaddingTop(int i6) {
        this.f8783R = i6;
    }

    public void setBoxCornerFamily(int i6) {
        this.f8779N = this.f8779N.m12836v().m12855C(i6, this.f8779N.m12832r()).m12859G(i6, this.f8779N.m12834t()).m12869t(i6, this.f8779N.m12825j()).m12873x(i6, this.f8779N.m12827l()).m12863m();
        m10631l();
    }

    public void setBoxCornerRadii(float f6, float f7, float f8, float f9) {
        boolean m9806n = C1698e0.m9806n(this);
        this.f8780O = m9806n;
        float f10 = m9806n ? f7 : f6;
        if (!m9806n) {
            f6 = f7;
        }
        float f11 = m9806n ? f9 : f8;
        if (!m9806n) {
            f8 = f9;
        }
        C2365h c2365h = this.f8773H;
        if (c2365h != null && c2365h.m12772J() == f10 && this.f8773H.m12773K() == f6 && this.f8773H.m12798s() == f11 && this.f8773H.m12799t() == f8) {
            return;
        }
        this.f8779N = this.f8779N.m12836v().m12857E(f10).m12861I(f6).m12871v(f11).m12875z(f8).m12863m();
        m10631l();
    }

    public void setBoxCornerRadiiResources(int i6, int i7, int i8, int i9) {
        setBoxCornerRadii(getContext().getResources().getDimension(i6), getContext().getResources().getDimension(i7), getContext().getResources().getDimension(i9), getContext().getResources().getDimension(i8));
    }

    public void setBoxStrokeColor(int i6) {
        if (this.f8814o0 != i6) {
            this.f8814o0 = i6;
            m10668w0();
        }
    }

    public void setBoxStrokeColorStateList(ColorStateList colorStateList) {
        int defaultColor;
        if (!colorStateList.isStateful()) {
            if (this.f8814o0 != colorStateList.getDefaultColor()) {
                defaultColor = colorStateList.getDefaultColor();
            }
            m10668w0();
        } else {
            this.f8810m0 = colorStateList.getDefaultColor();
            this.f8826u0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
            this.f8812n0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            defaultColor = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        }
        this.f8814o0 = defaultColor;
        m10668w0();
    }

    public void setBoxStrokeErrorColor(ColorStateList colorStateList) {
        if (this.f8816p0 != colorStateList) {
            this.f8816p0 = colorStateList;
            m10668w0();
        }
    }

    public void setBoxStrokeWidth(int i6) {
        this.f8785T = i6;
        m10668w0();
    }

    public void setBoxStrokeWidthFocused(int i6) {
        this.f8786U = i6;
        m10668w0();
    }

    public void setBoxStrokeWidthFocusedResource(int i6) {
        setBoxStrokeWidthFocused(getResources().getDimensionPixelSize(i6));
    }

    public void setBoxStrokeWidthResource(int i6) {
        setBoxStrokeWidth(getResources().getDimensionPixelSize(i6));
    }

    public void setCounterEnabled(boolean z5) {
        if (this.f8813o != z5) {
            if (z5) {
                AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
                this.f8821s = appCompatTextView;
                appCompatTextView.setId(C2973g.textinput_counter);
                Typeface typeface = this.f8793d0;
                if (typeface != null) {
                    this.f8821s.setTypeface(typeface);
                }
                this.f8821s.setMaxLines(1);
                this.f8811n.m10867e(this.f8821s, 2);
                C0767u.m4064d((ViewGroup.MarginLayoutParams) this.f8821s.getLayoutParams(), getResources().getDimensionPixelOffset(C2971e.mtrl_textinput_counter_margin_start));
                m10629j0();
                m10625g0();
            } else {
                this.f8811n.m10855C(this.f8821s, 2);
                this.f8821s = null;
            }
            this.f8813o = z5;
        }
    }

    public void setCounterMaxLength(int i6) {
        if (this.f8815p != i6) {
            if (i6 <= 0) {
                i6 = -1;
            }
            this.f8815p = i6;
            if (this.f8813o) {
                m10625g0();
            }
        }
    }

    public void setCounterOverflowTextAppearance(int i6) {
        if (this.f8823t != i6) {
            this.f8823t = i6;
            m10629j0();
        }
    }

    public void setCounterOverflowTextColor(ColorStateList colorStateList) {
        if (this.f8769D != colorStateList) {
            this.f8769D = colorStateList;
            m10629j0();
        }
    }

    public void setCounterTextAppearance(int i6) {
        if (this.f8825u != i6) {
            this.f8825u = i6;
            m10629j0();
        }
    }

    public void setCounterTextColor(ColorStateList colorStateList) {
        if (this.f8768C != colorStateList) {
            this.f8768C = colorStateList;
            m10629j0();
        }
    }

    public void setDefaultHintTextColor(ColorStateList colorStateList) {
        this.f8806k0 = colorStateList;
        this.f8808l0 = colorStateList;
        if (this.f8799h != null) {
            m10667q0(false);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z5) {
        m10610V(this, z5);
        super.setEnabled(z5);
    }

    public void setEndIconActivated(boolean z5) {
        this.f8797g.m10775M(z5);
    }

    public void setEndIconCheckable(boolean z5) {
        this.f8797g.m10776N(z5);
    }

    public void setEndIconContentDescription(int i6) {
        this.f8797g.m10777O(i6);
    }

    public void setEndIconContentDescription(CharSequence charSequence) {
        this.f8797g.m10778P(charSequence);
    }

    public void setEndIconDrawable(int i6) {
        this.f8797g.m10779Q(i6);
    }

    public void setEndIconDrawable(Drawable drawable) {
        this.f8797g.m10780R(drawable);
    }

    public void setEndIconMinSize(int i6) {
        this.f8797g.m10781S(i6);
    }

    public void setEndIconMode(int i6) {
        this.f8797g.m10782T(i6);
    }

    public void setEndIconOnClickListener(View.OnClickListener onClickListener) {
        this.f8797g.m10783U(onClickListener);
    }

    public void setEndIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f8797g.m10784V(onLongClickListener);
    }

    public void setEndIconScaleType(ImageView.ScaleType scaleType) {
        this.f8797g.m10785W(scaleType);
    }

    public void setEndIconTintList(ColorStateList colorStateList) {
        this.f8797g.m10786X(colorStateList);
    }

    public void setEndIconTintMode(PorterDuff.Mode mode) {
        this.f8797g.m10787Y(mode);
    }

    public void setEndIconVisible(boolean z5) {
        this.f8797g.m10788Z(z5);
    }

    public void setError(CharSequence charSequence) {
        if (!this.f8811n.m10853A()) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            } else {
                setErrorEnabled(true);
            }
        }
        if (TextUtils.isEmpty(charSequence)) {
            this.f8811n.m10879w();
        } else {
            this.f8811n.m10865Q(charSequence);
        }
    }

    public void setErrorAccessibilityLiveRegion(int i6) {
        this.f8811n.m10856E(i6);
    }

    public void setErrorContentDescription(CharSequence charSequence) {
        this.f8811n.m10857F(charSequence);
    }

    public void setErrorEnabled(boolean z5) {
        this.f8811n.m10858G(z5);
    }

    public void setErrorIconDrawable(int i6) {
        this.f8797g.m10789a0(i6);
    }

    public void setErrorIconDrawable(Drawable drawable) {
        this.f8797g.m10790b0(drawable);
    }

    public void setErrorIconOnClickListener(View.OnClickListener onClickListener) {
        this.f8797g.m10791c0(onClickListener);
    }

    public void setErrorIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f8797g.m10792d0(onLongClickListener);
    }

    public void setErrorIconTintList(ColorStateList colorStateList) {
        this.f8797g.m10793e0(colorStateList);
    }

    public void setErrorIconTintMode(PorterDuff.Mode mode) {
        this.f8797g.m10794f0(mode);
    }

    public void setErrorTextAppearance(int i6) {
        this.f8811n.m10859H(i6);
    }

    public void setErrorTextColor(ColorStateList colorStateList) {
        this.f8811n.m10860I(colorStateList);
    }

    public void setExpandedHintEnabled(boolean z5) {
        if (this.f8832x0 != z5) {
            this.f8832x0 = z5;
            m10667q0(false);
        }
    }

    public void setHelperText(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            if (m10655N()) {
                setHelperTextEnabled(false);
            }
        } else {
            if (!m10655N()) {
                setHelperTextEnabled(true);
            }
            this.f8811n.m10866R(charSequence);
        }
    }

    public void setHelperTextColor(ColorStateList colorStateList) {
        this.f8811n.m10863L(colorStateList);
    }

    public void setHelperTextEnabled(boolean z5) {
        this.f8811n.m10862K(z5);
    }

    public void setHelperTextTextAppearance(int i6) {
        this.f8811n.m10861J(i6);
    }

    public void setHint(int i6) {
        setHint(i6 != 0 ? getResources().getText(i6) : null);
    }

    public void setHint(CharSequence charSequence) {
        if (this.f8770E) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(2048);
        }
    }

    public void setHintAnimationEnabled(boolean z5) {
        this.f8834y0 = z5;
    }

    public void setHintEnabled(boolean z5) {
        if (z5 != this.f8770E) {
            this.f8770E = z5;
            if (z5) {
                CharSequence hint = this.f8799h.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.f8771F)) {
                        setHint(hint);
                    }
                    this.f8799h.setHint((CharSequence) null);
                }
                this.f8772G = true;
            } else {
                this.f8772G = false;
                if (!TextUtils.isEmpty(this.f8771F) && TextUtils.isEmpty(this.f8799h.getHint())) {
                    this.f8799h.setHint(this.f8771F);
                }
                setHintInternal(null);
            }
            if (this.f8799h != null) {
                m10637p0();
            }
        }
    }

    public void setHintTextAppearance(int i6) {
        this.f8830w0.m9748g0(i6);
        this.f8808l0 = this.f8830w0.m9757p();
        if (this.f8799h != null) {
            m10667q0(false);
            m10637p0();
        }
    }

    public void setHintTextColor(ColorStateList colorStateList) {
        if (this.f8808l0 != colorStateList) {
            if (this.f8806k0 == null) {
                this.f8830w0.m9749i0(colorStateList);
            }
            this.f8808l0 = colorStateList;
            if (this.f8799h != null) {
                m10667q0(false);
            }
        }
    }

    public void setLengthCounter(InterfaceC1835f interfaceC1835f) {
        this.f8819r = interfaceC1835f;
    }

    public void setMaxEms(int i6) {
        this.f8805k = i6;
        EditText editText = this.f8799h;
        if (editText == null || i6 == -1) {
            return;
        }
        editText.setMaxEms(i6);
    }

    public void setMaxWidth(int i6) {
        this.f8809m = i6;
        EditText editText = this.f8799h;
        if (editText == null || i6 == -1) {
            return;
        }
        editText.setMaxWidth(i6);
    }

    public void setMaxWidthResource(int i6) {
        setMaxWidth(getContext().getResources().getDimensionPixelSize(i6));
    }

    public void setMinEms(int i6) {
        this.f8803j = i6;
        EditText editText = this.f8799h;
        if (editText == null || i6 == -1) {
            return;
        }
        editText.setMinEms(i6);
    }

    public void setMinWidth(int i6) {
        this.f8807l = i6;
        EditText editText = this.f8799h;
        if (editText == null || i6 == -1) {
            return;
        }
        editText.setMinWidth(i6);
    }

    public void setMinWidthResource(int i6) {
        setMinWidth(getContext().getResources().getDimensionPixelSize(i6));
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(int i6) {
        this.f8797g.m10796h0(i6);
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(CharSequence charSequence) {
        this.f8797g.m10797i0(charSequence);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(int i6) {
        this.f8797g.m10798j0(i6);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(Drawable drawable) {
        this.f8797g.m10800k0(drawable);
    }

    @Deprecated
    public void setPasswordVisibilityToggleEnabled(boolean z5) {
        this.f8797g.m10802l0(z5);
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintList(ColorStateList colorStateList) {
        this.f8797g.m10804m0(colorStateList);
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintMode(PorterDuff.Mode mode) {
        this.f8797g.m10806n0(mode);
    }

    public void setPlaceholderText(CharSequence charSequence) {
        if (this.f8831x == null) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
            this.f8831x = appCompatTextView;
            appCompatTextView.setId(C2973g.textinput_placeholder);
            C0664b1.m3560F0(this.f8831x, 2);
            Fade m10652z = m10652z();
            this.f8764A = m10652z;
            m10652z.mo6905f0(67L);
            this.f8766B = m10652z();
            setPlaceholderTextAppearance(this.f8835z);
            setPlaceholderTextColor(this.f8833y);
        }
        if (TextUtils.isEmpty(charSequence)) {
            setPlaceholderTextEnabled(false);
        } else {
            if (!this.f8829w) {
                setPlaceholderTextEnabled(true);
            }
            this.f8827v = charSequence;
        }
        m10644t0();
    }

    public void setPlaceholderTextAppearance(int i6) {
        this.f8835z = i6;
        TextView textView = this.f8831x;
        if (textView != null) {
            C0828t.m4282o(textView, i6);
        }
    }

    public void setPlaceholderTextColor(ColorStateList colorStateList) {
        if (this.f8833y != colorStateList) {
            this.f8833y = colorStateList;
            TextView textView = this.f8831x;
            if (textView == null || colorStateList == null) {
                return;
            }
            textView.setTextColor(colorStateList);
        }
    }

    public void setPrefixText(CharSequence charSequence) {
        this.f8795f.m10900m(charSequence);
    }

    public void setPrefixTextAppearance(int i6) {
        this.f8795f.m10901n(i6);
    }

    public void setPrefixTextColor(ColorStateList colorStateList) {
        this.f8795f.m10902o(colorStateList);
    }

    public void setShapeAppearanceModel(C2370m c2370m) {
        C2365h c2365h = this.f8773H;
        if (c2365h == null || c2365h.m12768E() == c2370m) {
            return;
        }
        this.f8779N = c2370m;
        m10631l();
    }

    public void setStartIconCheckable(boolean z5) {
        this.f8795f.m10903p(z5);
    }

    public void setStartIconContentDescription(int i6) {
        setStartIconContentDescription(i6 != 0 ? getResources().getText(i6) : null);
    }

    public void setStartIconContentDescription(CharSequence charSequence) {
        this.f8795f.m10904q(charSequence);
    }

    public void setStartIconDrawable(int i6) {
        setStartIconDrawable(i6 != 0 ? C2348a.m12578b(getContext(), i6) : null);
    }

    public void setStartIconDrawable(Drawable drawable) {
        this.f8795f.m10905r(drawable);
    }

    public void setStartIconMinSize(int i6) {
        this.f8795f.m10906s(i6);
    }

    public void setStartIconOnClickListener(View.OnClickListener onClickListener) {
        this.f8795f.m10907t(onClickListener);
    }

    public void setStartIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f8795f.m10908u(onLongClickListener);
    }

    public void setStartIconScaleType(ImageView.ScaleType scaleType) {
        this.f8795f.m10909v(scaleType);
    }

    public void setStartIconTintList(ColorStateList colorStateList) {
        this.f8795f.m10910w(colorStateList);
    }

    public void setStartIconTintMode(PorterDuff.Mode mode) {
        this.f8795f.m10911x(mode);
    }

    public void setStartIconVisible(boolean z5) {
        this.f8795f.m10912y(z5);
    }

    public void setSuffixText(CharSequence charSequence) {
        this.f8797g.m10808o0(charSequence);
    }

    public void setSuffixTextAppearance(int i6) {
        this.f8797g.m10810p0(i6);
    }

    public void setSuffixTextColor(ColorStateList colorStateList) {
        this.f8797g.m10812q0(colorStateList);
    }

    public void setTextInputAccessibilityDelegate(C1834e c1834e) {
        EditText editText = this.f8799h;
        if (editText != null) {
            C0664b1.m3638u0(editText, c1834e);
        }
    }

    public void setTypeface(Typeface typeface) {
        if (typeface != this.f8793d0) {
            this.f8793d0 = typeface;
            this.f8830w0.m9738N0(typeface);
            this.f8811n.m10864N(typeface);
            TextView textView = this.f8821s;
            if (textView != null) {
                textView.setTypeface(typeface);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b2  */
    /* renamed from: w0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void m10668w0() {
        /*
            Method dump skipped, instructions count: 208
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.m10668w0():void");
    }
}
