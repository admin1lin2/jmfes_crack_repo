package com.google.android.material.datepicker;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.C0623a;
import androidx.core.view.C0664b1;
import androidx.core.view.C0708i3;
import androidx.core.view.InterfaceC0758s0;
import androidx.core.view.accessibility.C0634c0;
import androidx.fragment.app.AbstractC0937y;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC0910c;
import com.google.android.material.datepicker.CalendarConstraints;
import com.google.android.material.internal.C1697e;
import com.google.android.material.internal.C1698e0;
import com.google.android.material.internal.CheckableImageButton;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p004a3.C0012b;
import p022d.C2348a;
import p026d3.C2365h;
import p088m2.C2969c;
import p088m2.C2971e;
import p088m2.C2972f;
import p088m2.C2973g;
import p088m2.C2975i;
import p088m2.C2977k;
import p088m2.C2978l;
import p134t2.ViewOnTouchListenerC3363a;

/* renamed from: com.google.android.material.datepicker.k */
/* loaded from: classes.dex */
public final class C1643k<S> extends DialogInterfaceOnCancelListenerC0910c {

    /* renamed from: W0 */
    static final Object f7663W0 = "CONFIRM_BUTTON_TAG";

    /* renamed from: X0 */
    static final Object f7664X0 = "CANCEL_BUTTON_TAG";

    /* renamed from: Y0 */
    static final Object f7665Y0 = "TOGGLE_BUTTON_TAG";

    /* renamed from: A0 */
    private int f7666A0;

    /* renamed from: B0 */
    private DateSelector<S> f7667B0;

    /* renamed from: C0 */
    private AbstractC1649q<S> f7668C0;

    /* renamed from: D0 */
    private CalendarConstraints f7669D0;

    /* renamed from: E0 */
    private DayViewDecorator f7670E0;

    /* renamed from: F0 */
    private MaterialCalendar<S> f7671F0;

    /* renamed from: G0 */
    private int f7672G0;

    /* renamed from: H0 */
    private CharSequence f7673H0;

    /* renamed from: I0 */
    private boolean f7674I0;

    /* renamed from: J0 */
    private int f7675J0;

    /* renamed from: K0 */
    private int f7676K0;

    /* renamed from: L0 */
    private CharSequence f7677L0;

    /* renamed from: M0 */
    private int f7678M0;

    /* renamed from: N0 */
    private CharSequence f7679N0;

    /* renamed from: O0 */
    private TextView f7680O0;

    /* renamed from: P0 */
    private TextView f7681P0;

    /* renamed from: Q0 */
    private CheckableImageButton f7682Q0;

    /* renamed from: R0 */
    private C2365h f7683R0;

    /* renamed from: S0 */
    private Button f7684S0;

    /* renamed from: T0 */
    private boolean f7685T0;

    /* renamed from: U0 */
    private CharSequence f7686U0;

    /* renamed from: V0 */
    private CharSequence f7687V0;

    /* renamed from: w0 */
    private final LinkedHashSet<InterfaceC1644l<? super S>> f7688w0 = new LinkedHashSet<>();

    /* renamed from: x0 */
    private final LinkedHashSet<View.OnClickListener> f7689x0 = new LinkedHashSet<>();

    /* renamed from: y0 */
    private final LinkedHashSet<DialogInterface.OnCancelListener> f7690y0 = new LinkedHashSet<>();

    /* renamed from: z0 */
    private final LinkedHashSet<DialogInterface.OnDismissListener> f7691z0 = new LinkedHashSet<>();

    /* renamed from: com.google.android.material.datepicker.k$a */
    class a implements View.OnClickListener {
        a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Iterator it = C1643k.this.f7688w0.iterator();
            while (it.hasNext()) {
                ((InterfaceC1644l) it.next()).m9383a(C1643k.this.m9379h2());
            }
            C1643k.this.m4952I1();
        }
    }

    /* renamed from: com.google.android.material.datepicker.k$b */
    class b extends C0623a {
        b() {
        }

        @Override // androidx.core.view.C0623a
        /* renamed from: g */
        public void mo3371g(View view, C0634c0 c0634c0) {
            super.mo3371g(view, c0634c0);
            c0634c0.m3461g0(C1643k.this.m9365c2().mo9245l() + ", " + ((Object) c0634c0.m3488x()));
        }
    }

    /* renamed from: com.google.android.material.datepicker.k$c */
    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Iterator it = C1643k.this.f7689x0.iterator();
            while (it.hasNext()) {
                ((View.OnClickListener) it.next()).onClick(view);
            }
            C1643k.this.m4952I1();
        }
    }

    /* renamed from: com.google.android.material.datepicker.k$d */
    class d implements InterfaceC0758s0 {

        /* renamed from: a */
        final /* synthetic */ int f7695a;

        /* renamed from: b */
        final /* synthetic */ View f7696b;

        /* renamed from: c */
        final /* synthetic */ int f7697c;

        d(int i6, View view, int i7) {
            this.f7695a = i6;
            this.f7696b = view;
            this.f7697c = i7;
        }

        @Override // androidx.core.view.InterfaceC0758s0
        /* renamed from: a */
        public C0708i3 mo417a(View view, C0708i3 c0708i3) {
            int i6 = c0708i3.m3889f(C0708i3.m.m3944d()).f3175b;
            if (this.f7695a >= 0) {
                this.f7696b.getLayoutParams().height = this.f7695a + i6;
                View view2 = this.f7696b;
                view2.setLayoutParams(view2.getLayoutParams());
            }
            View view3 = this.f7696b;
            view3.setPadding(view3.getPaddingLeft(), this.f7697c + i6, this.f7696b.getPaddingRight(), this.f7696b.getPaddingBottom());
            return c0708i3;
        }
    }

    /* renamed from: com.google.android.material.datepicker.k$e */
    class e extends AbstractC1648p<S> {
        e() {
        }

        @Override // com.google.android.material.datepicker.AbstractC1648p
        /* renamed from: a */
        public void mo9381a() {
            C1643k.this.f7684S0.setEnabled(false);
        }

        @Override // com.google.android.material.datepicker.AbstractC1648p
        /* renamed from: b */
        public void mo9382b(S s5) {
            C1643k c1643k = C1643k.this;
            c1643k.m9380p2(c1643k.m9378f2());
            C1643k.this.f7684S0.setEnabled(C1643k.this.m9365c2().mo9240g());
        }
    }

    /* renamed from: com.google.android.material.datepicker.k$f */
    class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C1643k.this.f7684S0.setEnabled(C1643k.this.m9365c2().mo9240g());
            C1643k.this.f7682Q0.toggle();
            C1643k c1643k = C1643k.this;
            c1643k.m9377r2(c1643k.f7682Q0);
            C1643k.this.m9375o2();
        }
    }

    /* renamed from: a2 */
    private static Drawable m9363a2(Context context) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_checked}, C2348a.m12578b(context, C2972f.material_ic_calendar_black_24dp));
        stateListDrawable.addState(new int[0], C2348a.m12578b(context, C2972f.material_ic_edit_black_24dp));
        return stateListDrawable;
    }

    /* renamed from: b2 */
    private void m9364b2(Window window) {
        if (this.f7685T0) {
            return;
        }
        View findViewById = m4650r1().findViewById(C2973g.fullscreen_header);
        C1697e.m9787a(window, true, C1698e0.m9798f(findViewById), null);
        C0664b1.m3568J0(findViewById, new d(findViewById.getLayoutParams().height, findViewById, findViewById.getPaddingTop()));
        this.f7685T0 = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c2 */
    public DateSelector<S> m9365c2() {
        if (this.f7667B0 == null) {
            this.f7667B0 = (DateSelector) m4640o().getParcelable("DATE_SELECTOR_KEY");
        }
        return this.f7667B0;
    }

    /* renamed from: d2 */
    private static CharSequence m9366d2(CharSequence charSequence) {
        if (charSequence == null) {
            return null;
        }
        String[] split = TextUtils.split(String.valueOf(charSequence), "\n");
        return split.length > 1 ? split[0] : charSequence;
    }

    /* renamed from: e2 */
    private String m9367e2() {
        return m9365c2().mo9236a(m4647q1());
    }

    /* renamed from: g2 */
    private static int m9368g2(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(C2971e.mtrl_calendar_content_padding);
        int i6 = Month.m9289o().f7608h;
        return (dimensionPixelOffset * 2) + (resources.getDimensionPixelSize(C2971e.mtrl_calendar_day_width) * i6) + ((i6 - 1) * resources.getDimensionPixelOffset(C2971e.mtrl_calendar_month_horizontal_padding));
    }

    /* renamed from: i2 */
    private int m9369i2(Context context) {
        int i6 = this.f7666A0;
        return i6 != 0 ? i6 : m9365c2().mo9238c(context);
    }

    /* renamed from: j2 */
    private void m9370j2(Context context) {
        this.f7682Q0.setTag(f7665Y0);
        this.f7682Q0.setImageDrawable(m9363a2(context));
        this.f7682Q0.setChecked(this.f7675J0 != 0);
        C0664b1.m3638u0(this.f7682Q0, null);
        m9377r2(this.f7682Q0);
        this.f7682Q0.setOnClickListener(new f());
    }

    /* renamed from: k2 */
    static boolean m9371k2(Context context) {
        return m9374n2(context, R.attr.windowFullscreen);
    }

    /* renamed from: l2 */
    private boolean m9372l2() {
        return m4579M().getConfiguration().orientation == 2;
    }

    /* renamed from: m2 */
    static boolean m9373m2(Context context) {
        return m9374n2(context, C2969c.nestedScrollable);
    }

    /* renamed from: n2 */
    static boolean m9374n2(Context context, int i6) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(C0012b.m98d(context, C2969c.materialCalendarStyle, MaterialCalendar.class.getCanonicalName()), new int[]{i6});
        boolean z5 = obtainStyledAttributes.getBoolean(0, false);
        obtainStyledAttributes.recycle();
        return z5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o2 */
    public void m9375o2() {
        int m9369i2 = m9369i2(m4647q1());
        this.f7671F0 = MaterialCalendar.m9269X1(m9365c2(), m9369i2, this.f7669D0, this.f7670E0);
        boolean isChecked = this.f7682Q0.isChecked();
        this.f7668C0 = isChecked ? C1645m.m9384H1(m9365c2(), m9369i2, this.f7669D0) : this.f7671F0;
        m9376q2(isChecked);
        m9380p2(m9378f2());
        AbstractC0937y m4809o = m4642p().m4809o();
        m4809o.m5099q(C2973g.mtrl_calendar_frame, this.f7668C0);
        m4809o.mo4893k();
        this.f7668C0.mo9272F1(new e());
    }

    /* renamed from: q2 */
    private void m9376q2(boolean z5) {
        this.f7680O0.setText((z5 && m9372l2()) ? this.f7687V0 : this.f7686U0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r2 */
    public void m9377r2(CheckableImageButton checkableImageButton) {
        this.f7682Q0.setContentDescription(checkableImageButton.getContext().getString(this.f7682Q0.isChecked() ? C2977k.mtrl_picker_toggle_to_calendar_input_mode : C2977k.mtrl_picker_toggle_to_text_input_mode));
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0910c, androidx.fragment.app.Fragment
    /* renamed from: L0 */
    public final void mo4578L0(Bundle bundle) {
        super.mo4578L0(bundle);
        bundle.putInt("OVERRIDE_THEME_RES_ID", this.f7666A0);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.f7667B0);
        CalendarConstraints.C1607b c1607b = new CalendarConstraints.C1607b(this.f7669D0);
        if (this.f7671F0.m9275S1() != null) {
            c1607b.m9230b(this.f7671F0.m9275S1().f7610j);
        }
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", c1607b.m9229a());
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", this.f7670E0);
        bundle.putInt("TITLE_TEXT_RES_ID_KEY", this.f7672G0);
        bundle.putCharSequence("TITLE_TEXT_KEY", this.f7673H0);
        bundle.putInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY", this.f7676K0);
        bundle.putCharSequence("POSITIVE_BUTTON_TEXT_KEY", this.f7677L0);
        bundle.putInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY", this.f7678M0);
        bundle.putCharSequence("NEGATIVE_BUTTON_TEXT_KEY", this.f7679N0);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0910c, androidx.fragment.app.Fragment
    /* renamed from: M0 */
    public void mo4580M0() {
        super.mo4580M0();
        Window window = m4958Q1().getWindow();
        if (this.f7674I0) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(this.f7683R0);
            m9364b2(window);
        } else {
            window.setLayout(-2, -2);
            int dimensionPixelOffset = m4579M().getDimensionPixelOffset(C2971e.mtrl_calendar_dialog_background_inset);
            Rect rect = new Rect(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
            window.setBackgroundDrawable(new InsetDrawable((Drawable) this.f7683R0, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset));
            window.getDecorView().setOnTouchListener(new ViewOnTouchListenerC3363a(m4958Q1(), rect));
        }
        m9375o2();
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0910c
    /* renamed from: M1 */
    public final Dialog mo4955M1(Bundle bundle) {
        Dialog dialog = new Dialog(m4647q1(), m9369i2(m4647q1()));
        Context context = dialog.getContext();
        this.f7674I0 = m9371k2(context);
        int m98d = C0012b.m98d(context, C2969c.colorSurface, C1643k.class.getCanonicalName());
        C2365h c2365h = new C2365h(context, null, C2969c.materialCalendarStyle, C2978l.Widget_MaterialComponents_MaterialCalendar);
        this.f7683R0 = c2365h;
        c2365h.m12776Q(context);
        this.f7683R0.m12783b0(ColorStateList.valueOf(m98d));
        this.f7683R0.m12782a0(C0664b1.m3645y(dialog.getWindow().getDecorView()));
        return dialog;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0910c, androidx.fragment.app.Fragment
    /* renamed from: N0 */
    public void mo4582N0() {
        this.f7668C0.m9409G1();
        super.mo4582N0();
    }

    /* renamed from: f2 */
    public String m9378f2() {
        return m9365c2().mo9237b(m4645q());
    }

    /* renamed from: h2 */
    public final S m9379h2() {
        return m9365c2().mo9242i();
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0910c, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        Iterator<DialogInterface.OnCancelListener> it = this.f7690y0.iterator();
        while (it.hasNext()) {
            it.next().onCancel(dialogInterface);
        }
        super.onCancel(dialogInterface);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0910c, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Iterator<DialogInterface.OnDismissListener> it = this.f7691z0.iterator();
        while (it.hasNext()) {
            it.next().onDismiss(dialogInterface);
        }
        ViewGroup viewGroup = (ViewGroup) m4596V();
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        super.onDismiss(dialogInterface);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0910c, androidx.fragment.app.Fragment
    /* renamed from: p0 */
    public final void mo4643p0(Bundle bundle) {
        super.mo4643p0(bundle);
        if (bundle == null) {
            bundle = m4640o();
        }
        this.f7666A0 = bundle.getInt("OVERRIDE_THEME_RES_ID");
        this.f7667B0 = (DateSelector) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.f7669D0 = (CalendarConstraints) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.f7670E0 = (DayViewDecorator) bundle.getParcelable("DAY_VIEW_DECORATOR_KEY");
        this.f7672G0 = bundle.getInt("TITLE_TEXT_RES_ID_KEY");
        this.f7673H0 = bundle.getCharSequence("TITLE_TEXT_KEY");
        this.f7675J0 = bundle.getInt("INPUT_MODE_KEY");
        this.f7676K0 = bundle.getInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY");
        this.f7677L0 = bundle.getCharSequence("POSITIVE_BUTTON_TEXT_KEY");
        this.f7678M0 = bundle.getInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY");
        this.f7679N0 = bundle.getCharSequence("NEGATIVE_BUTTON_TEXT_KEY");
        CharSequence charSequence = this.f7673H0;
        if (charSequence == null) {
            charSequence = m4647q1().getResources().getText(this.f7672G0);
        }
        this.f7686U0 = charSequence;
        this.f7687V0 = m9366d2(charSequence);
    }

    /* renamed from: p2 */
    void m9380p2(String str) {
        this.f7681P0.setContentDescription(m9367e2());
        this.f7681P0.setText(str);
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: t0 */
    public final View mo4654t0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View findViewById;
        LinearLayout.LayoutParams layoutParams;
        View inflate = layoutInflater.inflate(this.f7674I0 ? C2975i.mtrl_picker_fullscreen : C2975i.mtrl_picker_dialog, viewGroup);
        Context context = inflate.getContext();
        DayViewDecorator dayViewDecorator = this.f7670E0;
        if (dayViewDecorator != null) {
            dayViewDecorator.m9257r(context);
        }
        if (this.f7674I0) {
            findViewById = inflate.findViewById(C2973g.mtrl_calendar_frame);
            layoutParams = new LinearLayout.LayoutParams(m9368g2(context), -2);
        } else {
            findViewById = inflate.findViewById(C2973g.mtrl_calendar_main_pane);
            layoutParams = new LinearLayout.LayoutParams(m9368g2(context), -1);
        }
        findViewById.setLayoutParams(layoutParams);
        TextView textView = (TextView) inflate.findViewById(C2973g.mtrl_picker_header_selection_text);
        this.f7681P0 = textView;
        C0664b1.m3642w0(textView, 1);
        this.f7682Q0 = (CheckableImageButton) inflate.findViewById(C2973g.mtrl_picker_header_toggle);
        this.f7680O0 = (TextView) inflate.findViewById(C2973g.mtrl_picker_title_text);
        m9370j2(context);
        this.f7684S0 = (Button) inflate.findViewById(C2973g.confirm_button);
        if (m9365c2().mo9240g()) {
            this.f7684S0.setEnabled(true);
        } else {
            this.f7684S0.setEnabled(false);
        }
        this.f7684S0.setTag(f7663W0);
        CharSequence charSequence = this.f7677L0;
        if (charSequence != null) {
            this.f7684S0.setText(charSequence);
        } else {
            int i6 = this.f7676K0;
            if (i6 != 0) {
                this.f7684S0.setText(i6);
            }
        }
        this.f7684S0.setOnClickListener(new a());
        C0664b1.m3638u0(this.f7684S0, new b());
        Button button = (Button) inflate.findViewById(C2973g.cancel_button);
        button.setTag(f7664X0);
        CharSequence charSequence2 = this.f7679N0;
        if (charSequence2 != null) {
            button.setText(charSequence2);
        } else {
            int i7 = this.f7678M0;
            if (i7 != 0) {
                button.setText(i7);
            }
        }
        button.setOnClickListener(new c());
        return inflate;
    }
}
