package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.constraintlayout.core.widgets.C0396d;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.widget.C0448b;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.Arrays;
import java.util.HashMap;
import p099o.C3045b;
import p099o.InterfaceC3044a;

/* loaded from: classes.dex */
public abstract class ConstraintHelper extends View {

    /* renamed from: c */
    protected int[] f2671c;

    /* renamed from: f */
    protected int f2672f;

    /* renamed from: g */
    protected Context f2673g;

    /* renamed from: h */
    protected InterfaceC3044a f2674h;

    /* renamed from: i */
    protected boolean f2675i;

    /* renamed from: j */
    protected String f2676j;

    /* renamed from: k */
    protected String f2677k;

    /* renamed from: l */
    private View[] f2678l;

    /* renamed from: m */
    protected HashMap<Integer, String> f2679m;

    public ConstraintHelper(Context context) {
        super(context);
        this.f2671c = new int[32];
        this.f2675i = false;
        this.f2678l = null;
        this.f2679m = new HashMap<>();
        this.f2673g = context;
        mo2022o(null);
    }

    public ConstraintHelper(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2671c = new int[32];
        this.f2675i = false;
        this.f2678l = null;
        this.f2679m = new HashMap<>();
        this.f2673g = context;
        mo2022o(attributeSet);
    }

    public ConstraintHelper(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.f2671c = new int[32];
        this.f2675i = false;
        this.f2678l = null;
        this.f2679m = new HashMap<>();
        this.f2673g = context;
        mo2022o(attributeSet);
    }

    /* renamed from: e */
    private void m2556e(String str) {
        if (str == null || str.length() == 0 || this.f2673g == null) {
            return;
        }
        String trim = str.trim();
        if (getParent() instanceof ConstraintLayout) {
        }
        int m2561m = m2561m(trim);
        if (m2561m != 0) {
            this.f2679m.put(Integer.valueOf(m2561m), trim);
            m2557f(m2561m);
            return;
        }
        Log.w("ConstraintHelper", "Could not find id of \"" + trim + "\"");
    }

    /* renamed from: f */
    private void m2557f(int i6) {
        if (i6 == getId()) {
            return;
        }
        int i7 = this.f2672f + 1;
        int[] iArr = this.f2671c;
        if (i7 > iArr.length) {
            this.f2671c = Arrays.copyOf(iArr, iArr.length * 2);
        }
        int[] iArr2 = this.f2671c;
        int i8 = this.f2672f;
        iArr2[i8] = i6;
        this.f2672f = i8 + 1;
    }

    /* renamed from: g */
    private void m2558g(String str) {
        if (str == null || str.length() == 0 || this.f2673g == null) {
            return;
        }
        String trim = str.trim();
        ConstraintLayout constraintLayout = getParent() instanceof ConstraintLayout ? (ConstraintLayout) getParent() : null;
        if (constraintLayout == null) {
            Log.w("ConstraintHelper", "Parent not a ConstraintLayout");
            return;
        }
        int childCount = constraintLayout.getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = constraintLayout.getChildAt(i6);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            if ((layoutParams instanceof ConstraintLayout.LayoutParams) && trim.equals(((ConstraintLayout.LayoutParams) layoutParams).f2735c0)) {
                if (childAt.getId() == -1) {
                    Log.w("ConstraintHelper", "to use ConstraintTag view " + childAt.getClass().getSimpleName() + " must have an ID");
                } else {
                    m2557f(childAt.getId());
                }
            }
        }
    }

    /* renamed from: k */
    private int[] m2559k(View view, String str) {
        String[] split = str.split(",");
        view.getContext();
        int[] iArr = new int[split.length];
        int i6 = 0;
        for (String str2 : split) {
            int m2561m = m2561m(str2.trim());
            if (m2561m != 0) {
                iArr[i6] = m2561m;
                i6++;
            }
        }
        return i6 != split.length ? Arrays.copyOf(iArr, i6) : iArr;
    }

    /* renamed from: l */
    private int m2560l(ConstraintLayout constraintLayout, String str) {
        Resources resources;
        String str2;
        if (str == null || constraintLayout == null || (resources = this.f2673g.getResources()) == null) {
            return 0;
        }
        int childCount = constraintLayout.getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = constraintLayout.getChildAt(i6);
            if (childAt.getId() != -1) {
                try {
                    str2 = resources.getResourceEntryName(childAt.getId());
                } catch (Resources.NotFoundException unused) {
                    str2 = null;
                }
                if (str.equals(str2)) {
                    return childAt.getId();
                }
            }
        }
        return 0;
    }

    /* renamed from: m */
    private int m2561m(String str) {
        ConstraintLayout constraintLayout = getParent() instanceof ConstraintLayout ? (ConstraintLayout) getParent() : null;
        int i6 = 0;
        if (isInEditMode() && constraintLayout != null) {
            Object m2579j = constraintLayout.m2579j(0, str);
            if (m2579j instanceof Integer) {
                i6 = ((Integer) m2579j).intValue();
            }
        }
        if (i6 == 0 && constraintLayout != null) {
            i6 = m2560l(constraintLayout, str);
        }
        if (i6 == 0) {
            try {
                i6 = C0450d.class.getField(str).getInt(null);
            } catch (Exception unused) {
            }
        }
        return i6 == 0 ? this.f2673g.getResources().getIdentifier(str, "id", this.f2673g.getPackageName()) : i6;
    }

    public int[] getReferencedIds() {
        return Arrays.copyOf(this.f2671c, this.f2672f);
    }

    /* renamed from: h */
    protected void m2562h() {
        ViewParent parent = getParent();
        if (parent == null || !(parent instanceof ConstraintLayout)) {
            return;
        }
        m2563i((ConstraintLayout) parent);
    }

    /* renamed from: i */
    protected void m2563i(ConstraintLayout constraintLayout) {
        int visibility = getVisibility();
        float elevation = getElevation();
        for (int i6 = 0; i6 < this.f2672f; i6++) {
            View m2580o = constraintLayout.m2580o(this.f2671c[i6]);
            if (m2580o != null) {
                m2580o.setVisibility(visibility);
                if (elevation > 0.0f) {
                    m2580o.setTranslationZ(m2580o.getTranslationZ() + elevation);
                }
            }
        }
    }

    /* renamed from: j */
    protected void mo2028j(ConstraintLayout constraintLayout) {
    }

    /* renamed from: n */
    protected View[] m2564n(ConstraintLayout constraintLayout) {
        View[] viewArr = this.f2678l;
        if (viewArr == null || viewArr.length != this.f2672f) {
            this.f2678l = new View[this.f2672f];
        }
        for (int i6 = 0; i6 < this.f2672f; i6++) {
            this.f2678l[i6] = constraintLayout.m2580o(this.f2671c[i6]);
        }
        return this.f2678l;
    }

    /* renamed from: o */
    protected void mo2022o(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C0451e.ConstraintLayout_Layout);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = obtainStyledAttributes.getIndex(i6);
                if (index == C0451e.ConstraintLayout_Layout_constraint_referenced_ids) {
                    String string = obtainStyledAttributes.getString(index);
                    this.f2676j = string;
                    setIds(string);
                } else if (index == C0451e.ConstraintLayout_Layout_constraint_referenced_tags) {
                    String string2 = obtainStyledAttributes.getString(index);
                    this.f2677k = string2;
                    setReferenceTags(string2);
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        String str = this.f2676j;
        if (str != null) {
            setIds(str);
        }
        String str2 = this.f2677k;
        if (str2 != null) {
            setReferenceTags(str2);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
    }

    @Override // android.view.View
    protected void onMeasure(int i6, int i7) {
        if (this.f2675i) {
            super.onMeasure(i6, i7);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    /* renamed from: p */
    public void mo2023p(C0448b.a aVar, C3045b c3045b, ConstraintLayout.LayoutParams layoutParams, SparseArray<ConstraintWidget> sparseArray) {
        C0448b.b bVar = aVar.f2843e;
        int[] iArr = bVar.f2907k0;
        if (iArr != null) {
            setReferencedIds(iArr);
        } else {
            String str = bVar.f2909l0;
            if (str != null) {
                if (str.length() > 0) {
                    C0448b.b bVar2 = aVar.f2843e;
                    bVar2.f2907k0 = m2559k(this, bVar2.f2909l0);
                } else {
                    aVar.f2843e.f2907k0 = null;
                }
            }
        }
        if (c3045b == null) {
            return;
        }
        c3045b.mo15279b();
        if (aVar.f2843e.f2907k0 == null) {
            return;
        }
        int i6 = 0;
        while (true) {
            int[] iArr2 = aVar.f2843e.f2907k0;
            if (i6 >= iArr2.length) {
                return;
            }
            ConstraintWidget constraintWidget = sparseArray.get(iArr2[i6]);
            if (constraintWidget != null) {
                c3045b.mo15280c(constraintWidget);
            }
            i6++;
        }
    }

    /* renamed from: q */
    public void mo2024q(ConstraintWidget constraintWidget, boolean z5) {
    }

    /* renamed from: r */
    public void mo2029r(ConstraintLayout constraintLayout) {
    }

    /* renamed from: s */
    public void m2565s(ConstraintLayout constraintLayout) {
    }

    protected void setIds(String str) {
        this.f2676j = str;
        if (str == null) {
            return;
        }
        int i6 = 0;
        this.f2672f = 0;
        while (true) {
            int indexOf = str.indexOf(44, i6);
            if (indexOf == -1) {
                m2556e(str.substring(i6));
                return;
            } else {
                m2556e(str.substring(i6, indexOf));
                i6 = indexOf + 1;
            }
        }
    }

    protected void setReferenceTags(String str) {
        this.f2677k = str;
        if (str == null) {
            return;
        }
        int i6 = 0;
        this.f2672f = 0;
        while (true) {
            int indexOf = str.indexOf(44, i6);
            if (indexOf == -1) {
                m2558g(str.substring(i6));
                return;
            } else {
                m2558g(str.substring(i6, indexOf));
                i6 = indexOf + 1;
            }
        }
    }

    public void setReferencedIds(int[] iArr) {
        this.f2676j = null;
        this.f2672f = 0;
        for (int i6 : iArr) {
            m2557f(i6);
        }
    }

    @Override // android.view.View
    public void setTag(int i6, Object obj) {
        super.setTag(i6, obj);
        if (obj == null && this.f2676j == null) {
            m2557f(i6);
        }
    }

    /* renamed from: t */
    public void mo2030t(ConstraintLayout constraintLayout) {
    }

    /* renamed from: u */
    public void mo2035u(C0396d c0396d, InterfaceC3044a interfaceC3044a, SparseArray<ConstraintWidget> sparseArray) {
        interfaceC3044a.mo15279b();
        for (int i6 = 0; i6 < this.f2672f; i6++) {
            interfaceC3044a.mo15280c(sparseArray.get(this.f2671c[i6]));
        }
    }

    /* renamed from: v */
    public void m2566v(ConstraintLayout constraintLayout) {
        String str;
        int m2560l;
        if (isInEditMode()) {
            setIds(this.f2676j);
        }
        InterfaceC3044a interfaceC3044a = this.f2674h;
        if (interfaceC3044a == null) {
            return;
        }
        interfaceC3044a.mo15279b();
        for (int i6 = 0; i6 < this.f2672f; i6++) {
            int i7 = this.f2671c[i6];
            View m2580o = constraintLayout.m2580o(i7);
            if (m2580o == null && (m2560l = m2560l(constraintLayout, (str = this.f2679m.get(Integer.valueOf(i7))))) != 0) {
                this.f2671c[i6] = m2560l;
                this.f2679m.put(Integer.valueOf(m2560l), str);
                m2580o = constraintLayout.m2580o(m2560l);
            }
            if (m2580o != null) {
                this.f2674h.mo15280c(constraintLayout.m2581p(m2580o));
            }
        }
        this.f2674h.mo2007a(constraintLayout.f2684g);
    }

    /* renamed from: w */
    public void m2567w() {
        if (this.f2674h == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.LayoutParams) {
            ((ConstraintLayout.LayoutParams) layoutParams).f2773v0 = (ConstraintWidget) this.f2674h;
        }
    }
}
