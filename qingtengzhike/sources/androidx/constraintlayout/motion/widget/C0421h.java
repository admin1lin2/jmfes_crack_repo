package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import androidx.constraintlayout.widget.C0451e;
import java.util.HashMap;
import p085m.C2945c;
import p113q.AbstractC3272d;

/* renamed from: androidx.constraintlayout.motion.widget.h */
/* loaded from: classes.dex */
public class C0421h extends AbstractC0422i {

    /* renamed from: h */
    String f2267h = null;

    /* renamed from: i */
    int f2268i = AbstractC0417d.f2220f;

    /* renamed from: j */
    int f2269j = 0;

    /* renamed from: k */
    float f2270k = Float.NaN;

    /* renamed from: l */
    float f2271l = Float.NaN;

    /* renamed from: m */
    float f2272m = Float.NaN;

    /* renamed from: n */
    float f2273n = Float.NaN;

    /* renamed from: o */
    float f2274o = Float.NaN;

    /* renamed from: p */
    float f2275p = Float.NaN;

    /* renamed from: q */
    int f2276q = 0;

    /* renamed from: r */
    private float f2277r = Float.NaN;

    /* renamed from: s */
    private float f2278s = Float.NaN;

    /* renamed from: androidx.constraintlayout.motion.widget.h$a */
    private static class a {

        /* renamed from: a */
        private static SparseIntArray f2279a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f2279a = sparseIntArray;
            sparseIntArray.append(C0451e.KeyPosition_motionTarget, 1);
            f2279a.append(C0451e.KeyPosition_framePosition, 2);
            f2279a.append(C0451e.KeyPosition_transitionEasing, 3);
            f2279a.append(C0451e.KeyPosition_curveFit, 4);
            f2279a.append(C0451e.KeyPosition_drawPath, 5);
            f2279a.append(C0451e.KeyPosition_percentX, 6);
            f2279a.append(C0451e.KeyPosition_percentY, 7);
            f2279a.append(C0451e.KeyPosition_keyPositionType, 9);
            f2279a.append(C0451e.KeyPosition_sizePercent, 8);
            f2279a.append(C0451e.KeyPosition_percentWidth, 11);
            f2279a.append(C0451e.KeyPosition_percentHeight, 12);
            f2279a.append(C0451e.KeyPosition_pathMotionArc, 10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public static void m2246b(C0421h c0421h, TypedArray typedArray) {
            float f6;
            int indexCount = typedArray.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = typedArray.getIndex(i6);
                switch (f2279a.get(index)) {
                    case 1:
                        if (MotionLayout.f2086g1) {
                            int resourceId = typedArray.getResourceId(index, c0421h.f2222b);
                            c0421h.f2222b = resourceId;
                            if (resourceId != -1) {
                                break;
                            }
                            c0421h.f2223c = typedArray.getString(index);
                            break;
                        } else {
                            if (typedArray.peekValue(index).type != 3) {
                                c0421h.f2222b = typedArray.getResourceId(index, c0421h.f2222b);
                                continue;
                            }
                            c0421h.f2223c = typedArray.getString(index);
                        }
                    case 2:
                        c0421h.f2221a = typedArray.getInt(index, c0421h.f2221a);
                        continue;
                    case 3:
                        c0421h.f2267h = typedArray.peekValue(index).type == 3 ? typedArray.getString(index) : C2945c.f12931c[typedArray.getInteger(index, 0)];
                        continue;
                    case 4:
                        c0421h.f2280g = typedArray.getInteger(index, c0421h.f2280g);
                        continue;
                    case 5:
                        c0421h.f2269j = typedArray.getInt(index, c0421h.f2269j);
                        continue;
                    case 6:
                        c0421h.f2272m = typedArray.getFloat(index, c0421h.f2272m);
                        continue;
                    case 7:
                        c0421h.f2273n = typedArray.getFloat(index, c0421h.f2273n);
                        continue;
                    case 8:
                        f6 = typedArray.getFloat(index, c0421h.f2271l);
                        c0421h.f2270k = f6;
                        break;
                    case 9:
                        c0421h.f2276q = typedArray.getInt(index, c0421h.f2276q);
                        continue;
                    case 10:
                        c0421h.f2268i = typedArray.getInt(index, c0421h.f2268i);
                        continue;
                    case 11:
                        c0421h.f2270k = typedArray.getFloat(index, c0421h.f2270k);
                        continue;
                    case 12:
                        f6 = typedArray.getFloat(index, c0421h.f2271l);
                        break;
                    default:
                        Log.e("KeyPosition", "unused attribute 0x" + Integer.toHexString(index) + "   " + f2279a.get(index));
                        continue;
                }
                c0421h.f2271l = f6;
            }
            if (c0421h.f2221a == -1) {
                Log.e("KeyPosition", "no frame position");
            }
        }
    }

    public C0421h() {
        this.f2224d = 2;
    }

    @Override // androidx.constraintlayout.motion.widget.AbstractC0417d
    /* renamed from: a */
    public void mo2152a(HashMap<String, AbstractC3272d> hashMap) {
    }

    @Override // androidx.constraintlayout.motion.widget.AbstractC0417d
    /* renamed from: b */
    public AbstractC0417d clone() {
        return new C0421h().mo2154c(this);
    }

    @Override // androidx.constraintlayout.motion.widget.AbstractC0417d
    /* renamed from: c */
    public AbstractC0417d mo2154c(AbstractC0417d abstractC0417d) {
        super.mo2154c(abstractC0417d);
        C0421h c0421h = (C0421h) abstractC0417d;
        this.f2267h = c0421h.f2267h;
        this.f2268i = c0421h.f2268i;
        this.f2269j = c0421h.f2269j;
        this.f2270k = c0421h.f2270k;
        this.f2271l = Float.NaN;
        this.f2272m = c0421h.f2272m;
        this.f2273n = c0421h.f2273n;
        this.f2274o = c0421h.f2274o;
        this.f2275p = c0421h.f2275p;
        this.f2277r = c0421h.f2277r;
        this.f2278s = c0421h.f2278s;
        return this;
    }

    @Override // androidx.constraintlayout.motion.widget.AbstractC0417d
    /* renamed from: e */
    public void mo2156e(Context context, AttributeSet attributeSet) {
        a.m2246b(this, context.obtainStyledAttributes(attributeSet, C0451e.KeyPosition));
    }

    /* renamed from: m */
    public void m2243m(int i6) {
        this.f2276q = i6;
    }

    /* renamed from: n */
    public void m2244n(String str, Object obj) {
        float m2162k;
        str.hashCode();
        switch (str) {
            case "transitionEasing":
                this.f2267h = obj.toString();
                return;
            case "percentWidth":
                this.f2270k = m2162k(obj);
                return;
            case "percentHeight":
                m2162k = m2162k(obj);
                break;
            case "drawPath":
                this.f2269j = m2163l(obj);
                return;
            case "sizePercent":
                m2162k = m2162k(obj);
                this.f2270k = m2162k;
                break;
            case "percentX":
                this.f2272m = m2162k(obj);
                return;
            case "percentY":
                this.f2273n = m2162k(obj);
                return;
            default:
                return;
        }
        this.f2271l = m2162k;
    }
}
