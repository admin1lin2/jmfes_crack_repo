package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.widget.TextView;
import androidx.core.view.C0664b1;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;
import p014c.C1367j;

/* renamed from: androidx.appcompat.widget.w0 */
/* loaded from: classes.dex */
class C0350w0 {

    /* renamed from: l */
    private static final RectF f1572l = new RectF();

    /* renamed from: m */
    @SuppressLint({"BanConcurrentHashMap"})
    private static ConcurrentHashMap<String, Method> f1573m = new ConcurrentHashMap<>();

    /* renamed from: n */
    @SuppressLint({"BanConcurrentHashMap"})
    private static ConcurrentHashMap<String, Field> f1574n = new ConcurrentHashMap<>();

    /* renamed from: a */
    private int f1575a = 0;

    /* renamed from: b */
    private boolean f1576b = false;

    /* renamed from: c */
    private float f1577c = -1.0f;

    /* renamed from: d */
    private float f1578d = -1.0f;

    /* renamed from: e */
    private float f1579e = -1.0f;

    /* renamed from: f */
    private int[] f1580f = new int[0];

    /* renamed from: g */
    private boolean f1581g = false;

    /* renamed from: h */
    private TextPaint f1582h;

    /* renamed from: i */
    private final TextView f1583i;

    /* renamed from: j */
    private final Context f1584j;

    /* renamed from: k */
    private final f f1585k;

    /* renamed from: androidx.appcompat.widget.w0$a */
    private static final class a {
        /* renamed from: a */
        static StaticLayout m1504a(CharSequence charSequence, Layout.Alignment alignment, int i6, TextView textView, TextPaint textPaint) {
            return new StaticLayout(charSequence, textPaint, i6, alignment, textView.getLineSpacingMultiplier(), textView.getLineSpacingExtra(), textView.getIncludeFontPadding());
        }

        /* renamed from: b */
        static int m1505b(TextView textView) {
            return textView.getMaxLines();
        }
    }

    /* renamed from: androidx.appcompat.widget.w0$b */
    private static final class b {
        /* renamed from: a */
        static boolean m1506a(View view) {
            return view.isInLayout();
        }
    }

    /* renamed from: androidx.appcompat.widget.w0$c */
    private static final class c {
        /* renamed from: a */
        static StaticLayout m1507a(CharSequence charSequence, Layout.Alignment alignment, int i6, int i7, TextView textView, TextPaint textPaint, f fVar) {
            StaticLayout.Builder obtain;
            StaticLayout.Builder alignment2;
            StaticLayout.Builder lineSpacing;
            StaticLayout.Builder includePad;
            int breakStrategy;
            StaticLayout.Builder breakStrategy2;
            int hyphenationFrequency;
            StaticLayout.Builder hyphenationFrequency2;
            StaticLayout build;
            obtain = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, i6);
            alignment2 = obtain.setAlignment(alignment);
            lineSpacing = alignment2.setLineSpacing(textView.getLineSpacingExtra(), textView.getLineSpacingMultiplier());
            includePad = lineSpacing.setIncludePad(textView.getIncludeFontPadding());
            breakStrategy = textView.getBreakStrategy();
            breakStrategy2 = includePad.setBreakStrategy(breakStrategy);
            hyphenationFrequency = textView.getHyphenationFrequency();
            hyphenationFrequency2 = breakStrategy2.setHyphenationFrequency(hyphenationFrequency);
            if (i7 == -1) {
                i7 = Integer.MAX_VALUE;
            }
            hyphenationFrequency2.setMaxLines(i7);
            try {
                fVar.mo1508a(obtain, textView);
            } catch (ClassCastException unused) {
                Log.w("ACTVAutoSizeHelper", "Failed to obtain TextDirectionHeuristic, auto size may be incorrect");
            }
            build = obtain.build();
            return build;
        }
    }

    /* renamed from: androidx.appcompat.widget.w0$d */
    private static class d extends f {
        d() {
        }

        @Override // androidx.appcompat.widget.C0350w0.f
        /* renamed from: a */
        void mo1508a(StaticLayout.Builder builder, TextView textView) {
            builder.setTextDirection((TextDirectionHeuristic) C0350w0.m1482m(textView, "getTextDirectionHeuristic", TextDirectionHeuristics.FIRSTSTRONG_LTR));
        }
    }

    /* renamed from: androidx.appcompat.widget.w0$e */
    private static class e extends d {
        e() {
        }

        @Override // androidx.appcompat.widget.C0350w0.d, androidx.appcompat.widget.C0350w0.f
        /* renamed from: a */
        void mo1508a(StaticLayout.Builder builder, TextView textView) {
            TextDirectionHeuristic textDirectionHeuristic;
            textDirectionHeuristic = textView.getTextDirectionHeuristic();
            builder.setTextDirection(textDirectionHeuristic);
        }

        @Override // androidx.appcompat.widget.C0350w0.f
        /* renamed from: b */
        boolean mo1509b(TextView textView) {
            boolean isHorizontallyScrollable;
            isHorizontallyScrollable = textView.isHorizontallyScrollable();
            return isHorizontallyScrollable;
        }
    }

    /* renamed from: androidx.appcompat.widget.w0$f */
    private static class f {
        f() {
        }

        /* renamed from: a */
        void mo1508a(StaticLayout.Builder builder, TextView textView) {
        }

        /* renamed from: b */
        boolean mo1509b(TextView textView) {
            return ((Boolean) C0350w0.m1482m(textView, "getHorizontallyScrolling", Boolean.FALSE)).booleanValue();
        }
    }

    C0350w0(TextView textView) {
        this.f1583i = textView;
        this.f1584j = textView.getContext();
        int i6 = Build.VERSION.SDK_INT;
        this.f1585k = i6 >= 29 ? new e() : i6 >= 23 ? new d() : new f();
    }

    /* renamed from: b */
    private int[] m1478b(int[] iArr) {
        int length = iArr.length;
        if (length == 0) {
            return iArr;
        }
        Arrays.sort(iArr);
        ArrayList arrayList = new ArrayList();
        for (int i6 : iArr) {
            if (i6 > 0 && Collections.binarySearch(arrayList, Integer.valueOf(i6)) < 0) {
                arrayList.add(Integer.valueOf(i6));
            }
        }
        if (length == arrayList.size()) {
            return iArr;
        }
        int size = arrayList.size();
        int[] iArr2 = new int[size];
        for (int i7 = 0; i7 < size; i7++) {
            iArr2[i7] = ((Integer) arrayList.get(i7)).intValue();
        }
        return iArr2;
    }

    /* renamed from: c */
    private void m1479c() {
        this.f1575a = 0;
        this.f1578d = -1.0f;
        this.f1579e = -1.0f;
        this.f1577c = -1.0f;
        this.f1580f = new int[0];
        this.f1576b = false;
    }

    /* renamed from: e */
    private int m1480e(RectF rectF) {
        int length = this.f1580f.length;
        if (length == 0) {
            throw new IllegalStateException("No available text sizes to choose from.");
        }
        int i6 = 1;
        int i7 = length - 1;
        int i8 = 0;
        while (i6 <= i7) {
            int i9 = (i6 + i7) / 2;
            if (m1487x(this.f1580f[i9], rectF)) {
                int i10 = i9 + 1;
                i8 = i6;
                i6 = i10;
            } else {
                i8 = i9 - 1;
                i7 = i8;
            }
        }
        return this.f1580f[i8];
    }

    /* renamed from: k */
    private static Method m1481k(String str) {
        try {
            Method method = f1573m.get(str);
            if (method == null && (method = TextView.class.getDeclaredMethod(str, new Class[0])) != null) {
                method.setAccessible(true);
                f1573m.put(str, method);
            }
            return method;
        } catch (Exception e6) {
            Log.w("ACTVAutoSizeHelper", "Failed to retrieve TextView#" + str + "() method", e6);
            return null;
        }
    }

    /* renamed from: m */
    static <T> T m1482m(Object obj, String str, T t5) {
        try {
            return (T) m1481k(str).invoke(obj, new Object[0]);
        } catch (Exception e6) {
            Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#" + str + "() method", e6);
            return t5;
        }
    }

    /* renamed from: s */
    private void m1483s(float f6) {
        if (f6 != this.f1583i.getPaint().getTextSize()) {
            this.f1583i.getPaint().setTextSize(f6);
            boolean m1506a = b.m1506a(this.f1583i);
            if (this.f1583i.getLayout() != null) {
                this.f1576b = false;
                try {
                    Method m1481k = m1481k("nullLayouts");
                    if (m1481k != null) {
                        m1481k.invoke(this.f1583i, new Object[0]);
                    }
                } catch (Exception e6) {
                    Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#nullLayouts() method", e6);
                }
                if (m1506a) {
                    this.f1583i.forceLayout();
                } else {
                    this.f1583i.requestLayout();
                }
                this.f1583i.invalidate();
            }
        }
    }

    /* renamed from: u */
    private boolean m1484u() {
        if (m1488y() && this.f1575a == 1) {
            if (!this.f1581g || this.f1580f.length == 0) {
                int floor = ((int) Math.floor((this.f1579e - this.f1578d) / this.f1577c)) + 1;
                int[] iArr = new int[floor];
                for (int i6 = 0; i6 < floor; i6++) {
                    iArr[i6] = Math.round(this.f1578d + (i6 * this.f1577c));
                }
                this.f1580f = m1478b(iArr);
            }
            this.f1576b = true;
        } else {
            this.f1576b = false;
        }
        return this.f1576b;
    }

    /* renamed from: v */
    private void m1485v(TypedArray typedArray) {
        int length = typedArray.length();
        int[] iArr = new int[length];
        if (length > 0) {
            for (int i6 = 0; i6 < length; i6++) {
                iArr[i6] = typedArray.getDimensionPixelSize(i6, -1);
            }
            this.f1580f = m1478b(iArr);
            m1486w();
        }
    }

    /* renamed from: w */
    private boolean m1486w() {
        boolean z5 = this.f1580f.length > 0;
        this.f1581g = z5;
        if (z5) {
            this.f1575a = 1;
            this.f1578d = r0[0];
            this.f1579e = r0[r1 - 1];
            this.f1577c = -1.0f;
        }
        return z5;
    }

    /* renamed from: x */
    private boolean m1487x(int i6, RectF rectF) {
        CharSequence transformation;
        CharSequence text = this.f1583i.getText();
        TransformationMethod transformationMethod = this.f1583i.getTransformationMethod();
        if (transformationMethod != null && (transformation = transformationMethod.getTransformation(text, this.f1583i)) != null) {
            text = transformation;
        }
        int m1505b = a.m1505b(this.f1583i);
        m1497l(i6);
        StaticLayout m1491d = m1491d(text, (Layout.Alignment) m1482m(this.f1583i, "getLayoutAlignment", Layout.Alignment.ALIGN_NORMAL), Math.round(rectF.right), m1505b);
        return (m1505b == -1 || (m1491d.getLineCount() <= m1505b && m1491d.getLineEnd(m1491d.getLineCount() - 1) == text.length())) && ((float) m1491d.getHeight()) <= rectF.bottom;
    }

    /* renamed from: y */
    private boolean m1488y() {
        return !(this.f1583i instanceof AppCompatEditText);
    }

    /* renamed from: z */
    private void m1489z(float f6, float f7, float f8) {
        if (f6 <= 0.0f) {
            throw new IllegalArgumentException("Minimum auto-size text size (" + f6 + "px) is less or equal to (0px)");
        }
        if (f7 <= f6) {
            throw new IllegalArgumentException("Maximum auto-size text size (" + f7 + "px) is less or equal to minimum auto-size text size (" + f6 + "px)");
        }
        if (f8 <= 0.0f) {
            throw new IllegalArgumentException("The auto-size step granularity (" + f8 + "px) is less or equal to (0px)");
        }
        this.f1575a = 1;
        this.f1578d = f6;
        this.f1579e = f7;
        this.f1577c = f8;
        this.f1581g = false;
    }

    /* renamed from: a */
    void m1490a() {
        if (m1498n()) {
            if (this.f1576b) {
                if (this.f1583i.getMeasuredHeight() <= 0 || this.f1583i.getMeasuredWidth() <= 0) {
                    return;
                }
                int measuredWidth = this.f1585k.mo1509b(this.f1583i) ? 1048576 : (this.f1583i.getMeasuredWidth() - this.f1583i.getTotalPaddingLeft()) - this.f1583i.getTotalPaddingRight();
                int height = (this.f1583i.getHeight() - this.f1583i.getCompoundPaddingBottom()) - this.f1583i.getCompoundPaddingTop();
                if (measuredWidth <= 0 || height <= 0) {
                    return;
                }
                RectF rectF = f1572l;
                synchronized (rectF) {
                    rectF.setEmpty();
                    rectF.right = measuredWidth;
                    rectF.bottom = height;
                    float m1480e = m1480e(rectF);
                    if (m1480e != this.f1583i.getTextSize()) {
                        m1503t(0, m1480e);
                    }
                }
            }
            this.f1576b = true;
        }
    }

    /* renamed from: d */
    StaticLayout m1491d(CharSequence charSequence, Layout.Alignment alignment, int i6, int i7) {
        return Build.VERSION.SDK_INT >= 23 ? c.m1507a(charSequence, alignment, i6, i7, this.f1583i, this.f1582h, this.f1585k) : a.m1504a(charSequence, alignment, i6, this.f1583i, this.f1582h);
    }

    /* renamed from: f */
    int m1492f() {
        return Math.round(this.f1579e);
    }

    /* renamed from: g */
    int m1493g() {
        return Math.round(this.f1578d);
    }

    /* renamed from: h */
    int m1494h() {
        return Math.round(this.f1577c);
    }

    /* renamed from: i */
    int[] m1495i() {
        return this.f1580f;
    }

    /* renamed from: j */
    int m1496j() {
        return this.f1575a;
    }

    /* renamed from: l */
    void m1497l(int i6) {
        TextPaint textPaint = this.f1582h;
        if (textPaint == null) {
            this.f1582h = new TextPaint();
        } else {
            textPaint.reset();
        }
        this.f1582h.set(this.f1583i.getPaint());
        this.f1582h.setTextSize(i6);
    }

    /* renamed from: n */
    boolean m1498n() {
        return m1488y() && this.f1575a != 0;
    }

    /* renamed from: o */
    void m1499o(AttributeSet attributeSet, int i6) {
        int resourceId;
        Context context = this.f1584j;
        int[] iArr = C1367j.AppCompatTextView;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i6, 0);
        TextView textView = this.f1583i;
        C0664b1.m3634s0(textView, textView.getContext(), iArr, attributeSet, obtainStyledAttributes, i6, 0);
        int i7 = C1367j.AppCompatTextView_autoSizeTextType;
        if (obtainStyledAttributes.hasValue(i7)) {
            this.f1575a = obtainStyledAttributes.getInt(i7, 0);
        }
        int i8 = C1367j.AppCompatTextView_autoSizeStepGranularity;
        float dimension = obtainStyledAttributes.hasValue(i8) ? obtainStyledAttributes.getDimension(i8, -1.0f) : -1.0f;
        int i9 = C1367j.AppCompatTextView_autoSizeMinTextSize;
        float dimension2 = obtainStyledAttributes.hasValue(i9) ? obtainStyledAttributes.getDimension(i9, -1.0f) : -1.0f;
        int i10 = C1367j.AppCompatTextView_autoSizeMaxTextSize;
        float dimension3 = obtainStyledAttributes.hasValue(i10) ? obtainStyledAttributes.getDimension(i10, -1.0f) : -1.0f;
        int i11 = C1367j.AppCompatTextView_autoSizePresetSizes;
        if (obtainStyledAttributes.hasValue(i11) && (resourceId = obtainStyledAttributes.getResourceId(i11, 0)) > 0) {
            TypedArray obtainTypedArray = obtainStyledAttributes.getResources().obtainTypedArray(resourceId);
            m1485v(obtainTypedArray);
            obtainTypedArray.recycle();
        }
        obtainStyledAttributes.recycle();
        if (!m1488y()) {
            this.f1575a = 0;
            return;
        }
        if (this.f1575a == 1) {
            if (!this.f1581g) {
                DisplayMetrics displayMetrics = this.f1584j.getResources().getDisplayMetrics();
                if (dimension2 == -1.0f) {
                    dimension2 = TypedValue.applyDimension(2, 12.0f, displayMetrics);
                }
                if (dimension3 == -1.0f) {
                    dimension3 = TypedValue.applyDimension(2, 112.0f, displayMetrics);
                }
                if (dimension == -1.0f) {
                    dimension = 1.0f;
                }
                m1489z(dimension2, dimension3, dimension);
            }
            m1484u();
        }
    }

    /* renamed from: p */
    void m1500p(int i6, int i7, int i8, int i9) {
        if (m1488y()) {
            DisplayMetrics displayMetrics = this.f1584j.getResources().getDisplayMetrics();
            m1489z(TypedValue.applyDimension(i9, i6, displayMetrics), TypedValue.applyDimension(i9, i7, displayMetrics), TypedValue.applyDimension(i9, i8, displayMetrics));
            if (m1484u()) {
                m1490a();
            }
        }
    }

    /* renamed from: q */
    void m1501q(int[] iArr, int i6) {
        if (m1488y()) {
            int length = iArr.length;
            if (length > 0) {
                int[] iArr2 = new int[length];
                if (i6 == 0) {
                    iArr2 = Arrays.copyOf(iArr, length);
                } else {
                    DisplayMetrics displayMetrics = this.f1584j.getResources().getDisplayMetrics();
                    for (int i7 = 0; i7 < length; i7++) {
                        iArr2[i7] = Math.round(TypedValue.applyDimension(i6, iArr[i7], displayMetrics));
                    }
                }
                this.f1580f = m1478b(iArr2);
                if (!m1486w()) {
                    throw new IllegalArgumentException("None of the preset sizes is valid: " + Arrays.toString(iArr));
                }
            } else {
                this.f1581g = false;
            }
            if (m1484u()) {
                m1490a();
            }
        }
    }

    /* renamed from: r */
    void m1502r(int i6) {
        if (m1488y()) {
            if (i6 == 0) {
                m1479c();
                return;
            }
            if (i6 != 1) {
                throw new IllegalArgumentException("Unknown auto-size text type: " + i6);
            }
            DisplayMetrics displayMetrics = this.f1584j.getResources().getDisplayMetrics();
            m1489z(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
            if (m1484u()) {
                m1490a();
            }
        }
    }

    /* renamed from: t */
    void m1503t(int i6, float f6) {
        Context context = this.f1584j;
        m1483s(TypedValue.applyDimension(i6, f6, (context == null ? Resources.getSystem() : context.getResources()).getDisplayMetrics()));
    }
}
