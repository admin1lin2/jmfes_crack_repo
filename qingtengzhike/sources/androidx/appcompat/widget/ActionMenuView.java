package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewDebug;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.view.menu.C0168g;
import androidx.appcompat.view.menu.C0170i;
import androidx.appcompat.view.menu.InterfaceC0174m;
import androidx.appcompat.view.menu.InterfaceC0175n;
import androidx.appcompat.widget.LinearLayoutCompat;

/* loaded from: classes.dex */
public class ActionMenuView extends LinearLayoutCompat implements C0168g.b, InterfaceC0175n {

    /* renamed from: A */
    private boolean f945A;

    /* renamed from: B */
    private int f946B;

    /* renamed from: C */
    private int f947C;

    /* renamed from: D */
    private int f948D;

    /* renamed from: E */
    InterfaceC0197d f949E;

    /* renamed from: t */
    private C0168g f950t;

    /* renamed from: u */
    private Context f951u;

    /* renamed from: v */
    private int f952v;

    /* renamed from: w */
    private boolean f953w;

    /* renamed from: x */
    private ActionMenuPresenter f954x;

    /* renamed from: y */
    private InterfaceC0174m.a f955y;

    /* renamed from: z */
    C0168g.a f956z;

    public static class LayoutParams extends LinearLayoutCompat.LayoutParams {

        /* renamed from: a */
        @ViewDebug.ExportedProperty
        public boolean f957a;

        /* renamed from: b */
        @ViewDebug.ExportedProperty
        public int f958b;

        /* renamed from: c */
        @ViewDebug.ExportedProperty
        public int f959c;

        /* renamed from: d */
        @ViewDebug.ExportedProperty
        public boolean f960d;

        /* renamed from: e */
        @ViewDebug.ExportedProperty
        public boolean f961e;

        /* renamed from: f */
        boolean f962f;

        public LayoutParams(int i6, int i7) {
            super(i6, i7);
            this.f957a = false;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public LayoutParams(LayoutParams layoutParams) {
            super(layoutParams);
            this.f957a = layoutParams.f957a;
        }
    }

    /* renamed from: androidx.appcompat.widget.ActionMenuView$a */
    public interface InterfaceC0194a {
        /* renamed from: a */
        boolean mo611a();

        /* renamed from: b */
        boolean mo612b();
    }

    /* renamed from: androidx.appcompat.widget.ActionMenuView$b */
    private static class C0195b implements InterfaceC0174m.a {
        C0195b() {
        }

        @Override // androidx.appcompat.view.menu.InterfaceC0174m.a
        /* renamed from: b */
        public void mo423b(C0168g c0168g, boolean z5) {
        }

        @Override // androidx.appcompat.view.menu.InterfaceC0174m.a
        /* renamed from: c */
        public boolean mo424c(C0168g c0168g) {
            return false;
        }
    }

    /* renamed from: androidx.appcompat.widget.ActionMenuView$c */
    private class C0196c implements C0168g.a {
        C0196c() {
        }

        @Override // androidx.appcompat.view.menu.C0168g.a
        /* renamed from: a */
        public boolean mo376a(C0168g c0168g, MenuItem menuItem) {
            InterfaceC0197d interfaceC0197d = ActionMenuView.this.f949E;
            return interfaceC0197d != null && interfaceC0197d.onMenuItemClick(menuItem);
        }

        @Override // androidx.appcompat.view.menu.C0168g.a
        /* renamed from: b */
        public void mo377b(C0168g c0168g) {
            C0168g.a aVar = ActionMenuView.this.f956z;
            if (aVar != null) {
                aVar.mo377b(c0168g);
            }
        }
    }

    /* renamed from: androidx.appcompat.widget.ActionMenuView$d */
    public interface InterfaceC0197d {
        boolean onMenuItemClick(MenuItem menuItem);
    }

    public ActionMenuView(Context context) {
        this(context, null);
    }

    public ActionMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBaselineAligned(false);
        float f6 = context.getResources().getDisplayMetrics().density;
        this.f947C = (int) (56.0f * f6);
        this.f948D = (int) (f6 * 4.0f);
        this.f951u = context;
        this.f952v = 0;
    }

    /* renamed from: J */
    static int m868J(View view, int i6, int i7, int i8, int i9) {
        int i10;
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i8) - i9, View.MeasureSpec.getMode(i8));
        ActionMenuItemView actionMenuItemView = view instanceof ActionMenuItemView ? (ActionMenuItemView) view : null;
        boolean z5 = actionMenuItemView != null && actionMenuItemView.m615f();
        if (i7 > 0) {
            i10 = 2;
            if (!z5 || i7 >= 2) {
                view.measure(View.MeasureSpec.makeMeasureSpec(i7 * i6, Integer.MIN_VALUE), makeMeasureSpec);
                int measuredWidth = view.getMeasuredWidth();
                int i11 = measuredWidth / i6;
                if (measuredWidth % i6 != 0) {
                    i11++;
                }
                if (!z5 || i11 >= 2) {
                    i10 = i11;
                }
                layoutParams.f960d = layoutParams.f957a && z5;
                layoutParams.f958b = i10;
                view.measure(View.MeasureSpec.makeMeasureSpec(i6 * i10, 1073741824), makeMeasureSpec);
                return i10;
            }
        }
        i10 = 0;
        layoutParams.f960d = layoutParams.f957a && z5;
        layoutParams.f958b = i10;
        view.measure(View.MeasureSpec.makeMeasureSpec(i6 * i10, 1073741824), makeMeasureSpec);
        return i10;
    }

    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9, types: [boolean, int] */
    /* renamed from: K */
    private void m869K(int i6, int i7) {
        int i8;
        int i9;
        boolean z5;
        int i10;
        boolean z6;
        boolean z7;
        int i11;
        ?? r14;
        int mode = View.MeasureSpec.getMode(i7);
        int size = View.MeasureSpec.getSize(i6);
        int size2 = View.MeasureSpec.getSize(i7);
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i7, paddingTop, -2);
        int i12 = size - paddingLeft;
        int i13 = this.f947C;
        int i14 = i12 / i13;
        int i15 = i12 % i13;
        if (i14 == 0) {
            setMeasuredDimension(i12, 0);
            return;
        }
        int i16 = i13 + (i15 / i14);
        int childCount = getChildCount();
        int i17 = 0;
        int i18 = 0;
        boolean z8 = false;
        int i19 = 0;
        int i20 = 0;
        int i21 = 0;
        long j6 = 0;
        while (i18 < childCount) {
            View childAt = getChildAt(i18);
            int i22 = size2;
            if (childAt.getVisibility() != 8) {
                boolean z9 = childAt instanceof ActionMenuItemView;
                int i23 = i19 + 1;
                if (z9) {
                    int i24 = this.f948D;
                    i11 = i23;
                    r14 = 0;
                    childAt.setPadding(i24, 0, i24, 0);
                } else {
                    i11 = i23;
                    r14 = 0;
                }
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                layoutParams.f962f = r14;
                layoutParams.f959c = r14;
                layoutParams.f958b = r14;
                layoutParams.f960d = r14;
                ((LinearLayout.LayoutParams) layoutParams).leftMargin = r14;
                ((LinearLayout.LayoutParams) layoutParams).rightMargin = r14;
                layoutParams.f961e = z9 && ((ActionMenuItemView) childAt).m615f();
                int m868J = m868J(childAt, i16, layoutParams.f957a ? 1 : i14, childMeasureSpec, paddingTop);
                i20 = Math.max(i20, m868J);
                if (layoutParams.f960d) {
                    i21++;
                }
                if (layoutParams.f957a) {
                    z8 = true;
                }
                i14 -= m868J;
                i17 = Math.max(i17, childAt.getMeasuredHeight());
                if (m868J == 1) {
                    j6 |= 1 << i18;
                    i17 = i17;
                }
                i19 = i11;
            }
            i18++;
            size2 = i22;
        }
        int i25 = size2;
        boolean z10 = z8 && i19 == 2;
        boolean z11 = false;
        while (i21 > 0 && i14 > 0) {
            int i26 = 0;
            int i27 = 0;
            int i28 = Integer.MAX_VALUE;
            long j7 = 0;
            while (i27 < childCount) {
                boolean z12 = z11;
                LayoutParams layoutParams2 = (LayoutParams) getChildAt(i27).getLayoutParams();
                int i29 = i17;
                if (layoutParams2.f960d) {
                    int i30 = layoutParams2.f958b;
                    if (i30 < i28) {
                        j7 = 1 << i27;
                        i28 = i30;
                        i26 = 1;
                    } else if (i30 == i28) {
                        i26++;
                        j7 |= 1 << i27;
                    }
                }
                i27++;
                i17 = i29;
                z11 = z12;
            }
            z5 = z11;
            i10 = i17;
            j6 |= j7;
            if (i26 > i14) {
                i8 = mode;
                i9 = i12;
                break;
            }
            int i31 = i28 + 1;
            int i32 = 0;
            while (i32 < childCount) {
                View childAt2 = getChildAt(i32);
                LayoutParams layoutParams3 = (LayoutParams) childAt2.getLayoutParams();
                int i33 = i12;
                int i34 = mode;
                long j8 = 1 << i32;
                if ((j7 & j8) == 0) {
                    if (layoutParams3.f958b == i31) {
                        j6 |= j8;
                    }
                    z7 = z10;
                } else {
                    if (z10 && layoutParams3.f961e && i14 == 1) {
                        int i35 = this.f948D;
                        z7 = z10;
                        childAt2.setPadding(i35 + i16, 0, i35, 0);
                    } else {
                        z7 = z10;
                    }
                    layoutParams3.f958b++;
                    layoutParams3.f962f = true;
                    i14--;
                }
                i32++;
                mode = i34;
                i12 = i33;
                z10 = z7;
            }
            i17 = i10;
            z11 = true;
        }
        i8 = mode;
        i9 = i12;
        z5 = z11;
        i10 = i17;
        boolean z13 = !z8 && i19 == 1;
        if (i14 <= 0 || j6 == 0 || (i14 >= i19 - 1 && !z13 && i20 <= 1)) {
            z6 = z5;
        } else {
            float bitCount = Long.bitCount(j6);
            if (!z13) {
                if ((j6 & 1) != 0 && !((LayoutParams) getChildAt(0).getLayoutParams()).f961e) {
                    bitCount -= 0.5f;
                }
                int i36 = childCount - 1;
                if ((j6 & (1 << i36)) != 0 && !((LayoutParams) getChildAt(i36).getLayoutParams()).f961e) {
                    bitCount -= 0.5f;
                }
            }
            int i37 = bitCount > 0.0f ? (int) ((i14 * i16) / bitCount) : 0;
            z6 = z5;
            for (int i38 = 0; i38 < childCount; i38++) {
                if ((j6 & (1 << i38)) != 0) {
                    View childAt3 = getChildAt(i38);
                    LayoutParams layoutParams4 = (LayoutParams) childAt3.getLayoutParams();
                    if (childAt3 instanceof ActionMenuItemView) {
                        layoutParams4.f959c = i37;
                        layoutParams4.f962f = true;
                        if (i38 == 0 && !layoutParams4.f961e) {
                            ((LinearLayout.LayoutParams) layoutParams4).leftMargin = (-i37) / 2;
                        }
                    } else if (layoutParams4.f957a) {
                        layoutParams4.f959c = i37;
                        layoutParams4.f962f = true;
                        ((LinearLayout.LayoutParams) layoutParams4).rightMargin = (-i37) / 2;
                    } else {
                        if (i38 != 0) {
                            ((LinearLayout.LayoutParams) layoutParams4).leftMargin = i37 / 2;
                        }
                        if (i38 != childCount - 1) {
                            ((LinearLayout.LayoutParams) layoutParams4).rightMargin = i37 / 2;
                        }
                    }
                    z6 = true;
                }
            }
        }
        if (z6) {
            for (int i39 = 0; i39 < childCount; i39++) {
                View childAt4 = getChildAt(i39);
                LayoutParams layoutParams5 = (LayoutParams) childAt4.getLayoutParams();
                if (layoutParams5.f962f) {
                    childAt4.measure(View.MeasureSpec.makeMeasureSpec((layoutParams5.f958b * i16) + layoutParams5.f959c, 1073741824), childMeasureSpec);
                }
            }
        }
        setMeasuredDimension(i9, i8 != 1073741824 ? i10 : i25);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.LinearLayoutCompat
    /* renamed from: A, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateDefaultLayoutParams() {
        LayoutParams layoutParams = new LayoutParams(-2, -2);
        ((LinearLayout.LayoutParams) layoutParams).gravity = 16;
        return layoutParams;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat
    /* renamed from: B, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.LinearLayoutCompat
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams == null) {
            return generateDefaultLayoutParams();
        }
        LayoutParams layoutParams2 = layoutParams instanceof LayoutParams ? new LayoutParams((LayoutParams) layoutParams) : new LayoutParams(layoutParams);
        if (((LinearLayout.LayoutParams) layoutParams2).gravity <= 0) {
            ((LinearLayout.LayoutParams) layoutParams2).gravity = 16;
        }
        return layoutParams2;
    }

    /* renamed from: D */
    public LayoutParams m873D() {
        LayoutParams generateDefaultLayoutParams = generateDefaultLayoutParams();
        generateDefaultLayoutParams.f957a = true;
        return generateDefaultLayoutParams;
    }

    /* renamed from: E */
    protected boolean m874E(int i6) {
        boolean z5 = false;
        if (i6 == 0) {
            return false;
        }
        KeyEvent.Callback childAt = getChildAt(i6 - 1);
        KeyEvent.Callback childAt2 = getChildAt(i6);
        if (i6 < getChildCount() && (childAt instanceof InterfaceC0194a)) {
            z5 = false | ((InterfaceC0194a) childAt).mo611a();
        }
        return (i6 <= 0 || !(childAt2 instanceof InterfaceC0194a)) ? z5 : z5 | ((InterfaceC0194a) childAt2).mo612b();
    }

    /* renamed from: F */
    public boolean m875F() {
        ActionMenuPresenter actionMenuPresenter = this.f954x;
        return actionMenuPresenter != null && actionMenuPresenter.m854E();
    }

    /* renamed from: G */
    public boolean m876G() {
        ActionMenuPresenter actionMenuPresenter = this.f954x;
        return actionMenuPresenter != null && actionMenuPresenter.m856G();
    }

    /* renamed from: H */
    public boolean m877H() {
        ActionMenuPresenter actionMenuPresenter = this.f954x;
        return actionMenuPresenter != null && actionMenuPresenter.m857H();
    }

    /* renamed from: I */
    public boolean m878I() {
        return this.f953w;
    }

    /* renamed from: L */
    public C0168g m879L() {
        return this.f950t;
    }

    /* renamed from: M */
    public boolean m880M() {
        ActionMenuPresenter actionMenuPresenter = this.f954x;
        return actionMenuPresenter != null && actionMenuPresenter.m863N();
    }

    @Override // androidx.appcompat.view.menu.C0168g.b
    /* renamed from: a */
    public boolean mo619a(C0170i c0170i) {
        return this.f950t.m710N(c0170i, 0);
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0175n
    /* renamed from: b */
    public void mo620b(C0168g c0168g) {
        this.f950t = c0168g;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    public Menu getMenu() {
        if (this.f950t == null) {
            Context context = getContext();
            C0168g c0168g = new C0168g(context);
            this.f950t = c0168g;
            c0168g.mo717V(new C0196c());
            ActionMenuPresenter actionMenuPresenter = new ActionMenuPresenter(context);
            this.f954x = actionMenuPresenter;
            actionMenuPresenter.m862M(true);
            ActionMenuPresenter actionMenuPresenter2 = this.f954x;
            InterfaceC0174m.a aVar = this.f955y;
            if (aVar == null) {
                aVar = new C0195b();
            }
            actionMenuPresenter2.mo640m(aVar);
            this.f950t.m725c(this.f954x, this.f951u);
            this.f954x.m860K(this);
        }
        return this.f950t;
    }

    public Drawable getOverflowIcon() {
        getMenu();
        return this.f954x.m853D();
    }

    public int getPopupTheme() {
        return this.f952v;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ActionMenuPresenter actionMenuPresenter = this.f954x;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.mo636g(false);
            if (this.f954x.m857H()) {
                this.f954x.m854E();
                this.f954x.m863N();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m884z();
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        int width;
        int i10;
        if (!this.f945A) {
            super.onLayout(z5, i6, i7, i8, i9);
            return;
        }
        int childCount = getChildCount();
        int i11 = (i9 - i7) / 2;
        int dividerWidth = getDividerWidth();
        int i12 = i8 - i6;
        int paddingRight = (i12 - getPaddingRight()) - getPaddingLeft();
        boolean m1512b = C0352w2.m1512b(this);
        int i13 = 0;
        int i14 = 0;
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt = getChildAt(i15);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (layoutParams.f957a) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (m874E(i15)) {
                        measuredWidth += dividerWidth;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (m1512b) {
                        i10 = getPaddingLeft() + ((LinearLayout.LayoutParams) layoutParams).leftMargin;
                        width = i10 + measuredWidth;
                    } else {
                        width = (getWidth() - getPaddingRight()) - ((LinearLayout.LayoutParams) layoutParams).rightMargin;
                        i10 = width - measuredWidth;
                    }
                    int i16 = i11 - (measuredHeight / 2);
                    childAt.layout(i10, i16, width, measuredHeight + i16);
                    paddingRight -= measuredWidth;
                    i13 = 1;
                } else {
                    paddingRight -= (childAt.getMeasuredWidth() + ((LinearLayout.LayoutParams) layoutParams).leftMargin) + ((LinearLayout.LayoutParams) layoutParams).rightMargin;
                    m874E(i15);
                    i14++;
                }
            }
        }
        if (childCount == 1 && i13 == 0) {
            View childAt2 = getChildAt(0);
            int measuredWidth2 = childAt2.getMeasuredWidth();
            int measuredHeight2 = childAt2.getMeasuredHeight();
            int i17 = (i12 / 2) - (measuredWidth2 / 2);
            int i18 = i11 - (measuredHeight2 / 2);
            childAt2.layout(i17, i18, measuredWidth2 + i17, measuredHeight2 + i18);
            return;
        }
        int i19 = i14 - (i13 ^ 1);
        int max = Math.max(0, i19 > 0 ? paddingRight / i19 : 0);
        if (m1512b) {
            int width2 = getWidth() - getPaddingRight();
            for (int i20 = 0; i20 < childCount; i20++) {
                View childAt3 = getChildAt(i20);
                LayoutParams layoutParams2 = (LayoutParams) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8 && !layoutParams2.f957a) {
                    int i21 = width2 - ((LinearLayout.LayoutParams) layoutParams2).rightMargin;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i22 = i11 - (measuredHeight3 / 2);
                    childAt3.layout(i21 - measuredWidth3, i22, i21, measuredHeight3 + i22);
                    width2 = i21 - ((measuredWidth3 + ((LinearLayout.LayoutParams) layoutParams2).leftMargin) + max);
                }
            }
            return;
        }
        int paddingLeft = getPaddingLeft();
        for (int i23 = 0; i23 < childCount; i23++) {
            View childAt4 = getChildAt(i23);
            LayoutParams layoutParams3 = (LayoutParams) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !layoutParams3.f957a) {
                int i24 = paddingLeft + ((LinearLayout.LayoutParams) layoutParams3).leftMargin;
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i25 = i11 - (measuredHeight4 / 2);
                childAt4.layout(i24, i25, i24 + measuredWidth4, measuredHeight4 + i25);
                paddingLeft = i24 + measuredWidth4 + ((LinearLayout.LayoutParams) layoutParams3).rightMargin + max;
            }
        }
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.View
    protected void onMeasure(int i6, int i7) {
        C0168g c0168g;
        boolean z5 = this.f945A;
        boolean z6 = View.MeasureSpec.getMode(i6) == 1073741824;
        this.f945A = z6;
        if (z5 != z6) {
            this.f946B = 0;
        }
        int size = View.MeasureSpec.getSize(i6);
        if (this.f945A && (c0168g = this.f950t) != null && size != this.f946B) {
            this.f946B = size;
            c0168g.mo709M(true);
        }
        int childCount = getChildCount();
        if (this.f945A && childCount > 0) {
            m869K(i6, i7);
            return;
        }
        for (int i8 = 0; i8 < childCount; i8++) {
            LayoutParams layoutParams = (LayoutParams) getChildAt(i8).getLayoutParams();
            ((LinearLayout.LayoutParams) layoutParams).rightMargin = 0;
            ((LinearLayout.LayoutParams) layoutParams).leftMargin = 0;
        }
        super.onMeasure(i6, i7);
    }

    public void setExpandedActionViewsExclusive(boolean z5) {
        this.f954x.m859J(z5);
    }

    public void setMenuCallbacks(InterfaceC0174m.a aVar, C0168g.a aVar2) {
        this.f955y = aVar;
        this.f956z = aVar2;
    }

    public void setOnMenuItemClickListener(InterfaceC0197d interfaceC0197d) {
        this.f949E = interfaceC0197d;
    }

    public void setOverflowIcon(Drawable drawable) {
        getMenu();
        this.f954x.m861L(drawable);
    }

    public void setOverflowReserved(boolean z5) {
        this.f953w = z5;
    }

    public void setPopupTheme(int i6) {
        if (this.f952v != i6) {
            this.f952v = i6;
            if (i6 == 0) {
                this.f951u = getContext();
            } else {
                this.f951u = new ContextThemeWrapper(getContext(), i6);
            }
        }
    }

    public void setPresenter(ActionMenuPresenter actionMenuPresenter) {
        this.f954x = actionMenuPresenter;
        actionMenuPresenter.m860K(this);
    }

    /* renamed from: z */
    public void m884z() {
        ActionMenuPresenter actionMenuPresenter = this.f954x;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.m852B();
        }
    }
}
