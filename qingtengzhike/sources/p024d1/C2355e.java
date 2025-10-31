package p024d1;

import android.view.View;
import com.contrarywind.view.WheelView;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;
import p009b1.InterfaceC1336a;
import p016c1.C1376a;
import p016c1.C1377b;
import p025d2.InterfaceC2357b;
import p156x0.C3465b;
import p156x0.C3467d;
import p162y0.C3484a;
import p162y0.C3485b;

/* renamed from: d1.e */
/* loaded from: classes.dex */
public class C2355e {

    /* renamed from: t */
    public static DateFormat f11381t = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    /* renamed from: a */
    private View f11382a;

    /* renamed from: b */
    private WheelView f11383b;

    /* renamed from: c */
    private WheelView f11384c;

    /* renamed from: d */
    private WheelView f11385d;

    /* renamed from: e */
    private WheelView f11386e;

    /* renamed from: f */
    private WheelView f11387f;

    /* renamed from: g */
    private WheelView f11388g;

    /* renamed from: h */
    private int f11389h;

    /* renamed from: i */
    private boolean[] f11390i;

    /* renamed from: p */
    private int f11397p;

    /* renamed from: q */
    private int f11398q;

    /* renamed from: s */
    private InterfaceC1336a f11400s;

    /* renamed from: j */
    private int f11391j = 1900;

    /* renamed from: k */
    private int f11392k = 2100;

    /* renamed from: l */
    private int f11393l = 1;

    /* renamed from: m */
    private int f11394m = 12;

    /* renamed from: n */
    private int f11395n = 1;

    /* renamed from: o */
    private int f11396o = 31;

    /* renamed from: r */
    private boolean f11399r = false;

    /* renamed from: d1.e$a */
    class a implements InterfaceC2357b {
        a() {
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x0107  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x0118  */
        /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
        @Override // p025d2.InterfaceC2357b
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void mo12698a(int r5) {
            /*
                r4 = this;
                d1.e r0 = p024d1.C2355e.this
                int r0 = p024d1.C2355e.m12702a(r0)
                int r5 = r5 + r0
                d1.e r0 = p024d1.C2355e.this
                com.contrarywind.view.WheelView r0 = p024d1.C2355e.m12703b(r0)
                y0.a r1 = new y0.a
                java.util.ArrayList r2 = p016c1.C1376a.m7563d(r5)
                r1.<init>(r2)
                r0.setAdapter(r1)
                int r0 = p016c1.C1376a.m7566g(r5)
                if (r0 == 0) goto L44
                d1.e r0 = p024d1.C2355e.this
                com.contrarywind.view.WheelView r0 = p024d1.C2355e.m12703b(r0)
                int r0 = r0.getCurrentItem()
                int r1 = p016c1.C1376a.m7566g(r5)
                int r1 = r1 + (-1)
                if (r0 <= r1) goto L44
                d1.e r0 = p024d1.C2355e.this
                com.contrarywind.view.WheelView r0 = p024d1.C2355e.m12703b(r0)
                d1.e r1 = p024d1.C2355e.this
                com.contrarywind.view.WheelView r1 = p024d1.C2355e.m12703b(r1)
                int r1 = r1.getCurrentItem()
                int r1 = r1 + 1
                goto L54
            L44:
                d1.e r0 = p024d1.C2355e.this
                com.contrarywind.view.WheelView r0 = p024d1.C2355e.m12703b(r0)
                d1.e r1 = p024d1.C2355e.this
                com.contrarywind.view.WheelView r1 = p024d1.C2355e.m12703b(r1)
                int r1 = r1.getCurrentItem()
            L54:
                r0.setCurrentItem(r1)
                d1.e r0 = p024d1.C2355e.this
                com.contrarywind.view.WheelView r0 = p024d1.C2355e.m12706e(r0)
                int r0 = r0.getCurrentItem()
                int r1 = p016c1.C1376a.m7566g(r5)
                if (r1 == 0) goto Ld1
                d1.e r1 = p024d1.C2355e.this
                com.contrarywind.view.WheelView r1 = p024d1.C2355e.m12703b(r1)
                int r1 = r1.getCurrentItem()
                int r2 = p016c1.C1376a.m7566g(r5)
                int r2 = r2 + (-1)
                if (r1 <= r2) goto Ld1
                d1.e r1 = p024d1.C2355e.this
                com.contrarywind.view.WheelView r1 = p024d1.C2355e.m12703b(r1)
                int r1 = r1.getCurrentItem()
                int r2 = p016c1.C1376a.m7566g(r5)
                int r2 = r2 + 1
                if (r1 != r2) goto La6
                d1.e r1 = p024d1.C2355e.this
                com.contrarywind.view.WheelView r1 = p024d1.C2355e.m12706e(r1)
                y0.a r2 = new y0.a
                int r3 = p016c1.C1376a.m7565f(r5)
                java.util.ArrayList r3 = p016c1.C1376a.m7561b(r3)
                r2.<init>(r3)
                r1.setAdapter(r2)
                int r5 = p016c1.C1376a.m7565f(r5)
                goto L103
            La6:
                d1.e r1 = p024d1.C2355e.this
                com.contrarywind.view.WheelView r1 = p024d1.C2355e.m12706e(r1)
                y0.a r2 = new y0.a
                d1.e r3 = p024d1.C2355e.this
                com.contrarywind.view.WheelView r3 = p024d1.C2355e.m12703b(r3)
                int r3 = r3.getCurrentItem()
                int r3 = p016c1.C1376a.m7567h(r5, r3)
                java.util.ArrayList r3 = p016c1.C1376a.m7561b(r3)
                r2.<init>(r3)
                r1.setAdapter(r2)
                d1.e r1 = p024d1.C2355e.this
                com.contrarywind.view.WheelView r1 = p024d1.C2355e.m12703b(r1)
                int r1 = r1.getCurrentItem()
                goto Lff
            Ld1:
                d1.e r1 = p024d1.C2355e.this
                com.contrarywind.view.WheelView r1 = p024d1.C2355e.m12706e(r1)
                y0.a r2 = new y0.a
                d1.e r3 = p024d1.C2355e.this
                com.contrarywind.view.WheelView r3 = p024d1.C2355e.m12703b(r3)
                int r3 = r3.getCurrentItem()
                int r3 = r3 + 1
                int r3 = p016c1.C1376a.m7567h(r5, r3)
                java.util.ArrayList r3 = p016c1.C1376a.m7561b(r3)
                r2.<init>(r3)
                r1.setAdapter(r2)
                d1.e r1 = p024d1.C2355e.this
                com.contrarywind.view.WheelView r1 = p024d1.C2355e.m12703b(r1)
                int r1 = r1.getCurrentItem()
                int r1 = r1 + 1
            Lff:
                int r5 = p016c1.C1376a.m7567h(r5, r1)
            L103:
                int r5 = r5 + (-1)
                if (r0 <= r5) goto L110
                d1.e r0 = p024d1.C2355e.this
                com.contrarywind.view.WheelView r0 = p024d1.C2355e.m12706e(r0)
                r0.setCurrentItem(r5)
            L110:
                d1.e r5 = p024d1.C2355e.this
                b1.a r5 = p024d1.C2355e.m12707f(r5)
                if (r5 == 0) goto L121
                d1.e r5 = p024d1.C2355e.this
                b1.a r5 = p024d1.C2355e.m12707f(r5)
                r5.m7450a()
            L121:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: p024d1.C2355e.a.mo12698a(int):void");
        }
    }

    /* renamed from: d1.e$b */
    class b implements InterfaceC2357b {
        b() {
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x008a  */
        /* JADX WARN: Removed duplicated region for block: B:13:0x009b  */
        /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
        @Override // p025d2.InterfaceC2357b
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void mo12698a(int r6) {
            /*
                r5 = this;
                d1.e r0 = p024d1.C2355e.this
                com.contrarywind.view.WheelView r0 = p024d1.C2355e.m12708g(r0)
                int r0 = r0.getCurrentItem()
                d1.e r1 = p024d1.C2355e.this
                int r1 = p024d1.C2355e.m12702a(r1)
                int r0 = r0 + r1
                d1.e r1 = p024d1.C2355e.this
                com.contrarywind.view.WheelView r1 = p024d1.C2355e.m12706e(r1)
                int r1 = r1.getCurrentItem()
                int r2 = p016c1.C1376a.m7566g(r0)
                if (r2 == 0) goto L6a
                int r2 = p016c1.C1376a.m7566g(r0)
                int r2 = r2 + (-1)
                if (r6 <= r2) goto L6a
                d1.e r2 = p024d1.C2355e.this
                com.contrarywind.view.WheelView r2 = p024d1.C2355e.m12703b(r2)
                int r2 = r2.getCurrentItem()
                int r3 = p016c1.C1376a.m7566g(r0)
                int r3 = r3 + 1
                if (r2 != r3) goto L56
                d1.e r6 = p024d1.C2355e.this
                com.contrarywind.view.WheelView r6 = p024d1.C2355e.m12706e(r6)
                y0.a r2 = new y0.a
                int r3 = p016c1.C1376a.m7565f(r0)
                java.util.ArrayList r3 = p016c1.C1376a.m7561b(r3)
                r2.<init>(r3)
                r6.setAdapter(r2)
                int r6 = p016c1.C1376a.m7565f(r0)
                goto L86
            L56:
                d1.e r2 = p024d1.C2355e.this
                com.contrarywind.view.WheelView r2 = p024d1.C2355e.m12706e(r2)
                y0.a r3 = new y0.a
                int r4 = p016c1.C1376a.m7567h(r0, r6)
                java.util.ArrayList r4 = p016c1.C1376a.m7561b(r4)
                r3.<init>(r4)
                goto L7f
            L6a:
                d1.e r2 = p024d1.C2355e.this
                com.contrarywind.view.WheelView r2 = p024d1.C2355e.m12706e(r2)
                y0.a r3 = new y0.a
                int r6 = r6 + 1
                int r4 = p016c1.C1376a.m7567h(r0, r6)
                java.util.ArrayList r4 = p016c1.C1376a.m7561b(r4)
                r3.<init>(r4)
            L7f:
                r2.setAdapter(r3)
                int r6 = p016c1.C1376a.m7567h(r0, r6)
            L86:
                int r6 = r6 + (-1)
                if (r1 <= r6) goto L93
                d1.e r0 = p024d1.C2355e.this
                com.contrarywind.view.WheelView r0 = p024d1.C2355e.m12706e(r0)
                r0.setCurrentItem(r6)
            L93:
                d1.e r6 = p024d1.C2355e.this
                b1.a r6 = p024d1.C2355e.m12707f(r6)
                if (r6 == 0) goto La4
                d1.e r6 = p024d1.C2355e.this
                b1.a r6 = p024d1.C2355e.m12707f(r6)
                r6.m7450a()
            La4:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: p024d1.C2355e.b.mo12698a(int):void");
        }
    }

    /* renamed from: d1.e$c */
    class c implements InterfaceC2357b {

        /* renamed from: a */
        final /* synthetic */ List f11403a;

        /* renamed from: b */
        final /* synthetic */ List f11404b;

        c(List list, List list2) {
            this.f11403a = list;
            this.f11404b = list2;
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x00a3, code lost:
        
            if (r3 == r8.f11405c.f11394m) goto L15;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x00a5, code lost:
        
            r1 = r8.f11405c;
            r4 = 1;
            r5 = r1.f11396o;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x0107, code lost:
        
            if (r3 == r8.f11405c.f11393l) goto L12;
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x0156, code lost:
        
            if (r3 == r8.f11405c.f11394m) goto L15;
         */
        @Override // p025d2.InterfaceC2357b
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void mo12698a(int r9) {
            /*
                Method dump skipped, instructions count: 399
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: p024d1.C2355e.c.mo12698a(int):void");
        }
    }

    /* renamed from: d1.e$d */
    class d implements InterfaceC2357b {

        /* renamed from: a */
        final /* synthetic */ List f11406a;

        /* renamed from: b */
        final /* synthetic */ List f11407b;

        d(List list, List list2) {
            this.f11406a = list;
            this.f11407b = list2;
        }

        /* JADX WARN: Code restructure failed: missing block: B:26:0x0079, code lost:
        
            if (r6 == r18.f11408c.f11393l) goto L19;
         */
        /* JADX WARN: Removed duplicated region for block: B:10:0x00f6  */
        /* JADX WARN: Removed duplicated region for block: B:13:? A[RETURN, SYNTHETIC] */
        @Override // p025d2.InterfaceC2357b
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void mo12698a(int r19) {
            /*
                Method dump skipped, instructions count: 256
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: p024d1.C2355e.d.mo12698a(int):void");
        }
    }

    /* renamed from: d1.e$e */
    class e implements InterfaceC2357b {
        e() {
        }

        @Override // p025d2.InterfaceC2357b
        /* renamed from: a */
        public void mo12698a(int i6) {
            C2355e.this.f11400s.m7450a();
        }
    }

    public C2355e(View view, boolean[] zArr, int i6, int i7) {
        this.f11382a = view;
        this.f11390i = zArr;
        this.f11389h = i6;
        this.f11398q = i7;
    }

    /* renamed from: A */
    private void m12699A(int i6, int i7, int i8, boolean z5, int i9, int i10, int i11) {
        WheelView wheelView = (WheelView) this.f11382a.findViewById(C3465b.year);
        this.f11383b = wheelView;
        wheelView.setAdapter(new C3484a(C1376a.m7564e(this.f11391j, this.f11392k)));
        this.f11383b.setLabel("");
        this.f11383b.setCurrentItem(i6 - this.f11391j);
        this.f11383b.setGravity(this.f11389h);
        WheelView wheelView2 = (WheelView) this.f11382a.findViewById(C3465b.month);
        this.f11384c = wheelView2;
        wheelView2.setAdapter(new C3484a(C1376a.m7563d(i6)));
        this.f11384c.setLabel("");
        int m7566g = C1376a.m7566g(i6);
        if (m7566g == 0 || (i7 <= m7566g - 1 && !z5)) {
            this.f11384c.setCurrentItem(i7);
        } else {
            this.f11384c.setCurrentItem(i7 + 1);
        }
        this.f11384c.setGravity(this.f11389h);
        this.f11385d = (WheelView) this.f11382a.findViewById(C3465b.day);
        if (C1376a.m7566g(i6) == 0) {
            this.f11385d.setAdapter(new C3484a(C1376a.m7561b(C1376a.m7567h(i6, i7))));
        } else {
            this.f11385d.setAdapter(new C3484a(C1376a.m7561b(C1376a.m7565f(i6))));
        }
        this.f11385d.setLabel("");
        this.f11385d.setCurrentItem(i8 - 1);
        this.f11385d.setGravity(this.f11389h);
        WheelView wheelView3 = (WheelView) this.f11382a.findViewById(C3465b.hour);
        this.f11386e = wheelView3;
        wheelView3.setAdapter(new C3485b(0, 23));
        this.f11386e.setCurrentItem(i9);
        this.f11386e.setGravity(this.f11389h);
        WheelView wheelView4 = (WheelView) this.f11382a.findViewById(C3465b.min);
        this.f11387f = wheelView4;
        wheelView4.setAdapter(new C3485b(0, 59));
        this.f11387f.setCurrentItem(i10);
        this.f11387f.setGravity(this.f11389h);
        WheelView wheelView5 = (WheelView) this.f11382a.findViewById(C3465b.second);
        this.f11388g = wheelView5;
        wheelView5.setAdapter(new C3485b(0, 59));
        this.f11388g.setCurrentItem(i10);
        this.f11388g.setGravity(this.f11389h);
        this.f11383b.setOnItemSelectedListener(new a());
        this.f11384c.setOnItemSelectedListener(new b());
        m12716r(this.f11385d);
        m12716r(this.f11386e);
        m12716r(this.f11387f);
        m12716r(this.f11388g);
        boolean[] zArr = this.f11390i;
        if (zArr.length != 6) {
            throw new RuntimeException("type[] length is not 6");
        }
        this.f11383b.setVisibility(zArr[0] ? 0 : 8);
        this.f11384c.setVisibility(this.f11390i[1] ? 0 : 8);
        this.f11385d.setVisibility(this.f11390i[2] ? 0 : 8);
        this.f11386e.setVisibility(this.f11390i[3] ? 0 : 8);
        this.f11387f.setVisibility(this.f11390i[4] ? 0 : 8);
        this.f11388g.setVisibility(this.f11390i[5] ? 0 : 8);
        m12717s();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: E */
    public void m12700E(int i6, int i7, int i8, int i9, List<String> list, List<String> list2) {
        WheelView wheelView;
        C3485b c3485b;
        int currentItem = this.f11385d.getCurrentItem();
        if (list.contains(String.valueOf(i7))) {
            if (i9 > 31) {
                i9 = 31;
            }
            wheelView = this.f11385d;
            c3485b = new C3485b(i8, i9);
        } else if (list2.contains(String.valueOf(i7))) {
            if (i9 > 30) {
                i9 = 30;
            }
            wheelView = this.f11385d;
            c3485b = new C3485b(i8, i9);
        } else if ((i6 % 4 != 0 || i6 % 100 == 0) && i6 % 400 != 0) {
            if (i9 > 28) {
                i9 = 28;
            }
            wheelView = this.f11385d;
            c3485b = new C3485b(i8, i9);
        } else {
            if (i9 > 29) {
                i9 = 29;
            }
            wheelView = this.f11385d;
            c3485b = new C3485b(i8, i9);
        }
        wheelView.setAdapter(c3485b);
        if (currentItem > this.f11385d.getAdapter().mo7453a() - 1) {
            this.f11385d.setCurrentItem(this.f11385d.getAdapter().mo7453a() - 1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x031b  */
    /* renamed from: F */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m12701F(int r17, int r18, int r19, int r20, int r21, int r22) {
        /*
            Method dump skipped, instructions count: 803
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p024d1.C2355e.m12701F(int, int, int, int, int, int):void");
    }

    /* renamed from: n */
    private String m12715n() {
        int currentItem;
        boolean z5;
        StringBuilder sb = new StringBuilder();
        int currentItem2 = this.f11383b.getCurrentItem() + this.f11391j;
        if (C1376a.m7566g(currentItem2) == 0 || (this.f11384c.getCurrentItem() + 1) - C1376a.m7566g(currentItem2) <= 0) {
            currentItem = this.f11384c.getCurrentItem() + 1;
        } else {
            if ((this.f11384c.getCurrentItem() + 1) - C1376a.m7566g(currentItem2) == 1) {
                currentItem = this.f11384c.getCurrentItem();
                z5 = true;
                int[] m7569b = C1377b.m7569b(currentItem2, currentItem, this.f11385d.getCurrentItem() + 1, z5);
                sb.append(m7569b[0]);
                sb.append("-");
                sb.append(m7569b[1]);
                sb.append("-");
                sb.append(m7569b[2]);
                sb.append(" ");
                sb.append(this.f11386e.getCurrentItem());
                sb.append(":");
                sb.append(this.f11387f.getCurrentItem());
                sb.append(":");
                sb.append(this.f11388g.getCurrentItem());
                return sb.toString();
            }
            currentItem = this.f11384c.getCurrentItem();
        }
        z5 = false;
        int[] m7569b2 = C1377b.m7569b(currentItem2, currentItem, this.f11385d.getCurrentItem() + 1, z5);
        sb.append(m7569b2[0]);
        sb.append("-");
        sb.append(m7569b2[1]);
        sb.append("-");
        sb.append(m7569b2[2]);
        sb.append(" ");
        sb.append(this.f11386e.getCurrentItem());
        sb.append(":");
        sb.append(this.f11387f.getCurrentItem());
        sb.append(":");
        sb.append(this.f11388g.getCurrentItem());
        return sb.toString();
    }

    /* renamed from: r */
    private void m12716r(WheelView wheelView) {
        if (this.f11400s != null) {
            wheelView.setOnItemSelectedListener(new e());
        }
    }

    /* renamed from: s */
    private void m12717s() {
        this.f11385d.setTextSize(this.f11398q);
        this.f11384c.setTextSize(this.f11398q);
        this.f11383b.setTextSize(this.f11398q);
        this.f11386e.setTextSize(this.f11398q);
        this.f11387f.setTextSize(this.f11398q);
        this.f11388g.setTextSize(this.f11398q);
    }

    /* renamed from: B */
    public void m12718B(boolean z5) {
        this.f11399r = z5;
    }

    /* renamed from: C */
    public void m12719C(int i6, int i7, int i8, int i9, int i10, int i11) {
        if (!this.f11399r) {
            m12701F(i6, i7, i8, i9, i10, i11);
        } else {
            int[] m7571d = C1377b.m7571d(i6, i7 + 1, i8);
            m12699A(m7571d[0], m7571d[1] - 1, m7571d[2], m7571d[3] == 1, i9, i10, i11);
        }
    }

    /* renamed from: D */
    public void m12720D(Calendar calendar, Calendar calendar2) {
        if (calendar == null && calendar2 != null) {
            int i6 = calendar2.get(1);
            int i7 = calendar2.get(2) + 1;
            int i8 = calendar2.get(5);
            int i9 = this.f11391j;
            if (i6 <= i9) {
                if (i6 != i9) {
                    return;
                }
                int i10 = this.f11393l;
                if (i7 <= i10 && (i7 != i10 || i8 <= this.f11395n)) {
                    return;
                }
            }
            this.f11392k = i6;
            this.f11394m = i7;
            this.f11396o = i8;
            return;
        }
        if (calendar == null || calendar2 != null) {
            if (calendar == null || calendar2 == null) {
                return;
            }
            this.f11391j = calendar.get(1);
            this.f11392k = calendar2.get(1);
            this.f11393l = calendar.get(2) + 1;
            this.f11394m = calendar2.get(2) + 1;
            this.f11395n = calendar.get(5);
            this.f11396o = calendar2.get(5);
            return;
        }
        int i11 = calendar.get(1);
        int i12 = calendar.get(2) + 1;
        int i13 = calendar.get(5);
        int i14 = this.f11392k;
        if (i11 >= i14) {
            if (i11 != i14) {
                return;
            }
            int i15 = this.f11394m;
            if (i12 >= i15 && (i12 != i15 || i13 >= this.f11396o)) {
                return;
            }
        }
        this.f11393l = i12;
        this.f11395n = i13;
        this.f11391j = i11;
    }

    /* renamed from: G */
    public void m12721G(int i6) {
        this.f11391j = i6;
    }

    /* renamed from: H */
    public void m12722H(int i6) {
        this.f11385d.setTextColorCenter(i6);
        this.f11384c.setTextColorCenter(i6);
        this.f11383b.setTextColorCenter(i6);
        this.f11386e.setTextColorCenter(i6);
        this.f11387f.setTextColorCenter(i6);
        this.f11388g.setTextColorCenter(i6);
    }

    /* renamed from: I */
    public void m12723I(int i6) {
        this.f11385d.setTextColorOut(i6);
        this.f11384c.setTextColorOut(i6);
        this.f11383b.setTextColorOut(i6);
        this.f11386e.setTextColorOut(i6);
        this.f11387f.setTextColorOut(i6);
        this.f11388g.setTextColorOut(i6);
    }

    /* renamed from: J */
    public void m12724J(int i6, int i7, int i8, int i9, int i10, int i11) {
        this.f11383b.setTextXOffset(i6);
        this.f11384c.setTextXOffset(i7);
        this.f11385d.setTextXOffset(i8);
        this.f11386e.setTextXOffset(i9);
        this.f11387f.setTextXOffset(i10);
        this.f11388g.setTextXOffset(i11);
    }

    /* renamed from: o */
    public String m12725o() {
        int currentItem;
        int currentItem2;
        if (this.f11399r) {
            return m12715n();
        }
        StringBuilder sb = new StringBuilder();
        if (this.f11397p == this.f11391j) {
            int currentItem3 = this.f11384c.getCurrentItem();
            int i6 = this.f11393l;
            if (currentItem3 + i6 == i6) {
                sb.append(this.f11383b.getCurrentItem() + this.f11391j);
                sb.append("-");
                sb.append(this.f11384c.getCurrentItem() + this.f11393l);
                sb.append("-");
                currentItem2 = this.f11385d.getCurrentItem() + this.f11395n;
                sb.append(currentItem2);
                sb.append(" ");
                sb.append(this.f11386e.getCurrentItem());
                sb.append(":");
                sb.append(this.f11387f.getCurrentItem());
                sb.append(":");
                sb.append(this.f11388g.getCurrentItem());
                return sb.toString();
            }
            sb.append(this.f11383b.getCurrentItem() + this.f11391j);
            sb.append("-");
            currentItem = this.f11384c.getCurrentItem() + this.f11393l;
        } else {
            sb.append(this.f11383b.getCurrentItem() + this.f11391j);
            sb.append("-");
            currentItem = this.f11384c.getCurrentItem() + 1;
        }
        sb.append(currentItem);
        sb.append("-");
        currentItem2 = this.f11385d.getCurrentItem() + 1;
        sb.append(currentItem2);
        sb.append(" ");
        sb.append(this.f11386e.getCurrentItem());
        sb.append(":");
        sb.append(this.f11387f.getCurrentItem());
        sb.append(":");
        sb.append(this.f11388g.getCurrentItem());
        return sb.toString();
    }

    /* renamed from: p */
    public void m12726p(boolean z5) {
        this.f11385d.m8204i(z5);
        this.f11384c.m8204i(z5);
        this.f11383b.m8204i(z5);
        this.f11386e.m8204i(z5);
        this.f11387f.m8204i(z5);
        this.f11388g.m8204i(z5);
    }

    /* renamed from: q */
    public void m12727q(boolean z5) {
        this.f11385d.setAlphaGradient(z5);
        this.f11384c.setAlphaGradient(z5);
        this.f11383b.setAlphaGradient(z5);
        this.f11386e.setAlphaGradient(z5);
        this.f11387f.setAlphaGradient(z5);
        this.f11388g.setAlphaGradient(z5);
    }

    /* renamed from: t */
    public void m12728t(boolean z5) {
        this.f11383b.setCyclic(z5);
        this.f11384c.setCyclic(z5);
        this.f11385d.setCyclic(z5);
        this.f11386e.setCyclic(z5);
        this.f11387f.setCyclic(z5);
        this.f11388g.setCyclic(z5);
    }

    /* renamed from: u */
    public void m12729u(int i6) {
        this.f11385d.setDividerColor(i6);
        this.f11384c.setDividerColor(i6);
        this.f11383b.setDividerColor(i6);
        this.f11386e.setDividerColor(i6);
        this.f11387f.setDividerColor(i6);
        this.f11388g.setDividerColor(i6);
    }

    /* renamed from: v */
    public void m12730v(WheelView.DividerType dividerType) {
        this.f11385d.setDividerType(dividerType);
        this.f11384c.setDividerType(dividerType);
        this.f11383b.setDividerType(dividerType);
        this.f11386e.setDividerType(dividerType);
        this.f11387f.setDividerType(dividerType);
        this.f11388g.setDividerType(dividerType);
    }

    /* renamed from: w */
    public void m12731w(int i6) {
        this.f11392k = i6;
    }

    /* renamed from: x */
    public void m12732x(int i6) {
        this.f11385d.setItemsVisibleCount(i6);
        this.f11384c.setItemsVisibleCount(i6);
        this.f11383b.setItemsVisibleCount(i6);
        this.f11386e.setItemsVisibleCount(i6);
        this.f11387f.setItemsVisibleCount(i6);
        this.f11388g.setItemsVisibleCount(i6);
    }

    /* renamed from: y */
    public void m12733y(String str, String str2, String str3, String str4, String str5, String str6) {
        if (this.f11399r) {
            return;
        }
        if (str != null) {
            this.f11383b.setLabel(str);
        } else {
            this.f11383b.setLabel(this.f11382a.getContext().getString(C3467d.pickerview_year));
        }
        WheelView wheelView = this.f11384c;
        if (str2 == null) {
            str2 = this.f11382a.getContext().getString(C3467d.pickerview_month);
        }
        wheelView.setLabel(str2);
        WheelView wheelView2 = this.f11385d;
        if (str3 != null) {
            wheelView2.setLabel(str3);
        } else {
            wheelView2.setLabel(this.f11382a.getContext().getString(C3467d.pickerview_day));
        }
        WheelView wheelView3 = this.f11386e;
        if (str4 != null) {
            wheelView3.setLabel(str4);
        } else {
            wheelView3.setLabel(this.f11382a.getContext().getString(C3467d.pickerview_hours));
        }
        WheelView wheelView4 = this.f11387f;
        if (str5 != null) {
            wheelView4.setLabel(str5);
        } else {
            wheelView4.setLabel(this.f11382a.getContext().getString(C3467d.pickerview_minutes));
        }
        WheelView wheelView5 = this.f11388g;
        if (str6 != null) {
            wheelView5.setLabel(str6);
        } else {
            wheelView5.setLabel(this.f11382a.getContext().getString(C3467d.pickerview_seconds));
        }
    }

    /* renamed from: z */
    public void m12734z(float f6) {
        this.f11385d.setLineSpacingMultiplier(f6);
        this.f11384c.setLineSpacingMultiplier(f6);
        this.f11383b.setLineSpacingMultiplier(f6);
        this.f11386e.setLineSpacingMultiplier(f6);
        this.f11387f.setLineSpacingMultiplier(f6);
        this.f11388g.setLineSpacingMultiplier(f6);
    }
}
