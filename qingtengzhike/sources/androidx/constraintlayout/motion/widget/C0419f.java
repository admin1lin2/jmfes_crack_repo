package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import androidx.constraintlayout.widget.C0451e;
import androidx.constraintlayout.widget.ConstraintAttribute;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import p113q.AbstractC3271c;
import p113q.AbstractC3272d;

/* renamed from: androidx.constraintlayout.motion.widget.f */
/* loaded from: classes.dex */
public class C0419f extends AbstractC0417d {

    /* renamed from: g */
    private String f2244g = null;

    /* renamed from: h */
    private int f2245h = 0;

    /* renamed from: i */
    private int f2246i = -1;

    /* renamed from: j */
    private String f2247j = null;

    /* renamed from: k */
    private float f2248k = Float.NaN;

    /* renamed from: l */
    private float f2249l = 0.0f;

    /* renamed from: m */
    private float f2250m = 0.0f;

    /* renamed from: n */
    private float f2251n = Float.NaN;

    /* renamed from: o */
    private int f2252o = -1;

    /* renamed from: p */
    private float f2253p = Float.NaN;

    /* renamed from: q */
    private float f2254q = Float.NaN;

    /* renamed from: r */
    private float f2255r = Float.NaN;

    /* renamed from: s */
    private float f2256s = Float.NaN;

    /* renamed from: t */
    private float f2257t = Float.NaN;

    /* renamed from: u */
    private float f2258u = Float.NaN;

    /* renamed from: v */
    private float f2259v = Float.NaN;

    /* renamed from: w */
    private float f2260w = Float.NaN;

    /* renamed from: x */
    private float f2261x = Float.NaN;

    /* renamed from: y */
    private float f2262y = Float.NaN;

    /* renamed from: z */
    private float f2263z = Float.NaN;

    /* renamed from: androidx.constraintlayout.motion.widget.f$a */
    private static class a {

        /* renamed from: a */
        private static SparseIntArray f2264a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f2264a = sparseIntArray;
            sparseIntArray.append(C0451e.KeyCycle_motionTarget, 1);
            f2264a.append(C0451e.KeyCycle_framePosition, 2);
            f2264a.append(C0451e.KeyCycle_transitionEasing, 3);
            f2264a.append(C0451e.KeyCycle_curveFit, 4);
            f2264a.append(C0451e.KeyCycle_waveShape, 5);
            f2264a.append(C0451e.KeyCycle_wavePeriod, 6);
            f2264a.append(C0451e.KeyCycle_waveOffset, 7);
            f2264a.append(C0451e.KeyCycle_waveVariesBy, 8);
            f2264a.append(C0451e.KeyCycle_android_alpha, 9);
            f2264a.append(C0451e.KeyCycle_android_elevation, 10);
            f2264a.append(C0451e.KeyCycle_android_rotation, 11);
            f2264a.append(C0451e.KeyCycle_android_rotationX, 12);
            f2264a.append(C0451e.KeyCycle_android_rotationY, 13);
            f2264a.append(C0451e.KeyCycle_transitionPathRotate, 14);
            f2264a.append(C0451e.KeyCycle_android_scaleX, 15);
            f2264a.append(C0451e.KeyCycle_android_scaleY, 16);
            f2264a.append(C0451e.KeyCycle_android_translationX, 17);
            f2264a.append(C0451e.KeyCycle_android_translationY, 18);
            f2264a.append(C0451e.KeyCycle_android_translationZ, 19);
            f2264a.append(C0451e.KeyCycle_motionProgress, 20);
            f2264a.append(C0451e.KeyCycle_wavePhase, 21);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public static void m2238b(C0419f c0419f, TypedArray typedArray) {
            int i6;
            int indexCount = typedArray.getIndexCount();
            for (int i7 = 0; i7 < indexCount; i7++) {
                int index = typedArray.getIndex(i7);
                switch (f2264a.get(index)) {
                    case 1:
                        if (MotionLayout.f2086g1) {
                            int resourceId = typedArray.getResourceId(index, c0419f.f2222b);
                            c0419f.f2222b = resourceId;
                            if (resourceId != -1) {
                                break;
                            }
                            c0419f.f2223c = typedArray.getString(index);
                            break;
                        } else {
                            if (typedArray.peekValue(index).type != 3) {
                                c0419f.f2222b = typedArray.getResourceId(index, c0419f.f2222b);
                                break;
                            }
                            c0419f.f2223c = typedArray.getString(index);
                        }
                    case 2:
                        c0419f.f2221a = typedArray.getInt(index, c0419f.f2221a);
                        break;
                    case 3:
                        c0419f.f2244g = typedArray.getString(index);
                        break;
                    case 4:
                        c0419f.f2245h = typedArray.getInteger(index, c0419f.f2245h);
                        break;
                    case 5:
                        if (typedArray.peekValue(index).type == 3) {
                            c0419f.f2247j = typedArray.getString(index);
                            i6 = 7;
                        } else {
                            i6 = typedArray.getInt(index, c0419f.f2246i);
                        }
                        c0419f.f2246i = i6;
                        break;
                    case 6:
                        c0419f.f2248k = typedArray.getFloat(index, c0419f.f2248k);
                        break;
                    case 7:
                        c0419f.f2249l = typedArray.peekValue(index).type == 5 ? typedArray.getDimension(index, c0419f.f2249l) : typedArray.getFloat(index, c0419f.f2249l);
                        break;
                    case 8:
                        c0419f.f2252o = typedArray.getInt(index, c0419f.f2252o);
                        break;
                    case 9:
                        c0419f.f2253p = typedArray.getFloat(index, c0419f.f2253p);
                        break;
                    case 10:
                        c0419f.f2254q = typedArray.getDimension(index, c0419f.f2254q);
                        break;
                    case 11:
                        c0419f.f2255r = typedArray.getFloat(index, c0419f.f2255r);
                        break;
                    case 12:
                        c0419f.f2257t = typedArray.getFloat(index, c0419f.f2257t);
                        break;
                    case 13:
                        c0419f.f2258u = typedArray.getFloat(index, c0419f.f2258u);
                        break;
                    case 14:
                        c0419f.f2256s = typedArray.getFloat(index, c0419f.f2256s);
                        break;
                    case 15:
                        c0419f.f2259v = typedArray.getFloat(index, c0419f.f2259v);
                        break;
                    case 16:
                        c0419f.f2260w = typedArray.getFloat(index, c0419f.f2260w);
                        break;
                    case 17:
                        c0419f.f2261x = typedArray.getDimension(index, c0419f.f2261x);
                        break;
                    case 18:
                        c0419f.f2262y = typedArray.getDimension(index, c0419f.f2262y);
                        break;
                    case 19:
                        c0419f.f2263z = typedArray.getDimension(index, c0419f.f2263z);
                        break;
                    case 20:
                        c0419f.f2251n = typedArray.getFloat(index, c0419f.f2251n);
                        break;
                    case 21:
                        c0419f.f2250m = typedArray.getFloat(index, c0419f.f2250m) / 360.0f;
                        break;
                    default:
                        Log.e("KeyCycle", "unused attribute 0x" + Integer.toHexString(index) + "   " + f2264a.get(index));
                        break;
                }
            }
        }
    }

    public C0419f() {
        this.f2224d = 4;
        this.f2225e = new HashMap<>();
    }

    /* renamed from: Y */
    public void m2235Y(HashMap<String, AbstractC3271c> hashMap) {
        AbstractC3271c abstractC3271c;
        AbstractC3271c abstractC3271c2;
        for (String str : hashMap.keySet()) {
            if (str.startsWith("CUSTOM")) {
                ConstraintAttribute constraintAttribute = this.f2225e.get(str.substring(7));
                if (constraintAttribute != null && constraintAttribute.m2549d() == ConstraintAttribute.AttributeType.FLOAT_TYPE && (abstractC3271c = hashMap.get(str)) != null) {
                    abstractC3271c.m15134e(this.f2221a, this.f2246i, this.f2247j, this.f2252o, this.f2248k, this.f2249l, this.f2250m, constraintAttribute.m2550e(), constraintAttribute);
                }
            } else {
                float m2236Z = m2236Z(str);
                if (!Float.isNaN(m2236Z) && (abstractC3271c2 = hashMap.get(str)) != null) {
                    abstractC3271c2.m15133d(this.f2221a, this.f2246i, this.f2247j, this.f2252o, this.f2248k, this.f2249l, this.f2250m, m2236Z);
                }
            }
        }
    }

    /* renamed from: Z */
    public float m2236Z(String str) {
        str.hashCode();
        switch (str) {
            case "rotationX":
                return this.f2257t;
            case "rotationY":
                return this.f2258u;
            case "translationX":
                return this.f2261x;
            case "translationY":
                return this.f2262y;
            case "translationZ":
                return this.f2263z;
            case "progress":
                return this.f2251n;
            case "scaleX":
                return this.f2259v;
            case "scaleY":
                return this.f2260w;
            case "rotation":
                return this.f2255r;
            case "elevation":
                return this.f2254q;
            case "transitionPathRotate":
                return this.f2256s;
            case "alpha":
                return this.f2253p;
            case "waveOffset":
                return this.f2249l;
            case "wavePhase":
                return this.f2250m;
            default:
                if (str.startsWith("CUSTOM")) {
                    return Float.NaN;
                }
                Log.v("WARNING! KeyCycle", "  UNKNOWN  " + str);
                return Float.NaN;
        }
    }

    @Override // androidx.constraintlayout.motion.widget.AbstractC0417d
    /* renamed from: a */
    public void mo2152a(HashMap<String, AbstractC3272d> hashMap) {
        int i6;
        float f6;
        C0414a.m2150g("KeyCycle", "add " + hashMap.size() + " values", 2);
        for (String str : hashMap.keySet()) {
            AbstractC3272d abstractC3272d = hashMap.get(str);
            if (abstractC3272d != null) {
                str.hashCode();
                switch (str) {
                    case "rotationX":
                        i6 = this.f2221a;
                        f6 = this.f2257t;
                        break;
                    case "rotationY":
                        i6 = this.f2221a;
                        f6 = this.f2258u;
                        break;
                    case "translationX":
                        i6 = this.f2221a;
                        f6 = this.f2261x;
                        break;
                    case "translationY":
                        i6 = this.f2221a;
                        f6 = this.f2262y;
                        break;
                    case "translationZ":
                        i6 = this.f2221a;
                        f6 = this.f2263z;
                        break;
                    case "progress":
                        i6 = this.f2221a;
                        f6 = this.f2251n;
                        break;
                    case "scaleX":
                        i6 = this.f2221a;
                        f6 = this.f2259v;
                        break;
                    case "scaleY":
                        i6 = this.f2221a;
                        f6 = this.f2260w;
                        break;
                    case "rotation":
                        i6 = this.f2221a;
                        f6 = this.f2255r;
                        break;
                    case "elevation":
                        i6 = this.f2221a;
                        f6 = this.f2254q;
                        break;
                    case "transitionPathRotate":
                        i6 = this.f2221a;
                        f6 = this.f2256s;
                        break;
                    case "alpha":
                        i6 = this.f2221a;
                        f6 = this.f2253p;
                        break;
                    case "waveOffset":
                        i6 = this.f2221a;
                        f6 = this.f2249l;
                        break;
                    case "wavePhase":
                        i6 = this.f2221a;
                        f6 = this.f2250m;
                        break;
                    default:
                        if (!str.startsWith("CUSTOM")) {
                            Log.v("WARNING KeyCycle", "  UNKNOWN  " + str);
                            break;
                        } else {
                            continue;
                        }
                }
                abstractC3272d.mo15158c(i6, f6);
            }
        }
    }

    @Override // androidx.constraintlayout.motion.widget.AbstractC0417d
    /* renamed from: b */
    public AbstractC0417d clone() {
        return new C0419f().mo2154c(this);
    }

    @Override // androidx.constraintlayout.motion.widget.AbstractC0417d
    /* renamed from: c */
    public AbstractC0417d mo2154c(AbstractC0417d abstractC0417d) {
        super.mo2154c(abstractC0417d);
        C0419f c0419f = (C0419f) abstractC0417d;
        this.f2244g = c0419f.f2244g;
        this.f2245h = c0419f.f2245h;
        this.f2246i = c0419f.f2246i;
        this.f2247j = c0419f.f2247j;
        this.f2248k = c0419f.f2248k;
        this.f2249l = c0419f.f2249l;
        this.f2250m = c0419f.f2250m;
        this.f2251n = c0419f.f2251n;
        this.f2252o = c0419f.f2252o;
        this.f2253p = c0419f.f2253p;
        this.f2254q = c0419f.f2254q;
        this.f2255r = c0419f.f2255r;
        this.f2256s = c0419f.f2256s;
        this.f2257t = c0419f.f2257t;
        this.f2258u = c0419f.f2258u;
        this.f2259v = c0419f.f2259v;
        this.f2260w = c0419f.f2260w;
        this.f2261x = c0419f.f2261x;
        this.f2262y = c0419f.f2262y;
        this.f2263z = c0419f.f2263z;
        return this;
    }

    @Override // androidx.constraintlayout.motion.widget.AbstractC0417d
    /* renamed from: d */
    public void mo2155d(HashSet<String> hashSet) {
        if (!Float.isNaN(this.f2253p)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.f2254q)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.f2255r)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.f2257t)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.f2258u)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.f2259v)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.f2260w)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.f2256s)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f2261x)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.f2262y)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.f2263z)) {
            hashSet.add("translationZ");
        }
        if (this.f2225e.size() > 0) {
            Iterator<String> it = this.f2225e.keySet().iterator();
            while (it.hasNext()) {
                hashSet.add("CUSTOM," + it.next());
            }
        }
    }

    @Override // androidx.constraintlayout.motion.widget.AbstractC0417d
    /* renamed from: e */
    public void mo2156e(Context context, AttributeSet attributeSet) {
        a.m2238b(this, context.obtainStyledAttributes(attributeSet, C0451e.KeyCycle));
    }
}
