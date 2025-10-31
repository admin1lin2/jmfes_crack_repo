package p172z4;

import java.util.Date;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;
import kotlin.text.C2749s;
import okhttp3.C3075a0;
import okhttp3.C3080d;
import okhttp3.C3112t;
import okhttp3.C3117y;
import p013b5.C1349c;
import p160x4.C3479d;

/* renamed from: z4.b */
/* loaded from: classes.dex */
public final class C3511b {

    /* renamed from: c */
    public static final a f14582c = new a(null);

    /* renamed from: a */
    private final C3117y f14583a;

    /* renamed from: b */
    private final C3075a0 f14584b;

    /* renamed from: z4.b$a */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(C2704f c2704f) {
            this();
        }

        /* renamed from: a */
        public final boolean m17383a(C3075a0 response, C3117y request) {
            C2706h.m14205f(response, "response");
            C2706h.m14205f(request, "request");
            int m15387j = response.m15387j();
            if (m15387j != 200 && m15387j != 410 && m15387j != 414 && m15387j != 501 && m15387j != 203 && m15387j != 204) {
                if (m15387j != 307) {
                    if (m15387j != 308 && m15387j != 404 && m15387j != 405) {
                        switch (m15387j) {
                            case 300:
                            case 301:
                                break;
                            case 302:
                                break;
                            default:
                                return false;
                        }
                    }
                }
                if (C3075a0.m15375s(response, "Expires", null, 2, null) == null && response.m15384f().m15425c() == -1 && !response.m15384f().m15424b() && !response.m15384f().m15423a()) {
                    return false;
                }
            }
            return (response.m15384f().m15430h() || request.m15956b().m15430h()) ? false : true;
        }
    }

    /* renamed from: z4.b$b */
    public static final class b {

        /* renamed from: a */
        private final long f14585a;

        /* renamed from: b */
        private final C3117y f14586b;

        /* renamed from: c */
        private final C3075a0 f14587c;

        /* renamed from: d */
        private Date f14588d;

        /* renamed from: e */
        private String f14589e;

        /* renamed from: f */
        private Date f14590f;

        /* renamed from: g */
        private String f14591g;

        /* renamed from: h */
        private Date f14592h;

        /* renamed from: i */
        private long f14593i;

        /* renamed from: j */
        private long f14594j;

        /* renamed from: k */
        private String f14595k;

        /* renamed from: l */
        private int f14596l;

        public b(long j6, C3117y request, C3075a0 c3075a0) {
            boolean m14436q;
            boolean m14436q2;
            boolean m14436q3;
            boolean m14436q4;
            boolean m14436q5;
            C2706h.m14205f(request, "request");
            this.f14585a = j6;
            this.f14586b = request;
            this.f14587c = c3075a0;
            this.f14596l = -1;
            if (c3075a0 != null) {
                this.f14593i = c3075a0.m15382I();
                this.f14594j = c3075a0.m15380G();
                C3112t m15391u = c3075a0.m15391u();
                int size = m15391u.size();
                for (int i6 = 0; i6 < size; i6++) {
                    String m15806b = m15391u.m15806b(i6);
                    String m15808d = m15391u.m15808d(i6);
                    m14436q = C2749s.m14436q(m15806b, "Date", true);
                    if (m14436q) {
                        this.f14588d = C1349c.m7476a(m15808d);
                        this.f14589e = m15808d;
                    } else {
                        m14436q2 = C2749s.m14436q(m15806b, "Expires", true);
                        if (m14436q2) {
                            this.f14592h = C1349c.m7476a(m15808d);
                        } else {
                            m14436q3 = C2749s.m14436q(m15806b, "Last-Modified", true);
                            if (m14436q3) {
                                this.f14590f = C1349c.m7476a(m15808d);
                                this.f14591g = m15808d;
                            } else {
                                m14436q4 = C2749s.m14436q(m15806b, "ETag", true);
                                if (m14436q4) {
                                    this.f14595k = m15808d;
                                } else {
                                    m14436q5 = C2749s.m14436q(m15806b, "Age", true);
                                    if (m14436q5) {
                                        this.f14596l = C3479d.m17145U(m15808d, -1);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        /* renamed from: a */
        private final long m17384a() {
            Date date = this.f14588d;
            long max = date != null ? Math.max(0L, this.f14594j - date.getTime()) : 0L;
            int i6 = this.f14596l;
            if (i6 != -1) {
                max = Math.max(max, TimeUnit.SECONDS.toMillis(i6));
            }
            long j6 = this.f14594j;
            return max + (j6 - this.f14593i) + (this.f14585a - j6);
        }

        /* renamed from: c */
        private final C3511b m17385c() {
            String str;
            if (this.f14587c == null) {
                return new C3511b(this.f14586b, null);
            }
            if ((!this.f14586b.m15960f() || this.f14587c.m15389p() != null) && C3511b.f14582c.m17383a(this.f14587c, this.f14586b)) {
                C3080d m15956b = this.f14586b.m15956b();
                if (m15956b.m15429g() || m17387e(this.f14586b)) {
                    return new C3511b(this.f14586b, null);
                }
                C3080d m15384f = this.f14587c.m15384f();
                long m17384a = m17384a();
                long m17386d = m17386d();
                if (m15956b.m15425c() != -1) {
                    m17386d = Math.min(m17386d, TimeUnit.SECONDS.toMillis(m15956b.m15425c()));
                }
                long j6 = 0;
                long millis = m15956b.m15427e() != -1 ? TimeUnit.SECONDS.toMillis(m15956b.m15427e()) : 0L;
                if (!m15384f.m15428f() && m15956b.m15426d() != -1) {
                    j6 = TimeUnit.SECONDS.toMillis(m15956b.m15426d());
                }
                if (!m15384f.m15429g()) {
                    long j7 = millis + m17384a;
                    if (j7 < j6 + m17386d) {
                        C3075a0.a m15377D = this.f14587c.m15377D();
                        if (j7 >= m17386d) {
                            m15377D.m15395a("Warning", "110 HttpURLConnection \"Response is stale\"");
                        }
                        if (m17384a > 86400000 && m17388f()) {
                            m15377D.m15395a("Warning", "113 HttpURLConnection \"Heuristic expiration\"");
                        }
                        return new C3511b(null, m15377D.m15397c());
                    }
                }
                String str2 = this.f14595k;
                if (str2 != null) {
                    str = "If-None-Match";
                } else {
                    if (this.f14590f != null) {
                        str2 = this.f14591g;
                    } else {
                        if (this.f14588d == null) {
                            return new C3511b(this.f14586b, null);
                        }
                        str2 = this.f14589e;
                    }
                    str = "If-Modified-Since";
                }
                C3112t.a m15807c = this.f14586b.m15959e().m15807c();
                C2706h.m14202c(str2);
                m15807c.m15812c(str, str2);
                return new C3511b(this.f14586b.m15962h().m15967d(m15807c.m15813d()).m15965b(), this.f14587c);
            }
            return new C3511b(this.f14586b, null);
        }

        /* renamed from: d */
        private final long m17386d() {
            C3075a0 c3075a0 = this.f14587c;
            C2706h.m14202c(c3075a0);
            if (c3075a0.m15384f().m15425c() != -1) {
                return TimeUnit.SECONDS.toMillis(r0.m15425c());
            }
            Date date = this.f14592h;
            if (date != null) {
                Date date2 = this.f14588d;
                long time = date.getTime() - (date2 != null ? date2.getTime() : this.f14594j);
                if (time > 0) {
                    return time;
                }
                return 0L;
            }
            if (this.f14590f == null || this.f14587c.m15381H().m15963i().m15836m() != null) {
                return 0L;
            }
            Date date3 = this.f14588d;
            long time2 = date3 != null ? date3.getTime() : this.f14593i;
            Date date4 = this.f14590f;
            C2706h.m14202c(date4);
            long time3 = time2 - date4.getTime();
            if (time3 > 0) {
                return time3 / 10;
            }
            return 0L;
        }

        /* renamed from: e */
        private final boolean m17387e(C3117y c3117y) {
            return (c3117y.m15958d("If-Modified-Since") == null && c3117y.m15958d("If-None-Match") == null) ? false : true;
        }

        /* renamed from: f */
        private final boolean m17388f() {
            C3075a0 c3075a0 = this.f14587c;
            C2706h.m14202c(c3075a0);
            return c3075a0.m15384f().m15425c() == -1 && this.f14592h == null;
        }

        /* renamed from: b */
        public final C3511b m17389b() {
            C3511b m17385c = m17385c();
            return (m17385c.m17382b() == null || !this.f14586b.m15956b().m15431i()) ? m17385c : new C3511b(null, null);
        }
    }

    public C3511b(C3117y c3117y, C3075a0 c3075a0) {
        this.f14583a = c3117y;
        this.f14584b = c3075a0;
    }

    /* renamed from: a */
    public final C3075a0 m17381a() {
        return this.f14584b;
    }

    /* renamed from: b */
    public final C3117y m17382b() {
        return this.f14583a;
    }
}
