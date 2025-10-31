package androidx.transition;

import android.annotation.SuppressLint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import p132t0.C3339e;

@SuppressLint({"ViewConstructor"})
/* renamed from: androidx.transition.f */
/* loaded from: classes.dex */
class C1210f extends FrameLayout {

    /* renamed from: c */
    private ViewGroup f5545c;

    /* renamed from: f */
    private boolean f5546f;

    C1210f(ViewGroup viewGroup) {
        super(viewGroup.getContext());
        setClipChildren(false);
        this.f5545c = viewGroup;
        viewGroup.setTag(C3339e.ghost_view_holder, this);
        C1234y.m7025b(this.f5545c).mo7022c(this);
        this.f5546f = true;
    }

    /* renamed from: b */
    static C1210f m6980b(ViewGroup viewGroup) {
        return (C1210f) viewGroup.getTag(C3339e.ghost_view_holder);
    }

    /* renamed from: c */
    private int m6981c(ArrayList<View> arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int childCount = getChildCount() - 1;
        int i6 = 0;
        while (i6 <= childCount) {
            int i7 = (i6 + childCount) / 2;
            m6982d(((C1214h) getChildAt(i7)).f5557g, arrayList2);
            if (m6984f(arrayList, arrayList2)) {
                i6 = i7 + 1;
            } else {
                childCount = i7 - 1;
            }
            arrayList2.clear();
        }
        return i6;
    }

    /* renamed from: d */
    private static void m6982d(View view, ArrayList<View> arrayList) {
        Object parent = view.getParent();
        if (parent instanceof ViewGroup) {
            m6982d((View) parent, arrayList);
        }
        arrayList.add(view);
    }

    /* renamed from: e */
    private static boolean m6983e(View view, View view2) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        int childCount = viewGroup.getChildCount();
        if (view.getZ() != view2.getZ()) {
            return view.getZ() > view2.getZ();
        }
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = viewGroup.getChildAt(C1234y.m7024a(viewGroup, i6));
            if (childAt == view) {
                return false;
            }
            if (childAt == view2) {
                break;
            }
        }
        return true;
    }

    /* renamed from: f */
    private static boolean m6984f(ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        if (arrayList.isEmpty() || arrayList2.isEmpty() || arrayList.get(0) != arrayList2.get(0)) {
            return true;
        }
        int min = Math.min(arrayList.size(), arrayList2.size());
        for (int i6 = 1; i6 < min; i6++) {
            View view = arrayList.get(i6);
            View view2 = arrayList2.get(i6);
            if (view != view2) {
                return m6983e(view, view2);
            }
        }
        return arrayList2.size() == min;
    }

    /* renamed from: a */
    void m6985a(C1214h c1214h) {
        ArrayList<View> arrayList = new ArrayList<>();
        m6982d(c1214h.f5557g, arrayList);
        int m6981c = m6981c(arrayList);
        if (m6981c < 0 || m6981c >= getChildCount()) {
            addView(c1214h);
        } else {
            addView(c1214h, m6981c);
        }
    }

    /* renamed from: g */
    void m6986g() {
        if (!this.f5546f) {
            throw new IllegalStateException("This GhostViewHolder is detached!");
        }
        C1234y.m7025b(this.f5545c).mo7023d(this);
        C1234y.m7025b(this.f5545c).mo7022c(this);
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        if (!this.f5546f) {
            throw new IllegalStateException("This GhostViewHolder is detached!");
        }
        super.onViewAdded(view);
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        if ((getChildCount() == 1 && getChildAt(0) == view) || getChildCount() == 0) {
            this.f5545c.setTag(C3339e.ghost_view_holder, null);
            C1234y.m7025b(this.f5545c).mo7023d(this);
            this.f5546f = false;
        }
    }
}
