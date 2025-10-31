package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.core.content.res.C0517h;
import p022d.C2348a;

/* renamed from: androidx.appcompat.widget.m2 */
/* loaded from: classes.dex */
public class C0312m2 {

    /* renamed from: a */
    private final Context f1460a;

    /* renamed from: b */
    private final TypedArray f1461b;

    /* renamed from: c */
    private TypedValue f1462c;

    private C0312m2(Context context, TypedArray typedArray) {
        this.f1460a = context;
        this.f1461b = typedArray;
    }

    /* renamed from: t */
    public static C0312m2 m1330t(Context context, int i6, int[] iArr) {
        return new C0312m2(context, context.obtainStyledAttributes(i6, iArr));
    }

    /* renamed from: u */
    public static C0312m2 m1331u(Context context, AttributeSet attributeSet, int[] iArr) {
        return new C0312m2(context, context.obtainStyledAttributes(attributeSet, iArr));
    }

    /* renamed from: v */
    public static C0312m2 m1332v(Context context, AttributeSet attributeSet, int[] iArr, int i6, int i7) {
        return new C0312m2(context, context.obtainStyledAttributes(attributeSet, iArr, i6, i7));
    }

    /* renamed from: a */
    public boolean m1333a(int i6, boolean z5) {
        return this.f1461b.getBoolean(i6, z5);
    }

    /* renamed from: b */
    public int m1334b(int i6, int i7) {
        return this.f1461b.getColor(i6, i7);
    }

    /* renamed from: c */
    public ColorStateList m1335c(int i6) {
        int resourceId;
        ColorStateList m12577a;
        return (!this.f1461b.hasValue(i6) || (resourceId = this.f1461b.getResourceId(i6, 0)) == 0 || (m12577a = C2348a.m12577a(this.f1460a, resourceId)) == null) ? this.f1461b.getColorStateList(i6) : m12577a;
    }

    /* renamed from: d */
    public float m1336d(int i6, float f6) {
        return this.f1461b.getDimension(i6, f6);
    }

    /* renamed from: e */
    public int m1337e(int i6, int i7) {
        return this.f1461b.getDimensionPixelOffset(i6, i7);
    }

    /* renamed from: f */
    public int m1338f(int i6, int i7) {
        return this.f1461b.getDimensionPixelSize(i6, i7);
    }

    /* renamed from: g */
    public Drawable m1339g(int i6) {
        int resourceId;
        return (!this.f1461b.hasValue(i6) || (resourceId = this.f1461b.getResourceId(i6, 0)) == 0) ? this.f1461b.getDrawable(i6) : C2348a.m12578b(this.f1460a, resourceId);
    }

    /* renamed from: h */
    public Drawable m1340h(int i6) {
        int resourceId;
        if (!this.f1461b.hasValue(i6) || (resourceId = this.f1461b.getResourceId(i6, 0)) == 0) {
            return null;
        }
        return C0285g.m1217b().m1222d(this.f1460a, resourceId, true);
    }

    /* renamed from: i */
    public float m1341i(int i6, float f6) {
        return this.f1461b.getFloat(i6, f6);
    }

    /* renamed from: j */
    public Typeface m1342j(int i6, int i7, C0517h.e eVar) {
        int resourceId = this.f1461b.getResourceId(i6, 0);
        if (resourceId == 0) {
            return null;
        }
        if (this.f1462c == null) {
            this.f1462c = new TypedValue();
        }
        return C0517h.m3002h(this.f1460a, resourceId, this.f1462c, i7, eVar);
    }

    /* renamed from: k */
    public int m1343k(int i6, int i7) {
        return this.f1461b.getInt(i6, i7);
    }

    /* renamed from: l */
    public int m1344l(int i6, int i7) {
        return this.f1461b.getInteger(i6, i7);
    }

    /* renamed from: m */
    public int m1345m(int i6, int i7) {
        return this.f1461b.getLayoutDimension(i6, i7);
    }

    /* renamed from: n */
    public int m1346n(int i6, int i7) {
        return this.f1461b.getResourceId(i6, i7);
    }

    /* renamed from: o */
    public String m1347o(int i6) {
        return this.f1461b.getString(i6);
    }

    /* renamed from: p */
    public CharSequence m1348p(int i6) {
        return this.f1461b.getText(i6);
    }

    /* renamed from: q */
    public CharSequence[] m1349q(int i6) {
        return this.f1461b.getTextArray(i6);
    }

    /* renamed from: r */
    public TypedArray m1350r() {
        return this.f1461b;
    }

    /* renamed from: s */
    public boolean m1351s(int i6) {
        return this.f1461b.hasValue(i6);
    }

    /* renamed from: w */
    public void m1352w() {
        this.f1461b.recycle();
    }
}
