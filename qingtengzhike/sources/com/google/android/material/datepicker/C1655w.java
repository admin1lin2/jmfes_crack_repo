package com.google.android.material.datepicker;

import android.annotation.TargetApi;
import android.content.res.Resources;
import android.icu.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicReference;
import p088m2.C2977k;

/* renamed from: com.google.android.material.datepicker.w */
/* loaded from: classes.dex */
class C1655w {

    /* renamed from: a */
    static AtomicReference<C1651s> f7727a = new AtomicReference<>();

    /* renamed from: a */
    static long m9416a(long j6) {
        Calendar m9432q = m9432q();
        m9432q.setTimeInMillis(j6);
        return m9421f(m9432q).getTimeInMillis();
    }

    /* renamed from: b */
    private static int m9417b(String str, String str2, int i6, int i7) {
        while (i7 >= 0 && i7 < str.length() && str2.indexOf(str.charAt(i7)) == -1) {
            if (str.charAt(i7) == '\'') {
                do {
                    i7 += i6;
                    if (i7 >= 0 && i7 < str.length()) {
                    }
                } while (str.charAt(i7) != '\'');
            }
            i7 += i6;
        }
        return i7;
    }

    @TargetApi(24)
    /* renamed from: c */
    static DateFormat m9418c(Locale locale) {
        return m9420e("MMMd", locale);
    }

    @TargetApi(24)
    /* renamed from: d */
    static DateFormat m9419d(Locale locale) {
        return m9420e("MMMEd", locale);
    }

    @TargetApi(24)
    /* renamed from: e */
    private static DateFormat m9420e(String str, Locale locale) {
        DateFormat instanceForSkeleton;
        instanceForSkeleton = DateFormat.getInstanceForSkeleton(str, locale);
        instanceForSkeleton.setTimeZone(m9431p());
        return instanceForSkeleton;
    }

    /* renamed from: f */
    static Calendar m9421f(Calendar calendar) {
        Calendar m9433r = m9433r(calendar);
        Calendar m9432q = m9432q();
        m9432q.set(m9433r.get(1), m9433r.get(2), m9433r.get(5));
        return m9432q;
    }

    /* renamed from: g */
    static SimpleDateFormat m9422g() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(((SimpleDateFormat) java.text.DateFormat.getDateInstance(3, Locale.getDefault())).toPattern().replaceAll("\\s+", ""), Locale.getDefault());
        simpleDateFormat.setTimeZone(m9429n());
        simpleDateFormat.setLenient(false);
        return simpleDateFormat;
    }

    /* renamed from: h */
    static String m9423h(Resources resources, SimpleDateFormat simpleDateFormat) {
        String pattern = simpleDateFormat.toPattern();
        String string = resources.getString(C2977k.mtrl_picker_text_input_year_abbr);
        String string2 = resources.getString(C2977k.mtrl_picker_text_input_month_abbr);
        String string3 = resources.getString(C2977k.mtrl_picker_text_input_day_abbr);
        if (pattern.replaceAll("[^y]", "").length() == 1) {
            pattern = pattern.replace("y", "yyyy");
        }
        return pattern.replace("d", string3).replace("M", string2).replace("y", string);
    }

    /* renamed from: i */
    private static java.text.DateFormat m9424i(int i6, Locale locale) {
        java.text.DateFormat dateInstance = java.text.DateFormat.getDateInstance(i6, locale);
        dateInstance.setTimeZone(m9429n());
        return dateInstance;
    }

    /* renamed from: j */
    static java.text.DateFormat m9425j(Locale locale) {
        return m9424i(0, locale);
    }

    /* renamed from: k */
    static java.text.DateFormat m9426k(Locale locale) {
        return m9424i(2, locale);
    }

    /* renamed from: l */
    static java.text.DateFormat m9427l(Locale locale) {
        SimpleDateFormat simpleDateFormat = (SimpleDateFormat) m9426k(locale);
        simpleDateFormat.applyPattern(m9436u(simpleDateFormat.toPattern()));
        return simpleDateFormat;
    }

    /* renamed from: m */
    static C1651s m9428m() {
        C1651s c1651s = f7727a.get();
        return c1651s == null ? C1651s.m9410c() : c1651s;
    }

    /* renamed from: n */
    private static TimeZone m9429n() {
        return TimeZone.getTimeZone("UTC");
    }

    /* renamed from: o */
    static Calendar m9430o() {
        Calendar m9411a = m9428m().m9411a();
        m9411a.set(11, 0);
        m9411a.set(12, 0);
        m9411a.set(13, 0);
        m9411a.set(14, 0);
        m9411a.setTimeZone(m9429n());
        return m9411a;
    }

    @TargetApi(24)
    /* renamed from: p */
    private static android.icu.util.TimeZone m9431p() {
        android.icu.util.TimeZone timeZone;
        timeZone = android.icu.util.TimeZone.getTimeZone("UTC");
        return timeZone;
    }

    /* renamed from: q */
    static Calendar m9432q() {
        return m9433r(null);
    }

    /* renamed from: r */
    static Calendar m9433r(Calendar calendar) {
        Calendar calendar2 = Calendar.getInstance(m9429n());
        if (calendar == null) {
            calendar2.clear();
        } else {
            calendar2.setTimeInMillis(calendar.getTimeInMillis());
        }
        return calendar2;
    }

    @TargetApi(24)
    /* renamed from: s */
    static DateFormat m9434s(Locale locale) {
        return m9420e("yMMMd", locale);
    }

    @TargetApi(24)
    /* renamed from: t */
    static DateFormat m9435t(Locale locale) {
        return m9420e("yMMMEd", locale);
    }

    /* renamed from: u */
    private static String m9436u(String str) {
        int m9417b = m9417b(str, "yY", 1, 0);
        if (m9417b >= str.length()) {
            return str;
        }
        String str2 = "EMd";
        int m9417b2 = m9417b(str, "EMd", 1, m9417b);
        if (m9417b2 < str.length()) {
            str2 = "EMd,";
        }
        return str.replace(str.substring(m9417b(str, str2, -1, m9417b) + 1, m9417b2), " ").trim();
    }
}
