package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.C0371c;
import androidx.constraintlayout.core.C0372d;
import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.analyzer.C0383c;
import androidx.constraintlayout.core.widgets.analyzer.C0390j;
import androidx.constraintlayout.core.widgets.analyzer.C0392l;
import androidx.constraintlayout.core.widgets.analyzer.DependencyNode;
import androidx.constraintlayout.core.widgets.analyzer.WidgetRun;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import p092n.C2986a;

/* loaded from: classes.dex */
public class ConstraintWidget {

    /* renamed from: U0 */
    public static float f1714U0 = 0.5f;

    /* renamed from: A0 */
    int f1716A0;

    /* renamed from: B0 */
    int f1718B0;

    /* renamed from: C0 */
    boolean f1720C0;

    /* renamed from: D0 */
    boolean f1722D0;

    /* renamed from: E0 */
    boolean f1724E0;

    /* renamed from: F */
    public boolean f1725F;

    /* renamed from: F0 */
    boolean f1726F0;

    /* renamed from: G */
    public boolean f1727G;

    /* renamed from: G0 */
    boolean f1728G0;

    /* renamed from: H0 */
    boolean f1730H0;

    /* renamed from: I0 */
    boolean f1732I0;

    /* renamed from: J0 */
    int f1734J0;

    /* renamed from: K0 */
    int f1736K0;

    /* renamed from: L0 */
    boolean f1738L0;

    /* renamed from: M */
    private boolean f1739M;

    /* renamed from: M0 */
    boolean f1740M0;

    /* renamed from: N0 */
    public float[] f1742N0;

    /* renamed from: O0 */
    protected ConstraintWidget[] f1744O0;

    /* renamed from: P0 */
    protected ConstraintWidget[] f1746P0;

    /* renamed from: Q0 */
    ConstraintWidget f1748Q0;

    /* renamed from: R0 */
    ConstraintWidget f1750R0;

    /* renamed from: S0 */
    public int f1752S0;

    /* renamed from: T0 */
    public int f1754T0;

    /* renamed from: X */
    public ConstraintAnchor f1758X;

    /* renamed from: Y */
    public ConstraintAnchor[] f1759Y;

    /* renamed from: Z */
    protected ArrayList<ConstraintAnchor> f1760Z;

    /* renamed from: a0 */
    private boolean[] f1762a0;

    /* renamed from: b0 */
    public DimensionBehaviour[] f1764b0;

    /* renamed from: c */
    public C0383c f1765c;

    /* renamed from: c0 */
    public ConstraintWidget f1766c0;

    /* renamed from: d */
    public C0383c f1767d;

    /* renamed from: d0 */
    int f1768d0;

    /* renamed from: e0 */
    int f1770e0;

    /* renamed from: f0 */
    public float f1772f0;

    /* renamed from: g0 */
    protected int f1774g0;

    /* renamed from: h0 */
    protected int f1776h0;

    /* renamed from: i0 */
    protected int f1778i0;

    /* renamed from: j0 */
    int f1780j0;

    /* renamed from: k0 */
    int f1782k0;

    /* renamed from: l0 */
    protected int f1784l0;

    /* renamed from: m0 */
    protected int f1786m0;

    /* renamed from: n0 */
    int f1788n0;

    /* renamed from: o */
    public String f1789o;

    /* renamed from: o0 */
    protected int f1790o0;

    /* renamed from: p0 */
    protected int f1792p0;

    /* renamed from: q0 */
    float f1794q0;

    /* renamed from: r0 */
    float f1796r0;

    /* renamed from: s0 */
    private Object f1798s0;

    /* renamed from: t0 */
    private int f1800t0;

    /* renamed from: u0 */
    private int f1802u0;

    /* renamed from: v0 */
    private boolean f1804v0;

    /* renamed from: w0 */
    private String f1806w0;

    /* renamed from: x0 */
    private String f1808x0;

    /* renamed from: y0 */
    int f1810y0;

    /* renamed from: z0 */
    int f1812z0;

    /* renamed from: a */
    public boolean f1761a = false;

    /* renamed from: b */
    public WidgetRun[] f1763b = new WidgetRun[2];

    /* renamed from: e */
    public C0390j f1769e = null;

    /* renamed from: f */
    public C0392l f1771f = null;

    /* renamed from: g */
    public boolean[] f1773g = {true, true};

    /* renamed from: h */
    boolean f1775h = false;

    /* renamed from: i */
    private boolean f1777i = true;

    /* renamed from: j */
    private boolean f1779j = false;

    /* renamed from: k */
    private boolean f1781k = true;

    /* renamed from: l */
    private int f1783l = -1;

    /* renamed from: m */
    private int f1785m = -1;

    /* renamed from: n */
    public C2986a f1787n = new C2986a(this);

    /* renamed from: p */
    private boolean f1791p = false;

    /* renamed from: q */
    private boolean f1793q = false;

    /* renamed from: r */
    private boolean f1795r = false;

    /* renamed from: s */
    private boolean f1797s = false;

    /* renamed from: t */
    public int f1799t = -1;

    /* renamed from: u */
    public int f1801u = -1;

    /* renamed from: v */
    private int f1803v = 0;

    /* renamed from: w */
    public int f1805w = 0;

    /* renamed from: x */
    public int f1807x = 0;

    /* renamed from: y */
    public int[] f1809y = new int[2];

    /* renamed from: z */
    public int f1811z = 0;

    /* renamed from: A */
    public int f1715A = 0;

    /* renamed from: B */
    public float f1717B = 1.0f;

    /* renamed from: C */
    public int f1719C = 0;

    /* renamed from: D */
    public int f1721D = 0;

    /* renamed from: E */
    public float f1723E = 1.0f;

    /* renamed from: H */
    int f1729H = -1;

    /* renamed from: I */
    float f1731I = 1.0f;

    /* renamed from: J */
    private int[] f1733J = {Integer.MAX_VALUE, Integer.MAX_VALUE};

    /* renamed from: K */
    private float f1735K = 0.0f;

    /* renamed from: L */
    private boolean f1737L = false;

    /* renamed from: N */
    private boolean f1741N = false;

    /* renamed from: O */
    private int f1743O = 0;

    /* renamed from: P */
    private int f1745P = 0;

    /* renamed from: Q */
    public ConstraintAnchor f1747Q = new ConstraintAnchor(this, ConstraintAnchor.Type.LEFT);

    /* renamed from: R */
    public ConstraintAnchor f1749R = new ConstraintAnchor(this, ConstraintAnchor.Type.TOP);

    /* renamed from: S */
    public ConstraintAnchor f1751S = new ConstraintAnchor(this, ConstraintAnchor.Type.RIGHT);

    /* renamed from: T */
    public ConstraintAnchor f1753T = new ConstraintAnchor(this, ConstraintAnchor.Type.BOTTOM);

    /* renamed from: U */
    public ConstraintAnchor f1755U = new ConstraintAnchor(this, ConstraintAnchor.Type.BASELINE);

    /* renamed from: V */
    ConstraintAnchor f1756V = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_X);

    /* renamed from: W */
    ConstraintAnchor f1757W = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_Y);

    public enum DimensionBehaviour {
        FIXED,
        WRAP_CONTENT,
        MATCH_CONSTRAINT,
        MATCH_PARENT
    }

    /* renamed from: androidx.constraintlayout.core.widgets.ConstraintWidget$a */
    static /* synthetic */ class C0378a {

        /* renamed from: a */
        static final /* synthetic */ int[] f1814a;

        /* renamed from: b */
        static final /* synthetic */ int[] f1815b;

        static {
            int[] iArr = new int[DimensionBehaviour.values().length];
            f1815b = iArr;
            try {
                iArr[DimensionBehaviour.FIXED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1815b[DimensionBehaviour.WRAP_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1815b[DimensionBehaviour.MATCH_PARENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f1815b[DimensionBehaviour.MATCH_CONSTRAINT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[ConstraintAnchor.Type.values().length];
            f1814a = iArr2;
            try {
                iArr2[ConstraintAnchor.Type.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f1814a[ConstraintAnchor.Type.TOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f1814a[ConstraintAnchor.Type.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f1814a[ConstraintAnchor.Type.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f1814a[ConstraintAnchor.Type.BASELINE.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f1814a[ConstraintAnchor.Type.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f1814a[ConstraintAnchor.Type.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f1814a[ConstraintAnchor.Type.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f1814a[ConstraintAnchor.Type.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    public ConstraintWidget() {
        ConstraintAnchor constraintAnchor = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER);
        this.f1758X = constraintAnchor;
        this.f1759Y = new ConstraintAnchor[]{this.f1747Q, this.f1751S, this.f1749R, this.f1753T, this.f1755U, constraintAnchor};
        this.f1760Z = new ArrayList<>();
        this.f1762a0 = new boolean[2];
        DimensionBehaviour dimensionBehaviour = DimensionBehaviour.FIXED;
        this.f1764b0 = new DimensionBehaviour[]{dimensionBehaviour, dimensionBehaviour};
        this.f1766c0 = null;
        this.f1768d0 = 0;
        this.f1770e0 = 0;
        this.f1772f0 = 0.0f;
        this.f1774g0 = -1;
        this.f1776h0 = 0;
        this.f1778i0 = 0;
        this.f1780j0 = 0;
        this.f1782k0 = 0;
        this.f1784l0 = 0;
        this.f1786m0 = 0;
        this.f1788n0 = 0;
        float f6 = f1714U0;
        this.f1794q0 = f6;
        this.f1796r0 = f6;
        this.f1800t0 = 0;
        this.f1802u0 = 0;
        this.f1804v0 = false;
        this.f1806w0 = null;
        this.f1808x0 = null;
        this.f1732I0 = false;
        this.f1734J0 = 0;
        this.f1736K0 = 0;
        this.f1742N0 = new float[]{-1.0f, -1.0f};
        this.f1744O0 = new ConstraintWidget[]{null, null};
        this.f1746P0 = new ConstraintWidget[]{null, null};
        this.f1748Q0 = null;
        this.f1750R0 = null;
        this.f1752S0 = -1;
        this.f1754T0 = -1;
        m1681d();
    }

    /* renamed from: A0 */
    private void m1676A0(StringBuilder sb, String str, float f6, float f7) {
        if (f6 == f7) {
            return;
        }
        sb.append(str);
        sb.append(" :   ");
        sb.append(f6);
        sb.append(",\n");
    }

    /* renamed from: B0 */
    private void m1677B0(StringBuilder sb, String str, int i6, int i7) {
        if (i6 == i7) {
            return;
        }
        sb.append(str);
        sb.append(" :   ");
        sb.append(i6);
        sb.append(",\n");
    }

    /* renamed from: C0 */
    private void m1678C0(StringBuilder sb, String str, float f6, int i6) {
        if (f6 == 0.0f) {
            return;
        }
        sb.append(str);
        sb.append(" :  [");
        sb.append(f6);
        sb.append(",");
        sb.append(i6);
        sb.append("");
        sb.append("],\n");
    }

    /* renamed from: R */
    private void m1679R(StringBuilder sb, String str, int i6, int i7, int i8, int i9, int i10, int i11, float f6, float f7) {
        sb.append(str);
        sb.append(" :  {\n");
        m1677B0(sb, "      size", i6, 0);
        m1677B0(sb, "      min", i7, 0);
        m1677B0(sb, "      max", i8, Integer.MAX_VALUE);
        m1677B0(sb, "      matchMin", i10, 0);
        m1677B0(sb, "      matchDef", i11, 0);
        m1676A0(sb, "      matchPercent", f6, 1.0f);
        sb.append("    },\n");
    }

    /* renamed from: S */
    private void m1680S(StringBuilder sb, String str, ConstraintAnchor constraintAnchor) {
        if (constraintAnchor.f1708f == null) {
            return;
        }
        sb.append("    ");
        sb.append(str);
        sb.append(" : [ '");
        sb.append(constraintAnchor.f1708f);
        sb.append("'");
        if (constraintAnchor.f1710h != Integer.MIN_VALUE || constraintAnchor.f1709g != 0) {
            sb.append(",");
            sb.append(constraintAnchor.f1709g);
            if (constraintAnchor.f1710h != Integer.MIN_VALUE) {
                sb.append(",");
                sb.append(constraintAnchor.f1710h);
                sb.append(",");
            }
        }
        sb.append(" ] ,\n");
    }

    /* renamed from: d */
    private void m1681d() {
        this.f1760Z.add(this.f1747Q);
        this.f1760Z.add(this.f1749R);
        this.f1760Z.add(this.f1751S);
        this.f1760Z.add(this.f1753T);
        this.f1760Z.add(this.f1756V);
        this.f1760Z.add(this.f1757W);
        this.f1760Z.add(this.f1758X);
        this.f1760Z.add(this.f1755U);
    }

    /* renamed from: h0 */
    private boolean m1682h0(int i6) {
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        int i7 = i6 * 2;
        ConstraintAnchor[] constraintAnchorArr = this.f1759Y;
        ConstraintAnchor constraintAnchor3 = constraintAnchorArr[i7];
        ConstraintAnchor constraintAnchor4 = constraintAnchor3.f1708f;
        return (constraintAnchor4 == null || constraintAnchor4.f1708f == constraintAnchor3 || (constraintAnchor2 = (constraintAnchor = constraintAnchorArr[i7 + 1]).f1708f) == null || constraintAnchor2.f1708f != constraintAnchor) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:152:0x0455, code lost:
    
        if ((r4 instanceof androidx.constraintlayout.core.widgets.C0379a) != false) goto L271;
     */
    /* JADX WARN: Removed duplicated region for block: B:132:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0445  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0498  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x04e1  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x04f3 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0476  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0422  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x031a  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0546 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:323:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:325:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01d3 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x050f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:79:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m1683i(androidx.constraintlayout.core.C0372d r37, boolean r38, boolean r39, boolean r40, boolean r41, androidx.constraintlayout.core.SolverVariable r42, androidx.constraintlayout.core.SolverVariable r43, androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour r44, boolean r45, androidx.constraintlayout.core.widgets.ConstraintAnchor r46, androidx.constraintlayout.core.widgets.ConstraintAnchor r47, int r48, int r49, int r50, int r51, float r52, boolean r53, boolean r54, boolean r55, boolean r56, boolean r57, int r58, int r59, int r60, int r61, float r62, boolean r63) {
        /*
            Method dump skipped, instructions count: 1407
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.ConstraintWidget.m1683i(androidx.constraintlayout.core.d, boolean, boolean, boolean, boolean, androidx.constraintlayout.core.SolverVariable, androidx.constraintlayout.core.SolverVariable, androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour, boolean, androidx.constraintlayout.core.widgets.ConstraintAnchor, androidx.constraintlayout.core.widgets.ConstraintAnchor, int, int, int, int, float, boolean, boolean, boolean, boolean, boolean, int, int, int, int, float, boolean):void");
    }

    /* renamed from: A */
    public float m1684A() {
        return this.f1794q0;
    }

    /* renamed from: B */
    public int m1685B() {
        return this.f1734J0;
    }

    /* renamed from: C */
    public DimensionBehaviour m1686C() {
        return this.f1764b0[0];
    }

    /* renamed from: D */
    public int m1687D() {
        ConstraintAnchor constraintAnchor = this.f1747Q;
        int i6 = constraintAnchor != null ? 0 + constraintAnchor.f1709g : 0;
        ConstraintAnchor constraintAnchor2 = this.f1751S;
        return constraintAnchor2 != null ? i6 + constraintAnchor2.f1709g : i6;
    }

    /* renamed from: D0 */
    public void m1688D0(boolean z5) {
        this.f1804v0 = z5;
    }

    /* renamed from: E */
    public int m1689E() {
        return this.f1743O;
    }

    /* renamed from: E0 */
    public void m1690E0(int i6) {
        this.f1788n0 = i6;
        this.f1737L = i6 > 0;
    }

    /* renamed from: F */
    public int m1691F() {
        return this.f1745P;
    }

    /* renamed from: F0 */
    public void m1692F0(Object obj) {
        this.f1798s0 = obj;
    }

    /* renamed from: G */
    public int m1693G(int i6) {
        if (i6 == 0) {
            return m1727Y();
        }
        if (i6 == 1) {
            return m1796z();
        }
        return 0;
    }

    /* renamed from: G0 */
    public void m1694G0(String str) {
        this.f1806w0 = str;
    }

    /* renamed from: H */
    public int m1695H() {
        return this.f1733J[1];
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x0087 -> B:31:0x0088). Please report as a decompilation issue!!! */
    /* renamed from: H0 */
    public void m1696H0(String str) {
        float f6;
        int i6 = 0;
        if (str == null || str.length() == 0) {
            this.f1772f0 = 0.0f;
            return;
        }
        int length = str.length();
        int indexOf = str.indexOf(44);
        int i7 = -1;
        if (indexOf > 0 && indexOf < length - 1) {
            String substring = str.substring(0, indexOf);
            i7 = substring.equalsIgnoreCase("W") ? 0 : substring.equalsIgnoreCase("H") ? 1 : -1;
            r3 = indexOf + 1;
        }
        int indexOf2 = str.indexOf(58);
        if (indexOf2 < 0 || indexOf2 >= length - 1) {
            String substring2 = str.substring(r3);
            if (substring2.length() > 0) {
                f6 = Float.parseFloat(substring2);
            }
            f6 = 0.0f;
        } else {
            String substring3 = str.substring(r3, indexOf2);
            String substring4 = str.substring(indexOf2 + 1);
            if (substring3.length() > 0 && substring4.length() > 0) {
                float parseFloat = Float.parseFloat(substring3);
                float parseFloat2 = Float.parseFloat(substring4);
                if (parseFloat > 0.0f && parseFloat2 > 0.0f) {
                    f6 = i7 == 1 ? Math.abs(parseFloat2 / parseFloat) : Math.abs(parseFloat / parseFloat2);
                }
            }
            f6 = 0.0f;
        }
        i6 = (f6 > i6 ? 1 : (f6 == i6 ? 0 : -1));
        if (i6 > 0) {
            this.f1772f0 = f6;
            this.f1774g0 = i7;
        }
    }

    /* renamed from: I */
    public int m1697I() {
        return this.f1733J[0];
    }

    /* renamed from: I0 */
    public void m1698I0(int i6) {
        if (this.f1737L) {
            int i7 = i6 - this.f1788n0;
            int i8 = this.f1770e0 + i7;
            this.f1778i0 = i7;
            this.f1749R.m1674t(i7);
            this.f1753T.m1674t(i8);
            this.f1755U.m1674t(i6);
            this.f1793q = true;
        }
    }

    /* renamed from: J */
    public int m1699J() {
        return this.f1792p0;
    }

    /* renamed from: J0 */
    public void m1700J0(int i6, int i7) {
        if (this.f1791p) {
            return;
        }
        this.f1747Q.m1674t(i6);
        this.f1751S.m1674t(i7);
        this.f1776h0 = i6;
        this.f1768d0 = i7 - i6;
        this.f1791p = true;
    }

    /* renamed from: K */
    public int m1701K() {
        return this.f1790o0;
    }

    /* renamed from: K0 */
    public void m1702K0(int i6) {
        this.f1747Q.m1674t(i6);
        this.f1776h0 = i6;
    }

    /* renamed from: L */
    public ConstraintWidget m1703L(int i6) {
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        if (i6 != 0) {
            if (i6 == 1 && (constraintAnchor2 = (constraintAnchor = this.f1753T).f1708f) != null && constraintAnchor2.f1708f == constraintAnchor) {
                return constraintAnchor2.f1706d;
            }
            return null;
        }
        ConstraintAnchor constraintAnchor3 = this.f1751S;
        ConstraintAnchor constraintAnchor4 = constraintAnchor3.f1708f;
        if (constraintAnchor4 == null || constraintAnchor4.f1708f != constraintAnchor3) {
            return null;
        }
        return constraintAnchor4.f1706d;
    }

    /* renamed from: L0 */
    public void m1704L0(int i6) {
        this.f1749R.m1674t(i6);
        this.f1778i0 = i6;
    }

    /* renamed from: M */
    public ConstraintWidget m1705M() {
        return this.f1766c0;
    }

    /* renamed from: M0 */
    public void m1706M0(int i6, int i7) {
        if (this.f1793q) {
            return;
        }
        this.f1749R.m1674t(i6);
        this.f1753T.m1674t(i7);
        this.f1778i0 = i6;
        this.f1770e0 = i7 - i6;
        if (this.f1737L) {
            this.f1755U.m1674t(i6 + this.f1788n0);
        }
        this.f1793q = true;
    }

    /* renamed from: N */
    public ConstraintWidget m1707N(int i6) {
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        if (i6 != 0) {
            if (i6 == 1 && (constraintAnchor2 = (constraintAnchor = this.f1749R).f1708f) != null && constraintAnchor2.f1708f == constraintAnchor) {
                return constraintAnchor2.f1706d;
            }
            return null;
        }
        ConstraintAnchor constraintAnchor3 = this.f1747Q;
        ConstraintAnchor constraintAnchor4 = constraintAnchor3.f1708f;
        if (constraintAnchor4 == null || constraintAnchor4.f1708f != constraintAnchor3) {
            return null;
        }
        return constraintAnchor4.f1706d;
    }

    /* renamed from: N0 */
    public void m1708N0(int i6, int i7, int i8, int i9) {
        int i10;
        int i11;
        int i12 = i8 - i6;
        int i13 = i9 - i7;
        this.f1776h0 = i6;
        this.f1778i0 = i7;
        if (this.f1802u0 == 8) {
            this.f1768d0 = 0;
            this.f1770e0 = 0;
            return;
        }
        DimensionBehaviour[] dimensionBehaviourArr = this.f1764b0;
        DimensionBehaviour dimensionBehaviour = dimensionBehaviourArr[0];
        DimensionBehaviour dimensionBehaviour2 = DimensionBehaviour.FIXED;
        if (dimensionBehaviour == dimensionBehaviour2 && i12 < (i11 = this.f1768d0)) {
            i12 = i11;
        }
        if (dimensionBehaviourArr[1] == dimensionBehaviour2 && i13 < (i10 = this.f1770e0)) {
            i13 = i10;
        }
        this.f1768d0 = i12;
        this.f1770e0 = i13;
        int i14 = this.f1792p0;
        if (i13 < i14) {
            this.f1770e0 = i14;
        }
        int i15 = this.f1790o0;
        if (i12 < i15) {
            this.f1768d0 = i15;
        }
        int i16 = this.f1715A;
        if (i16 > 0 && dimensionBehaviour == DimensionBehaviour.MATCH_CONSTRAINT) {
            this.f1768d0 = Math.min(this.f1768d0, i16);
        }
        int i17 = this.f1721D;
        if (i17 > 0 && this.f1764b0[1] == DimensionBehaviour.MATCH_CONSTRAINT) {
            this.f1770e0 = Math.min(this.f1770e0, i17);
        }
        int i18 = this.f1768d0;
        if (i12 != i18) {
            this.f1783l = i18;
        }
        int i19 = this.f1770e0;
        if (i13 != i19) {
            this.f1785m = i19;
        }
    }

    /* renamed from: O */
    public int m1709O() {
        return m1729Z() + this.f1768d0;
    }

    /* renamed from: O0 */
    public void m1710O0(boolean z5) {
        this.f1737L = z5;
    }

    /* renamed from: P */
    public WidgetRun m1711P(int i6) {
        if (i6 == 0) {
            return this.f1769e;
        }
        if (i6 == 1) {
            return this.f1771f;
        }
        return null;
    }

    /* renamed from: P0 */
    public void m1712P0(int i6) {
        this.f1770e0 = i6;
        int i7 = this.f1792p0;
        if (i6 < i7) {
            this.f1770e0 = i7;
        }
    }

    /* renamed from: Q */
    public void mo1713Q(StringBuilder sb) {
        sb.append("  " + this.f1789o + ":{\n");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("    actualWidth:");
        sb2.append(this.f1768d0);
        sb.append(sb2.toString());
        sb.append("\n");
        sb.append("    actualHeight:" + this.f1770e0);
        sb.append("\n");
        sb.append("    actualLeft:" + this.f1776h0);
        sb.append("\n");
        sb.append("    actualTop:" + this.f1778i0);
        sb.append("\n");
        m1680S(sb, "left", this.f1747Q);
        m1680S(sb, "top", this.f1749R);
        m1680S(sb, "right", this.f1751S);
        m1680S(sb, "bottom", this.f1753T);
        m1680S(sb, "baseline", this.f1755U);
        m1680S(sb, "centerX", this.f1756V);
        m1680S(sb, "centerY", this.f1757W);
        m1679R(sb, "    width", this.f1768d0, this.f1790o0, this.f1733J[0], this.f1783l, this.f1811z, this.f1805w, this.f1717B, this.f1742N0[0]);
        m1679R(sb, "    height", this.f1770e0, this.f1792p0, this.f1733J[1], this.f1785m, this.f1719C, this.f1807x, this.f1723E, this.f1742N0[1]);
        m1678C0(sb, "    dimensionRatio", this.f1772f0, this.f1774g0);
        m1676A0(sb, "    horizontalBias", this.f1794q0, f1714U0);
        m1676A0(sb, "    verticalBias", this.f1796r0, f1714U0);
        m1677B0(sb, "    horizontalChainStyle", this.f1734J0, 0);
        m1677B0(sb, "    verticalChainStyle", this.f1736K0, 0);
        sb.append("  }");
    }

    /* renamed from: Q0 */
    public void m1714Q0(float f6) {
        this.f1794q0 = f6;
    }

    /* renamed from: R0 */
    public void m1715R0(int i6) {
        this.f1734J0 = i6;
    }

    /* renamed from: S0 */
    public void m1716S0(int i6, int i7) {
        this.f1776h0 = i6;
        int i8 = i7 - i6;
        this.f1768d0 = i8;
        int i9 = this.f1790o0;
        if (i8 < i9) {
            this.f1768d0 = i9;
        }
    }

    /* renamed from: T */
    public float m1717T() {
        return this.f1796r0;
    }

    /* renamed from: T0 */
    public void m1718T0(DimensionBehaviour dimensionBehaviour) {
        this.f1764b0[0] = dimensionBehaviour;
    }

    /* renamed from: U */
    public int m1719U() {
        return this.f1736K0;
    }

    /* renamed from: U0 */
    public void m1720U0(int i6, int i7, int i8, float f6) {
        this.f1805w = i6;
        this.f1811z = i7;
        if (i8 == Integer.MAX_VALUE) {
            i8 = 0;
        }
        this.f1715A = i8;
        this.f1717B = f6;
        if (f6 <= 0.0f || f6 >= 1.0f || i6 != 0) {
            return;
        }
        this.f1805w = 2;
    }

    /* renamed from: V */
    public DimensionBehaviour m1721V() {
        return this.f1764b0[1];
    }

    /* renamed from: V0 */
    public void m1722V0(float f6) {
        this.f1742N0[0] = f6;
    }

    /* renamed from: W */
    public int m1723W() {
        int i6 = this.f1747Q != null ? 0 + this.f1749R.f1709g : 0;
        return this.f1751S != null ? i6 + this.f1753T.f1709g : i6;
    }

    /* renamed from: W0 */
    protected void m1724W0(int i6, boolean z5) {
        this.f1762a0[i6] = z5;
    }

    /* renamed from: X */
    public int m1725X() {
        return this.f1802u0;
    }

    /* renamed from: X0 */
    public void m1726X0(boolean z5) {
        this.f1739M = z5;
    }

    /* renamed from: Y */
    public int m1727Y() {
        if (this.f1802u0 == 8) {
            return 0;
        }
        return this.f1768d0;
    }

    /* renamed from: Y0 */
    public void m1728Y0(boolean z5) {
        this.f1741N = z5;
    }

    /* renamed from: Z */
    public int m1729Z() {
        ConstraintWidget constraintWidget = this.f1766c0;
        return (constraintWidget == null || !(constraintWidget instanceof C0396d)) ? this.f1776h0 : ((C0396d) constraintWidget).f1932c1 + this.f1776h0;
    }

    /* renamed from: Z0 */
    public void m1730Z0(int i6, int i7) {
        this.f1743O = i6;
        this.f1745P = i7;
        m1736c1(false);
    }

    /* renamed from: a0 */
    public int m1731a0() {
        ConstraintWidget constraintWidget = this.f1766c0;
        return (constraintWidget == null || !(constraintWidget instanceof C0396d)) ? this.f1778i0 : ((C0396d) constraintWidget).f1933d1 + this.f1778i0;
    }

    /* renamed from: a1 */
    public void m1732a1(int i6) {
        this.f1733J[1] = i6;
    }

    /* renamed from: b0 */
    public boolean m1733b0() {
        return this.f1737L;
    }

    /* renamed from: b1 */
    public void m1734b1(int i6) {
        this.f1733J[0] = i6;
    }

    /* renamed from: c0 */
    public boolean m1735c0(int i6) {
        if (i6 == 0) {
            return (this.f1747Q.f1708f != null ? 1 : 0) + (this.f1751S.f1708f != null ? 1 : 0) < 2;
        }
        return ((this.f1749R.f1708f != null ? 1 : 0) + (this.f1753T.f1708f != null ? 1 : 0)) + (this.f1755U.f1708f != null ? 1 : 0) < 2;
    }

    /* renamed from: c1 */
    public void m1736c1(boolean z5) {
        this.f1777i = z5;
    }

    /* renamed from: d0 */
    public boolean m1737d0() {
        int size = this.f1760Z.size();
        for (int i6 = 0; i6 < size; i6++) {
            if (this.f1760Z.get(i6).m1667m()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: d1 */
    public void m1738d1(int i6) {
        if (i6 < 0) {
            i6 = 0;
        }
        this.f1792p0 = i6;
    }

    /* renamed from: e */
    public void m1739e(C0396d c0396d, C0372d c0372d, HashSet<ConstraintWidget> hashSet, int i6, boolean z5) {
        if (z5) {
            if (!hashSet.contains(this)) {
                return;
            }
            C0399g.m1987a(c0396d, c0372d, this);
            hashSet.remove(this);
            mo1745g(c0372d, c0396d.m1911X1(64));
        }
        if (i6 == 0) {
            HashSet<ConstraintAnchor> m1658d = this.f1747Q.m1658d();
            if (m1658d != null) {
                Iterator<ConstraintAnchor> it = m1658d.iterator();
                while (it.hasNext()) {
                    it.next().f1706d.m1739e(c0396d, c0372d, hashSet, i6, true);
                }
            }
            HashSet<ConstraintAnchor> m1658d2 = this.f1751S.m1658d();
            if (m1658d2 != null) {
                Iterator<ConstraintAnchor> it2 = m1658d2.iterator();
                while (it2.hasNext()) {
                    it2.next().f1706d.m1739e(c0396d, c0372d, hashSet, i6, true);
                }
                return;
            }
            return;
        }
        HashSet<ConstraintAnchor> m1658d3 = this.f1749R.m1658d();
        if (m1658d3 != null) {
            Iterator<ConstraintAnchor> it3 = m1658d3.iterator();
            while (it3.hasNext()) {
                it3.next().f1706d.m1739e(c0396d, c0372d, hashSet, i6, true);
            }
        }
        HashSet<ConstraintAnchor> m1658d4 = this.f1753T.m1658d();
        if (m1658d4 != null) {
            Iterator<ConstraintAnchor> it4 = m1658d4.iterator();
            while (it4.hasNext()) {
                it4.next().f1706d.m1739e(c0396d, c0372d, hashSet, i6, true);
            }
        }
        HashSet<ConstraintAnchor> m1658d5 = this.f1755U.m1658d();
        if (m1658d5 != null) {
            Iterator<ConstraintAnchor> it5 = m1658d5.iterator();
            while (it5.hasNext()) {
                it5.next().f1706d.m1739e(c0396d, c0372d, hashSet, i6, true);
            }
        }
    }

    /* renamed from: e0 */
    public boolean m1740e0() {
        return (this.f1783l == -1 && this.f1785m == -1) ? false : true;
    }

    /* renamed from: e1 */
    public void m1741e1(int i6) {
        if (i6 < 0) {
            i6 = 0;
        }
        this.f1790o0 = i6;
    }

    /* renamed from: f */
    boolean m1742f() {
        return (this instanceof C0401i) || (this instanceof C0398f);
    }

    /* renamed from: f0 */
    public boolean m1743f0(int i6, int i7) {
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        if (i6 == 0) {
            ConstraintAnchor constraintAnchor3 = this.f1747Q.f1708f;
            return constraintAnchor3 != null && constraintAnchor3.m1668n() && (constraintAnchor2 = this.f1751S.f1708f) != null && constraintAnchor2.m1668n() && (this.f1751S.f1708f.m1659e() - this.f1751S.m1660f()) - (this.f1747Q.f1708f.m1659e() + this.f1747Q.m1660f()) >= i7;
        }
        ConstraintAnchor constraintAnchor4 = this.f1749R.f1708f;
        return constraintAnchor4 != null && constraintAnchor4.m1668n() && (constraintAnchor = this.f1753T.f1708f) != null && constraintAnchor.m1668n() && (this.f1753T.f1708f.m1659e() - this.f1753T.m1660f()) - (this.f1749R.f1708f.m1659e() + this.f1749R.m1660f()) >= i7;
        return false;
    }

    /* renamed from: f1 */
    public void m1744f1(int i6, int i7) {
        this.f1776h0 = i6;
        this.f1778i0 = i7;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0426  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x049e  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x04a3  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x053b  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0584  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x05b4  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x05aa  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x053e  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x04a0  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x048a  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0363  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x03ae  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x03b1  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x020e  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo1745g(androidx.constraintlayout.core.C0372d r54, boolean r55) {
        /*
            Method dump skipped, instructions count: 1498
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.ConstraintWidget.mo1745g(androidx.constraintlayout.core.d, boolean):void");
    }

    /* renamed from: g0 */
    public void m1746g0(ConstraintAnchor.Type type, ConstraintWidget constraintWidget, ConstraintAnchor.Type type2, int i6, int i7) {
        mo1773q(type).m1656b(constraintWidget.mo1773q(type2), i6, i7, true);
    }

    /* renamed from: g1 */
    public void m1747g1(ConstraintWidget constraintWidget) {
        this.f1766c0 = constraintWidget;
    }

    /* renamed from: h */
    public boolean mo1748h() {
        return this.f1802u0 != 8;
    }

    /* renamed from: h1 */
    public void m1749h1(float f6) {
        this.f1796r0 = f6;
    }

    /* renamed from: i0 */
    public boolean m1750i0() {
        return this.f1795r;
    }

    /* renamed from: i1 */
    public void m1751i1(int i6) {
        this.f1736K0 = i6;
    }

    /* renamed from: j */
    public void m1752j(ConstraintAnchor.Type type, ConstraintWidget constraintWidget, ConstraintAnchor.Type type2) {
        m1755k(type, constraintWidget, type2, 0);
    }

    /* renamed from: j0 */
    public boolean m1753j0(int i6) {
        return this.f1762a0[i6];
    }

    /* renamed from: j1 */
    public void m1754j1(int i6, int i7) {
        this.f1778i0 = i6;
        int i8 = i7 - i6;
        this.f1770e0 = i8;
        int i9 = this.f1792p0;
        if (i8 < i9) {
            this.f1770e0 = i9;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:105:0x01b9, code lost:
    
        if (r11.m1669o() != false) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0159, code lost:
    
        if (r11 != null) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x018a, code lost:
    
        if (r11.m1669o() != false) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x018c, code lost:
    
        r9.m1671q();
     */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m1755k(androidx.constraintlayout.core.widgets.ConstraintAnchor.Type r9, androidx.constraintlayout.core.widgets.ConstraintWidget r10, androidx.constraintlayout.core.widgets.ConstraintAnchor.Type r11, int r12) {
        /*
            Method dump skipped, instructions count: 450
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.ConstraintWidget.m1755k(androidx.constraintlayout.core.widgets.ConstraintAnchor$Type, androidx.constraintlayout.core.widgets.ConstraintWidget, androidx.constraintlayout.core.widgets.ConstraintAnchor$Type, int):void");
    }

    /* renamed from: k0 */
    public boolean m1756k0() {
        ConstraintAnchor constraintAnchor = this.f1747Q;
        ConstraintAnchor constraintAnchor2 = constraintAnchor.f1708f;
        if (constraintAnchor2 != null && constraintAnchor2.f1708f == constraintAnchor) {
            return true;
        }
        ConstraintAnchor constraintAnchor3 = this.f1751S;
        ConstraintAnchor constraintAnchor4 = constraintAnchor3.f1708f;
        return constraintAnchor4 != null && constraintAnchor4.f1708f == constraintAnchor3;
    }

    /* renamed from: k1 */
    public void m1757k1(DimensionBehaviour dimensionBehaviour) {
        this.f1764b0[1] = dimensionBehaviour;
    }

    /* renamed from: l */
    public void m1758l(ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, int i6) {
        if (constraintAnchor.m1662h() == this) {
            m1755k(constraintAnchor.m1665k(), constraintAnchor2.m1662h(), constraintAnchor2.m1665k(), i6);
        }
    }

    /* renamed from: l0 */
    public boolean m1759l0() {
        return this.f1739M;
    }

    /* renamed from: l1 */
    public void m1760l1(int i6, int i7, int i8, float f6) {
        this.f1807x = i6;
        this.f1719C = i7;
        if (i8 == Integer.MAX_VALUE) {
            i8 = 0;
        }
        this.f1721D = i8;
        this.f1723E = f6;
        if (f6 <= 0.0f || f6 >= 1.0f || i6 != 0) {
            return;
        }
        this.f1807x = 2;
    }

    /* renamed from: m */
    public void m1761m(ConstraintWidget constraintWidget, float f6, int i6) {
        ConstraintAnchor.Type type = ConstraintAnchor.Type.CENTER;
        m1746g0(type, constraintWidget, type, i6, 0);
        this.f1735K = f6;
    }

    /* renamed from: m0 */
    public boolean m1762m0() {
        ConstraintAnchor constraintAnchor = this.f1749R;
        ConstraintAnchor constraintAnchor2 = constraintAnchor.f1708f;
        if (constraintAnchor2 != null && constraintAnchor2.f1708f == constraintAnchor) {
            return true;
        }
        ConstraintAnchor constraintAnchor3 = this.f1753T;
        ConstraintAnchor constraintAnchor4 = constraintAnchor3.f1708f;
        return constraintAnchor4 != null && constraintAnchor4.f1708f == constraintAnchor3;
    }

    /* renamed from: m1 */
    public void m1763m1(float f6) {
        this.f1742N0[1] = f6;
    }

    /* renamed from: n */
    public void mo1764n(ConstraintWidget constraintWidget, HashMap<ConstraintWidget, ConstraintWidget> hashMap) {
        this.f1799t = constraintWidget.f1799t;
        this.f1801u = constraintWidget.f1801u;
        this.f1805w = constraintWidget.f1805w;
        this.f1807x = constraintWidget.f1807x;
        int[] iArr = this.f1809y;
        int[] iArr2 = constraintWidget.f1809y;
        iArr[0] = iArr2[0];
        iArr[1] = iArr2[1];
        this.f1811z = constraintWidget.f1811z;
        this.f1715A = constraintWidget.f1715A;
        this.f1719C = constraintWidget.f1719C;
        this.f1721D = constraintWidget.f1721D;
        this.f1723E = constraintWidget.f1723E;
        this.f1725F = constraintWidget.f1725F;
        this.f1727G = constraintWidget.f1727G;
        this.f1729H = constraintWidget.f1729H;
        this.f1731I = constraintWidget.f1731I;
        int[] iArr3 = constraintWidget.f1733J;
        this.f1733J = Arrays.copyOf(iArr3, iArr3.length);
        this.f1735K = constraintWidget.f1735K;
        this.f1737L = constraintWidget.f1737L;
        this.f1739M = constraintWidget.f1739M;
        this.f1747Q.m1671q();
        this.f1749R.m1671q();
        this.f1751S.m1671q();
        this.f1753T.m1671q();
        this.f1755U.m1671q();
        this.f1756V.m1671q();
        this.f1757W.m1671q();
        this.f1758X.m1671q();
        this.f1764b0 = (DimensionBehaviour[]) Arrays.copyOf(this.f1764b0, 2);
        this.f1766c0 = this.f1766c0 == null ? null : hashMap.get(constraintWidget.f1766c0);
        this.f1768d0 = constraintWidget.f1768d0;
        this.f1770e0 = constraintWidget.f1770e0;
        this.f1772f0 = constraintWidget.f1772f0;
        this.f1774g0 = constraintWidget.f1774g0;
        this.f1776h0 = constraintWidget.f1776h0;
        this.f1778i0 = constraintWidget.f1778i0;
        this.f1780j0 = constraintWidget.f1780j0;
        this.f1782k0 = constraintWidget.f1782k0;
        this.f1784l0 = constraintWidget.f1784l0;
        this.f1786m0 = constraintWidget.f1786m0;
        this.f1788n0 = constraintWidget.f1788n0;
        this.f1790o0 = constraintWidget.f1790o0;
        this.f1792p0 = constraintWidget.f1792p0;
        this.f1794q0 = constraintWidget.f1794q0;
        this.f1796r0 = constraintWidget.f1796r0;
        this.f1798s0 = constraintWidget.f1798s0;
        this.f1800t0 = constraintWidget.f1800t0;
        this.f1802u0 = constraintWidget.f1802u0;
        this.f1804v0 = constraintWidget.f1804v0;
        this.f1806w0 = constraintWidget.f1806w0;
        this.f1808x0 = constraintWidget.f1808x0;
        this.f1810y0 = constraintWidget.f1810y0;
        this.f1812z0 = constraintWidget.f1812z0;
        this.f1716A0 = constraintWidget.f1716A0;
        this.f1718B0 = constraintWidget.f1718B0;
        this.f1720C0 = constraintWidget.f1720C0;
        this.f1722D0 = constraintWidget.f1722D0;
        this.f1724E0 = constraintWidget.f1724E0;
        this.f1726F0 = constraintWidget.f1726F0;
        this.f1728G0 = constraintWidget.f1728G0;
        this.f1730H0 = constraintWidget.f1730H0;
        this.f1734J0 = constraintWidget.f1734J0;
        this.f1736K0 = constraintWidget.f1736K0;
        this.f1738L0 = constraintWidget.f1738L0;
        this.f1740M0 = constraintWidget.f1740M0;
        float[] fArr = this.f1742N0;
        float[] fArr2 = constraintWidget.f1742N0;
        fArr[0] = fArr2[0];
        fArr[1] = fArr2[1];
        ConstraintWidget[] constraintWidgetArr = this.f1744O0;
        ConstraintWidget[] constraintWidgetArr2 = constraintWidget.f1744O0;
        constraintWidgetArr[0] = constraintWidgetArr2[0];
        constraintWidgetArr[1] = constraintWidgetArr2[1];
        ConstraintWidget[] constraintWidgetArr3 = this.f1746P0;
        ConstraintWidget[] constraintWidgetArr4 = constraintWidget.f1746P0;
        constraintWidgetArr3[0] = constraintWidgetArr4[0];
        constraintWidgetArr3[1] = constraintWidgetArr4[1];
        ConstraintWidget constraintWidget2 = constraintWidget.f1748Q0;
        this.f1748Q0 = constraintWidget2 == null ? null : hashMap.get(constraintWidget2);
        ConstraintWidget constraintWidget3 = constraintWidget.f1750R0;
        this.f1750R0 = constraintWidget3 != null ? hashMap.get(constraintWidget3) : null;
    }

    /* renamed from: n0 */
    public boolean m1765n0() {
        return this.f1741N;
    }

    /* renamed from: n1 */
    public void m1766n1(int i6) {
        this.f1802u0 = i6;
    }

    /* renamed from: o */
    public void m1767o(C0372d c0372d) {
        c0372d.m1630q(this.f1747Q);
        c0372d.m1630q(this.f1749R);
        c0372d.m1630q(this.f1751S);
        c0372d.m1630q(this.f1753T);
        if (this.f1788n0 > 0) {
            c0372d.m1630q(this.f1755U);
        }
    }

    /* renamed from: o0 */
    public boolean m1768o0() {
        return this.f1777i && this.f1802u0 != 8;
    }

    /* renamed from: o1 */
    public void m1769o1(int i6) {
        this.f1768d0 = i6;
        int i7 = this.f1790o0;
        if (i6 < i7) {
            this.f1768d0 = i7;
        }
    }

    /* renamed from: p */
    public void m1770p() {
        if (this.f1769e == null) {
            this.f1769e = new C0390j(this);
        }
        if (this.f1771f == null) {
            this.f1771f = new C0392l(this);
        }
    }

    /* renamed from: p0 */
    public boolean mo1771p0() {
        return this.f1791p || (this.f1747Q.m1668n() && this.f1751S.m1668n());
    }

    /* renamed from: p1 */
    public void m1772p1(int i6) {
        if (i6 < 0 || i6 > 3) {
            return;
        }
        this.f1803v = i6;
    }

    /* renamed from: q */
    public ConstraintAnchor mo1773q(ConstraintAnchor.Type type) {
        switch (C0378a.f1814a[type.ordinal()]) {
            case 1:
                return this.f1747Q;
            case 2:
                return this.f1749R;
            case 3:
                return this.f1751S;
            case 4:
                return this.f1753T;
            case 5:
                return this.f1755U;
            case 6:
                return this.f1758X;
            case 7:
                return this.f1756V;
            case 8:
                return this.f1757W;
            case 9:
                return null;
            default:
                throw new AssertionError(type.name());
        }
    }

    /* renamed from: q0 */
    public boolean mo1774q0() {
        return this.f1793q || (this.f1749R.m1668n() && this.f1753T.m1668n());
    }

    /* renamed from: q1 */
    public void m1775q1(int i6) {
        this.f1776h0 = i6;
    }

    /* renamed from: r */
    public int m1776r() {
        return this.f1788n0;
    }

    /* renamed from: r0 */
    public boolean m1777r0() {
        return this.f1797s;
    }

    /* renamed from: r1 */
    public void m1778r1(int i6) {
        this.f1778i0 = i6;
    }

    /* renamed from: s */
    public float m1779s(int i6) {
        if (i6 == 0) {
            return this.f1794q0;
        }
        if (i6 == 1) {
            return this.f1796r0;
        }
        return -1.0f;
    }

    /* renamed from: s0 */
    public void m1780s0() {
        this.f1795r = true;
    }

    /* renamed from: s1 */
    public void m1781s1(boolean z5, boolean z6, boolean z7, boolean z8) {
        if (this.f1729H == -1) {
            if (z7 && !z8) {
                this.f1729H = 0;
            } else if (!z7 && z8) {
                this.f1729H = 1;
                if (this.f1774g0 == -1) {
                    this.f1731I = 1.0f / this.f1731I;
                }
            }
        }
        if (this.f1729H == 0 && (!this.f1749R.m1669o() || !this.f1753T.m1669o())) {
            this.f1729H = 1;
        } else if (this.f1729H == 1 && (!this.f1747Q.m1669o() || !this.f1751S.m1669o())) {
            this.f1729H = 0;
        }
        if (this.f1729H == -1 && (!this.f1749R.m1669o() || !this.f1753T.m1669o() || !this.f1747Q.m1669o() || !this.f1751S.m1669o())) {
            if (this.f1749R.m1669o() && this.f1753T.m1669o()) {
                this.f1729H = 0;
            } else if (this.f1747Q.m1669o() && this.f1751S.m1669o()) {
                this.f1731I = 1.0f / this.f1731I;
                this.f1729H = 1;
            }
        }
        if (this.f1729H == -1) {
            int i6 = this.f1811z;
            if (i6 > 0 && this.f1719C == 0) {
                this.f1729H = 0;
            } else {
                if (i6 != 0 || this.f1719C <= 0) {
                    return;
                }
                this.f1731I = 1.0f / this.f1731I;
                this.f1729H = 1;
            }
        }
    }

    /* renamed from: t */
    public int m1782t() {
        return m1731a0() + this.f1770e0;
    }

    /* renamed from: t0 */
    public void m1783t0() {
        this.f1797s = true;
    }

    /* renamed from: t1 */
    public void mo1784t1(boolean z5, boolean z6) {
        int i6;
        int i7;
        boolean m1821k = z5 & this.f1769e.m1821k();
        boolean m1821k2 = z6 & this.f1771f.m1821k();
        C0390j c0390j = this.f1769e;
        int i8 = c0390j.f1840h.f1826g;
        C0392l c0392l = this.f1771f;
        int i9 = c0392l.f1840h.f1826g;
        int i10 = c0390j.f1841i.f1826g;
        int i11 = c0392l.f1841i.f1826g;
        int i12 = i11 - i9;
        if (i10 - i8 < 0 || i12 < 0 || i8 == Integer.MIN_VALUE || i8 == Integer.MAX_VALUE || i9 == Integer.MIN_VALUE || i9 == Integer.MAX_VALUE || i10 == Integer.MIN_VALUE || i10 == Integer.MAX_VALUE || i11 == Integer.MIN_VALUE || i11 == Integer.MAX_VALUE) {
            i10 = 0;
            i8 = 0;
            i11 = 0;
            i9 = 0;
        }
        int i13 = i10 - i8;
        int i14 = i11 - i9;
        if (m1821k) {
            this.f1776h0 = i8;
        }
        if (m1821k2) {
            this.f1778i0 = i9;
        }
        if (this.f1802u0 == 8) {
            this.f1768d0 = 0;
            this.f1770e0 = 0;
            return;
        }
        if (m1821k) {
            if (this.f1764b0[0] == DimensionBehaviour.FIXED && i13 < (i7 = this.f1768d0)) {
                i13 = i7;
            }
            this.f1768d0 = i13;
            int i15 = this.f1790o0;
            if (i13 < i15) {
                this.f1768d0 = i15;
            }
        }
        if (m1821k2) {
            if (this.f1764b0[1] == DimensionBehaviour.FIXED && i14 < (i6 = this.f1770e0)) {
                i14 = i6;
            }
            this.f1770e0 = i14;
            int i16 = this.f1792p0;
            if (i14 < i16) {
                this.f1770e0 = i16;
            }
        }
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        String str2 = "";
        if (this.f1808x0 != null) {
            str = "type: " + this.f1808x0 + " ";
        } else {
            str = "";
        }
        sb.append(str);
        if (this.f1806w0 != null) {
            str2 = "id: " + this.f1806w0 + " ";
        }
        sb.append(str2);
        sb.append("(");
        sb.append(this.f1776h0);
        sb.append(", ");
        sb.append(this.f1778i0);
        sb.append(") - (");
        sb.append(this.f1768d0);
        sb.append(" x ");
        sb.append(this.f1770e0);
        sb.append(")");
        return sb.toString();
    }

    /* renamed from: u */
    public Object m1785u() {
        return this.f1798s0;
    }

    /* renamed from: u0 */
    public boolean m1786u0() {
        DimensionBehaviour[] dimensionBehaviourArr = this.f1764b0;
        DimensionBehaviour dimensionBehaviour = dimensionBehaviourArr[0];
        DimensionBehaviour dimensionBehaviour2 = DimensionBehaviour.MATCH_CONSTRAINT;
        return dimensionBehaviour == dimensionBehaviour2 && dimensionBehaviourArr[1] == dimensionBehaviour2;
    }

    /* renamed from: u1 */
    public void mo1787u1(C0372d c0372d, boolean z5) {
        C0392l c0392l;
        C0390j c0390j;
        int m1634x = c0372d.m1634x(this.f1747Q);
        int m1634x2 = c0372d.m1634x(this.f1749R);
        int m1634x3 = c0372d.m1634x(this.f1751S);
        int m1634x4 = c0372d.m1634x(this.f1753T);
        if (z5 && (c0390j = this.f1769e) != null) {
            DependencyNode dependencyNode = c0390j.f1840h;
            if (dependencyNode.f1829j) {
                DependencyNode dependencyNode2 = c0390j.f1841i;
                if (dependencyNode2.f1829j) {
                    m1634x = dependencyNode.f1826g;
                    m1634x3 = dependencyNode2.f1826g;
                }
            }
        }
        if (z5 && (c0392l = this.f1771f) != null) {
            DependencyNode dependencyNode3 = c0392l.f1840h;
            if (dependencyNode3.f1829j) {
                DependencyNode dependencyNode4 = c0392l.f1841i;
                if (dependencyNode4.f1829j) {
                    m1634x2 = dependencyNode3.f1826g;
                    m1634x4 = dependencyNode4.f1826g;
                }
            }
        }
        int i6 = m1634x4 - m1634x2;
        if (m1634x3 - m1634x < 0 || i6 < 0 || m1634x == Integer.MIN_VALUE || m1634x == Integer.MAX_VALUE || m1634x2 == Integer.MIN_VALUE || m1634x2 == Integer.MAX_VALUE || m1634x3 == Integer.MIN_VALUE || m1634x3 == Integer.MAX_VALUE || m1634x4 == Integer.MIN_VALUE || m1634x4 == Integer.MAX_VALUE) {
            m1634x = 0;
            m1634x4 = 0;
            m1634x2 = 0;
            m1634x3 = 0;
        }
        m1708N0(m1634x, m1634x2, m1634x3, m1634x4);
    }

    /* renamed from: v */
    public String m1788v() {
        return this.f1806w0;
    }

    /* renamed from: v0 */
    public void mo1789v0() {
        this.f1747Q.m1671q();
        this.f1749R.m1671q();
        this.f1751S.m1671q();
        this.f1753T.m1671q();
        this.f1755U.m1671q();
        this.f1756V.m1671q();
        this.f1757W.m1671q();
        this.f1758X.m1671q();
        this.f1766c0 = null;
        this.f1735K = 0.0f;
        this.f1768d0 = 0;
        this.f1770e0 = 0;
        this.f1772f0 = 0.0f;
        this.f1774g0 = -1;
        this.f1776h0 = 0;
        this.f1778i0 = 0;
        this.f1784l0 = 0;
        this.f1786m0 = 0;
        this.f1788n0 = 0;
        this.f1790o0 = 0;
        this.f1792p0 = 0;
        float f6 = f1714U0;
        this.f1794q0 = f6;
        this.f1796r0 = f6;
        DimensionBehaviour[] dimensionBehaviourArr = this.f1764b0;
        DimensionBehaviour dimensionBehaviour = DimensionBehaviour.FIXED;
        dimensionBehaviourArr[0] = dimensionBehaviour;
        dimensionBehaviourArr[1] = dimensionBehaviour;
        this.f1798s0 = null;
        this.f1800t0 = 0;
        this.f1802u0 = 0;
        this.f1808x0 = null;
        this.f1728G0 = false;
        this.f1730H0 = false;
        this.f1734J0 = 0;
        this.f1736K0 = 0;
        this.f1738L0 = false;
        this.f1740M0 = false;
        float[] fArr = this.f1742N0;
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        this.f1799t = -1;
        this.f1801u = -1;
        int[] iArr = this.f1733J;
        iArr[0] = Integer.MAX_VALUE;
        iArr[1] = Integer.MAX_VALUE;
        this.f1805w = 0;
        this.f1807x = 0;
        this.f1717B = 1.0f;
        this.f1723E = 1.0f;
        this.f1715A = Integer.MAX_VALUE;
        this.f1721D = Integer.MAX_VALUE;
        this.f1811z = 0;
        this.f1719C = 0;
        this.f1775h = false;
        this.f1729H = -1;
        this.f1731I = 1.0f;
        this.f1732I0 = false;
        boolean[] zArr = this.f1773g;
        zArr[0] = true;
        zArr[1] = true;
        this.f1741N = false;
        boolean[] zArr2 = this.f1762a0;
        zArr2[0] = false;
        zArr2[1] = false;
        this.f1777i = true;
        int[] iArr2 = this.f1809y;
        iArr2[0] = 0;
        iArr2[1] = 0;
        this.f1783l = -1;
        this.f1785m = -1;
    }

    /* renamed from: w */
    public DimensionBehaviour m1790w(int i6) {
        if (i6 == 0) {
            return m1686C();
        }
        if (i6 == 1) {
            return m1721V();
        }
        return null;
    }

    /* renamed from: w0 */
    public void m1791w0() {
        m1793x0();
        m1749h1(f1714U0);
        m1714Q0(f1714U0);
    }

    /* renamed from: x */
    public float m1792x() {
        return this.f1772f0;
    }

    /* renamed from: x0 */
    public void m1793x0() {
        ConstraintWidget m1705M = m1705M();
        if (m1705M != null && (m1705M instanceof C0396d) && ((C0396d) m1705M()).m1904P1()) {
            return;
        }
        int size = this.f1760Z.size();
        for (int i6 = 0; i6 < size; i6++) {
            this.f1760Z.get(i6).m1671q();
        }
    }

    /* renamed from: y */
    public int m1794y() {
        return this.f1774g0;
    }

    /* renamed from: y0 */
    public void m1795y0() {
        this.f1791p = false;
        this.f1793q = false;
        this.f1795r = false;
        this.f1797s = false;
        int size = this.f1760Z.size();
        for (int i6 = 0; i6 < size; i6++) {
            this.f1760Z.get(i6).m1672r();
        }
    }

    /* renamed from: z */
    public int m1796z() {
        if (this.f1802u0 == 8) {
            return 0;
        }
        return this.f1770e0;
    }

    /* renamed from: z0 */
    public void mo1797z0(C0371c c0371c) {
        this.f1747Q.m1673s(c0371c);
        this.f1749R.m1673s(c0371c);
        this.f1751S.m1673s(c0371c);
        this.f1753T.m1673s(c0371c);
        this.f1755U.m1673s(c0371c);
        this.f1758X.m1673s(c0371c);
        this.f1756V.m1673s(c0371c);
        this.f1757W.m1673s(c0371c);
    }
}
