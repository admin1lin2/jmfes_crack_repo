package com.haibin.calendarview;

import android.annotation.SuppressLint;
import android.content.Context;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/* renamed from: com.haibin.calendarview.b */
/* loaded from: classes.dex */
final class C1966b {
    /* renamed from: A */
    static List<Calendar> m11333A(Calendar calendar, C1967c c1967c, int i6) {
        java.util.Calendar calendar2 = java.util.Calendar.getInstance();
        calendar2.set(calendar.getYear(), calendar.getMonth() - 1, calendar.getDay(), 12, 0);
        long timeInMillis = calendar2.getTimeInMillis();
        ArrayList arrayList = new ArrayList();
        calendar2.setTimeInMillis(timeInMillis);
        Calendar calendar3 = new Calendar();
        calendar3.setYear(calendar.getYear());
        calendar3.setMonth(calendar.getMonth());
        calendar3.setDay(calendar.getDay());
        if (calendar3.equals(c1967c.m11424i())) {
            calendar3.setCurrentDay(true);
        }
        C1968d.m11469l(calendar3);
        calendar3.setCurrentMonth(true);
        arrayList.add(calendar3);
        for (int i7 = 1; i7 <= 6; i7++) {
            calendar2.setTimeInMillis((i7 * 86400000) + timeInMillis);
            Calendar calendar4 = new Calendar();
            calendar4.setYear(calendar2.get(1));
            calendar4.setMonth(calendar2.get(2) + 1);
            calendar4.setDay(calendar2.get(5));
            if (calendar4.equals(c1967c.m11424i())) {
                calendar4.setCurrentDay(true);
            }
            C1968d.m11469l(calendar4);
            calendar4.setCurrentMonth(true);
            arrayList.add(calendar4);
        }
        return arrayList;
    }

    /* renamed from: B */
    static boolean m11334B(Calendar calendar, int i6, int i7, int i8, int i9, int i10, int i11) {
        java.util.Calendar calendar2 = java.util.Calendar.getInstance();
        calendar2.set(i6, i7 - 1, i8);
        long timeInMillis = calendar2.getTimeInMillis();
        calendar2.set(i9, i10 - 1, i11);
        long timeInMillis2 = calendar2.getTimeInMillis();
        calendar2.set(calendar.getYear(), calendar.getMonth() - 1, calendar.getDay());
        long timeInMillis3 = calendar2.getTimeInMillis();
        return timeInMillis3 >= timeInMillis && timeInMillis3 <= timeInMillis2;
    }

    /* renamed from: C */
    static boolean m11335C(Calendar calendar, C1967c c1967c) {
        return m11334B(calendar, c1967c.m11451w(), c1967c.m11455y(), c1967c.m11453x(), c1967c.m11441r(), c1967c.m11445t(), c1967c.m11443s());
    }

    /* renamed from: D */
    static boolean m11336D(int i6) {
        return (i6 % 4 == 0 && i6 % 100 != 0) || i6 % 400 == 0;
    }

    /* renamed from: E */
    private static boolean m11337E(Calendar calendar, C1967c c1967c) {
        java.util.Calendar calendar2 = java.util.Calendar.getInstance();
        calendar2.set(c1967c.m11451w(), c1967c.m11455y() - 1, c1967c.m11453x(), 12, 0);
        long timeInMillis = calendar2.getTimeInMillis();
        calendar2.set(calendar.getYear(), calendar.getMonth() - 1, calendar.getDay(), 12, 0);
        return calendar2.getTimeInMillis() < timeInMillis;
    }

    /* renamed from: F */
    static boolean m11338F(int i6, int i7, int i8, int i9, int i10, int i11) {
        return i6 >= i8 && i6 <= i10 && (i6 != i8 || i7 >= i9) && (i6 != i10 || i7 <= i11);
    }

    /* renamed from: G */
    static boolean m11339G(Calendar calendar) {
        int m11359t = m11359t(calendar);
        return m11359t == 0 || m11359t == 6;
    }

    /* renamed from: a */
    static int m11340a(int i6, int i7, int i8, int i9, int i10, int i11) {
        Calendar calendar = new Calendar();
        calendar.setYear(i6);
        calendar.setMonth(i7);
        calendar.setDay(i8);
        Calendar calendar2 = new Calendar();
        calendar2.setYear(i9);
        calendar2.setMonth(i10);
        calendar2.setDay(i11);
        return calendar.compareTo(calendar2);
    }

    /* renamed from: b */
    static int m11341b(Calendar calendar, Calendar calendar2) {
        if (calendar == null) {
            return Integer.MIN_VALUE;
        }
        if (calendar2 == null) {
            return Integer.MAX_VALUE;
        }
        java.util.Calendar calendar3 = java.util.Calendar.getInstance();
        calendar3.set(calendar.getYear(), calendar.getMonth() - 1, calendar.getDay(), 12, 0, 0);
        long timeInMillis = calendar3.getTimeInMillis();
        calendar3.set(calendar2.getYear(), calendar2.getMonth() - 1, calendar2.getDay(), 12, 0, 0);
        return (int) ((timeInMillis - calendar3.getTimeInMillis()) / 86400000);
    }

    /* renamed from: c */
    static int m11342c(Context context, float f6) {
        return (int) ((f6 * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    @SuppressLint({"SimpleDateFormat"})
    /* renamed from: d */
    static int m11343d(String str, Date date) {
        return Integer.parseInt(new SimpleDateFormat(str).format(date));
    }

    /* renamed from: e */
    static Calendar m11344e(int i6, C1967c c1967c) {
        Calendar calendar = new Calendar();
        calendar.setYear((((c1967c.m11455y() + i6) - 1) / 12) + c1967c.m11451w());
        calendar.setMonth((((i6 + c1967c.m11455y()) - 1) % 12) + 1);
        if (c1967c.m11432m() != 0) {
            int m11346g = m11346g(calendar.getYear(), calendar.getMonth());
            Calendar calendar2 = c1967c.f9362q0;
            if (calendar2 == null || calendar2.getDay() == 0) {
                m11346g = 1;
            } else if (m11346g >= calendar2.getDay()) {
                m11346g = calendar2.getDay();
            }
            calendar.setDay(m11346g);
        } else {
            calendar.setDay(1);
        }
        if (!m11335C(calendar, c1967c)) {
            calendar = m11337E(calendar, c1967c) ? c1967c.m11447u() : c1967c.m11437p();
        }
        calendar.setCurrentMonth(calendar.getYear() == c1967c.m11424i().getYear() && calendar.getMonth() == c1967c.m11424i().getMonth());
        calendar.setCurrentDay(calendar.equals(c1967c.m11424i()));
        C1968d.m11469l(calendar);
        return calendar;
    }

    /* renamed from: f */
    static Calendar m11345f(int i6, int i7, int i8, int i9, int i10) {
        java.util.Calendar calendar = java.util.Calendar.getInstance();
        calendar.set(i6, i7 - 1, i8, 12, 0);
        long timeInMillis = ((i9 - 1) * 7 * 86400000) + calendar.getTimeInMillis();
        calendar.setTimeInMillis(timeInMillis);
        calendar.setTimeInMillis(timeInMillis - (m11364y(calendar.get(1), calendar.get(2) + 1, calendar.get(5), i10) * 86400000));
        Calendar calendar2 = new Calendar();
        calendar2.setYear(calendar.get(1));
        calendar2.setMonth(calendar.get(2) + 1);
        calendar2.setDay(calendar.get(5));
        return calendar2;
    }

    /* renamed from: g */
    static int m11346g(int i6, int i7) {
        int i8 = (i7 == 1 || i7 == 3 || i7 == 5 || i7 == 7 || i7 == 8 || i7 == 10 || i7 == 12) ? 31 : 0;
        if (i7 == 4 || i7 == 6 || i7 == 9 || i7 == 11) {
            i8 = 30;
        }
        return i7 == 2 ? m11336D(i6) ? 29 : 28 : i8;
    }

    /* renamed from: h */
    static int m11347h(int i6, int i7, int i8) {
        return m11348i(i6, i7, m11346g(i6, i7), i8);
    }

    /* renamed from: i */
    private static int m11348i(int i6, int i7, int i8, int i9) {
        java.util.Calendar calendar = java.util.Calendar.getInstance();
        calendar.set(i6, i7 - 1, i8);
        int i10 = calendar.get(7);
        if (i9 == 1) {
            return 7 - i10;
        }
        if (i9 == 2) {
            if (i10 == 1) {
                return 0;
            }
            return (7 - i10) + 1;
        }
        if (i10 == 7) {
            return 6;
        }
        return (7 - i10) - 1;
    }

    /* renamed from: j */
    static int m11349j(int i6, int i7, int i8, int i9) {
        java.util.Calendar.getInstance().set(i6, i7 - 1, 1, 12, 0, 0);
        int m11352m = m11352m(i6, i7, i9);
        int m11346g = m11346g(i6, i7);
        return (((m11352m + m11346g) + m11348i(i6, i7, m11346g, i9)) / 7) * i8;
    }

    /* renamed from: k */
    static int m11350k(int i6, int i7, int i8, int i9, int i10) {
        return i10 == 0 ? i8 * 6 : m11349j(i6, i7, i8, i9);
    }

    /* renamed from: l */
    static int m11351l(int i6, int i7, int i8, int i9) {
        if (i9 == 0) {
            return 6;
        }
        return ((m11352m(i6, i7, i8) + m11346g(i6, i7)) + m11347h(i6, i7, i8)) / 7;
    }

    /* renamed from: m */
    static int m11352m(int i6, int i7, int i8) {
        java.util.Calendar calendar = java.util.Calendar.getInstance();
        calendar.set(i6, i7 - 1, 1, 12, 0, 0);
        int i9 = calendar.get(7);
        if (i8 == 1) {
            return i9 - 1;
        }
        if (i8 == 2) {
            if (i9 == 1) {
                return 6;
            }
            return i9 - i8;
        }
        if (i9 == 7) {
            return 0;
        }
        return i9;
    }

    /* renamed from: n */
    static int m11353n(Calendar calendar, int i6) {
        java.util.Calendar calendar2 = java.util.Calendar.getInstance();
        calendar2.set(calendar.getYear(), calendar.getMonth() - 1, 1, 12, 0, 0);
        int i7 = calendar2.get(7);
        if (i6 == 1) {
            return i7 - 1;
        }
        if (i6 == 2) {
            if (i7 == 1) {
                return 6;
            }
            return i7 - i6;
        }
        if (i7 == 7) {
            return 0;
        }
        return i7;
    }

    /* renamed from: o */
    static Calendar m11354o(Calendar calendar) {
        java.util.Calendar calendar2 = java.util.Calendar.getInstance();
        calendar2.set(calendar.getYear(), calendar.getMonth() - 1, calendar.getDay(), 12, 0, 0);
        calendar2.setTimeInMillis(calendar2.getTimeInMillis() + 86400000);
        Calendar calendar3 = new Calendar();
        calendar3.setYear(calendar2.get(1));
        calendar3.setMonth(calendar2.get(2) + 1);
        calendar3.setDay(calendar2.get(5));
        return calendar3;
    }

    /* renamed from: p */
    static Calendar m11355p(Calendar calendar) {
        java.util.Calendar calendar2 = java.util.Calendar.getInstance();
        calendar2.set(calendar.getYear(), calendar.getMonth() - 1, calendar.getDay(), 12, 0, 0);
        calendar2.setTimeInMillis(calendar2.getTimeInMillis() - 86400000);
        Calendar calendar3 = new Calendar();
        calendar3.setYear(calendar2.get(1));
        calendar3.setMonth(calendar2.get(2) + 1);
        calendar3.setDay(calendar2.get(5));
        return calendar3;
    }

    /* renamed from: q */
    static Calendar m11356q(Calendar calendar, C1967c c1967c) {
        return (!m11335C(c1967c.m11424i(), c1967c) || c1967c.m11432m() == 2) ? m11335C(calendar, c1967c) ? calendar : c1967c.m11447u().isSameMonth(calendar) ? c1967c.m11447u() : c1967c.m11437p() : c1967c.m11414d();
    }

    /* renamed from: r */
    static List<Calendar> m11357r(Calendar calendar, C1967c c1967c) {
        long timeInMillis = calendar.getTimeInMillis();
        java.util.Calendar calendar2 = java.util.Calendar.getInstance();
        calendar2.set(calendar.getYear(), calendar.getMonth() - 1, calendar.getDay(), 12, 0);
        int i6 = calendar2.get(7);
        if (c1967c.m11399R() == 1) {
            i6--;
        } else if (c1967c.m11399R() == 2) {
            i6 = i6 == 1 ? 6 : i6 - c1967c.m11399R();
        } else if (i6 == 7) {
            i6 = 0;
        }
        java.util.Calendar calendar3 = java.util.Calendar.getInstance();
        calendar3.setTimeInMillis(timeInMillis - (i6 * 86400000));
        Calendar calendar4 = new Calendar();
        calendar4.setYear(calendar3.get(1));
        calendar4.setMonth(calendar3.get(2) + 1);
        calendar4.setDay(calendar3.get(5));
        return m11333A(calendar4, c1967c, c1967c.m11399R());
    }

    /* renamed from: s */
    static int m11358s(int i6, int i7, int i8, int i9, int i10, int i11, int i12) {
        java.util.Calendar calendar = java.util.Calendar.getInstance();
        calendar.set(i6, i7 - 1, i8);
        long timeInMillis = calendar.getTimeInMillis();
        int m11364y = m11364y(i6, i7, i8, i12);
        calendar.set(i9, i10 - 1, i11);
        return ((m11364y + m11362w(i9, i10, i11, i12)) + (((int) ((calendar.getTimeInMillis() - timeInMillis) / 86400000)) + 1)) / 7;
    }

    /* renamed from: t */
    static int m11359t(Calendar calendar) {
        java.util.Calendar.getInstance().set(calendar.getYear(), calendar.getMonth() - 1, calendar.getDay());
        return r0.get(7) - 1;
    }

    /* renamed from: u */
    static int m11360u(Calendar calendar, int i6, int i7, int i8, int i9) {
        java.util.Calendar calendar2 = java.util.Calendar.getInstance();
        calendar2.set(i6, i7 - 1, i8);
        long timeInMillis = calendar2.getTimeInMillis();
        int m11364y = m11364y(i6, i7, i8, i9);
        int m11364y2 = m11364y(calendar.getYear(), calendar.getMonth(), calendar.getDay(), i9);
        int year = calendar.getYear();
        int month = calendar.getMonth() - 1;
        int day = calendar.getDay();
        if (m11364y2 == 0) {
            day++;
        }
        calendar2.set(year, month, day);
        return ((m11364y + ((int) ((calendar2.getTimeInMillis() - timeInMillis) / 86400000))) / 7) + 1;
    }

    /* renamed from: v */
    static int m11361v(Calendar calendar, int i6) {
        java.util.Calendar.getInstance().set(calendar.getYear(), calendar.getMonth() - 1, 1, 12, 0, 0);
        return (((calendar.getDay() + m11353n(calendar, i6)) - 1) / 7) + 1;
    }

    /* renamed from: w */
    public static int m11362w(int i6, int i7, int i8, int i9) {
        java.util.Calendar calendar = java.util.Calendar.getInstance();
        calendar.set(i6, i7 - 1, i8, 12, 0);
        int i10 = calendar.get(7);
        if (i9 == 1) {
            return 7 - i10;
        }
        if (i9 == 2) {
            if (i10 == 1) {
                return 0;
            }
            return (7 - i10) + 1;
        }
        if (i10 == 7) {
            return 6;
        }
        return (7 - i10) - 1;
    }

    /* renamed from: x */
    static int m11363x(Calendar calendar, int i6) {
        return m11364y(calendar.getYear(), calendar.getMonth(), calendar.getDay(), i6);
    }

    /* renamed from: y */
    private static int m11364y(int i6, int i7, int i8, int i9) {
        java.util.Calendar calendar = java.util.Calendar.getInstance();
        calendar.set(i6, i7 - 1, i8, 12, 0);
        int i10 = calendar.get(7);
        if (i9 == 1) {
            return i10 - 1;
        }
        if (i9 == 2) {
            if (i10 == 1) {
                return 6;
            }
            return i10 - i9;
        }
        if (i10 == 7) {
            return 0;
        }
        return i10;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x008e A[SYNTHETIC] */
    /* renamed from: z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static java.util.List<com.haibin.calendarview.Calendar> m11365z(int r12, int r13, com.haibin.calendarview.Calendar r14, int r15) {
        /*
            java.util.Calendar r0 = java.util.Calendar.getInstance()
            int r1 = r13 + (-1)
            r2 = 1
            r0.set(r12, r1, r2)
            int r15 = m11352m(r12, r13, r15)
            int r0 = m11346g(r12, r13)
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r4 = 12
            r5 = 0
            if (r13 != r2) goto L2c
            int r1 = r12 + (-1)
            int r6 = r13 + 1
            if (r15 != 0) goto L24
            r7 = 0
            goto L28
        L24:
            int r7 = m11346g(r1, r4)
        L28:
            r8 = r7
            r7 = r6
            r6 = r12
            goto L4f
        L2c:
            if (r13 != r4) goto L3f
            int r4 = r12 + 1
            if (r15 != 0) goto L34
            r7 = 0
            goto L39
        L34:
            int r6 = m11346g(r12, r1)
            r7 = r6
        L39:
            r6 = r4
            r8 = r7
            r7 = 1
            r4 = r1
            r1 = r12
            goto L4f
        L3f:
            int r6 = r13 + 1
            if (r15 != 0) goto L45
            r7 = 0
            goto L4a
        L45:
            int r4 = m11346g(r12, r1)
            r7 = r4
        L4a:
            r4 = r1
            r8 = r7
            r1 = r12
            r7 = r6
            r6 = r1
        L4f:
            r9 = 1
        L50:
            r10 = 42
            if (r5 >= r10) goto L97
            com.haibin.calendarview.Calendar r10 = new com.haibin.calendarview.Calendar
            r10.<init>()
            if (r5 >= r15) goto L69
            r10.setYear(r1)
            r10.setMonth(r4)
            int r11 = r8 - r15
            int r11 = r11 + r5
        L64:
            int r11 = r11 + r2
            r10.setDay(r11)
            goto L85
        L69:
            int r11 = r0 + r15
            if (r5 < r11) goto L79
            r10.setYear(r6)
            r10.setMonth(r7)
            r10.setDay(r9)
            int r9 = r9 + 1
            goto L85
        L79:
            r10.setYear(r12)
            r10.setMonth(r13)
            r10.setCurrentMonth(r2)
            int r11 = r5 - r15
            goto L64
        L85:
            boolean r11 = r10.equals(r14)
            if (r11 == 0) goto L8e
            r10.setCurrentDay(r2)
        L8e:
            com.haibin.calendarview.C1968d.m11469l(r10)
            r3.add(r10)
            int r5 = r5 + 1
            goto L50
        L97:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.haibin.calendarview.C1966b.m11365z(int, int, com.haibin.calendarview.Calendar, int):java.util.List");
    }
}
