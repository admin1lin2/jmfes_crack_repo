package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.appcompat.view.menu.InterfaceC0175n;
import androidx.appcompat.widget.C0312m2;
import androidx.core.view.C0664b1;
import p014c.C1358a;
import p014c.C1363f;
import p014c.C1364g;
import p014c.C1367j;

/* loaded from: classes.dex */
public class ListMenuItemView extends LinearLayout implements InterfaceC0175n.a, AbsListView.SelectionBoundsAdjuster {

    /* renamed from: c */
    private C0170i f636c;

    /* renamed from: f */
    private ImageView f637f;

    /* renamed from: g */
    private RadioButton f638g;

    /* renamed from: h */
    private TextView f639h;

    /* renamed from: i */
    private CheckBox f640i;

    /* renamed from: j */
    private TextView f641j;

    /* renamed from: k */
    private ImageView f642k;

    /* renamed from: l */
    private ImageView f643l;

    /* renamed from: m */
    private LinearLayout f644m;

    /* renamed from: n */
    private Drawable f645n;

    /* renamed from: o */
    private int f646o;

    /* renamed from: p */
    private Context f647p;

    /* renamed from: q */
    private boolean f648q;

    /* renamed from: r */
    private Drawable f649r;

    /* renamed from: s */
    private boolean f650s;

    /* renamed from: t */
    private LayoutInflater f651t;

    /* renamed from: u */
    private boolean f652u;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C1358a.listMenuViewStyle);
    }

    public ListMenuItemView(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet);
        C0312m2 m1332v = C0312m2.m1332v(getContext(), attributeSet, C1367j.MenuView, i6, 0);
        this.f645n = m1332v.m1339g(C1367j.MenuView_android_itemBackground);
        this.f646o = m1332v.m1346n(C1367j.MenuView_android_itemTextAppearance, -1);
        this.f648q = m1332v.m1333a(C1367j.MenuView_preserveIconSpacing, false);
        this.f647p = context;
        this.f649r = m1332v.m1339g(C1367j.MenuView_subMenuArrow);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{R.attr.divider}, C1358a.dropDownListViewStyle, 0);
        this.f650s = obtainStyledAttributes.hasValue(0);
        m1332v.m1352w();
        obtainStyledAttributes.recycle();
    }

    /* renamed from: a */
    private void m621a(View view) {
        m622b(view, -1);
    }

    /* renamed from: b */
    private void m622b(View view, int i6) {
        LinearLayout linearLayout = this.f644m;
        if (linearLayout != null) {
            linearLayout.addView(view, i6);
        } else {
            addView(view, i6);
        }
    }

    /* renamed from: e */
    private void m623e() {
        CheckBox checkBox = (CheckBox) getInflater().inflate(C1364g.abc_list_menu_item_checkbox, (ViewGroup) this, false);
        this.f640i = checkBox;
        m621a(checkBox);
    }

    /* renamed from: f */
    private void m624f() {
        ImageView imageView = (ImageView) getInflater().inflate(C1364g.abc_list_menu_item_icon, (ViewGroup) this, false);
        this.f637f = imageView;
        m622b(imageView, 0);
    }

    /* renamed from: g */
    private void m625g() {
        RadioButton radioButton = (RadioButton) getInflater().inflate(C1364g.abc_list_menu_item_radio, (ViewGroup) this, false);
        this.f638g = radioButton;
        m621a(radioButton);
    }

    private LayoutInflater getInflater() {
        if (this.f651t == null) {
            this.f651t = LayoutInflater.from(getContext());
        }
        return this.f651t;
    }

    private void setSubMenuArrowVisible(boolean z5) {
        ImageView imageView = this.f642k;
        if (imageView != null) {
            imageView.setVisibility(z5 ? 0 : 8);
        }
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.f643l;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f643l.getLayoutParams();
        rect.top += this.f643l.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0175n.a
    /* renamed from: c */
    public boolean mo613c() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0175n.a
    /* renamed from: d */
    public void mo614d(C0170i c0170i, int i6) {
        this.f636c = c0170i;
        setVisibility(c0170i.isVisible() ? 0 : 8);
        setTitle(c0170i.m758i(this));
        setCheckable(c0170i.isCheckable());
        setShortcut(c0170i.m752A(), c0170i.m756g());
        setIcon(c0170i.getIcon());
        setEnabled(c0170i.isEnabled());
        setSubMenuArrowVisible(c0170i.hasSubMenu());
        setContentDescription(c0170i.getContentDescription());
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0175n.a
    public C0170i getItemData() {
        return this.f636c;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        C0664b1.m3646y0(this, this.f645n);
        TextView textView = (TextView) findViewById(C1363f.title);
        this.f639h = textView;
        int i6 = this.f646o;
        if (i6 != -1) {
            textView.setTextAppearance(this.f647p, i6);
        }
        this.f641j = (TextView) findViewById(C1363f.shortcut);
        ImageView imageView = (ImageView) findViewById(C1363f.submenuarrow);
        this.f642k = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.f649r);
        }
        this.f643l = (ImageView) findViewById(C1363f.group_divider);
        this.f644m = (LinearLayout) findViewById(C1363f.content);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i6, int i7) {
        if (this.f637f != null && this.f648q) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f637f.getLayoutParams();
            int i8 = layoutParams.height;
            if (i8 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i8;
            }
        }
        super.onMeasure(i6, i7);
    }

    public void setCheckable(boolean z5) {
        CompoundButton compoundButton;
        View view;
        if (!z5 && this.f638g == null && this.f640i == null) {
            return;
        }
        if (this.f636c.m762m()) {
            if (this.f638g == null) {
                m625g();
            }
            compoundButton = this.f638g;
            view = this.f640i;
        } else {
            if (this.f640i == null) {
                m623e();
            }
            compoundButton = this.f640i;
            view = this.f638g;
        }
        if (z5) {
            compoundButton.setChecked(this.f636c.isChecked());
            if (compoundButton.getVisibility() != 0) {
                compoundButton.setVisibility(0);
            }
            if (view == null || view.getVisibility() == 8) {
                return;
            }
            view.setVisibility(8);
            return;
        }
        CheckBox checkBox = this.f640i;
        if (checkBox != null) {
            checkBox.setVisibility(8);
        }
        RadioButton radioButton = this.f638g;
        if (radioButton != null) {
            radioButton.setVisibility(8);
        }
    }

    public void setChecked(boolean z5) {
        CompoundButton compoundButton;
        if (this.f636c.m762m()) {
            if (this.f638g == null) {
                m625g();
            }
            compoundButton = this.f638g;
        } else {
            if (this.f640i == null) {
                m623e();
            }
            compoundButton = this.f640i;
        }
        compoundButton.setChecked(z5);
    }

    public void setForceShowIcon(boolean z5) {
        this.f652u = z5;
        this.f648q = z5;
    }

    public void setGroupDividerEnabled(boolean z5) {
        ImageView imageView = this.f643l;
        if (imageView != null) {
            imageView.setVisibility((this.f650s || !z5) ? 8 : 0);
        }
    }

    public void setIcon(Drawable drawable) {
        boolean z5 = this.f636c.m775z() || this.f652u;
        if (z5 || this.f648q) {
            ImageView imageView = this.f637f;
            if (imageView == null && drawable == null && !this.f648q) {
                return;
            }
            if (imageView == null) {
                m624f();
            }
            if (drawable == null && !this.f648q) {
                this.f637f.setVisibility(8);
                return;
            }
            ImageView imageView2 = this.f637f;
            if (!z5) {
                drawable = null;
            }
            imageView2.setImageDrawable(drawable);
            if (this.f637f.getVisibility() != 0) {
                this.f637f.setVisibility(0);
            }
        }
    }

    public void setShortcut(boolean z5, char c6) {
        int i6 = (z5 && this.f636c.m752A()) ? 0 : 8;
        if (i6 == 0) {
            this.f641j.setText(this.f636c.m757h());
        }
        if (this.f641j.getVisibility() != i6) {
            this.f641j.setVisibility(i6);
        }
    }

    public void setTitle(CharSequence charSequence) {
        int i6;
        TextView textView;
        if (charSequence != null) {
            this.f639h.setText(charSequence);
            if (this.f639h.getVisibility() == 0) {
                return;
            }
            textView = this.f639h;
            i6 = 0;
        } else {
            i6 = 8;
            if (this.f639h.getVisibility() == 8) {
                return;
            } else {
                textView = this.f639h;
            }
        }
        textView.setVisibility(i6);
    }
}
