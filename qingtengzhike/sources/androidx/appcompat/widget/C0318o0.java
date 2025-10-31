package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.LocaleList;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import androidx.core.content.res.C0517h;
import androidx.core.view.C0664b1;
import androidx.core.widget.InterfaceC0803b;
import java.lang.ref.WeakReference;
import java.util.Locale;
import p014c.C1367j;
import p149w.C3443d;

/* renamed from: androidx.appcompat.widget.o0 */
/* loaded from: classes.dex */
class C0318o0 {

    /* renamed from: a */
    private final TextView f1466a;

    /* renamed from: b */
    private C0304k2 f1467b;

    /* renamed from: c */
    private C0304k2 f1468c;

    /* renamed from: d */
    private C0304k2 f1469d;

    /* renamed from: e */
    private C0304k2 f1470e;

    /* renamed from: f */
    private C0304k2 f1471f;

    /* renamed from: g */
    private C0304k2 f1472g;

    /* renamed from: h */
    private C0304k2 f1473h;

    /* renamed from: i */
    private final C0350w0 f1474i;

    /* renamed from: j */
    private int f1475j = 0;

    /* renamed from: k */
    private int f1476k = -1;

    /* renamed from: l */
    private Typeface f1477l;

    /* renamed from: m */
    private boolean f1478m;

    /* renamed from: androidx.appcompat.widget.o0$a */
    class a extends C0517h.e {

        /* renamed from: a */
        final /* synthetic */ int f1479a;

        /* renamed from: b */
        final /* synthetic */ int f1480b;

        /* renamed from: c */
        final /* synthetic */ WeakReference f1481c;

        a(int i6, int i7, WeakReference weakReference) {
            this.f1479a = i6;
            this.f1480b = i7;
            this.f1481c = weakReference;
        }

        @Override // androidx.core.content.res.C0517h.e
        /* renamed from: h */
        public void m3016f(int i6) {
        }

        @Override // androidx.core.content.res.C0517h.e
        /* renamed from: i */
        public void m3017g(Typeface typeface) {
            int i6;
            if (Build.VERSION.SDK_INT >= 28 && (i6 = this.f1479a) != -1) {
                typeface = g.m1398a(typeface, i6, (this.f1480b & 2) != 0);
            }
            C0318o0.this.m1377n(this.f1481c, typeface);
        }
    }

    /* renamed from: androidx.appcompat.widget.o0$b */
    class b implements Runnable {

        /* renamed from: c */
        final /* synthetic */ TextView f1483c;

        /* renamed from: f */
        final /* synthetic */ Typeface f1484f;

        /* renamed from: g */
        final /* synthetic */ int f1485g;

        b(TextView textView, Typeface typeface, int i6) {
            this.f1483c = textView;
            this.f1484f = typeface;
            this.f1485g = i6;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f1483c.setTypeface(this.f1484f, this.f1485g);
        }
    }

    /* renamed from: androidx.appcompat.widget.o0$c */
    static class c {
        /* renamed from: a */
        static Drawable[] m1388a(TextView textView) {
            return textView.getCompoundDrawablesRelative();
        }

        /* renamed from: b */
        static void m1389b(TextView textView, Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        }

        /* renamed from: c */
        static void m1390c(TextView textView, Locale locale) {
            textView.setTextLocale(locale);
        }
    }

    /* renamed from: androidx.appcompat.widget.o0$d */
    static class d {
        /* renamed from: a */
        static Locale m1391a(String str) {
            return Locale.forLanguageTag(str);
        }
    }

    /* renamed from: androidx.appcompat.widget.o0$e */
    static class e {
        /* renamed from: a */
        static LocaleList m1392a(String str) {
            LocaleList forLanguageTags;
            forLanguageTags = LocaleList.forLanguageTags(str);
            return forLanguageTags;
        }

        /* renamed from: b */
        static void m1393b(TextView textView, LocaleList localeList) {
            textView.setTextLocales(localeList);
        }
    }

    /* renamed from: androidx.appcompat.widget.o0$f */
    static class f {
        /* renamed from: a */
        static int m1394a(TextView textView) {
            int autoSizeStepGranularity;
            autoSizeStepGranularity = textView.getAutoSizeStepGranularity();
            return autoSizeStepGranularity;
        }

        /* renamed from: b */
        static void m1395b(TextView textView, int i6, int i7, int i8, int i9) {
            textView.setAutoSizeTextTypeUniformWithConfiguration(i6, i7, i8, i9);
        }

        /* renamed from: c */
        static void m1396c(TextView textView, int[] iArr, int i6) {
            textView.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i6);
        }

        /* renamed from: d */
        static boolean m1397d(TextView textView, String str) {
            boolean fontVariationSettings;
            fontVariationSettings = textView.setFontVariationSettings(str);
            return fontVariationSettings;
        }
    }

    /* renamed from: androidx.appcompat.widget.o0$g */
    static class g {
        /* renamed from: a */
        static Typeface m1398a(Typeface typeface, int i6, boolean z5) {
            Typeface create;
            create = Typeface.create(typeface, i6, z5);
            return create;
        }
    }

    C0318o0(TextView textView) {
        this.f1466a = textView;
        this.f1474i = new C0350w0(textView);
    }

    /* renamed from: B */
    private void m1359B(int i6, float f6) {
        this.f1474i.m1503t(i6, f6);
    }

    /* renamed from: C */
    private void m1360C(Context context, C0312m2 c0312m2) {
        String m1347o;
        Typeface create;
        Typeface typeface;
        this.f1475j = c0312m2.m1343k(C1367j.TextAppearance_android_textStyle, this.f1475j);
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 28) {
            int m1343k = c0312m2.m1343k(C1367j.TextAppearance_android_textFontWeight, -1);
            this.f1476k = m1343k;
            if (m1343k != -1) {
                this.f1475j = (this.f1475j & 2) | 0;
            }
        }
        int i7 = C1367j.TextAppearance_android_fontFamily;
        if (!c0312m2.m1351s(i7) && !c0312m2.m1351s(C1367j.TextAppearance_fontFamily)) {
            int i8 = C1367j.TextAppearance_android_typeface;
            if (c0312m2.m1351s(i8)) {
                this.f1478m = false;
                int m1343k2 = c0312m2.m1343k(i8, 1);
                if (m1343k2 == 1) {
                    typeface = Typeface.SANS_SERIF;
                } else if (m1343k2 == 2) {
                    typeface = Typeface.SERIF;
                } else if (m1343k2 != 3) {
                    return;
                } else {
                    typeface = Typeface.MONOSPACE;
                }
                this.f1477l = typeface;
                return;
            }
            return;
        }
        this.f1477l = null;
        int i9 = C1367j.TextAppearance_fontFamily;
        if (c0312m2.m1351s(i9)) {
            i7 = i9;
        }
        int i10 = this.f1476k;
        int i11 = this.f1475j;
        if (!context.isRestricted()) {
            try {
                Typeface m1342j = c0312m2.m1342j(i7, this.f1475j, new a(i10, i11, new WeakReference(this.f1466a)));
                if (m1342j != null) {
                    if (i6 >= 28 && this.f1476k != -1) {
                        m1342j = g.m1398a(Typeface.create(m1342j, 0), this.f1476k, (this.f1475j & 2) != 0);
                    }
                    this.f1477l = m1342j;
                }
                this.f1478m = this.f1477l == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.f1477l != null || (m1347o = c0312m2.m1347o(i7)) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28 || this.f1476k == -1) {
            create = Typeface.create(m1347o, this.f1475j);
        } else {
            create = g.m1398a(Typeface.create(m1347o, 0), this.f1476k, (this.f1475j & 2) != 0);
        }
        this.f1477l = create;
    }

    /* renamed from: a */
    private void m1361a(Drawable drawable, C0304k2 c0304k2) {
        if (drawable == null || c0304k2 == null) {
            return;
        }
        C0285g.m1220i(drawable, c0304k2, this.f1466a.getDrawableState());
    }

    /* renamed from: d */
    private static C0304k2 m1362d(Context context, C0285g c0285g, int i6) {
        ColorStateList m1223f = c0285g.m1223f(context, i6);
        if (m1223f == null) {
            return null;
        }
        C0304k2 c0304k2 = new C0304k2();
        c0304k2.f1456d = true;
        c0304k2.f1453a = m1223f;
        return c0304k2;
    }

    /* renamed from: y */
    private void m1363y(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4, Drawable drawable5, Drawable drawable6) {
        if (drawable5 != null || drawable6 != null) {
            Drawable[] m1388a = c.m1388a(this.f1466a);
            TextView textView = this.f1466a;
            if (drawable5 == null) {
                drawable5 = m1388a[0];
            }
            if (drawable2 == null) {
                drawable2 = m1388a[1];
            }
            if (drawable6 == null) {
                drawable6 = m1388a[2];
            }
            if (drawable4 == null) {
                drawable4 = m1388a[3];
            }
            c.m1389b(textView, drawable5, drawable2, drawable6, drawable4);
            return;
        }
        if (drawable == null && drawable2 == null && drawable3 == null && drawable4 == null) {
            return;
        }
        Drawable[] m1388a2 = c.m1388a(this.f1466a);
        Drawable drawable7 = m1388a2[0];
        if (drawable7 != null || m1388a2[2] != null) {
            TextView textView2 = this.f1466a;
            if (drawable2 == null) {
                drawable2 = m1388a2[1];
            }
            Drawable drawable8 = m1388a2[2];
            if (drawable4 == null) {
                drawable4 = m1388a2[3];
            }
            c.m1389b(textView2, drawable7, drawable2, drawable8, drawable4);
            return;
        }
        Drawable[] compoundDrawables = this.f1466a.getCompoundDrawables();
        TextView textView3 = this.f1466a;
        if (drawable == null) {
            drawable = compoundDrawables[0];
        }
        if (drawable2 == null) {
            drawable2 = compoundDrawables[1];
        }
        if (drawable3 == null) {
            drawable3 = compoundDrawables[2];
        }
        if (drawable4 == null) {
            drawable4 = compoundDrawables[3];
        }
        textView3.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
    }

    /* renamed from: z */
    private void m1364z() {
        C0304k2 c0304k2 = this.f1473h;
        this.f1467b = c0304k2;
        this.f1468c = c0304k2;
        this.f1469d = c0304k2;
        this.f1470e = c0304k2;
        this.f1471f = c0304k2;
        this.f1472g = c0304k2;
    }

    /* renamed from: A */
    void m1365A(int i6, float f6) {
        if (InterfaceC0803b.f3575a || m1375l()) {
            return;
        }
        m1359B(i6, f6);
    }

    /* renamed from: b */
    void m1366b() {
        if (this.f1467b != null || this.f1468c != null || this.f1469d != null || this.f1470e != null) {
            Drawable[] compoundDrawables = this.f1466a.getCompoundDrawables();
            m1361a(compoundDrawables[0], this.f1467b);
            m1361a(compoundDrawables[1], this.f1468c);
            m1361a(compoundDrawables[2], this.f1469d);
            m1361a(compoundDrawables[3], this.f1470e);
        }
        if (this.f1471f == null && this.f1472g == null) {
            return;
        }
        Drawable[] m1388a = c.m1388a(this.f1466a);
        m1361a(m1388a[0], this.f1471f);
        m1361a(m1388a[2], this.f1472g);
    }

    /* renamed from: c */
    void m1367c() {
        this.f1474i.m1490a();
    }

    /* renamed from: e */
    int m1368e() {
        return this.f1474i.m1492f();
    }

    /* renamed from: f */
    int m1369f() {
        return this.f1474i.m1493g();
    }

    /* renamed from: g */
    int m1370g() {
        return this.f1474i.m1494h();
    }

    /* renamed from: h */
    int[] m1371h() {
        return this.f1474i.m1495i();
    }

    /* renamed from: i */
    int m1372i() {
        return this.f1474i.m1496j();
    }

    /* renamed from: j */
    ColorStateList m1373j() {
        C0304k2 c0304k2 = this.f1473h;
        if (c0304k2 != null) {
            return c0304k2.f1453a;
        }
        return null;
    }

    /* renamed from: k */
    PorterDuff.Mode m1374k() {
        C0304k2 c0304k2 = this.f1473h;
        if (c0304k2 != null) {
            return c0304k2.f1454b;
        }
        return null;
    }

    /* renamed from: l */
    boolean m1375l() {
        return this.f1474i.m1498n();
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:141:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01c1 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01e5  */
    @android.annotation.SuppressLint({"NewApi"})
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void m1376m(android.util.AttributeSet r24, int r25) {
        /*
            Method dump skipped, instructions count: 784
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.C0318o0.m1376m(android.util.AttributeSet, int):void");
    }

    /* renamed from: n */
    void m1377n(WeakReference<TextView> weakReference, Typeface typeface) {
        if (this.f1478m) {
            this.f1477l = typeface;
            TextView textView = weakReference.get();
            if (textView != null) {
                if (C0664b1.m3594X(textView)) {
                    textView.post(new b(textView, typeface, this.f1475j));
                } else {
                    textView.setTypeface(typeface, this.f1475j);
                }
            }
        }
    }

    /* renamed from: o */
    void m1378o(boolean z5, int i6, int i7, int i8, int i9) {
        if (InterfaceC0803b.f3575a) {
            return;
        }
        m1367c();
    }

    /* renamed from: p */
    void m1379p() {
        m1366b();
    }

    /* renamed from: q */
    void m1380q(Context context, int i6) {
        String m1347o;
        ColorStateList m1335c;
        ColorStateList m1335c2;
        ColorStateList m1335c3;
        C0312m2 m1330t = C0312m2.m1330t(context, i6, C1367j.TextAppearance);
        int i7 = C1367j.TextAppearance_textAllCaps;
        if (m1330t.m1351s(i7)) {
            m1382s(m1330t.m1333a(i7, false));
        }
        int i8 = Build.VERSION.SDK_INT;
        if (i8 < 23) {
            int i9 = C1367j.TextAppearance_android_textColor;
            if (m1330t.m1351s(i9) && (m1335c3 = m1330t.m1335c(i9)) != null) {
                this.f1466a.setTextColor(m1335c3);
            }
            int i10 = C1367j.TextAppearance_android_textColorLink;
            if (m1330t.m1351s(i10) && (m1335c2 = m1330t.m1335c(i10)) != null) {
                this.f1466a.setLinkTextColor(m1335c2);
            }
            int i11 = C1367j.TextAppearance_android_textColorHint;
            if (m1330t.m1351s(i11) && (m1335c = m1330t.m1335c(i11)) != null) {
                this.f1466a.setHintTextColor(m1335c);
            }
        }
        int i12 = C1367j.TextAppearance_android_textSize;
        if (m1330t.m1351s(i12) && m1330t.m1338f(i12, -1) == 0) {
            this.f1466a.setTextSize(0, 0.0f);
        }
        m1360C(context, m1330t);
        if (i8 >= 26) {
            int i13 = C1367j.TextAppearance_fontVariationSettings;
            if (m1330t.m1351s(i13) && (m1347o = m1330t.m1347o(i13)) != null) {
                f.m1397d(this.f1466a, m1347o);
            }
        }
        m1330t.m1352w();
        Typeface typeface = this.f1477l;
        if (typeface != null) {
            this.f1466a.setTypeface(typeface, this.f1475j);
        }
    }

    /* renamed from: r */
    void m1381r(TextView textView, InputConnection inputConnection, EditorInfo editorInfo) {
        if (Build.VERSION.SDK_INT >= 30 || inputConnection == null) {
            return;
        }
        C3443d.m17026f(editorInfo, textView.getText());
    }

    /* renamed from: s */
    void m1382s(boolean z5) {
        this.f1466a.setAllCaps(z5);
    }

    /* renamed from: t */
    void m1383t(int i6, int i7, int i8, int i9) {
        this.f1474i.m1500p(i6, i7, i8, i9);
    }

    /* renamed from: u */
    void m1384u(int[] iArr, int i6) {
        this.f1474i.m1501q(iArr, i6);
    }

    /* renamed from: v */
    void m1385v(int i6) {
        this.f1474i.m1502r(i6);
    }

    /* renamed from: w */
    void m1386w(ColorStateList colorStateList) {
        if (this.f1473h == null) {
            this.f1473h = new C0304k2();
        }
        C0304k2 c0304k2 = this.f1473h;
        c0304k2.f1453a = colorStateList;
        c0304k2.f1456d = colorStateList != null;
        m1364z();
    }

    /* renamed from: x */
    void m1387x(PorterDuff.Mode mode) {
        if (this.f1473h == null) {
            this.f1473h = new C0304k2();
        }
        C0304k2 c0304k2 = this.f1473h;
        c0304k2.f1454b = mode;
        c0304k2.f1455c = mode != null;
        m1364z();
    }
}
