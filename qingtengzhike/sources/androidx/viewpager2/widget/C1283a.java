package androidx.viewpager2.widget;

import android.animation.LayoutTransition;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Comparator;

/* renamed from: androidx.viewpager2.widget.a */
/* loaded from: classes.dex */
final class C1283a {

    /* renamed from: b */
    private static final ViewGroup.MarginLayoutParams f5891b;

    /* renamed from: a */
    private LinearLayoutManager f5892a;

    /* renamed from: androidx.viewpager2.widget.a$a */
    class a implements Comparator<int[]> {
        a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(int[] iArr, int[] iArr2) {
            return iArr[0] - iArr2[0];
        }
    }

    static {
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -1);
        f5891b = marginLayoutParams;
        marginLayoutParams.setMargins(0, 0, 0, 0);
    }

    C1283a(LinearLayoutManager linearLayoutManager) {
        this.f5892a = linearLayoutManager;
    }

    /* renamed from: a */
    private boolean m7267a() {
        int top;
        int i6;
        int bottom;
        int i7;
        int m6193J = this.f5892a.m6193J();
        if (m6193J == 0) {
            return true;
        }
        boolean z5 = this.f5892a.m5856l2() == 0;
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, m6193J, 2);
        for (int i8 = 0; i8 < m6193J; i8++) {
            View m6192I = this.f5892a.m6192I(i8);
            if (m6192I == null) {
                throw new IllegalStateException("null view contained in the view hierarchy");
            }
            ViewGroup.LayoutParams layoutParams = m6192I.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : f5891b;
            int[] iArr2 = iArr[i8];
            if (z5) {
                top = m6192I.getLeft();
                i6 = marginLayoutParams.leftMargin;
            } else {
                top = m6192I.getTop();
                i6 = marginLayoutParams.topMargin;
            }
            iArr2[0] = top - i6;
            int[] iArr3 = iArr[i8];
            if (z5) {
                bottom = m6192I.getRight();
                i7 = marginLayoutParams.rightMargin;
            } else {
                bottom = m6192I.getBottom();
                i7 = marginLayoutParams.bottomMargin;
            }
            iArr3[1] = bottom + i7;
        }
        Arrays.sort(iArr, new a());
        for (int i9 = 1; i9 < m6193J; i9++) {
            if (iArr[i9 - 1][1] != iArr[i9][0]) {
                return false;
            }
        }
        int[] iArr4 = iArr[0];
        int i10 = iArr4[1];
        int i11 = iArr4[0];
        return i11 <= 0 && iArr[m6193J - 1][1] >= i10 - i11;
    }

    /* renamed from: b */
    private boolean m7268b() {
        int m6193J = this.f5892a.m6193J();
        for (int i6 = 0; i6 < m6193J; i6++) {
            if (m7269c(this.f5892a.m6192I(i6))) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: c */
    private static boolean m7269c(View view) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            LayoutTransition layoutTransition = viewGroup.getLayoutTransition();
            if (layoutTransition != null && layoutTransition.isChangingLayout()) {
                return true;
            }
            int childCount = viewGroup.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                if (m7269c(viewGroup.getChildAt(i6))) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: d */
    boolean m7270d() {
        return (!m7267a() || this.f5892a.m6193J() <= 1) && m7268b();
    }
}
