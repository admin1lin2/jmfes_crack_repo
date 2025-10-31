package com.google.android.material.button;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import androidx.core.view.C0623a;
import androidx.core.view.C0664b1;
import androidx.core.view.C0767u;
import androidx.core.view.accessibility.C0634c0;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.internal.C1698e0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeMap;
import p026d3.C2358a;
import p026d3.C2370m;
import p026d3.InterfaceC2360c;
import p088m2.C2969c;
import p088m2.C2978l;

/* loaded from: classes.dex */
public class MaterialButtonToggleGroup extends LinearLayout {

    /* renamed from: o */
    private static final int f7315o = C2978l.Widget_MaterialComponents_MaterialButtonToggleGroup;

    /* renamed from: c */
    private final List<C1581c> f7316c;

    /* renamed from: f */
    private final C1583e f7317f;

    /* renamed from: g */
    private final LinkedHashSet<InterfaceC1582d> f7318g;

    /* renamed from: h */
    private final Comparator<MaterialButton> f7319h;

    /* renamed from: i */
    private Integer[] f7320i;

    /* renamed from: j */
    private boolean f7321j;

    /* renamed from: k */
    private boolean f7322k;

    /* renamed from: l */
    private boolean f7323l;

    /* renamed from: m */
    private final int f7324m;

    /* renamed from: n */
    private Set<Integer> f7325n;

    /* renamed from: com.google.android.material.button.MaterialButtonToggleGroup$a */
    class C1579a implements Comparator<MaterialButton> {
        C1579a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(MaterialButton materialButton, MaterialButton materialButton2) {
            int compareTo = Boolean.valueOf(materialButton.isChecked()).compareTo(Boolean.valueOf(materialButton2.isChecked()));
            if (compareTo != 0) {
                return compareTo;
            }
            int compareTo2 = Boolean.valueOf(materialButton.isPressed()).compareTo(Boolean.valueOf(materialButton2.isPressed()));
            return compareTo2 != 0 ? compareTo2 : Integer.valueOf(MaterialButtonToggleGroup.this.indexOfChild(materialButton)).compareTo(Integer.valueOf(MaterialButtonToggleGroup.this.indexOfChild(materialButton2)));
        }
    }

    /* renamed from: com.google.android.material.button.MaterialButtonToggleGroup$b */
    class C1580b extends C0623a {
        C1580b() {
        }

        @Override // androidx.core.view.C0623a
        /* renamed from: g */
        public void mo3371g(View view, C0634c0 c0634c0) {
            super.mo3371g(view, c0634c0);
            c0634c0.m3460f0(C0634c0.c.m3499a(0, 1, MaterialButtonToggleGroup.this.m8855i(view), 1, false, ((MaterialButton) view).isChecked()));
        }
    }

    /* renamed from: com.google.android.material.button.MaterialButtonToggleGroup$c */
    private static class C1581c {

        /* renamed from: e */
        private static final InterfaceC2360c f7328e = new C2358a(0.0f);

        /* renamed from: a */
        InterfaceC2360c f7329a;

        /* renamed from: b */
        InterfaceC2360c f7330b;

        /* renamed from: c */
        InterfaceC2360c f7331c;

        /* renamed from: d */
        InterfaceC2360c f7332d;

        C1581c(InterfaceC2360c interfaceC2360c, InterfaceC2360c interfaceC2360c2, InterfaceC2360c interfaceC2360c3, InterfaceC2360c interfaceC2360c4) {
            this.f7329a = interfaceC2360c;
            this.f7330b = interfaceC2360c3;
            this.f7331c = interfaceC2360c4;
            this.f7332d = interfaceC2360c2;
        }

        /* renamed from: a */
        public static C1581c m8869a(C1581c c1581c) {
            InterfaceC2360c interfaceC2360c = f7328e;
            return new C1581c(interfaceC2360c, c1581c.f7332d, interfaceC2360c, c1581c.f7331c);
        }

        /* renamed from: b */
        public static C1581c m8870b(C1581c c1581c, View view) {
            return C1698e0.m9806n(view) ? m8871c(c1581c) : m8872d(c1581c);
        }

        /* renamed from: c */
        public static C1581c m8871c(C1581c c1581c) {
            InterfaceC2360c interfaceC2360c = c1581c.f7329a;
            InterfaceC2360c interfaceC2360c2 = c1581c.f7332d;
            InterfaceC2360c interfaceC2360c3 = f7328e;
            return new C1581c(interfaceC2360c, interfaceC2360c2, interfaceC2360c3, interfaceC2360c3);
        }

        /* renamed from: d */
        public static C1581c m8872d(C1581c c1581c) {
            InterfaceC2360c interfaceC2360c = f7328e;
            return new C1581c(interfaceC2360c, interfaceC2360c, c1581c.f7330b, c1581c.f7331c);
        }

        /* renamed from: e */
        public static C1581c m8873e(C1581c c1581c, View view) {
            return C1698e0.m9806n(view) ? m8872d(c1581c) : m8871c(c1581c);
        }

        /* renamed from: f */
        public static C1581c m8874f(C1581c c1581c) {
            InterfaceC2360c interfaceC2360c = c1581c.f7329a;
            InterfaceC2360c interfaceC2360c2 = f7328e;
            return new C1581c(interfaceC2360c, interfaceC2360c2, c1581c.f7330b, interfaceC2360c2);
        }
    }

    /* renamed from: com.google.android.material.button.MaterialButtonToggleGroup$d */
    public interface InterfaceC1582d {
        /* renamed from: a */
        void mo8875a(MaterialButtonToggleGroup materialButtonToggleGroup, int i6, boolean z5);
    }

    /* renamed from: com.google.android.material.button.MaterialButtonToggleGroup$e */
    private class C1583e implements MaterialButton.InterfaceC1578b {
        private C1583e() {
        }

        /* synthetic */ C1583e(MaterialButtonToggleGroup materialButtonToggleGroup, C1579a c1579a) {
            this();
        }

        @Override // com.google.android.material.button.MaterialButton.InterfaceC1578b
        /* renamed from: a */
        public void mo8848a(MaterialButton materialButton, boolean z5) {
            MaterialButtonToggleGroup.this.invalidate();
        }
    }

    public MaterialButtonToggleGroup(Context context) {
        this(context, null);
    }

    public MaterialButtonToggleGroup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2969c.materialButtonToggleGroupStyle);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public MaterialButtonToggleGroup(android.content.Context r7, android.util.AttributeSet r8, int r9) {
        /*
            r6 = this;
            int r4 = com.google.android.material.button.MaterialButtonToggleGroup.f7315o
            android.content.Context r7 = p040f3.C2441a.m13271c(r7, r8, r9, r4)
            r6.<init>(r7, r8, r9)
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            r6.f7316c = r7
            com.google.android.material.button.MaterialButtonToggleGroup$e r7 = new com.google.android.material.button.MaterialButtonToggleGroup$e
            r0 = 0
            r7.<init>(r6, r0)
            r6.f7317f = r7
            java.util.LinkedHashSet r7 = new java.util.LinkedHashSet
            r7.<init>()
            r6.f7318g = r7
            com.google.android.material.button.MaterialButtonToggleGroup$a r7 = new com.google.android.material.button.MaterialButtonToggleGroup$a
            r7.<init>()
            r6.f7319h = r7
            r7 = 0
            r6.f7321j = r7
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            r6.f7325n = r0
            android.content.Context r0 = r6.getContext()
            int[] r2 = p088m2.C2979m.MaterialButtonToggleGroup
            int[] r5 = new int[r7]
            r1 = r8
            r3 = r9
            android.content.res.TypedArray r8 = com.google.android.material.internal.C1690a0.m9678i(r0, r1, r2, r3, r4, r5)
            int r9 = p088m2.C2979m.MaterialButtonToggleGroup_singleSelection
            boolean r9 = r8.getBoolean(r9, r7)
            r6.setSingleSelection(r9)
            int r9 = p088m2.C2979m.MaterialButtonToggleGroup_checkedButton
            r0 = -1
            int r9 = r8.getResourceId(r9, r0)
            r6.f7324m = r9
            int r9 = p088m2.C2979m.MaterialButtonToggleGroup_selectionRequired
            boolean r7 = r8.getBoolean(r9, r7)
            r6.f7323l = r7
            r7 = 1
            r6.setChildrenDrawingOrderEnabled(r7)
            int r9 = p088m2.C2979m.MaterialButtonToggleGroup_android_enabled
            boolean r9 = r8.getBoolean(r9, r7)
            r6.setEnabled(r9)
            r8.recycle()
            androidx.core.view.C0664b1.m3560F0(r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.button.MaterialButtonToggleGroup.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    /* renamed from: c */
    private void m8850c() {
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        if (firstVisibleChildIndex == -1) {
            return;
        }
        for (int i6 = firstVisibleChildIndex + 1; i6 < getChildCount(); i6++) {
            MaterialButton m8854h = m8854h(i6);
            int min = Math.min(m8854h.getStrokeWidth(), m8854h(i6 - 1).getStrokeWidth());
            LinearLayout.LayoutParams m8851d = m8851d(m8854h);
            if (getOrientation() == 0) {
                C0767u.m4063c(m8851d, 0);
                C0767u.m4064d(m8851d, -min);
                m8851d.topMargin = 0;
            } else {
                m8851d.bottomMargin = 0;
                m8851d.topMargin = -min;
                C0767u.m4064d(m8851d, 0);
            }
            m8854h.setLayoutParams(m8851d);
        }
        m8858n(firstVisibleChildIndex);
    }

    /* renamed from: d */
    private LinearLayout.LayoutParams m8851d(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        return layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : new LinearLayout.LayoutParams(layoutParams.width, layoutParams.height);
    }

    /* renamed from: e */
    private void m8852e(int i6, boolean z5) {
        if (i6 == -1) {
            Log.e("MButtonToggleGroup", "Button ID is not valid: " + i6);
            return;
        }
        HashSet hashSet = new HashSet(this.f7325n);
        if (z5 && !hashSet.contains(Integer.valueOf(i6))) {
            if (this.f7322k && !hashSet.isEmpty()) {
                hashSet.clear();
            }
            hashSet.add(Integer.valueOf(i6));
        } else {
            if (z5 || !hashSet.contains(Integer.valueOf(i6))) {
                return;
            }
            if (!this.f7323l || hashSet.size() > 1) {
                hashSet.remove(Integer.valueOf(i6));
            }
        }
        m8861q(hashSet);
    }

    /* renamed from: g */
    private void m8853g(int i6, boolean z5) {
        Iterator<InterfaceC1582d> it = this.f7318g.iterator();
        while (it.hasNext()) {
            it.next().mo8875a(this, i6, z5);
        }
    }

    private int getFirstVisibleChildIndex() {
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            if (m8857k(i6)) {
                return i6;
            }
        }
        return -1;
    }

    private int getLastVisibleChildIndex() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            if (m8857k(childCount)) {
                return childCount;
            }
        }
        return -1;
    }

    private int getVisibleButtonCount() {
        int i6 = 0;
        for (int i7 = 0; i7 < getChildCount(); i7++) {
            if ((getChildAt(i7) instanceof MaterialButton) && m8857k(i7)) {
                i6++;
            }
        }
        return i6;
    }

    /* renamed from: h */
    private MaterialButton m8854h(int i6) {
        return (MaterialButton) getChildAt(i6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public int m8855i(View view) {
        if (!(view instanceof MaterialButton)) {
            return -1;
        }
        int i6 = 0;
        for (int i7 = 0; i7 < getChildCount(); i7++) {
            if (getChildAt(i7) == view) {
                return i6;
            }
            if ((getChildAt(i7) instanceof MaterialButton) && m8857k(i7)) {
                i6++;
            }
        }
        return -1;
    }

    /* renamed from: j */
    private C1581c m8856j(int i6, int i7, int i8) {
        C1581c c1581c = this.f7316c.get(i6);
        if (i7 == i8) {
            return c1581c;
        }
        boolean z5 = getOrientation() == 0;
        if (i6 == i7) {
            return z5 ? C1581c.m8873e(c1581c, this) : C1581c.m8874f(c1581c);
        }
        if (i6 == i8) {
            return z5 ? C1581c.m8870b(c1581c, this) : C1581c.m8869a(c1581c);
        }
        return null;
    }

    /* renamed from: k */
    private boolean m8857k(int i6) {
        return getChildAt(i6).getVisibility() != 8;
    }

    /* renamed from: n */
    private void m8858n(int i6) {
        if (getChildCount() == 0 || i6 == -1) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) m8854h(i6).getLayoutParams();
        if (getOrientation() == 1) {
            layoutParams.topMargin = 0;
            layoutParams.bottomMargin = 0;
        } else {
            C0767u.m4063c(layoutParams, 0);
            C0767u.m4064d(layoutParams, 0);
            layoutParams.leftMargin = 0;
            layoutParams.rightMargin = 0;
        }
    }

    /* renamed from: o */
    private void m8859o(int i6, boolean z5) {
        View findViewById = findViewById(i6);
        if (findViewById instanceof MaterialButton) {
            this.f7321j = true;
            ((MaterialButton) findViewById).setChecked(z5);
            this.f7321j = false;
        }
    }

    /* renamed from: p */
    private static void m8860p(C2370m.b bVar, C1581c c1581c) {
        if (c1581c == null) {
            bVar.m12864o(0.0f);
        } else {
            bVar.m12858F(c1581c.f7329a).m12872w(c1581c.f7332d).m12862J(c1581c.f7330b).m12853A(c1581c.f7331c);
        }
    }

    /* renamed from: q */
    private void m8861q(Set<Integer> set) {
        Set<Integer> set2 = this.f7325n;
        this.f7325n = new HashSet(set);
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            int id = m8854h(i6).getId();
            m8859o(id, set.contains(Integer.valueOf(id)));
            if (set2.contains(Integer.valueOf(id)) != set.contains(Integer.valueOf(id))) {
                m8853g(id, set.contains(Integer.valueOf(id)));
            }
        }
        invalidate();
    }

    /* renamed from: r */
    private void m8862r() {
        TreeMap treeMap = new TreeMap(this.f7319h);
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            treeMap.put(m8854h(i6), Integer.valueOf(i6));
        }
        this.f7320i = (Integer[]) treeMap.values().toArray(new Integer[0]);
    }

    private void setGeneratedIdIfNeeded(MaterialButton materialButton) {
        if (materialButton.getId() == -1) {
            materialButton.setId(C0664b1.m3621m());
        }
    }

    private void setupButtonChild(MaterialButton materialButton) {
        materialButton.setMaxLines(1);
        materialButton.setEllipsize(TextUtils.TruncateAt.END);
        materialButton.setCheckable(true);
        materialButton.setOnPressedChangeListenerInternal(this.f7317f);
        materialButton.setShouldDrawSurfaceColorStroke(true);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i6, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof MaterialButton)) {
            Log.e("MButtonToggleGroup", "Child views must be of type MaterialButton.");
            return;
        }
        super.addView(view, i6, layoutParams);
        MaterialButton materialButton = (MaterialButton) view;
        setGeneratedIdIfNeeded(materialButton);
        setupButtonChild(materialButton);
        m8852e(materialButton.getId(), materialButton.isChecked());
        C2370m shapeAppearanceModel = materialButton.getShapeAppearanceModel();
        this.f7316c.add(new C1581c(shapeAppearanceModel.m12832r(), shapeAppearanceModel.m12825j(), shapeAppearanceModel.m12834t(), shapeAppearanceModel.m12827l()));
        materialButton.setEnabled(isEnabled());
        C0664b1.m3638u0(materialButton, new C1580b());
    }

    /* renamed from: b */
    public void m8863b(InterfaceC1582d interfaceC1582d) {
        this.f7318g.add(interfaceC1582d);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        m8862r();
        super.dispatchDraw(canvas);
    }

    /* renamed from: f */
    public void m8864f() {
        m8861q(new HashSet());
    }

    public int getCheckedButtonId() {
        if (!this.f7322k || this.f7325n.isEmpty()) {
            return -1;
        }
        return this.f7325n.iterator().next().intValue();
    }

    public List<Integer> getCheckedButtonIds() {
        ArrayList arrayList = new ArrayList();
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            int id = m8854h(i6).getId();
            if (this.f7325n.contains(Integer.valueOf(id))) {
                arrayList.add(Integer.valueOf(id));
            }
        }
        return arrayList;
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i6, int i7) {
        Integer[] numArr = this.f7320i;
        if (numArr != null && i7 < numArr.length) {
            return numArr[i7].intValue();
        }
        Log.w("MButtonToggleGroup", "Child order wasn't updated");
        return i7;
    }

    /* renamed from: l */
    public boolean m8865l() {
        return this.f7322k;
    }

    /* renamed from: m */
    void m8866m(MaterialButton materialButton, boolean z5) {
        if (this.f7321j) {
            return;
        }
        m8852e(materialButton.getId(), z5);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        int i6 = this.f7324m;
        if (i6 != -1) {
            m8861q(Collections.singleton(Integer.valueOf(i6)));
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        C0634c0.m3407I0(accessibilityNodeInfo).m3458e0(C0634c0.b.m3498b(1, getVisibleButtonCount(), false, m8865l() ? 1 : 2));
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i6, int i7) {
        m8867s();
        m8850c();
        super.onMeasure(i6, i7);
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        if (view instanceof MaterialButton) {
            ((MaterialButton) view).setOnPressedChangeListenerInternal(null);
        }
        int indexOfChild = indexOfChild(view);
        if (indexOfChild >= 0) {
            this.f7316c.remove(indexOfChild);
        }
        m8867s();
        m8850c();
    }

    /* renamed from: s */
    void m8867s() {
        int childCount = getChildCount();
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        int lastVisibleChildIndex = getLastVisibleChildIndex();
        for (int i6 = 0; i6 < childCount; i6++) {
            MaterialButton m8854h = m8854h(i6);
            if (m8854h.getVisibility() != 8) {
                C2370m.b m12836v = m8854h.getShapeAppearanceModel().m12836v();
                m8860p(m12836v, m8856j(i6, firstVisibleChildIndex, lastVisibleChildIndex));
                m8854h.setShapeAppearanceModel(m12836v.m12863m());
            }
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z5) {
        super.setEnabled(z5);
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            m8854h(i6).setEnabled(z5);
        }
    }

    public void setSelectionRequired(boolean z5) {
        this.f7323l = z5;
    }

    public void setSingleSelection(int i6) {
        setSingleSelection(getResources().getBoolean(i6));
    }

    public void setSingleSelection(boolean z5) {
        if (this.f7322k != z5) {
            this.f7322k = z5;
            m8864f();
        }
    }
}
