package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.core.widgets.C0396d;
import androidx.constraintlayout.core.widgets.C0398f;
import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.analyzer.C0382b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes.dex */
public class ConstraintLayout extends ViewGroup {

    /* renamed from: B */
    private static C0452f f2680B;

    /* renamed from: A */
    private int f2681A;

    /* renamed from: c */
    SparseArray<View> f2682c;

    /* renamed from: f */
    private ArrayList<ConstraintHelper> f2683f;

    /* renamed from: g */
    protected C0396d f2684g;

    /* renamed from: h */
    private int f2685h;

    /* renamed from: i */
    private int f2686i;

    /* renamed from: j */
    private int f2687j;

    /* renamed from: k */
    private int f2688k;

    /* renamed from: l */
    protected boolean f2689l;

    /* renamed from: m */
    private int f2690m;

    /* renamed from: n */
    private C0448b f2691n;

    /* renamed from: o */
    protected C0447a f2692o;

    /* renamed from: p */
    private int f2693p;

    /* renamed from: q */
    private HashMap<String, Integer> f2694q;

    /* renamed from: r */
    private int f2695r;

    /* renamed from: s */
    private int f2696s;

    /* renamed from: t */
    int f2697t;

    /* renamed from: u */
    int f2698u;

    /* renamed from: v */
    int f2699v;

    /* renamed from: w */
    int f2700w;

    /* renamed from: x */
    private SparseArray<ConstraintWidget> f2701x;

    /* renamed from: y */
    C0446b f2702y;

    /* renamed from: z */
    private int f2703z;

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {

        /* renamed from: A */
        public int f2704A;

        /* renamed from: B */
        public int f2705B;

        /* renamed from: C */
        public int f2706C;

        /* renamed from: D */
        public int f2707D;

        /* renamed from: E */
        boolean f2708E;

        /* renamed from: F */
        boolean f2709F;

        /* renamed from: G */
        public float f2710G;

        /* renamed from: H */
        public float f2711H;

        /* renamed from: I */
        public String f2712I;

        /* renamed from: J */
        float f2713J;

        /* renamed from: K */
        int f2714K;

        /* renamed from: L */
        public float f2715L;

        /* renamed from: M */
        public float f2716M;

        /* renamed from: N */
        public int f2717N;

        /* renamed from: O */
        public int f2718O;

        /* renamed from: P */
        public int f2719P;

        /* renamed from: Q */
        public int f2720Q;

        /* renamed from: R */
        public int f2721R;

        /* renamed from: S */
        public int f2722S;

        /* renamed from: T */
        public int f2723T;

        /* renamed from: U */
        public int f2724U;

        /* renamed from: V */
        public float f2725V;

        /* renamed from: W */
        public float f2726W;

        /* renamed from: X */
        public int f2727X;

        /* renamed from: Y */
        public int f2728Y;

        /* renamed from: Z */
        public int f2729Z;

        /* renamed from: a */
        public int f2730a;

        /* renamed from: a0 */
        public boolean f2731a0;

        /* renamed from: b */
        public int f2732b;

        /* renamed from: b0 */
        public boolean f2733b0;

        /* renamed from: c */
        public float f2734c;

        /* renamed from: c0 */
        public String f2735c0;

        /* renamed from: d */
        public boolean f2736d;

        /* renamed from: d0 */
        public int f2737d0;

        /* renamed from: e */
        public int f2738e;

        /* renamed from: e0 */
        boolean f2739e0;

        /* renamed from: f */
        public int f2740f;

        /* renamed from: f0 */
        boolean f2741f0;

        /* renamed from: g */
        public int f2742g;

        /* renamed from: g0 */
        boolean f2743g0;

        /* renamed from: h */
        public int f2744h;

        /* renamed from: h0 */
        boolean f2745h0;

        /* renamed from: i */
        public int f2746i;

        /* renamed from: i0 */
        boolean f2747i0;

        /* renamed from: j */
        public int f2748j;

        /* renamed from: j0 */
        boolean f2749j0;

        /* renamed from: k */
        public int f2750k;

        /* renamed from: k0 */
        boolean f2751k0;

        /* renamed from: l */
        public int f2752l;

        /* renamed from: l0 */
        int f2753l0;

        /* renamed from: m */
        public int f2754m;

        /* renamed from: m0 */
        int f2755m0;

        /* renamed from: n */
        public int f2756n;

        /* renamed from: n0 */
        int f2757n0;

        /* renamed from: o */
        public int f2758o;

        /* renamed from: o0 */
        int f2759o0;

        /* renamed from: p */
        public int f2760p;

        /* renamed from: p0 */
        int f2761p0;

        /* renamed from: q */
        public int f2762q;

        /* renamed from: q0 */
        int f2763q0;

        /* renamed from: r */
        public float f2764r;

        /* renamed from: r0 */
        float f2765r0;

        /* renamed from: s */
        public int f2766s;

        /* renamed from: s0 */
        int f2767s0;

        /* renamed from: t */
        public int f2768t;

        /* renamed from: t0 */
        int f2769t0;

        /* renamed from: u */
        public int f2770u;

        /* renamed from: u0 */
        float f2771u0;

        /* renamed from: v */
        public int f2772v;

        /* renamed from: v0 */
        ConstraintWidget f2773v0;

        /* renamed from: w */
        public int f2774w;

        /* renamed from: w0 */
        public boolean f2775w0;

        /* renamed from: x */
        public int f2776x;

        /* renamed from: y */
        public int f2777y;

        /* renamed from: z */
        public int f2778z;

        /* renamed from: androidx.constraintlayout.widget.ConstraintLayout$LayoutParams$a */
        private static class C0444a {

            /* renamed from: a */
            public static final SparseIntArray f2779a;

            static {
                SparseIntArray sparseIntArray = new SparseIntArray();
                f2779a = sparseIntArray;
                sparseIntArray.append(C0451e.ConstraintLayout_Layout_layout_constraintWidth, 64);
                sparseIntArray.append(C0451e.ConstraintLayout_Layout_layout_constraintHeight, 65);
                sparseIntArray.append(C0451e.ConstraintLayout_Layout_layout_constraintLeft_toLeftOf, 8);
                sparseIntArray.append(C0451e.ConstraintLayout_Layout_layout_constraintLeft_toRightOf, 9);
                sparseIntArray.append(C0451e.ConstraintLayout_Layout_layout_constraintRight_toLeftOf, 10);
                sparseIntArray.append(C0451e.ConstraintLayout_Layout_layout_constraintRight_toRightOf, 11);
                sparseIntArray.append(C0451e.ConstraintLayout_Layout_layout_constraintTop_toTopOf, 12);
                sparseIntArray.append(C0451e.ConstraintLayout_Layout_layout_constraintTop_toBottomOf, 13);
                sparseIntArray.append(C0451e.ConstraintLayout_Layout_layout_constraintBottom_toTopOf, 14);
                sparseIntArray.append(C0451e.ConstraintLayout_Layout_layout_constraintBottom_toBottomOf, 15);
                sparseIntArray.append(C0451e.ConstraintLayout_Layout_layout_constraintBaseline_toBaselineOf, 16);
                sparseIntArray.append(C0451e.ConstraintLayout_Layout_layout_constraintBaseline_toTopOf, 52);
                sparseIntArray.append(C0451e.ConstraintLayout_Layout_layout_constraintBaseline_toBottomOf, 53);
                sparseIntArray.append(C0451e.ConstraintLayout_Layout_layout_constraintCircle, 2);
                sparseIntArray.append(C0451e.ConstraintLayout_Layout_layout_constraintCircleRadius, 3);
                sparseIntArray.append(C0451e.ConstraintLayout_Layout_layout_constraintCircleAngle, 4);
                sparseIntArray.append(C0451e.ConstraintLayout_Layout_layout_editor_absoluteX, 49);
                sparseIntArray.append(C0451e.ConstraintLayout_Layout_layout_editor_absoluteY, 50);
                sparseIntArray.append(C0451e.ConstraintLayout_Layout_layout_constraintGuide_begin, 5);
                sparseIntArray.append(C0451e.ConstraintLayout_Layout_layout_constraintGuide_end, 6);
                sparseIntArray.append(C0451e.ConstraintLayout_Layout_layout_constraintGuide_percent, 7);
                sparseIntArray.append(C0451e.ConstraintLayout_Layout_guidelineUseRtl, 67);
                sparseIntArray.append(C0451e.ConstraintLayout_Layout_android_orientation, 1);
                sparseIntArray.append(C0451e.ConstraintLayout_Layout_layout_constraintStart_toEndOf, 17);
                sparseIntArray.append(C0451e.ConstraintLayout_Layout_layout_constraintStart_toStartOf, 18);
                sparseIntArray.append(C0451e.ConstraintLayout_Layout_layout_constraintEnd_toStartOf, 19);
                sparseIntArray.append(C0451e.ConstraintLayout_Layout_layout_constraintEnd_toEndOf, 20);
                sparseIntArray.append(C0451e.ConstraintLayout_Layout_layout_goneMarginLeft, 21);
                sparseIntArray.append(C0451e.ConstraintLayout_Layout_layout_goneMarginTop, 22);
                sparseIntArray.append(C0451e.ConstraintLayout_Layout_layout_goneMarginRight, 23);
                sparseIntArray.append(C0451e.ConstraintLayout_Layout_layout_goneMarginBottom, 24);
                sparseIntArray.append(C0451e.ConstraintLayout_Layout_layout_goneMarginStart, 25);
                sparseIntArray.append(C0451e.ConstraintLayout_Layout_layout_goneMarginEnd, 26);
                sparseIntArray.append(C0451e.ConstraintLayout_Layout_layout_goneMarginBaseline, 55);
                sparseIntArray.append(C0451e.ConstraintLayout_Layout_layout_marginBaseline, 54);
                sparseIntArray.append(C0451e.ConstraintLayout_Layout_layout_constraintHorizontal_bias, 29);
                sparseIntArray.append(C0451e.ConstraintLayout_Layout_layout_constraintVertical_bias, 30);
                sparseIntArray.append(C0451e.ConstraintLayout_Layout_layout_constraintDimensionRatio, 44);
                sparseIntArray.append(C0451e.ConstraintLayout_Layout_layout_constraintHorizontal_weight, 45);
                sparseIntArray.append(C0451e.ConstraintLayout_Layout_layout_constraintVertical_weight, 46);
                sparseIntArray.append(C0451e.ConstraintLayout_Layout_layout_constraintHorizontal_chainStyle, 47);
                sparseIntArray.append(C0451e.ConstraintLayout_Layout_layout_constraintVertical_chainStyle, 48);
                sparseIntArray.append(C0451e.ConstraintLayout_Layout_layout_constrainedWidth, 27);
                sparseIntArray.append(C0451e.ConstraintLayout_Layout_layout_constrainedHeight, 28);
                sparseIntArray.append(C0451e.ConstraintLayout_Layout_layout_constraintWidth_default, 31);
                sparseIntArray.append(C0451e.ConstraintLayout_Layout_layout_constraintHeight_default, 32);
                sparseIntArray.append(C0451e.ConstraintLayout_Layout_layout_constraintWidth_min, 33);
                sparseIntArray.append(C0451e.ConstraintLayout_Layout_layout_constraintWidth_max, 34);
                sparseIntArray.append(C0451e.ConstraintLayout_Layout_layout_constraintWidth_percent, 35);
                sparseIntArray.append(C0451e.ConstraintLayout_Layout_layout_constraintHeight_min, 36);
                sparseIntArray.append(C0451e.ConstraintLayout_Layout_layout_constraintHeight_max, 37);
                sparseIntArray.append(C0451e.ConstraintLayout_Layout_layout_constraintHeight_percent, 38);
                sparseIntArray.append(C0451e.ConstraintLayout_Layout_layout_constraintLeft_creator, 39);
                sparseIntArray.append(C0451e.ConstraintLayout_Layout_layout_constraintTop_creator, 40);
                sparseIntArray.append(C0451e.ConstraintLayout_Layout_layout_constraintRight_creator, 41);
                sparseIntArray.append(C0451e.ConstraintLayout_Layout_layout_constraintBottom_creator, 42);
                sparseIntArray.append(C0451e.ConstraintLayout_Layout_layout_constraintBaseline_creator, 43);
                sparseIntArray.append(C0451e.ConstraintLayout_Layout_layout_constraintTag, 51);
                sparseIntArray.append(C0451e.ConstraintLayout_Layout_layout_wrapBehaviorInParent, 66);
            }
        }

        public LayoutParams(int i6, int i7) {
            super(i6, i7);
            this.f2730a = -1;
            this.f2732b = -1;
            this.f2734c = -1.0f;
            this.f2736d = true;
            this.f2738e = -1;
            this.f2740f = -1;
            this.f2742g = -1;
            this.f2744h = -1;
            this.f2746i = -1;
            this.f2748j = -1;
            this.f2750k = -1;
            this.f2752l = -1;
            this.f2754m = -1;
            this.f2756n = -1;
            this.f2758o = -1;
            this.f2760p = -1;
            this.f2762q = 0;
            this.f2764r = 0.0f;
            this.f2766s = -1;
            this.f2768t = -1;
            this.f2770u = -1;
            this.f2772v = -1;
            this.f2774w = Integer.MIN_VALUE;
            this.f2776x = Integer.MIN_VALUE;
            this.f2777y = Integer.MIN_VALUE;
            this.f2778z = Integer.MIN_VALUE;
            this.f2704A = Integer.MIN_VALUE;
            this.f2705B = Integer.MIN_VALUE;
            this.f2706C = Integer.MIN_VALUE;
            this.f2707D = 0;
            this.f2708E = true;
            this.f2709F = true;
            this.f2710G = 0.5f;
            this.f2711H = 0.5f;
            this.f2712I = null;
            this.f2713J = 0.0f;
            this.f2714K = 1;
            this.f2715L = -1.0f;
            this.f2716M = -1.0f;
            this.f2717N = 0;
            this.f2718O = 0;
            this.f2719P = 0;
            this.f2720Q = 0;
            this.f2721R = 0;
            this.f2722S = 0;
            this.f2723T = 0;
            this.f2724U = 0;
            this.f2725V = 1.0f;
            this.f2726W = 1.0f;
            this.f2727X = -1;
            this.f2728Y = -1;
            this.f2729Z = -1;
            this.f2731a0 = false;
            this.f2733b0 = false;
            this.f2735c0 = null;
            this.f2737d0 = 0;
            this.f2739e0 = true;
            this.f2741f0 = true;
            this.f2743g0 = false;
            this.f2745h0 = false;
            this.f2747i0 = false;
            this.f2749j0 = false;
            this.f2751k0 = false;
            this.f2753l0 = -1;
            this.f2755m0 = -1;
            this.f2757n0 = -1;
            this.f2759o0 = -1;
            this.f2761p0 = Integer.MIN_VALUE;
            this.f2763q0 = Integer.MIN_VALUE;
            this.f2765r0 = 0.5f;
            this.f2773v0 = new ConstraintWidget();
            this.f2775w0 = false;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            String str;
            this.f2730a = -1;
            this.f2732b = -1;
            this.f2734c = -1.0f;
            this.f2736d = true;
            this.f2738e = -1;
            this.f2740f = -1;
            this.f2742g = -1;
            this.f2744h = -1;
            this.f2746i = -1;
            this.f2748j = -1;
            this.f2750k = -1;
            this.f2752l = -1;
            this.f2754m = -1;
            this.f2756n = -1;
            this.f2758o = -1;
            this.f2760p = -1;
            this.f2762q = 0;
            this.f2764r = 0.0f;
            this.f2766s = -1;
            this.f2768t = -1;
            this.f2770u = -1;
            this.f2772v = -1;
            this.f2774w = Integer.MIN_VALUE;
            this.f2776x = Integer.MIN_VALUE;
            this.f2777y = Integer.MIN_VALUE;
            this.f2778z = Integer.MIN_VALUE;
            this.f2704A = Integer.MIN_VALUE;
            this.f2705B = Integer.MIN_VALUE;
            this.f2706C = Integer.MIN_VALUE;
            this.f2707D = 0;
            this.f2708E = true;
            this.f2709F = true;
            this.f2710G = 0.5f;
            this.f2711H = 0.5f;
            this.f2712I = null;
            this.f2713J = 0.0f;
            this.f2714K = 1;
            this.f2715L = -1.0f;
            this.f2716M = -1.0f;
            this.f2717N = 0;
            this.f2718O = 0;
            this.f2719P = 0;
            this.f2720Q = 0;
            this.f2721R = 0;
            this.f2722S = 0;
            this.f2723T = 0;
            this.f2724U = 0;
            this.f2725V = 1.0f;
            this.f2726W = 1.0f;
            this.f2727X = -1;
            this.f2728Y = -1;
            this.f2729Z = -1;
            this.f2731a0 = false;
            this.f2733b0 = false;
            this.f2735c0 = null;
            this.f2737d0 = 0;
            this.f2739e0 = true;
            this.f2741f0 = true;
            this.f2743g0 = false;
            this.f2745h0 = false;
            this.f2747i0 = false;
            this.f2749j0 = false;
            this.f2751k0 = false;
            this.f2753l0 = -1;
            this.f2755m0 = -1;
            this.f2757n0 = -1;
            this.f2759o0 = -1;
            this.f2761p0 = Integer.MIN_VALUE;
            this.f2763q0 = Integer.MIN_VALUE;
            this.f2765r0 = 0.5f;
            this.f2773v0 = new ConstraintWidget();
            this.f2775w0 = false;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0451e.ConstraintLayout_Layout);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = obtainStyledAttributes.getIndex(i6);
                int i7 = C0444a.f2779a.get(index);
                switch (i7) {
                    case 1:
                        this.f2729Z = obtainStyledAttributes.getInt(index, this.f2729Z);
                        continue;
                    case 2:
                        int resourceId = obtainStyledAttributes.getResourceId(index, this.f2760p);
                        this.f2760p = resourceId;
                        if (resourceId == -1) {
                            this.f2760p = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            continue;
                        }
                    case 3:
                        this.f2762q = obtainStyledAttributes.getDimensionPixelSize(index, this.f2762q);
                        continue;
                    case 4:
                        float f6 = obtainStyledAttributes.getFloat(index, this.f2764r) % 360.0f;
                        this.f2764r = f6;
                        if (f6 < 0.0f) {
                            this.f2764r = (360.0f - f6) % 360.0f;
                            break;
                        } else {
                            continue;
                        }
                    case 5:
                        this.f2730a = obtainStyledAttributes.getDimensionPixelOffset(index, this.f2730a);
                        continue;
                    case 6:
                        this.f2732b = obtainStyledAttributes.getDimensionPixelOffset(index, this.f2732b);
                        continue;
                    case 7:
                        this.f2734c = obtainStyledAttributes.getFloat(index, this.f2734c);
                        continue;
                    case 8:
                        int resourceId2 = obtainStyledAttributes.getResourceId(index, this.f2738e);
                        this.f2738e = resourceId2;
                        if (resourceId2 == -1) {
                            this.f2738e = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            continue;
                        }
                    case 9:
                        int resourceId3 = obtainStyledAttributes.getResourceId(index, this.f2740f);
                        this.f2740f = resourceId3;
                        if (resourceId3 == -1) {
                            this.f2740f = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            continue;
                        }
                    case 10:
                        int resourceId4 = obtainStyledAttributes.getResourceId(index, this.f2742g);
                        this.f2742g = resourceId4;
                        if (resourceId4 == -1) {
                            this.f2742g = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            continue;
                        }
                    case 11:
                        int resourceId5 = obtainStyledAttributes.getResourceId(index, this.f2744h);
                        this.f2744h = resourceId5;
                        if (resourceId5 == -1) {
                            this.f2744h = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            continue;
                        }
                    case 12:
                        int resourceId6 = obtainStyledAttributes.getResourceId(index, this.f2746i);
                        this.f2746i = resourceId6;
                        if (resourceId6 == -1) {
                            this.f2746i = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            continue;
                        }
                    case 13:
                        int resourceId7 = obtainStyledAttributes.getResourceId(index, this.f2748j);
                        this.f2748j = resourceId7;
                        if (resourceId7 == -1) {
                            this.f2748j = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            continue;
                        }
                    case 14:
                        int resourceId8 = obtainStyledAttributes.getResourceId(index, this.f2750k);
                        this.f2750k = resourceId8;
                        if (resourceId8 == -1) {
                            this.f2750k = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            continue;
                        }
                    case 15:
                        int resourceId9 = obtainStyledAttributes.getResourceId(index, this.f2752l);
                        this.f2752l = resourceId9;
                        if (resourceId9 == -1) {
                            this.f2752l = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            continue;
                        }
                    case 16:
                        int resourceId10 = obtainStyledAttributes.getResourceId(index, this.f2754m);
                        this.f2754m = resourceId10;
                        if (resourceId10 == -1) {
                            this.f2754m = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            continue;
                        }
                    case 17:
                        int resourceId11 = obtainStyledAttributes.getResourceId(index, this.f2766s);
                        this.f2766s = resourceId11;
                        if (resourceId11 == -1) {
                            this.f2766s = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            continue;
                        }
                    case 18:
                        int resourceId12 = obtainStyledAttributes.getResourceId(index, this.f2768t);
                        this.f2768t = resourceId12;
                        if (resourceId12 == -1) {
                            this.f2768t = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            continue;
                        }
                    case 19:
                        int resourceId13 = obtainStyledAttributes.getResourceId(index, this.f2770u);
                        this.f2770u = resourceId13;
                        if (resourceId13 == -1) {
                            this.f2770u = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            continue;
                        }
                    case 20:
                        int resourceId14 = obtainStyledAttributes.getResourceId(index, this.f2772v);
                        this.f2772v = resourceId14;
                        if (resourceId14 == -1) {
                            this.f2772v = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            continue;
                        }
                    case 21:
                        this.f2774w = obtainStyledAttributes.getDimensionPixelSize(index, this.f2774w);
                        continue;
                    case 22:
                        this.f2776x = obtainStyledAttributes.getDimensionPixelSize(index, this.f2776x);
                        continue;
                    case 23:
                        this.f2777y = obtainStyledAttributes.getDimensionPixelSize(index, this.f2777y);
                        continue;
                    case 24:
                        this.f2778z = obtainStyledAttributes.getDimensionPixelSize(index, this.f2778z);
                        continue;
                    case 25:
                        this.f2704A = obtainStyledAttributes.getDimensionPixelSize(index, this.f2704A);
                        continue;
                    case 26:
                        this.f2705B = obtainStyledAttributes.getDimensionPixelSize(index, this.f2705B);
                        continue;
                    case 27:
                        this.f2731a0 = obtainStyledAttributes.getBoolean(index, this.f2731a0);
                        continue;
                    case 28:
                        this.f2733b0 = obtainStyledAttributes.getBoolean(index, this.f2733b0);
                        continue;
                    case 29:
                        this.f2710G = obtainStyledAttributes.getFloat(index, this.f2710G);
                        continue;
                    case 30:
                        this.f2711H = obtainStyledAttributes.getFloat(index, this.f2711H);
                        continue;
                    case 31:
                        int i8 = obtainStyledAttributes.getInt(index, 0);
                        this.f2719P = i8;
                        if (i8 == 1) {
                            str = "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead.";
                            break;
                        } else {
                            break;
                        }
                    case 32:
                        int i9 = obtainStyledAttributes.getInt(index, 0);
                        this.f2720Q = i9;
                        if (i9 == 1) {
                            str = "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead.";
                            break;
                        } else {
                            break;
                        }
                    case 33:
                        try {
                            this.f2721R = obtainStyledAttributes.getDimensionPixelSize(index, this.f2721R);
                            continue;
                        } catch (Exception unused) {
                            if (obtainStyledAttributes.getInt(index, this.f2721R) == -2) {
                                this.f2721R = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case 34:
                        try {
                            this.f2723T = obtainStyledAttributes.getDimensionPixelSize(index, this.f2723T);
                            continue;
                        } catch (Exception unused2) {
                            if (obtainStyledAttributes.getInt(index, this.f2723T) == -2) {
                                this.f2723T = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case 35:
                        this.f2725V = Math.max(0.0f, obtainStyledAttributes.getFloat(index, this.f2725V));
                        this.f2719P = 2;
                        continue;
                    case 36:
                        try {
                            this.f2722S = obtainStyledAttributes.getDimensionPixelSize(index, this.f2722S);
                            continue;
                        } catch (Exception unused3) {
                            if (obtainStyledAttributes.getInt(index, this.f2722S) == -2) {
                                this.f2722S = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case 37:
                        try {
                            this.f2724U = obtainStyledAttributes.getDimensionPixelSize(index, this.f2724U);
                            continue;
                        } catch (Exception unused4) {
                            if (obtainStyledAttributes.getInt(index, this.f2724U) == -2) {
                                this.f2724U = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case 38:
                        this.f2726W = Math.max(0.0f, obtainStyledAttributes.getFloat(index, this.f2726W));
                        this.f2720Q = 2;
                        continue;
                    default:
                        switch (i7) {
                            case 44:
                                C0448b.m2608H(this, obtainStyledAttributes.getString(index));
                                break;
                            case 45:
                                this.f2715L = obtainStyledAttributes.getFloat(index, this.f2715L);
                                break;
                            case 46:
                                this.f2716M = obtainStyledAttributes.getFloat(index, this.f2716M);
                                break;
                            case 47:
                                this.f2717N = obtainStyledAttributes.getInt(index, 0);
                                break;
                            case 48:
                                this.f2718O = obtainStyledAttributes.getInt(index, 0);
                                break;
                            case 49:
                                this.f2727X = obtainStyledAttributes.getDimensionPixelOffset(index, this.f2727X);
                                break;
                            case 50:
                                this.f2728Y = obtainStyledAttributes.getDimensionPixelOffset(index, this.f2728Y);
                                break;
                            case 51:
                                this.f2735c0 = obtainStyledAttributes.getString(index);
                                break;
                            case 52:
                                int resourceId15 = obtainStyledAttributes.getResourceId(index, this.f2756n);
                                this.f2756n = resourceId15;
                                if (resourceId15 == -1) {
                                    this.f2756n = obtainStyledAttributes.getInt(index, -1);
                                    break;
                                } else {
                                    break;
                                }
                            case 53:
                                int resourceId16 = obtainStyledAttributes.getResourceId(index, this.f2758o);
                                this.f2758o = resourceId16;
                                if (resourceId16 == -1) {
                                    this.f2758o = obtainStyledAttributes.getInt(index, -1);
                                    break;
                                } else {
                                    break;
                                }
                            case 54:
                                this.f2707D = obtainStyledAttributes.getDimensionPixelSize(index, this.f2707D);
                                break;
                            case 55:
                                this.f2706C = obtainStyledAttributes.getDimensionPixelSize(index, this.f2706C);
                                break;
                            default:
                                switch (i7) {
                                    case 64:
                                        C0448b.m2606F(this, obtainStyledAttributes, index, 0);
                                        this.f2708E = true;
                                        break;
                                    case 65:
                                        C0448b.m2606F(this, obtainStyledAttributes, index, 1);
                                        this.f2709F = true;
                                        break;
                                    case 66:
                                        this.f2737d0 = obtainStyledAttributes.getInt(index, this.f2737d0);
                                        break;
                                    case 67:
                                        this.f2736d = obtainStyledAttributes.getBoolean(index, this.f2736d);
                                        continue;
                                }
                        }
                }
                Log.e("ConstraintLayout", str);
            }
            obtainStyledAttributes.recycle();
            m2588c();
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f2730a = -1;
            this.f2732b = -1;
            this.f2734c = -1.0f;
            this.f2736d = true;
            this.f2738e = -1;
            this.f2740f = -1;
            this.f2742g = -1;
            this.f2744h = -1;
            this.f2746i = -1;
            this.f2748j = -1;
            this.f2750k = -1;
            this.f2752l = -1;
            this.f2754m = -1;
            this.f2756n = -1;
            this.f2758o = -1;
            this.f2760p = -1;
            this.f2762q = 0;
            this.f2764r = 0.0f;
            this.f2766s = -1;
            this.f2768t = -1;
            this.f2770u = -1;
            this.f2772v = -1;
            this.f2774w = Integer.MIN_VALUE;
            this.f2776x = Integer.MIN_VALUE;
            this.f2777y = Integer.MIN_VALUE;
            this.f2778z = Integer.MIN_VALUE;
            this.f2704A = Integer.MIN_VALUE;
            this.f2705B = Integer.MIN_VALUE;
            this.f2706C = Integer.MIN_VALUE;
            this.f2707D = 0;
            this.f2708E = true;
            this.f2709F = true;
            this.f2710G = 0.5f;
            this.f2711H = 0.5f;
            this.f2712I = null;
            this.f2713J = 0.0f;
            this.f2714K = 1;
            this.f2715L = -1.0f;
            this.f2716M = -1.0f;
            this.f2717N = 0;
            this.f2718O = 0;
            this.f2719P = 0;
            this.f2720Q = 0;
            this.f2721R = 0;
            this.f2722S = 0;
            this.f2723T = 0;
            this.f2724U = 0;
            this.f2725V = 1.0f;
            this.f2726W = 1.0f;
            this.f2727X = -1;
            this.f2728Y = -1;
            this.f2729Z = -1;
            this.f2731a0 = false;
            this.f2733b0 = false;
            this.f2735c0 = null;
            this.f2737d0 = 0;
            this.f2739e0 = true;
            this.f2741f0 = true;
            this.f2743g0 = false;
            this.f2745h0 = false;
            this.f2747i0 = false;
            this.f2749j0 = false;
            this.f2751k0 = false;
            this.f2753l0 = -1;
            this.f2755m0 = -1;
            this.f2757n0 = -1;
            this.f2759o0 = -1;
            this.f2761p0 = Integer.MIN_VALUE;
            this.f2763q0 = Integer.MIN_VALUE;
            this.f2765r0 = 0.5f;
            this.f2773v0 = new ConstraintWidget();
            this.f2775w0 = false;
        }

        /* renamed from: a */
        public String m2586a() {
            return this.f2735c0;
        }

        /* renamed from: b */
        public ConstraintWidget m2587b() {
            return this.f2773v0;
        }

        /* renamed from: c */
        public void m2588c() {
            this.f2745h0 = false;
            this.f2739e0 = true;
            this.f2741f0 = true;
            int i6 = ((ViewGroup.MarginLayoutParams) this).width;
            if (i6 == -2 && this.f2731a0) {
                this.f2739e0 = false;
                if (this.f2719P == 0) {
                    this.f2719P = 1;
                }
            }
            int i7 = ((ViewGroup.MarginLayoutParams) this).height;
            if (i7 == -2 && this.f2733b0) {
                this.f2741f0 = false;
                if (this.f2720Q == 0) {
                    this.f2720Q = 1;
                }
            }
            if (i6 == 0 || i6 == -1) {
                this.f2739e0 = false;
                if (i6 == 0 && this.f2719P == 1) {
                    ((ViewGroup.MarginLayoutParams) this).width = -2;
                    this.f2731a0 = true;
                }
            }
            if (i7 == 0 || i7 == -1) {
                this.f2741f0 = false;
                if (i7 == 0 && this.f2720Q == 1) {
                    ((ViewGroup.MarginLayoutParams) this).height = -2;
                    this.f2733b0 = true;
                }
            }
            if (this.f2734c == -1.0f && this.f2730a == -1 && this.f2732b == -1) {
                return;
            }
            this.f2745h0 = true;
            this.f2739e0 = true;
            this.f2741f0 = true;
            if (!(this.f2773v0 instanceof C0398f)) {
                this.f2773v0 = new C0398f();
            }
            ((C0398f) this.f2773v0).m1981E1(this.f2729Z);
        }

        /* JADX WARN: Code restructure failed: missing block: B:51:0x00d0, code lost:
        
            if (r1 > 0) goto L75;
         */
        /* JADX WARN: Code restructure failed: missing block: B:52:0x00d2, code lost:
        
            ((android.view.ViewGroup.MarginLayoutParams) r10).rightMargin = r1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:75:0x00df, code lost:
        
            if (r1 > 0) goto L75;
         */
        /* JADX WARN: Removed duplicated region for block: B:12:0x004a  */
        /* JADX WARN: Removed duplicated region for block: B:15:0x0051  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x0058  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x005e  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x0064  */
        /* JADX WARN: Removed duplicated region for block: B:33:0x007a  */
        /* JADX WARN: Removed duplicated region for block: B:34:0x0082  */
        /* JADX WARN: Removed duplicated region for block: B:55:0x00e6  */
        /* JADX WARN: Removed duplicated region for block: B:63:0x00f1  */
        @Override // android.view.ViewGroup.MarginLayoutParams, android.view.ViewGroup.LayoutParams
        @android.annotation.TargetApi(17)
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void resolveLayoutDirection(int r11) {
            /*
                Method dump skipped, instructions count: 255
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.LayoutParams.resolveLayoutDirection(int):void");
        }
    }

    /* renamed from: androidx.constraintlayout.widget.ConstraintLayout$a */
    static /* synthetic */ class C0445a {

        /* renamed from: a */
        static final /* synthetic */ int[] f2780a;

        static {
            int[] iArr = new int[ConstraintWidget.DimensionBehaviour.values().length];
            f2780a = iArr;
            try {
                iArr[ConstraintWidget.DimensionBehaviour.FIXED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2780a[ConstraintWidget.DimensionBehaviour.WRAP_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2780a[ConstraintWidget.DimensionBehaviour.MATCH_PARENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2780a[ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: androidx.constraintlayout.widget.ConstraintLayout$b */
    class C0446b implements C0382b.b {

        /* renamed from: a */
        ConstraintLayout f2781a;

        /* renamed from: b */
        int f2782b;

        /* renamed from: c */
        int f2783c;

        /* renamed from: d */
        int f2784d;

        /* renamed from: e */
        int f2785e;

        /* renamed from: f */
        int f2786f;

        /* renamed from: g */
        int f2787g;

        public C0446b(ConstraintLayout constraintLayout) {
            this.f2781a = constraintLayout;
        }

        /* renamed from: d */
        private boolean m2589d(int i6, int i7, int i8) {
            if (i6 == i7) {
                return true;
            }
            int mode = View.MeasureSpec.getMode(i6);
            View.MeasureSpec.getSize(i6);
            int mode2 = View.MeasureSpec.getMode(i7);
            int size = View.MeasureSpec.getSize(i7);
            if (mode2 == 1073741824) {
                return (mode == Integer.MIN_VALUE || mode == 0) && i8 == size;
            }
            return false;
        }

        @Override // androidx.constraintlayout.core.widgets.analyzer.C0382b.b
        /* renamed from: a */
        public final void mo1831a() {
            int childCount = this.f2781a.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = this.f2781a.getChildAt(i6);
                if (childAt instanceof Placeholder) {
                    ((Placeholder) childAt).m2595b(this.f2781a);
                }
            }
            int size = this.f2781a.f2683f.size();
            if (size > 0) {
                for (int i7 = 0; i7 < size; i7++) {
                    ((ConstraintHelper) this.f2781a.f2683f.get(i7)).m2565s(this.f2781a);
                }
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:152:0x01aa  */
        /* JADX WARN: Removed duplicated region for block: B:153:0x01a5  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x00b6  */
        /* JADX WARN: Removed duplicated region for block: B:30:0x0125  */
        /* JADX WARN: Removed duplicated region for block: B:50:0x018c  */
        /* JADX WARN: Removed duplicated region for block: B:55:0x01a3  */
        /* JADX WARN: Removed duplicated region for block: B:57:0x01a8  */
        /* JADX WARN: Removed duplicated region for block: B:60:0x01af  */
        /* JADX WARN: Removed duplicated region for block: B:64:0x01b9  */
        /* JADX WARN: Removed duplicated region for block: B:69:0x01c4  */
        /* JADX WARN: Removed duplicated region for block: B:73:0x01cf  */
        /* JADX WARN: Removed duplicated region for block: B:77:0x01da A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:78:0x01db  */
        @Override // androidx.constraintlayout.core.widgets.analyzer.C0382b.b
        @android.annotation.SuppressLint({"WrongCall"})
        /* renamed from: b */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void mo1832b(androidx.constraintlayout.core.widgets.ConstraintWidget r18, androidx.constraintlayout.core.widgets.analyzer.C0382b.a r19) {
            /*
                Method dump skipped, instructions count: 713
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.C0446b.mo1832b(androidx.constraintlayout.core.widgets.ConstraintWidget, androidx.constraintlayout.core.widgets.analyzer.b$a):void");
        }

        /* renamed from: c */
        public void m2590c(int i6, int i7, int i8, int i9, int i10, int i11) {
            this.f2782b = i8;
            this.f2783c = i9;
            this.f2784d = i10;
            this.f2785e = i11;
            this.f2786f = i6;
            this.f2787g = i7;
        }
    }

    public ConstraintLayout(Context context) {
        super(context);
        this.f2682c = new SparseArray<>();
        this.f2683f = new ArrayList<>(4);
        this.f2684g = new C0396d();
        this.f2685h = 0;
        this.f2686i = 0;
        this.f2687j = Integer.MAX_VALUE;
        this.f2688k = Integer.MAX_VALUE;
        this.f2689l = true;
        this.f2690m = 257;
        this.f2691n = null;
        this.f2692o = null;
        this.f2693p = -1;
        this.f2694q = new HashMap<>();
        this.f2695r = -1;
        this.f2696s = -1;
        this.f2697t = -1;
        this.f2698u = -1;
        this.f2699v = 0;
        this.f2700w = 0;
        this.f2701x = new SparseArray<>();
        this.f2702y = new C0446b(this);
        this.f2703z = 0;
        this.f2681A = 0;
        m2571q(null, 0, 0);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2682c = new SparseArray<>();
        this.f2683f = new ArrayList<>(4);
        this.f2684g = new C0396d();
        this.f2685h = 0;
        this.f2686i = 0;
        this.f2687j = Integer.MAX_VALUE;
        this.f2688k = Integer.MAX_VALUE;
        this.f2689l = true;
        this.f2690m = 257;
        this.f2691n = null;
        this.f2692o = null;
        this.f2693p = -1;
        this.f2694q = new HashMap<>();
        this.f2695r = -1;
        this.f2696s = -1;
        this.f2697t = -1;
        this.f2698u = -1;
        this.f2699v = 0;
        this.f2700w = 0;
        this.f2701x = new SparseArray<>();
        this.f2702y = new C0446b(this);
        this.f2703z = 0;
        this.f2681A = 0;
        m2571q(attributeSet, 0, 0);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.f2682c = new SparseArray<>();
        this.f2683f = new ArrayList<>(4);
        this.f2684g = new C0396d();
        this.f2685h = 0;
        this.f2686i = 0;
        this.f2687j = Integer.MAX_VALUE;
        this.f2688k = Integer.MAX_VALUE;
        this.f2689l = true;
        this.f2690m = 257;
        this.f2691n = null;
        this.f2692o = null;
        this.f2693p = -1;
        this.f2694q = new HashMap<>();
        this.f2695r = -1;
        this.f2696s = -1;
        this.f2697t = -1;
        this.f2698u = -1;
        this.f2699v = 0;
        this.f2700w = 0;
        this.f2701x = new SparseArray<>();
        this.f2702y = new C0446b(this);
        this.f2703z = 0;
        this.f2681A = 0;
        m2571q(attributeSet, i6, 0);
    }

    private int getPaddingWidth() {
        int max = Math.max(0, getPaddingLeft()) + Math.max(0, getPaddingRight());
        int max2 = Math.max(0, getPaddingStart()) + Math.max(0, getPaddingEnd());
        return max2 > 0 ? max2 : max;
    }

    public static C0452f getSharedValues() {
        if (f2680B == null) {
            f2680B = new C0452f();
        }
        return f2680B;
    }

    /* renamed from: n */
    private final ConstraintWidget m2570n(int i6) {
        if (i6 == 0) {
            return this.f2684g;
        }
        View view = this.f2682c.get(i6);
        if (view == null && (view = findViewById(i6)) != null && view != this && view.getParent() == this) {
            onViewAdded(view);
        }
        if (view == this) {
            return this.f2684g;
        }
        if (view == null) {
            return null;
        }
        return ((LayoutParams) view.getLayoutParams()).f2773v0;
    }

    /* renamed from: q */
    private void m2571q(AttributeSet attributeSet, int i6, int i7) {
        this.f2684g.m1692F0(this);
        this.f2684g.m1912Z1(this.f2702y);
        this.f2682c.put(getId(), this);
        this.f2691n = null;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C0451e.ConstraintLayout_Layout, i6, i7);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i8 = 0; i8 < indexCount; i8++) {
                int index = obtainStyledAttributes.getIndex(i8);
                if (index == C0451e.ConstraintLayout_Layout_android_minWidth) {
                    this.f2685h = obtainStyledAttributes.getDimensionPixelOffset(index, this.f2685h);
                } else if (index == C0451e.ConstraintLayout_Layout_android_minHeight) {
                    this.f2686i = obtainStyledAttributes.getDimensionPixelOffset(index, this.f2686i);
                } else if (index == C0451e.ConstraintLayout_Layout_android_maxWidth) {
                    this.f2687j = obtainStyledAttributes.getDimensionPixelOffset(index, this.f2687j);
                } else if (index == C0451e.ConstraintLayout_Layout_android_maxHeight) {
                    this.f2688k = obtainStyledAttributes.getDimensionPixelOffset(index, this.f2688k);
                } else if (index == C0451e.ConstraintLayout_Layout_layout_optimizationLevel) {
                    this.f2690m = obtainStyledAttributes.getInt(index, this.f2690m);
                } else if (index == C0451e.ConstraintLayout_Layout_layoutDescription) {
                    int resourceId = obtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            mo2100t(resourceId);
                        } catch (Resources.NotFoundException unused) {
                            this.f2692o = null;
                        }
                    }
                } else if (index == C0451e.ConstraintLayout_Layout_constraintSet) {
                    int resourceId2 = obtainStyledAttributes.getResourceId(index, 0);
                    try {
                        C0448b c0448b = new C0448b();
                        this.f2691n = c0448b;
                        c0448b.m2627C(getContext(), resourceId2);
                    } catch (Resources.NotFoundException unused2) {
                        this.f2691n = null;
                    }
                    this.f2693p = resourceId2;
                }
            }
            obtainStyledAttributes.recycle();
        }
        this.f2684g.m1913a2(this.f2690m);
    }

    /* renamed from: s */
    private void m2572s() {
        this.f2689l = true;
        this.f2695r = -1;
        this.f2696s = -1;
        this.f2697t = -1;
        this.f2698u = -1;
        this.f2699v = 0;
        this.f2700w = 0;
    }

    /* renamed from: w */
    private void m2573w() {
        boolean isInEditMode = isInEditMode();
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            ConstraintWidget m2581p = m2581p(getChildAt(i6));
            if (m2581p != null) {
                m2581p.mo1789v0();
            }
        }
        if (isInEditMode) {
            for (int i7 = 0; i7 < childCount; i7++) {
                View childAt = getChildAt(i7);
                try {
                    String resourceName = getResources().getResourceName(childAt.getId());
                    setDesignInformation(0, resourceName, Integer.valueOf(childAt.getId()));
                    int indexOf = resourceName.indexOf(47);
                    if (indexOf != -1) {
                        resourceName = resourceName.substring(indexOf + 1);
                    }
                    m2570n(childAt.getId()).m1694G0(resourceName);
                } catch (Resources.NotFoundException unused) {
                }
            }
        }
        if (this.f2693p != -1) {
            for (int i8 = 0; i8 < childCount; i8++) {
                View childAt2 = getChildAt(i8);
                if (childAt2.getId() == this.f2693p && (childAt2 instanceof Constraints)) {
                    this.f2691n = ((Constraints) childAt2).getConstraintSet();
                }
            }
        }
        C0448b c0448b = this.f2691n;
        if (c0448b != null) {
            c0448b.m2637k(this, true);
        }
        this.f2684g.m15286y1();
        int size = this.f2683f.size();
        if (size > 0) {
            for (int i9 = 0; i9 < size; i9++) {
                this.f2683f.get(i9).m2566v(this);
            }
        }
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt3 = getChildAt(i10);
            if (childAt3 instanceof Placeholder) {
                ((Placeholder) childAt3).m2596c(this);
            }
        }
        this.f2701x.clear();
        this.f2701x.put(0, this.f2684g);
        this.f2701x.put(getId(), this.f2684g);
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt4 = getChildAt(i11);
            this.f2701x.put(childAt4.getId(), m2581p(childAt4));
        }
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt5 = getChildAt(i12);
            ConstraintWidget m2581p2 = m2581p(childAt5);
            if (m2581p2 != null) {
                LayoutParams layoutParams = (LayoutParams) childAt5.getLayoutParams();
                this.f2684g.m15283c(m2581p2);
                m2576d(isInEditMode, childAt5, m2581p2, layoutParams, this.f2701x);
            }
        }
    }

    /* renamed from: y */
    private void m2574y(ConstraintWidget constraintWidget, LayoutParams layoutParams, SparseArray<ConstraintWidget> sparseArray, int i6, ConstraintAnchor.Type type) {
        View view = this.f2682c.get(i6);
        ConstraintWidget constraintWidget2 = sparseArray.get(i6);
        if (constraintWidget2 == null || view == null || !(view.getLayoutParams() instanceof LayoutParams)) {
            return;
        }
        layoutParams.f2743g0 = true;
        ConstraintAnchor.Type type2 = ConstraintAnchor.Type.BASELINE;
        if (type == type2) {
            LayoutParams layoutParams2 = (LayoutParams) view.getLayoutParams();
            layoutParams2.f2743g0 = true;
            layoutParams2.f2773v0.m1710O0(true);
        }
        constraintWidget.mo1773q(type2).m1656b(constraintWidget2.mo1773q(type), layoutParams.f2707D, layoutParams.f2706C, true);
        constraintWidget.m1710O0(true);
        constraintWidget.mo1773q(ConstraintAnchor.Type.TOP).m1671q();
        constraintWidget.mo1773q(ConstraintAnchor.Type.BOTTOM).m1671q();
    }

    /* renamed from: z */
    private boolean m2575z() {
        int childCount = getChildCount();
        boolean z5 = false;
        int i6 = 0;
        while (true) {
            if (i6 >= childCount) {
                break;
            }
            if (getChildAt(i6).isLayoutRequested()) {
                z5 = true;
                break;
            }
            i6++;
        }
        if (z5) {
            m2573w();
        }
        return z5;
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Removed duplicated region for block: B:103:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x011f  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m2576d(boolean r17, android.view.View r18, androidx.constraintlayout.core.widgets.ConstraintWidget r19, androidx.constraintlayout.widget.ConstraintLayout.LayoutParams r20, android.util.SparseArray<androidx.constraintlayout.core.widgets.ConstraintWidget> r21) {
        /*
            Method dump skipped, instructions count: 568
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.m2576d(boolean, android.view.View, androidx.constraintlayout.core.widgets.ConstraintWidget, androidx.constraintlayout.widget.ConstraintLayout$LayoutParams, android.util.SparseArray):void");
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        Object tag;
        int size;
        ArrayList<ConstraintHelper> arrayList = this.f2683f;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i6 = 0; i6 < size; i6++) {
                this.f2683f.get(i6).mo2030t(this);
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            float width = getWidth();
            float height = getHeight();
            int childCount = getChildCount();
            for (int i7 = 0; i7 < childCount; i7++) {
                View childAt = getChildAt(i7);
                if (childAt.getVisibility() != 8 && (tag = childAt.getTag()) != null && (tag instanceof String)) {
                    String[] split = ((String) tag).split(",");
                    if (split.length == 4) {
                        int parseInt = Integer.parseInt(split[0]);
                        int parseInt2 = Integer.parseInt(split[1]);
                        int parseInt3 = Integer.parseInt(split[2]);
                        int i8 = (int) ((parseInt / 1080.0f) * width);
                        int i9 = (int) ((parseInt2 / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        float f6 = i8;
                        float f7 = i9;
                        float f8 = i8 + ((int) ((parseInt3 / 1080.0f) * width));
                        canvas.drawLine(f6, f7, f8, f7, paint);
                        float parseInt4 = i9 + ((int) ((Integer.parseInt(split[3]) / 1920.0f) * height));
                        canvas.drawLine(f8, f7, f8, parseInt4, paint);
                        canvas.drawLine(f8, parseInt4, f6, parseInt4, paint);
                        canvas.drawLine(f6, parseInt4, f6, f7, paint);
                        paint.setColor(-16711936);
                        canvas.drawLine(f6, f7, f8, parseInt4, paint);
                        canvas.drawLine(f6, parseInt4, f8, f7, paint);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    @Override // android.view.View
    public void forceLayout() {
        m2572s();
        super.forceLayout();
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new LayoutParams(layoutParams);
    }

    public int getMaxHeight() {
        return this.f2688k;
    }

    public int getMaxWidth() {
        return this.f2687j;
    }

    public int getMinHeight() {
        return this.f2686i;
    }

    public int getMinWidth() {
        return this.f2685h;
    }

    public int getOptimizationLevel() {
        return this.f2684g.m1902N1();
    }

    public String getSceneString() {
        int id;
        StringBuilder sb = new StringBuilder();
        if (this.f2684g.f1789o == null) {
            int id2 = getId();
            if (id2 != -1) {
                this.f2684g.f1789o = getContext().getResources().getResourceEntryName(id2);
            } else {
                this.f2684g.f1789o = "parent";
            }
        }
        if (this.f2684g.m1788v() == null) {
            C0396d c0396d = this.f2684g;
            c0396d.m1694G0(c0396d.f1789o);
            Log.v("ConstraintLayout", " setDebugName " + this.f2684g.m1788v());
        }
        Iterator<ConstraintWidget> it = this.f2684g.m15284v1().iterator();
        while (it.hasNext()) {
            ConstraintWidget next = it.next();
            View view = (View) next.m1785u();
            if (view != null) {
                if (next.f1789o == null && (id = view.getId()) != -1) {
                    next.f1789o = getContext().getResources().getResourceEntryName(id);
                }
                if (next.m1788v() == null) {
                    next.m1694G0(next.f1789o);
                    Log.v("ConstraintLayout", " setDebugName " + next.m1788v());
                }
            }
        }
        this.f2684g.mo1713Q(sb);
        return sb.toString();
    }

    @Override // android.view.ViewGroup
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    /* renamed from: j */
    public Object m2579j(int i6, Object obj) {
        if (i6 != 0 || !(obj instanceof String)) {
            return null;
        }
        String str = (String) obj;
        HashMap<String, Integer> hashMap = this.f2694q;
        if (hashMap == null || !hashMap.containsKey(str)) {
            return null;
        }
        return this.f2694q.get(str);
    }

    /* renamed from: o */
    public View m2580o(int i6) {
        return this.f2682c.get(i6);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        View content;
        int childCount = getChildCount();
        boolean isInEditMode = isInEditMode();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            ConstraintWidget constraintWidget = layoutParams.f2773v0;
            if ((childAt.getVisibility() != 8 || layoutParams.f2745h0 || layoutParams.f2747i0 || layoutParams.f2751k0 || isInEditMode) && !layoutParams.f2749j0) {
                int m1729Z = constraintWidget.m1729Z();
                int m1731a0 = constraintWidget.m1731a0();
                int m1727Y = constraintWidget.m1727Y() + m1729Z;
                int m1796z = constraintWidget.m1796z() + m1731a0;
                childAt.layout(m1729Z, m1731a0, m1727Y, m1796z);
                if ((childAt instanceof Placeholder) && (content = ((Placeholder) childAt).getContent()) != null) {
                    content.setVisibility(0);
                    content.layout(m1729Z, m1731a0, m1727Y, m1796z);
                }
            }
        }
        int size = this.f2683f.size();
        if (size > 0) {
            for (int i11 = 0; i11 < size; i11++) {
                this.f2683f.get(i11).mo2029r(this);
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i6, int i7) {
        if (this.f2703z == i6) {
            int i8 = this.f2681A;
        }
        if (!this.f2689l) {
            int childCount = getChildCount();
            int i9 = 0;
            while (true) {
                if (i9 >= childCount) {
                    break;
                }
                if (getChildAt(i9).isLayoutRequested()) {
                    this.f2689l = true;
                    break;
                }
                i9++;
            }
        }
        boolean z5 = this.f2689l;
        this.f2703z = i6;
        this.f2681A = i7;
        this.f2684g.m1915c2(m2582r());
        if (this.f2689l) {
            this.f2689l = false;
            if (m2575z()) {
                this.f2684g.m1917e2();
            }
        }
        m2584v(this.f2684g, this.f2690m, i6, i7);
        m2583u(i6, i7, this.f2684g.m1727Y(), this.f2684g.m1796z(), this.f2684g.m1909U1(), this.f2684g.m1907S1());
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        ConstraintWidget m2581p = m2581p(view);
        if ((view instanceof Guideline) && !(m2581p instanceof C0398f)) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            C0398f c0398f = new C0398f();
            layoutParams.f2773v0 = c0398f;
            layoutParams.f2745h0 = true;
            c0398f.m1981E1(layoutParams.f2729Z);
        }
        if (view instanceof ConstraintHelper) {
            ConstraintHelper constraintHelper = (ConstraintHelper) view;
            constraintHelper.m2567w();
            ((LayoutParams) view.getLayoutParams()).f2747i0 = true;
            if (!this.f2683f.contains(constraintHelper)) {
                this.f2683f.add(constraintHelper);
            }
        }
        this.f2682c.put(view.getId(), view);
        this.f2689l = true;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.f2682c.remove(view.getId());
        this.f2684g.m15285x1(m2581p(view));
        this.f2683f.remove(view);
        this.f2689l = true;
    }

    /* renamed from: p */
    public final ConstraintWidget m2581p(View view) {
        if (view == this) {
            return this.f2684g;
        }
        if (view == null) {
            return null;
        }
        if (!(view.getLayoutParams() instanceof LayoutParams)) {
            view.setLayoutParams(generateLayoutParams(view.getLayoutParams()));
            if (!(view.getLayoutParams() instanceof LayoutParams)) {
                return null;
            }
        }
        return ((LayoutParams) view.getLayoutParams()).f2773v0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: r */
    public boolean m2582r() {
        return ((getContext().getApplicationInfo().flags & 4194304) != 0) && 1 == getLayoutDirection();
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        m2572s();
        super.requestLayout();
    }

    public void setConstraintSet(C0448b c0448b) {
        this.f2691n = c0448b;
    }

    public void setDesignInformation(int i6, Object obj, Object obj2) {
        if (i6 == 0 && (obj instanceof String) && (obj2 instanceof Integer)) {
            if (this.f2694q == null) {
                this.f2694q = new HashMap<>();
            }
            String str = (String) obj;
            int indexOf = str.indexOf("/");
            if (indexOf != -1) {
                str = str.substring(indexOf + 1);
            }
            this.f2694q.put(str, Integer.valueOf(((Integer) obj2).intValue()));
        }
    }

    @Override // android.view.View
    public void setId(int i6) {
        this.f2682c.remove(getId());
        super.setId(i6);
        this.f2682c.put(getId(), this);
    }

    public void setMaxHeight(int i6) {
        if (i6 == this.f2688k) {
            return;
        }
        this.f2688k = i6;
        requestLayout();
    }

    public void setMaxWidth(int i6) {
        if (i6 == this.f2687j) {
            return;
        }
        this.f2687j = i6;
        requestLayout();
    }

    public void setMinHeight(int i6) {
        if (i6 == this.f2686i) {
            return;
        }
        this.f2686i = i6;
        requestLayout();
    }

    public void setMinWidth(int i6) {
        if (i6 == this.f2685h) {
            return;
        }
        this.f2685h = i6;
        requestLayout();
    }

    public void setOnConstraintsChanged(AbstractC0449c abstractC0449c) {
        C0447a c0447a = this.f2692o;
        if (c0447a != null) {
            c0447a.m2600c(abstractC0449c);
        }
    }

    public void setOptimizationLevel(int i6) {
        this.f2690m = i6;
        this.f2684g.m1913a2(i6);
    }

    public void setState(int i6, int i7, int i8) {
        C0447a c0447a = this.f2692o;
        if (c0447a != null) {
            c0447a.m2601d(i6, i7, i8);
        }
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    /* renamed from: t */
    protected void mo2100t(int i6) {
        this.f2692o = new C0447a(getContext(), this, i6);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: u */
    public void m2583u(int i6, int i7, int i8, int i9, boolean z5, boolean z6) {
        C0446b c0446b = this.f2702y;
        int i10 = c0446b.f2785e;
        int resolveSizeAndState = View.resolveSizeAndState(i8 + c0446b.f2784d, i6, 0);
        int resolveSizeAndState2 = View.resolveSizeAndState(i9 + i10, i7, 0) & 16777215;
        int min = Math.min(this.f2687j, resolveSizeAndState & 16777215);
        int min2 = Math.min(this.f2688k, resolveSizeAndState2);
        if (z5) {
            min |= 16777216;
        }
        if (z6) {
            min2 |= 16777216;
        }
        setMeasuredDimension(min, min2);
        this.f2695r = min;
        this.f2696s = min2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: v */
    public void m2584v(C0396d c0396d, int i6, int i7, int i8) {
        int mode = View.MeasureSpec.getMode(i7);
        int size = View.MeasureSpec.getSize(i7);
        int mode2 = View.MeasureSpec.getMode(i8);
        int size2 = View.MeasureSpec.getSize(i8);
        int max = Math.max(0, getPaddingTop());
        int max2 = Math.max(0, getPaddingBottom());
        int i9 = max + max2;
        int paddingWidth = getPaddingWidth();
        this.f2702y.m2590c(i7, i8, max, max2, paddingWidth, i9);
        int max3 = Math.max(0, getPaddingStart());
        int max4 = Math.max(0, getPaddingEnd());
        int max5 = (max3 > 0 || max4 > 0) ? m2582r() ? max4 : max3 : Math.max(0, getPaddingLeft());
        int i10 = size - paddingWidth;
        int i11 = size2 - i9;
        m2585x(c0396d, mode, i10, mode2, i11);
        c0396d.m1910V1(i6, mode, i10, mode2, i11, this.f2695r, this.f2696s, max5, max);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0044, code lost:
    
        if (r3 == 0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004b, code lost:
    
        r12 = java.lang.Math.max(0, r7.f2686i);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0049, code lost:
    
        if (r3 == 0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0025, code lost:
    
        if (r3 == 0) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x002c, code lost:
    
        r10 = java.lang.Math.max(0, r7.f2685h);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x002a, code lost:
    
        if (r3 == 0) goto L14;
     */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void m2585x(androidx.constraintlayout.core.widgets.C0396d r8, int r9, int r10, int r11, int r12) {
        /*
            r7 = this;
            androidx.constraintlayout.widget.ConstraintLayout$b r0 = r7.f2702y
            int r1 = r0.f2785e
            int r0 = r0.f2784d
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r2 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.FIXED
            int r3 = r7.getChildCount()
            r4 = 1073741824(0x40000000, float:2.0)
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = 0
            if (r9 == r5) goto L28
            if (r9 == 0) goto L23
            if (r9 == r4) goto L1a
            r9 = r2
        L18:
            r10 = 0
            goto L32
        L1a:
            int r9 = r7.f2687j
            int r9 = r9 - r0
            int r10 = java.lang.Math.min(r9, r10)
            r9 = r2
            goto L32
        L23:
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r9 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.WRAP_CONTENT
            if (r3 != 0) goto L18
            goto L2c
        L28:
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r9 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.WRAP_CONTENT
            if (r3 != 0) goto L32
        L2c:
            int r10 = r7.f2685h
            int r10 = java.lang.Math.max(r6, r10)
        L32:
            if (r11 == r5) goto L47
            if (r11 == 0) goto L42
            if (r11 == r4) goto L3a
        L38:
            r12 = 0
            goto L51
        L3a:
            int r11 = r7.f2688k
            int r11 = r11 - r1
            int r12 = java.lang.Math.min(r11, r12)
            goto L51
        L42:
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r2 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.WRAP_CONTENT
            if (r3 != 0) goto L38
            goto L4b
        L47:
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r2 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.WRAP_CONTENT
            if (r3 != 0) goto L51
        L4b:
            int r11 = r7.f2686i
            int r12 = java.lang.Math.max(r6, r11)
        L51:
            int r11 = r8.m1727Y()
            if (r10 != r11) goto L5d
            int r11 = r8.m1796z()
            if (r12 == r11) goto L60
        L5d:
            r8.m1906R1()
        L60:
            r8.m1775q1(r6)
            r8.m1778r1(r6)
            int r11 = r7.f2687j
            int r11 = r11 - r0
            r8.m1734b1(r11)
            int r11 = r7.f2688k
            int r11 = r11 - r1
            r8.m1732a1(r11)
            r8.m1741e1(r6)
            r8.m1738d1(r6)
            r8.m1718T0(r9)
            r8.m1769o1(r10)
            r8.m1757k1(r2)
            r8.m1712P0(r12)
            int r9 = r7.f2685h
            int r9 = r9 - r0
            r8.m1741e1(r9)
            int r9 = r7.f2686i
            int r9 = r9 - r1
            r8.m1738d1(r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.m2585x(androidx.constraintlayout.core.widgets.d, int, int, int, int):void");
    }
}
