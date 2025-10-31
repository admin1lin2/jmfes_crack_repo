package p095n2;

import android.util.Property;
import android.view.ViewGroup;
import p088m2.C2973g;

/* renamed from: n2.e */
/* loaded from: classes.dex */
public class C3011e extends Property<ViewGroup, Float> {

    /* renamed from: a */
    public static final Property<ViewGroup, Float> f13150a = new C3011e("childrenAlpha");

    private C3011e(String str) {
        super(Float.class, str);
    }

    @Override // android.util.Property
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Float get(ViewGroup viewGroup) {
        Float f6 = (Float) viewGroup.getTag(C2973g.mtrl_internal_children_alpha_tag);
        return f6 != null ? f6 : Float.valueOf(1.0f);
    }

    @Override // android.util.Property
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void set(ViewGroup viewGroup, Float f6) {
        float floatValue = f6.floatValue();
        viewGroup.setTag(C2973g.mtrl_internal_children_alpha_tag, Float.valueOf(floatValue));
        int childCount = viewGroup.getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            viewGroup.getChildAt(i6).setAlpha(floatValue);
        }
    }
}
