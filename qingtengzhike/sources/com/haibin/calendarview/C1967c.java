package com.haibin.calendarview;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import com.haibin.calendarview.Calendar;
import com.haibin.calendarview.CalendarView;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.haibin.calendarview.c */
/* loaded from: classes.dex */
final class C1967c {

    /* renamed from: A */
    private int f9303A;

    /* renamed from: B */
    private int f9304B;

    /* renamed from: C */
    private int f9305C;

    /* renamed from: D */
    private int f9306D;

    /* renamed from: E */
    private int f9307E;

    /* renamed from: F */
    private int f9308F;

    /* renamed from: G */
    private int f9309G;

    /* renamed from: H */
    private int f9310H;

    /* renamed from: I */
    private int f9311I;

    /* renamed from: J */
    private int f9312J;

    /* renamed from: K */
    private int f9313K;

    /* renamed from: L */
    private int f9314L;

    /* renamed from: M */
    private String f9315M;

    /* renamed from: N */
    private Class<?> f9316N;

    /* renamed from: O */
    private String f9317O;

    /* renamed from: P */
    private Class<?> f9318P;

    /* renamed from: Q */
    private String f9319Q;

    /* renamed from: R */
    private Class<?> f9320R;

    /* renamed from: S */
    private String f9321S;

    /* renamed from: T */
    private Class<?> f9322T;

    /* renamed from: U */
    boolean f9323U;

    /* renamed from: V */
    private String f9324V;

    /* renamed from: W */
    private int f9325W;

    /* renamed from: X */
    private int f9326X;

    /* renamed from: Y */
    private int f9327Y;

    /* renamed from: Z */
    private int f9328Z;

    /* renamed from: a */
    private int f9329a;

    /* renamed from: a0 */
    private int f9330a0;

    /* renamed from: b */
    private int f9331b;

    /* renamed from: b0 */
    private int f9332b0;

    /* renamed from: c */
    private int f9333c;

    /* renamed from: c0 */
    private int f9334c0;

    /* renamed from: d */
    private int f9335d;

    /* renamed from: d0 */
    private int f9336d0;

    /* renamed from: e */
    private int f9337e;

    /* renamed from: e0 */
    private int f9338e0;

    /* renamed from: f */
    private int f9339f;

    /* renamed from: f0 */
    private boolean f9340f0;

    /* renamed from: g */
    private int f9341g;

    /* renamed from: g0 */
    private int f9342g0;

    /* renamed from: h */
    private int f9343h;

    /* renamed from: h0 */
    private Calendar f9344h0;

    /* renamed from: i */
    private int f9345i;

    /* renamed from: i0 */
    private boolean f9346i0;

    /* renamed from: j */
    private int f9347j;

    /* renamed from: j0 */
    private boolean f9348j0;

    /* renamed from: k */
    private int f9349k;

    /* renamed from: k0 */
    private boolean f9350k0;

    /* renamed from: l */
    private int f9351l;

    /* renamed from: l0 */
    int f9352l0;

    /* renamed from: m */
    private int f9353m;

    /* renamed from: m0 */
    Map<String, Calendar> f9354m0;

    /* renamed from: n */
    private int f9355n;

    /* renamed from: n0 */
    CalendarView.InterfaceC1951j f9356n0;

    /* renamed from: o */
    private int f9357o;

    /* renamed from: o0 */
    CalendarView.InterfaceC1952k f9358o0;

    /* renamed from: p */
    private boolean f9359p;

    /* renamed from: p0 */
    Calendar f9360p0;

    /* renamed from: q */
    private int f9361q;

    /* renamed from: q0 */
    Calendar f9362q0;

    /* renamed from: r */
    private int f9363r;

    /* renamed from: r0 */
    Map<String, Calendar> f9364r0 = new HashMap();

    /* renamed from: s */
    private int f9365s;

    /* renamed from: s0 */
    private int f9366s0;

    /* renamed from: t */
    private int f9367t;

    /* renamed from: t0 */
    Calendar f9368t0;

    /* renamed from: u */
    private int f9369u;

    /* renamed from: u0 */
    Calendar f9370u0;

    /* renamed from: v */
    private int f9371v;

    /* renamed from: v0 */
    private int f9372v0;

    /* renamed from: w */
    private int f9373w;

    /* renamed from: w0 */
    private int f9374w0;

    /* renamed from: x */
    private int f9375x;

    /* renamed from: y */
    private int f9376y;

    /* renamed from: z */
    private int f9377z;

    C1967c(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1973i.CalendarView);
        C1968d.m11466i(context);
        this.f9361q = (int) obtainStyledAttributes.getDimension(C1973i.CalendarView_calendar_padding, 0.0f);
        this.f9343h = obtainStyledAttributes.getColor(C1973i.CalendarView_scheme_text_color, -1);
        this.f9345i = obtainStyledAttributes.getColor(C1973i.CalendarView_scheme_lunar_text_color, -1973791);
        this.f9313K = obtainStyledAttributes.getColor(C1973i.CalendarView_scheme_theme_color, 1355796431);
        this.f9315M = obtainStyledAttributes.getString(C1973i.CalendarView_month_view);
        this.f9319Q = obtainStyledAttributes.getString(C1973i.CalendarView_year_view);
        this.f9317O = obtainStyledAttributes.getString(C1973i.CalendarView_week_view);
        this.f9321S = obtainStyledAttributes.getString(C1973i.CalendarView_week_bar_view);
        this.f9312J = obtainStyledAttributes.getDimensionPixelSize(C1973i.CalendarView_week_text_size, C1966b.m11342c(context, 12.0f));
        this.f9342g0 = (int) obtainStyledAttributes.getDimension(C1973i.CalendarView_week_bar_height, C1966b.m11342c(context, 40.0f));
        this.f9311I = (int) obtainStyledAttributes.getDimension(C1973i.CalendarView_week_line_margin, C1966b.m11342c(context, 0.0f));
        String string = obtainStyledAttributes.getString(C1973i.CalendarView_scheme_text);
        this.f9324V = string;
        if (TextUtils.isEmpty(string)) {
            this.f9324V = "C";
        }
        this.f9346i0 = obtainStyledAttributes.getBoolean(C1973i.CalendarView_month_view_scrollable, true);
        this.f9348j0 = obtainStyledAttributes.getBoolean(C1973i.CalendarView_week_view_scrollable, true);
        this.f9350k0 = obtainStyledAttributes.getBoolean(C1973i.CalendarView_year_view_scrollable, true);
        this.f9329a = obtainStyledAttributes.getInt(C1973i.CalendarView_month_view_auto_select_day, 0);
        this.f9333c = obtainStyledAttributes.getInt(C1973i.CalendarView_month_view_show_mode, 0);
        this.f9331b = obtainStyledAttributes.getInt(C1973i.CalendarView_week_start_with, 1);
        this.f9335d = obtainStyledAttributes.getInt(C1973i.CalendarView_select_mode, 0);
        this.f9366s0 = obtainStyledAttributes.getInt(C1973i.CalendarView_max_multi_select_size, Integer.MAX_VALUE);
        this.f9372v0 = obtainStyledAttributes.getInt(C1973i.CalendarView_min_select_range, -1);
        int i6 = obtainStyledAttributes.getInt(C1973i.CalendarView_max_select_range, -1);
        this.f9374w0 = i6;
        m11375D0(this.f9372v0, i6);
        this.f9310H = obtainStyledAttributes.getColor(C1973i.CalendarView_week_background, -1);
        this.f9308F = obtainStyledAttributes.getColor(C1973i.CalendarView_week_line_background, 0);
        this.f9309G = obtainStyledAttributes.getColor(C1973i.CalendarView_year_view_background, -1);
        this.f9341g = obtainStyledAttributes.getColor(C1973i.CalendarView_week_text_color, -13421773);
        this.f9337e = obtainStyledAttributes.getColor(C1973i.CalendarView_current_day_text_color, -65536);
        this.f9339f = obtainStyledAttributes.getColor(C1973i.CalendarView_current_day_lunar_text_color, -65536);
        this.f9314L = obtainStyledAttributes.getColor(C1973i.CalendarView_selected_theme_color, 1355796431);
        this.f9351l = obtainStyledAttributes.getColor(C1973i.CalendarView_selected_text_color, -15658735);
        this.f9353m = obtainStyledAttributes.getColor(C1973i.CalendarView_selected_lunar_text_color, -15658735);
        this.f9349k = obtainStyledAttributes.getColor(C1973i.CalendarView_current_month_text_color, -15658735);
        this.f9347j = obtainStyledAttributes.getColor(C1973i.CalendarView_other_month_text_color, -1973791);
        this.f9355n = obtainStyledAttributes.getColor(C1973i.CalendarView_current_month_lunar_text_color, -1973791);
        this.f9357o = obtainStyledAttributes.getColor(C1973i.CalendarView_other_month_lunar_text_color, -1973791);
        this.f9325W = obtainStyledAttributes.getInt(C1973i.CalendarView_min_year, 1971);
        this.f9326X = obtainStyledAttributes.getInt(C1973i.CalendarView_max_year, 2055);
        this.f9327Y = obtainStyledAttributes.getInt(C1973i.CalendarView_min_year_month, 1);
        this.f9328Z = obtainStyledAttributes.getInt(C1973i.CalendarView_max_year_month, 12);
        this.f9330a0 = obtainStyledAttributes.getInt(C1973i.CalendarView_min_year_day, 1);
        this.f9332b0 = obtainStyledAttributes.getInt(C1973i.CalendarView_max_year_day, -1);
        this.f9334c0 = obtainStyledAttributes.getDimensionPixelSize(C1973i.CalendarView_day_text_size, C1966b.m11342c(context, 16.0f));
        this.f9336d0 = obtainStyledAttributes.getDimensionPixelSize(C1973i.CalendarView_lunar_text_size, C1966b.m11342c(context, 10.0f));
        this.f9338e0 = (int) obtainStyledAttributes.getDimension(C1973i.CalendarView_calendar_height, C1966b.m11342c(context, 56.0f));
        this.f9340f0 = obtainStyledAttributes.getBoolean(C1973i.CalendarView_calendar_match_parent, false);
        this.f9363r = obtainStyledAttributes.getDimensionPixelSize(C1973i.CalendarView_year_view_month_text_size, C1966b.m11342c(context, 18.0f));
        this.f9365s = obtainStyledAttributes.getDimensionPixelSize(C1973i.CalendarView_year_view_day_text_size, C1966b.m11342c(context, 7.0f));
        this.f9377z = obtainStyledAttributes.getColor(C1973i.CalendarView_year_view_month_text_color, -15658735);
        this.f9303A = obtainStyledAttributes.getColor(C1973i.CalendarView_year_view_day_text_color, -15658735);
        this.f9304B = obtainStyledAttributes.getColor(C1973i.CalendarView_year_view_scheme_color, this.f9313K);
        this.f9307E = obtainStyledAttributes.getColor(C1973i.CalendarView_year_view_week_text_color, -13421773);
        this.f9306D = obtainStyledAttributes.getColor(C1973i.CalendarView_year_view_current_day_text_color, this.f9337e);
        this.f9305C = obtainStyledAttributes.getColor(C1973i.CalendarView_year_view_select_text_color, -13421773);
        this.f9367t = obtainStyledAttributes.getDimensionPixelSize(C1973i.CalendarView_year_view_week_text_size, C1966b.m11342c(context, 8.0f));
        this.f9369u = obtainStyledAttributes.getDimensionPixelSize(C1973i.CalendarView_year_view_month_height, C1966b.m11342c(context, 32.0f));
        this.f9371v = obtainStyledAttributes.getDimensionPixelSize(C1973i.CalendarView_year_view_week_height, C1966b.m11342c(context, 0.0f));
        this.f9373w = (int) obtainStyledAttributes.getDimension(C1973i.CalendarView_year_view_padding, C1966b.m11342c(context, 6.0f));
        this.f9375x = (int) obtainStyledAttributes.getDimension(C1973i.CalendarView_year_view_month_margin_top, C1966b.m11342c(context, 4.0f));
        this.f9376y = (int) obtainStyledAttributes.getDimension(C1973i.CalendarView_year_view_month_margin_bottom, C1966b.m11342c(context, 4.0f));
        if (this.f9325W <= 1900) {
            this.f9325W = 1900;
        }
        if (this.f9326X >= 2099) {
            this.f9326X = 2099;
        }
        obtainStyledAttributes.recycle();
        m11366m0();
    }

    /* renamed from: m0 */
    private void m11366m0() {
        Class<?> cls;
        Class<?> cls2;
        this.f9344h0 = new Calendar();
        Date date = new Date();
        this.f9344h0.setYear(C1966b.m11343d("yyyy", date));
        this.f9344h0.setMonth(C1966b.m11343d("MM", date));
        this.f9344h0.setDay(C1966b.m11343d("dd", date));
        this.f9344h0.setCurrentDay(true);
        C1968d.m11469l(this.f9344h0);
        m11367y0(this.f9325W, this.f9327Y, this.f9326X, this.f9328Z);
        try {
            if (TextUtils.isEmpty(this.f9321S)) {
                cls2 = WeekBar.class;
                this.f9322T = cls2;
            } else {
                cls2 = Class.forName(this.f9321S);
            }
            this.f9322T = cls2;
        } catch (Exception e6) {
            e6.printStackTrace();
        }
        try {
            if (TextUtils.isEmpty(this.f9319Q)) {
                cls = DefaultYearView.class;
                this.f9320R = cls;
            } else {
                cls = Class.forName(this.f9319Q);
            }
            this.f9320R = cls;
        } catch (Exception e7) {
            e7.printStackTrace();
        }
        try {
            this.f9316N = TextUtils.isEmpty(this.f9315M) ? DefaultMonthView.class : Class.forName(this.f9315M);
        } catch (Exception e8) {
            e8.printStackTrace();
        }
        try {
            this.f9318P = TextUtils.isEmpty(this.f9317O) ? DefaultWeekView.class : Class.forName(this.f9317O);
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    /* renamed from: y0 */
    private void m11367y0(int i6, int i7, int i8, int i9) {
        this.f9325W = i6;
        this.f9327Y = i7;
        this.f9326X = i8;
        this.f9328Z = i9;
        if (i8 < this.f9344h0.getYear()) {
            this.f9326X = this.f9344h0.getYear();
        }
        if (this.f9332b0 == -1) {
            this.f9332b0 = C1966b.m11346g(this.f9326X, this.f9328Z);
        }
        this.f9352l0 = (((this.f9344h0.getYear() - this.f9325W) * 12) + this.f9344h0.getMonth()) - this.f9327Y;
    }

    /* renamed from: A */
    int m11368A() {
        return this.f9333c;
    }

    /* renamed from: A0 */
    void m11369A0(int i6, int i7, int i8) {
        this.f9313K = i6;
        this.f9343h = i7;
        this.f9345i = i8;
    }

    /* renamed from: B */
    int m11370B() {
        return this.f9357o;
    }

    /* renamed from: B0 */
    void m11371B0(int i6, int i7, int i8) {
        this.f9314L = i6;
        this.f9351l = i7;
        this.f9353m = i8;
    }

    /* renamed from: C */
    int m11372C() {
        return this.f9347j;
    }

    /* renamed from: C0 */
    void m11373C0(int i6) {
        this.f9335d = i6;
    }

    /* renamed from: D */
    int m11374D() {
        return this.f9345i;
    }

    /* renamed from: D0 */
    final void m11375D0(int i6, int i7) {
        if (i6 > i7 && i7 > 0) {
            this.f9374w0 = i6;
            this.f9372v0 = i6;
            return;
        }
        if (i6 <= 0) {
            this.f9372v0 = -1;
        } else {
            this.f9372v0 = i6;
        }
        if (i7 <= 0) {
            this.f9374w0 = -1;
        } else {
            this.f9374w0 = i7;
        }
    }

    /* renamed from: E */
    String m11376E() {
        return this.f9324V;
    }

    /* renamed from: E0 */
    void m11377E0(int i6, int i7, int i8, int i9, int i10) {
        this.f9337e = i6;
        this.f9347j = i8;
        this.f9349k = i7;
        this.f9355n = i9;
        this.f9357o = i10;
    }

    /* renamed from: F */
    int m11378F() {
        return this.f9343h;
    }

    /* renamed from: F0 */
    void m11379F0(int i6, int i7) {
        this.f9314L = i6;
        this.f9313K = i7;
    }

    /* renamed from: G */
    int m11380G() {
        return this.f9313K;
    }

    /* renamed from: G0 */
    void m11381G0(Class<?> cls) {
        this.f9322T = cls;
    }

    /* renamed from: H */
    final List<Calendar> m11382H() {
        if (this.f9335d != 2) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (this.f9368t0 != null && this.f9370u0 != null) {
            java.util.Calendar calendar = java.util.Calendar.getInstance();
            calendar.set(this.f9368t0.getYear(), this.f9368t0.getMonth() - 1, this.f9368t0.getDay());
            calendar.set(this.f9370u0.getYear(), this.f9370u0.getMonth() - 1, this.f9370u0.getDay());
            long timeInMillis = calendar.getTimeInMillis();
            for (long timeInMillis2 = calendar.getTimeInMillis(); timeInMillis2 <= timeInMillis; timeInMillis2 += 86400000) {
                calendar.setTimeInMillis(timeInMillis2);
                Calendar calendar2 = new Calendar();
                calendar2.setYear(calendar.get(1));
                calendar2.setMonth(calendar.get(2) + 1);
                calendar2.setDay(calendar.get(5));
                C1968d.m11469l(calendar2);
                m11393M0(calendar2);
                arrayList.add(calendar2);
            }
            m11408a(arrayList);
        }
        return arrayList;
    }

    /* renamed from: H0 */
    void m11383H0(int i6) {
        this.f9331b = i6;
    }

    /* renamed from: I */
    int m11384I() {
        return this.f9335d;
    }

    /* renamed from: I0 */
    void m11385I0(Class<?> cls) {
        this.f9318P = cls;
    }

    /* renamed from: J */
    int m11386J() {
        return this.f9353m;
    }

    /* renamed from: J0 */
    void m11387J0(boolean z5) {
        this.f9348j0 = z5;
    }

    /* renamed from: K */
    int m11388K() {
        return this.f9351l;
    }

    /* renamed from: K0 */
    void m11389K0(boolean z5) {
        this.f9350k0 = z5;
    }

    /* renamed from: L */
    int m11390L() {
        return this.f9314L;
    }

    /* renamed from: L0 */
    void m11391L0(int i6, int i7, int i8) {
        this.f9377z = i6;
        this.f9303A = i7;
        this.f9304B = i8;
    }

    /* renamed from: M */
    int m11392M() {
        return this.f9310H;
    }

    /* renamed from: M0 */
    final void m11393M0(Calendar calendar) {
        Map<String, Calendar> map;
        if (calendar == null || (map = this.f9354m0) == null || map.size() == 0) {
            return;
        }
        String calendar2 = calendar.toString();
        if (this.f9354m0.containsKey(calendar2)) {
            calendar.mergeScheme(this.f9354m0.get(calendar2), m11376E());
        }
    }

    /* renamed from: N */
    Class<?> m11394N() {
        return this.f9322T;
    }

    /* renamed from: N0 */
    final void m11395N0() {
        Map<String, Calendar> map = this.f9354m0;
        if (map == null || map.size() <= 0) {
            m11412c();
            return;
        }
        String calendar = this.f9360p0.toString();
        if (this.f9354m0.containsKey(calendar)) {
            this.f9360p0.mergeScheme(this.f9354m0.get(calendar), m11376E());
        }
    }

    /* renamed from: O */
    int m11396O() {
        return this.f9342g0;
    }

    /* renamed from: P */
    int m11397P() {
        return this.f9308F;
    }

    /* renamed from: Q */
    int m11398Q() {
        return this.f9311I;
    }

    /* renamed from: R */
    int m11399R() {
        return this.f9331b;
    }

    /* renamed from: S */
    int m11400S() {
        return this.f9341g;
    }

    /* renamed from: T */
    int m11401T() {
        return this.f9312J;
    }

    /* renamed from: U */
    Class<?> m11402U() {
        return this.f9318P;
    }

    /* renamed from: V */
    int m11403V() {
        return this.f9309G;
    }

    /* renamed from: W */
    Class<?> m11404W() {
        return this.f9320R;
    }

    /* renamed from: X */
    String m11405X() {
        return this.f9319Q;
    }

    /* renamed from: Y */
    int m11406Y() {
        return this.f9306D;
    }

    /* renamed from: Z */
    int m11407Z() {
        return this.f9303A;
    }

    /* renamed from: a */
    final void m11408a(List<Calendar> list) {
        List<Calendar.Scheme> list2;
        Map<String, Calendar> map = this.f9354m0;
        if (map == null || map.size() == 0) {
            return;
        }
        for (Calendar calendar : list) {
            if (this.f9354m0.containsKey(calendar.toString())) {
                Calendar calendar2 = this.f9354m0.get(calendar.toString());
                if (calendar2 != null) {
                    calendar.setScheme(TextUtils.isEmpty(calendar2.getScheme()) ? m11376E() : calendar2.getScheme());
                    calendar.setSchemeColor(calendar2.getSchemeColor());
                    list2 = calendar2.getSchemes();
                }
            } else {
                calendar.setScheme("");
                calendar.setSchemeColor(0);
                list2 = null;
            }
            calendar.setSchemes(list2);
        }
    }

    /* renamed from: a0 */
    int m11409a0() {
        return this.f9365s;
    }

    /* renamed from: b */
    final void m11410b() {
        this.f9368t0 = null;
        this.f9370u0 = null;
    }

    /* renamed from: b0 */
    int m11411b0() {
        return this.f9369u;
    }

    /* renamed from: c */
    void m11412c() {
        this.f9360p0.clearScheme();
    }

    /* renamed from: c0 */
    int m11413c0() {
        return this.f9376y;
    }

    /* renamed from: d */
    Calendar m11414d() {
        Calendar calendar = new Calendar();
        calendar.setYear(this.f9344h0.getYear());
        calendar.setWeek(this.f9344h0.getWeek());
        calendar.setMonth(this.f9344h0.getMonth());
        calendar.setDay(this.f9344h0.getDay());
        calendar.setCurrentDay(true);
        C1968d.m11469l(calendar);
        return calendar;
    }

    /* renamed from: d0 */
    int m11415d0() {
        return this.f9375x;
    }

    /* renamed from: e */
    int m11416e() {
        return this.f9338e0;
    }

    /* renamed from: e0 */
    int m11417e0() {
        return this.f9377z;
    }

    /* renamed from: f */
    int m11418f() {
        return this.f9361q;
    }

    /* renamed from: f0 */
    int m11419f0() {
        return this.f9363r;
    }

    /* renamed from: g */
    int m11420g() {
        return this.f9339f;
    }

    /* renamed from: g0 */
    int m11421g0() {
        return this.f9373w;
    }

    /* renamed from: h */
    int m11422h() {
        return this.f9337e;
    }

    /* renamed from: h0 */
    int m11423h0() {
        return this.f9304B;
    }

    /* renamed from: i */
    Calendar m11424i() {
        return this.f9344h0;
    }

    /* renamed from: i0 */
    int m11425i0() {
        return this.f9305C;
    }

    /* renamed from: j */
    int m11426j() {
        return this.f9355n;
    }

    /* renamed from: j0 */
    int m11427j0() {
        return this.f9371v;
    }

    /* renamed from: k */
    int m11428k() {
        return this.f9349k;
    }

    /* renamed from: k0 */
    int m11429k0() {
        return this.f9307E;
    }

    /* renamed from: l */
    int m11430l() {
        return this.f9334c0;
    }

    /* renamed from: l0 */
    int m11431l0() {
        return this.f9367t;
    }

    /* renamed from: m */
    int m11432m() {
        return this.f9329a;
    }

    /* renamed from: n */
    int m11433n() {
        return this.f9336d0;
    }

    /* renamed from: n0 */
    boolean m11434n0() {
        return this.f9340f0;
    }

    /* renamed from: o */
    int m11435o() {
        return this.f9366s0;
    }

    /* renamed from: o0 */
    boolean m11436o0() {
        return this.f9346i0;
    }

    /* renamed from: p */
    final Calendar m11437p() {
        Calendar calendar = new Calendar();
        calendar.setYear(this.f9326X);
        calendar.setMonth(this.f9328Z);
        calendar.setDay(this.f9332b0);
        calendar.setCurrentDay(calendar.equals(this.f9344h0));
        C1968d.m11469l(calendar);
        return calendar;
    }

    /* renamed from: p0 */
    boolean m11438p0() {
        return this.f9348j0;
    }

    /* renamed from: q */
    int m11439q() {
        return this.f9374w0;
    }

    /* renamed from: q0 */
    boolean m11440q0() {
        return this.f9350k0;
    }

    /* renamed from: r */
    int m11441r() {
        return this.f9326X;
    }

    /* renamed from: r0 */
    void m11442r0(int i6) {
        this.f9338e0 = i6;
    }

    /* renamed from: s */
    int m11443s() {
        return this.f9332b0;
    }

    /* renamed from: s0 */
    void m11444s0(int i6) {
        this.f9329a = i6;
    }

    /* renamed from: t */
    int m11445t() {
        return this.f9328Z;
    }

    /* renamed from: t0 */
    void m11446t0(int i6) {
        this.f9366s0 = i6;
    }

    /* renamed from: u */
    final Calendar m11447u() {
        Calendar calendar = new Calendar();
        calendar.setYear(this.f9325W);
        calendar.setMonth(this.f9327Y);
        calendar.setDay(this.f9330a0);
        calendar.setCurrentDay(calendar.equals(this.f9344h0));
        C1968d.m11469l(calendar);
        return calendar;
    }

    /* renamed from: u0 */
    void m11448u0(Class<?> cls) {
        this.f9316N = cls;
    }

    /* renamed from: v */
    int m11449v() {
        return this.f9372v0;
    }

    /* renamed from: v0 */
    void m11450v0(boolean z5) {
        this.f9346i0 = z5;
    }

    /* renamed from: w */
    int m11451w() {
        return this.f9325W;
    }

    /* renamed from: w0 */
    void m11452w0(int i6) {
        this.f9333c = i6;
    }

    /* renamed from: x */
    int m11453x() {
        return this.f9330a0;
    }

    /* renamed from: x0 */
    void m11454x0(boolean z5) {
        this.f9359p = z5;
    }

    /* renamed from: y */
    int m11455y() {
        return this.f9327Y;
    }

    /* renamed from: z */
    Class<?> m11456z() {
        return this.f9316N;
    }

    /* renamed from: z0 */
    void m11457z0(int i6, int i7, int i8, int i9, int i10, int i11) {
        this.f9325W = i6;
        this.f9327Y = i7;
        this.f9330a0 = i8;
        this.f9326X = i9;
        this.f9328Z = i10;
        this.f9332b0 = i11;
        if (i11 == -1) {
            this.f9332b0 = C1966b.m11346g(i9, i10);
        }
        this.f9352l0 = (((this.f9344h0.getYear() - this.f9325W) * 12) + this.f9344h0.getMonth()) - this.f9327Y;
    }
}
