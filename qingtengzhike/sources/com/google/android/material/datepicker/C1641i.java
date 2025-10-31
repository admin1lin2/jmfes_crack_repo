package com.google.android.material.datepicker;

import android.content.Context;
import android.os.Build;
import android.text.format.DateUtils;
import androidx.core.util.C0618d;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import p088m2.C2977k;

/* renamed from: com.google.android.material.datepicker.i */
/* loaded from: classes.dex */
class C1641i {
    /* renamed from: a */
    static C0618d<String, String> m9337a(Long l6, Long l7) {
        return m9338b(l6, l7, null);
    }

    /* renamed from: b */
    static C0618d<String, String> m9338b(Long l6, Long l7, SimpleDateFormat simpleDateFormat) {
        if (l6 == null && l7 == null) {
            return C0618d.m3354a(null, null);
        }
        if (l6 == null) {
            return C0618d.m3354a(null, m9340d(l7.longValue(), simpleDateFormat));
        }
        if (l7 == null) {
            return C0618d.m3354a(m9340d(l6.longValue(), simpleDateFormat), null);
        }
        Calendar m9430o = C1655w.m9430o();
        Calendar m9432q = C1655w.m9432q();
        m9432q.setTimeInMillis(l6.longValue());
        Calendar m9432q2 = C1655w.m9432q();
        m9432q2.setTimeInMillis(l7.longValue());
        if (simpleDateFormat != null) {
            return C0618d.m3354a(simpleDateFormat.format(new Date(l6.longValue())), simpleDateFormat.format(new Date(l7.longValue())));
        }
        return m9432q.get(1) == m9432q2.get(1) ? m9432q.get(1) == m9430o.get(1) ? C0618d.m3354a(m9343g(l6.longValue(), Locale.getDefault()), m9343g(l7.longValue(), Locale.getDefault())) : C0618d.m3354a(m9343g(l6.longValue(), Locale.getDefault()), m9350n(l7.longValue(), Locale.getDefault())) : C0618d.m3354a(m9350n(l6.longValue(), Locale.getDefault()), m9350n(l7.longValue(), Locale.getDefault()));
    }

    /* renamed from: c */
    static String m9339c(long j6) {
        return m9340d(j6, null);
    }

    /* renamed from: d */
    static String m9340d(long j6, SimpleDateFormat simpleDateFormat) {
        return simpleDateFormat != null ? simpleDateFormat.format(new Date(j6)) : m9353q(j6) ? m9342f(j6) : m9349m(j6);
    }

    /* renamed from: e */
    static String m9341e(Context context, long j6, boolean z5, boolean z6, boolean z7) {
        String m9346j = m9346j(j6);
        if (z5) {
            m9346j = String.format(context.getString(C2977k.mtrl_picker_today_description), m9346j);
        }
        return z6 ? String.format(context.getString(C2977k.mtrl_picker_start_date_description), m9346j) : z7 ? String.format(context.getString(C2977k.mtrl_picker_end_date_description), m9346j) : m9346j;
    }

    /* renamed from: f */
    static String m9342f(long j6) {
        return m9343g(j6, Locale.getDefault());
    }

    /* renamed from: g */
    static String m9343g(long j6, Locale locale) {
        String format;
        if (Build.VERSION.SDK_INT < 24) {
            return C1655w.m9427l(locale).format(new Date(j6));
        }
        format = C1655w.m9418c(locale).format(new Date(j6));
        return format;
    }

    /* renamed from: h */
    static String m9344h(long j6) {
        return m9345i(j6, Locale.getDefault());
    }

    /* renamed from: i */
    static String m9345i(long j6, Locale locale) {
        String format;
        if (Build.VERSION.SDK_INT < 24) {
            return C1655w.m9425j(locale).format(new Date(j6));
        }
        format = C1655w.m9419d(locale).format(new Date(j6));
        return format;
    }

    /* renamed from: j */
    static String m9346j(long j6) {
        return m9353q(j6) ? m9344h(j6) : m9351o(j6);
    }

    /* renamed from: k */
    static String m9347k(Context context, int i6) {
        return C1655w.m9430o().get(1) == i6 ? String.format(context.getString(C2977k.mtrl_picker_navigate_to_current_year_description), Integer.valueOf(i6)) : String.format(context.getString(C2977k.mtrl_picker_navigate_to_year_description), Integer.valueOf(i6));
    }

    /* renamed from: l */
    static String m9348l(long j6) {
        return DateUtils.formatDateTime(null, j6, 8228);
    }

    /* renamed from: m */
    static String m9349m(long j6) {
        return m9350n(j6, Locale.getDefault());
    }

    /* renamed from: n */
    static String m9350n(long j6, Locale locale) {
        String format;
        if (Build.VERSION.SDK_INT < 24) {
            return C1655w.m9426k(locale).format(new Date(j6));
        }
        format = C1655w.m9434s(locale).format(new Date(j6));
        return format;
    }

    /* renamed from: o */
    static String m9351o(long j6) {
        return m9352p(j6, Locale.getDefault());
    }

    /* renamed from: p */
    static String m9352p(long j6, Locale locale) {
        String format;
        if (Build.VERSION.SDK_INT < 24) {
            return C1655w.m9425j(locale).format(new Date(j6));
        }
        format = C1655w.m9435t(locale).format(new Date(j6));
        return format;
    }

    /* renamed from: q */
    private static boolean m9353q(long j6) {
        Calendar m9430o = C1655w.m9430o();
        Calendar m9432q = C1655w.m9432q();
        m9432q.setTimeInMillis(j6);
        return m9430o.get(1) == m9432q.get(1);
    }
}
