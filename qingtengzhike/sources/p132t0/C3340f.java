package p132t0;

import android.graphics.Rect;
import android.view.ViewGroup;
import androidx.transition.C1229t;
import androidx.transition.Transition;

/* renamed from: t0.f */
/* loaded from: classes.dex */
public class C3340f extends AbstractC3352r {

    /* renamed from: b */
    private float f14278b = 3.0f;

    /* renamed from: c */
    private int f14279c = 80;

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0017, code lost:
    
        r0 = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0026, code lost:
    
        if ((androidx.core.view.C0664b1.m3557E(r7) == 1) != false) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0013, code lost:
    
        if ((androidx.core.view.C0664b1.m3557E(r7) == 1) != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0015, code lost:
    
        r0 = 5;
     */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int m16834h(android.view.View r7, int r8, int r9, int r10, int r11, int r12, int r13, int r14, int r15) {
        /*
            r6 = this;
            int r0 = r6.f14279c
            r1 = 8388611(0x800003, float:1.1754948E-38)
            r2 = 5
            r3 = 3
            r4 = 0
            r5 = 1
            if (r0 != r1) goto L19
            int r7 = androidx.core.view.C0664b1.m3557E(r7)
            if (r7 != r5) goto L12
            goto L13
        L12:
            r5 = 0
        L13:
            if (r5 == 0) goto L17
        L15:
            r0 = 5
            goto L29
        L17:
            r0 = 3
            goto L29
        L19:
            r1 = 8388613(0x800005, float:1.175495E-38)
            if (r0 != r1) goto L29
            int r7 = androidx.core.view.C0664b1.m3557E(r7)
            if (r7 != r5) goto L25
            goto L26
        L25:
            r5 = 0
        L26:
            if (r5 == 0) goto L15
            goto L17
        L29:
            if (r0 == r3) goto L51
            if (r0 == r2) goto L48
            r7 = 48
            if (r0 == r7) goto L3f
            r7 = 80
            if (r0 == r7) goto L36
            goto L59
        L36:
            int r9 = r9 - r13
            int r10 = r10 - r8
            int r7 = java.lang.Math.abs(r10)
            int r4 = r9 + r7
            goto L59
        L3f:
            int r15 = r15 - r9
            int r10 = r10 - r8
            int r7 = java.lang.Math.abs(r10)
            int r4 = r15 + r7
            goto L59
        L48:
            int r8 = r8 - r12
            int r11 = r11 - r9
            int r7 = java.lang.Math.abs(r11)
            int r4 = r8 + r7
            goto L59
        L51:
            int r14 = r14 - r8
            int r11 = r11 - r9
            int r7 = java.lang.Math.abs(r11)
            int r4 = r14 + r7
        L59:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p132t0.C3340f.m16834h(android.view.View, int, int, int, int, int, int, int, int):int");
    }

    /* renamed from: i */
    private int m16835i(ViewGroup viewGroup) {
        int i6 = this.f14279c;
        return (i6 == 3 || i6 == 5 || i6 == 8388611 || i6 == 8388613) ? viewGroup.getWidth() : viewGroup.getHeight();
    }

    @Override // p132t0.AbstractC3341g
    /* renamed from: c */
    public long mo16832c(ViewGroup viewGroup, Transition transition, C1229t c1229t, C1229t c1229t2) {
        int i6;
        int i7;
        int i8;
        C1229t c1229t3 = c1229t;
        if (c1229t3 == null && c1229t2 == null) {
            return 0L;
        }
        Rect m6917t = transition.m6917t();
        if (c1229t2 == null || m16850e(c1229t3) == 0) {
            i6 = -1;
        } else {
            c1229t3 = c1229t2;
            i6 = 1;
        }
        int m16851f = m16851f(c1229t3);
        int m16852g = m16852g(c1229t3);
        int[] iArr = new int[2];
        viewGroup.getLocationOnScreen(iArr);
        int round = iArr[0] + Math.round(viewGroup.getTranslationX());
        int round2 = iArr[1] + Math.round(viewGroup.getTranslationY());
        int width = round + viewGroup.getWidth();
        int height = round2 + viewGroup.getHeight();
        if (m6917t != null) {
            i7 = m6917t.centerX();
            i8 = m6917t.centerY();
        } else {
            i7 = (round + width) / 2;
            i8 = (round2 + height) / 2;
        }
        float m16834h = m16834h(viewGroup, m16851f, m16852g, i7, i8, round, round2, width, height) / m16835i(viewGroup);
        long m6916s = transition.m6916s();
        if (m6916s < 0) {
            m6916s = 300;
        }
        return Math.round(((m6916s * i6) / this.f14278b) * m16834h);
    }

    /* renamed from: j */
    public void m16836j(int i6) {
        this.f14279c = i6;
    }
}
