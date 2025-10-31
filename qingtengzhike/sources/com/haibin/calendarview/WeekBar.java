package com.haibin.calendarview;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

/* loaded from: classes.dex */
public class WeekBar extends LinearLayout {

    /* renamed from: c */
    private C1967c f9255c;

    public WeekBar(Context context) {
        super(context);
        if ("com.haibin.calendarview.WeekBar".equals(getClass().getName())) {
            LayoutInflater.from(context).inflate(C1972h.cv_week_bar, (ViewGroup) this, true);
        }
    }

    /* renamed from: a */
    private String m11272a(int i6, int i7) {
        String[] stringArray = getContext().getResources().getStringArray(C1970f.week_string_array);
        if (i7 == 1) {
            return stringArray[i6];
        }
        if (i7 == 2) {
            return stringArray[i6 == 6 ? 0 : i6 + 1];
        }
        return stringArray[i6 != 0 ? i6 - 1 : 6];
    }

    /* renamed from: b */
    protected void m11273b(Calendar calendar, int i6, boolean z5) {
    }

    /* renamed from: c */
    protected void m11274c(int i6) {
        if ("com.haibin.calendarview.WeekBar".equalsIgnoreCase(getClass().getName())) {
            for (int i7 = 0; i7 < getChildCount(); i7++) {
                ((TextView) getChildAt(i7)).setText(m11272a(i7, i6));
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i6, int i7) {
        C1967c c1967c = this.f9255c;
        super.onMeasure(i6, View.MeasureSpec.makeMeasureSpec(c1967c != null ? c1967c.m11396O() : C1966b.m11342c(getContext(), 40.0f), 1073741824));
    }

    protected void setTextColor(int i6) {
        for (int i7 = 0; i7 < getChildCount(); i7++) {
            ((TextView) getChildAt(i7)).setTextColor(i6);
        }
    }

    protected void setTextSize(int i6) {
        for (int i7 = 0; i7 < getChildCount(); i7++) {
            ((TextView) getChildAt(i7)).setTextSize(0, i6);
        }
    }

    void setup(C1967c c1967c) {
        this.f9255c = c1967c;
        if ("com.haibin.calendarview.WeekBar".equalsIgnoreCase(getClass().getName())) {
            setTextSize(this.f9255c.m11401T());
            setTextColor(c1967c.m11400S());
            setBackgroundColor(c1967c.m11392M());
            setPadding(c1967c.m11418f(), 0, c1967c.m11418f(), 0);
        }
    }
}
