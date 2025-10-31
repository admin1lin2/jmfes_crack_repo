package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.motion.widget.C0414a;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Constraints;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p085m.C2945c;
import p099o.C3045b;

/* renamed from: androidx.constraintlayout.widget.b */
/* loaded from: classes.dex */
public class C0448b {

    /* renamed from: h */
    private static final int[] f2829h = {0, 4, 8};

    /* renamed from: i */
    private static SparseIntArray f2830i = new SparseIntArray();

    /* renamed from: j */
    private static SparseIntArray f2831j = new SparseIntArray();

    /* renamed from: a */
    private boolean f2832a;

    /* renamed from: b */
    public String f2833b;

    /* renamed from: c */
    public String f2834c = "";

    /* renamed from: d */
    public int f2835d = 0;

    /* renamed from: e */
    private HashMap<String, ConstraintAttribute> f2836e = new HashMap<>();

    /* renamed from: f */
    private boolean f2837f = true;

    /* renamed from: g */
    private HashMap<Integer, a> f2838g = new HashMap<>();

    /* renamed from: androidx.constraintlayout.widget.b$a */
    public static class a {

        /* renamed from: a */
        int f2839a;

        /* renamed from: b */
        String f2840b;

        /* renamed from: c */
        public final d f2841c = new d();

        /* renamed from: d */
        public final c f2842d = new c();

        /* renamed from: e */
        public final b f2843e = new b();

        /* renamed from: f */
        public final e f2844f = new e();

        /* renamed from: g */
        public HashMap<String, ConstraintAttribute> f2845g = new HashMap<>();

        /* renamed from: h */
        C3512a f2846h;

        /* renamed from: androidx.constraintlayout.widget.b$a$a, reason: collision with other inner class name */
        static class C3512a {

            /* renamed from: a */
            int[] f2847a = new int[10];

            /* renamed from: b */
            int[] f2848b = new int[10];

            /* renamed from: c */
            int f2849c = 0;

            /* renamed from: d */
            int[] f2850d = new int[10];

            /* renamed from: e */
            float[] f2851e = new float[10];

            /* renamed from: f */
            int f2852f = 0;

            /* renamed from: g */
            int[] f2853g = new int[5];

            /* renamed from: h */
            String[] f2854h = new String[5];

            /* renamed from: i */
            int f2855i = 0;

            /* renamed from: j */
            int[] f2856j = new int[4];

            /* renamed from: k */
            boolean[] f2857k = new boolean[4];

            /* renamed from: l */
            int f2858l = 0;

            C3512a() {
            }

            /* renamed from: a */
            void m2658a(int i6, float f6) {
                int i7 = this.f2852f;
                int[] iArr = this.f2850d;
                if (i7 >= iArr.length) {
                    this.f2850d = Arrays.copyOf(iArr, iArr.length * 2);
                    float[] fArr = this.f2851e;
                    this.f2851e = Arrays.copyOf(fArr, fArr.length * 2);
                }
                int[] iArr2 = this.f2850d;
                int i8 = this.f2852f;
                iArr2[i8] = i6;
                float[] fArr2 = this.f2851e;
                this.f2852f = i8 + 1;
                fArr2[i8] = f6;
            }

            /* renamed from: b */
            void m2659b(int i6, int i7) {
                int i8 = this.f2849c;
                int[] iArr = this.f2847a;
                if (i8 >= iArr.length) {
                    this.f2847a = Arrays.copyOf(iArr, iArr.length * 2);
                    int[] iArr2 = this.f2848b;
                    this.f2848b = Arrays.copyOf(iArr2, iArr2.length * 2);
                }
                int[] iArr3 = this.f2847a;
                int i9 = this.f2849c;
                iArr3[i9] = i6;
                int[] iArr4 = this.f2848b;
                this.f2849c = i9 + 1;
                iArr4[i9] = i7;
            }

            /* renamed from: c */
            void m2660c(int i6, String str) {
                int i7 = this.f2855i;
                int[] iArr = this.f2853g;
                if (i7 >= iArr.length) {
                    this.f2853g = Arrays.copyOf(iArr, iArr.length * 2);
                    String[] strArr = this.f2854h;
                    this.f2854h = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
                }
                int[] iArr2 = this.f2853g;
                int i8 = this.f2855i;
                iArr2[i8] = i6;
                String[] strArr2 = this.f2854h;
                this.f2855i = i8 + 1;
                strArr2[i8] = str;
            }

            /* renamed from: d */
            void m2661d(int i6, boolean z5) {
                int i7 = this.f2858l;
                int[] iArr = this.f2856j;
                if (i7 >= iArr.length) {
                    this.f2856j = Arrays.copyOf(iArr, iArr.length * 2);
                    boolean[] zArr = this.f2857k;
                    this.f2857k = Arrays.copyOf(zArr, zArr.length * 2);
                }
                int[] iArr2 = this.f2856j;
                int i8 = this.f2858l;
                iArr2[i8] = i6;
                boolean[] zArr2 = this.f2857k;
                this.f2858l = i8 + 1;
                zArr2[i8] = z5;
            }

            /* renamed from: e */
            void m2662e(a aVar) {
                for (int i6 = 0; i6 < this.f2849c; i6++) {
                    C0448b.m2612N(aVar, this.f2847a[i6], this.f2848b[i6]);
                }
                for (int i7 = 0; i7 < this.f2852f; i7++) {
                    C0448b.m2611M(aVar, this.f2850d[i7], this.f2851e[i7]);
                }
                for (int i8 = 0; i8 < this.f2855i; i8++) {
                    C0448b.m2613O(aVar, this.f2853g[i8], this.f2854h[i8]);
                }
                for (int i9 = 0; i9 < this.f2858l; i9++) {
                    C0448b.m2614P(aVar, this.f2856j[i9], this.f2857k[i9]);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: g */
        public void m2652g(int i6, ConstraintLayout.LayoutParams layoutParams) {
            this.f2839a = i6;
            b bVar = this.f2843e;
            bVar.f2904j = layoutParams.f2738e;
            bVar.f2906k = layoutParams.f2740f;
            bVar.f2908l = layoutParams.f2742g;
            bVar.f2910m = layoutParams.f2744h;
            bVar.f2912n = layoutParams.f2746i;
            bVar.f2914o = layoutParams.f2748j;
            bVar.f2916p = layoutParams.f2750k;
            bVar.f2918q = layoutParams.f2752l;
            bVar.f2920r = layoutParams.f2754m;
            bVar.f2921s = layoutParams.f2756n;
            bVar.f2922t = layoutParams.f2758o;
            bVar.f2923u = layoutParams.f2766s;
            bVar.f2924v = layoutParams.f2768t;
            bVar.f2925w = layoutParams.f2770u;
            bVar.f2926x = layoutParams.f2772v;
            bVar.f2927y = layoutParams.f2710G;
            bVar.f2928z = layoutParams.f2711H;
            bVar.f2860A = layoutParams.f2712I;
            bVar.f2861B = layoutParams.f2760p;
            bVar.f2862C = layoutParams.f2762q;
            bVar.f2863D = layoutParams.f2764r;
            bVar.f2864E = layoutParams.f2727X;
            bVar.f2865F = layoutParams.f2728Y;
            bVar.f2866G = layoutParams.f2729Z;
            bVar.f2900h = layoutParams.f2734c;
            bVar.f2896f = layoutParams.f2730a;
            bVar.f2898g = layoutParams.f2732b;
            bVar.f2892d = ((ViewGroup.MarginLayoutParams) layoutParams).width;
            bVar.f2894e = ((ViewGroup.MarginLayoutParams) layoutParams).height;
            bVar.f2867H = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
            bVar.f2868I = ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
            bVar.f2869J = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
            bVar.f2870K = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
            bVar.f2873N = layoutParams.f2707D;
            bVar.f2881V = layoutParams.f2716M;
            bVar.f2882W = layoutParams.f2715L;
            bVar.f2884Y = layoutParams.f2718O;
            bVar.f2883X = layoutParams.f2717N;
            bVar.f2913n0 = layoutParams.f2731a0;
            bVar.f2915o0 = layoutParams.f2733b0;
            bVar.f2885Z = layoutParams.f2719P;
            bVar.f2887a0 = layoutParams.f2720Q;
            bVar.f2889b0 = layoutParams.f2723T;
            bVar.f2891c0 = layoutParams.f2724U;
            bVar.f2893d0 = layoutParams.f2721R;
            bVar.f2895e0 = layoutParams.f2722S;
            bVar.f2897f0 = layoutParams.f2725V;
            bVar.f2899g0 = layoutParams.f2726W;
            bVar.f2911m0 = layoutParams.f2735c0;
            bVar.f2875P = layoutParams.f2776x;
            bVar.f2877R = layoutParams.f2778z;
            bVar.f2874O = layoutParams.f2774w;
            bVar.f2876Q = layoutParams.f2777y;
            bVar.f2879T = layoutParams.f2704A;
            bVar.f2878S = layoutParams.f2705B;
            bVar.f2880U = layoutParams.f2706C;
            bVar.f2919q0 = layoutParams.f2737d0;
            bVar.f2871L = layoutParams.getMarginEnd();
            this.f2843e.f2872M = layoutParams.getMarginStart();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public void m2653h(int i6, Constraints.LayoutParams layoutParams) {
            m2652g(i6, layoutParams);
            this.f2841c.f2947d = layoutParams.f2800x0;
            e eVar = this.f2844f;
            eVar.f2951b = layoutParams.f2790A0;
            eVar.f2952c = layoutParams.f2791B0;
            eVar.f2953d = layoutParams.f2792C0;
            eVar.f2954e = layoutParams.f2793D0;
            eVar.f2955f = layoutParams.f2794E0;
            eVar.f2956g = layoutParams.f2795F0;
            eVar.f2957h = layoutParams.f2796G0;
            eVar.f2959j = layoutParams.f2797H0;
            eVar.f2960k = layoutParams.f2798I0;
            eVar.f2961l = layoutParams.f2799J0;
            eVar.f2963n = layoutParams.f2802z0;
            eVar.f2962m = layoutParams.f2801y0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: i */
        public void m2654i(ConstraintHelper constraintHelper, int i6, Constraints.LayoutParams layoutParams) {
            m2653h(i6, layoutParams);
            if (constraintHelper instanceof Barrier) {
                b bVar = this.f2843e;
                bVar.f2905j0 = 1;
                Barrier barrier = (Barrier) constraintHelper;
                bVar.f2901h0 = barrier.getType();
                this.f2843e.f2907k0 = barrier.getReferencedIds();
                this.f2843e.f2903i0 = barrier.getMargin();
            }
        }

        /* renamed from: d */
        public void m2655d(a aVar) {
            C3512a c3512a = this.f2846h;
            if (c3512a != null) {
                c3512a.m2662e(aVar);
            }
        }

        /* renamed from: e */
        public void m2656e(ConstraintLayout.LayoutParams layoutParams) {
            b bVar = this.f2843e;
            layoutParams.f2738e = bVar.f2904j;
            layoutParams.f2740f = bVar.f2906k;
            layoutParams.f2742g = bVar.f2908l;
            layoutParams.f2744h = bVar.f2910m;
            layoutParams.f2746i = bVar.f2912n;
            layoutParams.f2748j = bVar.f2914o;
            layoutParams.f2750k = bVar.f2916p;
            layoutParams.f2752l = bVar.f2918q;
            layoutParams.f2754m = bVar.f2920r;
            layoutParams.f2756n = bVar.f2921s;
            layoutParams.f2758o = bVar.f2922t;
            layoutParams.f2766s = bVar.f2923u;
            layoutParams.f2768t = bVar.f2924v;
            layoutParams.f2770u = bVar.f2925w;
            layoutParams.f2772v = bVar.f2926x;
            ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = bVar.f2867H;
            ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = bVar.f2868I;
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = bVar.f2869J;
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = bVar.f2870K;
            layoutParams.f2704A = bVar.f2879T;
            layoutParams.f2705B = bVar.f2878S;
            layoutParams.f2776x = bVar.f2875P;
            layoutParams.f2778z = bVar.f2877R;
            layoutParams.f2710G = bVar.f2927y;
            layoutParams.f2711H = bVar.f2928z;
            layoutParams.f2760p = bVar.f2861B;
            layoutParams.f2762q = bVar.f2862C;
            layoutParams.f2764r = bVar.f2863D;
            layoutParams.f2712I = bVar.f2860A;
            layoutParams.f2727X = bVar.f2864E;
            layoutParams.f2728Y = bVar.f2865F;
            layoutParams.f2716M = bVar.f2881V;
            layoutParams.f2715L = bVar.f2882W;
            layoutParams.f2718O = bVar.f2884Y;
            layoutParams.f2717N = bVar.f2883X;
            layoutParams.f2731a0 = bVar.f2913n0;
            layoutParams.f2733b0 = bVar.f2915o0;
            layoutParams.f2719P = bVar.f2885Z;
            layoutParams.f2720Q = bVar.f2887a0;
            layoutParams.f2723T = bVar.f2889b0;
            layoutParams.f2724U = bVar.f2891c0;
            layoutParams.f2721R = bVar.f2893d0;
            layoutParams.f2722S = bVar.f2895e0;
            layoutParams.f2725V = bVar.f2897f0;
            layoutParams.f2726W = bVar.f2899g0;
            layoutParams.f2729Z = bVar.f2866G;
            layoutParams.f2734c = bVar.f2900h;
            layoutParams.f2730a = bVar.f2896f;
            layoutParams.f2732b = bVar.f2898g;
            ((ViewGroup.MarginLayoutParams) layoutParams).width = bVar.f2892d;
            ((ViewGroup.MarginLayoutParams) layoutParams).height = bVar.f2894e;
            String str = bVar.f2911m0;
            if (str != null) {
                layoutParams.f2735c0 = str;
            }
            layoutParams.f2737d0 = bVar.f2919q0;
            layoutParams.setMarginStart(bVar.f2872M);
            layoutParams.setMarginEnd(this.f2843e.f2871L);
            layoutParams.m2588c();
        }

        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public a clone() {
            a aVar = new a();
            aVar.f2843e.m2663a(this.f2843e);
            aVar.f2842d.m2665a(this.f2842d);
            aVar.f2841c.m2667a(this.f2841c);
            aVar.f2844f.m2669a(this.f2844f);
            aVar.f2839a = this.f2839a;
            aVar.f2846h = this.f2846h;
            return aVar;
        }
    }

    /* renamed from: androidx.constraintlayout.widget.b$b */
    public static class b {

        /* renamed from: r0 */
        private static SparseIntArray f2859r0;

        /* renamed from: d */
        public int f2892d;

        /* renamed from: e */
        public int f2894e;

        /* renamed from: k0 */
        public int[] f2907k0;

        /* renamed from: l0 */
        public String f2909l0;

        /* renamed from: m0 */
        public String f2911m0;

        /* renamed from: a */
        public boolean f2886a = false;

        /* renamed from: b */
        public boolean f2888b = false;

        /* renamed from: c */
        public boolean f2890c = false;

        /* renamed from: f */
        public int f2896f = -1;

        /* renamed from: g */
        public int f2898g = -1;

        /* renamed from: h */
        public float f2900h = -1.0f;

        /* renamed from: i */
        public boolean f2902i = true;

        /* renamed from: j */
        public int f2904j = -1;

        /* renamed from: k */
        public int f2906k = -1;

        /* renamed from: l */
        public int f2908l = -1;

        /* renamed from: m */
        public int f2910m = -1;

        /* renamed from: n */
        public int f2912n = -1;

        /* renamed from: o */
        public int f2914o = -1;

        /* renamed from: p */
        public int f2916p = -1;

        /* renamed from: q */
        public int f2918q = -1;

        /* renamed from: r */
        public int f2920r = -1;

        /* renamed from: s */
        public int f2921s = -1;

        /* renamed from: t */
        public int f2922t = -1;

        /* renamed from: u */
        public int f2923u = -1;

        /* renamed from: v */
        public int f2924v = -1;

        /* renamed from: w */
        public int f2925w = -1;

        /* renamed from: x */
        public int f2926x = -1;

        /* renamed from: y */
        public float f2927y = 0.5f;

        /* renamed from: z */
        public float f2928z = 0.5f;

        /* renamed from: A */
        public String f2860A = null;

        /* renamed from: B */
        public int f2861B = -1;

        /* renamed from: C */
        public int f2862C = 0;

        /* renamed from: D */
        public float f2863D = 0.0f;

        /* renamed from: E */
        public int f2864E = -1;

        /* renamed from: F */
        public int f2865F = -1;

        /* renamed from: G */
        public int f2866G = -1;

        /* renamed from: H */
        public int f2867H = 0;

        /* renamed from: I */
        public int f2868I = 0;

        /* renamed from: J */
        public int f2869J = 0;

        /* renamed from: K */
        public int f2870K = 0;

        /* renamed from: L */
        public int f2871L = 0;

        /* renamed from: M */
        public int f2872M = 0;

        /* renamed from: N */
        public int f2873N = 0;

        /* renamed from: O */
        public int f2874O = Integer.MIN_VALUE;

        /* renamed from: P */
        public int f2875P = Integer.MIN_VALUE;

        /* renamed from: Q */
        public int f2876Q = Integer.MIN_VALUE;

        /* renamed from: R */
        public int f2877R = Integer.MIN_VALUE;

        /* renamed from: S */
        public int f2878S = Integer.MIN_VALUE;

        /* renamed from: T */
        public int f2879T = Integer.MIN_VALUE;

        /* renamed from: U */
        public int f2880U = Integer.MIN_VALUE;

        /* renamed from: V */
        public float f2881V = -1.0f;

        /* renamed from: W */
        public float f2882W = -1.0f;

        /* renamed from: X */
        public int f2883X = 0;

        /* renamed from: Y */
        public int f2884Y = 0;

        /* renamed from: Z */
        public int f2885Z = 0;

        /* renamed from: a0 */
        public int f2887a0 = 0;

        /* renamed from: b0 */
        public int f2889b0 = 0;

        /* renamed from: c0 */
        public int f2891c0 = 0;

        /* renamed from: d0 */
        public int f2893d0 = 0;

        /* renamed from: e0 */
        public int f2895e0 = 0;

        /* renamed from: f0 */
        public float f2897f0 = 1.0f;

        /* renamed from: g0 */
        public float f2899g0 = 1.0f;

        /* renamed from: h0 */
        public int f2901h0 = -1;

        /* renamed from: i0 */
        public int f2903i0 = 0;

        /* renamed from: j0 */
        public int f2905j0 = -1;

        /* renamed from: n0 */
        public boolean f2913n0 = false;

        /* renamed from: o0 */
        public boolean f2915o0 = false;

        /* renamed from: p0 */
        public boolean f2917p0 = true;

        /* renamed from: q0 */
        public int f2919q0 = 0;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f2859r0 = sparseIntArray;
            sparseIntArray.append(C0451e.Layout_layout_constraintLeft_toLeftOf, 24);
            f2859r0.append(C0451e.Layout_layout_constraintLeft_toRightOf, 25);
            f2859r0.append(C0451e.Layout_layout_constraintRight_toLeftOf, 28);
            f2859r0.append(C0451e.Layout_layout_constraintRight_toRightOf, 29);
            f2859r0.append(C0451e.Layout_layout_constraintTop_toTopOf, 35);
            f2859r0.append(C0451e.Layout_layout_constraintTop_toBottomOf, 34);
            f2859r0.append(C0451e.Layout_layout_constraintBottom_toTopOf, 4);
            f2859r0.append(C0451e.Layout_layout_constraintBottom_toBottomOf, 3);
            f2859r0.append(C0451e.Layout_layout_constraintBaseline_toBaselineOf, 1);
            f2859r0.append(C0451e.Layout_layout_editor_absoluteX, 6);
            f2859r0.append(C0451e.Layout_layout_editor_absoluteY, 7);
            f2859r0.append(C0451e.Layout_layout_constraintGuide_begin, 17);
            f2859r0.append(C0451e.Layout_layout_constraintGuide_end, 18);
            f2859r0.append(C0451e.Layout_layout_constraintGuide_percent, 19);
            f2859r0.append(C0451e.Layout_guidelineUseRtl, 90);
            f2859r0.append(C0451e.Layout_android_orientation, 26);
            f2859r0.append(C0451e.Layout_layout_constraintStart_toEndOf, 31);
            f2859r0.append(C0451e.Layout_layout_constraintStart_toStartOf, 32);
            f2859r0.append(C0451e.Layout_layout_constraintEnd_toStartOf, 10);
            f2859r0.append(C0451e.Layout_layout_constraintEnd_toEndOf, 9);
            f2859r0.append(C0451e.Layout_layout_goneMarginLeft, 13);
            f2859r0.append(C0451e.Layout_layout_goneMarginTop, 16);
            f2859r0.append(C0451e.Layout_layout_goneMarginRight, 14);
            f2859r0.append(C0451e.Layout_layout_goneMarginBottom, 11);
            f2859r0.append(C0451e.Layout_layout_goneMarginStart, 15);
            f2859r0.append(C0451e.Layout_layout_goneMarginEnd, 12);
            f2859r0.append(C0451e.Layout_layout_constraintVertical_weight, 38);
            f2859r0.append(C0451e.Layout_layout_constraintHorizontal_weight, 37);
            f2859r0.append(C0451e.Layout_layout_constraintHorizontal_chainStyle, 39);
            f2859r0.append(C0451e.Layout_layout_constraintVertical_chainStyle, 40);
            f2859r0.append(C0451e.Layout_layout_constraintHorizontal_bias, 20);
            f2859r0.append(C0451e.Layout_layout_constraintVertical_bias, 36);
            f2859r0.append(C0451e.Layout_layout_constraintDimensionRatio, 5);
            f2859r0.append(C0451e.Layout_layout_constraintLeft_creator, 91);
            f2859r0.append(C0451e.Layout_layout_constraintTop_creator, 91);
            f2859r0.append(C0451e.Layout_layout_constraintRight_creator, 91);
            f2859r0.append(C0451e.Layout_layout_constraintBottom_creator, 91);
            f2859r0.append(C0451e.Layout_layout_constraintBaseline_creator, 91);
            f2859r0.append(C0451e.Layout_android_layout_marginLeft, 23);
            f2859r0.append(C0451e.Layout_android_layout_marginRight, 27);
            f2859r0.append(C0451e.Layout_android_layout_marginStart, 30);
            f2859r0.append(C0451e.Layout_android_layout_marginEnd, 8);
            f2859r0.append(C0451e.Layout_android_layout_marginTop, 33);
            f2859r0.append(C0451e.Layout_android_layout_marginBottom, 2);
            f2859r0.append(C0451e.Layout_android_layout_width, 22);
            f2859r0.append(C0451e.Layout_android_layout_height, 21);
            f2859r0.append(C0451e.Layout_layout_constraintWidth, 41);
            f2859r0.append(C0451e.Layout_layout_constraintHeight, 42);
            f2859r0.append(C0451e.Layout_layout_constrainedWidth, 41);
            f2859r0.append(C0451e.Layout_layout_constrainedHeight, 42);
            f2859r0.append(C0451e.Layout_layout_wrapBehaviorInParent, 76);
            f2859r0.append(C0451e.Layout_layout_constraintCircle, 61);
            f2859r0.append(C0451e.Layout_layout_constraintCircleRadius, 62);
            f2859r0.append(C0451e.Layout_layout_constraintCircleAngle, 63);
            f2859r0.append(C0451e.Layout_layout_constraintWidth_percent, 69);
            f2859r0.append(C0451e.Layout_layout_constraintHeight_percent, 70);
            f2859r0.append(C0451e.Layout_chainUseRtl, 71);
            f2859r0.append(C0451e.Layout_barrierDirection, 72);
            f2859r0.append(C0451e.Layout_barrierMargin, 73);
            f2859r0.append(C0451e.Layout_constraint_referenced_ids, 74);
            f2859r0.append(C0451e.Layout_barrierAllowsGoneWidgets, 75);
        }

        /* renamed from: a */
        public void m2663a(b bVar) {
            this.f2886a = bVar.f2886a;
            this.f2892d = bVar.f2892d;
            this.f2888b = bVar.f2888b;
            this.f2894e = bVar.f2894e;
            this.f2896f = bVar.f2896f;
            this.f2898g = bVar.f2898g;
            this.f2900h = bVar.f2900h;
            this.f2902i = bVar.f2902i;
            this.f2904j = bVar.f2904j;
            this.f2906k = bVar.f2906k;
            this.f2908l = bVar.f2908l;
            this.f2910m = bVar.f2910m;
            this.f2912n = bVar.f2912n;
            this.f2914o = bVar.f2914o;
            this.f2916p = bVar.f2916p;
            this.f2918q = bVar.f2918q;
            this.f2920r = bVar.f2920r;
            this.f2921s = bVar.f2921s;
            this.f2922t = bVar.f2922t;
            this.f2923u = bVar.f2923u;
            this.f2924v = bVar.f2924v;
            this.f2925w = bVar.f2925w;
            this.f2926x = bVar.f2926x;
            this.f2927y = bVar.f2927y;
            this.f2928z = bVar.f2928z;
            this.f2860A = bVar.f2860A;
            this.f2861B = bVar.f2861B;
            this.f2862C = bVar.f2862C;
            this.f2863D = bVar.f2863D;
            this.f2864E = bVar.f2864E;
            this.f2865F = bVar.f2865F;
            this.f2866G = bVar.f2866G;
            this.f2867H = bVar.f2867H;
            this.f2868I = bVar.f2868I;
            this.f2869J = bVar.f2869J;
            this.f2870K = bVar.f2870K;
            this.f2871L = bVar.f2871L;
            this.f2872M = bVar.f2872M;
            this.f2873N = bVar.f2873N;
            this.f2874O = bVar.f2874O;
            this.f2875P = bVar.f2875P;
            this.f2876Q = bVar.f2876Q;
            this.f2877R = bVar.f2877R;
            this.f2878S = bVar.f2878S;
            this.f2879T = bVar.f2879T;
            this.f2880U = bVar.f2880U;
            this.f2881V = bVar.f2881V;
            this.f2882W = bVar.f2882W;
            this.f2883X = bVar.f2883X;
            this.f2884Y = bVar.f2884Y;
            this.f2885Z = bVar.f2885Z;
            this.f2887a0 = bVar.f2887a0;
            this.f2889b0 = bVar.f2889b0;
            this.f2891c0 = bVar.f2891c0;
            this.f2893d0 = bVar.f2893d0;
            this.f2895e0 = bVar.f2895e0;
            this.f2897f0 = bVar.f2897f0;
            this.f2899g0 = bVar.f2899g0;
            this.f2901h0 = bVar.f2901h0;
            this.f2903i0 = bVar.f2903i0;
            this.f2905j0 = bVar.f2905j0;
            this.f2911m0 = bVar.f2911m0;
            int[] iArr = bVar.f2907k0;
            if (iArr == null || bVar.f2909l0 != null) {
                this.f2907k0 = null;
            } else {
                this.f2907k0 = Arrays.copyOf(iArr, iArr.length);
            }
            this.f2909l0 = bVar.f2909l0;
            this.f2913n0 = bVar.f2913n0;
            this.f2915o0 = bVar.f2915o0;
            this.f2917p0 = bVar.f2917p0;
            this.f2919q0 = bVar.f2919q0;
        }

        /* renamed from: b */
        void m2664b(Context context, AttributeSet attributeSet) {
            StringBuilder sb;
            String str;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0451e.Layout);
            this.f2888b = true;
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = obtainStyledAttributes.getIndex(i6);
                int i7 = f2859r0.get(index);
                switch (i7) {
                    case 1:
                        this.f2920r = C0448b.m2605E(obtainStyledAttributes, index, this.f2920r);
                        break;
                    case 2:
                        this.f2870K = obtainStyledAttributes.getDimensionPixelSize(index, this.f2870K);
                        break;
                    case 3:
                        this.f2918q = C0448b.m2605E(obtainStyledAttributes, index, this.f2918q);
                        break;
                    case 4:
                        this.f2916p = C0448b.m2605E(obtainStyledAttributes, index, this.f2916p);
                        break;
                    case 5:
                        this.f2860A = obtainStyledAttributes.getString(index);
                        break;
                    case 6:
                        this.f2864E = obtainStyledAttributes.getDimensionPixelOffset(index, this.f2864E);
                        break;
                    case 7:
                        this.f2865F = obtainStyledAttributes.getDimensionPixelOffset(index, this.f2865F);
                        break;
                    case 8:
                        this.f2871L = obtainStyledAttributes.getDimensionPixelSize(index, this.f2871L);
                        break;
                    case 9:
                        this.f2926x = C0448b.m2605E(obtainStyledAttributes, index, this.f2926x);
                        break;
                    case 10:
                        this.f2925w = C0448b.m2605E(obtainStyledAttributes, index, this.f2925w);
                        break;
                    case 11:
                        this.f2877R = obtainStyledAttributes.getDimensionPixelSize(index, this.f2877R);
                        break;
                    case 12:
                        this.f2878S = obtainStyledAttributes.getDimensionPixelSize(index, this.f2878S);
                        break;
                    case 13:
                        this.f2874O = obtainStyledAttributes.getDimensionPixelSize(index, this.f2874O);
                        break;
                    case 14:
                        this.f2876Q = obtainStyledAttributes.getDimensionPixelSize(index, this.f2876Q);
                        break;
                    case 15:
                        this.f2879T = obtainStyledAttributes.getDimensionPixelSize(index, this.f2879T);
                        break;
                    case 16:
                        this.f2875P = obtainStyledAttributes.getDimensionPixelSize(index, this.f2875P);
                        break;
                    case 17:
                        this.f2896f = obtainStyledAttributes.getDimensionPixelOffset(index, this.f2896f);
                        break;
                    case 18:
                        this.f2898g = obtainStyledAttributes.getDimensionPixelOffset(index, this.f2898g);
                        break;
                    case 19:
                        this.f2900h = obtainStyledAttributes.getFloat(index, this.f2900h);
                        break;
                    case 20:
                        this.f2927y = obtainStyledAttributes.getFloat(index, this.f2927y);
                        break;
                    case 21:
                        this.f2894e = obtainStyledAttributes.getLayoutDimension(index, this.f2894e);
                        break;
                    case 22:
                        this.f2892d = obtainStyledAttributes.getLayoutDimension(index, this.f2892d);
                        break;
                    case 23:
                        this.f2867H = obtainStyledAttributes.getDimensionPixelSize(index, this.f2867H);
                        break;
                    case 24:
                        this.f2904j = C0448b.m2605E(obtainStyledAttributes, index, this.f2904j);
                        break;
                    case 25:
                        this.f2906k = C0448b.m2605E(obtainStyledAttributes, index, this.f2906k);
                        break;
                    case 26:
                        this.f2866G = obtainStyledAttributes.getInt(index, this.f2866G);
                        break;
                    case 27:
                        this.f2868I = obtainStyledAttributes.getDimensionPixelSize(index, this.f2868I);
                        break;
                    case 28:
                        this.f2908l = C0448b.m2605E(obtainStyledAttributes, index, this.f2908l);
                        break;
                    case 29:
                        this.f2910m = C0448b.m2605E(obtainStyledAttributes, index, this.f2910m);
                        break;
                    case 30:
                        this.f2872M = obtainStyledAttributes.getDimensionPixelSize(index, this.f2872M);
                        break;
                    case 31:
                        this.f2923u = C0448b.m2605E(obtainStyledAttributes, index, this.f2923u);
                        break;
                    case 32:
                        this.f2924v = C0448b.m2605E(obtainStyledAttributes, index, this.f2924v);
                        break;
                    case 33:
                        this.f2869J = obtainStyledAttributes.getDimensionPixelSize(index, this.f2869J);
                        break;
                    case 34:
                        this.f2914o = C0448b.m2605E(obtainStyledAttributes, index, this.f2914o);
                        break;
                    case 35:
                        this.f2912n = C0448b.m2605E(obtainStyledAttributes, index, this.f2912n);
                        break;
                    case 36:
                        this.f2928z = obtainStyledAttributes.getFloat(index, this.f2928z);
                        break;
                    case 37:
                        this.f2882W = obtainStyledAttributes.getFloat(index, this.f2882W);
                        break;
                    case 38:
                        this.f2881V = obtainStyledAttributes.getFloat(index, this.f2881V);
                        break;
                    case 39:
                        this.f2883X = obtainStyledAttributes.getInt(index, this.f2883X);
                        break;
                    case 40:
                        this.f2884Y = obtainStyledAttributes.getInt(index, this.f2884Y);
                        break;
                    case 41:
                        C0448b.m2606F(this, obtainStyledAttributes, index, 0);
                        break;
                    case 42:
                        C0448b.m2606F(this, obtainStyledAttributes, index, 1);
                        break;
                    default:
                        switch (i7) {
                            case 61:
                                this.f2861B = C0448b.m2605E(obtainStyledAttributes, index, this.f2861B);
                                break;
                            case 62:
                                this.f2862C = obtainStyledAttributes.getDimensionPixelSize(index, this.f2862C);
                                break;
                            case 63:
                                this.f2863D = obtainStyledAttributes.getFloat(index, this.f2863D);
                                break;
                            default:
                                switch (i7) {
                                    case 69:
                                        this.f2897f0 = obtainStyledAttributes.getFloat(index, 1.0f);
                                        continue;
                                    case 70:
                                        this.f2899g0 = obtainStyledAttributes.getFloat(index, 1.0f);
                                        continue;
                                    case 71:
                                        Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                                        continue;
                                    case 72:
                                        this.f2901h0 = obtainStyledAttributes.getInt(index, this.f2901h0);
                                        continue;
                                    case 73:
                                        this.f2903i0 = obtainStyledAttributes.getDimensionPixelSize(index, this.f2903i0);
                                        continue;
                                    case 74:
                                        this.f2909l0 = obtainStyledAttributes.getString(index);
                                        continue;
                                    case 75:
                                        this.f2917p0 = obtainStyledAttributes.getBoolean(index, this.f2917p0);
                                        continue;
                                    case 76:
                                        this.f2919q0 = obtainStyledAttributes.getInt(index, this.f2919q0);
                                        continue;
                                    case 77:
                                        this.f2921s = C0448b.m2605E(obtainStyledAttributes, index, this.f2921s);
                                        continue;
                                    case 78:
                                        this.f2922t = C0448b.m2605E(obtainStyledAttributes, index, this.f2922t);
                                        continue;
                                    case 79:
                                        this.f2880U = obtainStyledAttributes.getDimensionPixelSize(index, this.f2880U);
                                        continue;
                                    case 80:
                                        this.f2873N = obtainStyledAttributes.getDimensionPixelSize(index, this.f2873N);
                                        continue;
                                    case 81:
                                        this.f2885Z = obtainStyledAttributes.getInt(index, this.f2885Z);
                                        continue;
                                    case 82:
                                        this.f2887a0 = obtainStyledAttributes.getInt(index, this.f2887a0);
                                        continue;
                                    case 83:
                                        this.f2891c0 = obtainStyledAttributes.getDimensionPixelSize(index, this.f2891c0);
                                        continue;
                                    case 84:
                                        this.f2889b0 = obtainStyledAttributes.getDimensionPixelSize(index, this.f2889b0);
                                        continue;
                                    case 85:
                                        this.f2895e0 = obtainStyledAttributes.getDimensionPixelSize(index, this.f2895e0);
                                        continue;
                                    case 86:
                                        this.f2893d0 = obtainStyledAttributes.getDimensionPixelSize(index, this.f2893d0);
                                        continue;
                                    case 87:
                                        this.f2913n0 = obtainStyledAttributes.getBoolean(index, this.f2913n0);
                                        continue;
                                    case 88:
                                        this.f2915o0 = obtainStyledAttributes.getBoolean(index, this.f2915o0);
                                        continue;
                                    case 89:
                                        this.f2911m0 = obtainStyledAttributes.getString(index);
                                        continue;
                                    case 90:
                                        this.f2902i = obtainStyledAttributes.getBoolean(index, this.f2902i);
                                        continue;
                                    case 91:
                                        sb = new StringBuilder();
                                        str = "unused attribute 0x";
                                        break;
                                    default:
                                        sb = new StringBuilder();
                                        str = "Unknown attribute 0x";
                                        break;
                                }
                                sb.append(str);
                                sb.append(Integer.toHexString(index));
                                sb.append("   ");
                                sb.append(f2859r0.get(index));
                                Log.w("ConstraintSet", sb.toString());
                                break;
                        }
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: androidx.constraintlayout.widget.b$c */
    public static class c {

        /* renamed from: o */
        private static SparseIntArray f2929o;

        /* renamed from: a */
        public boolean f2930a = false;

        /* renamed from: b */
        public int f2931b = -1;

        /* renamed from: c */
        public int f2932c = 0;

        /* renamed from: d */
        public String f2933d = null;

        /* renamed from: e */
        public int f2934e = -1;

        /* renamed from: f */
        public int f2935f = 0;

        /* renamed from: g */
        public float f2936g = Float.NaN;

        /* renamed from: h */
        public int f2937h = -1;

        /* renamed from: i */
        public float f2938i = Float.NaN;

        /* renamed from: j */
        public float f2939j = Float.NaN;

        /* renamed from: k */
        public int f2940k = -1;

        /* renamed from: l */
        public String f2941l = null;

        /* renamed from: m */
        public int f2942m = -3;

        /* renamed from: n */
        public int f2943n = -1;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f2929o = sparseIntArray;
            sparseIntArray.append(C0451e.Motion_motionPathRotate, 1);
            f2929o.append(C0451e.Motion_pathMotionArc, 2);
            f2929o.append(C0451e.Motion_transitionEasing, 3);
            f2929o.append(C0451e.Motion_drawPath, 4);
            f2929o.append(C0451e.Motion_animateRelativeTo, 5);
            f2929o.append(C0451e.Motion_animateCircleAngleTo, 6);
            f2929o.append(C0451e.Motion_motionStagger, 7);
            f2929o.append(C0451e.Motion_quantizeMotionSteps, 8);
            f2929o.append(C0451e.Motion_quantizeMotionPhase, 9);
            f2929o.append(C0451e.Motion_quantizeMotionInterpolator, 10);
        }

        /* renamed from: a */
        public void m2665a(c cVar) {
            this.f2930a = cVar.f2930a;
            this.f2931b = cVar.f2931b;
            this.f2933d = cVar.f2933d;
            this.f2934e = cVar.f2934e;
            this.f2935f = cVar.f2935f;
            this.f2938i = cVar.f2938i;
            this.f2936g = cVar.f2936g;
            this.f2937h = cVar.f2937h;
        }

        /* renamed from: b */
        void m2666b(Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0451e.Motion);
            this.f2930a = true;
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = obtainStyledAttributes.getIndex(i6);
                switch (f2929o.get(index)) {
                    case 1:
                        this.f2938i = obtainStyledAttributes.getFloat(index, this.f2938i);
                        break;
                    case 2:
                        this.f2934e = obtainStyledAttributes.getInt(index, this.f2934e);
                        break;
                    case 3:
                        this.f2933d = obtainStyledAttributes.peekValue(index).type == 3 ? obtainStyledAttributes.getString(index) : C2945c.f12931c[obtainStyledAttributes.getInteger(index, 0)];
                        break;
                    case 4:
                        this.f2935f = obtainStyledAttributes.getInt(index, 0);
                        break;
                    case 5:
                        this.f2931b = C0448b.m2605E(obtainStyledAttributes, index, this.f2931b);
                        break;
                    case 6:
                        this.f2932c = obtainStyledAttributes.getInteger(index, this.f2932c);
                        break;
                    case 7:
                        this.f2936g = obtainStyledAttributes.getFloat(index, this.f2936g);
                        break;
                    case 8:
                        this.f2940k = obtainStyledAttributes.getInteger(index, this.f2940k);
                        break;
                    case 9:
                        this.f2939j = obtainStyledAttributes.getFloat(index, this.f2939j);
                        break;
                    case 10:
                        int i7 = obtainStyledAttributes.peekValue(index).type;
                        if (i7 == 1) {
                            int resourceId = obtainStyledAttributes.getResourceId(index, -1);
                            this.f2943n = resourceId;
                            if (resourceId == -1) {
                                break;
                            }
                            this.f2942m = -2;
                            break;
                        } else if (i7 != 3) {
                            this.f2942m = obtainStyledAttributes.getInteger(index, this.f2943n);
                            break;
                        } else {
                            String string = obtainStyledAttributes.getString(index);
                            this.f2941l = string;
                            if (string.indexOf("/") <= 0) {
                                this.f2942m = -1;
                                break;
                            } else {
                                this.f2943n = obtainStyledAttributes.getResourceId(index, -1);
                                this.f2942m = -2;
                            }
                        }
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: androidx.constraintlayout.widget.b$d */
    public static class d {

        /* renamed from: a */
        public boolean f2944a = false;

        /* renamed from: b */
        public int f2945b = 0;

        /* renamed from: c */
        public int f2946c = 0;

        /* renamed from: d */
        public float f2947d = 1.0f;

        /* renamed from: e */
        public float f2948e = Float.NaN;

        /* renamed from: a */
        public void m2667a(d dVar) {
            this.f2944a = dVar.f2944a;
            this.f2945b = dVar.f2945b;
            this.f2947d = dVar.f2947d;
            this.f2948e = dVar.f2948e;
            this.f2946c = dVar.f2946c;
        }

        /* renamed from: b */
        void m2668b(Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0451e.PropertySet);
            this.f2944a = true;
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = obtainStyledAttributes.getIndex(i6);
                if (index == C0451e.PropertySet_android_alpha) {
                    this.f2947d = obtainStyledAttributes.getFloat(index, this.f2947d);
                } else if (index == C0451e.PropertySet_android_visibility) {
                    this.f2945b = obtainStyledAttributes.getInt(index, this.f2945b);
                    this.f2945b = C0448b.f2829h[this.f2945b];
                } else if (index == C0451e.PropertySet_visibilityMode) {
                    this.f2946c = obtainStyledAttributes.getInt(index, this.f2946c);
                } else if (index == C0451e.PropertySet_motionProgress) {
                    this.f2948e = obtainStyledAttributes.getFloat(index, this.f2948e);
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: androidx.constraintlayout.widget.b$e */
    public static class e {

        /* renamed from: o */
        private static SparseIntArray f2949o;

        /* renamed from: a */
        public boolean f2950a = false;

        /* renamed from: b */
        public float f2951b = 0.0f;

        /* renamed from: c */
        public float f2952c = 0.0f;

        /* renamed from: d */
        public float f2953d = 0.0f;

        /* renamed from: e */
        public float f2954e = 1.0f;

        /* renamed from: f */
        public float f2955f = 1.0f;

        /* renamed from: g */
        public float f2956g = Float.NaN;

        /* renamed from: h */
        public float f2957h = Float.NaN;

        /* renamed from: i */
        public int f2958i = -1;

        /* renamed from: j */
        public float f2959j = 0.0f;

        /* renamed from: k */
        public float f2960k = 0.0f;

        /* renamed from: l */
        public float f2961l = 0.0f;

        /* renamed from: m */
        public boolean f2962m = false;

        /* renamed from: n */
        public float f2963n = 0.0f;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f2949o = sparseIntArray;
            sparseIntArray.append(C0451e.Transform_android_rotation, 1);
            f2949o.append(C0451e.Transform_android_rotationX, 2);
            f2949o.append(C0451e.Transform_android_rotationY, 3);
            f2949o.append(C0451e.Transform_android_scaleX, 4);
            f2949o.append(C0451e.Transform_android_scaleY, 5);
            f2949o.append(C0451e.Transform_android_transformPivotX, 6);
            f2949o.append(C0451e.Transform_android_transformPivotY, 7);
            f2949o.append(C0451e.Transform_android_translationX, 8);
            f2949o.append(C0451e.Transform_android_translationY, 9);
            f2949o.append(C0451e.Transform_android_translationZ, 10);
            f2949o.append(C0451e.Transform_android_elevation, 11);
            f2949o.append(C0451e.Transform_transformPivotTarget, 12);
        }

        /* renamed from: a */
        public void m2669a(e eVar) {
            this.f2950a = eVar.f2950a;
            this.f2951b = eVar.f2951b;
            this.f2952c = eVar.f2952c;
            this.f2953d = eVar.f2953d;
            this.f2954e = eVar.f2954e;
            this.f2955f = eVar.f2955f;
            this.f2956g = eVar.f2956g;
            this.f2957h = eVar.f2957h;
            this.f2958i = eVar.f2958i;
            this.f2959j = eVar.f2959j;
            this.f2960k = eVar.f2960k;
            this.f2961l = eVar.f2961l;
            this.f2962m = eVar.f2962m;
            this.f2963n = eVar.f2963n;
        }

        /* renamed from: b */
        void m2670b(Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0451e.Transform);
            this.f2950a = true;
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = obtainStyledAttributes.getIndex(i6);
                switch (f2949o.get(index)) {
                    case 1:
                        this.f2951b = obtainStyledAttributes.getFloat(index, this.f2951b);
                        break;
                    case 2:
                        this.f2952c = obtainStyledAttributes.getFloat(index, this.f2952c);
                        break;
                    case 3:
                        this.f2953d = obtainStyledAttributes.getFloat(index, this.f2953d);
                        break;
                    case 4:
                        this.f2954e = obtainStyledAttributes.getFloat(index, this.f2954e);
                        break;
                    case 5:
                        this.f2955f = obtainStyledAttributes.getFloat(index, this.f2955f);
                        break;
                    case 6:
                        this.f2956g = obtainStyledAttributes.getDimension(index, this.f2956g);
                        break;
                    case 7:
                        this.f2957h = obtainStyledAttributes.getDimension(index, this.f2957h);
                        break;
                    case 8:
                        this.f2959j = obtainStyledAttributes.getDimension(index, this.f2959j);
                        break;
                    case 9:
                        this.f2960k = obtainStyledAttributes.getDimension(index, this.f2960k);
                        break;
                    case 10:
                        this.f2961l = obtainStyledAttributes.getDimension(index, this.f2961l);
                        break;
                    case 11:
                        this.f2962m = true;
                        this.f2963n = obtainStyledAttributes.getDimension(index, this.f2963n);
                        break;
                    case 12:
                        this.f2958i = C0448b.m2605E(obtainStyledAttributes, index, this.f2958i);
                        break;
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    static {
        f2830i.append(C0451e.Constraint_layout_constraintLeft_toLeftOf, 25);
        f2830i.append(C0451e.Constraint_layout_constraintLeft_toRightOf, 26);
        f2830i.append(C0451e.Constraint_layout_constraintRight_toLeftOf, 29);
        f2830i.append(C0451e.Constraint_layout_constraintRight_toRightOf, 30);
        f2830i.append(C0451e.Constraint_layout_constraintTop_toTopOf, 36);
        f2830i.append(C0451e.Constraint_layout_constraintTop_toBottomOf, 35);
        f2830i.append(C0451e.Constraint_layout_constraintBottom_toTopOf, 4);
        f2830i.append(C0451e.Constraint_layout_constraintBottom_toBottomOf, 3);
        f2830i.append(C0451e.Constraint_layout_constraintBaseline_toBaselineOf, 1);
        f2830i.append(C0451e.Constraint_layout_constraintBaseline_toTopOf, 91);
        f2830i.append(C0451e.Constraint_layout_constraintBaseline_toBottomOf, 92);
        f2830i.append(C0451e.Constraint_layout_editor_absoluteX, 6);
        f2830i.append(C0451e.Constraint_layout_editor_absoluteY, 7);
        f2830i.append(C0451e.Constraint_layout_constraintGuide_begin, 17);
        f2830i.append(C0451e.Constraint_layout_constraintGuide_end, 18);
        f2830i.append(C0451e.Constraint_layout_constraintGuide_percent, 19);
        f2830i.append(C0451e.Constraint_guidelineUseRtl, 99);
        f2830i.append(C0451e.Constraint_android_orientation, 27);
        f2830i.append(C0451e.Constraint_layout_constraintStart_toEndOf, 32);
        f2830i.append(C0451e.Constraint_layout_constraintStart_toStartOf, 33);
        f2830i.append(C0451e.Constraint_layout_constraintEnd_toStartOf, 10);
        f2830i.append(C0451e.Constraint_layout_constraintEnd_toEndOf, 9);
        f2830i.append(C0451e.Constraint_layout_goneMarginLeft, 13);
        f2830i.append(C0451e.Constraint_layout_goneMarginTop, 16);
        f2830i.append(C0451e.Constraint_layout_goneMarginRight, 14);
        f2830i.append(C0451e.Constraint_layout_goneMarginBottom, 11);
        f2830i.append(C0451e.Constraint_layout_goneMarginStart, 15);
        f2830i.append(C0451e.Constraint_layout_goneMarginEnd, 12);
        f2830i.append(C0451e.Constraint_layout_constraintVertical_weight, 40);
        f2830i.append(C0451e.Constraint_layout_constraintHorizontal_weight, 39);
        f2830i.append(C0451e.Constraint_layout_constraintHorizontal_chainStyle, 41);
        f2830i.append(C0451e.Constraint_layout_constraintVertical_chainStyle, 42);
        f2830i.append(C0451e.Constraint_layout_constraintHorizontal_bias, 20);
        f2830i.append(C0451e.Constraint_layout_constraintVertical_bias, 37);
        f2830i.append(C0451e.Constraint_layout_constraintDimensionRatio, 5);
        f2830i.append(C0451e.Constraint_layout_constraintLeft_creator, 87);
        f2830i.append(C0451e.Constraint_layout_constraintTop_creator, 87);
        f2830i.append(C0451e.Constraint_layout_constraintRight_creator, 87);
        f2830i.append(C0451e.Constraint_layout_constraintBottom_creator, 87);
        f2830i.append(C0451e.Constraint_layout_constraintBaseline_creator, 87);
        f2830i.append(C0451e.Constraint_android_layout_marginLeft, 24);
        f2830i.append(C0451e.Constraint_android_layout_marginRight, 28);
        f2830i.append(C0451e.Constraint_android_layout_marginStart, 31);
        f2830i.append(C0451e.Constraint_android_layout_marginEnd, 8);
        f2830i.append(C0451e.Constraint_android_layout_marginTop, 34);
        f2830i.append(C0451e.Constraint_android_layout_marginBottom, 2);
        f2830i.append(C0451e.Constraint_android_layout_width, 23);
        f2830i.append(C0451e.Constraint_android_layout_height, 21);
        f2830i.append(C0451e.Constraint_layout_constraintWidth, 95);
        f2830i.append(C0451e.Constraint_layout_constraintHeight, 96);
        f2830i.append(C0451e.Constraint_android_visibility, 22);
        f2830i.append(C0451e.Constraint_android_alpha, 43);
        f2830i.append(C0451e.Constraint_android_elevation, 44);
        f2830i.append(C0451e.Constraint_android_rotationX, 45);
        f2830i.append(C0451e.Constraint_android_rotationY, 46);
        f2830i.append(C0451e.Constraint_android_rotation, 60);
        f2830i.append(C0451e.Constraint_android_scaleX, 47);
        f2830i.append(C0451e.Constraint_android_scaleY, 48);
        f2830i.append(C0451e.Constraint_android_transformPivotX, 49);
        f2830i.append(C0451e.Constraint_android_transformPivotY, 50);
        f2830i.append(C0451e.Constraint_android_translationX, 51);
        f2830i.append(C0451e.Constraint_android_translationY, 52);
        f2830i.append(C0451e.Constraint_android_translationZ, 53);
        f2830i.append(C0451e.Constraint_layout_constraintWidth_default, 54);
        f2830i.append(C0451e.Constraint_layout_constraintHeight_default, 55);
        f2830i.append(C0451e.Constraint_layout_constraintWidth_max, 56);
        f2830i.append(C0451e.Constraint_layout_constraintHeight_max, 57);
        f2830i.append(C0451e.Constraint_layout_constraintWidth_min, 58);
        f2830i.append(C0451e.Constraint_layout_constraintHeight_min, 59);
        f2830i.append(C0451e.Constraint_layout_constraintCircle, 61);
        f2830i.append(C0451e.Constraint_layout_constraintCircleRadius, 62);
        f2830i.append(C0451e.Constraint_layout_constraintCircleAngle, 63);
        f2830i.append(C0451e.Constraint_animateRelativeTo, 64);
        f2830i.append(C0451e.Constraint_transitionEasing, 65);
        f2830i.append(C0451e.Constraint_drawPath, 66);
        f2830i.append(C0451e.Constraint_transitionPathRotate, 67);
        f2830i.append(C0451e.Constraint_motionStagger, 79);
        f2830i.append(C0451e.Constraint_android_id, 38);
        f2830i.append(C0451e.Constraint_motionProgress, 68);
        f2830i.append(C0451e.Constraint_layout_constraintWidth_percent, 69);
        f2830i.append(C0451e.Constraint_layout_constraintHeight_percent, 70);
        f2830i.append(C0451e.Constraint_layout_wrapBehaviorInParent, 97);
        f2830i.append(C0451e.Constraint_chainUseRtl, 71);
        f2830i.append(C0451e.Constraint_barrierDirection, 72);
        f2830i.append(C0451e.Constraint_barrierMargin, 73);
        f2830i.append(C0451e.Constraint_constraint_referenced_ids, 74);
        f2830i.append(C0451e.Constraint_barrierAllowsGoneWidgets, 75);
        f2830i.append(C0451e.Constraint_pathMotionArc, 76);
        f2830i.append(C0451e.Constraint_layout_constraintTag, 77);
        f2830i.append(C0451e.Constraint_visibilityMode, 78);
        f2830i.append(C0451e.Constraint_layout_constrainedWidth, 80);
        f2830i.append(C0451e.Constraint_layout_constrainedHeight, 81);
        f2830i.append(C0451e.Constraint_polarRelativeTo, 82);
        f2830i.append(C0451e.Constraint_transformPivotTarget, 83);
        f2830i.append(C0451e.Constraint_quantizeMotionSteps, 84);
        f2830i.append(C0451e.Constraint_quantizeMotionPhase, 85);
        f2830i.append(C0451e.Constraint_quantizeMotionInterpolator, 86);
        SparseIntArray sparseIntArray = f2831j;
        int i6 = C0451e.ConstraintOverride_layout_editor_absoluteY;
        sparseIntArray.append(i6, 6);
        f2831j.append(i6, 7);
        f2831j.append(C0451e.ConstraintOverride_android_orientation, 27);
        f2831j.append(C0451e.ConstraintOverride_layout_goneMarginLeft, 13);
        f2831j.append(C0451e.ConstraintOverride_layout_goneMarginTop, 16);
        f2831j.append(C0451e.ConstraintOverride_layout_goneMarginRight, 14);
        f2831j.append(C0451e.ConstraintOverride_layout_goneMarginBottom, 11);
        f2831j.append(C0451e.ConstraintOverride_layout_goneMarginStart, 15);
        f2831j.append(C0451e.ConstraintOverride_layout_goneMarginEnd, 12);
        f2831j.append(C0451e.ConstraintOverride_layout_constraintVertical_weight, 40);
        f2831j.append(C0451e.ConstraintOverride_layout_constraintHorizontal_weight, 39);
        f2831j.append(C0451e.ConstraintOverride_layout_constraintHorizontal_chainStyle, 41);
        f2831j.append(C0451e.ConstraintOverride_layout_constraintVertical_chainStyle, 42);
        f2831j.append(C0451e.ConstraintOverride_layout_constraintHorizontal_bias, 20);
        f2831j.append(C0451e.ConstraintOverride_layout_constraintVertical_bias, 37);
        f2831j.append(C0451e.ConstraintOverride_layout_constraintDimensionRatio, 5);
        f2831j.append(C0451e.ConstraintOverride_layout_constraintLeft_creator, 87);
        f2831j.append(C0451e.ConstraintOverride_layout_constraintTop_creator, 87);
        f2831j.append(C0451e.ConstraintOverride_layout_constraintRight_creator, 87);
        f2831j.append(C0451e.ConstraintOverride_layout_constraintBottom_creator, 87);
        f2831j.append(C0451e.ConstraintOverride_layout_constraintBaseline_creator, 87);
        f2831j.append(C0451e.ConstraintOverride_android_layout_marginLeft, 24);
        f2831j.append(C0451e.ConstraintOverride_android_layout_marginRight, 28);
        f2831j.append(C0451e.ConstraintOverride_android_layout_marginStart, 31);
        f2831j.append(C0451e.ConstraintOverride_android_layout_marginEnd, 8);
        f2831j.append(C0451e.ConstraintOverride_android_layout_marginTop, 34);
        f2831j.append(C0451e.ConstraintOverride_android_layout_marginBottom, 2);
        f2831j.append(C0451e.ConstraintOverride_android_layout_width, 23);
        f2831j.append(C0451e.ConstraintOverride_android_layout_height, 21);
        f2831j.append(C0451e.ConstraintOverride_layout_constraintWidth, 95);
        f2831j.append(C0451e.ConstraintOverride_layout_constraintHeight, 96);
        f2831j.append(C0451e.ConstraintOverride_android_visibility, 22);
        f2831j.append(C0451e.ConstraintOverride_android_alpha, 43);
        f2831j.append(C0451e.ConstraintOverride_android_elevation, 44);
        f2831j.append(C0451e.ConstraintOverride_android_rotationX, 45);
        f2831j.append(C0451e.ConstraintOverride_android_rotationY, 46);
        f2831j.append(C0451e.ConstraintOverride_android_rotation, 60);
        f2831j.append(C0451e.ConstraintOverride_android_scaleX, 47);
        f2831j.append(C0451e.ConstraintOverride_android_scaleY, 48);
        f2831j.append(C0451e.ConstraintOverride_android_transformPivotX, 49);
        f2831j.append(C0451e.ConstraintOverride_android_transformPivotY, 50);
        f2831j.append(C0451e.ConstraintOverride_android_translationX, 51);
        f2831j.append(C0451e.ConstraintOverride_android_translationY, 52);
        f2831j.append(C0451e.ConstraintOverride_android_translationZ, 53);
        f2831j.append(C0451e.ConstraintOverride_layout_constraintWidth_default, 54);
        f2831j.append(C0451e.ConstraintOverride_layout_constraintHeight_default, 55);
        f2831j.append(C0451e.ConstraintOverride_layout_constraintWidth_max, 56);
        f2831j.append(C0451e.ConstraintOverride_layout_constraintHeight_max, 57);
        f2831j.append(C0451e.ConstraintOverride_layout_constraintWidth_min, 58);
        f2831j.append(C0451e.ConstraintOverride_layout_constraintHeight_min, 59);
        f2831j.append(C0451e.ConstraintOverride_layout_constraintCircleRadius, 62);
        f2831j.append(C0451e.ConstraintOverride_layout_constraintCircleAngle, 63);
        f2831j.append(C0451e.ConstraintOverride_animateRelativeTo, 64);
        f2831j.append(C0451e.ConstraintOverride_transitionEasing, 65);
        f2831j.append(C0451e.ConstraintOverride_drawPath, 66);
        f2831j.append(C0451e.ConstraintOverride_transitionPathRotate, 67);
        f2831j.append(C0451e.ConstraintOverride_motionStagger, 79);
        f2831j.append(C0451e.ConstraintOverride_android_id, 38);
        f2831j.append(C0451e.ConstraintOverride_motionTarget, 98);
        f2831j.append(C0451e.ConstraintOverride_motionProgress, 68);
        f2831j.append(C0451e.ConstraintOverride_layout_constraintWidth_percent, 69);
        f2831j.append(C0451e.ConstraintOverride_layout_constraintHeight_percent, 70);
        f2831j.append(C0451e.ConstraintOverride_chainUseRtl, 71);
        f2831j.append(C0451e.ConstraintOverride_barrierDirection, 72);
        f2831j.append(C0451e.ConstraintOverride_barrierMargin, 73);
        f2831j.append(C0451e.ConstraintOverride_constraint_referenced_ids, 74);
        f2831j.append(C0451e.ConstraintOverride_barrierAllowsGoneWidgets, 75);
        f2831j.append(C0451e.ConstraintOverride_pathMotionArc, 76);
        f2831j.append(C0451e.ConstraintOverride_layout_constraintTag, 77);
        f2831j.append(C0451e.ConstraintOverride_visibilityMode, 78);
        f2831j.append(C0451e.ConstraintOverride_layout_constrainedWidth, 80);
        f2831j.append(C0451e.ConstraintOverride_layout_constrainedHeight, 81);
        f2831j.append(C0451e.ConstraintOverride_polarRelativeTo, 82);
        f2831j.append(C0451e.ConstraintOverride_transformPivotTarget, 83);
        f2831j.append(C0451e.ConstraintOverride_quantizeMotionSteps, 84);
        f2831j.append(C0451e.ConstraintOverride_quantizeMotionPhase, 85);
        f2831j.append(C0451e.ConstraintOverride_quantizeMotionInterpolator, 86);
        f2831j.append(C0451e.ConstraintOverride_layout_wrapBehaviorInParent, 97);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: E */
    public static int m2605E(TypedArray typedArray, int i6, int i7) {
        int resourceId = typedArray.getResourceId(i6, i7);
        return resourceId == -1 ? typedArray.getInt(i6, -1) : resourceId;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x001e, code lost:
    
        if (r4 == (-1)) goto L18;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x003d  */
    /* renamed from: F */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static void m2606F(java.lang.Object r3, android.content.res.TypedArray r4, int r5, int r6) {
        /*
            if (r3 != 0) goto L3
            return
        L3:
            android.util.TypedValue r0 = r4.peekValue(r5)
            int r0 = r0.type
            r1 = 3
            if (r0 == r1) goto L6a
            r1 = 5
            r2 = 0
            if (r0 == r1) goto L25
            int r4 = r4.getInt(r5, r2)
            r5 = -4
            r0 = -2
            if (r4 == r5) goto L21
            r5 = -3
            if (r4 == r5) goto L2a
            if (r4 == r0) goto L29
            r5 = -1
            if (r4 == r5) goto L29
            goto L2a
        L21:
            r2 = 1
            r4 = 1
            r2 = -2
            goto L2b
        L25:
            int r4 = r4.getDimensionPixelSize(r5, r2)
        L29:
            r2 = r4
        L2a:
            r4 = 0
        L2b:
            boolean r5 = r3 instanceof androidx.constraintlayout.widget.ConstraintLayout.LayoutParams
            if (r5 == 0) goto L3d
            androidx.constraintlayout.widget.ConstraintLayout$LayoutParams r3 = (androidx.constraintlayout.widget.ConstraintLayout.LayoutParams) r3
            if (r6 != 0) goto L38
            r3.width = r2
            r3.f2731a0 = r4
            goto L69
        L38:
            r3.height = r2
            r3.f2733b0 = r4
            goto L69
        L3d:
            boolean r5 = r3 instanceof androidx.constraintlayout.widget.C0448b.b
            if (r5 == 0) goto L4f
            androidx.constraintlayout.widget.b$b r3 = (androidx.constraintlayout.widget.C0448b.b) r3
            if (r6 != 0) goto L4a
            r3.f2892d = r2
            r3.f2913n0 = r4
            goto L69
        L4a:
            r3.f2894e = r2
            r3.f2915o0 = r4
            goto L69
        L4f:
            boolean r5 = r3 instanceof androidx.constraintlayout.widget.C0448b.a.C3512a
            if (r5 == 0) goto L69
            androidx.constraintlayout.widget.b$a$a r3 = (androidx.constraintlayout.widget.C0448b.a.C3512a) r3
            if (r6 != 0) goto L5f
            r5 = 23
            r3.m2659b(r5, r2)
            r5 = 80
            goto L66
        L5f:
            r5 = 21
            r3.m2659b(r5, r2)
            r5 = 81
        L66:
            r3.m2661d(r5, r4)
        L69:
            return
        L6a:
            java.lang.String r4 = r4.getString(r5)
            m2607G(r3, r4, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.C0448b.m2606F(java.lang.Object, android.content.res.TypedArray, int, int):void");
    }

    /* renamed from: G */
    static void m2607G(Object obj, String str, int i6) {
        int i7;
        int i8;
        if (str == null) {
            return;
        }
        int indexOf = str.indexOf(61);
        int length = str.length();
        if (indexOf <= 0 || indexOf >= length - 1) {
            return;
        }
        String substring = str.substring(0, indexOf);
        String substring2 = str.substring(indexOf + 1);
        if (substring2.length() > 0) {
            String trim = substring.trim();
            String trim2 = substring2.trim();
            if ("ratio".equalsIgnoreCase(trim)) {
                if (obj instanceof ConstraintLayout.LayoutParams) {
                    ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) obj;
                    if (i6 == 0) {
                        ((ViewGroup.MarginLayoutParams) layoutParams).width = 0;
                    } else {
                        ((ViewGroup.MarginLayoutParams) layoutParams).height = 0;
                    }
                    m2608H(layoutParams, trim2);
                    return;
                }
                if (obj instanceof b) {
                    ((b) obj).f2860A = trim2;
                    return;
                } else {
                    if (obj instanceof a.C3512a) {
                        ((a.C3512a) obj).m2660c(5, trim2);
                        return;
                    }
                    return;
                }
            }
            try {
                if ("weight".equalsIgnoreCase(trim)) {
                    float parseFloat = Float.parseFloat(trim2);
                    if (obj instanceof ConstraintLayout.LayoutParams) {
                        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) obj;
                        if (i6 == 0) {
                            ((ViewGroup.MarginLayoutParams) layoutParams2).width = 0;
                            layoutParams2.f2715L = parseFloat;
                            return;
                        } else {
                            ((ViewGroup.MarginLayoutParams) layoutParams2).height = 0;
                            layoutParams2.f2716M = parseFloat;
                            return;
                        }
                    }
                    if (obj instanceof b) {
                        b bVar = (b) obj;
                        if (i6 == 0) {
                            bVar.f2892d = 0;
                            bVar.f2882W = parseFloat;
                            return;
                        } else {
                            bVar.f2894e = 0;
                            bVar.f2881V = parseFloat;
                            return;
                        }
                    }
                    if (obj instanceof a.C3512a) {
                        a.C3512a c3512a = (a.C3512a) obj;
                        if (i6 == 0) {
                            c3512a.m2659b(23, 0);
                            i8 = 39;
                        } else {
                            c3512a.m2659b(21, 0);
                            i8 = 40;
                        }
                        c3512a.m2658a(i8, parseFloat);
                        return;
                    }
                    return;
                }
                if ("parent".equalsIgnoreCase(trim)) {
                    float max = Math.max(0.0f, Math.min(1.0f, Float.parseFloat(trim2)));
                    if (obj instanceof ConstraintLayout.LayoutParams) {
                        ConstraintLayout.LayoutParams layoutParams3 = (ConstraintLayout.LayoutParams) obj;
                        if (i6 == 0) {
                            ((ViewGroup.MarginLayoutParams) layoutParams3).width = 0;
                            layoutParams3.f2725V = max;
                            layoutParams3.f2719P = 2;
                            return;
                        } else {
                            ((ViewGroup.MarginLayoutParams) layoutParams3).height = 0;
                            layoutParams3.f2726W = max;
                            layoutParams3.f2720Q = 2;
                            return;
                        }
                    }
                    if (obj instanceof b) {
                        b bVar2 = (b) obj;
                        if (i6 == 0) {
                            bVar2.f2892d = 0;
                            bVar2.f2897f0 = max;
                            bVar2.f2885Z = 2;
                            return;
                        } else {
                            bVar2.f2894e = 0;
                            bVar2.f2899g0 = max;
                            bVar2.f2887a0 = 2;
                            return;
                        }
                    }
                    if (obj instanceof a.C3512a) {
                        a.C3512a c3512a2 = (a.C3512a) obj;
                        if (i6 == 0) {
                            c3512a2.m2659b(23, 0);
                            i7 = 54;
                        } else {
                            c3512a2.m2659b(21, 0);
                            i7 = 55;
                        }
                        c3512a2.m2659b(i7, 2);
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
    }

    /* renamed from: H */
    static void m2608H(ConstraintLayout.LayoutParams layoutParams, String str) {
        float f6 = Float.NaN;
        int i6 = -1;
        if (str != null) {
            int length = str.length();
            int indexOf = str.indexOf(44);
            int i7 = 0;
            if (indexOf > 0 && indexOf < length - 1) {
                String substring = str.substring(0, indexOf);
                if (substring.equalsIgnoreCase("W")) {
                    i6 = 0;
                } else if (substring.equalsIgnoreCase("H")) {
                    i6 = 1;
                }
                i7 = indexOf + 1;
            }
            int indexOf2 = str.indexOf(58);
            try {
                if (indexOf2 < 0 || indexOf2 >= length - 1) {
                    String substring2 = str.substring(i7);
                    if (substring2.length() > 0) {
                        f6 = Float.parseFloat(substring2);
                    }
                } else {
                    String substring3 = str.substring(i7, indexOf2);
                    String substring4 = str.substring(indexOf2 + 1);
                    if (substring3.length() > 0 && substring4.length() > 0) {
                        float parseFloat = Float.parseFloat(substring3);
                        float parseFloat2 = Float.parseFloat(substring4);
                        if (parseFloat > 0.0f && parseFloat2 > 0.0f) {
                            f6 = i6 == 1 ? Math.abs(parseFloat2 / parseFloat) : Math.abs(parseFloat / parseFloat2);
                        }
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
        layoutParams.f2712I = str;
        layoutParams.f2713J = f6;
        layoutParams.f2714K = i6;
    }

    /* renamed from: I */
    private void m2609I(Context context, a aVar, TypedArray typedArray, boolean z5) {
        c cVar;
        String str;
        c cVar2;
        StringBuilder sb;
        String str2;
        if (z5) {
            m2610J(context, aVar, typedArray);
            return;
        }
        int indexCount = typedArray.getIndexCount();
        for (int i6 = 0; i6 < indexCount; i6++) {
            int index = typedArray.getIndex(i6);
            if (index != C0451e.Constraint_android_id && C0451e.Constraint_android_layout_marginStart != index && C0451e.Constraint_android_layout_marginEnd != index) {
                aVar.f2842d.f2930a = true;
                aVar.f2843e.f2888b = true;
                aVar.f2841c.f2944a = true;
                aVar.f2844f.f2950a = true;
            }
            switch (f2830i.get(index)) {
                case 1:
                    b bVar = aVar.f2843e;
                    bVar.f2920r = m2605E(typedArray, index, bVar.f2920r);
                    continue;
                case 2:
                    b bVar2 = aVar.f2843e;
                    bVar2.f2870K = typedArray.getDimensionPixelSize(index, bVar2.f2870K);
                    continue;
                case 3:
                    b bVar3 = aVar.f2843e;
                    bVar3.f2918q = m2605E(typedArray, index, bVar3.f2918q);
                    continue;
                case 4:
                    b bVar4 = aVar.f2843e;
                    bVar4.f2916p = m2605E(typedArray, index, bVar4.f2916p);
                    continue;
                case 5:
                    aVar.f2843e.f2860A = typedArray.getString(index);
                    continue;
                case 6:
                    b bVar5 = aVar.f2843e;
                    bVar5.f2864E = typedArray.getDimensionPixelOffset(index, bVar5.f2864E);
                    continue;
                case 7:
                    b bVar6 = aVar.f2843e;
                    bVar6.f2865F = typedArray.getDimensionPixelOffset(index, bVar6.f2865F);
                    continue;
                case 8:
                    b bVar7 = aVar.f2843e;
                    bVar7.f2871L = typedArray.getDimensionPixelSize(index, bVar7.f2871L);
                    continue;
                case 9:
                    b bVar8 = aVar.f2843e;
                    bVar8.f2926x = m2605E(typedArray, index, bVar8.f2926x);
                    continue;
                case 10:
                    b bVar9 = aVar.f2843e;
                    bVar9.f2925w = m2605E(typedArray, index, bVar9.f2925w);
                    continue;
                case 11:
                    b bVar10 = aVar.f2843e;
                    bVar10.f2877R = typedArray.getDimensionPixelSize(index, bVar10.f2877R);
                    continue;
                case 12:
                    b bVar11 = aVar.f2843e;
                    bVar11.f2878S = typedArray.getDimensionPixelSize(index, bVar11.f2878S);
                    continue;
                case 13:
                    b bVar12 = aVar.f2843e;
                    bVar12.f2874O = typedArray.getDimensionPixelSize(index, bVar12.f2874O);
                    continue;
                case 14:
                    b bVar13 = aVar.f2843e;
                    bVar13.f2876Q = typedArray.getDimensionPixelSize(index, bVar13.f2876Q);
                    continue;
                case 15:
                    b bVar14 = aVar.f2843e;
                    bVar14.f2879T = typedArray.getDimensionPixelSize(index, bVar14.f2879T);
                    continue;
                case 16:
                    b bVar15 = aVar.f2843e;
                    bVar15.f2875P = typedArray.getDimensionPixelSize(index, bVar15.f2875P);
                    continue;
                case 17:
                    b bVar16 = aVar.f2843e;
                    bVar16.f2896f = typedArray.getDimensionPixelOffset(index, bVar16.f2896f);
                    continue;
                case 18:
                    b bVar17 = aVar.f2843e;
                    bVar17.f2898g = typedArray.getDimensionPixelOffset(index, bVar17.f2898g);
                    continue;
                case 19:
                    b bVar18 = aVar.f2843e;
                    bVar18.f2900h = typedArray.getFloat(index, bVar18.f2900h);
                    continue;
                case 20:
                    b bVar19 = aVar.f2843e;
                    bVar19.f2927y = typedArray.getFloat(index, bVar19.f2927y);
                    continue;
                case 21:
                    b bVar20 = aVar.f2843e;
                    bVar20.f2894e = typedArray.getLayoutDimension(index, bVar20.f2894e);
                    continue;
                case 22:
                    d dVar = aVar.f2841c;
                    dVar.f2945b = typedArray.getInt(index, dVar.f2945b);
                    d dVar2 = aVar.f2841c;
                    dVar2.f2945b = f2829h[dVar2.f2945b];
                    continue;
                case 23:
                    b bVar21 = aVar.f2843e;
                    bVar21.f2892d = typedArray.getLayoutDimension(index, bVar21.f2892d);
                    continue;
                case 24:
                    b bVar22 = aVar.f2843e;
                    bVar22.f2867H = typedArray.getDimensionPixelSize(index, bVar22.f2867H);
                    continue;
                case 25:
                    b bVar23 = aVar.f2843e;
                    bVar23.f2904j = m2605E(typedArray, index, bVar23.f2904j);
                    continue;
                case 26:
                    b bVar24 = aVar.f2843e;
                    bVar24.f2906k = m2605E(typedArray, index, bVar24.f2906k);
                    continue;
                case 27:
                    b bVar25 = aVar.f2843e;
                    bVar25.f2866G = typedArray.getInt(index, bVar25.f2866G);
                    continue;
                case 28:
                    b bVar26 = aVar.f2843e;
                    bVar26.f2868I = typedArray.getDimensionPixelSize(index, bVar26.f2868I);
                    continue;
                case 29:
                    b bVar27 = aVar.f2843e;
                    bVar27.f2908l = m2605E(typedArray, index, bVar27.f2908l);
                    continue;
                case 30:
                    b bVar28 = aVar.f2843e;
                    bVar28.f2910m = m2605E(typedArray, index, bVar28.f2910m);
                    continue;
                case 31:
                    b bVar29 = aVar.f2843e;
                    bVar29.f2872M = typedArray.getDimensionPixelSize(index, bVar29.f2872M);
                    continue;
                case 32:
                    b bVar30 = aVar.f2843e;
                    bVar30.f2923u = m2605E(typedArray, index, bVar30.f2923u);
                    continue;
                case 33:
                    b bVar31 = aVar.f2843e;
                    bVar31.f2924v = m2605E(typedArray, index, bVar31.f2924v);
                    continue;
                case 34:
                    b bVar32 = aVar.f2843e;
                    bVar32.f2869J = typedArray.getDimensionPixelSize(index, bVar32.f2869J);
                    continue;
                case 35:
                    b bVar33 = aVar.f2843e;
                    bVar33.f2914o = m2605E(typedArray, index, bVar33.f2914o);
                    continue;
                case 36:
                    b bVar34 = aVar.f2843e;
                    bVar34.f2912n = m2605E(typedArray, index, bVar34.f2912n);
                    continue;
                case 37:
                    b bVar35 = aVar.f2843e;
                    bVar35.f2928z = typedArray.getFloat(index, bVar35.f2928z);
                    continue;
                case 38:
                    aVar.f2839a = typedArray.getResourceId(index, aVar.f2839a);
                    continue;
                case 39:
                    b bVar36 = aVar.f2843e;
                    bVar36.f2882W = typedArray.getFloat(index, bVar36.f2882W);
                    continue;
                case 40:
                    b bVar37 = aVar.f2843e;
                    bVar37.f2881V = typedArray.getFloat(index, bVar37.f2881V);
                    continue;
                case 41:
                    b bVar38 = aVar.f2843e;
                    bVar38.f2883X = typedArray.getInt(index, bVar38.f2883X);
                    continue;
                case 42:
                    b bVar39 = aVar.f2843e;
                    bVar39.f2884Y = typedArray.getInt(index, bVar39.f2884Y);
                    continue;
                case 43:
                    d dVar3 = aVar.f2841c;
                    dVar3.f2947d = typedArray.getFloat(index, dVar3.f2947d);
                    continue;
                case 44:
                    e eVar = aVar.f2844f;
                    eVar.f2962m = true;
                    eVar.f2963n = typedArray.getDimension(index, eVar.f2963n);
                    continue;
                case 45:
                    e eVar2 = aVar.f2844f;
                    eVar2.f2952c = typedArray.getFloat(index, eVar2.f2952c);
                    continue;
                case 46:
                    e eVar3 = aVar.f2844f;
                    eVar3.f2953d = typedArray.getFloat(index, eVar3.f2953d);
                    continue;
                case 47:
                    e eVar4 = aVar.f2844f;
                    eVar4.f2954e = typedArray.getFloat(index, eVar4.f2954e);
                    continue;
                case 48:
                    e eVar5 = aVar.f2844f;
                    eVar5.f2955f = typedArray.getFloat(index, eVar5.f2955f);
                    continue;
                case 49:
                    e eVar6 = aVar.f2844f;
                    eVar6.f2956g = typedArray.getDimension(index, eVar6.f2956g);
                    continue;
                case 50:
                    e eVar7 = aVar.f2844f;
                    eVar7.f2957h = typedArray.getDimension(index, eVar7.f2957h);
                    continue;
                case 51:
                    e eVar8 = aVar.f2844f;
                    eVar8.f2959j = typedArray.getDimension(index, eVar8.f2959j);
                    continue;
                case 52:
                    e eVar9 = aVar.f2844f;
                    eVar9.f2960k = typedArray.getDimension(index, eVar9.f2960k);
                    continue;
                case 53:
                    e eVar10 = aVar.f2844f;
                    eVar10.f2961l = typedArray.getDimension(index, eVar10.f2961l);
                    continue;
                case 54:
                    b bVar40 = aVar.f2843e;
                    bVar40.f2885Z = typedArray.getInt(index, bVar40.f2885Z);
                    continue;
                case 55:
                    b bVar41 = aVar.f2843e;
                    bVar41.f2887a0 = typedArray.getInt(index, bVar41.f2887a0);
                    continue;
                case 56:
                    b bVar42 = aVar.f2843e;
                    bVar42.f2889b0 = typedArray.getDimensionPixelSize(index, bVar42.f2889b0);
                    continue;
                case 57:
                    b bVar43 = aVar.f2843e;
                    bVar43.f2891c0 = typedArray.getDimensionPixelSize(index, bVar43.f2891c0);
                    continue;
                case 58:
                    b bVar44 = aVar.f2843e;
                    bVar44.f2893d0 = typedArray.getDimensionPixelSize(index, bVar44.f2893d0);
                    continue;
                case 59:
                    b bVar45 = aVar.f2843e;
                    bVar45.f2895e0 = typedArray.getDimensionPixelSize(index, bVar45.f2895e0);
                    continue;
                case 60:
                    e eVar11 = aVar.f2844f;
                    eVar11.f2951b = typedArray.getFloat(index, eVar11.f2951b);
                    continue;
                case 61:
                    b bVar46 = aVar.f2843e;
                    bVar46.f2861B = m2605E(typedArray, index, bVar46.f2861B);
                    continue;
                case 62:
                    b bVar47 = aVar.f2843e;
                    bVar47.f2862C = typedArray.getDimensionPixelSize(index, bVar47.f2862C);
                    continue;
                case 63:
                    b bVar48 = aVar.f2843e;
                    bVar48.f2863D = typedArray.getFloat(index, bVar48.f2863D);
                    continue;
                case 64:
                    c cVar3 = aVar.f2842d;
                    cVar3.f2931b = m2605E(typedArray, index, cVar3.f2931b);
                    continue;
                case 65:
                    if (typedArray.peekValue(index).type == 3) {
                        cVar = aVar.f2842d;
                        str = typedArray.getString(index);
                    } else {
                        cVar = aVar.f2842d;
                        str = C2945c.f12931c[typedArray.getInteger(index, 0)];
                    }
                    cVar.f2933d = str;
                    continue;
                case 66:
                    aVar.f2842d.f2935f = typedArray.getInt(index, 0);
                    continue;
                case 67:
                    c cVar4 = aVar.f2842d;
                    cVar4.f2938i = typedArray.getFloat(index, cVar4.f2938i);
                    continue;
                case 68:
                    d dVar4 = aVar.f2841c;
                    dVar4.f2948e = typedArray.getFloat(index, dVar4.f2948e);
                    continue;
                case 69:
                    aVar.f2843e.f2897f0 = typedArray.getFloat(index, 1.0f);
                    continue;
                case 70:
                    aVar.f2843e.f2899g0 = typedArray.getFloat(index, 1.0f);
                    continue;
                case 71:
                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                    continue;
                case 72:
                    b bVar49 = aVar.f2843e;
                    bVar49.f2901h0 = typedArray.getInt(index, bVar49.f2901h0);
                    continue;
                case 73:
                    b bVar50 = aVar.f2843e;
                    bVar50.f2903i0 = typedArray.getDimensionPixelSize(index, bVar50.f2903i0);
                    continue;
                case 74:
                    aVar.f2843e.f2909l0 = typedArray.getString(index);
                    continue;
                case 75:
                    b bVar51 = aVar.f2843e;
                    bVar51.f2917p0 = typedArray.getBoolean(index, bVar51.f2917p0);
                    continue;
                case 76:
                    c cVar5 = aVar.f2842d;
                    cVar5.f2934e = typedArray.getInt(index, cVar5.f2934e);
                    continue;
                case 77:
                    aVar.f2843e.f2911m0 = typedArray.getString(index);
                    continue;
                case 78:
                    d dVar5 = aVar.f2841c;
                    dVar5.f2946c = typedArray.getInt(index, dVar5.f2946c);
                    continue;
                case 79:
                    c cVar6 = aVar.f2842d;
                    cVar6.f2936g = typedArray.getFloat(index, cVar6.f2936g);
                    continue;
                case 80:
                    b bVar52 = aVar.f2843e;
                    bVar52.f2913n0 = typedArray.getBoolean(index, bVar52.f2913n0);
                    continue;
                case 81:
                    b bVar53 = aVar.f2843e;
                    bVar53.f2915o0 = typedArray.getBoolean(index, bVar53.f2915o0);
                    continue;
                case 82:
                    c cVar7 = aVar.f2842d;
                    cVar7.f2932c = typedArray.getInteger(index, cVar7.f2932c);
                    continue;
                case 83:
                    e eVar12 = aVar.f2844f;
                    eVar12.f2958i = m2605E(typedArray, index, eVar12.f2958i);
                    continue;
                case 84:
                    c cVar8 = aVar.f2842d;
                    cVar8.f2940k = typedArray.getInteger(index, cVar8.f2940k);
                    continue;
                case 85:
                    c cVar9 = aVar.f2842d;
                    cVar9.f2939j = typedArray.getFloat(index, cVar9.f2939j);
                    continue;
                case 86:
                    int i7 = typedArray.peekValue(index).type;
                    if (i7 == 1) {
                        aVar.f2842d.f2943n = typedArray.getResourceId(index, -1);
                        cVar2 = aVar.f2842d;
                        if (cVar2.f2943n == -1) {
                            continue;
                        }
                        cVar2.f2942m = -2;
                        break;
                    } else if (i7 != 3) {
                        c cVar10 = aVar.f2842d;
                        cVar10.f2942m = typedArray.getInteger(index, cVar10.f2943n);
                        break;
                    } else {
                        aVar.f2842d.f2941l = typedArray.getString(index);
                        if (aVar.f2842d.f2941l.indexOf("/") <= 0) {
                            aVar.f2842d.f2942m = -1;
                            break;
                        } else {
                            aVar.f2842d.f2943n = typedArray.getResourceId(index, -1);
                            cVar2 = aVar.f2842d;
                            cVar2.f2942m = -2;
                        }
                    }
                case 87:
                    sb = new StringBuilder();
                    str2 = "unused attribute 0x";
                    break;
                case 88:
                case 89:
                case 90:
                default:
                    sb = new StringBuilder();
                    str2 = "Unknown attribute 0x";
                    break;
                case 91:
                    b bVar54 = aVar.f2843e;
                    bVar54.f2921s = m2605E(typedArray, index, bVar54.f2921s);
                    continue;
                case 92:
                    b bVar55 = aVar.f2843e;
                    bVar55.f2922t = m2605E(typedArray, index, bVar55.f2922t);
                    continue;
                case 93:
                    b bVar56 = aVar.f2843e;
                    bVar56.f2873N = typedArray.getDimensionPixelSize(index, bVar56.f2873N);
                    continue;
                case 94:
                    b bVar57 = aVar.f2843e;
                    bVar57.f2880U = typedArray.getDimensionPixelSize(index, bVar57.f2880U);
                    continue;
                case 95:
                    m2606F(aVar.f2843e, typedArray, index, 0);
                    continue;
                case 96:
                    m2606F(aVar.f2843e, typedArray, index, 1);
                    continue;
                case 97:
                    b bVar58 = aVar.f2843e;
                    bVar58.f2919q0 = typedArray.getInt(index, bVar58.f2919q0);
                    continue;
            }
            sb.append(str2);
            sb.append(Integer.toHexString(index));
            sb.append("   ");
            sb.append(f2830i.get(index));
            Log.w("ConstraintSet", sb.toString());
        }
        b bVar59 = aVar.f2843e;
        if (bVar59.f2909l0 != null) {
            bVar59.f2907k0 = null;
        }
    }

    /* renamed from: J */
    private static void m2610J(Context context, a aVar, TypedArray typedArray) {
        int dimensionPixelSize;
        int i6;
        int i7;
        float f6;
        int i8;
        boolean z5;
        int i9;
        c cVar;
        StringBuilder sb;
        String str;
        int indexCount = typedArray.getIndexCount();
        a.C3512a c3512a = new a.C3512a();
        aVar.f2846h = c3512a;
        aVar.f2842d.f2930a = false;
        aVar.f2843e.f2888b = false;
        aVar.f2841c.f2944a = false;
        aVar.f2844f.f2950a = false;
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArray.getIndex(i10);
            switch (f2831j.get(index)) {
                case 2:
                    dimensionPixelSize = typedArray.getDimensionPixelSize(index, aVar.f2843e.f2870K);
                    i6 = 2;
                    c3512a.m2659b(i6, dimensionPixelSize);
                    break;
                case 3:
                case 4:
                case 9:
                case 10:
                case 25:
                case 26:
                case 29:
                case 30:
                case 32:
                case 33:
                case 35:
                case 36:
                case 61:
                case 88:
                case 89:
                case 90:
                case 91:
                case 92:
                default:
                    sb = new StringBuilder();
                    str = "Unknown attribute 0x";
                    sb.append(str);
                    sb.append(Integer.toHexString(index));
                    sb.append("   ");
                    sb.append(f2830i.get(index));
                    Log.w("ConstraintSet", sb.toString());
                    break;
                case 5:
                    i7 = 5;
                    c3512a.m2660c(i7, typedArray.getString(index));
                    break;
                case 6:
                    dimensionPixelSize = typedArray.getDimensionPixelOffset(index, aVar.f2843e.f2864E);
                    i6 = 6;
                    c3512a.m2659b(i6, dimensionPixelSize);
                    break;
                case 7:
                    dimensionPixelSize = typedArray.getDimensionPixelOffset(index, aVar.f2843e.f2865F);
                    i6 = 7;
                    c3512a.m2659b(i6, dimensionPixelSize);
                    break;
                case 8:
                    dimensionPixelSize = typedArray.getDimensionPixelSize(index, aVar.f2843e.f2871L);
                    i6 = 8;
                    c3512a.m2659b(i6, dimensionPixelSize);
                    break;
                case 11:
                    dimensionPixelSize = typedArray.getDimensionPixelSize(index, aVar.f2843e.f2877R);
                    i6 = 11;
                    c3512a.m2659b(i6, dimensionPixelSize);
                    break;
                case 12:
                    dimensionPixelSize = typedArray.getDimensionPixelSize(index, aVar.f2843e.f2878S);
                    i6 = 12;
                    c3512a.m2659b(i6, dimensionPixelSize);
                    break;
                case 13:
                    dimensionPixelSize = typedArray.getDimensionPixelSize(index, aVar.f2843e.f2874O);
                    i6 = 13;
                    c3512a.m2659b(i6, dimensionPixelSize);
                    break;
                case 14:
                    dimensionPixelSize = typedArray.getDimensionPixelSize(index, aVar.f2843e.f2876Q);
                    i6 = 14;
                    c3512a.m2659b(i6, dimensionPixelSize);
                    break;
                case 15:
                    dimensionPixelSize = typedArray.getDimensionPixelSize(index, aVar.f2843e.f2879T);
                    i6 = 15;
                    c3512a.m2659b(i6, dimensionPixelSize);
                    break;
                case 16:
                    dimensionPixelSize = typedArray.getDimensionPixelSize(index, aVar.f2843e.f2875P);
                    i6 = 16;
                    c3512a.m2659b(i6, dimensionPixelSize);
                    break;
                case 17:
                    dimensionPixelSize = typedArray.getDimensionPixelOffset(index, aVar.f2843e.f2896f);
                    i6 = 17;
                    c3512a.m2659b(i6, dimensionPixelSize);
                    break;
                case 18:
                    dimensionPixelSize = typedArray.getDimensionPixelOffset(index, aVar.f2843e.f2898g);
                    i6 = 18;
                    c3512a.m2659b(i6, dimensionPixelSize);
                    break;
                case 19:
                    f6 = typedArray.getFloat(index, aVar.f2843e.f2900h);
                    i8 = 19;
                    c3512a.m2658a(i8, f6);
                    break;
                case 20:
                    f6 = typedArray.getFloat(index, aVar.f2843e.f2927y);
                    i8 = 20;
                    c3512a.m2658a(i8, f6);
                    break;
                case 21:
                    dimensionPixelSize = typedArray.getLayoutDimension(index, aVar.f2843e.f2894e);
                    i6 = 21;
                    c3512a.m2659b(i6, dimensionPixelSize);
                    break;
                case 22:
                    dimensionPixelSize = f2829h[typedArray.getInt(index, aVar.f2841c.f2945b)];
                    i6 = 22;
                    c3512a.m2659b(i6, dimensionPixelSize);
                    break;
                case 23:
                    dimensionPixelSize = typedArray.getLayoutDimension(index, aVar.f2843e.f2892d);
                    i6 = 23;
                    c3512a.m2659b(i6, dimensionPixelSize);
                    break;
                case 24:
                    dimensionPixelSize = typedArray.getDimensionPixelSize(index, aVar.f2843e.f2867H);
                    i6 = 24;
                    c3512a.m2659b(i6, dimensionPixelSize);
                    break;
                case 27:
                    dimensionPixelSize = typedArray.getInt(index, aVar.f2843e.f2866G);
                    i6 = 27;
                    c3512a.m2659b(i6, dimensionPixelSize);
                    break;
                case 28:
                    dimensionPixelSize = typedArray.getDimensionPixelSize(index, aVar.f2843e.f2868I);
                    i6 = 28;
                    c3512a.m2659b(i6, dimensionPixelSize);
                    break;
                case 31:
                    dimensionPixelSize = typedArray.getDimensionPixelSize(index, aVar.f2843e.f2872M);
                    i6 = 31;
                    c3512a.m2659b(i6, dimensionPixelSize);
                    break;
                case 34:
                    dimensionPixelSize = typedArray.getDimensionPixelSize(index, aVar.f2843e.f2869J);
                    i6 = 34;
                    c3512a.m2659b(i6, dimensionPixelSize);
                    break;
                case 37:
                    f6 = typedArray.getFloat(index, aVar.f2843e.f2928z);
                    i8 = 37;
                    c3512a.m2658a(i8, f6);
                    break;
                case 38:
                    dimensionPixelSize = typedArray.getResourceId(index, aVar.f2839a);
                    aVar.f2839a = dimensionPixelSize;
                    i6 = 38;
                    c3512a.m2659b(i6, dimensionPixelSize);
                    break;
                case 39:
                    f6 = typedArray.getFloat(index, aVar.f2843e.f2882W);
                    i8 = 39;
                    c3512a.m2658a(i8, f6);
                    break;
                case 40:
                    f6 = typedArray.getFloat(index, aVar.f2843e.f2881V);
                    i8 = 40;
                    c3512a.m2658a(i8, f6);
                    break;
                case 41:
                    dimensionPixelSize = typedArray.getInt(index, aVar.f2843e.f2883X);
                    i6 = 41;
                    c3512a.m2659b(i6, dimensionPixelSize);
                    break;
                case 42:
                    dimensionPixelSize = typedArray.getInt(index, aVar.f2843e.f2884Y);
                    i6 = 42;
                    c3512a.m2659b(i6, dimensionPixelSize);
                    break;
                case 43:
                    f6 = typedArray.getFloat(index, aVar.f2841c.f2947d);
                    i8 = 43;
                    c3512a.m2658a(i8, f6);
                    break;
                case 44:
                    i8 = 44;
                    c3512a.m2661d(44, true);
                    f6 = typedArray.getDimension(index, aVar.f2844f.f2963n);
                    c3512a.m2658a(i8, f6);
                    break;
                case 45:
                    f6 = typedArray.getFloat(index, aVar.f2844f.f2952c);
                    i8 = 45;
                    c3512a.m2658a(i8, f6);
                    break;
                case 46:
                    f6 = typedArray.getFloat(index, aVar.f2844f.f2953d);
                    i8 = 46;
                    c3512a.m2658a(i8, f6);
                    break;
                case 47:
                    f6 = typedArray.getFloat(index, aVar.f2844f.f2954e);
                    i8 = 47;
                    c3512a.m2658a(i8, f6);
                    break;
                case 48:
                    f6 = typedArray.getFloat(index, aVar.f2844f.f2955f);
                    i8 = 48;
                    c3512a.m2658a(i8, f6);
                    break;
                case 49:
                    f6 = typedArray.getDimension(index, aVar.f2844f.f2956g);
                    i8 = 49;
                    c3512a.m2658a(i8, f6);
                    break;
                case 50:
                    f6 = typedArray.getDimension(index, aVar.f2844f.f2957h);
                    i8 = 50;
                    c3512a.m2658a(i8, f6);
                    break;
                case 51:
                    f6 = typedArray.getDimension(index, aVar.f2844f.f2959j);
                    i8 = 51;
                    c3512a.m2658a(i8, f6);
                    break;
                case 52:
                    f6 = typedArray.getDimension(index, aVar.f2844f.f2960k);
                    i8 = 52;
                    c3512a.m2658a(i8, f6);
                    break;
                case 53:
                    f6 = typedArray.getDimension(index, aVar.f2844f.f2961l);
                    i8 = 53;
                    c3512a.m2658a(i8, f6);
                    break;
                case 54:
                    dimensionPixelSize = typedArray.getInt(index, aVar.f2843e.f2885Z);
                    i6 = 54;
                    c3512a.m2659b(i6, dimensionPixelSize);
                    break;
                case 55:
                    dimensionPixelSize = typedArray.getInt(index, aVar.f2843e.f2887a0);
                    i6 = 55;
                    c3512a.m2659b(i6, dimensionPixelSize);
                    break;
                case 56:
                    dimensionPixelSize = typedArray.getDimensionPixelSize(index, aVar.f2843e.f2889b0);
                    i6 = 56;
                    c3512a.m2659b(i6, dimensionPixelSize);
                    break;
                case 57:
                    dimensionPixelSize = typedArray.getDimensionPixelSize(index, aVar.f2843e.f2891c0);
                    i6 = 57;
                    c3512a.m2659b(i6, dimensionPixelSize);
                    break;
                case 58:
                    dimensionPixelSize = typedArray.getDimensionPixelSize(index, aVar.f2843e.f2893d0);
                    i6 = 58;
                    c3512a.m2659b(i6, dimensionPixelSize);
                    break;
                case 59:
                    dimensionPixelSize = typedArray.getDimensionPixelSize(index, aVar.f2843e.f2895e0);
                    i6 = 59;
                    c3512a.m2659b(i6, dimensionPixelSize);
                    break;
                case 60:
                    f6 = typedArray.getFloat(index, aVar.f2844f.f2951b);
                    i8 = 60;
                    c3512a.m2658a(i8, f6);
                    break;
                case 62:
                    dimensionPixelSize = typedArray.getDimensionPixelSize(index, aVar.f2843e.f2862C);
                    i6 = 62;
                    c3512a.m2659b(i6, dimensionPixelSize);
                    break;
                case 63:
                    f6 = typedArray.getFloat(index, aVar.f2843e.f2863D);
                    i8 = 63;
                    c3512a.m2658a(i8, f6);
                    break;
                case 64:
                    dimensionPixelSize = m2605E(typedArray, index, aVar.f2842d.f2931b);
                    i6 = 64;
                    c3512a.m2659b(i6, dimensionPixelSize);
                    break;
                case 65:
                    c3512a.m2660c(65, typedArray.peekValue(index).type == 3 ? typedArray.getString(index) : C2945c.f12931c[typedArray.getInteger(index, 0)]);
                    break;
                case 66:
                    i6 = 66;
                    dimensionPixelSize = typedArray.getInt(index, 0);
                    c3512a.m2659b(i6, dimensionPixelSize);
                    break;
                case 67:
                    f6 = typedArray.getFloat(index, aVar.f2842d.f2938i);
                    i8 = 67;
                    c3512a.m2658a(i8, f6);
                    break;
                case 68:
                    f6 = typedArray.getFloat(index, aVar.f2841c.f2948e);
                    i8 = 68;
                    c3512a.m2658a(i8, f6);
                    break;
                case 69:
                    i8 = 69;
                    f6 = typedArray.getFloat(index, 1.0f);
                    c3512a.m2658a(i8, f6);
                    break;
                case 70:
                    i8 = 70;
                    f6 = typedArray.getFloat(index, 1.0f);
                    c3512a.m2658a(i8, f6);
                    break;
                case 71:
                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                    break;
                case 72:
                    dimensionPixelSize = typedArray.getInt(index, aVar.f2843e.f2901h0);
                    i6 = 72;
                    c3512a.m2659b(i6, dimensionPixelSize);
                    break;
                case 73:
                    dimensionPixelSize = typedArray.getDimensionPixelSize(index, aVar.f2843e.f2903i0);
                    i6 = 73;
                    c3512a.m2659b(i6, dimensionPixelSize);
                    break;
                case 74:
                    i7 = 74;
                    c3512a.m2660c(i7, typedArray.getString(index));
                    break;
                case 75:
                    z5 = typedArray.getBoolean(index, aVar.f2843e.f2917p0);
                    i9 = 75;
                    c3512a.m2661d(i9, z5);
                    break;
                case 76:
                    dimensionPixelSize = typedArray.getInt(index, aVar.f2842d.f2934e);
                    i6 = 76;
                    c3512a.m2659b(i6, dimensionPixelSize);
                    break;
                case 77:
                    i7 = 77;
                    c3512a.m2660c(i7, typedArray.getString(index));
                    break;
                case 78:
                    dimensionPixelSize = typedArray.getInt(index, aVar.f2841c.f2946c);
                    i6 = 78;
                    c3512a.m2659b(i6, dimensionPixelSize);
                    break;
                case 79:
                    f6 = typedArray.getFloat(index, aVar.f2842d.f2936g);
                    i8 = 79;
                    c3512a.m2658a(i8, f6);
                    break;
                case 80:
                    z5 = typedArray.getBoolean(index, aVar.f2843e.f2913n0);
                    i9 = 80;
                    c3512a.m2661d(i9, z5);
                    break;
                case 81:
                    z5 = typedArray.getBoolean(index, aVar.f2843e.f2915o0);
                    i9 = 81;
                    c3512a.m2661d(i9, z5);
                    break;
                case 82:
                    dimensionPixelSize = typedArray.getInteger(index, aVar.f2842d.f2932c);
                    i6 = 82;
                    c3512a.m2659b(i6, dimensionPixelSize);
                    break;
                case 83:
                    dimensionPixelSize = m2605E(typedArray, index, aVar.f2844f.f2958i);
                    i6 = 83;
                    c3512a.m2659b(i6, dimensionPixelSize);
                    break;
                case 84:
                    dimensionPixelSize = typedArray.getInteger(index, aVar.f2842d.f2940k);
                    i6 = 84;
                    c3512a.m2659b(i6, dimensionPixelSize);
                    break;
                case 85:
                    f6 = typedArray.getFloat(index, aVar.f2842d.f2939j);
                    i8 = 85;
                    c3512a.m2658a(i8, f6);
                    break;
                case 86:
                    int i11 = typedArray.peekValue(index).type;
                    if (i11 == 1) {
                        aVar.f2842d.f2943n = typedArray.getResourceId(index, -1);
                        c3512a.m2659b(89, aVar.f2842d.f2943n);
                        cVar = aVar.f2842d;
                        if (cVar.f2943n == -1) {
                            break;
                        }
                        cVar.f2942m = -2;
                        c3512a.m2659b(88, -2);
                        break;
                    } else if (i11 != 3) {
                        c cVar2 = aVar.f2842d;
                        cVar2.f2942m = typedArray.getInteger(index, cVar2.f2943n);
                        c3512a.m2659b(88, aVar.f2842d.f2942m);
                        break;
                    } else {
                        aVar.f2842d.f2941l = typedArray.getString(index);
                        c3512a.m2660c(90, aVar.f2842d.f2941l);
                        if (aVar.f2842d.f2941l.indexOf("/") <= 0) {
                            aVar.f2842d.f2942m = -1;
                            c3512a.m2659b(88, -1);
                            break;
                        } else {
                            aVar.f2842d.f2943n = typedArray.getResourceId(index, -1);
                            c3512a.m2659b(89, aVar.f2842d.f2943n);
                            cVar = aVar.f2842d;
                            cVar.f2942m = -2;
                            c3512a.m2659b(88, -2);
                        }
                    }
                case 87:
                    sb = new StringBuilder();
                    str = "unused attribute 0x";
                    sb.append(str);
                    sb.append(Integer.toHexString(index));
                    sb.append("   ");
                    sb.append(f2830i.get(index));
                    Log.w("ConstraintSet", sb.toString());
                    break;
                case 93:
                    dimensionPixelSize = typedArray.getDimensionPixelSize(index, aVar.f2843e.f2873N);
                    i6 = 93;
                    c3512a.m2659b(i6, dimensionPixelSize);
                    break;
                case 94:
                    dimensionPixelSize = typedArray.getDimensionPixelSize(index, aVar.f2843e.f2880U);
                    i6 = 94;
                    c3512a.m2659b(i6, dimensionPixelSize);
                    break;
                case 95:
                    m2606F(c3512a, typedArray, index, 0);
                    break;
                case 96:
                    m2606F(c3512a, typedArray, index, 1);
                    break;
                case 97:
                    dimensionPixelSize = typedArray.getInt(index, aVar.f2843e.f2919q0);
                    i6 = 97;
                    c3512a.m2659b(i6, dimensionPixelSize);
                    break;
                case 98:
                    if (MotionLayout.f2086g1) {
                        int resourceId = typedArray.getResourceId(index, aVar.f2839a);
                        aVar.f2839a = resourceId;
                        if (resourceId != -1) {
                            break;
                        }
                        aVar.f2840b = typedArray.getString(index);
                        break;
                    } else {
                        if (typedArray.peekValue(index).type != 3) {
                            aVar.f2839a = typedArray.getResourceId(index, aVar.f2839a);
                            break;
                        }
                        aVar.f2840b = typedArray.getString(index);
                    }
                case 99:
                    z5 = typedArray.getBoolean(index, aVar.f2843e.f2902i);
                    i9 = 99;
                    c3512a.m2661d(i9, z5);
                    break;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: M */
    public static void m2611M(a aVar, int i6, float f6) {
        if (i6 == 19) {
            aVar.f2843e.f2900h = f6;
        }
        if (i6 == 20) {
            aVar.f2843e.f2927y = f6;
            return;
        }
        if (i6 == 37) {
            aVar.f2843e.f2928z = f6;
            return;
        }
        if (i6 == 60) {
            aVar.f2844f.f2951b = f6;
            return;
        }
        if (i6 == 63) {
            aVar.f2843e.f2863D = f6;
            return;
        }
        if (i6 == 79) {
            aVar.f2842d.f2936g = f6;
            return;
        }
        if (i6 == 85) {
            aVar.f2842d.f2939j = f6;
            return;
        }
        if (i6 != 87) {
            if (i6 == 39) {
                aVar.f2843e.f2882W = f6;
                return;
            }
            if (i6 == 40) {
                aVar.f2843e.f2881V = f6;
                return;
            }
            switch (i6) {
                case 43:
                    aVar.f2841c.f2947d = f6;
                    break;
                case 44:
                    e eVar = aVar.f2844f;
                    eVar.f2963n = f6;
                    eVar.f2962m = true;
                    break;
                case 45:
                    aVar.f2844f.f2952c = f6;
                    break;
                case 46:
                    aVar.f2844f.f2953d = f6;
                    break;
                case 47:
                    aVar.f2844f.f2954e = f6;
                    break;
                case 48:
                    aVar.f2844f.f2955f = f6;
                    break;
                case 49:
                    aVar.f2844f.f2956g = f6;
                    break;
                case 50:
                    aVar.f2844f.f2957h = f6;
                    break;
                case 51:
                    aVar.f2844f.f2959j = f6;
                    break;
                case 52:
                    aVar.f2844f.f2960k = f6;
                    break;
                case 53:
                    aVar.f2844f.f2961l = f6;
                    break;
                default:
                    switch (i6) {
                        case 67:
                            aVar.f2842d.f2938i = f6;
                            break;
                        case 68:
                            aVar.f2841c.f2948e = f6;
                            break;
                        case 69:
                            aVar.f2843e.f2897f0 = f6;
                            break;
                        case 70:
                            aVar.f2843e.f2899g0 = f6;
                            break;
                        default:
                            Log.w("ConstraintSet", "Unknown attribute 0x");
                            break;
                    }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N */
    public static void m2612N(a aVar, int i6, int i7) {
        if (i6 == 6) {
            aVar.f2843e.f2864E = i7;
        }
        if (i6 == 7) {
            aVar.f2843e.f2865F = i7;
            return;
        }
        if (i6 == 8) {
            aVar.f2843e.f2871L = i7;
            return;
        }
        if (i6 == 27) {
            aVar.f2843e.f2866G = i7;
            return;
        }
        if (i6 == 28) {
            aVar.f2843e.f2868I = i7;
            return;
        }
        if (i6 == 41) {
            aVar.f2843e.f2883X = i7;
            return;
        }
        if (i6 == 42) {
            aVar.f2843e.f2884Y = i7;
            return;
        }
        if (i6 == 61) {
            aVar.f2843e.f2861B = i7;
            return;
        }
        if (i6 == 62) {
            aVar.f2843e.f2862C = i7;
            return;
        }
        if (i6 == 72) {
            aVar.f2843e.f2901h0 = i7;
            return;
        }
        if (i6 == 73) {
            aVar.f2843e.f2903i0 = i7;
            return;
        }
        switch (i6) {
            case 2:
                aVar.f2843e.f2870K = i7;
                break;
            case 11:
                aVar.f2843e.f2877R = i7;
                break;
            case 12:
                aVar.f2843e.f2878S = i7;
                break;
            case 13:
                aVar.f2843e.f2874O = i7;
                break;
            case 14:
                aVar.f2843e.f2876Q = i7;
                break;
            case 15:
                aVar.f2843e.f2879T = i7;
                break;
            case 16:
                aVar.f2843e.f2875P = i7;
                break;
            case 17:
                aVar.f2843e.f2896f = i7;
                break;
            case 18:
                aVar.f2843e.f2898g = i7;
                break;
            case 31:
                aVar.f2843e.f2872M = i7;
                break;
            case 34:
                aVar.f2843e.f2869J = i7;
                break;
            case 38:
                aVar.f2839a = i7;
                break;
            case 64:
                aVar.f2842d.f2931b = i7;
                break;
            case 66:
                aVar.f2842d.f2935f = i7;
                break;
            case 76:
                aVar.f2842d.f2934e = i7;
                break;
            case 78:
                aVar.f2841c.f2946c = i7;
                break;
            case 93:
                aVar.f2843e.f2873N = i7;
                break;
            case 94:
                aVar.f2843e.f2880U = i7;
                break;
            case 97:
                aVar.f2843e.f2919q0 = i7;
                break;
            default:
                switch (i6) {
                    case 21:
                        aVar.f2843e.f2894e = i7;
                        break;
                    case 22:
                        aVar.f2841c.f2945b = i7;
                        break;
                    case 23:
                        aVar.f2843e.f2892d = i7;
                        break;
                    case 24:
                        aVar.f2843e.f2867H = i7;
                        break;
                    default:
                        switch (i6) {
                            case 54:
                                aVar.f2843e.f2885Z = i7;
                                break;
                            case 55:
                                aVar.f2843e.f2887a0 = i7;
                                break;
                            case 56:
                                aVar.f2843e.f2889b0 = i7;
                                break;
                            case 57:
                                aVar.f2843e.f2891c0 = i7;
                                break;
                            case 58:
                                aVar.f2843e.f2893d0 = i7;
                                break;
                            case 59:
                                aVar.f2843e.f2895e0 = i7;
                                break;
                            default:
                                switch (i6) {
                                    case 82:
                                        aVar.f2842d.f2932c = i7;
                                        break;
                                    case 83:
                                        aVar.f2844f.f2958i = i7;
                                        break;
                                    case 84:
                                        aVar.f2842d.f2940k = i7;
                                        break;
                                    default:
                                        switch (i6) {
                                            case 87:
                                                break;
                                            case 88:
                                                aVar.f2842d.f2942m = i7;
                                                break;
                                            case 89:
                                                aVar.f2842d.f2943n = i7;
                                                break;
                                            default:
                                                Log.w("ConstraintSet", "Unknown attribute 0x");
                                                break;
                                        }
                                }
                        }
                }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O */
    public static void m2613O(a aVar, int i6, String str) {
        if (i6 == 5) {
            aVar.f2843e.f2860A = str;
            return;
        }
        if (i6 == 65) {
            aVar.f2842d.f2933d = str;
            return;
        }
        if (i6 == 74) {
            b bVar = aVar.f2843e;
            bVar.f2909l0 = str;
            bVar.f2907k0 = null;
        } else if (i6 == 77) {
            aVar.f2843e.f2911m0 = str;
        } else if (i6 != 87) {
            if (i6 != 90) {
                Log.w("ConstraintSet", "Unknown attribute 0x");
            } else {
                aVar.f2842d.f2941l = str;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: P */
    public static void m2614P(a aVar, int i6, boolean z5) {
        if (i6 == 44) {
            aVar.f2844f.f2962m = z5;
            return;
        }
        if (i6 == 75) {
            aVar.f2843e.f2917p0 = z5;
            return;
        }
        if (i6 != 87) {
            if (i6 == 80) {
                aVar.f2843e.f2913n0 = z5;
            } else if (i6 != 81) {
                Log.w("ConstraintSet", "Unknown attribute 0x");
            } else {
                aVar.f2843e.f2915o0 = z5;
            }
        }
    }

    /* renamed from: m */
    public static a m2621m(Context context, XmlPullParser xmlPullParser) {
        AttributeSet asAttributeSet = Xml.asAttributeSet(xmlPullParser);
        a aVar = new a();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(asAttributeSet, C0451e.ConstraintOverride);
        m2610J(context, aVar, obtainStyledAttributes);
        obtainStyledAttributes.recycle();
        return aVar;
    }

    /* renamed from: s */
    private int[] m2622s(View view, String str) {
        int i6;
        Object m2579j;
        String[] split = str.split(",");
        Context context = view.getContext();
        int[] iArr = new int[split.length];
        int i7 = 0;
        int i8 = 0;
        while (i7 < split.length) {
            String trim = split[i7].trim();
            try {
                i6 = C0450d.class.getField(trim).getInt(null);
            } catch (Exception unused) {
                i6 = 0;
            }
            if (i6 == 0) {
                i6 = context.getResources().getIdentifier(trim, "id", context.getPackageName());
            }
            if (i6 == 0 && view.isInEditMode() && (view.getParent() instanceof ConstraintLayout) && (m2579j = ((ConstraintLayout) view.getParent()).m2579j(0, trim)) != null && (m2579j instanceof Integer)) {
                i6 = ((Integer) m2579j).intValue();
            }
            iArr[i8] = i6;
            i7++;
            i8++;
        }
        return i8 != split.length ? Arrays.copyOf(iArr, i8) : iArr;
    }

    /* renamed from: t */
    private a m2623t(Context context, AttributeSet attributeSet, boolean z5) {
        a aVar = new a();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, z5 ? C0451e.ConstraintOverride : C0451e.Constraint);
        m2609I(context, aVar, obtainStyledAttributes, z5);
        obtainStyledAttributes.recycle();
        return aVar;
    }

    /* renamed from: u */
    private a m2624u(int i6) {
        if (!this.f2838g.containsKey(Integer.valueOf(i6))) {
            this.f2838g.put(Integer.valueOf(i6), new a());
        }
        return this.f2838g.get(Integer.valueOf(i6));
    }

    /* renamed from: A */
    public int m2625A(int i6) {
        return m2624u(i6).f2841c.f2946c;
    }

    /* renamed from: B */
    public int m2626B(int i6) {
        return m2624u(i6).f2843e.f2892d;
    }

    /* renamed from: C */
    public void m2627C(Context context, int i6) {
        XmlResourceParser xml = context.getResources().getXml(i6);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    a m2623t = m2623t(context, Xml.asAttributeSet(xml), false);
                    if (name.equalsIgnoreCase("Guideline")) {
                        m2623t.f2843e.f2886a = true;
                    }
                    this.f2838g.put(Integer.valueOf(m2623t.f2839a), m2623t);
                }
            }
        } catch (IOException e6) {
            e6.printStackTrace();
        } catch (XmlPullParserException e7) {
            e7.printStackTrace();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:79:0x01cb, code lost:
    
        continue;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* renamed from: D */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m2628D(android.content.Context r10, org.xmlpull.v1.XmlPullParser r11) {
        /*
            Method dump skipped, instructions count: 560
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.C0448b.m2628D(android.content.Context, org.xmlpull.v1.XmlPullParser):void");
    }

    /* renamed from: K */
    public void m2629K(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = constraintLayout.getChildAt(i6);
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) childAt.getLayoutParams();
            int id = childAt.getId();
            if (this.f2837f && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!this.f2838g.containsKey(Integer.valueOf(id))) {
                this.f2838g.put(Integer.valueOf(id), new a());
            }
            a aVar = this.f2838g.get(Integer.valueOf(id));
            if (aVar != null) {
                if (!aVar.f2843e.f2888b) {
                    aVar.m2652g(id, layoutParams);
                    if (childAt instanceof ConstraintHelper) {
                        aVar.f2843e.f2907k0 = ((ConstraintHelper) childAt).getReferencedIds();
                        if (childAt instanceof Barrier) {
                            Barrier barrier = (Barrier) childAt;
                            aVar.f2843e.f2917p0 = barrier.getAllowsGoneWidget();
                            aVar.f2843e.f2901h0 = barrier.getType();
                            aVar.f2843e.f2903i0 = barrier.getMargin();
                        }
                    }
                    aVar.f2843e.f2888b = true;
                }
                d dVar = aVar.f2841c;
                if (!dVar.f2944a) {
                    dVar.f2945b = childAt.getVisibility();
                    aVar.f2841c.f2947d = childAt.getAlpha();
                    aVar.f2841c.f2944a = true;
                }
                e eVar = aVar.f2844f;
                if (!eVar.f2950a) {
                    eVar.f2950a = true;
                    eVar.f2951b = childAt.getRotation();
                    aVar.f2844f.f2952c = childAt.getRotationX();
                    aVar.f2844f.f2953d = childAt.getRotationY();
                    aVar.f2844f.f2954e = childAt.getScaleX();
                    aVar.f2844f.f2955f = childAt.getScaleY();
                    float pivotX = childAt.getPivotX();
                    float pivotY = childAt.getPivotY();
                    if (pivotX != 0.0d || pivotY != 0.0d) {
                        e eVar2 = aVar.f2844f;
                        eVar2.f2956g = pivotX;
                        eVar2.f2957h = pivotY;
                    }
                    aVar.f2844f.f2959j = childAt.getTranslationX();
                    aVar.f2844f.f2960k = childAt.getTranslationY();
                    aVar.f2844f.f2961l = childAt.getTranslationZ();
                    e eVar3 = aVar.f2844f;
                    if (eVar3.f2962m) {
                        eVar3.f2963n = childAt.getElevation();
                    }
                }
            }
        }
    }

    /* renamed from: L */
    public void m2630L(C0448b c0448b) {
        for (Integer num : c0448b.f2838g.keySet()) {
            int intValue = num.intValue();
            a aVar = c0448b.f2838g.get(num);
            if (!this.f2838g.containsKey(Integer.valueOf(intValue))) {
                this.f2838g.put(Integer.valueOf(intValue), new a());
            }
            a aVar2 = this.f2838g.get(Integer.valueOf(intValue));
            if (aVar2 != null) {
                b bVar = aVar2.f2843e;
                if (!bVar.f2888b) {
                    bVar.m2663a(aVar.f2843e);
                }
                d dVar = aVar2.f2841c;
                if (!dVar.f2944a) {
                    dVar.m2667a(aVar.f2841c);
                }
                e eVar = aVar2.f2844f;
                if (!eVar.f2950a) {
                    eVar.m2669a(aVar.f2844f);
                }
                c cVar = aVar2.f2842d;
                if (!cVar.f2930a) {
                    cVar.m2665a(aVar.f2842d);
                }
                for (String str : aVar.f2845g.keySet()) {
                    if (!aVar2.f2845g.containsKey(str)) {
                        aVar2.f2845g.put(str, aVar.f2845g.get(str));
                    }
                }
            }
        }
    }

    /* renamed from: Q */
    public void m2631Q(boolean z5) {
        this.f2837f = z5;
    }

    /* renamed from: R */
    public void m2632R(boolean z5) {
        this.f2832a = z5;
    }

    /* renamed from: g */
    public void m2633g(ConstraintLayout constraintLayout) {
        a aVar;
        int childCount = constraintLayout.getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = constraintLayout.getChildAt(i6);
            int id = childAt.getId();
            if (!this.f2838g.containsKey(Integer.valueOf(id))) {
                Log.w("ConstraintSet", "id unknown " + C0414a.m2147d(childAt));
            } else {
                if (this.f2837f && id == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (this.f2838g.containsKey(Integer.valueOf(id)) && (aVar = this.f2838g.get(Integer.valueOf(id))) != null) {
                    ConstraintAttribute.m2546j(childAt, aVar.f2845g);
                }
            }
        }
    }

    /* renamed from: h */
    public void m2634h(C0448b c0448b) {
        for (a aVar : c0448b.f2838g.values()) {
            if (aVar.f2846h != null) {
                if (aVar.f2840b != null) {
                    Iterator<Integer> it = this.f2838g.keySet().iterator();
                    while (it.hasNext()) {
                        a m2644v = m2644v(it.next().intValue());
                        String str = m2644v.f2843e.f2911m0;
                        if (str != null && aVar.f2840b.matches(str)) {
                            aVar.f2846h.m2662e(m2644v);
                            m2644v.f2845g.putAll((HashMap) aVar.f2845g.clone());
                        }
                    }
                } else {
                    aVar.f2846h.m2662e(m2644v(aVar.f2839a));
                }
            }
        }
    }

    /* renamed from: i */
    public void m2635i(ConstraintLayout constraintLayout) {
        m2637k(constraintLayout, true);
        constraintLayout.setConstraintSet(null);
        constraintLayout.requestLayout();
    }

    /* renamed from: j */
    public void m2636j(ConstraintHelper constraintHelper, ConstraintWidget constraintWidget, ConstraintLayout.LayoutParams layoutParams, SparseArray<ConstraintWidget> sparseArray) {
        a aVar;
        int id = constraintHelper.getId();
        if (this.f2838g.containsKey(Integer.valueOf(id)) && (aVar = this.f2838g.get(Integer.valueOf(id))) != null && (constraintWidget instanceof C3045b)) {
            constraintHelper.mo2023p(aVar, (C3045b) constraintWidget, layoutParams, sparseArray);
        }
    }

    /* renamed from: k */
    void m2637k(ConstraintLayout constraintLayout, boolean z5) {
        int childCount = constraintLayout.getChildCount();
        HashSet hashSet = new HashSet(this.f2838g.keySet());
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = constraintLayout.getChildAt(i6);
            int id = childAt.getId();
            if (!this.f2838g.containsKey(Integer.valueOf(id))) {
                Log.w("ConstraintSet", "id unknown " + C0414a.m2147d(childAt));
            } else {
                if (this.f2837f && id == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (id != -1) {
                    if (this.f2838g.containsKey(Integer.valueOf(id))) {
                        hashSet.remove(Integer.valueOf(id));
                        a aVar = this.f2838g.get(Integer.valueOf(id));
                        if (aVar != null) {
                            if (childAt instanceof Barrier) {
                                aVar.f2843e.f2905j0 = 1;
                                Barrier barrier = (Barrier) childAt;
                                barrier.setId(id);
                                barrier.setType(aVar.f2843e.f2901h0);
                                barrier.setMargin(aVar.f2843e.f2903i0);
                                barrier.setAllowsGoneWidget(aVar.f2843e.f2917p0);
                                b bVar = aVar.f2843e;
                                int[] iArr = bVar.f2907k0;
                                if (iArr != null) {
                                    barrier.setReferencedIds(iArr);
                                } else {
                                    String str = bVar.f2909l0;
                                    if (str != null) {
                                        bVar.f2907k0 = m2622s(barrier, str);
                                        barrier.setReferencedIds(aVar.f2843e.f2907k0);
                                    }
                                }
                            }
                            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) childAt.getLayoutParams();
                            layoutParams.m2588c();
                            aVar.m2656e(layoutParams);
                            if (z5) {
                                ConstraintAttribute.m2546j(childAt, aVar.f2845g);
                            }
                            childAt.setLayoutParams(layoutParams);
                            d dVar = aVar.f2841c;
                            if (dVar.f2946c == 0) {
                                childAt.setVisibility(dVar.f2945b);
                            }
                            childAt.setAlpha(aVar.f2841c.f2947d);
                            childAt.setRotation(aVar.f2844f.f2951b);
                            childAt.setRotationX(aVar.f2844f.f2952c);
                            childAt.setRotationY(aVar.f2844f.f2953d);
                            childAt.setScaleX(aVar.f2844f.f2954e);
                            childAt.setScaleY(aVar.f2844f.f2955f);
                            e eVar = aVar.f2844f;
                            if (eVar.f2958i != -1) {
                                if (((View) childAt.getParent()).findViewById(aVar.f2844f.f2958i) != null) {
                                    float top = (r4.getTop() + r4.getBottom()) / 2.0f;
                                    float left = (r4.getLeft() + r4.getRight()) / 2.0f;
                                    if (childAt.getRight() - childAt.getLeft() > 0 && childAt.getBottom() - childAt.getTop() > 0) {
                                        childAt.setPivotX(left - childAt.getLeft());
                                        childAt.setPivotY(top - childAt.getTop());
                                    }
                                }
                            } else {
                                if (!Float.isNaN(eVar.f2956g)) {
                                    childAt.setPivotX(aVar.f2844f.f2956g);
                                }
                                if (!Float.isNaN(aVar.f2844f.f2957h)) {
                                    childAt.setPivotY(aVar.f2844f.f2957h);
                                }
                            }
                            childAt.setTranslationX(aVar.f2844f.f2959j);
                            childAt.setTranslationY(aVar.f2844f.f2960k);
                            childAt.setTranslationZ(aVar.f2844f.f2961l);
                            e eVar2 = aVar.f2844f;
                            if (eVar2.f2962m) {
                                childAt.setElevation(eVar2.f2963n);
                            }
                        }
                    } else {
                        Log.v("ConstraintSet", "WARNING NO CONSTRAINTS for view " + id);
                    }
                }
            }
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            a aVar2 = this.f2838g.get(num);
            if (aVar2 != null) {
                if (aVar2.f2843e.f2905j0 == 1) {
                    Barrier barrier2 = new Barrier(constraintLayout.getContext());
                    barrier2.setId(num.intValue());
                    b bVar2 = aVar2.f2843e;
                    int[] iArr2 = bVar2.f2907k0;
                    if (iArr2 != null) {
                        barrier2.setReferencedIds(iArr2);
                    } else {
                        String str2 = bVar2.f2909l0;
                        if (str2 != null) {
                            bVar2.f2907k0 = m2622s(barrier2, str2);
                            barrier2.setReferencedIds(aVar2.f2843e.f2907k0);
                        }
                    }
                    barrier2.setType(aVar2.f2843e.f2901h0);
                    barrier2.setMargin(aVar2.f2843e.f2903i0);
                    ConstraintLayout.LayoutParams generateDefaultLayoutParams = constraintLayout.generateDefaultLayoutParams();
                    barrier2.m2567w();
                    aVar2.m2656e(generateDefaultLayoutParams);
                    constraintLayout.addView(barrier2, generateDefaultLayoutParams);
                }
                if (aVar2.f2843e.f2886a) {
                    View guideline = new Guideline(constraintLayout.getContext());
                    guideline.setId(num.intValue());
                    ConstraintLayout.LayoutParams generateDefaultLayoutParams2 = constraintLayout.generateDefaultLayoutParams();
                    aVar2.m2656e(generateDefaultLayoutParams2);
                    constraintLayout.addView(guideline, generateDefaultLayoutParams2);
                }
            }
        }
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt2 = constraintLayout.getChildAt(i7);
            if (childAt2 instanceof ConstraintHelper) {
                ((ConstraintHelper) childAt2).mo2028j(constraintLayout);
            }
        }
    }

    /* renamed from: l */
    public void m2638l(int i6, ConstraintLayout.LayoutParams layoutParams) {
        a aVar;
        if (!this.f2838g.containsKey(Integer.valueOf(i6)) || (aVar = this.f2838g.get(Integer.valueOf(i6))) == null) {
            return;
        }
        aVar.m2656e(layoutParams);
    }

    /* renamed from: n */
    public void m2639n(Context context, int i6) {
        m2640o((ConstraintLayout) LayoutInflater.from(context).inflate(i6, (ViewGroup) null));
    }

    /* renamed from: o */
    public void m2640o(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        this.f2838g.clear();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = constraintLayout.getChildAt(i6);
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) childAt.getLayoutParams();
            int id = childAt.getId();
            if (this.f2837f && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!this.f2838g.containsKey(Integer.valueOf(id))) {
                this.f2838g.put(Integer.valueOf(id), new a());
            }
            a aVar = this.f2838g.get(Integer.valueOf(id));
            if (aVar != null) {
                aVar.f2845g = ConstraintAttribute.m2544b(this.f2836e, childAt);
                aVar.m2652g(id, layoutParams);
                aVar.f2841c.f2945b = childAt.getVisibility();
                aVar.f2841c.f2947d = childAt.getAlpha();
                aVar.f2844f.f2951b = childAt.getRotation();
                aVar.f2844f.f2952c = childAt.getRotationX();
                aVar.f2844f.f2953d = childAt.getRotationY();
                aVar.f2844f.f2954e = childAt.getScaleX();
                aVar.f2844f.f2955f = childAt.getScaleY();
                float pivotX = childAt.getPivotX();
                float pivotY = childAt.getPivotY();
                if (pivotX != 0.0d || pivotY != 0.0d) {
                    e eVar = aVar.f2844f;
                    eVar.f2956g = pivotX;
                    eVar.f2957h = pivotY;
                }
                aVar.f2844f.f2959j = childAt.getTranslationX();
                aVar.f2844f.f2960k = childAt.getTranslationY();
                aVar.f2844f.f2961l = childAt.getTranslationZ();
                e eVar2 = aVar.f2844f;
                if (eVar2.f2962m) {
                    eVar2.f2963n = childAt.getElevation();
                }
                if (childAt instanceof Barrier) {
                    Barrier barrier = (Barrier) childAt;
                    aVar.f2843e.f2917p0 = barrier.getAllowsGoneWidget();
                    aVar.f2843e.f2907k0 = barrier.getReferencedIds();
                    aVar.f2843e.f2901h0 = barrier.getType();
                    aVar.f2843e.f2903i0 = barrier.getMargin();
                }
            }
        }
    }

    /* renamed from: p */
    public void m2641p(C0448b c0448b) {
        this.f2838g.clear();
        for (Integer num : c0448b.f2838g.keySet()) {
            a aVar = c0448b.f2838g.get(num);
            if (aVar != null) {
                this.f2838g.put(num, aVar.clone());
            }
        }
    }

    /* renamed from: q */
    public void m2642q(Constraints constraints) {
        int childCount = constraints.getChildCount();
        this.f2838g.clear();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = constraints.getChildAt(i6);
            Constraints.LayoutParams layoutParams = (Constraints.LayoutParams) childAt.getLayoutParams();
            int id = childAt.getId();
            if (this.f2837f && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!this.f2838g.containsKey(Integer.valueOf(id))) {
                this.f2838g.put(Integer.valueOf(id), new a());
            }
            a aVar = this.f2838g.get(Integer.valueOf(id));
            if (aVar != null) {
                if (childAt instanceof ConstraintHelper) {
                    aVar.m2654i((ConstraintHelper) childAt, id, layoutParams);
                }
                aVar.m2653h(id, layoutParams);
            }
        }
    }

    /* renamed from: r */
    public void m2643r(int i6, int i7, int i8, float f6) {
        b bVar = m2624u(i6).f2843e;
        bVar.f2861B = i7;
        bVar.f2862C = i8;
        bVar.f2863D = f6;
    }

    /* renamed from: v */
    public a m2644v(int i6) {
        if (this.f2838g.containsKey(Integer.valueOf(i6))) {
            return this.f2838g.get(Integer.valueOf(i6));
        }
        return null;
    }

    /* renamed from: w */
    public int m2645w(int i6) {
        return m2624u(i6).f2843e.f2894e;
    }

    /* renamed from: x */
    public int[] m2646x() {
        Integer[] numArr = (Integer[]) this.f2838g.keySet().toArray(new Integer[0]);
        int length = numArr.length;
        int[] iArr = new int[length];
        for (int i6 = 0; i6 < length; i6++) {
            iArr[i6] = numArr[i6].intValue();
        }
        return iArr;
    }

    /* renamed from: y */
    public a m2647y(int i6) {
        return m2624u(i6);
    }

    /* renamed from: z */
    public int m2648z(int i6) {
        return m2624u(i6).f2841c.f2945b;
    }
}
