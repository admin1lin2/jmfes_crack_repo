package androidx.core.widget;

import android.widget.ListView;

/* renamed from: androidx.core.widget.l */
/* loaded from: classes.dex */
public class C0820l extends AbstractViewOnTouchListenerC0801a {

    /* renamed from: w */
    private final ListView f3580w;

    public C0820l(ListView listView) {
        super(listView);
        this.f3580w = listView;
    }

    @Override // androidx.core.widget.AbstractViewOnTouchListenerC0801a
    /* renamed from: a */
    public boolean mo4180a(int i6) {
        return false;
    }

    @Override // androidx.core.widget.AbstractViewOnTouchListenerC0801a
    /* renamed from: b */
    public boolean mo4181b(int i6) {
        ListView listView = this.f3580w;
        int count = listView.getCount();
        if (count == 0) {
            return false;
        }
        int childCount = listView.getChildCount();
        int firstVisiblePosition = listView.getFirstVisiblePosition();
        int i7 = firstVisiblePosition + childCount;
        if (i6 > 0) {
            if (i7 >= count && listView.getChildAt(childCount - 1).getBottom() <= listView.getHeight()) {
                return false;
            }
        } else {
            if (i6 >= 0) {
                return false;
            }
            if (firstVisiblePosition <= 0 && listView.getChildAt(0).getTop() >= 0) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.core.widget.AbstractViewOnTouchListenerC0801a
    /* renamed from: j */
    public void mo4183j(int i6, int i7) {
        C0821m.m4252b(this.f3580w, i7);
    }
}
