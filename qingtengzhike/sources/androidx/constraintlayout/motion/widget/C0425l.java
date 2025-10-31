package androidx.constraintlayout.motion.widget;

import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import androidx.constraintlayout.widget.C0448b;
import androidx.constraintlayout.widget.ConstraintAttribute;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import p085m.C2945c;
import p113q.AbstractC3272d;

/* renamed from: androidx.constraintlayout.motion.widget.l */
/* loaded from: classes.dex */
class C0425l implements Comparable<C0425l> {

    /* renamed from: H */
    static String[] f2322H = {"position", "x", "y", "width", "height", "pathRotate"};

    /* renamed from: g */
    int f2332g;

    /* renamed from: t */
    private C2945c f2345t;

    /* renamed from: v */
    private float f2347v;

    /* renamed from: w */
    private float f2348w;

    /* renamed from: x */
    private float f2349x;

    /* renamed from: y */
    private float f2350y;

    /* renamed from: z */
    private float f2351z;

    /* renamed from: c */
    private float f2330c = 1.0f;

    /* renamed from: f */
    int f2331f = 0;

    /* renamed from: h */
    private boolean f2333h = false;

    /* renamed from: i */
    private float f2334i = 0.0f;

    /* renamed from: j */
    private float f2335j = 0.0f;

    /* renamed from: k */
    private float f2336k = 0.0f;

    /* renamed from: l */
    public float f2337l = 0.0f;

    /* renamed from: m */
    private float f2338m = 1.0f;

    /* renamed from: n */
    private float f2339n = 1.0f;

    /* renamed from: o */
    private float f2340o = Float.NaN;

    /* renamed from: p */
    private float f2341p = Float.NaN;

    /* renamed from: q */
    private float f2342q = 0.0f;

    /* renamed from: r */
    private float f2343r = 0.0f;

    /* renamed from: s */
    private float f2344s = 0.0f;

    /* renamed from: u */
    private int f2346u = 0;

    /* renamed from: A */
    private float f2323A = Float.NaN;

    /* renamed from: B */
    private float f2324B = Float.NaN;

    /* renamed from: C */
    private int f2325C = -1;

    /* renamed from: D */
    LinkedHashMap<String, ConstraintAttribute> f2326D = new LinkedHashMap<>();

    /* renamed from: E */
    int f2327E = 0;

    /* renamed from: F */
    double[] f2328F = new double[18];

    /* renamed from: G */
    double[] f2329G = new double[18];

    /* renamed from: e */
    private boolean m2300e(float f6, float f7) {
        return (Float.isNaN(f6) || Float.isNaN(f7)) ? Float.isNaN(f6) != Float.isNaN(f7) : Math.abs(f6 - f7) > 1.0E-6f;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* renamed from: a */
    public void m2301a(HashMap<String, AbstractC3272d> hashMap, int i6) {
        String str;
        for (String str2 : hashMap.keySet()) {
            AbstractC3272d abstractC3272d = hashMap.get(str2);
            str2.hashCode();
            char c6 = 65535;
            switch (str2.hashCode()) {
                case -1249320806:
                    if (str2.equals("rotationX")) {
                        c6 = 0;
                        break;
                    }
                    break;
                case -1249320805:
                    if (str2.equals("rotationY")) {
                        c6 = 1;
                        break;
                    }
                    break;
                case -1225497657:
                    if (str2.equals("translationX")) {
                        c6 = 2;
                        break;
                    }
                    break;
                case -1225497656:
                    if (str2.equals("translationY")) {
                        c6 = 3;
                        break;
                    }
                    break;
                case -1225497655:
                    if (str2.equals("translationZ")) {
                        c6 = 4;
                        break;
                    }
                    break;
                case -1001078227:
                    if (str2.equals("progress")) {
                        c6 = 5;
                        break;
                    }
                    break;
                case -908189618:
                    if (str2.equals("scaleX")) {
                        c6 = 6;
                        break;
                    }
                    break;
                case -908189617:
                    if (str2.equals("scaleY")) {
                        c6 = 7;
                        break;
                    }
                    break;
                case -760884510:
                    if (str2.equals("transformPivotX")) {
                        c6 = '\b';
                        break;
                    }
                    break;
                case -760884509:
                    if (str2.equals("transformPivotY")) {
                        c6 = '\t';
                        break;
                    }
                    break;
                case -40300674:
                    if (str2.equals("rotation")) {
                        c6 = '\n';
                        break;
                    }
                    break;
                case -4379043:
                    if (str2.equals("elevation")) {
                        c6 = 11;
                        break;
                    }
                    break;
                case 37232917:
                    if (str2.equals("transitionPathRotate")) {
                        c6 = '\f';
                        break;
                    }
                    break;
                case 92909918:
                    if (str2.equals("alpha")) {
                        c6 = '\r';
                        break;
                    }
                    break;
            }
            float f6 = 1.0f;
            float f7 = 0.0f;
            switch (c6) {
                case 0:
                    if (!Float.isNaN(this.f2336k)) {
                        f7 = this.f2336k;
                    }
                    abstractC3272d.mo15158c(i6, f7);
                    break;
                case 1:
                    if (!Float.isNaN(this.f2337l)) {
                        f7 = this.f2337l;
                    }
                    abstractC3272d.mo15158c(i6, f7);
                    break;
                case 2:
                    if (!Float.isNaN(this.f2342q)) {
                        f7 = this.f2342q;
                    }
                    abstractC3272d.mo15158c(i6, f7);
                    break;
                case 3:
                    if (!Float.isNaN(this.f2343r)) {
                        f7 = this.f2343r;
                    }
                    abstractC3272d.mo15158c(i6, f7);
                    break;
                case 4:
                    if (!Float.isNaN(this.f2344s)) {
                        f7 = this.f2344s;
                    }
                    abstractC3272d.mo15158c(i6, f7);
                    break;
                case 5:
                    if (!Float.isNaN(this.f2324B)) {
                        f7 = this.f2324B;
                    }
                    abstractC3272d.mo15158c(i6, f7);
                    break;
                case 6:
                    if (!Float.isNaN(this.f2338m)) {
                        f6 = this.f2338m;
                    }
                    abstractC3272d.mo15158c(i6, f6);
                    break;
                case 7:
                    if (!Float.isNaN(this.f2339n)) {
                        f6 = this.f2339n;
                    }
                    abstractC3272d.mo15158c(i6, f6);
                    break;
                case '\b':
                    if (!Float.isNaN(this.f2340o)) {
                        f7 = this.f2340o;
                    }
                    abstractC3272d.mo15158c(i6, f7);
                    break;
                case '\t':
                    if (!Float.isNaN(this.f2341p)) {
                        f7 = this.f2341p;
                    }
                    abstractC3272d.mo15158c(i6, f7);
                    break;
                case '\n':
                    if (!Float.isNaN(this.f2335j)) {
                        f7 = this.f2335j;
                    }
                    abstractC3272d.mo15158c(i6, f7);
                    break;
                case 11:
                    if (!Float.isNaN(this.f2334i)) {
                        f7 = this.f2334i;
                    }
                    abstractC3272d.mo15158c(i6, f7);
                    break;
                case '\f':
                    if (!Float.isNaN(this.f2323A)) {
                        f7 = this.f2323A;
                    }
                    abstractC3272d.mo15158c(i6, f7);
                    break;
                case '\r':
                    if (!Float.isNaN(this.f2330c)) {
                        f6 = this.f2330c;
                    }
                    abstractC3272d.mo15158c(i6, f6);
                    break;
                default:
                    if (str2.startsWith("CUSTOM")) {
                        String str3 = str2.split(",")[1];
                        if (!this.f2326D.containsKey(str3)) {
                            break;
                        } else {
                            ConstraintAttribute constraintAttribute = this.f2326D.get(str3);
                            if (abstractC3272d instanceof AbstractC3272d.b) {
                                ((AbstractC3272d.b) abstractC3272d).m16541i(i6, constraintAttribute);
                                break;
                            } else {
                                str = str2 + " ViewSpline not a CustomSet frame = " + i6 + ", value" + constraintAttribute.m2550e() + abstractC3272d;
                            }
                        }
                    } else {
                        str = "UNKNOWN spline " + str2;
                    }
                    Log.e("MotionPaths", str);
                    break;
            }
        }
    }

    /* renamed from: b */
    public void m2302b(View view) {
        this.f2332g = view.getVisibility();
        this.f2330c = view.getVisibility() != 0 ? 0.0f : view.getAlpha();
        this.f2333h = false;
        this.f2334i = view.getElevation();
        this.f2335j = view.getRotation();
        this.f2336k = view.getRotationX();
        this.f2337l = view.getRotationY();
        this.f2338m = view.getScaleX();
        this.f2339n = view.getScaleY();
        this.f2340o = view.getPivotX();
        this.f2341p = view.getPivotY();
        this.f2342q = view.getTranslationX();
        this.f2343r = view.getTranslationY();
        this.f2344s = view.getTranslationZ();
    }

    /* renamed from: c */
    public void m2303c(C0448b.a aVar) {
        C0448b.d dVar = aVar.f2841c;
        int i6 = dVar.f2946c;
        this.f2331f = i6;
        int i7 = dVar.f2945b;
        this.f2332g = i7;
        this.f2330c = (i7 == 0 || i6 != 0) ? dVar.f2947d : 0.0f;
        C0448b.e eVar = aVar.f2844f;
        this.f2333h = eVar.f2962m;
        this.f2334i = eVar.f2963n;
        this.f2335j = eVar.f2951b;
        this.f2336k = eVar.f2952c;
        this.f2337l = eVar.f2953d;
        this.f2338m = eVar.f2954e;
        this.f2339n = eVar.f2955f;
        this.f2340o = eVar.f2956g;
        this.f2341p = eVar.f2957h;
        this.f2342q = eVar.f2959j;
        this.f2343r = eVar.f2960k;
        this.f2344s = eVar.f2961l;
        this.f2345t = C2945c.m15123c(aVar.f2842d.f2933d);
        C0448b.c cVar = aVar.f2842d;
        this.f2323A = cVar.f2938i;
        this.f2346u = cVar.f2935f;
        this.f2325C = cVar.f2931b;
        this.f2324B = aVar.f2841c.f2948e;
        for (String str : aVar.f2845g.keySet()) {
            ConstraintAttribute constraintAttribute = aVar.f2845g.get(str);
            if (constraintAttribute.m2552g()) {
                this.f2326D.put(str, constraintAttribute);
            }
        }
    }

    @Override // java.lang.Comparable
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public int compareTo(C0425l c0425l) {
        return Float.compare(this.f2347v, c0425l.f2347v);
    }

    /* renamed from: f */
    void m2305f(C0425l c0425l, HashSet<String> hashSet) {
        if (m2300e(this.f2330c, c0425l.f2330c)) {
            hashSet.add("alpha");
        }
        if (m2300e(this.f2334i, c0425l.f2334i)) {
            hashSet.add("elevation");
        }
        int i6 = this.f2332g;
        int i7 = c0425l.f2332g;
        if (i6 != i7 && this.f2331f == 0 && (i6 == 0 || i7 == 0)) {
            hashSet.add("alpha");
        }
        if (m2300e(this.f2335j, c0425l.f2335j)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.f2323A) || !Float.isNaN(c0425l.f2323A)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f2324B) || !Float.isNaN(c0425l.f2324B)) {
            hashSet.add("progress");
        }
        if (m2300e(this.f2336k, c0425l.f2336k)) {
            hashSet.add("rotationX");
        }
        if (m2300e(this.f2337l, c0425l.f2337l)) {
            hashSet.add("rotationY");
        }
        if (m2300e(this.f2340o, c0425l.f2340o)) {
            hashSet.add("transformPivotX");
        }
        if (m2300e(this.f2341p, c0425l.f2341p)) {
            hashSet.add("transformPivotY");
        }
        if (m2300e(this.f2338m, c0425l.f2338m)) {
            hashSet.add("scaleX");
        }
        if (m2300e(this.f2339n, c0425l.f2339n)) {
            hashSet.add("scaleY");
        }
        if (m2300e(this.f2342q, c0425l.f2342q)) {
            hashSet.add("translationX");
        }
        if (m2300e(this.f2343r, c0425l.f2343r)) {
            hashSet.add("translationY");
        }
        if (m2300e(this.f2344s, c0425l.f2344s)) {
            hashSet.add("translationZ");
        }
    }

    /* renamed from: g */
    void m2306g(float f6, float f7, float f8, float f9) {
        this.f2348w = f6;
        this.f2349x = f7;
        this.f2350y = f8;
        this.f2351z = f9;
    }

    /* renamed from: h */
    public void m2307h(Rect rect, View view, int i6, float f6) {
        float f7;
        m2306g(rect.left, rect.top, rect.width(), rect.height());
        m2302b(view);
        this.f2340o = Float.NaN;
        this.f2341p = Float.NaN;
        if (i6 == 1) {
            f7 = f6 - 90.0f;
        } else if (i6 != 2) {
            return;
        } else {
            f7 = f6 + 90.0f;
        }
        this.f2335j = f7;
    }

    /* renamed from: i */
    public void m2308i(Rect rect, C0448b c0448b, int i6, int i7) {
        float f6;
        m2306g(rect.left, rect.top, rect.width(), rect.height());
        m2303c(c0448b.m2647y(i7));
        float f7 = 90.0f;
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 3) {
                    if (i6 != 4) {
                        return;
                    }
                }
            }
            f6 = this.f2335j + 90.0f;
            this.f2335j = f6;
            if (f6 > 180.0f) {
                f7 = 360.0f;
                this.f2335j = f6 - f7;
            }
            return;
        }
        f6 = this.f2335j;
        this.f2335j = f6 - f7;
    }

    /* renamed from: j */
    public void m2309j(View view) {
        m2306g(view.getX(), view.getY(), view.getWidth(), view.getHeight());
        m2302b(view);
    }
}
