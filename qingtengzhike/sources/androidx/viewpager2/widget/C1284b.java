package androidx.viewpager2.widget;

import androidx.viewpager2.widget.ViewPager2;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;

/* renamed from: androidx.viewpager2.widget.b */
/* loaded from: classes.dex */
final class C1284b extends ViewPager2.AbstractC1277i {

    /* renamed from: a */
    private final List<ViewPager2.AbstractC1277i> f5894a;

    C1284b(int i6) {
        this.f5894a = new ArrayList(i6);
    }

    /* renamed from: e */
    private void m7272e(ConcurrentModificationException concurrentModificationException) {
        throw new IllegalStateException("Adding and removing callbacks during dispatch to callbacks is not supported", concurrentModificationException);
    }

    @Override // androidx.viewpager2.widget.ViewPager2.AbstractC1277i
    /* renamed from: a */
    public void mo7241a(int i6) {
        try {
            Iterator<ViewPager2.AbstractC1277i> it = this.f5894a.iterator();
            while (it.hasNext()) {
                it.next().mo7241a(i6);
            }
        } catch (ConcurrentModificationException e6) {
            m7272e(e6);
        }
    }

    @Override // androidx.viewpager2.widget.ViewPager2.AbstractC1277i
    /* renamed from: b */
    public void mo7262b(int i6, float f6, int i7) {
        try {
            Iterator<ViewPager2.AbstractC1277i> it = this.f5894a.iterator();
            while (it.hasNext()) {
                it.next().mo7262b(i6, f6, i7);
            }
        } catch (ConcurrentModificationException e6) {
            m7272e(e6);
        }
    }

    @Override // androidx.viewpager2.widget.ViewPager2.AbstractC1277i
    /* renamed from: c */
    public void mo7242c(int i6) {
        try {
            Iterator<ViewPager2.AbstractC1277i> it = this.f5894a.iterator();
            while (it.hasNext()) {
                it.next().mo7242c(i6);
            }
        } catch (ConcurrentModificationException e6) {
            m7272e(e6);
        }
    }

    /* renamed from: d */
    void m7273d(ViewPager2.AbstractC1277i abstractC1277i) {
        this.f5894a.add(abstractC1277i);
    }
}
