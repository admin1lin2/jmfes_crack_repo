package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: androidx.recyclerview.widget.f */
/* loaded from: classes.dex */
class C1121f {

    /* renamed from: b */
    int f5154b;

    /* renamed from: c */
    int f5155c;

    /* renamed from: d */
    int f5156d;

    /* renamed from: e */
    int f5157e;

    /* renamed from: h */
    boolean f5160h;

    /* renamed from: i */
    boolean f5161i;

    /* renamed from: a */
    boolean f5153a = true;

    /* renamed from: f */
    int f5158f = 0;

    /* renamed from: g */
    int f5159g = 0;

    C1121f() {
    }

    /* renamed from: a */
    boolean m6575a(RecyclerView.C1109y c1109y) {
        int i6 = this.f5155c;
        return i6 >= 0 && i6 < c1109y.m6358b();
    }

    /* renamed from: b */
    View m6576b(RecyclerView.C1105u c1105u) {
        View m6322o = c1105u.m6322o(this.f5155c);
        this.f5155c += this.f5156d;
        return m6322o;
    }

    public String toString() {
        return "LayoutState{mAvailable=" + this.f5154b + ", mCurrentPosition=" + this.f5155c + ", mItemDirection=" + this.f5156d + ", mLayoutDirection=" + this.f5157e + ", mStartLine=" + this.f5158f + ", mEndLine=" + this.f5159g + '}';
    }
}
