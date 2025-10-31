package androidx.constraintlayout.core;

import androidx.constraintlayout.core.C0372d;
import androidx.constraintlayout.core.SolverVariable;
import java.util.ArrayList;

/* renamed from: androidx.constraintlayout.core.b */
/* loaded from: classes.dex */
public class C0370b implements C0372d.a {

    /* renamed from: e */
    public a f1645e;

    /* renamed from: a */
    SolverVariable f1641a = null;

    /* renamed from: b */
    float f1642b = 0.0f;

    /* renamed from: c */
    boolean f1643c = false;

    /* renamed from: d */
    ArrayList<SolverVariable> f1644d = new ArrayList<>();

    /* renamed from: f */
    boolean f1646f = false;

    /* renamed from: androidx.constraintlayout.core.b$a */
    public interface a {
        /* renamed from: a */
        float mo1565a(int i6);

        /* renamed from: b */
        float mo1566b(SolverVariable solverVariable, boolean z5);

        /* renamed from: c */
        int mo1567c();

        void clear();

        /* renamed from: d */
        float mo1568d(SolverVariable solverVariable);

        /* renamed from: e */
        boolean mo1569e(SolverVariable solverVariable);

        /* renamed from: f */
        float mo1570f(C0370b c0370b, boolean z5);

        /* renamed from: g */
        void mo1571g(SolverVariable solverVariable, float f6);

        /* renamed from: h */
        SolverVariable mo1572h(int i6);

        /* renamed from: i */
        void mo1573i(SolverVariable solverVariable, float f6, boolean z5);

        /* renamed from: j */
        void mo1574j(float f6);

        /* renamed from: k */
        void mo1575k();
    }

    public C0370b() {
    }

    public C0370b(C0371c c0371c) {
        this.f1645e = new C0369a(this, c0371c);
    }

    /* renamed from: u */
    private boolean m1576u(SolverVariable solverVariable, C0372d c0372d) {
        return solverVariable.f1623q <= 1;
    }

    /* renamed from: w */
    private SolverVariable m1577w(boolean[] zArr, SolverVariable solverVariable) {
        SolverVariable.Type type;
        int mo1567c = this.f1645e.mo1567c();
        SolverVariable solverVariable2 = null;
        float f6 = 0.0f;
        for (int i6 = 0; i6 < mo1567c; i6++) {
            float mo1565a = this.f1645e.mo1565a(i6);
            if (mo1565a < 0.0f) {
                SolverVariable mo1572h = this.f1645e.mo1572h(i6);
                if ((zArr == null || !zArr[mo1572h.f1613g]) && mo1572h != solverVariable && (((type = mo1572h.f1620n) == SolverVariable.Type.SLACK || type == SolverVariable.Type.ERROR) && mo1565a < f6)) {
                    f6 = mo1565a;
                    solverVariable2 = mo1572h;
                }
            }
        }
        return solverVariable2;
    }

    /* renamed from: A */
    public void m1578A(C0372d c0372d, SolverVariable solverVariable, boolean z5) {
        if (solverVariable == null || !solverVariable.f1617k) {
            return;
        }
        this.f1642b += solverVariable.f1616j * this.f1645e.mo1568d(solverVariable);
        this.f1645e.mo1566b(solverVariable, z5);
        if (z5) {
            solverVariable.m1560d(this);
        }
        if (C0372d.f1653t && this.f1645e.mo1567c() == 0) {
            this.f1646f = true;
            c0372d.f1659a = true;
        }
    }

    /* renamed from: B */
    public void mo1579B(C0372d c0372d, C0370b c0370b, boolean z5) {
        this.f1642b += c0370b.f1642b * this.f1645e.mo1570f(c0370b, z5);
        if (z5) {
            c0370b.f1641a.m1560d(this);
        }
        if (C0372d.f1653t && this.f1641a != null && this.f1645e.mo1567c() == 0) {
            this.f1646f = true;
            c0372d.f1659a = true;
        }
    }

    /* renamed from: C */
    public void m1580C(C0372d c0372d, SolverVariable solverVariable, boolean z5) {
        if (solverVariable == null || !solverVariable.f1624r) {
            return;
        }
        float mo1568d = this.f1645e.mo1568d(solverVariable);
        this.f1642b += solverVariable.f1626t * mo1568d;
        this.f1645e.mo1566b(solverVariable, z5);
        if (z5) {
            solverVariable.m1560d(this);
        }
        this.f1645e.mo1573i(c0372d.f1672n.f1650d[solverVariable.f1625s], mo1568d, z5);
        if (C0372d.f1653t && this.f1645e.mo1567c() == 0) {
            this.f1646f = true;
            c0372d.f1659a = true;
        }
    }

    /* renamed from: D */
    public void m1581D(C0372d c0372d) {
        if (c0372d.f1665g.length == 0) {
            return;
        }
        boolean z5 = false;
        while (!z5) {
            int mo1567c = this.f1645e.mo1567c();
            for (int i6 = 0; i6 < mo1567c; i6++) {
                SolverVariable mo1572h = this.f1645e.mo1572h(i6);
                if (mo1572h.f1614h != -1 || mo1572h.f1617k || mo1572h.f1624r) {
                    this.f1644d.add(mo1572h);
                }
            }
            int size = this.f1644d.size();
            if (size > 0) {
                for (int i7 = 0; i7 < size; i7++) {
                    SolverVariable solverVariable = this.f1644d.get(i7);
                    if (solverVariable.f1617k) {
                        m1578A(c0372d, solverVariable, true);
                    } else if (solverVariable.f1624r) {
                        m1580C(c0372d, solverVariable, true);
                    } else {
                        mo1579B(c0372d, c0372d.f1665g[solverVariable.f1614h], true);
                    }
                }
                this.f1644d.clear();
            } else {
                z5 = true;
            }
        }
        if (C0372d.f1653t && this.f1641a != null && this.f1645e.mo1567c() == 0) {
            this.f1646f = true;
            c0372d.f1659a = true;
        }
    }

    @Override // androidx.constraintlayout.core.C0372d.a
    /* renamed from: a */
    public SolverVariable mo1582a(C0372d c0372d, boolean[] zArr) {
        return m1577w(zArr, null);
    }

    @Override // androidx.constraintlayout.core.C0372d.a
    /* renamed from: b */
    public void mo1583b(SolverVariable solverVariable) {
        int i6 = solverVariable.f1615i;
        float f6 = 1.0f;
        if (i6 != 1) {
            if (i6 == 2) {
                f6 = 1000.0f;
            } else if (i6 == 3) {
                f6 = 1000000.0f;
            } else if (i6 == 4) {
                f6 = 1.0E9f;
            } else if (i6 == 5) {
                f6 = 1.0E12f;
            }
        }
        this.f1645e.mo1571g(solverVariable, f6);
    }

    @Override // androidx.constraintlayout.core.C0372d.a
    /* renamed from: c */
    public void mo1584c(C0372d.a aVar) {
        if (aVar instanceof C0370b) {
            C0370b c0370b = (C0370b) aVar;
            this.f1641a = null;
            this.f1645e.clear();
            for (int i6 = 0; i6 < c0370b.f1645e.mo1567c(); i6++) {
                this.f1645e.mo1573i(c0370b.f1645e.mo1572h(i6), c0370b.f1645e.mo1565a(i6), true);
            }
        }
    }

    @Override // androidx.constraintlayout.core.C0372d.a
    public void clear() {
        this.f1645e.clear();
        this.f1641a = null;
        this.f1642b = 0.0f;
    }

    /* renamed from: d */
    public C0370b m1585d(C0372d c0372d, int i6) {
        this.f1645e.mo1571g(c0372d.m1628o(i6, "ep"), 1.0f);
        this.f1645e.mo1571g(c0372d.m1628o(i6, "em"), -1.0f);
        return this;
    }

    /* renamed from: e */
    C0370b m1586e(SolverVariable solverVariable, int i6) {
        this.f1645e.mo1571g(solverVariable, i6);
        return this;
    }

    /* renamed from: f */
    boolean m1587f(C0372d c0372d) {
        boolean z5;
        SolverVariable m1588g = m1588g(c0372d);
        if (m1588g == null) {
            z5 = true;
        } else {
            m1603x(m1588g);
            z5 = false;
        }
        if (this.f1645e.mo1567c() == 0) {
            this.f1646f = true;
        }
        return z5;
    }

    /* renamed from: g */
    SolverVariable m1588g(C0372d c0372d) {
        int mo1567c = this.f1645e.mo1567c();
        SolverVariable solverVariable = null;
        SolverVariable solverVariable2 = null;
        boolean z5 = false;
        boolean z6 = false;
        float f6 = 0.0f;
        float f7 = 0.0f;
        for (int i6 = 0; i6 < mo1567c; i6++) {
            float mo1565a = this.f1645e.mo1565a(i6);
            SolverVariable mo1572h = this.f1645e.mo1572h(i6);
            if (mo1572h.f1620n == SolverVariable.Type.UNRESTRICTED) {
                if (solverVariable == null || f6 > mo1565a) {
                    z5 = m1576u(mo1572h, c0372d);
                    f6 = mo1565a;
                    solverVariable = mo1572h;
                } else if (!z5 && m1576u(mo1572h, c0372d)) {
                    f6 = mo1565a;
                    solverVariable = mo1572h;
                    z5 = true;
                }
            } else if (solverVariable == null && mo1565a < 0.0f) {
                if (solverVariable2 == null || f7 > mo1565a) {
                    z6 = m1576u(mo1572h, c0372d);
                    f7 = mo1565a;
                    solverVariable2 = mo1572h;
                } else if (!z6 && m1576u(mo1572h, c0372d)) {
                    f7 = mo1565a;
                    solverVariable2 = mo1572h;
                    z6 = true;
                }
            }
        }
        return solverVariable != null ? solverVariable : solverVariable2;
    }

    @Override // androidx.constraintlayout.core.C0372d.a
    public SolverVariable getKey() {
        return this.f1641a;
    }

    /* renamed from: h */
    C0370b m1589h(SolverVariable solverVariable, SolverVariable solverVariable2, int i6, float f6, SolverVariable solverVariable3, SolverVariable solverVariable4, int i7) {
        float f7;
        int i8;
        if (solverVariable2 == solverVariable3) {
            this.f1645e.mo1571g(solverVariable, 1.0f);
            this.f1645e.mo1571g(solverVariable4, 1.0f);
            this.f1645e.mo1571g(solverVariable2, -2.0f);
            return this;
        }
        if (f6 == 0.5f) {
            this.f1645e.mo1571g(solverVariable, 1.0f);
            this.f1645e.mo1571g(solverVariable2, -1.0f);
            this.f1645e.mo1571g(solverVariable3, -1.0f);
            this.f1645e.mo1571g(solverVariable4, 1.0f);
            if (i6 > 0 || i7 > 0) {
                i8 = (-i6) + i7;
                f7 = i8;
            }
            return this;
        }
        if (f6 <= 0.0f) {
            this.f1645e.mo1571g(solverVariable, -1.0f);
            this.f1645e.mo1571g(solverVariable2, 1.0f);
            f7 = i6;
        } else {
            if (f6 < 1.0f) {
                float f8 = 1.0f - f6;
                this.f1645e.mo1571g(solverVariable, f8 * 1.0f);
                this.f1645e.mo1571g(solverVariable2, f8 * (-1.0f));
                this.f1645e.mo1571g(solverVariable3, (-1.0f) * f6);
                this.f1645e.mo1571g(solverVariable4, 1.0f * f6);
                if (i6 > 0 || i7 > 0) {
                    f7 = ((-i6) * f8) + (i7 * f6);
                }
                return this;
            }
            this.f1645e.mo1571g(solverVariable4, -1.0f);
            this.f1645e.mo1571g(solverVariable3, 1.0f);
            i8 = -i7;
            f7 = i8;
        }
        this.f1642b = f7;
        return this;
    }

    /* renamed from: i */
    C0370b m1590i(SolverVariable solverVariable, int i6) {
        this.f1641a = solverVariable;
        float f6 = i6;
        solverVariable.f1616j = f6;
        this.f1642b = f6;
        this.f1646f = true;
        return this;
    }

    @Override // androidx.constraintlayout.core.C0372d.a
    public boolean isEmpty() {
        return this.f1641a == null && this.f1642b == 0.0f && this.f1645e.mo1567c() == 0;
    }

    /* renamed from: j */
    C0370b m1591j(SolverVariable solverVariable, SolverVariable solverVariable2, float f6) {
        this.f1645e.mo1571g(solverVariable, -1.0f);
        this.f1645e.mo1571g(solverVariable2, f6);
        return this;
    }

    /* renamed from: k */
    public C0370b m1592k(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, SolverVariable solverVariable4, float f6) {
        this.f1645e.mo1571g(solverVariable, -1.0f);
        this.f1645e.mo1571g(solverVariable2, 1.0f);
        this.f1645e.mo1571g(solverVariable3, f6);
        this.f1645e.mo1571g(solverVariable4, -f6);
        return this;
    }

    /* renamed from: l */
    public C0370b m1593l(float f6, float f7, float f8, SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, SolverVariable solverVariable4) {
        this.f1642b = 0.0f;
        if (f7 == 0.0f || f6 == f8) {
            this.f1645e.mo1571g(solverVariable, 1.0f);
            this.f1645e.mo1571g(solverVariable2, -1.0f);
            this.f1645e.mo1571g(solverVariable4, 1.0f);
            this.f1645e.mo1571g(solverVariable3, -1.0f);
        } else if (f6 == 0.0f) {
            this.f1645e.mo1571g(solverVariable, 1.0f);
            this.f1645e.mo1571g(solverVariable2, -1.0f);
        } else if (f8 == 0.0f) {
            this.f1645e.mo1571g(solverVariable3, 1.0f);
            this.f1645e.mo1571g(solverVariable4, -1.0f);
        } else {
            float f9 = (f6 / f7) / (f8 / f7);
            this.f1645e.mo1571g(solverVariable, 1.0f);
            this.f1645e.mo1571g(solverVariable2, -1.0f);
            this.f1645e.mo1571g(solverVariable4, f9);
            this.f1645e.mo1571g(solverVariable3, -f9);
        }
        return this;
    }

    /* renamed from: m */
    public C0370b m1594m(SolverVariable solverVariable, int i6) {
        a aVar;
        float f6;
        if (i6 < 0) {
            this.f1642b = i6 * (-1);
            aVar = this.f1645e;
            f6 = 1.0f;
        } else {
            this.f1642b = i6;
            aVar = this.f1645e;
            f6 = -1.0f;
        }
        aVar.mo1571g(solverVariable, f6);
        return this;
    }

    /* renamed from: n */
    public C0370b m1595n(SolverVariable solverVariable, SolverVariable solverVariable2, int i6) {
        boolean z5 = false;
        if (i6 != 0) {
            if (i6 < 0) {
                i6 *= -1;
                z5 = true;
            }
            this.f1642b = i6;
        }
        if (z5) {
            this.f1645e.mo1571g(solverVariable, 1.0f);
            this.f1645e.mo1571g(solverVariable2, -1.0f);
        } else {
            this.f1645e.mo1571g(solverVariable, -1.0f);
            this.f1645e.mo1571g(solverVariable2, 1.0f);
        }
        return this;
    }

    /* renamed from: o */
    public C0370b m1596o(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, int i6) {
        boolean z5 = false;
        if (i6 != 0) {
            if (i6 < 0) {
                i6 *= -1;
                z5 = true;
            }
            this.f1642b = i6;
        }
        if (z5) {
            this.f1645e.mo1571g(solverVariable, 1.0f);
            this.f1645e.mo1571g(solverVariable2, -1.0f);
            this.f1645e.mo1571g(solverVariable3, -1.0f);
        } else {
            this.f1645e.mo1571g(solverVariable, -1.0f);
            this.f1645e.mo1571g(solverVariable2, 1.0f);
            this.f1645e.mo1571g(solverVariable3, 1.0f);
        }
        return this;
    }

    /* renamed from: p */
    public C0370b m1597p(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, int i6) {
        boolean z5 = false;
        if (i6 != 0) {
            if (i6 < 0) {
                i6 *= -1;
                z5 = true;
            }
            this.f1642b = i6;
        }
        if (z5) {
            this.f1645e.mo1571g(solverVariable, 1.0f);
            this.f1645e.mo1571g(solverVariable2, -1.0f);
            this.f1645e.mo1571g(solverVariable3, 1.0f);
        } else {
            this.f1645e.mo1571g(solverVariable, -1.0f);
            this.f1645e.mo1571g(solverVariable2, 1.0f);
            this.f1645e.mo1571g(solverVariable3, -1.0f);
        }
        return this;
    }

    /* renamed from: q */
    public C0370b m1598q(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, SolverVariable solverVariable4, float f6) {
        this.f1645e.mo1571g(solverVariable3, 0.5f);
        this.f1645e.mo1571g(solverVariable4, 0.5f);
        this.f1645e.mo1571g(solverVariable, -0.5f);
        this.f1645e.mo1571g(solverVariable2, -0.5f);
        this.f1642b = -f6;
        return this;
    }

    /* renamed from: r */
    void m1599r() {
        float f6 = this.f1642b;
        if (f6 < 0.0f) {
            this.f1642b = f6 * (-1.0f);
            this.f1645e.mo1575k();
        }
    }

    /* renamed from: s */
    boolean m1600s() {
        SolverVariable solverVariable = this.f1641a;
        return solverVariable != null && (solverVariable.f1620n == SolverVariable.Type.UNRESTRICTED || this.f1642b >= 0.0f);
    }

    /* renamed from: t */
    boolean m1601t(SolverVariable solverVariable) {
        return this.f1645e.mo1569e(solverVariable);
    }

    public String toString() {
        return m1605z();
    }

    /* renamed from: v */
    public SolverVariable m1602v(SolverVariable solverVariable) {
        return m1577w(null, solverVariable);
    }

    /* renamed from: x */
    void m1603x(SolverVariable solverVariable) {
        SolverVariable solverVariable2 = this.f1641a;
        if (solverVariable2 != null) {
            this.f1645e.mo1571g(solverVariable2, -1.0f);
            this.f1641a.f1614h = -1;
            this.f1641a = null;
        }
        float mo1566b = this.f1645e.mo1566b(solverVariable, true) * (-1.0f);
        this.f1641a = solverVariable;
        if (mo1566b == 1.0f) {
            return;
        }
        this.f1642b /= mo1566b;
        this.f1645e.mo1574j(mo1566b);
    }

    /* renamed from: y */
    public void m1604y() {
        this.f1641a = null;
        this.f1645e.clear();
        this.f1642b = 0.0f;
        this.f1646f = false;
    }

    /*  JADX ERROR: ConcurrentModificationException in pass: ConstructorVisitor
        java.util.ConcurrentModificationException
        	at java.base/java.util.ArrayList$Itr.checkForComodification(Unknown Source)
        	at java.base/java.util.ArrayList$Itr.next(Unknown Source)
        	at jadx.core.dex.visitors.ConstructorVisitor.insertPhiInsn(ConstructorVisitor.java:139)
        	at jadx.core.dex.visitors.ConstructorVisitor.processInvoke(ConstructorVisitor.java:91)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:56)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    /* renamed from: z */
    java.lang.String m1605z() {
        /*
            r10 = this;
            androidx.constraintlayout.core.SolverVariable r0 = r10.f1641a
            java.lang.String r1 = ""
            if (r0 != 0) goto L14
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r1)
            java.lang.String r1 = "0"
            r0.append(r1)
            goto L21
        L14:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r1)
            androidx.constraintlayout.core.SolverVariable r1 = r10.f1641a
            r0.append(r1)
        L21:
            java.lang.String r0 = r0.toString()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            java.lang.String r0 = " = "
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            float r1 = r10.f1642b
            r2 = 0
            r3 = 1
            r4 = 0
            int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r1 == 0) goto L52
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            float r0 = r10.f1642b
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r1 = 1
            goto L53
        L52:
            r1 = 0
        L53:
            androidx.constraintlayout.core.b$a r5 = r10.f1645e
            int r5 = r5.mo1567c()
        L59:
            if (r2 >= r5) goto Ld2
            androidx.constraintlayout.core.b$a r6 = r10.f1645e
            androidx.constraintlayout.core.SolverVariable r6 = r6.mo1572h(r2)
            if (r6 != 0) goto L64
            goto Lcf
        L64:
            androidx.constraintlayout.core.b$a r7 = r10.f1645e
            float r7 = r7.mo1565a(r2)
            int r8 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r8 != 0) goto L6f
            goto Lcf
        L6f:
            java.lang.String r6 = r6.toString()
            r9 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r1 != 0) goto L86
            int r1 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r1 >= 0) goto Lab
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            java.lang.String r0 = "- "
            goto La2
        L86:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            if (r8 <= 0) goto L9a
            r1.<init>()
            r1.append(r0)
            java.lang.String r0 = " + "
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            goto Lab
        L9a:
            r1.<init>()
            r1.append(r0)
            java.lang.String r0 = " - "
        La2:
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            float r7 = r7 * r9
        Lab:
            r1 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r1 != 0) goto Lb7
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            goto Lc4
        Lb7:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = " "
        Lc4:
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = r1.toString()
            r1 = 1
        Lcf:
            int r2 = r2 + 1
            goto L59
        Ld2:
            if (r1 != 0) goto Le5
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            java.lang.String r0 = "0.0"
            r1.append(r0)
            java.lang.String r0 = r1.toString()
        Le5:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.C0370b.m1605z():java.lang.String");
    }
}
