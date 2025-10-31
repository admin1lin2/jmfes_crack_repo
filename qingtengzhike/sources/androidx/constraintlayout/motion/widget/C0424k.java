package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.C0451e;
import androidx.constraintlayout.widget.ConstraintAttribute;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import p113q.AbstractC3272d;

/* renamed from: androidx.constraintlayout.motion.widget.k */
/* loaded from: classes.dex */
public class C0424k extends AbstractC0417d {

    /* renamed from: A */
    HashMap<String, Method> f2300A;

    /* renamed from: g */
    private int f2301g = -1;

    /* renamed from: h */
    private String f2302h = null;

    /* renamed from: i */
    private int f2303i;

    /* renamed from: j */
    private String f2304j;

    /* renamed from: k */
    private String f2305k;

    /* renamed from: l */
    private int f2306l;

    /* renamed from: m */
    private int f2307m;

    /* renamed from: n */
    private View f2308n;

    /* renamed from: o */
    float f2309o;

    /* renamed from: p */
    private boolean f2310p;

    /* renamed from: q */
    private boolean f2311q;

    /* renamed from: r */
    private boolean f2312r;

    /* renamed from: s */
    private float f2313s;

    /* renamed from: t */
    private float f2314t;

    /* renamed from: u */
    private boolean f2315u;

    /* renamed from: v */
    int f2316v;

    /* renamed from: w */
    int f2317w;

    /* renamed from: x */
    int f2318x;

    /* renamed from: y */
    RectF f2319y;

    /* renamed from: z */
    RectF f2320z;

    /* renamed from: androidx.constraintlayout.motion.widget.k$a */
    private static class a {

        /* renamed from: a */
        private static SparseIntArray f2321a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f2321a = sparseIntArray;
            sparseIntArray.append(C0451e.KeyTrigger_framePosition, 8);
            f2321a.append(C0451e.KeyTrigger_onCross, 4);
            f2321a.append(C0451e.KeyTrigger_onNegativeCross, 1);
            f2321a.append(C0451e.KeyTrigger_onPositiveCross, 2);
            f2321a.append(C0451e.KeyTrigger_motionTarget, 7);
            f2321a.append(C0451e.KeyTrigger_triggerId, 6);
            f2321a.append(C0451e.KeyTrigger_triggerSlack, 5);
            f2321a.append(C0451e.KeyTrigger_motion_triggerOnCollision, 9);
            f2321a.append(C0451e.KeyTrigger_motion_postLayoutCollision, 10);
            f2321a.append(C0451e.KeyTrigger_triggerReceiver, 11);
            f2321a.append(C0451e.KeyTrigger_viewTransitionOnCross, 12);
            f2321a.append(C0451e.KeyTrigger_viewTransitionOnNegativeCross, 13);
            f2321a.append(C0451e.KeyTrigger_viewTransitionOnPositiveCross, 14);
        }

        /* renamed from: a */
        public static void m2299a(C0424k c0424k, TypedArray typedArray, Context context) {
            int indexCount = typedArray.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = typedArray.getIndex(i6);
                switch (f2321a.get(index)) {
                    case 1:
                        c0424k.f2304j = typedArray.getString(index);
                        break;
                    case 2:
                        c0424k.f2305k = typedArray.getString(index);
                        break;
                    case 3:
                    default:
                        Log.e("KeyTrigger", "unused attribute 0x" + Integer.toHexString(index) + "   " + f2321a.get(index));
                        break;
                    case 4:
                        c0424k.f2302h = typedArray.getString(index);
                        break;
                    case 5:
                        c0424k.f2309o = typedArray.getFloat(index, c0424k.f2309o);
                        break;
                    case 6:
                        c0424k.f2306l = typedArray.getResourceId(index, c0424k.f2306l);
                        break;
                    case 7:
                        if (MotionLayout.f2086g1) {
                            int resourceId = typedArray.getResourceId(index, c0424k.f2222b);
                            c0424k.f2222b = resourceId;
                            if (resourceId != -1) {
                                break;
                            }
                            c0424k.f2223c = typedArray.getString(index);
                            break;
                        } else {
                            if (typedArray.peekValue(index).type != 3) {
                                c0424k.f2222b = typedArray.getResourceId(index, c0424k.f2222b);
                                break;
                            }
                            c0424k.f2223c = typedArray.getString(index);
                        }
                    case 8:
                        int integer = typedArray.getInteger(index, c0424k.f2221a);
                        c0424k.f2221a = integer;
                        c0424k.f2313s = (integer + 0.5f) / 100.0f;
                        break;
                    case 9:
                        c0424k.f2307m = typedArray.getResourceId(index, c0424k.f2307m);
                        break;
                    case 10:
                        c0424k.f2315u = typedArray.getBoolean(index, c0424k.f2315u);
                        break;
                    case 11:
                        c0424k.f2303i = typedArray.getResourceId(index, c0424k.f2303i);
                        break;
                    case 12:
                        c0424k.f2318x = typedArray.getResourceId(index, c0424k.f2318x);
                        break;
                    case 13:
                        c0424k.f2316v = typedArray.getResourceId(index, c0424k.f2316v);
                        break;
                    case 14:
                        c0424k.f2317w = typedArray.getResourceId(index, c0424k.f2317w);
                        break;
                }
            }
        }
    }

    public C0424k() {
        int i6 = AbstractC0417d.f2220f;
        this.f2303i = i6;
        this.f2304j = null;
        this.f2305k = null;
        this.f2306l = i6;
        this.f2307m = i6;
        this.f2308n = null;
        this.f2309o = 0.1f;
        this.f2310p = true;
        this.f2311q = true;
        this.f2312r = true;
        this.f2313s = Float.NaN;
        this.f2315u = false;
        this.f2316v = i6;
        this.f2317w = i6;
        this.f2318x = i6;
        this.f2319y = new RectF();
        this.f2320z = new RectF();
        this.f2300A = new HashMap<>();
        this.f2224d = 5;
        this.f2225e = new HashMap<>();
    }

    /* renamed from: A */
    private void m2283A(String str, View view) {
        boolean z5 = str.length() == 1;
        if (!z5) {
            str = str.substring(1).toLowerCase(Locale.ROOT);
        }
        for (String str2 : this.f2225e.keySet()) {
            String lowerCase = str2.toLowerCase(Locale.ROOT);
            if (z5 || lowerCase.matches(str)) {
                ConstraintAttribute constraintAttribute = this.f2225e.get(str2);
                if (constraintAttribute != null) {
                    constraintAttribute.m2547a(view);
                }
            }
        }
    }

    /* renamed from: B */
    private void m2284B(RectF rectF, View view, boolean z5) {
        rectF.top = view.getTop();
        rectF.bottom = view.getBottom();
        rectF.left = view.getLeft();
        rectF.right = view.getRight();
        if (z5) {
            view.getMatrix().mapRect(rectF);
        }
    }

    /* renamed from: z */
    private void m2297z(String str, View view) {
        Method method;
        if (str == null) {
            return;
        }
        if (str.startsWith(".")) {
            m2283A(str, view);
            return;
        }
        if (this.f2300A.containsKey(str)) {
            method = this.f2300A.get(str);
            if (method == null) {
                return;
            }
        } else {
            method = null;
        }
        if (method == null) {
            try {
                method = view.getClass().getMethod(str, new Class[0]);
                this.f2300A.put(str, method);
            } catch (NoSuchMethodException unused) {
                this.f2300A.put(str, null);
                Log.e("KeyTrigger", "Could not find method \"" + str + "\"on class " + view.getClass().getSimpleName() + " " + C0414a.m2147d(view));
                return;
            }
        }
        try {
            method.invoke(view, new Object[0]);
        } catch (Exception unused2) {
            Log.e("KeyTrigger", "Exception in call \"" + this.f2302h + "\"on class " + view.getClass().getSimpleName() + " " + C0414a.m2147d(view));
        }
    }

    @Override // androidx.constraintlayout.motion.widget.AbstractC0417d
    /* renamed from: a */
    public void mo2152a(HashMap<String, AbstractC3272d> hashMap) {
    }

    @Override // androidx.constraintlayout.motion.widget.AbstractC0417d
    /* renamed from: b */
    public AbstractC0417d clone() {
        return new C0424k().mo2154c(this);
    }

    @Override // androidx.constraintlayout.motion.widget.AbstractC0417d
    /* renamed from: c */
    public AbstractC0417d mo2154c(AbstractC0417d abstractC0417d) {
        super.mo2154c(abstractC0417d);
        C0424k c0424k = (C0424k) abstractC0417d;
        this.f2301g = c0424k.f2301g;
        this.f2302h = c0424k.f2302h;
        this.f2303i = c0424k.f2303i;
        this.f2304j = c0424k.f2304j;
        this.f2305k = c0424k.f2305k;
        this.f2306l = c0424k.f2306l;
        this.f2307m = c0424k.f2307m;
        this.f2308n = c0424k.f2308n;
        this.f2309o = c0424k.f2309o;
        this.f2310p = c0424k.f2310p;
        this.f2311q = c0424k.f2311q;
        this.f2312r = c0424k.f2312r;
        this.f2313s = c0424k.f2313s;
        this.f2314t = c0424k.f2314t;
        this.f2315u = c0424k.f2315u;
        this.f2319y = c0424k.f2319y;
        this.f2320z = c0424k.f2320z;
        this.f2300A = c0424k.f2300A;
        return this;
    }

    @Override // androidx.constraintlayout.motion.widget.AbstractC0417d
    /* renamed from: d */
    public void mo2155d(HashSet<String> hashSet) {
    }

    @Override // androidx.constraintlayout.motion.widget.AbstractC0417d
    /* renamed from: e */
    public void mo2156e(Context context, AttributeSet attributeSet) {
        a.m2299a(this, context.obtainStyledAttributes(attributeSet, C0451e.KeyTrigger), context);
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00a2  */
    /* renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m2298y(float r10, android.view.View r11) {
        /*
            Method dump skipped, instructions count: 357
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.C0424k.m2298y(float, android.view.View):void");
    }
}
