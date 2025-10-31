package com.google.android.material.chip;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.core.view.C0664b1;
import androidx.core.view.accessibility.C0634c0;
import com.google.android.material.internal.C1689a;
import com.google.android.material.internal.FlowLayout;
import java.util.List;
import java.util.Set;
import p088m2.C2969c;
import p088m2.C2978l;

/* loaded from: classes.dex */
public class ChipGroup extends FlowLayout {

    /* renamed from: o */
    private static final int f7446o = C2978l.Widget_MaterialComponents_ChipGroup;

    /* renamed from: i */
    private int f7447i;

    /* renamed from: j */
    private int f7448j;

    /* renamed from: k */
    private InterfaceC1600d f7449k;

    /* renamed from: l */
    private final C1689a<Chip> f7450l;

    /* renamed from: m */
    private final int f7451m;

    /* renamed from: n */
    private final ViewGroupOnHierarchyChangeListenerC1601e f7452n;

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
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

    /* renamed from: com.google.android.material.chip.ChipGroup$a */
    class C1597a implements C1689a.b {
        C1597a() {
        }

        @Override // com.google.android.material.internal.C1689a.b
        /* renamed from: a */
        public void mo9040a(Set<Integer> set) {
            if (ChipGroup.this.f7449k != null) {
                InterfaceC1600d interfaceC1600d = ChipGroup.this.f7449k;
                ChipGroup chipGroup = ChipGroup.this;
                interfaceC1600d.mo9041a(chipGroup, chipGroup.f7450l.m9661j(ChipGroup.this));
            }
        }
    }

    /* renamed from: com.google.android.material.chip.ChipGroup$b */
    class C1598b implements InterfaceC1600d {
        C1598b(InterfaceC1599c interfaceC1599c) {
        }

        @Override // com.google.android.material.chip.ChipGroup.InterfaceC1600d
        /* renamed from: a */
        public void mo9041a(ChipGroup chipGroup, List<Integer> list) {
            if (ChipGroup.this.f7450l.m9663l()) {
                ChipGroup.this.getCheckedChipId();
                throw null;
            }
        }
    }

    @Deprecated
    /* renamed from: com.google.android.material.chip.ChipGroup$c */
    public interface InterfaceC1599c {
    }

    /* renamed from: com.google.android.material.chip.ChipGroup$d */
    public interface InterfaceC1600d {
        /* renamed from: a */
        void mo9041a(ChipGroup chipGroup, List<Integer> list);
    }

    /* renamed from: com.google.android.material.chip.ChipGroup$e */
    private class ViewGroupOnHierarchyChangeListenerC1601e implements ViewGroup.OnHierarchyChangeListener {

        /* renamed from: c */
        private ViewGroup.OnHierarchyChangeListener f7455c;

        private ViewGroupOnHierarchyChangeListenerC1601e() {
        }

        /* synthetic */ ViewGroupOnHierarchyChangeListenerC1601e(ChipGroup chipGroup, C1597a c1597a) {
            this();
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewAdded(View view, View view2) {
            if (view == ChipGroup.this && (view2 instanceof Chip)) {
                if (view2.getId() == -1) {
                    view2.setId(C0664b1.m3621m());
                }
                ChipGroup.this.f7450l.m9657e((Chip) view2);
            }
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = this.f7455c;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewAdded(view, view2);
            }
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewRemoved(View view, View view2) {
            ChipGroup chipGroup = ChipGroup.this;
            if (view == chipGroup && (view2 instanceof Chip)) {
                chipGroup.f7450l.m9664n((Chip) view2);
            }
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = this.f7455c;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewRemoved(view, view2);
            }
        }
    }

    public ChipGroup(Context context) {
        this(context, null);
    }

    public ChipGroup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2969c.chipGroupStyle);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public ChipGroup(android.content.Context r9, android.util.AttributeSet r10, int r11) {
        /*
            r8 = this;
            int r4 = com.google.android.material.chip.ChipGroup.f7446o
            android.content.Context r9 = p040f3.C2441a.m13271c(r9, r10, r11, r4)
            r8.<init>(r9, r10, r11)
            com.google.android.material.internal.a r9 = new com.google.android.material.internal.a
            r9.<init>()
            r8.f7450l = r9
            com.google.android.material.chip.ChipGroup$e r6 = new com.google.android.material.chip.ChipGroup$e
            r0 = 0
            r6.<init>(r8, r0)
            r8.f7452n = r6
            android.content.Context r0 = r8.getContext()
            int[] r2 = p088m2.C2979m.ChipGroup
            r7 = 0
            int[] r5 = new int[r7]
            r1 = r10
            r3 = r11
            android.content.res.TypedArray r10 = com.google.android.material.internal.C1690a0.m9678i(r0, r1, r2, r3, r4, r5)
            int r11 = p088m2.C2979m.ChipGroup_chipSpacing
            int r11 = r10.getDimensionPixelOffset(r11, r7)
            int r0 = p088m2.C2979m.ChipGroup_chipSpacingHorizontal
            int r0 = r10.getDimensionPixelOffset(r0, r11)
            r8.setChipSpacingHorizontal(r0)
            int r0 = p088m2.C2979m.ChipGroup_chipSpacingVertical
            int r11 = r10.getDimensionPixelOffset(r0, r11)
            r8.setChipSpacingVertical(r11)
            int r11 = p088m2.C2979m.ChipGroup_singleLine
            boolean r11 = r10.getBoolean(r11, r7)
            r8.setSingleLine(r11)
            int r11 = p088m2.C2979m.ChipGroup_singleSelection
            boolean r11 = r10.getBoolean(r11, r7)
            r8.setSingleSelection(r11)
            int r11 = p088m2.C2979m.ChipGroup_selectionRequired
            boolean r11 = r10.getBoolean(r11, r7)
            r8.setSelectionRequired(r11)
            int r11 = p088m2.C2979m.ChipGroup_checkedChip
            r0 = -1
            int r11 = r10.getResourceId(r11, r0)
            r8.f7451m = r11
            r10.recycle()
            com.google.android.material.chip.ChipGroup$a r10 = new com.google.android.material.chip.ChipGroup$a
            r10.<init>()
            r9.m9665o(r10)
            super.setOnHierarchyChangeListener(r6)
            r9 = 1
            androidx.core.view.C0664b1.m3560F0(r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.chip.ChipGroup.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    private int getVisibleChipCount() {
        int i6 = 0;
        for (int i7 = 0; i7 < getChildCount(); i7++) {
            if ((getChildAt(i7) instanceof Chip) && m9036h(i7)) {
                i6++;
            }
        }
        return i6;
    }

    /* renamed from: h */
    private boolean m9036h(int i6) {
        return getChildAt(i6).getVisibility() == 0;
    }

    @Override // com.google.android.material.internal.FlowLayout
    /* renamed from: c */
    public boolean mo9037c() {
        return super.mo9037c();
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof LayoutParams);
    }

    /* renamed from: g */
    int m9038g(View view) {
        if (!(view instanceof Chip)) {
            return -1;
        }
        int i6 = 0;
        for (int i7 = 0; i7 < getChildCount(); i7++) {
            View childAt = getChildAt(i7);
            if ((childAt instanceof Chip) && m9036h(i7)) {
                if (((Chip) childAt) == view) {
                    return i6;
                }
                i6++;
            }
        }
        return -1;
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new LayoutParams(layoutParams);
    }

    public int getCheckedChipId() {
        return this.f7450l.m9662k();
    }

    public List<Integer> getCheckedChipIds() {
        return this.f7450l.m9661j(this);
    }

    public int getChipSpacingHorizontal() {
        return this.f7447i;
    }

    public int getChipSpacingVertical() {
        return this.f7448j;
    }

    /* renamed from: i */
    public boolean m9039i() {
        return this.f7450l.m9663l();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        int i6 = this.f7451m;
        if (i6 != -1) {
            this.f7450l.m9658f(i6);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        C0634c0.m3407I0(accessibilityNodeInfo).m3458e0(C0634c0.b.m3498b(getRowCount(), mo9037c() ? getVisibleChipCount() : -1, false, m9039i() ? 1 : 2));
    }

    public void setChipSpacing(int i6) {
        setChipSpacingHorizontal(i6);
        setChipSpacingVertical(i6);
    }

    public void setChipSpacingHorizontal(int i6) {
        if (this.f7447i != i6) {
            this.f7447i = i6;
            setItemSpacing(i6);
            requestLayout();
        }
    }

    public void setChipSpacingHorizontalResource(int i6) {
        setChipSpacingHorizontal(getResources().getDimensionPixelOffset(i6));
    }

    public void setChipSpacingResource(int i6) {
        setChipSpacing(getResources().getDimensionPixelOffset(i6));
    }

    public void setChipSpacingVertical(int i6) {
        if (this.f7448j != i6) {
            this.f7448j = i6;
            setLineSpacing(i6);
            requestLayout();
        }
    }

    public void setChipSpacingVerticalResource(int i6) {
        setChipSpacingVertical(getResources().getDimensionPixelOffset(i6));
    }

    @Deprecated
    public void setDividerDrawableHorizontal(Drawable drawable) {
        throw new UnsupportedOperationException("Changing divider drawables have no effect. ChipGroup do not use divider drawables as spacing.");
    }

    @Deprecated
    public void setDividerDrawableVertical(Drawable drawable) {
        throw new UnsupportedOperationException("Changing divider drawables have no effect. ChipGroup do not use divider drawables as spacing.");
    }

    @Deprecated
    public void setFlexWrap(int i6) {
        throw new UnsupportedOperationException("Changing flex wrap not allowed. ChipGroup exposes a singleLine attribute instead.");
    }

    @Deprecated
    public void setOnCheckedChangeListener(InterfaceC1599c interfaceC1599c) {
        if (interfaceC1599c == null) {
            setOnCheckedStateChangeListener(null);
        } else {
            setOnCheckedStateChangeListener(new C1598b(interfaceC1599c));
        }
    }

    public void setOnCheckedStateChangeListener(InterfaceC1600d interfaceC1600d) {
        this.f7449k = interfaceC1600d;
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.f7452n.f7455c = onHierarchyChangeListener;
    }

    public void setSelectionRequired(boolean z5) {
        this.f7450l.m9666p(z5);
    }

    @Deprecated
    public void setShowDividerHorizontal(int i6) {
        throw new UnsupportedOperationException("Changing divider modes has no effect. ChipGroup do not use divider drawables as spacing.");
    }

    @Deprecated
    public void setShowDividerVertical(int i6) {
        throw new UnsupportedOperationException("Changing divider modes has no effect. ChipGroup do not use divider drawables as spacing.");
    }

    public void setSingleLine(int i6) {
        setSingleLine(getResources().getBoolean(i6));
    }

    @Override // com.google.android.material.internal.FlowLayout
    public void setSingleLine(boolean z5) {
        super.setSingleLine(z5);
    }

    public void setSingleSelection(int i6) {
        setSingleSelection(getResources().getBoolean(i6));
    }

    public void setSingleSelection(boolean z5) {
        this.f7450l.m9667q(z5);
    }
}
