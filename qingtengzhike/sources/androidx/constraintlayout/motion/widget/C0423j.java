package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import androidx.constraintlayout.widget.C0451e;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import p113q.AbstractC3272d;

/* renamed from: androidx.constraintlayout.motion.widget.j */
/* loaded from: classes.dex */
public class C0423j extends AbstractC0417d {

    /* renamed from: g */
    private String f2281g;

    /* renamed from: h */
    private int f2282h = -1;

    /* renamed from: i */
    private float f2283i = Float.NaN;

    /* renamed from: j */
    private float f2284j = Float.NaN;

    /* renamed from: k */
    private float f2285k = Float.NaN;

    /* renamed from: l */
    private float f2286l = Float.NaN;

    /* renamed from: m */
    private float f2287m = Float.NaN;

    /* renamed from: n */
    private float f2288n = Float.NaN;

    /* renamed from: o */
    private float f2289o = Float.NaN;

    /* renamed from: p */
    private float f2290p = Float.NaN;

    /* renamed from: q */
    private float f2291q = Float.NaN;

    /* renamed from: r */
    private float f2292r = Float.NaN;

    /* renamed from: s */
    private float f2293s = Float.NaN;

    /* renamed from: t */
    private float f2294t = Float.NaN;

    /* renamed from: u */
    private int f2295u = 0;

    /* renamed from: v */
    private String f2296v = null;

    /* renamed from: w */
    private float f2297w = Float.NaN;

    /* renamed from: x */
    private float f2298x = 0.0f;

    /* renamed from: androidx.constraintlayout.motion.widget.j$a */
    private static class a {

        /* renamed from: a */
        private static SparseIntArray f2299a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f2299a = sparseIntArray;
            sparseIntArray.append(C0451e.KeyTimeCycle_android_alpha, 1);
            f2299a.append(C0451e.KeyTimeCycle_android_elevation, 2);
            f2299a.append(C0451e.KeyTimeCycle_android_rotation, 4);
            f2299a.append(C0451e.KeyTimeCycle_android_rotationX, 5);
            f2299a.append(C0451e.KeyTimeCycle_android_rotationY, 6);
            f2299a.append(C0451e.KeyTimeCycle_android_scaleX, 7);
            f2299a.append(C0451e.KeyTimeCycle_transitionPathRotate, 8);
            f2299a.append(C0451e.KeyTimeCycle_transitionEasing, 9);
            f2299a.append(C0451e.KeyTimeCycle_motionTarget, 10);
            f2299a.append(C0451e.KeyTimeCycle_framePosition, 12);
            f2299a.append(C0451e.KeyTimeCycle_curveFit, 13);
            f2299a.append(C0451e.KeyTimeCycle_android_scaleY, 14);
            f2299a.append(C0451e.KeyTimeCycle_android_translationX, 15);
            f2299a.append(C0451e.KeyTimeCycle_android_translationY, 16);
            f2299a.append(C0451e.KeyTimeCycle_android_translationZ, 17);
            f2299a.append(C0451e.KeyTimeCycle_motionProgress, 18);
            f2299a.append(C0451e.KeyTimeCycle_wavePeriod, 20);
            f2299a.append(C0451e.KeyTimeCycle_waveOffset, 21);
            f2299a.append(C0451e.KeyTimeCycle_waveShape, 19);
        }

        /* renamed from: a */
        public static void m2282a(C0423j c0423j, TypedArray typedArray) {
            int i6;
            int indexCount = typedArray.getIndexCount();
            for (int i7 = 0; i7 < indexCount; i7++) {
                int index = typedArray.getIndex(i7);
                switch (f2299a.get(index)) {
                    case 1:
                        c0423j.f2283i = typedArray.getFloat(index, c0423j.f2283i);
                        break;
                    case 2:
                        c0423j.f2284j = typedArray.getDimension(index, c0423j.f2284j);
                        break;
                    case 3:
                    case 11:
                    default:
                        Log.e("KeyTimeCycle", "unused attribute 0x" + Integer.toHexString(index) + "   " + f2299a.get(index));
                        break;
                    case 4:
                        c0423j.f2285k = typedArray.getFloat(index, c0423j.f2285k);
                        break;
                    case 5:
                        c0423j.f2286l = typedArray.getFloat(index, c0423j.f2286l);
                        break;
                    case 6:
                        c0423j.f2287m = typedArray.getFloat(index, c0423j.f2287m);
                        break;
                    case 7:
                        c0423j.f2289o = typedArray.getFloat(index, c0423j.f2289o);
                        break;
                    case 8:
                        c0423j.f2288n = typedArray.getFloat(index, c0423j.f2288n);
                        break;
                    case 9:
                        c0423j.f2281g = typedArray.getString(index);
                        break;
                    case 10:
                        if (MotionLayout.f2086g1) {
                            int resourceId = typedArray.getResourceId(index, c0423j.f2222b);
                            c0423j.f2222b = resourceId;
                            if (resourceId != -1) {
                                break;
                            }
                            c0423j.f2223c = typedArray.getString(index);
                            break;
                        } else {
                            if (typedArray.peekValue(index).type != 3) {
                                c0423j.f2222b = typedArray.getResourceId(index, c0423j.f2222b);
                                break;
                            }
                            c0423j.f2223c = typedArray.getString(index);
                        }
                    case 12:
                        c0423j.f2221a = typedArray.getInt(index, c0423j.f2221a);
                        break;
                    case 13:
                        c0423j.f2282h = typedArray.getInteger(index, c0423j.f2282h);
                        break;
                    case 14:
                        c0423j.f2290p = typedArray.getFloat(index, c0423j.f2290p);
                        break;
                    case 15:
                        c0423j.f2291q = typedArray.getDimension(index, c0423j.f2291q);
                        break;
                    case 16:
                        c0423j.f2292r = typedArray.getDimension(index, c0423j.f2292r);
                        break;
                    case 17:
                        c0423j.f2293s = typedArray.getDimension(index, c0423j.f2293s);
                        break;
                    case 18:
                        c0423j.f2294t = typedArray.getFloat(index, c0423j.f2294t);
                        break;
                    case 19:
                        if (typedArray.peekValue(index).type == 3) {
                            c0423j.f2296v = typedArray.getString(index);
                            i6 = 7;
                        } else {
                            i6 = typedArray.getInt(index, c0423j.f2295u);
                        }
                        c0423j.f2295u = i6;
                        break;
                    case 20:
                        c0423j.f2297w = typedArray.getFloat(index, c0423j.f2297w);
                        break;
                    case 21:
                        c0423j.f2298x = typedArray.peekValue(index).type == 5 ? typedArray.getDimension(index, c0423j.f2298x) : typedArray.getFloat(index, c0423j.f2298x);
                        break;
                }
            }
        }
    }

    public C0423j() {
        this.f2224d = 3;
        this.f2225e = new HashMap<>();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0089, code lost:
    
        if (r1.equals("scaleY") == false) goto L15;
     */
    /* renamed from: U */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m2281U(java.util.HashMap<java.lang.String, p113q.AbstractC3274f> r11) {
        /*
            Method dump skipped, instructions count: 496
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.C0423j.m2281U(java.util.HashMap):void");
    }

    @Override // androidx.constraintlayout.motion.widget.AbstractC0417d
    /* renamed from: a */
    public void mo2152a(HashMap<String, AbstractC3272d> hashMap) {
        throw new IllegalArgumentException(" KeyTimeCycles do not support SplineSet");
    }

    @Override // androidx.constraintlayout.motion.widget.AbstractC0417d
    /* renamed from: b */
    public AbstractC0417d clone() {
        return new C0423j().mo2154c(this);
    }

    @Override // androidx.constraintlayout.motion.widget.AbstractC0417d
    /* renamed from: c */
    public AbstractC0417d mo2154c(AbstractC0417d abstractC0417d) {
        super.mo2154c(abstractC0417d);
        C0423j c0423j = (C0423j) abstractC0417d;
        this.f2281g = c0423j.f2281g;
        this.f2282h = c0423j.f2282h;
        this.f2295u = c0423j.f2295u;
        this.f2297w = c0423j.f2297w;
        this.f2298x = c0423j.f2298x;
        this.f2294t = c0423j.f2294t;
        this.f2283i = c0423j.f2283i;
        this.f2284j = c0423j.f2284j;
        this.f2285k = c0423j.f2285k;
        this.f2288n = c0423j.f2288n;
        this.f2286l = c0423j.f2286l;
        this.f2287m = c0423j.f2287m;
        this.f2289o = c0423j.f2289o;
        this.f2290p = c0423j.f2290p;
        this.f2291q = c0423j.f2291q;
        this.f2292r = c0423j.f2292r;
        this.f2293s = c0423j.f2293s;
        return this;
    }

    @Override // androidx.constraintlayout.motion.widget.AbstractC0417d
    /* renamed from: d */
    public void mo2155d(HashSet<String> hashSet) {
        if (!Float.isNaN(this.f2283i)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.f2284j)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.f2285k)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.f2286l)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.f2287m)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.f2291q)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.f2292r)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.f2293s)) {
            hashSet.add("translationZ");
        }
        if (!Float.isNaN(this.f2288n)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f2289o)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.f2290p)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.f2294t)) {
            hashSet.add("progress");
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
        a.m2282a(this, context.obtainStyledAttributes(attributeSet, C0451e.KeyTimeCycle));
    }

    @Override // androidx.constraintlayout.motion.widget.AbstractC0417d
    /* renamed from: h */
    public void mo2159h(HashMap<String, Integer> hashMap) {
        if (this.f2282h == -1) {
            return;
        }
        if (!Float.isNaN(this.f2283i)) {
            hashMap.put("alpha", Integer.valueOf(this.f2282h));
        }
        if (!Float.isNaN(this.f2284j)) {
            hashMap.put("elevation", Integer.valueOf(this.f2282h));
        }
        if (!Float.isNaN(this.f2285k)) {
            hashMap.put("rotation", Integer.valueOf(this.f2282h));
        }
        if (!Float.isNaN(this.f2286l)) {
            hashMap.put("rotationX", Integer.valueOf(this.f2282h));
        }
        if (!Float.isNaN(this.f2287m)) {
            hashMap.put("rotationY", Integer.valueOf(this.f2282h));
        }
        if (!Float.isNaN(this.f2291q)) {
            hashMap.put("translationX", Integer.valueOf(this.f2282h));
        }
        if (!Float.isNaN(this.f2292r)) {
            hashMap.put("translationY", Integer.valueOf(this.f2282h));
        }
        if (!Float.isNaN(this.f2293s)) {
            hashMap.put("translationZ", Integer.valueOf(this.f2282h));
        }
        if (!Float.isNaN(this.f2288n)) {
            hashMap.put("transitionPathRotate", Integer.valueOf(this.f2282h));
        }
        if (!Float.isNaN(this.f2289o)) {
            hashMap.put("scaleX", Integer.valueOf(this.f2282h));
        }
        if (!Float.isNaN(this.f2289o)) {
            hashMap.put("scaleY", Integer.valueOf(this.f2282h));
        }
        if (!Float.isNaN(this.f2294t)) {
            hashMap.put("progress", Integer.valueOf(this.f2282h));
        }
        if (this.f2225e.size() > 0) {
            Iterator<String> it = this.f2225e.keySet().iterator();
            while (it.hasNext()) {
                hashMap.put("CUSTOM," + it.next(), Integer.valueOf(this.f2282h));
            }
        }
    }
}
