package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.os.LocaleList;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Checkable;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.view.C0664b1;
import com.google.android.material.chip.Chip;
import com.google.android.material.internal.C1698e0;
import com.google.android.material.internal.C1719z;
import com.google.android.material.textfield.TextInputLayout;
import p088m2.C2973g;
import p088m2.C2975i;

/* loaded from: classes.dex */
class ChipTextInputComboView extends FrameLayout implements Checkable {

    /* renamed from: c */
    private final Chip f8966c;

    /* renamed from: f */
    private final TextInputLayout f8967f;

    /* renamed from: g */
    private final EditText f8968g;

    /* renamed from: h */
    private TextWatcher f8969h;

    /* renamed from: i */
    private TextView f8970i;

    /* renamed from: com.google.android.material.timepicker.ChipTextInputComboView$b */
    private class C1872b extends C1719z {
        private C1872b() {
        }

        @Override // com.google.android.material.internal.C1719z, android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (TextUtils.isEmpty(editable)) {
                ChipTextInputComboView.this.f8966c.setText(ChipTextInputComboView.this.m10922c("00"));
                return;
            }
            String m10922c = ChipTextInputComboView.this.m10922c(editable);
            Chip chip = ChipTextInputComboView.this.f8966c;
            if (TextUtils.isEmpty(m10922c)) {
                m10922c = ChipTextInputComboView.this.m10922c("00");
            }
            chip.setText(m10922c);
        }
    }

    public ChipTextInputComboView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ChipTextInputComboView(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        LayoutInflater from = LayoutInflater.from(context);
        Chip chip = (Chip) from.inflate(C2975i.material_time_chip, (ViewGroup) this, false);
        this.f8966c = chip;
        chip.setAccessibilityClassName("android.view.View");
        TextInputLayout textInputLayout = (TextInputLayout) from.inflate(C2975i.material_time_input, (ViewGroup) this, false);
        this.f8967f = textInputLayout;
        EditText editText = textInputLayout.getEditText();
        this.f8968g = editText;
        editText.setVisibility(4);
        C1872b c1872b = new C1872b();
        this.f8969h = c1872b;
        editText.addTextChangedListener(c1872b);
        m10923d();
        addView(chip);
        addView(textInputLayout);
        this.f8970i = (TextView) findViewById(C2973g.material_label);
        editText.setId(C0664b1.m3621m());
        C0664b1.m3564H0(this.f8970i, editText.getId());
        editText.setSaveEnabled(false);
        editText.setLongClickable(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public String m10922c(CharSequence charSequence) {
        return TimeModel.m10960f(getResources(), charSequence);
    }

    /* renamed from: d */
    private void m10923d() {
        LocaleList locales;
        if (Build.VERSION.SDK_INT >= 24) {
            locales = getContext().getResources().getConfiguration().getLocales();
            this.f8968g.setImeHintLocales(locales);
        }
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f8966c.isChecked();
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m10923d();
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z5) {
        this.f8966c.setChecked(z5);
        this.f8968g.setVisibility(z5 ? 0 : 4);
        this.f8966c.setVisibility(z5 ? 8 : 0);
        if (isChecked()) {
            C1698e0.m9809q(this.f8968g);
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f8966c.setOnClickListener(onClickListener);
    }

    @Override // android.view.View
    public void setTag(int i6, Object obj) {
        this.f8966c.setTag(i6, obj);
    }

    @Override // android.widget.Checkable
    public void toggle() {
        this.f8966c.toggle();
    }
}
