package com.google.android.material.transformation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.C0664b1;
import com.google.android.material.transformation.FabTransformationBehavior;
import java.util.HashMap;
import java.util.Map;
import p088m2.C2968b;
import p095n2.C3015i;
import p095n2.C3017k;

@Deprecated
/* loaded from: classes.dex */
public class FabTransformationSheetBehavior extends FabTransformationBehavior {

    /* renamed from: i */
    private Map<View, Integer> f9065i;

    public FabTransformationSheetBehavior() {
    }

    public FabTransformationSheetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* renamed from: g0 */
    private void m11001g0(View view, boolean z5) {
        int intValue;
        ViewParent parent = view.getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (z5) {
                this.f9065i = new HashMap(childCount);
            }
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = coordinatorLayout.getChildAt(i6);
                boolean z6 = (childAt.getLayoutParams() instanceof CoordinatorLayout.C0459e) && (((CoordinatorLayout.C0459e) childAt.getLayoutParams()).m2765f() instanceof FabTransformationScrimBehavior);
                if (childAt != view && !z6) {
                    Map<View, Integer> map = this.f9065i;
                    if (z5) {
                        map.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                    } else {
                        intValue = (map != null && map.containsKey(childAt)) ? this.f9065i.get(childAt).intValue() : 4;
                    }
                    C0664b1.m3560F0(childAt, intValue);
                }
            }
            if (z5) {
                return;
            }
            this.f9065i = null;
        }
    }

    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior, com.google.android.material.transformation.ExpandableBehavior
    /* renamed from: H */
    protected boolean mo10975H(View view, View view2, boolean z5, boolean z6) {
        m11001g0(view2, z5);
        return super.mo10975H(view, view2, z5, z6);
    }

    @Override // com.google.android.material.transformation.FabTransformationBehavior
    /* renamed from: e0 */
    protected FabTransformationBehavior.C1894e mo10999e0(Context context, boolean z5) {
        int i6 = z5 ? C2968b.mtrl_fab_transformation_sheet_expand_spec : C2968b.mtrl_fab_transformation_sheet_collapse_spec;
        FabTransformationBehavior.C1894e c1894e = new FabTransformationBehavior.C1894e();
        c1894e.f9058a = C3015i.m15259d(context, i6);
        c1894e.f9059b = new C3017k(17, 0.0f, 0.0f);
        return c1894e;
    }
}
