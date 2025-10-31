package androidx.core.content.res;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.LinearGradient;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.util.AttributeSet;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p125s.C3311c;

/* renamed from: androidx.core.content.res.f */
/* loaded from: classes.dex */
final class C0515f {

    /* renamed from: androidx.core.content.res.f$a */
    static final class a {

        /* renamed from: a */
        final int[] f3144a;

        /* renamed from: b */
        final float[] f3145b;

        a(int i6, int i7) {
            this.f3144a = new int[]{i6, i7};
            this.f3145b = new float[]{0.0f, 1.0f};
        }

        a(int i6, int i7, int i8) {
            this.f3144a = new int[]{i6, i7, i8};
            this.f3145b = new float[]{0.0f, 0.5f, 1.0f};
        }

        a(List<Integer> list, List<Float> list2) {
            int size = list.size();
            this.f3144a = new int[size];
            this.f3145b = new float[size];
            for (int i6 = 0; i6 < size; i6++) {
                this.f3144a[i6] = list.get(i6).intValue();
                this.f3145b[i6] = list2.get(i6).floatValue();
            }
        }
    }

    /* renamed from: a */
    private static a m2988a(a aVar, int i6, int i7, boolean z5, int i8) {
        return aVar != null ? aVar : z5 ? new a(i6, i8, i7) : new a(i6, i7);
    }

    /* renamed from: b */
    static Shader m2989b(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        String name = xmlPullParser.getName();
        if (!name.equals("gradient")) {
            throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid gradient color tag " + name);
        }
        TypedArray m3036k = C0523n.m3036k(resources, theme, attributeSet, C3311c.GradientColor);
        float m3031f = C0523n.m3031f(m3036k, xmlPullParser, "startX", C3311c.GradientColor_android_startX, 0.0f);
        float m3031f2 = C0523n.m3031f(m3036k, xmlPullParser, "startY", C3311c.GradientColor_android_startY, 0.0f);
        float m3031f3 = C0523n.m3031f(m3036k, xmlPullParser, "endX", C3311c.GradientColor_android_endX, 0.0f);
        float m3031f4 = C0523n.m3031f(m3036k, xmlPullParser, "endY", C3311c.GradientColor_android_endY, 0.0f);
        float m3031f5 = C0523n.m3031f(m3036k, xmlPullParser, "centerX", C3311c.GradientColor_android_centerX, 0.0f);
        float m3031f6 = C0523n.m3031f(m3036k, xmlPullParser, "centerY", C3311c.GradientColor_android_centerY, 0.0f);
        int m3032g = C0523n.m3032g(m3036k, xmlPullParser, "type", C3311c.GradientColor_android_type, 0);
        int m3027b = C0523n.m3027b(m3036k, xmlPullParser, "startColor", C3311c.GradientColor_android_startColor, 0);
        boolean m3035j = C0523n.m3035j(xmlPullParser, "centerColor");
        int m3027b2 = C0523n.m3027b(m3036k, xmlPullParser, "centerColor", C3311c.GradientColor_android_centerColor, 0);
        int m3027b3 = C0523n.m3027b(m3036k, xmlPullParser, "endColor", C3311c.GradientColor_android_endColor, 0);
        int m3032g2 = C0523n.m3032g(m3036k, xmlPullParser, "tileMode", C3311c.GradientColor_android_tileMode, 0);
        float m3031f7 = C0523n.m3031f(m3036k, xmlPullParser, "gradientRadius", C3311c.GradientColor_android_gradientRadius, 0.0f);
        m3036k.recycle();
        a m2988a = m2988a(m2990c(resources, xmlPullParser, attributeSet, theme), m3027b, m3027b3, m3035j, m3027b2);
        if (m3032g != 1) {
            return m3032g != 2 ? new LinearGradient(m3031f, m3031f2, m3031f3, m3031f4, m2988a.f3144a, m2988a.f3145b, m2991d(m3032g2)) : new SweepGradient(m3031f5, m3031f6, m2988a.f3144a, m2988a.f3145b);
        }
        if (m3031f7 > 0.0f) {
            return new RadialGradient(m3031f5, m3031f6, m3031f7, m2988a.f3144a, m2988a.f3145b, m2991d(m3032g2));
        }
        throw new XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0080, code lost:
    
        throw new org.xmlpull.v1.XmlPullParserException(r10.getPositionDescription() + ": <item> tag requires a 'color' attribute and a 'offset' attribute!");
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static androidx.core.content.res.C0515f.a m2990c(android.content.res.Resources r9, org.xmlpull.v1.XmlPullParser r10, android.util.AttributeSet r11, android.content.res.Resources.Theme r12) {
        /*
            int r0 = r10.getDepth()
            r1 = 1
            int r0 = r0 + r1
            java.util.ArrayList r2 = new java.util.ArrayList
            r3 = 20
            r2.<init>(r3)
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>(r3)
        L12:
            int r3 = r10.next()
            if (r3 == r1) goto L81
            int r5 = r10.getDepth()
            if (r5 >= r0) goto L21
            r6 = 3
            if (r3 == r6) goto L81
        L21:
            r6 = 2
            if (r3 == r6) goto L25
            goto L12
        L25:
            if (r5 > r0) goto L12
            java.lang.String r3 = r10.getName()
            java.lang.String r5 = "item"
            boolean r3 = r3.equals(r5)
            if (r3 != 0) goto L34
            goto L12
        L34:
            int[] r3 = p125s.C3311c.GradientColorItem
            android.content.res.TypedArray r3 = androidx.core.content.res.C0523n.m3036k(r9, r12, r11, r3)
            int r5 = p125s.C3311c.GradientColorItem_android_color
            boolean r6 = r3.hasValue(r5)
            int r7 = p125s.C3311c.GradientColorItem_android_offset
            boolean r8 = r3.hasValue(r7)
            if (r6 == 0) goto L66
            if (r8 == 0) goto L66
            r6 = 0
            int r5 = r3.getColor(r5, r6)
            r6 = 0
            float r6 = r3.getFloat(r7, r6)
            r3.recycle()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r5)
            r4.add(r3)
            java.lang.Float r3 = java.lang.Float.valueOf(r6)
            r2.add(r3)
            goto L12
        L66:
            org.xmlpull.v1.XmlPullParserException r9 = new org.xmlpull.v1.XmlPullParserException
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.String r10 = r10.getPositionDescription()
            r11.append(r10)
            java.lang.String r10 = ": <item> tag requires a 'color' attribute and a 'offset' attribute!"
            r11.append(r10)
            java.lang.String r10 = r11.toString()
            r9.<init>(r10)
            throw r9
        L81:
            int r9 = r4.size()
            if (r9 <= 0) goto L8d
            androidx.core.content.res.f$a r9 = new androidx.core.content.res.f$a
            r9.<init>(r4, r2)
            return r9
        L8d:
            r9 = 0
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.res.C0515f.m2990c(android.content.res.Resources, org.xmlpull.v1.XmlPullParser, android.util.AttributeSet, android.content.res.Resources$Theme):androidx.core.content.res.f$a");
    }

    /* renamed from: d */
    private static Shader.TileMode m2991d(int i6) {
        return i6 != 1 ? i6 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR : Shader.TileMode.REPEAT;
    }
}
