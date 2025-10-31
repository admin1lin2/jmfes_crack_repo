package com.google.android.material.datepicker;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.google.android.material.internal.C1719z;
import com.google.android.material.textfield.TextInputLayout;
import java.text.DateFormat;
import java.text.ParseException;
import java.util.Date;
import p088m2.C2977k;

/* renamed from: com.google.android.material.datepicker.e */
/* loaded from: classes.dex */
abstract class AbstractC1637e extends C1719z {

    /* renamed from: c */
    private final TextInputLayout f7652c;

    /* renamed from: f */
    private final DateFormat f7653f;

    /* renamed from: g */
    private final CalendarConstraints f7654g;

    /* renamed from: h */
    private final String f7655h;

    /* renamed from: i */
    private final Runnable f7656i;

    /* renamed from: j */
    private Runnable f7657j;

    AbstractC1637e(final String str, DateFormat dateFormat, TextInputLayout textInputLayout, CalendarConstraints calendarConstraints) {
        this.f7653f = dateFormat;
        this.f7652c = textInputLayout;
        this.f7654g = calendarConstraints;
        this.f7655h = textInputLayout.getContext().getString(C2977k.mtrl_picker_out_of_range);
        this.f7656i = new Runnable() { // from class: com.google.android.material.datepicker.c
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC1637e.this.m9331e(str);
            }
        };
    }

    /* renamed from: c */
    private Runnable m9329c(final long j6) {
        return new Runnable() { // from class: com.google.android.material.datepicker.d
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC1637e.this.m9330d(j6);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public /* synthetic */ void m9330d(long j6) {
        this.f7652c.setError(String.format(this.f7655h, m9332i(C1641i.m9339c(j6))));
        mo9311f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public /* synthetic */ void m9331e(String str) {
        TextInputLayout textInputLayout = this.f7652c;
        DateFormat dateFormat = this.f7653f;
        Context context = textInputLayout.getContext();
        textInputLayout.setError(context.getString(C2977k.mtrl_picker_invalid_format) + "\n" + String.format(context.getString(C2977k.mtrl_picker_invalid_format_use), m9332i(str)) + "\n" + String.format(context.getString(C2977k.mtrl_picker_invalid_format_example), m9332i(dateFormat.format(new Date(C1655w.m9430o().getTimeInMillis())))));
        mo9311f();
    }

    /* renamed from: i */
    private String m9332i(String str) {
        return str.replace(' ', (char) 160);
    }

    /* renamed from: f */
    abstract void mo9311f();

    /* renamed from: g */
    abstract void mo9312g(Long l6);

    /* renamed from: h */
    public void m9333h(View view, Runnable runnable) {
        view.postDelayed(runnable, 1000L);
    }

    @Override // com.google.android.material.internal.C1719z, android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
        this.f7652c.removeCallbacks(this.f7656i);
        this.f7652c.removeCallbacks(this.f7657j);
        this.f7652c.setError(null);
        mo9312g(null);
        if (TextUtils.isEmpty(charSequence)) {
            return;
        }
        try {
            Date parse = this.f7653f.parse(charSequence.toString());
            this.f7652c.setError(null);
            long time = parse.getTime();
            if (this.f7654g.m9218r().mo9226e(time) && this.f7654g.m9225y(time)) {
                mo9312g(Long.valueOf(parse.getTime()));
                return;
            }
            Runnable m9329c = m9329c(time);
            this.f7657j = m9329c;
            m9333h(this.f7652c, m9329c);
        } catch (ParseException unused) {
            m9333h(this.f7652c, this.f7656i);
        }
    }
}
