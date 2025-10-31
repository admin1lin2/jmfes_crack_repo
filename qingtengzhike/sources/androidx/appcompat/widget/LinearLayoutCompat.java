package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import androidx.core.view.C0664b1;
import p014c.C1367j;

/* loaded from: classes.dex */
public class LinearLayoutCompat extends ViewGroup {

    /* renamed from: c */
    private boolean f1081c;

    /* renamed from: f */
    private int f1082f;

    /* renamed from: g */
    private int f1083g;

    /* renamed from: h */
    private int f1084h;

    /* renamed from: i */
    private int f1085i;

    /* renamed from: j */
    private int f1086j;

    /* renamed from: k */
    private float f1087k;

    /* renamed from: l */
    private boolean f1088l;

    /* renamed from: m */
    private int[] f1089m;

    /* renamed from: n */
    private int[] f1090n;

    /* renamed from: o */
    private Drawable f1091o;

    /* renamed from: p */
    private int f1092p;

    /* renamed from: q */
    private int f1093q;

    /* renamed from: r */
    private int f1094r;

    /* renamed from: s */
    private int f1095s;

    public static class LayoutParams extends LinearLayout.LayoutParams {
        public LayoutParams(int i6, int i7) {
            super(i6, i7);
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    public LinearLayoutCompat(Context context) {
        this(context, null);
    }

    public LinearLayoutCompat(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public LinearLayoutCompat(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.f1081c = true;
        this.f1082f = -1;
        this.f1083g = 0;
        this.f1085i = 8388659;
        int[] iArr = C1367j.LinearLayoutCompat;
        C0312m2 m1332v = C0312m2.m1332v(context, attributeSet, iArr, i6, 0);
        C0664b1.m3634s0(this, context, iArr, attributeSet, m1332v.m1350r(), i6, 0);
        int m1343k = m1332v.m1343k(C1367j.LinearLayoutCompat_android_orientation, -1);
        if (m1343k >= 0) {
            setOrientation(m1343k);
        }
        int m1343k2 = m1332v.m1343k(C1367j.LinearLayoutCompat_android_gravity, -1);
        if (m1343k2 >= 0) {
            setGravity(m1343k2);
        }
        boolean m1333a = m1332v.m1333a(C1367j.LinearLayoutCompat_android_baselineAligned, true);
        if (!m1333a) {
            setBaselineAligned(m1333a);
        }
        this.f1087k = m1332v.m1341i(C1367j.LinearLayoutCompat_android_weightSum, -1.0f);
        this.f1082f = m1332v.m1343k(C1367j.LinearLayoutCompat_android_baselineAlignedChildIndex, -1);
        this.f1088l = m1332v.m1333a(C1367j.LinearLayoutCompat_measureWithLargestChild, false);
        setDividerDrawable(m1332v.m1339g(C1367j.LinearLayoutCompat_divider));
        this.f1094r = m1332v.m1343k(C1367j.LinearLayoutCompat_showDividers, 0);
        this.f1095s = m1332v.m1338f(C1367j.LinearLayoutCompat_dividerPadding, 0);
        m1332v.m1352w();
    }

    /* renamed from: i */
    private void m934i(int i6, int i7) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824);
        for (int i8 = 0; i8 < i6; i8++) {
            View m944q = m944q(i8);
            if (m944q.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) m944q.getLayoutParams();
                if (((LinearLayout.LayoutParams) layoutParams).height == -1) {
                    int i9 = ((LinearLayout.LayoutParams) layoutParams).width;
                    ((LinearLayout.LayoutParams) layoutParams).width = m944q.getMeasuredWidth();
                    measureChildWithMargins(m944q, i7, 0, makeMeasureSpec, 0);
                    ((LinearLayout.LayoutParams) layoutParams).width = i9;
                }
            }
        }
    }

    /* renamed from: j */
    private void m935j(int i6, int i7) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824);
        for (int i8 = 0; i8 < i6; i8++) {
            View m944q = m944q(i8);
            if (m944q.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) m944q.getLayoutParams();
                if (((LinearLayout.LayoutParams) layoutParams).width == -1) {
                    int i9 = ((LinearLayout.LayoutParams) layoutParams).height;
                    ((LinearLayout.LayoutParams) layoutParams).height = m944q.getMeasuredHeight();
                    measureChildWithMargins(m944q, makeMeasureSpec, 0, i7, 0);
                    ((LinearLayout.LayoutParams) layoutParams).height = i9;
                }
            }
        }
    }

    /* renamed from: y */
    private void m936y(View view, int i6, int i7, int i8, int i9) {
        view.layout(i6, i7, i8 + i6, i9 + i7);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    /* renamed from: e */
    void m937e(Canvas canvas) {
        int right;
        int left;
        int i6;
        int virtualChildCount = getVirtualChildCount();
        boolean m1512b = C0352w2.m1512b(this);
        for (int i7 = 0; i7 < virtualChildCount; i7++) {
            View m944q = m944q(i7);
            if (m944q != null && m944q.getVisibility() != 8 && m945r(i7)) {
                LayoutParams layoutParams = (LayoutParams) m944q.getLayoutParams();
                m940h(canvas, m1512b ? m944q.getRight() + ((LinearLayout.LayoutParams) layoutParams).rightMargin : (m944q.getLeft() - ((LinearLayout.LayoutParams) layoutParams).leftMargin) - this.f1092p);
            }
        }
        if (m945r(virtualChildCount)) {
            View m944q2 = m944q(virtualChildCount - 1);
            if (m944q2 != null) {
                LayoutParams layoutParams2 = (LayoutParams) m944q2.getLayoutParams();
                if (m1512b) {
                    left = m944q2.getLeft();
                    i6 = ((LinearLayout.LayoutParams) layoutParams2).leftMargin;
                    right = (left - i6) - this.f1092p;
                } else {
                    right = m944q2.getRight() + ((LinearLayout.LayoutParams) layoutParams2).rightMargin;
                }
            } else if (m1512b) {
                right = getPaddingLeft();
            } else {
                left = getWidth();
                i6 = getPaddingRight();
                right = (left - i6) - this.f1092p;
            }
            m940h(canvas, right);
        }
    }

    /* renamed from: f */
    void m938f(Canvas canvas) {
        int virtualChildCount = getVirtualChildCount();
        for (int i6 = 0; i6 < virtualChildCount; i6++) {
            View m944q = m944q(i6);
            if (m944q != null && m944q.getVisibility() != 8 && m945r(i6)) {
                m939g(canvas, (m944q.getTop() - ((LinearLayout.LayoutParams) ((LayoutParams) m944q.getLayoutParams())).topMargin) - this.f1093q);
            }
        }
        if (m945r(virtualChildCount)) {
            View m944q2 = m944q(virtualChildCount - 1);
            m939g(canvas, m944q2 == null ? (getHeight() - getPaddingBottom()) - this.f1093q : m944q2.getBottom() + ((LinearLayout.LayoutParams) ((LayoutParams) m944q2.getLayoutParams())).bottomMargin);
        }
    }

    /* renamed from: g */
    void m939g(Canvas canvas, int i6) {
        this.f1091o.setBounds(getPaddingLeft() + this.f1095s, i6, (getWidth() - getPaddingRight()) - this.f1095s, this.f1093q + i6);
        this.f1091o.draw(canvas);
    }

    @Override // android.view.View
    public int getBaseline() {
        int i6;
        if (this.f1082f < 0) {
            return super.getBaseline();
        }
        int childCount = getChildCount();
        int i7 = this.f1082f;
        if (childCount <= i7) {
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout set to an index that is out of bounds.");
        }
        View childAt = getChildAt(i7);
        int baseline = childAt.getBaseline();
        if (baseline == -1) {
            if (this.f1082f == 0) {
                return -1;
            }
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout points to a View that doesn't know how to get its baseline.");
        }
        int i8 = this.f1083g;
        if (this.f1084h == 1 && (i6 = this.f1085i & 112) != 48) {
            if (i6 == 16) {
                i8 += ((((getBottom() - getTop()) - getPaddingTop()) - getPaddingBottom()) - this.f1086j) / 2;
            } else if (i6 == 80) {
                i8 = ((getBottom() - getTop()) - getPaddingBottom()) - this.f1086j;
            }
        }
        return i8 + ((LinearLayout.LayoutParams) ((LayoutParams) childAt.getLayoutParams())).topMargin + baseline;
    }

    public int getBaselineAlignedChildIndex() {
        return this.f1082f;
    }

    public Drawable getDividerDrawable() {
        return this.f1091o;
    }

    public int getDividerPadding() {
        return this.f1095s;
    }

    public int getDividerWidth() {
        return this.f1092p;
    }

    public int getGravity() {
        return this.f1085i;
    }

    public int getOrientation() {
        return this.f1084h;
    }

    public int getShowDividers() {
        return this.f1094r;
    }

    int getVirtualChildCount() {
        return getChildCount();
    }

    public float getWeightSum() {
        return this.f1087k;
    }

    /* renamed from: h */
    void m940h(Canvas canvas, int i6) {
        this.f1091o.setBounds(i6, getPaddingTop() + this.f1095s, this.f1092p + i6, (getHeight() - getPaddingBottom()) - this.f1095s);
        this.f1091o.draw(canvas);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateDefaultLayoutParams() {
        int i6 = this.f1084h;
        if (i6 == 0) {
            return new LayoutParams(-2, -2);
        }
        if (i6 == 1) {
            return new LayoutParams(-1, -2);
        }
        return null;
    }

    @Override // android.view.ViewGroup
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new LayoutParams(layoutParams);
    }

    /* renamed from: n */
    int m941n(View view, int i6) {
        return 0;
    }

    /* renamed from: o */
    int m942o(View view) {
        return 0;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.f1091o == null) {
            return;
        }
        if (this.f1084h == 1) {
            m938f(canvas);
        } else {
            m937e(canvas);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        if (this.f1084h == 1) {
            m947t(i6, i7, i8, i9);
        } else {
            m946s(i6, i7, i8, i9);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i6, int i7) {
        if (this.f1084h == 1) {
            m951x(i6, i7);
        } else {
            m949v(i6, i7);
        }
    }

    /* renamed from: p */
    int m943p(View view) {
        return 0;
    }

    /* renamed from: q */
    View m944q(int i6) {
        return getChildAt(i6);
    }

    /* renamed from: r */
    protected boolean m945r(int i6) {
        if (i6 == 0) {
            return (this.f1094r & 1) != 0;
        }
        if (i6 == getChildCount()) {
            return (this.f1094r & 4) != 0;
        }
        if ((this.f1094r & 2) == 0) {
            return false;
        }
        for (int i7 = i6 - 1; i7 >= 0; i7--) {
            if (getChildAt(i7).getVisibility() != 8) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00e3  */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void m946s(int r25, int r26, int r27, int r28) {
        /*
            Method dump skipped, instructions count: 321
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.LinearLayoutCompat.m946s(int, int, int, int):void");
    }

    public void setBaselineAligned(boolean z5) {
        this.f1081c = z5;
    }

    public void setBaselineAlignedChildIndex(int i6) {
        if (i6 >= 0 && i6 < getChildCount()) {
            this.f1082f = i6;
            return;
        }
        throw new IllegalArgumentException("base aligned child index out of range (0, " + getChildCount() + ")");
    }

    public void setDividerDrawable(Drawable drawable) {
        if (drawable == this.f1091o) {
            return;
        }
        this.f1091o = drawable;
        if (drawable != null) {
            this.f1092p = drawable.getIntrinsicWidth();
            this.f1093q = drawable.getIntrinsicHeight();
        } else {
            this.f1092p = 0;
            this.f1093q = 0;
        }
        setWillNotDraw(drawable == null);
        requestLayout();
    }

    public void setDividerPadding(int i6) {
        this.f1095s = i6;
    }

    public void setGravity(int i6) {
        if (this.f1085i != i6) {
            if ((8388615 & i6) == 0) {
                i6 |= 8388611;
            }
            if ((i6 & 112) == 0) {
                i6 |= 48;
            }
            this.f1085i = i6;
            requestLayout();
        }
    }

    public void setHorizontalGravity(int i6) {
        int i7 = i6 & 8388615;
        int i8 = this.f1085i;
        if ((8388615 & i8) != i7) {
            this.f1085i = i7 | ((-8388616) & i8);
            requestLayout();
        }
    }

    public void setMeasureWithLargestChildEnabled(boolean z5) {
        this.f1088l = z5;
    }

    public void setOrientation(int i6) {
        if (this.f1084h != i6) {
            this.f1084h = i6;
            requestLayout();
        }
    }

    public void setShowDividers(int i6) {
        if (i6 != this.f1094r) {
            requestLayout();
        }
        this.f1094r = i6;
    }

    public void setVerticalGravity(int i6) {
        int i7 = i6 & 112;
        int i8 = this.f1085i;
        if ((i8 & 112) != i7) {
            this.f1085i = i7 | (i8 & (-113));
            requestLayout();
        }
    }

    public void setWeightSum(float f6) {
        this.f1087k = Math.max(0.0f, f6);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x009d  */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void m947t(int r18, int r19, int r20, int r21) {
        /*
            r17 = this;
            r6 = r17
            int r7 = r17.getPaddingLeft()
            int r0 = r20 - r18
            int r1 = r17.getPaddingRight()
            int r8 = r0 - r1
            int r0 = r0 - r7
            int r1 = r17.getPaddingRight()
            int r9 = r0 - r1
            int r10 = r17.getVirtualChildCount()
            int r0 = r6.f1085i
            r1 = r0 & 112(0x70, float:1.57E-43)
            r2 = 8388615(0x800007, float:1.1754953E-38)
            r11 = r0 & r2
            r0 = 16
            if (r1 == r0) goto L3b
            r0 = 80
            if (r1 == r0) goto L2f
            int r0 = r17.getPaddingTop()
            goto L47
        L2f:
            int r0 = r17.getPaddingTop()
            int r0 = r0 + r21
            int r0 = r0 - r19
            int r1 = r6.f1086j
            int r0 = r0 - r1
            goto L47
        L3b:
            int r0 = r17.getPaddingTop()
            int r1 = r21 - r19
            int r2 = r6.f1086j
            int r1 = r1 - r2
            int r1 = r1 / 2
            int r0 = r0 + r1
        L47:
            r1 = 0
            r12 = 0
        L49:
            if (r12 >= r10) goto Lc6
            android.view.View r13 = r6.m944q(r12)
            r14 = 1
            if (r13 != 0) goto L59
            int r1 = r6.m950w(r12)
            int r0 = r0 + r1
            goto Lc3
        L59:
            int r1 = r13.getVisibility()
            r2 = 8
            if (r1 == r2) goto Lc3
            int r4 = r13.getMeasuredWidth()
            int r15 = r13.getMeasuredHeight()
            android.view.ViewGroup$LayoutParams r1 = r13.getLayoutParams()
            r5 = r1
            androidx.appcompat.widget.LinearLayoutCompat$LayoutParams r5 = (androidx.appcompat.widget.LinearLayoutCompat.LayoutParams) r5
            int r1 = r5.gravity
            if (r1 >= 0) goto L75
            r1 = r11
        L75:
            int r2 = androidx.core.view.C0664b1.m3557E(r17)
            int r1 = androidx.core.view.C0752r.m4035b(r1, r2)
            r1 = r1 & 7
            if (r1 == r14) goto L8b
            r2 = 5
            if (r1 == r2) goto L88
            int r1 = r5.leftMargin
            int r1 = r1 + r7
            goto L96
        L88:
            int r1 = r8 - r4
            goto L93
        L8b:
            int r1 = r9 - r4
            int r1 = r1 / 2
            int r1 = r1 + r7
            int r2 = r5.leftMargin
            int r1 = r1 + r2
        L93:
            int r2 = r5.rightMargin
            int r1 = r1 - r2
        L96:
            r2 = r1
            boolean r1 = r6.m945r(r12)
            if (r1 == 0) goto La0
            int r1 = r6.f1093q
            int r0 = r0 + r1
        La0:
            int r1 = r5.topMargin
            int r16 = r0 + r1
            int r0 = r6.m942o(r13)
            int r3 = r16 + r0
            r0 = r17
            r1 = r13
            r14 = r5
            r5 = r15
            r0.m936y(r1, r2, r3, r4, r5)
            int r0 = r14.bottomMargin
            int r15 = r15 + r0
            int r0 = r6.m943p(r13)
            int r15 = r15 + r0
            int r16 = r16 + r15
            int r0 = r6.m941n(r13, r12)
            int r12 = r12 + r0
            r0 = r16
        Lc3:
            r1 = 1
            int r12 = r12 + r1
            goto L49
        Lc6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.LinearLayoutCompat.m947t(int, int, int, int):void");
    }

    /* renamed from: u */
    void m948u(View view, int i6, int i7, int i8, int i9, int i10) {
        measureChildWithMargins(view, i7, i8, i9, i10);
    }

    /* JADX WARN: Code restructure failed: missing block: B:174:0x03a0, code lost:
    
        if (r8 > 0) goto L170;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x03ad, code lost:
    
        r8 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x03ae, code lost:
    
        r14.measure(android.view.View.MeasureSpec.makeMeasureSpec(r8, r3), r0);
        r9 = android.view.View.combineMeasuredStates(r9, r14.getMeasuredState() & (-16777216));
        r0 = r0;
        r3 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:208:0x03ab, code lost:
    
        if (r8 < 0) goto L169;
     */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0439  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01ce  */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void m949v(int r38, int r39) {
        /*
            Method dump skipped, instructions count: 1266
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.LinearLayoutCompat.m949v(int, int):void");
    }

    /* renamed from: w */
    int m950w(int i6) {
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:148:0x02ce, code lost:
    
        if (r15 > 0) goto L137;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x02db, code lost:
    
        r15 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x02dc, code lost:
    
        r13.measure(r0, android.view.View.MeasureSpec.makeMeasureSpec(r15, r10));
        r1 = android.view.View.combineMeasuredStates(r1, r13.getMeasuredState() & (-256));
        r0 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x02d9, code lost:
    
        if (r15 < 0) goto L136;
     */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0319  */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void m951x(int r34, int r35) {
        /*
            Method dump skipped, instructions count: 901
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.LinearLayoutCompat.m951x(int, int):void");
    }
}
