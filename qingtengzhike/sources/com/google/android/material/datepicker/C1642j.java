package com.google.android.material.datepicker;

import android.annotation.SuppressLint;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.Calendar;
import java.util.Locale;
import p088m2.C2975i;
import p088m2.C2977k;

/* renamed from: com.google.android.material.datepicker.j */
/* loaded from: classes.dex */
class C1642j extends BaseAdapter {

    /* renamed from: h */
    private static final int f7659h;

    /* renamed from: c */
    private final Calendar f7660c;

    /* renamed from: f */
    private final int f7661f;

    /* renamed from: g */
    private final int f7662g;

    static {
        f7659h = Build.VERSION.SDK_INT >= 26 ? 4 : 1;
    }

    public C1642j() {
        Calendar m9432q = C1655w.m9432q();
        this.f7660c = m9432q;
        this.f7661f = m9432q.getMaximum(7);
        this.f7662g = m9432q.getFirstDayOfWeek();
    }

    public C1642j(int i6) {
        Calendar m9432q = C1655w.m9432q();
        this.f7660c = m9432q;
        this.f7661f = m9432q.getMaximum(7);
        this.f7662g = i6;
    }

    /* renamed from: b */
    private int m9354b(int i6) {
        int i7 = i6 + this.f7662g;
        int i8 = this.f7661f;
        return i7 > i8 ? i7 - i8 : i7;
    }

    @Override // android.widget.Adapter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Integer getItem(int i6) {
        if (i6 >= this.f7661f) {
            return null;
        }
        return Integer.valueOf(m9354b(i6));
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f7661f;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i6) {
        return 0L;
    }

    @Override // android.widget.Adapter
    @SuppressLint({"WrongConstant"})
    public View getView(int i6, View view, ViewGroup viewGroup) {
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(C2975i.mtrl_calendar_day_of_week, viewGroup, false);
        }
        this.f7660c.set(7, m9354b(i6));
        textView.setText(this.f7660c.getDisplayName(7, f7659h, textView.getResources().getConfiguration().locale));
        textView.setContentDescription(String.format(viewGroup.getContext().getString(C2977k.mtrl_picker_day_of_week_column_header), this.f7660c.getDisplayName(7, 2, Locale.getDefault())));
        return textView;
    }
}
