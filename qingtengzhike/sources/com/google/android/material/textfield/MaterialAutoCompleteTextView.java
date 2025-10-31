package com.google.android.material.textfield;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Filterable;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatAutoCompleteTextView;
import androidx.appcompat.widget.ListPopupWindow;
import androidx.core.graphics.drawable.C0537a;
import androidx.core.view.C0664b1;
import com.google.android.material.internal.C1690a0;
import com.google.android.material.internal.C1702i;
import p004a3.C0014d;
import p040f3.C2441a;
import p088m2.C2969c;
import p088m2.C2971e;
import p088m2.C2975i;
import p088m2.C2978l;
import p088m2.C2979m;
import p128s2.C3322a;

/* loaded from: classes.dex */
public class MaterialAutoCompleteTextView extends AppCompatAutoCompleteTextView {

    /* renamed from: i */
    private final ListPopupWindow f8749i;

    /* renamed from: j */
    private final AccessibilityManager f8750j;

    /* renamed from: k */
    private final Rect f8751k;

    /* renamed from: l */
    private final int f8752l;

    /* renamed from: m */
    private final float f8753m;

    /* renamed from: n */
    private int f8754n;

    /* renamed from: o */
    private ColorStateList f8755o;

    /* renamed from: com.google.android.material.textfield.MaterialAutoCompleteTextView$a */
    class C1827a implements AdapterView.OnItemClickListener {
        C1827a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i6, long j6) {
            MaterialAutoCompleteTextView materialAutoCompleteTextView = MaterialAutoCompleteTextView.this;
            MaterialAutoCompleteTextView.this.m10585j(i6 < 0 ? materialAutoCompleteTextView.f8749i.m981v() : materialAutoCompleteTextView.getAdapter().getItem(i6));
            AdapterView.OnItemClickListener onItemClickListener = MaterialAutoCompleteTextView.this.getOnItemClickListener();
            if (onItemClickListener != null) {
                if (view == null || i6 < 0) {
                    view = MaterialAutoCompleteTextView.this.f8749i.m984y();
                    i6 = MaterialAutoCompleteTextView.this.f8749i.m983x();
                    j6 = MaterialAutoCompleteTextView.this.f8749i.m982w();
                }
                onItemClickListener.onItemClick(MaterialAutoCompleteTextView.this.f8749i.mo663h(), view, i6, j6);
            }
            MaterialAutoCompleteTextView.this.f8749i.dismiss();
        }
    }

    /* renamed from: com.google.android.material.textfield.MaterialAutoCompleteTextView$b */
    private class C1828b<T> extends ArrayAdapter<String> {

        /* renamed from: c */
        private ColorStateList f8757c;

        /* renamed from: f */
        private ColorStateList f8758f;

        C1828b(Context context, int i6, String[] strArr) {
            super(context, i6, strArr);
            m10591f();
        }

        /* renamed from: a */
        private ColorStateList m10586a() {
            if (!m10588c() || !m10589d()) {
                return null;
            }
            int[] iArr = {R.attr.state_hovered, -16842919};
            int[] iArr2 = {R.attr.state_selected, -16842919};
            return new ColorStateList(new int[][]{iArr2, iArr, new int[0]}, new int[]{C3322a.m16674i(MaterialAutoCompleteTextView.this.f8754n, MaterialAutoCompleteTextView.this.f8755o.getColorForState(iArr2, 0)), C3322a.m16674i(MaterialAutoCompleteTextView.this.f8754n, MaterialAutoCompleteTextView.this.f8755o.getColorForState(iArr, 0)), MaterialAutoCompleteTextView.this.f8754n});
        }

        /* renamed from: b */
        private Drawable m10587b() {
            if (!m10588c()) {
                return null;
            }
            ColorDrawable colorDrawable = new ColorDrawable(MaterialAutoCompleteTextView.this.f8754n);
            if (this.f8758f == null) {
                return colorDrawable;
            }
            C0537a.m3111o(colorDrawable, this.f8757c);
            return new RippleDrawable(this.f8758f, colorDrawable, null);
        }

        /* renamed from: c */
        private boolean m10588c() {
            return MaterialAutoCompleteTextView.this.f8754n != 0;
        }

        /* renamed from: d */
        private boolean m10589d() {
            return MaterialAutoCompleteTextView.this.f8755o != null;
        }

        /* renamed from: e */
        private ColorStateList m10590e() {
            if (!m10589d()) {
                return null;
            }
            int[] iArr = {R.attr.state_pressed};
            return new ColorStateList(new int[][]{iArr, new int[0]}, new int[]{MaterialAutoCompleteTextView.this.f8755o.getColorForState(iArr, 0), 0});
        }

        /* renamed from: f */
        void m10591f() {
            this.f8758f = m10590e();
            this.f8757c = m10586a();
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int i6, View view, ViewGroup viewGroup) {
            View view2 = super.getView(i6, view, viewGroup);
            if (view2 instanceof TextView) {
                TextView textView = (TextView) view2;
                C0664b1.m3646y0(textView, MaterialAutoCompleteTextView.this.getText().toString().contentEquals(textView.getText()) ? m10587b() : null);
            }
            return view2;
        }
    }

    public MaterialAutoCompleteTextView(Context context) {
        this(context, null);
    }

    public MaterialAutoCompleteTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2969c.autoCompleteTextViewStyle);
    }

    public MaterialAutoCompleteTextView(Context context, AttributeSet attributeSet, int i6) {
        super(C2441a.m13271c(context, attributeSet, i6, 0), attributeSet, i6);
        this.f8751k = new Rect();
        Context context2 = getContext();
        TypedArray m9678i = C1690a0.m9678i(context2, attributeSet, C2979m.MaterialAutoCompleteTextView, i6, C2978l.Widget_AppCompat_AutoCompleteTextView, new int[0]);
        int i7 = C2979m.MaterialAutoCompleteTextView_android_inputType;
        if (m9678i.hasValue(i7) && m9678i.getInt(i7, 0) == 0) {
            setKeyListener(null);
        }
        this.f8752l = m9678i.getResourceId(C2979m.MaterialAutoCompleteTextView_simpleItemLayout, C2975i.mtrl_auto_complete_simple_item);
        this.f8753m = m9678i.getDimensionPixelOffset(C2979m.MaterialAutoCompleteTextView_android_popupElevation, C2971e.mtrl_exposed_dropdown_menu_popup_elevation);
        this.f8754n = m9678i.getColor(C2979m.MaterialAutoCompleteTextView_simpleItemSelectedColor, 0);
        this.f8755o = C0014d.m102a(context2, m9678i, C2979m.MaterialAutoCompleteTextView_simpleItemSelectedRippleColor);
        this.f8750j = (AccessibilityManager) context2.getSystemService("accessibility");
        ListPopupWindow listPopupWindow = new ListPopupWindow(context2);
        this.f8749i = listPopupWindow;
        listPopupWindow.m964J(true);
        listPopupWindow.m958D(this);
        listPopupWindow.m963I(2);
        listPopupWindow.mo926p(getAdapter());
        listPopupWindow.m966L(new C1827a());
        int i8 = C2979m.MaterialAutoCompleteTextView_simpleItems;
        if (m9678i.hasValue(i8)) {
            setSimpleItems(m9678i.getResourceId(i8, 0));
        }
        m9678i.recycle();
    }

    /* renamed from: f */
    private TextInputLayout m10581f() {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof TextInputLayout) {
                return (TextInputLayout) parent;
            }
        }
        return null;
    }

    /* renamed from: g */
    private boolean m10582g() {
        AccessibilityManager accessibilityManager = this.f8750j;
        return accessibilityManager != null && accessibilityManager.isTouchExplorationEnabled();
    }

    /* renamed from: h */
    private int m10583h() {
        ListAdapter adapter = getAdapter();
        TextInputLayout m10581f = m10581f();
        int i6 = 0;
        if (adapter == null || m10581f == null) {
            return 0;
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int min = Math.min(adapter.getCount(), Math.max(0, this.f8749i.m983x()) + 15);
        View view = null;
        int i7 = 0;
        for (int max = Math.max(0, min - 15); max < min; max++) {
            int itemViewType = adapter.getItemViewType(max);
            if (itemViewType != i6) {
                view = null;
                i6 = itemViewType;
            }
            view = adapter.getView(max, view, m10581f);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(makeMeasureSpec, makeMeasureSpec2);
            i7 = Math.max(i7, view.getMeasuredWidth());
        }
        Drawable m974g = this.f8749i.m974g();
        if (m974g != null) {
            m974g.getPadding(this.f8751k);
            Rect rect = this.f8751k;
            i7 += rect.left + rect.right;
        }
        return i7 + m10581f.getEndIconView().getMeasuredWidth();
    }

    /* renamed from: i */
    private void m10584i() {
        TextInputLayout m10581f = m10581f();
        if (m10581f != null) {
            m10581f.m10666n0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public <T extends ListAdapter & Filterable> void m10585j(Object obj) {
        setText(convertSelectionToString(obj), false);
    }

    @Override // android.widget.AutoCompleteTextView
    public void dismissDropDown() {
        if (m10582g()) {
            this.f8749i.dismiss();
        } else {
            super.dismissDropDown();
        }
    }

    @Override // android.widget.TextView
    public CharSequence getHint() {
        TextInputLayout m10581f = m10581f();
        return (m10581f == null || !m10581f.m10657P()) ? super.getHint() : m10581f.getHint();
    }

    public float getPopupElevation() {
        return this.f8753m;
    }

    public int getSimpleItemSelectedColor() {
        return this.f8754n;
    }

    public ColorStateList getSimpleItemSelectedRippleColor() {
        return this.f8755o;
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        TextInputLayout m10581f = m10581f();
        if (m10581f != null && m10581f.m10657P() && super.getHint() == null && C1702i.m9816c()) {
            setHint("");
        }
    }

    @Override // android.widget.AutoCompleteTextView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f8749i.dismiss();
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int i6, int i7) {
        super.onMeasure(i6, i7);
        if (View.MeasureSpec.getMode(i6) == Integer.MIN_VALUE) {
            setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), m10583h()), View.MeasureSpec.getSize(i6)), getMeasuredHeight());
        }
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    public void onWindowFocusChanged(boolean z5) {
        if (m10582g()) {
            return;
        }
        super.onWindowFocusChanged(z5);
    }

    @Override // android.widget.AutoCompleteTextView
    public <T extends ListAdapter & Filterable> void setAdapter(T t5) {
        super.setAdapter(t5);
        this.f8749i.mo926p(getAdapter());
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundDrawable(Drawable drawable) {
        super.setDropDownBackgroundDrawable(drawable);
        ListPopupWindow listPopupWindow = this.f8749i;
        if (listPopupWindow != null) {
            listPopupWindow.m972b(drawable);
        }
    }

    @Override // android.widget.AutoCompleteTextView
    public void setOnItemSelectedListener(AdapterView.OnItemSelectedListener onItemSelectedListener) {
        super.setOnItemSelectedListener(onItemSelectedListener);
        this.f8749i.m967M(getOnItemSelectedListener());
    }

    @Override // android.widget.TextView
    public void setRawInputType(int i6) {
        super.setRawInputType(i6);
        m10584i();
    }

    public void setSimpleItemSelectedColor(int i6) {
        this.f8754n = i6;
        if (getAdapter() instanceof C1828b) {
            ((C1828b) getAdapter()).m10591f();
        }
    }

    public void setSimpleItemSelectedRippleColor(ColorStateList colorStateList) {
        this.f8755o = colorStateList;
        if (getAdapter() instanceof C1828b) {
            ((C1828b) getAdapter()).m10591f();
        }
    }

    public void setSimpleItems(int i6) {
        setSimpleItems(getResources().getStringArray(i6));
    }

    public void setSimpleItems(String[] strArr) {
        setAdapter(new C1828b(getContext(), this.f8752l, strArr));
    }

    @Override // android.widget.AutoCompleteTextView
    public void showDropDown() {
        if (m10582g()) {
            this.f8749i.mo660a();
        } else {
            super.showDropDown();
        }
    }
}
