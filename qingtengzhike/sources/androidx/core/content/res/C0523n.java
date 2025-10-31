package androidx.core.content.res;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import org.xmlpull.v1.XmlPullParser;

/* renamed from: androidx.core.content.res.n */
/* loaded from: classes.dex */
public class C0523n {
    /* renamed from: a */
    public static boolean m3026a(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i6, boolean z5) {
        return !m3035j(xmlPullParser, str) ? z5 : typedArray.getBoolean(i6, z5);
    }

    /* renamed from: b */
    public static int m3027b(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i6, int i7) {
        return !m3035j(xmlPullParser, str) ? i7 : typedArray.getColor(i6, i7);
    }

    /* renamed from: c */
    public static ColorStateList m3028c(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme, String str, int i6) {
        if (!m3035j(xmlPullParser, str)) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        typedArray.getValue(i6, typedValue);
        int i7 = typedValue.type;
        if (i7 != 2) {
            return (i7 < 28 || i7 > 31) ? C0512c.m2951d(typedArray.getResources(), typedArray.getResourceId(i6, 0), theme) : m3029d(typedValue);
        }
        throw new UnsupportedOperationException("Failed to resolve attribute at index " + i6 + ": " + typedValue);
    }

    /* renamed from: d */
    private static ColorStateList m3029d(TypedValue typedValue) {
        return ColorStateList.valueOf(typedValue.data);
    }

    /* renamed from: e */
    public static C0513d m3030e(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme, String str, int i6, int i7) {
        if (m3035j(xmlPullParser, str)) {
            TypedValue typedValue = new TypedValue();
            typedArray.getValue(i6, typedValue);
            int i8 = typedValue.type;
            if (i8 >= 28 && i8 <= 31) {
                return C0513d.m2957b(typedValue.data);
            }
            C0513d m2960g = C0513d.m2960g(typedArray.getResources(), typedArray.getResourceId(i6, 0), theme);
            if (m2960g != null) {
                return m2960g;
            }
        }
        return C0513d.m2957b(i7);
    }

    /* renamed from: f */
    public static float m3031f(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i6, float f6) {
        return !m3035j(xmlPullParser, str) ? f6 : typedArray.getFloat(i6, f6);
    }

    /* renamed from: g */
    public static int m3032g(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i6, int i7) {
        return !m3035j(xmlPullParser, str) ? i7 : typedArray.getInt(i6, i7);
    }

    /* renamed from: h */
    public static int m3033h(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i6, int i7) {
        return !m3035j(xmlPullParser, str) ? i7 : typedArray.getResourceId(i6, i7);
    }

    /* renamed from: i */
    public static String m3034i(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i6) {
        if (m3035j(xmlPullParser, str)) {
            return typedArray.getString(i6);
        }
        return null;
    }

    /* renamed from: j */
    public static boolean m3035j(XmlPullParser xmlPullParser, String str) {
        return xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", str) != null;
    }

    /* renamed from: k */
    public static TypedArray m3036k(Resources resources, Resources.Theme theme, AttributeSet attributeSet, int[] iArr) {
        return theme == null ? resources.obtainAttributes(attributeSet, iArr) : theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
    }

    /* renamed from: l */
    public static TypedValue m3037l(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i6) {
        if (m3035j(xmlPullParser, str)) {
            return typedArray.peekValue(i6);
        }
        return null;
    }
}
