package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.OvershootInterpolator;
import androidx.constraintlayout.widget.C0448b;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import p085m.AbstractC2944b;
import p085m.C2945c;
import p085m.C2946d;
import p085m.C2958p;
import p113q.AbstractC3271c;
import p113q.AbstractC3272d;
import p113q.AbstractC3274f;
import p113q.C3269a;
import p113q.C3273e;

/* renamed from: androidx.constraintlayout.motion.widget.m */
/* loaded from: classes.dex */
public class C0426m {

    /* renamed from: B */
    private HashMap<String, AbstractC3274f> f2353B;

    /* renamed from: C */
    private HashMap<String, AbstractC3272d> f2354C;

    /* renamed from: D */
    private HashMap<String, AbstractC3271c> f2355D;

    /* renamed from: E */
    private C0424k[] f2356E;

    /* renamed from: F */
    private int f2357F;

    /* renamed from: G */
    private int f2358G;

    /* renamed from: H */
    private View f2359H;

    /* renamed from: I */
    private int f2360I;

    /* renamed from: J */
    private float f2361J;

    /* renamed from: K */
    private Interpolator f2362K;

    /* renamed from: L */
    private boolean f2363L;

    /* renamed from: b */
    View f2365b;

    /* renamed from: c */
    int f2366c;

    /* renamed from: e */
    String f2368e;

    /* renamed from: k */
    private AbstractC2944b[] f2374k;

    /* renamed from: l */
    private AbstractC2944b f2375l;

    /* renamed from: p */
    float f2379p;

    /* renamed from: q */
    float f2380q;

    /* renamed from: r */
    private int[] f2381r;

    /* renamed from: s */
    private double[] f2382s;

    /* renamed from: t */
    private double[] f2383t;

    /* renamed from: u */
    private String[] f2384u;

    /* renamed from: v */
    private int[] f2385v;

    /* renamed from: a */
    Rect f2364a = new Rect();

    /* renamed from: d */
    boolean f2367d = false;

    /* renamed from: f */
    private int f2369f = -1;

    /* renamed from: g */
    private C0428o f2370g = new C0428o();

    /* renamed from: h */
    private C0428o f2371h = new C0428o();

    /* renamed from: i */
    private C0425l f2372i = new C0425l();

    /* renamed from: j */
    private C0425l f2373j = new C0425l();

    /* renamed from: m */
    float f2376m = Float.NaN;

    /* renamed from: n */
    float f2377n = 0.0f;

    /* renamed from: o */
    float f2378o = 1.0f;

    /* renamed from: w */
    private int f2386w = 4;

    /* renamed from: x */
    private float[] f2387x = new float[4];

    /* renamed from: y */
    private ArrayList<C0428o> f2388y = new ArrayList<>();

    /* renamed from: z */
    private float[] f2389z = new float[1];

    /* renamed from: A */
    private ArrayList<AbstractC0417d> f2352A = new ArrayList<>();

    /* renamed from: androidx.constraintlayout.motion.widget.m$a */
    class a implements Interpolator {

        /* renamed from: a */
        final /* synthetic */ C2945c f2390a;

        a(C2945c c2945c) {
            this.f2390a = c2945c;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f6) {
            return (float) this.f2390a.mo15124a(f6);
        }
    }

    C0426m(View view) {
        int i6 = AbstractC0417d.f2220f;
        this.f2357F = i6;
        this.f2358G = i6;
        this.f2359H = null;
        this.f2360I = i6;
        this.f2361J = Float.NaN;
        this.f2362K = null;
        this.f2363L = false;
        m2322H(view);
    }

    /* renamed from: g */
    private float m2310g(float f6, float[] fArr) {
        float f7 = 0.0f;
        if (fArr != null) {
            fArr[0] = 1.0f;
        } else {
            float f8 = this.f2378o;
            if (f8 != 1.0d) {
                float f9 = this.f2377n;
                if (f6 < f9) {
                    f6 = 0.0f;
                }
                if (f6 > f9 && f6 < 1.0d) {
                    f6 = Math.min((f6 - f9) * f8, 1.0f);
                }
            }
        }
        C2945c c2945c = this.f2370g.f2392c;
        Iterator<C0428o> it = this.f2388y.iterator();
        float f10 = Float.NaN;
        while (it.hasNext()) {
            C0428o next = it.next();
            C2945c c2945c2 = next.f2392c;
            if (c2945c2 != null) {
                float f11 = next.f2394g;
                if (f11 < f6) {
                    c2945c = c2945c2;
                    f7 = f11;
                } else if (Float.isNaN(f10)) {
                    f10 = next.f2394g;
                }
            }
        }
        if (c2945c != null) {
            float f12 = (Float.isNaN(f10) ? 1.0f : f10) - f7;
            double d6 = (f6 - f7) / f12;
            f6 = (((float) c2945c.mo15124a(d6)) * f12) + f7;
            if (fArr != null) {
                fArr[0] = (float) c2945c.mo15125b(d6);
            }
        }
        return f6;
    }

    /* renamed from: p */
    private static Interpolator m2311p(Context context, int i6, String str, int i7) {
        if (i6 == -2) {
            return AnimationUtils.loadInterpolator(context, i7);
        }
        if (i6 == -1) {
            return new a(C2945c.m15123c(str));
        }
        if (i6 == 0) {
            return new AccelerateDecelerateInterpolator();
        }
        if (i6 == 1) {
            return new AccelerateInterpolator();
        }
        if (i6 == 2) {
            return new DecelerateInterpolator();
        }
        if (i6 == 4) {
            return new BounceInterpolator();
        }
        if (i6 != 5) {
            return null;
        }
        return new OvershootInterpolator();
    }

    /* renamed from: s */
    private float m2312s() {
        char c6;
        float f6;
        float[] fArr = new float[2];
        float f7 = 1.0f / 99;
        double d6 = 0.0d;
        double d7 = 0.0d;
        float f8 = 0.0f;
        int i6 = 0;
        while (i6 < 100) {
            float f9 = i6 * f7;
            double d8 = f9;
            C2945c c2945c = this.f2370g.f2392c;
            Iterator<C0428o> it = this.f2388y.iterator();
            float f10 = Float.NaN;
            float f11 = 0.0f;
            while (it.hasNext()) {
                C0428o next = it.next();
                C2945c c2945c2 = next.f2392c;
                if (c2945c2 != null) {
                    float f12 = next.f2394g;
                    if (f12 < f9) {
                        c2945c = c2945c2;
                        f11 = f12;
                    } else if (Float.isNaN(f10)) {
                        f10 = next.f2394g;
                    }
                }
            }
            if (c2945c != null) {
                if (Float.isNaN(f10)) {
                    f10 = 1.0f;
                }
                d8 = (((float) c2945c.mo15124a((f9 - f11) / r17)) * (f10 - f11)) + f11;
            }
            this.f2374k[0].mo15105d(d8, this.f2382s);
            float f13 = f8;
            int i7 = i6;
            this.f2370g.m2351f(d8, this.f2381r, this.f2382s, fArr, 0);
            if (i7 > 0) {
                c6 = 0;
                f6 = (float) (f13 + Math.hypot(d7 - fArr[1], d6 - fArr[0]));
            } else {
                c6 = 0;
                f6 = f13;
            }
            d6 = fArr[c6];
            i6 = i7 + 1;
            f8 = f6;
            d7 = fArr[1];
        }
        return f8;
    }

    /* renamed from: w */
    private void m2313w(C0428o c0428o) {
        if (Collections.binarySearch(this.f2388y, c0428o) == 0) {
            Log.e("MotionController", " KeyPath position \"" + c0428o.f2395h + "\" outside of range");
        }
        this.f2388y.add((-r0) - 1, c0428o);
    }

    /* renamed from: y */
    private void m2314y(C0428o c0428o) {
        c0428o.m2361p((int) this.f2365b.getX(), (int) this.f2365b.getY(), this.f2365b.getWidth(), this.f2365b.getHeight());
    }

    /* renamed from: A */
    void m2315A(Rect rect, Rect rect2, int i6, int i7, int i8) {
        int i9;
        int width;
        int i10;
        int i11;
        int i12;
        if (i6 != 1) {
            if (i6 == 2) {
                i10 = rect.left + rect.right;
                i11 = rect.top;
                i12 = rect.bottom;
            } else if (i6 == 3) {
                i9 = rect.left + rect.right;
                width = ((rect.height() / 2) + rect.top) - (i9 / 2);
            } else {
                if (i6 != 4) {
                    return;
                }
                i10 = rect.left + rect.right;
                i11 = rect.bottom;
                i12 = rect.top;
            }
            rect2.left = i7 - (((i11 + i12) + rect.width()) / 2);
            rect2.top = (i10 - rect.height()) / 2;
            rect2.right = rect2.left + rect.width();
            rect2.bottom = rect2.top + rect.height();
        }
        i9 = rect.left + rect.right;
        width = ((rect.top + rect.bottom) - rect.width()) / 2;
        rect2.left = width;
        rect2.top = i8 - ((i9 + rect.height()) / 2);
        rect2.right = rect2.left + rect.width();
        rect2.bottom = rect2.top + rect.height();
    }

    /* renamed from: B */
    void m2316B(View view) {
        C0428o c0428o = this.f2370g;
        c0428o.f2394g = 0.0f;
        c0428o.f2395h = 0.0f;
        this.f2363L = true;
        c0428o.m2361p(view.getX(), view.getY(), view.getWidth(), view.getHeight());
        this.f2371h.m2361p(view.getX(), view.getY(), view.getWidth(), view.getHeight());
        this.f2372i.m2309j(view);
        this.f2373j.m2309j(view);
    }

    /* renamed from: C */
    void m2317C(Rect rect, C0448b c0448b, int i6, int i7) {
        int i8 = c0448b.f2835d;
        if (i8 != 0) {
            m2315A(rect, this.f2364a, i8, i6, i7);
            rect = this.f2364a;
        }
        C0428o c0428o = this.f2371h;
        c0428o.f2394g = 1.0f;
        c0428o.f2395h = 1.0f;
        m2314y(c0428o);
        this.f2371h.m2361p(rect.left, rect.top, rect.width(), rect.height());
        this.f2371h.m2347a(c0448b.m2647y(this.f2366c));
        this.f2373j.m2308i(rect, c0448b, i8, this.f2366c);
    }

    /* renamed from: D */
    public void m2318D(int i6) {
        this.f2357F = i6;
    }

    /* renamed from: E */
    void m2319E(View view) {
        C0428o c0428o = this.f2370g;
        c0428o.f2394g = 0.0f;
        c0428o.f2395h = 0.0f;
        c0428o.m2361p(view.getX(), view.getY(), view.getWidth(), view.getHeight());
        this.f2372i.m2309j(view);
    }

    /* renamed from: F */
    void m2320F(Rect rect, C0448b c0448b, int i6, int i7) {
        int i8 = c0448b.f2835d;
        if (i8 != 0) {
            m2315A(rect, this.f2364a, i8, i6, i7);
        }
        C0428o c0428o = this.f2370g;
        c0428o.f2394g = 0.0f;
        c0428o.f2395h = 0.0f;
        m2314y(c0428o);
        this.f2370g.m2361p(rect.left, rect.top, rect.width(), rect.height());
        C0448b.a m2647y = c0448b.m2647y(this.f2366c);
        this.f2370g.m2347a(m2647y);
        this.f2376m = m2647y.f2842d.f2936g;
        this.f2372i.m2308i(rect, c0448b, i8, this.f2366c);
        this.f2358G = m2647y.f2844f.f2958i;
        C0448b.c cVar = m2647y.f2842d;
        this.f2360I = cVar.f2940k;
        this.f2361J = cVar.f2939j;
        Context context = this.f2365b.getContext();
        C0448b.c cVar2 = m2647y.f2842d;
        this.f2362K = m2311p(context, cVar2.f2942m, cVar2.f2941l, cVar2.f2943n);
    }

    /* renamed from: G */
    public void m2321G(C3273e c3273e, View view, int i6, int i7, int i8) {
        int m16543a;
        C0428o c0428o = this.f2370g;
        c0428o.f2394g = 0.0f;
        c0428o.f2395h = 0.0f;
        Rect rect = new Rect();
        if (i6 != 1) {
            if (i6 == 2) {
                int i9 = c3273e.f14082b + c3273e.f14084d;
                rect.left = i8 - (((c3273e.f14083c + c3273e.f14085e) + c3273e.m16544b()) / 2);
                m16543a = (i9 - c3273e.m16543a()) / 2;
            }
            this.f2370g.m2361p(rect.left, rect.top, rect.width(), rect.height());
            this.f2372i.m2307h(rect, view, i6, c3273e.f14081a);
        }
        int i10 = c3273e.f14082b + c3273e.f14084d;
        rect.left = ((c3273e.f14083c + c3273e.f14085e) - c3273e.m16544b()) / 2;
        m16543a = i7 - ((i10 + c3273e.m16543a()) / 2);
        rect.top = m16543a;
        rect.right = rect.left + c3273e.m16544b();
        rect.bottom = rect.top + c3273e.m16543a();
        this.f2370g.m2361p(rect.left, rect.top, rect.width(), rect.height());
        this.f2372i.m2307h(rect, view, i6, c3273e.f14081a);
    }

    /* renamed from: H */
    public void m2322H(View view) {
        this.f2365b = view;
        this.f2366c = view.getId();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.LayoutParams) {
            this.f2368e = ((ConstraintLayout.LayoutParams) layoutParams).m2586a();
        }
    }

    /* renamed from: I */
    public void m2323I(int i6, int i7, float f6, long j6) {
        ArrayList arrayList;
        String[] strArr;
        ConstraintAttribute constraintAttribute;
        AbstractC3274f m16546h;
        ConstraintAttribute constraintAttribute2;
        Integer num;
        AbstractC3272d m16539g;
        ConstraintAttribute constraintAttribute3;
        new HashSet();
        HashSet<String> hashSet = new HashSet<>();
        HashSet<String> hashSet2 = new HashSet<>();
        HashSet<String> hashSet3 = new HashSet<>();
        HashMap<String, Integer> hashMap = new HashMap<>();
        int i8 = this.f2357F;
        if (i8 != AbstractC0417d.f2220f) {
            this.f2370g.f2402o = i8;
        }
        this.f2372i.m2305f(this.f2373j, hashSet2);
        ArrayList<AbstractC0417d> arrayList2 = this.f2352A;
        if (arrayList2 != null) {
            Iterator<AbstractC0417d> it = arrayList2.iterator();
            arrayList = null;
            while (it.hasNext()) {
                AbstractC0417d next = it.next();
                if (next instanceof C0421h) {
                    C0421h c0421h = (C0421h) next;
                    m2313w(new C0428o(i6, i7, c0421h, this.f2370g, this.f2371h));
                    int i9 = c0421h.f2280g;
                    if (i9 != AbstractC0417d.f2220f) {
                        this.f2369f = i9;
                    }
                } else if (next instanceof C0419f) {
                    next.mo2155d(hashSet3);
                } else if (next instanceof C0423j) {
                    next.mo2155d(hashSet);
                } else if (next instanceof C0424k) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add((C0424k) next);
                } else {
                    next.mo2159h(hashMap);
                    next.mo2155d(hashSet2);
                }
            }
        } else {
            arrayList = null;
        }
        char c6 = 0;
        if (arrayList != null) {
            this.f2356E = (C0424k[]) arrayList.toArray(new C0424k[0]);
        }
        char c7 = 1;
        if (!hashSet2.isEmpty()) {
            this.f2354C = new HashMap<>();
            Iterator<String> it2 = hashSet2.iterator();
            while (it2.hasNext()) {
                String next2 = it2.next();
                if (next2.startsWith("CUSTOM,")) {
                    SparseArray sparseArray = new SparseArray();
                    String str = next2.split(",")[1];
                    Iterator<AbstractC0417d> it3 = this.f2352A.iterator();
                    while (it3.hasNext()) {
                        AbstractC0417d next3 = it3.next();
                        HashMap<String, ConstraintAttribute> hashMap2 = next3.f2225e;
                        if (hashMap2 != null && (constraintAttribute3 = hashMap2.get(str)) != null) {
                            sparseArray.append(next3.f2221a, constraintAttribute3);
                        }
                    }
                    m16539g = AbstractC3272d.m16538f(next2, sparseArray);
                } else {
                    m16539g = AbstractC3272d.m16539g(next2);
                }
                if (m16539g != null) {
                    m16539g.m15159d(next2);
                    this.f2354C.put(next2, m16539g);
                }
            }
            ArrayList<AbstractC0417d> arrayList3 = this.f2352A;
            if (arrayList3 != null) {
                Iterator<AbstractC0417d> it4 = arrayList3.iterator();
                while (it4.hasNext()) {
                    AbstractC0417d next4 = it4.next();
                    if (next4 instanceof C0418e) {
                        next4.mo2152a(this.f2354C);
                    }
                }
            }
            this.f2372i.m2301a(this.f2354C, 0);
            this.f2373j.m2301a(this.f2354C, 100);
            for (String str2 : this.f2354C.keySet()) {
                int intValue = (!hashMap.containsKey(str2) || (num = hashMap.get(str2)) == null) ? 0 : num.intValue();
                AbstractC3272d abstractC3272d = this.f2354C.get(str2);
                if (abstractC3272d != null) {
                    abstractC3272d.mo15160e(intValue);
                }
            }
        }
        if (!hashSet.isEmpty()) {
            if (this.f2353B == null) {
                this.f2353B = new HashMap<>();
            }
            Iterator<String> it5 = hashSet.iterator();
            while (it5.hasNext()) {
                String next5 = it5.next();
                if (!this.f2353B.containsKey(next5)) {
                    if (next5.startsWith("CUSTOM,")) {
                        SparseArray sparseArray2 = new SparseArray();
                        String str3 = next5.split(",")[1];
                        Iterator<AbstractC0417d> it6 = this.f2352A.iterator();
                        while (it6.hasNext()) {
                            AbstractC0417d next6 = it6.next();
                            HashMap<String, ConstraintAttribute> hashMap3 = next6.f2225e;
                            if (hashMap3 != null && (constraintAttribute2 = hashMap3.get(str3)) != null) {
                                sparseArray2.append(next6.f2221a, constraintAttribute2);
                            }
                        }
                        m16546h = AbstractC3274f.m16545g(next5, sparseArray2);
                    } else {
                        m16546h = AbstractC3274f.m16546h(next5, j6);
                    }
                    if (m16546h != null) {
                        m16546h.m15176d(next5);
                        this.f2353B.put(next5, m16546h);
                    }
                }
            }
            ArrayList<AbstractC0417d> arrayList4 = this.f2352A;
            if (arrayList4 != null) {
                Iterator<AbstractC0417d> it7 = arrayList4.iterator();
                while (it7.hasNext()) {
                    AbstractC0417d next7 = it7.next();
                    if (next7 instanceof C0423j) {
                        ((C0423j) next7).m2281U(this.f2353B);
                    }
                }
            }
            for (String str4 : this.f2353B.keySet()) {
                this.f2353B.get(str4).mo15177e(hashMap.containsKey(str4) ? hashMap.get(str4).intValue() : 0);
            }
        }
        int i10 = 2;
        int size = this.f2388y.size() + 2;
        C0428o[] c0428oArr = new C0428o[size];
        c0428oArr[0] = this.f2370g;
        c0428oArr[size - 1] = this.f2371h;
        if (this.f2388y.size() > 0 && this.f2369f == -1) {
            this.f2369f = 0;
        }
        Iterator<C0428o> it8 = this.f2388y.iterator();
        int i11 = 1;
        while (it8.hasNext()) {
            c0428oArr[i11] = it8.next();
            i11++;
        }
        HashSet hashSet4 = new HashSet();
        for (String str5 : this.f2371h.f2406s.keySet()) {
            if (this.f2370g.f2406s.containsKey(str5)) {
                if (!hashSet2.contains("CUSTOM," + str5)) {
                    hashSet4.add(str5);
                }
            }
        }
        String[] strArr2 = (String[]) hashSet4.toArray(new String[0]);
        this.f2384u = strArr2;
        this.f2385v = new int[strArr2.length];
        int i12 = 0;
        while (true) {
            strArr = this.f2384u;
            if (i12 >= strArr.length) {
                break;
            }
            String str6 = strArr[i12];
            this.f2385v[i12] = 0;
            int i13 = 0;
            while (true) {
                if (i13 >= size) {
                    break;
                }
                if (c0428oArr[i13].f2406s.containsKey(str6) && (constraintAttribute = c0428oArr[i13].f2406s.get(str6)) != null) {
                    int[] iArr = this.f2385v;
                    iArr[i12] = iArr[i12] + constraintAttribute.m2553h();
                    break;
                }
                i13++;
            }
            i12++;
        }
        boolean z5 = c0428oArr[0].f2402o != AbstractC0417d.f2220f;
        int length = 18 + strArr.length;
        boolean[] zArr = new boolean[length];
        for (int i14 = 1; i14 < size; i14++) {
            c0428oArr[i14].m2349d(c0428oArr[i14 - 1], zArr, this.f2384u, z5);
        }
        int i15 = 0;
        for (int i16 = 1; i16 < length; i16++) {
            if (zArr[i16]) {
                i15++;
            }
        }
        this.f2381r = new int[i15];
        int max = Math.max(2, i15);
        this.f2382s = new double[max];
        this.f2383t = new double[max];
        int i17 = 0;
        for (int i18 = 1; i18 < length; i18++) {
            if (zArr[i18]) {
                this.f2381r[i17] = i18;
                i17++;
            }
        }
        double[][] dArr = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, this.f2381r.length);
        double[] dArr2 = new double[size];
        for (int i19 = 0; i19 < size; i19++) {
            c0428oArr[i19].m2350e(dArr[i19], this.f2381r);
            dArr2[i19] = c0428oArr[i19].f2394g;
        }
        int i20 = 0;
        while (true) {
            int[] iArr2 = this.f2381r;
            if (i20 >= iArr2.length) {
                break;
            }
            if (iArr2[i20] < C0428o.f2391x.length) {
                String str7 = C0428o.f2391x[this.f2381r[i20]] + " [";
                for (int i21 = 0; i21 < size; i21++) {
                    str7 = str7 + dArr[i21][i20];
                }
            }
            i20++;
        }
        this.f2374k = new AbstractC2944b[this.f2384u.length + 1];
        int i22 = 0;
        while (true) {
            String[] strArr3 = this.f2384u;
            if (i22 >= strArr3.length) {
                break;
            }
            String str8 = strArr3[i22];
            int i23 = 0;
            double[] dArr3 = null;
            int i24 = 0;
            double[][] dArr4 = null;
            while (i23 < size) {
                if (c0428oArr[i23].m2356k(str8)) {
                    if (dArr4 == null) {
                        dArr3 = new double[size];
                        int[] iArr3 = new int[i10];
                        iArr3[c7] = c0428oArr[i23].m2354i(str8);
                        iArr3[c6] = size;
                        dArr4 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, iArr3);
                    }
                    C0428o c0428o = c0428oArr[i23];
                    dArr3[i24] = c0428o.f2394g;
                    c0428o.m2353h(str8, dArr4[i24], 0);
                    i24++;
                }
                i23++;
                i10 = 2;
                c6 = 0;
                c7 = 1;
            }
            i22++;
            this.f2374k[i22] = AbstractC2944b.m15121a(this.f2369f, Arrays.copyOf(dArr3, i24), (double[][]) Arrays.copyOf(dArr4, i24));
            i10 = 2;
            c6 = 0;
            c7 = 1;
        }
        this.f2374k[0] = AbstractC2944b.m15121a(this.f2369f, dArr2, dArr);
        if (c0428oArr[0].f2402o != AbstractC0417d.f2220f) {
            int[] iArr4 = new int[size];
            double[] dArr5 = new double[size];
            double[][] dArr6 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, 2);
            for (int i25 = 0; i25 < size; i25++) {
                iArr4[i25] = c0428oArr[i25].f2402o;
                dArr5[i25] = r8.f2394g;
                double[] dArr7 = dArr6[i25];
                dArr7[0] = r8.f2396i;
                dArr7[1] = r8.f2397j;
            }
            this.f2375l = AbstractC2944b.m15122b(iArr4, dArr5, dArr6);
        }
        this.f2355D = new HashMap<>();
        if (this.f2352A != null) {
            Iterator<String> it9 = hashSet3.iterator();
            float f7 = Float.NaN;
            while (it9.hasNext()) {
                String next8 = it9.next();
                AbstractC3271c m16535i = AbstractC3271c.m16535i(next8);
                if (m16535i != null) {
                    if (m16535i.m15137h() && Float.isNaN(f7)) {
                        f7 = m2312s();
                    }
                    m16535i.m15135f(next8);
                    this.f2355D.put(next8, m16535i);
                }
            }
            Iterator<AbstractC0417d> it10 = this.f2352A.iterator();
            while (it10.hasNext()) {
                AbstractC0417d next9 = it10.next();
                if (next9 instanceof C0419f) {
                    ((C0419f) next9).m2235Y(this.f2355D);
                }
            }
            Iterator<AbstractC3271c> it11 = this.f2355D.values().iterator();
            while (it11.hasNext()) {
                it11.next().m15136g(f7);
            }
        }
    }

    /* renamed from: J */
    public void m2324J(C0426m c0426m) {
        this.f2370g.m2364s(c0426m, c0426m.f2370g);
        this.f2371h.m2364s(c0426m, c0426m.f2371h);
    }

    /* renamed from: a */
    public void m2325a(AbstractC0417d abstractC0417d) {
        this.f2352A.add(abstractC0417d);
    }

    /* renamed from: b */
    void m2326b(ArrayList<AbstractC0417d> arrayList) {
        this.f2352A.addAll(arrayList);
    }

    /* renamed from: c */
    int m2327c(float[] fArr, int[] iArr) {
        if (fArr == null) {
            return 0;
        }
        double[] mo15109h = this.f2374k[0].mo15109h();
        if (iArr != null) {
            Iterator<C0428o> it = this.f2388y.iterator();
            int i6 = 0;
            while (it.hasNext()) {
                iArr[i6] = it.next().f2407t;
                i6++;
            }
        }
        int i7 = 0;
        for (int i8 = 0; i8 < mo15109h.length; i8++) {
            this.f2374k[0].mo15105d(mo15109h[i8], this.f2382s);
            this.f2370g.m2351f(mo15109h[i8], this.f2381r, this.f2382s, fArr, i7);
            i7 += 2;
        }
        return i7 / 2;
    }

    /* renamed from: d */
    void m2328d(float[] fArr, int i6) {
        double d6;
        float f6 = 1.0f;
        float f7 = 1.0f / (i6 - 1);
        HashMap<String, AbstractC3272d> hashMap = this.f2354C;
        AbstractC3272d abstractC3272d = hashMap == null ? null : hashMap.get("translationX");
        HashMap<String, AbstractC3272d> hashMap2 = this.f2354C;
        AbstractC3272d abstractC3272d2 = hashMap2 == null ? null : hashMap2.get("translationY");
        HashMap<String, AbstractC3271c> hashMap3 = this.f2355D;
        AbstractC3271c abstractC3271c = hashMap3 == null ? null : hashMap3.get("translationX");
        HashMap<String, AbstractC3271c> hashMap4 = this.f2355D;
        AbstractC3271c abstractC3271c2 = hashMap4 != null ? hashMap4.get("translationY") : null;
        int i7 = 0;
        while (i7 < i6) {
            float f8 = i7 * f7;
            float f9 = this.f2378o;
            float f10 = 0.0f;
            if (f9 != f6) {
                float f11 = this.f2377n;
                if (f8 < f11) {
                    f8 = 0.0f;
                }
                if (f8 > f11 && f8 < 1.0d) {
                    f8 = Math.min((f8 - f11) * f9, f6);
                }
            }
            float f12 = f8;
            double d7 = f12;
            C2945c c2945c = this.f2370g.f2392c;
            Iterator<C0428o> it = this.f2388y.iterator();
            float f13 = Float.NaN;
            while (it.hasNext()) {
                C0428o next = it.next();
                C2945c c2945c2 = next.f2392c;
                double d8 = d7;
                if (c2945c2 != null) {
                    float f14 = next.f2394g;
                    if (f14 < f12) {
                        f10 = f14;
                        c2945c = c2945c2;
                    } else if (Float.isNaN(f13)) {
                        f13 = next.f2394g;
                    }
                }
                d7 = d8;
            }
            double d9 = d7;
            if (c2945c != null) {
                if (Float.isNaN(f13)) {
                    f13 = 1.0f;
                }
                d6 = (((float) c2945c.mo15124a((f12 - f10) / r16)) * (f13 - f10)) + f10;
            } else {
                d6 = d9;
            }
            this.f2374k[0].mo15105d(d6, this.f2382s);
            AbstractC2944b abstractC2944b = this.f2375l;
            if (abstractC2944b != null) {
                double[] dArr = this.f2382s;
                if (dArr.length > 0) {
                    abstractC2944b.mo15105d(d6, dArr);
                }
            }
            int i8 = i7 * 2;
            int i9 = i7;
            this.f2370g.m2351f(d6, this.f2381r, this.f2382s, fArr, i8);
            if (abstractC3271c != null) {
                fArr[i8] = fArr[i8] + abstractC3271c.m15130a(f12);
            } else if (abstractC3272d != null) {
                fArr[i8] = fArr[i8] + abstractC3272d.m15156a(f12);
            }
            if (abstractC3271c2 != null) {
                int i10 = i8 + 1;
                fArr[i10] = fArr[i10] + abstractC3271c2.m15130a(f12);
            } else if (abstractC3272d2 != null) {
                int i11 = i8 + 1;
                fArr[i11] = fArr[i11] + abstractC3272d2.m15156a(f12);
            }
            i7 = i9 + 1;
            f6 = 1.0f;
        }
    }

    /* renamed from: e */
    void m2329e(float f6, float[] fArr, int i6) {
        this.f2374k[0].mo15105d(m2310g(f6, null), this.f2382s);
        this.f2370g.m2355j(this.f2381r, this.f2382s, fArr, i6);
    }

    /* renamed from: f */
    void m2330f(boolean z5) {
        if (!"button".equals(C0414a.m2147d(this.f2365b)) || this.f2356E == null) {
            return;
        }
        int i6 = 0;
        while (true) {
            C0424k[] c0424kArr = this.f2356E;
            if (i6 >= c0424kArr.length) {
                return;
            }
            c0424kArr[i6].m2298y(z5 ? -100.0f : 100.0f, this.f2365b);
            i6++;
        }
    }

    /* renamed from: h */
    public int m2331h() {
        return this.f2370g.f2403p;
    }

    /* renamed from: i */
    public void m2332i(double d6, float[] fArr, float[] fArr2) {
        double[] dArr = new double[4];
        double[] dArr2 = new double[4];
        this.f2374k[0].mo15105d(d6, dArr);
        this.f2374k[0].mo15108g(d6, dArr2);
        Arrays.fill(fArr2, 0.0f);
        this.f2370g.m2352g(d6, this.f2381r, dArr, fArr, dArr2, fArr2);
    }

    /* renamed from: j */
    public float m2333j() {
        return this.f2379p;
    }

    /* renamed from: k */
    public float m2334k() {
        return this.f2380q;
    }

    /* renamed from: l */
    void m2335l(float f6, float f7, float f8, float[] fArr) {
        double[] dArr;
        float m2310g = m2310g(f6, this.f2389z);
        AbstractC2944b[] abstractC2944bArr = this.f2374k;
        int i6 = 0;
        if (abstractC2944bArr == null) {
            C0428o c0428o = this.f2371h;
            float f9 = c0428o.f2396i;
            C0428o c0428o2 = this.f2370g;
            float f10 = f9 - c0428o2.f2396i;
            float f11 = c0428o.f2397j - c0428o2.f2397j;
            float f12 = (c0428o.f2398k - c0428o2.f2398k) + f10;
            float f13 = (c0428o.f2399l - c0428o2.f2399l) + f11;
            fArr[0] = (f10 * (1.0f - f7)) + (f12 * f7);
            fArr[1] = (f11 * (1.0f - f8)) + (f13 * f8);
            return;
        }
        double d6 = m2310g;
        abstractC2944bArr[0].mo15108g(d6, this.f2383t);
        this.f2374k[0].mo15105d(d6, this.f2382s);
        float f14 = this.f2389z[0];
        while (true) {
            dArr = this.f2383t;
            if (i6 >= dArr.length) {
                break;
            }
            dArr[i6] = dArr[i6] * f14;
            i6++;
        }
        AbstractC2944b abstractC2944b = this.f2375l;
        if (abstractC2944b == null) {
            this.f2370g.m2362q(f7, f8, fArr, this.f2381r, dArr, this.f2382s);
            return;
        }
        double[] dArr2 = this.f2382s;
        if (dArr2.length > 0) {
            abstractC2944b.mo15105d(d6, dArr2);
            this.f2375l.mo15108g(d6, this.f2383t);
            this.f2370g.m2362q(f7, f8, fArr, this.f2381r, this.f2383t, this.f2382s);
        }
    }

    /* renamed from: m */
    public int m2336m() {
        int i6 = this.f2370g.f2393f;
        Iterator<C0428o> it = this.f2388y.iterator();
        while (it.hasNext()) {
            i6 = Math.max(i6, it.next().f2393f);
        }
        return Math.max(i6, this.f2371h.f2393f);
    }

    /* renamed from: n */
    public float m2337n() {
        return this.f2371h.f2396i;
    }

    /* renamed from: o */
    public float m2338o() {
        return this.f2371h.f2397j;
    }

    /* renamed from: q */
    C0428o m2339q(int i6) {
        return this.f2388y.get(i6);
    }

    /* renamed from: r */
    void m2340r(float f6, int i6, int i7, float f7, float f8, float[] fArr) {
        float m2310g = m2310g(f6, this.f2389z);
        HashMap<String, AbstractC3272d> hashMap = this.f2354C;
        AbstractC3272d abstractC3272d = hashMap == null ? null : hashMap.get("translationX");
        HashMap<String, AbstractC3272d> hashMap2 = this.f2354C;
        AbstractC3272d abstractC3272d2 = hashMap2 == null ? null : hashMap2.get("translationY");
        HashMap<String, AbstractC3272d> hashMap3 = this.f2354C;
        AbstractC3272d abstractC3272d3 = hashMap3 == null ? null : hashMap3.get("rotation");
        HashMap<String, AbstractC3272d> hashMap4 = this.f2354C;
        AbstractC3272d abstractC3272d4 = hashMap4 == null ? null : hashMap4.get("scaleX");
        HashMap<String, AbstractC3272d> hashMap5 = this.f2354C;
        AbstractC3272d abstractC3272d5 = hashMap5 == null ? null : hashMap5.get("scaleY");
        HashMap<String, AbstractC3271c> hashMap6 = this.f2355D;
        AbstractC3271c abstractC3271c = hashMap6 == null ? null : hashMap6.get("translationX");
        HashMap<String, AbstractC3271c> hashMap7 = this.f2355D;
        AbstractC3271c abstractC3271c2 = hashMap7 == null ? null : hashMap7.get("translationY");
        HashMap<String, AbstractC3271c> hashMap8 = this.f2355D;
        AbstractC3271c abstractC3271c3 = hashMap8 == null ? null : hashMap8.get("rotation");
        HashMap<String, AbstractC3271c> hashMap9 = this.f2355D;
        AbstractC3271c abstractC3271c4 = hashMap9 == null ? null : hashMap9.get("scaleX");
        HashMap<String, AbstractC3271c> hashMap10 = this.f2355D;
        AbstractC3271c abstractC3271c5 = hashMap10 != null ? hashMap10.get("scaleY") : null;
        C2958p c2958p = new C2958p();
        c2958p.m15182b();
        c2958p.m15184d(abstractC3272d3, m2310g);
        c2958p.m15188h(abstractC3272d, abstractC3272d2, m2310g);
        c2958p.m15186f(abstractC3272d4, abstractC3272d5, m2310g);
        c2958p.m15183c(abstractC3271c3, m2310g);
        c2958p.m15187g(abstractC3271c, abstractC3271c2, m2310g);
        c2958p.m15185e(abstractC3271c4, abstractC3271c5, m2310g);
        AbstractC2944b abstractC2944b = this.f2375l;
        if (abstractC2944b != null) {
            double[] dArr = this.f2382s;
            if (dArr.length > 0) {
                double d6 = m2310g;
                abstractC2944b.mo15105d(d6, dArr);
                this.f2375l.mo15108g(d6, this.f2383t);
                this.f2370g.m2362q(f7, f8, fArr, this.f2381r, this.f2383t, this.f2382s);
            }
            c2958p.m15181a(f7, f8, i6, i7, fArr);
            return;
        }
        int i8 = 0;
        if (this.f2374k == null) {
            C0428o c0428o = this.f2371h;
            float f9 = c0428o.f2396i;
            C0428o c0428o2 = this.f2370g;
            float f10 = f9 - c0428o2.f2396i;
            AbstractC3271c abstractC3271c6 = abstractC3271c5;
            float f11 = c0428o.f2397j - c0428o2.f2397j;
            AbstractC3271c abstractC3271c7 = abstractC3271c4;
            float f12 = (c0428o.f2398k - c0428o2.f2398k) + f10;
            float f13 = (c0428o.f2399l - c0428o2.f2399l) + f11;
            fArr[0] = (f10 * (1.0f - f7)) + (f12 * f7);
            fArr[1] = (f11 * (1.0f - f8)) + (f13 * f8);
            c2958p.m15182b();
            c2958p.m15184d(abstractC3272d3, m2310g);
            c2958p.m15188h(abstractC3272d, abstractC3272d2, m2310g);
            c2958p.m15186f(abstractC3272d4, abstractC3272d5, m2310g);
            c2958p.m15183c(abstractC3271c3, m2310g);
            c2958p.m15187g(abstractC3271c, abstractC3271c2, m2310g);
            c2958p.m15185e(abstractC3271c7, abstractC3271c6, m2310g);
            c2958p.m15181a(f7, f8, i6, i7, fArr);
            return;
        }
        double m2310g2 = m2310g(m2310g, this.f2389z);
        this.f2374k[0].mo15108g(m2310g2, this.f2383t);
        this.f2374k[0].mo15105d(m2310g2, this.f2382s);
        float f14 = this.f2389z[0];
        while (true) {
            double[] dArr2 = this.f2383t;
            if (i8 >= dArr2.length) {
                this.f2370g.m2362q(f7, f8, fArr, this.f2381r, dArr2, this.f2382s);
                c2958p.m15181a(f7, f8, i6, i7, fArr);
                return;
            } else {
                dArr2[i8] = dArr2[i8] * f14;
                i8++;
            }
        }
    }

    /* renamed from: t */
    public float m2341t() {
        return this.f2370g.f2396i;
    }

    public String toString() {
        return " start: x: " + this.f2370g.f2396i + " y: " + this.f2370g.f2397j + " end: x: " + this.f2371h.f2396i + " y: " + this.f2371h.f2397j;
    }

    /* renamed from: u */
    public float m2342u() {
        return this.f2370g.f2397j;
    }

    /* renamed from: v */
    public View m2343v() {
        return this.f2365b;
    }

    /* renamed from: x */
    boolean m2344x(View view, float f6, long j6, C2946d c2946d) {
        AbstractC3274f.d dVar;
        boolean z5;
        char c6;
        double d6;
        float m2310g = m2310g(f6, null);
        int i6 = this.f2360I;
        if (i6 != AbstractC0417d.f2220f) {
            float f7 = 1.0f / i6;
            float floor = ((float) Math.floor(m2310g / f7)) * f7;
            float f8 = (m2310g % f7) / f7;
            if (!Float.isNaN(this.f2361J)) {
                f8 = (f8 + this.f2361J) % 1.0f;
            }
            Interpolator interpolator = this.f2362K;
            m2310g = ((interpolator != null ? interpolator.getInterpolation(f8) : ((double) f8) > 0.5d ? 1.0f : 0.0f) * f7) + floor;
        }
        float f9 = m2310g;
        HashMap<String, AbstractC3272d> hashMap = this.f2354C;
        if (hashMap != null) {
            Iterator<AbstractC3272d> it = hashMap.values().iterator();
            while (it.hasNext()) {
                it.next().mo16540h(view, f9);
            }
        }
        HashMap<String, AbstractC3274f> hashMap2 = this.f2353B;
        if (hashMap2 != null) {
            AbstractC3274f.d dVar2 = null;
            boolean z6 = false;
            for (AbstractC3274f abstractC3274f : hashMap2.values()) {
                if (abstractC3274f instanceof AbstractC3274f.d) {
                    dVar2 = (AbstractC3274f.d) abstractC3274f;
                } else {
                    z6 |= abstractC3274f.mo16548i(view, f9, j6, c2946d);
                }
            }
            z5 = z6;
            dVar = dVar2;
        } else {
            dVar = null;
            z5 = false;
        }
        AbstractC2944b[] abstractC2944bArr = this.f2374k;
        if (abstractC2944bArr != null) {
            double d7 = f9;
            abstractC2944bArr[0].mo15105d(d7, this.f2382s);
            this.f2374k[0].mo15108g(d7, this.f2383t);
            AbstractC2944b abstractC2944b = this.f2375l;
            if (abstractC2944b != null) {
                double[] dArr = this.f2382s;
                if (dArr.length > 0) {
                    abstractC2944b.mo15105d(d7, dArr);
                    this.f2375l.mo15108g(d7, this.f2383t);
                }
            }
            if (this.f2363L) {
                d6 = d7;
            } else {
                d6 = d7;
                this.f2370g.m2363r(f9, view, this.f2381r, this.f2382s, this.f2383t, null, this.f2367d);
                this.f2367d = false;
            }
            if (this.f2358G != AbstractC0417d.f2220f) {
                if (this.f2359H == null) {
                    this.f2359H = ((View) view.getParent()).findViewById(this.f2358G);
                }
                if (this.f2359H != null) {
                    float top = (r1.getTop() + this.f2359H.getBottom()) / 2.0f;
                    float left = (this.f2359H.getLeft() + this.f2359H.getRight()) / 2.0f;
                    if (view.getRight() - view.getLeft() > 0 && view.getBottom() - view.getTop() > 0) {
                        view.setPivotX(left - view.getLeft());
                        view.setPivotY(top - view.getTop());
                    }
                }
            }
            HashMap<String, AbstractC3272d> hashMap3 = this.f2354C;
            if (hashMap3 != null) {
                for (AbstractC3272d abstractC3272d : hashMap3.values()) {
                    if (abstractC3272d instanceof AbstractC3272d.d) {
                        double[] dArr2 = this.f2383t;
                        if (dArr2.length > 1) {
                            ((AbstractC3272d.d) abstractC3272d).m16542i(view, f9, dArr2[0], dArr2[1]);
                        }
                    }
                }
            }
            if (dVar != null) {
                double[] dArr3 = this.f2383t;
                c6 = 1;
                z5 |= dVar.m16550j(view, c2946d, f9, j6, dArr3[0], dArr3[1]);
            } else {
                c6 = 1;
            }
            int i7 = 1;
            while (true) {
                AbstractC2944b[] abstractC2944bArr2 = this.f2374k;
                if (i7 >= abstractC2944bArr2.length) {
                    break;
                }
                abstractC2944bArr2[i7].mo15106e(d6, this.f2387x);
                C3269a.m16531b(this.f2370g.f2406s.get(this.f2384u[i7 - 1]), view, this.f2387x);
                i7++;
            }
            C0425l c0425l = this.f2372i;
            if (c0425l.f2331f == 0) {
                if (f9 > 0.0f) {
                    if (f9 >= 1.0f) {
                        c0425l = this.f2373j;
                    } else if (this.f2373j.f2332g != c0425l.f2332g) {
                        view.setVisibility(0);
                    }
                }
                view.setVisibility(c0425l.f2332g);
            }
            if (this.f2356E != null) {
                int i8 = 0;
                while (true) {
                    C0424k[] c0424kArr = this.f2356E;
                    if (i8 >= c0424kArr.length) {
                        break;
                    }
                    c0424kArr[i8].m2298y(f9, view);
                    i8++;
                }
            }
        } else {
            c6 = 1;
            C0428o c0428o = this.f2370g;
            float f10 = c0428o.f2396i;
            C0428o c0428o2 = this.f2371h;
            float f11 = f10 + ((c0428o2.f2396i - f10) * f9);
            float f12 = c0428o.f2397j;
            float f13 = f12 + ((c0428o2.f2397j - f12) * f9);
            float f14 = c0428o.f2398k;
            float f15 = c0428o2.f2398k;
            float f16 = c0428o.f2399l;
            float f17 = c0428o2.f2399l;
            float f18 = f11 + 0.5f;
            int i9 = (int) f18;
            float f19 = f13 + 0.5f;
            int i10 = (int) f19;
            int i11 = (int) (f18 + ((f15 - f14) * f9) + f14);
            int i12 = (int) (f19 + ((f17 - f16) * f9) + f16);
            int i13 = i11 - i9;
            int i14 = i12 - i10;
            if (f15 != f14 || f17 != f16 || this.f2367d) {
                view.measure(View.MeasureSpec.makeMeasureSpec(i13, 1073741824), View.MeasureSpec.makeMeasureSpec(i14, 1073741824));
                this.f2367d = false;
            }
            view.layout(i9, i10, i11, i12);
        }
        HashMap<String, AbstractC3271c> hashMap4 = this.f2355D;
        if (hashMap4 != null) {
            for (AbstractC3271c abstractC3271c : hashMap4.values()) {
                if (abstractC3271c instanceof AbstractC3271c.d) {
                    double[] dArr4 = this.f2383t;
                    ((AbstractC3271c.d) abstractC3271c).m16537k(view, f9, dArr4[0], dArr4[c6]);
                } else {
                    abstractC3271c.mo16536j(view, f9);
                }
            }
        }
        return z5;
    }

    /* renamed from: z */
    public void m2345z() {
        this.f2367d = true;
    }
}
