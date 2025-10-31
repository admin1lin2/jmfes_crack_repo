package androidx.viewpager2.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import java.util.Locale;

/* renamed from: androidx.viewpager2.widget.e */
/* loaded from: classes.dex */
final class C1287e extends RecyclerView.AbstractC1103s {

    /* renamed from: a */
    private ViewPager2.AbstractC1277i f5899a;

    /* renamed from: b */
    private final ViewPager2 f5900b;

    /* renamed from: c */
    private final RecyclerView f5901c;

    /* renamed from: d */
    private final LinearLayoutManager f5902d;

    /* renamed from: e */
    private int f5903e;

    /* renamed from: f */
    private int f5904f;

    /* renamed from: g */
    private a f5905g;

    /* renamed from: h */
    private int f5906h;

    /* renamed from: i */
    private int f5907i;

    /* renamed from: j */
    private boolean f5908j;

    /* renamed from: k */
    private boolean f5909k;

    /* renamed from: l */
    private boolean f5910l;

    /* renamed from: m */
    private boolean f5911m;

    /* renamed from: androidx.viewpager2.widget.e$a */
    private static final class a {

        /* renamed from: a */
        int f5912a;

        /* renamed from: b */
        float f5913b;

        /* renamed from: c */
        int f5914c;

        a() {
        }

        /* renamed from: a */
        void m7292a() {
            this.f5912a = -1;
            this.f5913b = 0.0f;
            this.f5914c = 0;
        }
    }

    C1287e(ViewPager2 viewPager2) {
        this.f5900b = viewPager2;
        RecyclerView recyclerView = viewPager2.f5859n;
        this.f5901c = recyclerView;
        this.f5902d = (LinearLayoutManager) recyclerView.getLayoutManager();
        this.f5905g = new a();
        m7282n();
    }

    /* renamed from: c */
    private void m7277c(int i6, float f6, int i7) {
        ViewPager2.AbstractC1277i abstractC1277i = this.f5899a;
        if (abstractC1277i != null) {
            abstractC1277i.mo7262b(i6, f6, i7);
        }
    }

    /* renamed from: d */
    private void m7278d(int i6) {
        ViewPager2.AbstractC1277i abstractC1277i = this.f5899a;
        if (abstractC1277i != null) {
            abstractC1277i.mo7242c(i6);
        }
    }

    /* renamed from: e */
    private void m7279e(int i6) {
        if ((this.f5903e == 3 && this.f5904f == 0) || this.f5904f == i6) {
            return;
        }
        this.f5904f = i6;
        ViewPager2.AbstractC1277i abstractC1277i = this.f5899a;
        if (abstractC1277i != null) {
            abstractC1277i.mo7241a(i6);
        }
    }

    /* renamed from: f */
    private int m7280f() {
        return this.f5902d.m5845Y1();
    }

    /* renamed from: k */
    private boolean m7281k() {
        int i6 = this.f5903e;
        return i6 == 1 || i6 == 4;
    }

    /* renamed from: n */
    private void m7282n() {
        this.f5903e = 0;
        this.f5904f = 0;
        this.f5905g.m7292a();
        this.f5906h = -1;
        this.f5907i = -1;
        this.f5908j = false;
        this.f5909k = false;
        this.f5911m = false;
        this.f5910l = false;
    }

    /* renamed from: p */
    private void m7283p(boolean z5) {
        this.f5911m = z5;
        this.f5903e = z5 ? 4 : 1;
        int i6 = this.f5907i;
        if (i6 != -1) {
            this.f5906h = i6;
            this.f5907i = -1;
        } else if (this.f5906h == -1) {
            this.f5906h = m7280f();
        }
        m7279e(1);
    }

    /* renamed from: q */
    private void m7284q() {
        int top;
        a aVar = this.f5905g;
        int m5845Y1 = this.f5902d.m5845Y1();
        aVar.f5912a = m5845Y1;
        if (m5845Y1 == -1) {
            aVar.m7292a();
            return;
        }
        View mo5833C = this.f5902d.mo5833C(m5845Y1);
        if (mo5833C == null) {
            aVar.m7292a();
            return;
        }
        int m6216a0 = this.f5902d.m6216a0(mo5833C);
        int m6238j0 = this.f5902d.m6238j0(mo5833C);
        int m6243m0 = this.f5902d.m6243m0(mo5833C);
        int m6189H = this.f5902d.m6189H(mo5833C);
        ViewGroup.LayoutParams layoutParams = mo5833C.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            m6216a0 += marginLayoutParams.leftMargin;
            m6238j0 += marginLayoutParams.rightMargin;
            m6243m0 += marginLayoutParams.topMargin;
            m6189H += marginLayoutParams.bottomMargin;
        }
        int height = mo5833C.getHeight() + m6243m0 + m6189H;
        int width = mo5833C.getWidth() + m6216a0 + m6238j0;
        if (this.f5902d.m5856l2() == 0) {
            top = (mo5833C.getLeft() - m6216a0) - this.f5901c.getPaddingLeft();
            if (this.f5900b.m7232d()) {
                top = -top;
            }
            height = width;
        } else {
            top = (mo5833C.getTop() - m6243m0) - this.f5901c.getPaddingTop();
        }
        int i6 = -top;
        aVar.f5914c = i6;
        if (i6 >= 0) {
            aVar.f5913b = height == 0 ? 0.0f : i6 / height;
        } else {
            if (!new C1283a(this.f5902d).m7270d()) {
                throw new IllegalStateException(String.format(Locale.US, "Page can only be offset by a positive amount, not by %d", Integer.valueOf(aVar.f5914c)));
            }
            throw new IllegalStateException("Page(s) contain a ViewGroup with a LayoutTransition (or animateLayoutChanges=\"true\"), which interferes with the scrolling animation. Make sure to call getLayoutTransition().setAnimateParentHierarchy(false) on all ViewGroups with a LayoutTransition before an animation is started.");
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1103s
    /* renamed from: a */
    public void mo6279a(RecyclerView recyclerView, int i6) {
        boolean z5 = true;
        if (!(this.f5903e == 1 && this.f5904f == 1) && i6 == 1) {
            m7283p(false);
            return;
        }
        if (m7281k() && i6 == 2) {
            if (this.f5909k) {
                m7279e(2);
                this.f5908j = true;
                return;
            }
            return;
        }
        if (m7281k() && i6 == 0) {
            m7284q();
            if (this.f5909k) {
                a aVar = this.f5905g;
                if (aVar.f5914c == 0) {
                    int i7 = this.f5906h;
                    int i8 = aVar.f5912a;
                    if (i7 != i8) {
                        m7278d(i8);
                    }
                } else {
                    z5 = false;
                }
            } else {
                int i9 = this.f5905g.f5912a;
                if (i9 != -1) {
                    m7277c(i9, 0.0f, 0);
                }
            }
            if (z5) {
                m7279e(0);
                m7282n();
            }
        }
        if (this.f5903e == 2 && i6 == 0 && this.f5910l) {
            m7284q();
            a aVar2 = this.f5905g;
            if (aVar2.f5914c == 0) {
                int i10 = this.f5907i;
                int i11 = aVar2.f5912a;
                if (i10 != i11) {
                    if (i11 == -1) {
                        i11 = 0;
                    }
                    m7278d(i11);
                }
                m7279e(0);
                m7282n();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0037, code lost:
    
        if (r3.f5906h != r5) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001d, code lost:
    
        if ((r5 < 0) == r3.f5900b.m7232d()) goto L14;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0025  */
    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1103s
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo6280b(androidx.recyclerview.widget.RecyclerView r4, int r5, int r6) {
        /*
            r3 = this;
            r4 = 1
            r3.f5909k = r4
            r3.m7284q()
            boolean r0 = r3.f5908j
            r1 = -1
            r2 = 0
            if (r0 == 0) goto L3a
            r3.f5908j = r2
            if (r6 > 0) goto L22
            if (r6 != 0) goto L20
            if (r5 >= 0) goto L16
            r5 = 1
            goto L17
        L16:
            r5 = 0
        L17:
            androidx.viewpager2.widget.ViewPager2 r6 = r3.f5900b
            boolean r6 = r6.m7232d()
            if (r5 != r6) goto L20
            goto L22
        L20:
            r5 = 0
            goto L23
        L22:
            r5 = 1
        L23:
            if (r5 == 0) goto L2f
            androidx.viewpager2.widget.e$a r5 = r3.f5905g
            int r6 = r5.f5914c
            if (r6 == 0) goto L2f
            int r5 = r5.f5912a
            int r5 = r5 + r4
            goto L33
        L2f:
            androidx.viewpager2.widget.e$a r5 = r3.f5905g
            int r5 = r5.f5912a
        L33:
            r3.f5907i = r5
            int r6 = r3.f5906h
            if (r6 == r5) goto L48
            goto L45
        L3a:
            int r5 = r3.f5903e
            if (r5 != 0) goto L48
            androidx.viewpager2.widget.e$a r5 = r3.f5905g
            int r5 = r5.f5912a
            if (r5 != r1) goto L45
            r5 = 0
        L45:
            r3.m7278d(r5)
        L48:
            androidx.viewpager2.widget.e$a r5 = r3.f5905g
            int r6 = r5.f5912a
            if (r6 != r1) goto L4f
            r6 = 0
        L4f:
            float r0 = r5.f5913b
            int r5 = r5.f5914c
            r3.m7277c(r6, r0, r5)
            androidx.viewpager2.widget.e$a r5 = r3.f5905g
            int r6 = r5.f5912a
            int r0 = r3.f5907i
            if (r6 == r0) goto L60
            if (r0 != r1) goto L6e
        L60:
            int r5 = r5.f5914c
            if (r5 != 0) goto L6e
            int r5 = r3.f5904f
            if (r5 == r4) goto L6e
            r3.m7279e(r2)
            r3.m7282n()
        L6e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager2.widget.C1287e.mo6280b(androidx.recyclerview.widget.RecyclerView, int, int):void");
    }

    /* renamed from: g */
    double m7285g() {
        m7284q();
        a aVar = this.f5905g;
        return aVar.f5912a + aVar.f5913b;
    }

    /* renamed from: h */
    int m7286h() {
        return this.f5904f;
    }

    /* renamed from: i */
    boolean m7287i() {
        return this.f5911m;
    }

    /* renamed from: j */
    boolean m7288j() {
        return this.f5904f == 0;
    }

    /* renamed from: l */
    void m7289l() {
        this.f5910l = true;
    }

    /* renamed from: m */
    void m7290m(int i6, boolean z5) {
        this.f5903e = z5 ? 2 : 3;
        this.f5911m = false;
        boolean z6 = this.f5907i != i6;
        this.f5907i = i6;
        m7279e(2);
        if (z6) {
            m7278d(i6);
        }
    }

    /* renamed from: o */
    void m7291o(ViewPager2.AbstractC1277i abstractC1277i) {
        this.f5899a = abstractC1277i;
    }
}
