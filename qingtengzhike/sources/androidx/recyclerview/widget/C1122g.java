package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: androidx.recyclerview.widget.g */
/* loaded from: classes.dex */
public class C1122g extends RecyclerView.AbstractC1108x {

    /* renamed from: k */
    protected PointF f5164k;

    /* renamed from: l */
    private final DisplayMetrics f5165l;

    /* renamed from: n */
    private float f5167n;

    /* renamed from: i */
    protected final LinearInterpolator f5162i = new LinearInterpolator();

    /* renamed from: j */
    protected final DecelerateInterpolator f5163j = new DecelerateInterpolator();

    /* renamed from: m */
    private boolean f5166m = false;

    /* renamed from: o */
    protected int f5168o = 0;

    /* renamed from: p */
    protected int f5169p = 0;

    public C1122g(Context context) {
        this.f5165l = context.getResources().getDisplayMetrics();
    }

    /* renamed from: A */
    private float m6577A() {
        if (!this.f5166m) {
            this.f5167n = mo6584v(this.f5165l);
            this.f5166m = true;
        }
        return this.f5167n;
    }

    /* renamed from: y */
    private int m6578y(int i6, int i7) {
        int i8 = i6 - i7;
        if (i6 * i8 <= 0) {
            return 0;
        }
        return i8;
    }

    /* renamed from: B */
    protected int m6579B() {
        PointF pointF = this.f5164k;
        if (pointF != null) {
            float f6 = pointF.y;
            if (f6 != 0.0f) {
                return f6 > 0.0f ? 1 : -1;
            }
        }
        return 0;
    }

    /* renamed from: C */
    protected void m6580C(RecyclerView.AbstractC1108x.a aVar) {
        PointF m6334a = m6334a(m6339f());
        if (m6334a == null || (m6334a.x == 0.0f && m6334a.y == 0.0f)) {
            aVar.m6354b(m6339f());
            m6351r();
            return;
        }
        m6342i(m6334a);
        this.f5164k = m6334a;
        this.f5168o = (int) (m6334a.x * 10000.0f);
        this.f5169p = (int) (m6334a.y * 10000.0f);
        aVar.m6356d((int) (this.f5168o * 1.2f), (int) (this.f5169p * 1.2f), (int) (mo6586x(10000) * 1.2f), this.f5162i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1108x
    /* renamed from: l */
    protected void mo6345l(int i6, int i7, RecyclerView.C1109y c1109y, RecyclerView.AbstractC1108x.a aVar) {
        if (m6336c() == 0) {
            m6351r();
            return;
        }
        this.f5168o = m6578y(this.f5168o, i6);
        int m6578y = m6578y(this.f5169p, i7);
        this.f5169p = m6578y;
        if (this.f5168o == 0 && m6578y == 0) {
            m6580C(aVar);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1108x
    /* renamed from: m */
    protected void mo6346m() {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1108x
    /* renamed from: n */
    protected void mo6347n() {
        this.f5169p = 0;
        this.f5168o = 0;
        this.f5164k = null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1108x
    /* renamed from: o */
    protected void mo6348o(View view, RecyclerView.C1109y c1109y, RecyclerView.AbstractC1108x.a aVar) {
        int m6582t = m6582t(view, m6587z());
        int m6583u = m6583u(view, m6579B());
        int m6585w = m6585w((int) Math.sqrt((m6582t * m6582t) + (m6583u * m6583u)));
        if (m6585w > 0) {
            aVar.m6356d(-m6582t, -m6583u, m6585w, this.f5163j);
        }
    }

    /* renamed from: s */
    public int m6581s(int i6, int i7, int i8, int i9, int i10) {
        if (i10 == -1) {
            return i8 - i6;
        }
        if (i10 != 0) {
            if (i10 == 1) {
                return i9 - i7;
            }
            throw new IllegalArgumentException("snap preference should be one of the constants defined in SmoothScroller, starting with SNAP_");
        }
        int i11 = i8 - i6;
        if (i11 > 0) {
            return i11;
        }
        int i12 = i9 - i7;
        if (i12 < 0) {
            return i12;
        }
        return 0;
    }

    /* renamed from: t */
    public int m6582t(View view, int i6) {
        RecyclerView.AbstractC1099o m6338e = m6338e();
        if (m6338e == null || !m6338e.mo5853k()) {
            return 0;
        }
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        return m6581s(m6338e.m6203Q(view) - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin, m6338e.m6207T(view) + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, m6338e.m6226e0(), m6338e.m6247o0() - m6338e.m6228f0(), i6);
    }

    /* renamed from: u */
    public int m6583u(View view, int i6) {
        RecyclerView.AbstractC1099o m6338e = m6338e();
        if (m6338e == null || !m6338e.mo5855l()) {
            return 0;
        }
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        return m6581s(m6338e.m6208U(view) - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, m6338e.m6200O(view) + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin, m6338e.m6230g0(), m6338e.m6211W() - m6338e.m6224d0(), i6);
    }

    /* renamed from: v */
    protected float mo6584v(DisplayMetrics displayMetrics) {
        return 25.0f / displayMetrics.densityDpi;
    }

    /* renamed from: w */
    protected int m6585w(int i6) {
        return (int) Math.ceil(mo6586x(i6) / 0.3356d);
    }

    /* renamed from: x */
    protected int mo6586x(int i6) {
        return (int) Math.ceil(Math.abs(i6) * m6577A());
    }

    /* renamed from: z */
    protected int m6587z() {
        PointF pointF = this.f5164k;
        if (pointF != null) {
            float f6 = pointF.x;
            if (f6 != 0.0f) {
                return f6 > 0.0f ? 1 : -1;
            }
        }
        return 0;
    }
}
