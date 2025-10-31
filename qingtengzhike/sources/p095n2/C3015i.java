package p095n2;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.Log;
import android.util.Property;
import java.util.ArrayList;
import java.util.List;
import p071k.C2613g;

/* renamed from: n2.i */
/* loaded from: classes.dex */
public class C3015i {

    /* renamed from: a */
    private final C2613g<String, C3016j> f13157a = new C2613g<>();

    /* renamed from: b */
    private final C2613g<String, PropertyValuesHolder[]> f13158b = new C2613g<>();

    /* renamed from: a */
    private static void m15256a(C3015i c3015i, Animator animator) {
        if (animator instanceof ObjectAnimator) {
            ObjectAnimator objectAnimator = (ObjectAnimator) animator;
            c3015i.m15267l(objectAnimator.getPropertyName(), objectAnimator.getValues());
            c3015i.m15268m(objectAnimator.getPropertyName(), C3016j.m15269b(objectAnimator));
        } else {
            throw new IllegalArgumentException("Animator must be an ObjectAnimator: " + animator);
        }
    }

    /* renamed from: b */
    private PropertyValuesHolder[] m15257b(PropertyValuesHolder[] propertyValuesHolderArr) {
        PropertyValuesHolder[] propertyValuesHolderArr2 = new PropertyValuesHolder[propertyValuesHolderArr.length];
        for (int i6 = 0; i6 < propertyValuesHolderArr.length; i6++) {
            propertyValuesHolderArr2[i6] = propertyValuesHolderArr[i6].clone();
        }
        return propertyValuesHolderArr2;
    }

    /* renamed from: c */
    public static C3015i m15258c(Context context, TypedArray typedArray, int i6) {
        int resourceId;
        if (!typedArray.hasValue(i6) || (resourceId = typedArray.getResourceId(i6, 0)) == 0) {
            return null;
        }
        return m15259d(context, resourceId);
    }

    /* renamed from: d */
    public static C3015i m15259d(Context context, int i6) {
        try {
            Animator loadAnimator = AnimatorInflater.loadAnimator(context, i6);
            if (loadAnimator instanceof AnimatorSet) {
                return m15260e(((AnimatorSet) loadAnimator).getChildAnimations());
            }
            if (loadAnimator == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(loadAnimator);
            return m15260e(arrayList);
        } catch (Exception e6) {
            Log.w("MotionSpec", "Can't load animation resource ID #0x" + Integer.toHexString(i6), e6);
            return null;
        }
    }

    /* renamed from: e */
    private static C3015i m15260e(List<Animator> list) {
        C3015i c3015i = new C3015i();
        int size = list.size();
        for (int i6 = 0; i6 < size; i6++) {
            m15256a(c3015i, list.get(i6));
        }
        return c3015i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C3015i) {
            return this.f13157a.equals(((C3015i) obj).f13157a);
        }
        return false;
    }

    /* renamed from: f */
    public <T> ObjectAnimator m15261f(String str, T t5, Property<T, ?> property) {
        ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(t5, m15262g(str));
        ofPropertyValuesHolder.setProperty(property);
        m15263h(str).m15271a(ofPropertyValuesHolder);
        return ofPropertyValuesHolder;
    }

    /* renamed from: g */
    public PropertyValuesHolder[] m15262g(String str) {
        if (m15265j(str)) {
            return m15257b(this.f13158b.get(str));
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: h */
    public C3016j m15263h(String str) {
        if (m15266k(str)) {
            return this.f13157a.get(str);
        }
        throw new IllegalArgumentException();
    }

    public int hashCode() {
        return this.f13157a.hashCode();
    }

    /* renamed from: i */
    public long m15264i() {
        int size = this.f13157a.size();
        long j6 = 0;
        for (int i6 = 0; i6 < size; i6++) {
            C3016j m13886m = this.f13157a.m13886m(i6);
            j6 = Math.max(j6, m13886m.m15272c() + m13886m.m15273d());
        }
        return j6;
    }

    /* renamed from: j */
    public boolean m15265j(String str) {
        return this.f13158b.get(str) != null;
    }

    /* renamed from: k */
    public boolean m15266k(String str) {
        return this.f13157a.get(str) != null;
    }

    /* renamed from: l */
    public void m15267l(String str, PropertyValuesHolder[] propertyValuesHolderArr) {
        this.f13158b.put(str, propertyValuesHolderArr);
    }

    /* renamed from: m */
    public void m15268m(String str, C3016j c3016j) {
        this.f13157a.put(str, c3016j);
    }

    public String toString() {
        return '\n' + getClass().getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " timings: " + this.f13157a + "}\n";
    }
}
