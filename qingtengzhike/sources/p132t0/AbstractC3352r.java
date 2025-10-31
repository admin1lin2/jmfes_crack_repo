package p132t0;

import android.view.View;
import androidx.transition.C1229t;

/* renamed from: t0.r */
/* loaded from: classes.dex */
public abstract class AbstractC3352r extends AbstractC3341g {

    /* renamed from: a */
    private static final String[] f14280a = {"android:visibilityPropagation:visibility", "android:visibilityPropagation:center"};

    /* renamed from: d */
    private static int m16849d(C1229t c1229t, int i6) {
        int[] iArr;
        if (c1229t == null || (iArr = (int[]) c1229t.f5596a.get("android:visibilityPropagation:center")) == null) {
            return -1;
        }
        return iArr[i6];
    }

    @Override // p132t0.AbstractC3341g
    /* renamed from: a */
    public void mo16837a(C1229t c1229t) {
        View view = c1229t.f5597b;
        Integer num = (Integer) c1229t.f5596a.get("android:visibility:visibility");
        if (num == null) {
            num = Integer.valueOf(view.getVisibility());
        }
        c1229t.f5596a.put("android:visibilityPropagation:visibility", num);
        int[] iArr = {r4, 0};
        view.getLocationOnScreen(iArr);
        int round = iArr[0] + Math.round(view.getTranslationX());
        iArr[0] = round + (view.getWidth() / 2);
        int round2 = iArr[1] + Math.round(view.getTranslationY());
        iArr[1] = round2;
        iArr[1] = round2 + (view.getHeight() / 2);
        c1229t.f5596a.put("android:visibilityPropagation:center", iArr);
    }

    @Override // p132t0.AbstractC3341g
    /* renamed from: b */
    public String[] mo16838b() {
        return f14280a;
    }

    /* renamed from: e */
    public int m16850e(C1229t c1229t) {
        Integer num;
        if (c1229t == null || (num = (Integer) c1229t.f5596a.get("android:visibilityPropagation:visibility")) == null) {
            return 8;
        }
        return num.intValue();
    }

    /* renamed from: f */
    public int m16851f(C1229t c1229t) {
        return m16849d(c1229t, 0);
    }

    /* renamed from: g */
    public int m16852g(C1229t c1229t) {
        return m16849d(c1229t, 1);
    }
}
