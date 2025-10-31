package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.C0371c;
import androidx.constraintlayout.core.SolverVariable;
import androidx.constraintlayout.core.widgets.analyzer.C0387g;
import androidx.constraintlayout.core.widgets.analyzer.C0393m;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes.dex */
public class ConstraintAnchor {

    /* renamed from: b */
    private int f1704b;

    /* renamed from: c */
    private boolean f1705c;

    /* renamed from: d */
    public final ConstraintWidget f1706d;

    /* renamed from: e */
    public final Type f1707e;

    /* renamed from: f */
    public ConstraintAnchor f1708f;

    /* renamed from: i */
    SolverVariable f1711i;

    /* renamed from: a */
    private HashSet<ConstraintAnchor> f1703a = null;

    /* renamed from: g */
    public int f1709g = 0;

    /* renamed from: h */
    int f1710h = Integer.MIN_VALUE;

    public enum Type {
        NONE,
        LEFT,
        TOP,
        RIGHT,
        BOTTOM,
        BASELINE,
        CENTER,
        CENTER_X,
        CENTER_Y
    }

    /* renamed from: androidx.constraintlayout.core.widgets.ConstraintAnchor$a */
    static /* synthetic */ class C0377a {

        /* renamed from: a */
        static final /* synthetic */ int[] f1713a;

        static {
            int[] iArr = new int[Type.values().length];
            f1713a = iArr;
            try {
                iArr[Type.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1713a[Type.LEFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1713a[Type.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f1713a[Type.TOP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f1713a[Type.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f1713a[Type.BASELINE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f1713a[Type.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f1713a[Type.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f1713a[Type.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public ConstraintAnchor(ConstraintWidget constraintWidget, Type type) {
        this.f1706d = constraintWidget;
        this.f1707e = type;
    }

    /* renamed from: a */
    public boolean m1655a(ConstraintAnchor constraintAnchor, int i6) {
        return m1656b(constraintAnchor, i6, Integer.MIN_VALUE, false);
    }

    /* renamed from: b */
    public boolean m1656b(ConstraintAnchor constraintAnchor, int i6, int i7, boolean z5) {
        if (constraintAnchor == null) {
            m1671q();
            return true;
        }
        if (!z5 && !m1670p(constraintAnchor)) {
            return false;
        }
        this.f1708f = constraintAnchor;
        if (constraintAnchor.f1703a == null) {
            constraintAnchor.f1703a = new HashSet<>();
        }
        HashSet<ConstraintAnchor> hashSet = this.f1708f.f1703a;
        if (hashSet != null) {
            hashSet.add(this);
        }
        this.f1709g = i6;
        this.f1710h = i7;
        return true;
    }

    /* renamed from: c */
    public void m1657c(int i6, ArrayList<C0393m> arrayList, C0393m c0393m) {
        HashSet<ConstraintAnchor> hashSet = this.f1703a;
        if (hashSet != null) {
            Iterator<ConstraintAnchor> it = hashSet.iterator();
            while (it.hasNext()) {
                C0387g.m1859a(it.next().f1706d, i6, arrayList, c0393m);
            }
        }
    }

    /* renamed from: d */
    public HashSet<ConstraintAnchor> m1658d() {
        return this.f1703a;
    }

    /* renamed from: e */
    public int m1659e() {
        if (this.f1705c) {
            return this.f1704b;
        }
        return 0;
    }

    /* renamed from: f */
    public int m1660f() {
        ConstraintAnchor constraintAnchor;
        if (this.f1706d.m1725X() == 8) {
            return 0;
        }
        return (this.f1710h == Integer.MIN_VALUE || (constraintAnchor = this.f1708f) == null || constraintAnchor.f1706d.m1725X() != 8) ? this.f1709g : this.f1710h;
    }

    /* renamed from: g */
    public final ConstraintAnchor m1661g() {
        switch (C0377a.f1713a[this.f1707e.ordinal()]) {
            case 1:
            case 6:
            case 7:
            case 8:
            case 9:
                return null;
            case 2:
                return this.f1706d.f1751S;
            case 3:
                return this.f1706d.f1747Q;
            case 4:
                return this.f1706d.f1753T;
            case 5:
                return this.f1706d.f1749R;
            default:
                throw new AssertionError(this.f1707e.name());
        }
    }

    /* renamed from: h */
    public ConstraintWidget m1662h() {
        return this.f1706d;
    }

    /* renamed from: i */
    public SolverVariable m1663i() {
        return this.f1711i;
    }

    /* renamed from: j */
    public ConstraintAnchor m1664j() {
        return this.f1708f;
    }

    /* renamed from: k */
    public Type m1665k() {
        return this.f1707e;
    }

    /* renamed from: l */
    public boolean m1666l() {
        HashSet<ConstraintAnchor> hashSet = this.f1703a;
        if (hashSet == null) {
            return false;
        }
        Iterator<ConstraintAnchor> it = hashSet.iterator();
        while (it.hasNext()) {
            if (it.next().m1661g().m1669o()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: m */
    public boolean m1667m() {
        HashSet<ConstraintAnchor> hashSet = this.f1703a;
        return hashSet != null && hashSet.size() > 0;
    }

    /* renamed from: n */
    public boolean m1668n() {
        return this.f1705c;
    }

    /* renamed from: o */
    public boolean m1669o() {
        return this.f1708f != null;
    }

    /* renamed from: p */
    public boolean m1670p(ConstraintAnchor constraintAnchor) {
        if (constraintAnchor == null) {
            return false;
        }
        Type m1665k = constraintAnchor.m1665k();
        Type type = this.f1707e;
        if (m1665k == type) {
            return type != Type.BASELINE || (constraintAnchor.m1662h().m1733b0() && m1662h().m1733b0());
        }
        switch (C0377a.f1713a[type.ordinal()]) {
            case 1:
                return (m1665k == Type.BASELINE || m1665k == Type.CENTER_X || m1665k == Type.CENTER_Y) ? false : true;
            case 2:
            case 3:
                boolean z5 = m1665k == Type.LEFT || m1665k == Type.RIGHT;
                if (constraintAnchor.m1662h() instanceof C0398f) {
                    return z5 || m1665k == Type.CENTER_X;
                }
                return z5;
            case 4:
            case 5:
                boolean z6 = m1665k == Type.TOP || m1665k == Type.BOTTOM;
                if (constraintAnchor.m1662h() instanceof C0398f) {
                    return z6 || m1665k == Type.CENTER_Y;
                }
                return z6;
            case 6:
                return (m1665k == Type.LEFT || m1665k == Type.RIGHT) ? false : true;
            case 7:
            case 8:
            case 9:
                return false;
            default:
                throw new AssertionError(this.f1707e.name());
        }
    }

    /* renamed from: q */
    public void m1671q() {
        HashSet<ConstraintAnchor> hashSet;
        ConstraintAnchor constraintAnchor = this.f1708f;
        if (constraintAnchor != null && (hashSet = constraintAnchor.f1703a) != null) {
            hashSet.remove(this);
            if (this.f1708f.f1703a.size() == 0) {
                this.f1708f.f1703a = null;
            }
        }
        this.f1703a = null;
        this.f1708f = null;
        this.f1709g = 0;
        this.f1710h = Integer.MIN_VALUE;
        this.f1705c = false;
        this.f1704b = 0;
    }

    /* renamed from: r */
    public void m1672r() {
        this.f1705c = false;
        this.f1704b = 0;
    }

    /* renamed from: s */
    public void m1673s(C0371c c0371c) {
        SolverVariable solverVariable = this.f1711i;
        if (solverVariable == null) {
            this.f1711i = new SolverVariable(SolverVariable.Type.UNRESTRICTED, null);
        } else {
            solverVariable.m1561e();
        }
    }

    /* renamed from: t */
    public void m1674t(int i6) {
        this.f1704b = i6;
        this.f1705c = true;
    }

    public String toString() {
        return this.f1706d.m1788v() + ":" + this.f1707e.toString();
    }

    /* renamed from: u */
    public void m1675u(int i6) {
        if (m1669o()) {
            this.f1710h = i6;
        }
    }
}
