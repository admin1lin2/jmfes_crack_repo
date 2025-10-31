package com.google.android.material.badge;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.C0664b1;
import com.google.android.material.badge.BadgeState;
import com.google.android.material.internal.C1690a0;
import com.google.android.material.internal.C1717x;
import java.lang.ref.WeakReference;
import java.text.NumberFormat;
import p004a3.C0015e;
import p026d3.C2365h;
import p088m2.C2969c;
import p088m2.C2971e;
import p088m2.C2973g;
import p088m2.C2977k;
import p088m2.C2978l;

/* renamed from: com.google.android.material.badge.a */
/* loaded from: classes.dex */
public class C1541a extends Drawable implements C1717x.b {

    /* renamed from: r */
    private static final int f7088r = C2978l.Widget_MaterialComponents_Badge;

    /* renamed from: s */
    private static final int f7089s = C2969c.badgeStyle;

    /* renamed from: c */
    private final WeakReference<Context> f7090c;

    /* renamed from: f */
    private final C2365h f7091f;

    /* renamed from: g */
    private final C1717x f7092g;

    /* renamed from: h */
    private final Rect f7093h;

    /* renamed from: i */
    private final BadgeState f7094i;

    /* renamed from: j */
    private float f7095j;

    /* renamed from: k */
    private float f7096k;

    /* renamed from: l */
    private int f7097l;

    /* renamed from: m */
    private float f7098m;

    /* renamed from: n */
    private float f7099n;

    /* renamed from: o */
    private float f7100o;

    /* renamed from: p */
    private WeakReference<View> f7101p;

    /* renamed from: q */
    private WeakReference<FrameLayout> f7102q;

    /* renamed from: com.google.android.material.badge.a$a */
    class a implements Runnable {

        /* renamed from: c */
        final /* synthetic */ View f7103c;

        /* renamed from: f */
        final /* synthetic */ FrameLayout f7104f;

        a(View view, FrameLayout frameLayout) {
            this.f7103c = view;
            this.f7104f = frameLayout;
        }

        @Override // java.lang.Runnable
        public void run() {
            C1541a.this.m8599B(this.f7103c, this.f7104f);
        }
    }

    private C1541a(Context context, int i6, int i7, int i8, BadgeState.State state) {
        this.f7090c = new WeakReference<>(context);
        C1690a0.m9672c(context);
        this.f7093h = new Rect();
        this.f7091f = new C2365h();
        C1717x c1717x = new C1717x(this);
        this.f7092g = c1717x;
        c1717x.m9897e().setTextAlign(Paint.Align.CENTER);
        m8597y(C2978l.TextAppearance_MaterialComponents_Badge);
        this.f7094i = new BadgeState(context, i6, i7, i8, state);
        m8595w();
    }

    /* renamed from: A */
    private static void m8578A(View view) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        viewGroup.setClipChildren(false);
        viewGroup.setClipToPadding(false);
    }

    /* renamed from: C */
    private void m8579C() {
        Context context = this.f7090c.get();
        WeakReference<View> weakReference = this.f7101p;
        View view = weakReference != null ? weakReference.get() : null;
        if (context == null || view == null) {
            return;
        }
        Rect rect = new Rect();
        rect.set(this.f7093h);
        Rect rect2 = new Rect();
        view.getDrawingRect(rect2);
        WeakReference<FrameLayout> weakReference2 = this.f7102q;
        FrameLayout frameLayout = weakReference2 != null ? weakReference2.get() : null;
        if (frameLayout != null || C1542b.f7106a) {
            if (frameLayout == null) {
                frameLayout = (ViewGroup) view.getParent();
            }
            frameLayout.offsetDescendantRectToMyCoords(view, rect2);
        }
        m8581b(context, rect2, view);
        C1542b.m8613f(this.f7093h, this.f7095j, this.f7096k, this.f7099n, this.f7100o);
        this.f7091f.m12780Y(this.f7098m);
        if (rect.equals(this.f7093h)) {
            return;
        }
        this.f7091f.setBounds(this.f7093h);
    }

    /* renamed from: D */
    private void m8580D() {
        this.f7097l = ((int) Math.pow(10.0d, m8604j() - 1.0d)) - 1;
    }

    /* renamed from: b */
    private void m8581b(Context context, Rect rect, View view) {
        float m9898f;
        int m8587n = m8587n();
        int m8524f = this.f7094i.m8524f();
        this.f7096k = (m8524f == 8388691 || m8524f == 8388693) ? rect.bottom - m8587n : rect.top + m8587n;
        if (m8605k() <= 9) {
            m9898f = !m8607o() ? this.f7094i.f7067c : this.f7094i.f7068d;
            this.f7098m = m9898f;
            this.f7100o = m9898f;
        } else {
            float f6 = this.f7094i.f7068d;
            this.f7098m = f6;
            this.f7100o = f6;
            m9898f = (this.f7092g.m9898f(m8585f()) / 2.0f) + this.f7094i.f7069e;
        }
        this.f7099n = m9898f;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(m8607o() ? C2971e.mtrl_badge_text_horizontal_edge_offset : C2971e.mtrl_badge_horizontal_edge_offset);
        int m8586m = m8586m();
        int m8524f2 = this.f7094i.m8524f();
        this.f7095j = (m8524f2 == 8388659 || m8524f2 == 8388691 ? C0664b1.m3557E(view) != 0 : C0664b1.m3557E(view) == 0) ? ((rect.right + this.f7099n) - dimensionPixelSize) - m8586m : (rect.left - this.f7099n) + dimensionPixelSize + m8586m;
    }

    /* renamed from: c */
    public static C1541a m8582c(Context context) {
        return new C1541a(context, 0, f7089s, f7088r, null);
    }

    /* renamed from: d */
    static C1541a m8583d(Context context, BadgeState.State state) {
        return new C1541a(context, 0, f7089s, f7088r, state);
    }

    /* renamed from: e */
    private void m8584e(Canvas canvas) {
        Rect rect = new Rect();
        String m8585f = m8585f();
        this.f7092g.m9897e().getTextBounds(m8585f, 0, m8585f.length(), rect);
        canvas.drawText(m8585f, this.f7095j, this.f7096k + (rect.height() / 2), this.f7092g.m9897e());
    }

    /* renamed from: f */
    private String m8585f() {
        if (m8605k() <= this.f7097l) {
            return NumberFormat.getInstance(this.f7094i.m8533o()).format(m8605k());
        }
        Context context = this.f7090c.get();
        return context == null ? "" : String.format(this.f7094i.m8533o(), context.getString(C2977k.mtrl_exceed_max_badge_number_suffix), Integer.valueOf(this.f7097l), "+");
    }

    /* renamed from: m */
    private int m8586m() {
        return (m8607o() ? this.f7094i.m8529k() : this.f7094i.m8530l()) + this.f7094i.m8520b();
    }

    /* renamed from: n */
    private int m8587n() {
        return (m8607o() ? this.f7094i.m8535q() : this.f7094i.m8536r()) + this.f7094i.m8521c();
    }

    /* renamed from: p */
    private void m8588p() {
        this.f7092g.m9897e().setAlpha(getAlpha());
        invalidateSelf();
    }

    /* renamed from: q */
    private void m8589q() {
        ColorStateList valueOf = ColorStateList.valueOf(this.f7094i.m8523e());
        if (this.f7091f.m12802x() != valueOf) {
            this.f7091f.m12783b0(valueOf);
            invalidateSelf();
        }
    }

    /* renamed from: r */
    private void m8590r() {
        WeakReference<View> weakReference = this.f7101p;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        View view = this.f7101p.get();
        WeakReference<FrameLayout> weakReference2 = this.f7102q;
        m8599B(view, weakReference2 != null ? weakReference2.get() : null);
    }

    /* renamed from: s */
    private void m8591s() {
        this.f7092g.m9897e().setColor(this.f7094i.m8525g());
        invalidateSelf();
    }

    /* renamed from: t */
    private void m8592t() {
        m8580D();
        this.f7092g.m9901i(true);
        m8579C();
        invalidateSelf();
    }

    /* renamed from: u */
    private void m8593u() {
        this.f7092g.m9901i(true);
        m8579C();
        invalidateSelf();
    }

    /* renamed from: v */
    private void m8594v() {
        boolean m8538t = this.f7094i.m8538t();
        setVisible(m8538t, false);
        if (!C1542b.f7106a || m8602h() == null || m8538t) {
            return;
        }
        ((ViewGroup) m8602h().getParent()).invalidate();
    }

    /* renamed from: w */
    private void m8595w() {
        m8592t();
        m8593u();
        m8588p();
        m8589q();
        m8591s();
        m8590r();
        m8579C();
        m8594v();
    }

    /* renamed from: x */
    private void m8596x(C0015e c0015e) {
        Context context;
        if (this.f7092g.m9896d() == c0015e || (context = this.f7090c.get()) == null) {
            return;
        }
        this.f7092g.m9900h(c0015e, context);
        m8579C();
    }

    /* renamed from: y */
    private void m8597y(int i6) {
        Context context = this.f7090c.get();
        if (context == null) {
            return;
        }
        m8596x(new C0015e(context, i6));
    }

    /* renamed from: z */
    private void m8598z(View view) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup == null || viewGroup.getId() != C2973g.mtrl_anchor_parent) {
            WeakReference<FrameLayout> weakReference = this.f7102q;
            if (weakReference == null || weakReference.get() != viewGroup) {
                m8578A(view);
                FrameLayout frameLayout = new FrameLayout(view.getContext());
                frameLayout.setId(C2973g.mtrl_anchor_parent);
                frameLayout.setClipChildren(false);
                frameLayout.setClipToPadding(false);
                frameLayout.setLayoutParams(view.getLayoutParams());
                frameLayout.setMinimumWidth(view.getWidth());
                frameLayout.setMinimumHeight(view.getHeight());
                int indexOfChild = viewGroup.indexOfChild(view);
                viewGroup.removeViewAt(indexOfChild);
                view.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                frameLayout.addView(view);
                viewGroup.addView(frameLayout, indexOfChild);
                this.f7102q = new WeakReference<>(frameLayout);
                frameLayout.post(new a(view, frameLayout));
            }
        }
    }

    /* renamed from: B */
    public void m8599B(View view, FrameLayout frameLayout) {
        this.f7101p = new WeakReference<>(view);
        boolean z5 = C1542b.f7106a;
        if (z5 && frameLayout == null) {
            m8598z(view);
        } else {
            this.f7102q = new WeakReference<>(frameLayout);
        }
        if (!z5) {
            m8578A(view);
        }
        m8579C();
        invalidateSelf();
    }

    @Override // com.google.android.material.internal.C1717x.b
    /* renamed from: a */
    public void mo8600a() {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (getBounds().isEmpty() || getAlpha() == 0 || !isVisible()) {
            return;
        }
        this.f7091f.draw(canvas);
        if (m8607o()) {
            m8584e(canvas);
        }
    }

    /* renamed from: g */
    public CharSequence m8601g() {
        Context context;
        if (!isVisible()) {
            return null;
        }
        if (!m8607o()) {
            return this.f7094i.m8527i();
        }
        if (this.f7094i.m8528j() == 0 || (context = this.f7090c.get()) == null) {
            return null;
        }
        return m8605k() <= this.f7097l ? context.getResources().getQuantityString(this.f7094i.m8528j(), m8605k(), Integer.valueOf(m8605k())) : context.getString(this.f7094i.m8526h(), Integer.valueOf(this.f7097l));
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f7094i.m8522d();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f7093h.height();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f7093h.width();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    /* renamed from: h */
    public FrameLayout m8602h() {
        WeakReference<FrameLayout> weakReference = this.f7102q;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    /* renamed from: i */
    public int m8603i() {
        return this.f7094i.m8530l();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return false;
    }

    /* renamed from: j */
    public int m8604j() {
        return this.f7094i.m8531m();
    }

    /* renamed from: k */
    public int m8605k() {
        if (m8607o()) {
            return this.f7094i.m8532n();
        }
        return 0;
    }

    /* renamed from: l */
    BadgeState.State m8606l() {
        return this.f7094i.m8534p();
    }

    /* renamed from: o */
    public boolean m8607o() {
        return this.f7094i.m8537s();
    }

    @Override // android.graphics.drawable.Drawable, com.google.android.material.internal.C1717x.b
    public boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i6) {
        this.f7094i.m8539v(i6);
        m8588p();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
