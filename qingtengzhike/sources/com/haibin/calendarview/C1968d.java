package com.haibin.calendarview;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.haibin.calendarview.d */
/* loaded from: classes.dex */
public final class C1968d {

    /* renamed from: a */
    private static String[] f9378a;

    /* renamed from: b */
    private static String[] f9379b;

    /* renamed from: c */
    private static String[] f9380c;

    /* renamed from: d */
    private static String[] f9381d;

    /* renamed from: e */
    @SuppressLint({"UseSparseArrays"})
    private static final Map<Integer, String[]> f9382e = new HashMap();

    /* renamed from: f */
    private static String[] f9383f = null;

    /* renamed from: g */
    @SuppressLint({"UseSparseArrays"})
    private static final Map<Integer, String[]> f9384g = new HashMap();

    /* renamed from: h */
    private static final int[] f9385h = {19416, 19168, 42352, 21717, 53856, 55632, 91476, 22176, 39632, 21970, 19168, 42422, 42192, 53840, 119381, 46400, 54944, 44450, 38320, 84343, 18800, 42160, 46261, 27216, 27968, 109396, 11104, 38256, 21234, 18800, 25958, 54432, 59984, 28309, 23248, 11104, 100067, 37600, 116951, 51536, 54432, 120998, 46416, 22176, 107956, 9680, 37584, 53938, 43344, 46423, 27808, 46416, 86869, 19872, 42416, 83315, 21168, 43432, 59728, 27296, 44710, 43856, 19296, 43748, 42352, 21088, 62051, 55632, 23383, 22176, 38608, 19925, 19152, 42192, 54484, 53840, 54616, 46400, 46752, 103846, 38320, 18864, 43380, 42160, 45690, 27216, 27968, 44870, 43872, 38256, 19189, 18800, 25776, 29859, 59984, 27480, 21952, 43872, 38613, 37600, 51552, 55636, 54432, 55888, 30034, 22176, 43959, 9680, 37584, 51893, 43344, 46240, 47780, 44368, 21977, 19360, 42416, 86390, 21168, 43312, 31060, 27296, 44368, 23378, 19296, 42726, 42208, 53856, 60005, 54576, 23200, 30371, 38608, 19195, 19152, 42192, 118966, 53840, 54560, 56645, 46496, 22224, 21938, 18864, 42359, 42160, 43600, 111189, 27936, 44448, 84835, 37744, 18936, 18800, 25776, 92326, 59984, 27424, 108228, 43744, 41696, 53987, 51552, 54615, 54432, 55888, 23893, 22176, 42704, 21972, 21200, 43448, 43344, 46240, 46758, 44368, 21920, 43940, 42416, 21168, 45683, 26928, 29495, 27296, 44368, 84821, 19296, 42352, 21732, 53600, 59752, 54560, 55968, 92838, 22224, 19168, 43476, 41680, 53584, 62034, 54560};

    /* renamed from: a */
    private static String m11458a(int i6, int i7, int i8) {
        return i6 + m11463f(i7, i8);
    }

    /* renamed from: b */
    public static int m11459b(int i6, int i7) {
        return (f9385h[i6 + (-1900)] & (65536 >> i7)) == 0 ? 29 : 30;
    }

    /* renamed from: c */
    private static String m11460c(int i6, int i7, int i8) {
        Map<Integer, String[]> map = f9384g;
        if (!map.containsKey(Integer.valueOf(i6))) {
            map.put(Integer.valueOf(i6), C1974j.m11482j(i6));
        }
        String[] strArr = map.get(Integer.valueOf(i6));
        String str = i6 + m11463f(i7, i8);
        for (String str2 : strArr) {
            if (str2.contains(str)) {
                return str2.replace(str, "");
            }
        }
        return "";
    }

    /* renamed from: d */
    private static String m11461d(int i6, int i7, int i8) {
        Map<Integer, String[]> map = f9382e;
        if (!map.containsKey(Integer.valueOf(i6))) {
            map.put(Integer.valueOf(i6), m11462e(i6));
        }
        String[] strArr = map.get(Integer.valueOf(i6));
        String str = i6 + m11463f(i7, i8);
        for (String str2 : strArr) {
            if (str2.contains(str)) {
                return str2.replace(str, "");
            }
        }
        return "";
    }

    /* renamed from: e */
    private static String[] m11462e(int i6) {
        StringBuilder sb;
        StringBuilder sb2;
        StringBuilder sb3;
        String[] strArr = new String[3];
        java.util.Calendar calendar = java.util.Calendar.getInstance();
        calendar.set(i6, 4, 1);
        int i7 = (7 - calendar.get(7)) + 1;
        if (i7 == 7) {
            sb = new StringBuilder();
            sb.append(m11458a(i6, 5, i7 + 1));
            sb.append(f9381d[0]);
            strArr[0] = sb.toString();
        } else {
            sb = new StringBuilder();
            sb.append(m11458a(i6, 5, i7 + 7 + 1));
            sb.append(f9381d[0]);
            strArr[0] = sb.toString();
        }
        calendar.set(i6, 5, 1);
        int i8 = (7 - calendar.get(7)) + 1;
        if (i8 == 7) {
            sb2 = new StringBuilder();
            sb2.append(m11458a(i6, 6, i8 + 7 + 1));
            sb2.append(f9381d[1]);
            strArr[1] = sb2.toString();
        } else {
            sb2 = new StringBuilder();
            sb2.append(m11458a(i6, 6, i8 + 7 + 7 + 1));
            sb2.append(f9381d[1]);
            strArr[1] = sb2.toString();
        }
        calendar.set(i6, 10, 1);
        int i9 = (7 - calendar.get(7)) + 1;
        if (i9 <= 2) {
            sb3 = new StringBuilder();
            sb3.append(m11458a(i6, 11, i9 + 21 + 5));
            sb3.append(f9381d[2]);
            strArr[2] = sb3.toString();
        } else {
            sb3 = new StringBuilder();
            sb3.append(m11458a(i6, 11, i9 + 14 + 5));
            sb3.append(f9381d[2]);
            strArr[2] = sb3.toString();
        }
        return strArr;
    }

    /* renamed from: f */
    private static String m11463f(int i6, int i7) {
        String str;
        Object obj;
        StringBuilder sb = new StringBuilder();
        if (i6 >= 10) {
            str = String.valueOf(i6);
        } else {
            str = "0" + i6;
        }
        sb.append(str);
        if (i7 >= 10) {
            obj = Integer.valueOf(i7);
        } else {
            obj = "0" + i7;
        }
        sb.append(obj);
        return sb.toString();
    }

    /* renamed from: g */
    private static String m11464g(int i6, int i7, int i8) {
        if (i7 == 12 && i8 == m11459b(i6, i7)) {
            return f9379b[0];
        }
        String m11463f = m11463f(i7, i8);
        for (String str : f9379b) {
            if (str.contains(m11463f)) {
                return str.replace(m11463f, "");
            }
        }
        return "";
    }

    /* renamed from: h */
    private static String m11465h(int i6, int i7) {
        String m11463f = m11463f(i6, i7);
        for (String str : f9383f) {
            if (str.contains(m11463f)) {
                return str.replace(m11463f, "");
            }
        }
        return "";
    }

    /* renamed from: i */
    static void m11466i(Context context) {
        if (f9378a != null) {
            return;
        }
        C1975k.m11509a(context);
        C1974j.m11486n(context);
        f9378a = context.getResources().getStringArray(C1970f.lunar_first_of_month);
        f9379b = context.getResources().getStringArray(C1970f.tradition_festival);
        f9380c = context.getResources().getStringArray(C1970f.lunar_str);
        f9381d = context.getResources().getStringArray(C1970f.special_festivals);
        f9383f = context.getResources().getStringArray(C1970f.solar_festival);
    }

    /* renamed from: j */
    private static String m11467j(int i6, int i7, int i8) {
        return i7 == 1 ? m11468k(i6, i8) : f9380c[i7 - 1];
    }

    /* renamed from: k */
    private static String m11468k(int i6, int i7) {
        if (i7 != 1) {
            return f9378a[i6 - 1];
        }
        return "闰" + f9378a[i6 - 1];
    }

    /* renamed from: l */
    public static void m11469l(Calendar calendar) {
        int year = calendar.getYear();
        int month = calendar.getMonth();
        int day = calendar.getDay();
        calendar.setWeekend(C1966b.m11339G(calendar));
        calendar.setWeek(C1966b.m11359t(calendar));
        Calendar calendar2 = new Calendar();
        calendar.setLunarCalendar(calendar2);
        int[] m11472c = C1969e.m11472c(year, month, day);
        calendar2.setYear(m11472c[0]);
        calendar2.setMonth(m11472c[1]);
        calendar2.setDay(m11472c[2]);
        calendar.setLeapYear(C1966b.m11336D(year));
        if (m11472c[3] == 1) {
            calendar.setLeapMonth(m11472c[1]);
            calendar2.setLeapMonth(m11472c[1]);
        }
        String m11460c = m11460c(year, month, day);
        String m11465h = m11465h(month, day);
        String m11464g = m11464g(m11472c[0], m11472c[1], m11472c[2]);
        String m11467j = m11467j(m11472c[1], m11472c[2], m11472c[3]);
        if (TextUtils.isEmpty(m11465h)) {
            m11465h = m11461d(year, month, day);
        }
        calendar.setSolarTerm(m11460c);
        calendar.setGregorianFestival(m11465h);
        calendar.setTraditionFestival(m11464g);
        calendar2.setTraditionFestival(m11464g);
        calendar2.setSolarTerm(m11460c);
        if (!TextUtils.isEmpty(m11460c)) {
            calendar.setLunar(m11460c);
        } else if (!TextUtils.isEmpty(m11465h)) {
            calendar.setLunar(m11465h);
        } else if (TextUtils.isEmpty(m11464g)) {
            calendar.setLunar(m11467j);
        } else {
            calendar.setLunar(m11464g);
        }
        calendar2.setLunar(m11467j);
    }
}
