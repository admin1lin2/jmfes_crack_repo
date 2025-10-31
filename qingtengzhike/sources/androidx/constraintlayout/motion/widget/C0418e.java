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

/* renamed from: androidx.constraintlayout.motion.widget.e */
/* loaded from: classes.dex */
public class C0418e extends AbstractC0417d {

    /* renamed from: g */
    private String f2226g;

    /* renamed from: h */
    private int f2227h = -1;

    /* renamed from: i */
    private boolean f2228i = false;

    /* renamed from: j */
    private float f2229j = Float.NaN;

    /* renamed from: k */
    private float f2230k = Float.NaN;

    /* renamed from: l */
    private float f2231l = Float.NaN;

    /* renamed from: m */
    private float f2232m = Float.NaN;

    /* renamed from: n */
    private float f2233n = Float.NaN;

    /* renamed from: o */
    private float f2234o = Float.NaN;

    /* renamed from: p */
    private float f2235p = Float.NaN;

    /* renamed from: q */
    private float f2236q = Float.NaN;

    /* renamed from: r */
    private float f2237r = Float.NaN;

    /* renamed from: s */
    private float f2238s = Float.NaN;

    /* renamed from: t */
    private float f2239t = Float.NaN;

    /* renamed from: u */
    private float f2240u = Float.NaN;

    /* renamed from: v */
    private float f2241v = Float.NaN;

    /* renamed from: w */
    private float f2242w = Float.NaN;

    /* renamed from: androidx.constraintlayout.motion.widget.e$a */
    private static class a {

        /* renamed from: a */
        private static SparseIntArray f2243a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f2243a = sparseIntArray;
            sparseIntArray.append(C0451e.KeyAttribute_android_alpha, 1);
            f2243a.append(C0451e.KeyAttribute_android_elevation, 2);
            f2243a.append(C0451e.KeyAttribute_android_rotation, 4);
            f2243a.append(C0451e.KeyAttribute_android_rotationX, 5);
            f2243a.append(C0451e.KeyAttribute_android_rotationY, 6);
            f2243a.append(C0451e.KeyAttribute_android_transformPivotX, 19);
            f2243a.append(C0451e.KeyAttribute_android_transformPivotY, 20);
            f2243a.append(C0451e.KeyAttribute_android_scaleX, 7);
            f2243a.append(C0451e.KeyAttribute_transitionPathRotate, 8);
            f2243a.append(C0451e.KeyAttribute_transitionEasing, 9);
            f2243a.append(C0451e.KeyAttribute_motionTarget, 10);
            f2243a.append(C0451e.KeyAttribute_framePosition, 12);
            f2243a.append(C0451e.KeyAttribute_curveFit, 13);
            f2243a.append(C0451e.KeyAttribute_android_scaleY, 14);
            f2243a.append(C0451e.KeyAttribute_android_translationX, 15);
            f2243a.append(C0451e.KeyAttribute_android_translationY, 16);
            f2243a.append(C0451e.KeyAttribute_android_translationZ, 17);
            f2243a.append(C0451e.KeyAttribute_motionProgress, 18);
        }

        /* renamed from: a */
        public static void m2196a(C0418e c0418e, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = typedArray.getIndex(i6);
                switch (f2243a.get(index)) {
                    case 1:
                        c0418e.f2229j = typedArray.getFloat(index, c0418e.f2229j);
                        break;
                    case 2:
                        c0418e.f2230k = typedArray.getDimension(index, c0418e.f2230k);
                        break;
                    case 3:
                    case 11:
                    default:
                        Log.e("KeyAttribute", "unused attribute 0x" + Integer.toHexString(index) + "   " + f2243a.get(index));
                        break;
                    case 4:
                        c0418e.f2231l = typedArray.getFloat(index, c0418e.f2231l);
                        break;
                    case 5:
                        c0418e.f2232m = typedArray.getFloat(index, c0418e.f2232m);
                        break;
                    case 6:
                        c0418e.f2233n = typedArray.getFloat(index, c0418e.f2233n);
                        break;
                    case 7:
                        c0418e.f2237r = typedArray.getFloat(index, c0418e.f2237r);
                        break;
                    case 8:
                        c0418e.f2236q = typedArray.getFloat(index, c0418e.f2236q);
                        break;
                    case 9:
                        c0418e.f2226g = typedArray.getString(index);
                        break;
                    case 10:
                        if (MotionLayout.f2086g1) {
                            int resourceId = typedArray.getResourceId(index, c0418e.f2222b);
                            c0418e.f2222b = resourceId;
                            if (resourceId != -1) {
                                break;
                            }
                            c0418e.f2223c = typedArray.getString(index);
                            break;
                        } else {
                            if (typedArray.peekValue(index).type != 3) {
                                c0418e.f2222b = typedArray.getResourceId(index, c0418e.f2222b);
                                break;
                            }
                            c0418e.f2223c = typedArray.getString(index);
                        }
                    case 12:
                        c0418e.f2221a = typedArray.getInt(index, c0418e.f2221a);
                        break;
                    case 13:
                        c0418e.f2227h = typedArray.getInteger(index, c0418e.f2227h);
                        break;
                    case 14:
                        c0418e.f2238s = typedArray.getFloat(index, c0418e.f2238s);
                        break;
                    case 15:
                        c0418e.f2239t = typedArray.getDimension(index, c0418e.f2239t);
                        break;
                    case 16:
                        c0418e.f2240u = typedArray.getDimension(index, c0418e.f2240u);
                        break;
                    case 17:
                        c0418e.f2241v = typedArray.getDimension(index, c0418e.f2241v);
                        break;
                    case 18:
                        c0418e.f2242w = typedArray.getFloat(index, c0418e.f2242w);
                        break;
                    case 19:
                        c0418e.f2234o = typedArray.getDimension(index, c0418e.f2234o);
                        break;
                    case 20:
                        c0418e.f2235p = typedArray.getDimension(index, c0418e.f2235p);
                        break;
                }
            }
        }
    }

    public C0418e() {
        this.f2224d = 1;
        this.f2225e = new HashMap<>();
    }

    /* renamed from: R */
    public void m2195R(String str, Object obj) {
        str.hashCode();
        switch (str) {
            case "motionProgress":
                this.f2242w = m2162k(obj);
                break;
            case "transitionEasing":
                this.f2226g = obj.toString();
                break;
            case "rotationX":
                this.f2232m = m2162k(obj);
                break;
            case "rotationY":
                this.f2233n = m2162k(obj);
                break;
            case "translationX":
                this.f2239t = m2162k(obj);
                break;
            case "translationY":
                this.f2240u = m2162k(obj);
                break;
            case "translationZ":
                this.f2241v = m2162k(obj);
                break;
            case "scaleX":
                this.f2237r = m2162k(obj);
                break;
            case "scaleY":
                this.f2238s = m2162k(obj);
                break;
            case "transformPivotX":
                this.f2234o = m2162k(obj);
                break;
            case "transformPivotY":
                this.f2235p = m2162k(obj);
                break;
            case "rotation":
                this.f2231l = m2162k(obj);
                break;
            case "elevation":
                this.f2230k = m2162k(obj);
                break;
            case "transitionPathRotate":
                this.f2236q = m2162k(obj);
                break;
            case "alpha":
                this.f2229j = m2162k(obj);
                break;
            case "curveFit":
                this.f2227h = m2163l(obj);
                break;
            case "visibility":
                this.f2228i = m2161j(obj);
                break;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x009a, code lost:
    
        if (r1.equals("scaleY") == false) goto L15;
     */
    @Override // androidx.constraintlayout.motion.widget.AbstractC0417d
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo2152a(java.util.HashMap<java.lang.String, p113q.AbstractC3272d> r7) {
        /*
            Method dump skipped, instructions count: 524
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.C0418e.mo2152a(java.util.HashMap):void");
    }

    @Override // androidx.constraintlayout.motion.widget.AbstractC0417d
    /* renamed from: b */
    public AbstractC0417d clone() {
        return new C0418e().mo2154c(this);
    }

    @Override // androidx.constraintlayout.motion.widget.AbstractC0417d
    /* renamed from: c */
    public AbstractC0417d mo2154c(AbstractC0417d abstractC0417d) {
        super.mo2154c(abstractC0417d);
        C0418e c0418e = (C0418e) abstractC0417d;
        this.f2227h = c0418e.f2227h;
        this.f2228i = c0418e.f2228i;
        this.f2229j = c0418e.f2229j;
        this.f2230k = c0418e.f2230k;
        this.f2231l = c0418e.f2231l;
        this.f2232m = c0418e.f2232m;
        this.f2233n = c0418e.f2233n;
        this.f2234o = c0418e.f2234o;
        this.f2235p = c0418e.f2235p;
        this.f2236q = c0418e.f2236q;
        this.f2237r = c0418e.f2237r;
        this.f2238s = c0418e.f2238s;
        this.f2239t = c0418e.f2239t;
        this.f2240u = c0418e.f2240u;
        this.f2241v = c0418e.f2241v;
        this.f2242w = c0418e.f2242w;
        return this;
    }

    @Override // androidx.constraintlayout.motion.widget.AbstractC0417d
    /* renamed from: d */
    public void mo2155d(HashSet<String> hashSet) {
        if (!Float.isNaN(this.f2229j)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.f2230k)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.f2231l)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.f2232m)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.f2233n)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.f2234o)) {
            hashSet.add("transformPivotX");
        }
        if (!Float.isNaN(this.f2235p)) {
            hashSet.add("transformPivotY");
        }
        if (!Float.isNaN(this.f2239t)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.f2240u)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.f2241v)) {
            hashSet.add("translationZ");
        }
        if (!Float.isNaN(this.f2236q)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f2237r)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.f2238s)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.f2242w)) {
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
        a.m2196a(this, context.obtainStyledAttributes(attributeSet, C0451e.KeyAttribute));
    }

    @Override // androidx.constraintlayout.motion.widget.AbstractC0417d
    /* renamed from: h */
    public void mo2159h(HashMap<String, Integer> hashMap) {
        if (this.f2227h == -1) {
            return;
        }
        if (!Float.isNaN(this.f2229j)) {
            hashMap.put("alpha", Integer.valueOf(this.f2227h));
        }
        if (!Float.isNaN(this.f2230k)) {
            hashMap.put("elevation", Integer.valueOf(this.f2227h));
        }
        if (!Float.isNaN(this.f2231l)) {
            hashMap.put("rotation", Integer.valueOf(this.f2227h));
        }
        if (!Float.isNaN(this.f2232m)) {
            hashMap.put("rotationX", Integer.valueOf(this.f2227h));
        }
        if (!Float.isNaN(this.f2233n)) {
            hashMap.put("rotationY", Integer.valueOf(this.f2227h));
        }
        if (!Float.isNaN(this.f2234o)) {
            hashMap.put("transformPivotX", Integer.valueOf(this.f2227h));
        }
        if (!Float.isNaN(this.f2235p)) {
            hashMap.put("transformPivotY", Integer.valueOf(this.f2227h));
        }
        if (!Float.isNaN(this.f2239t)) {
            hashMap.put("translationX", Integer.valueOf(this.f2227h));
        }
        if (!Float.isNaN(this.f2240u)) {
            hashMap.put("translationY", Integer.valueOf(this.f2227h));
        }
        if (!Float.isNaN(this.f2241v)) {
            hashMap.put("translationZ", Integer.valueOf(this.f2227h));
        }
        if (!Float.isNaN(this.f2236q)) {
            hashMap.put("transitionPathRotate", Integer.valueOf(this.f2227h));
        }
        if (!Float.isNaN(this.f2237r)) {
            hashMap.put("scaleX", Integer.valueOf(this.f2227h));
        }
        if (!Float.isNaN(this.f2238s)) {
            hashMap.put("scaleY", Integer.valueOf(this.f2227h));
        }
        if (!Float.isNaN(this.f2242w)) {
            hashMap.put("progress", Integer.valueOf(this.f2227h));
        }
        if (this.f2225e.size() > 0) {
            Iterator<String> it = this.f2225e.keySet().iterator();
            while (it.hasNext()) {
                hashMap.put("CUSTOM," + it.next(), Integer.valueOf(this.f2227h));
            }
        }
    }
}
