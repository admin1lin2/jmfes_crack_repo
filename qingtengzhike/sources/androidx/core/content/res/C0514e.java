package androidx.core.content.res;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.Base64;
import android.util.Xml;
import androidx.core.provider.C0593e;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p125s.C3311c;

/* renamed from: androidx.core.content.res.e */
/* loaded from: classes.dex */
public class C0514e {

    /* renamed from: androidx.core.content.res.e$a */
    static class a {
        /* renamed from: a */
        static int m2976a(TypedArray typedArray, int i6) {
            return typedArray.getType(i6);
        }
    }

    /* renamed from: androidx.core.content.res.e$b */
    public interface b {
    }

    /* renamed from: androidx.core.content.res.e$c */
    public static final class c implements b {

        /* renamed from: a */
        private final d[] f3133a;

        public c(d[] dVarArr) {
            this.f3133a = dVarArr;
        }

        /* renamed from: a */
        public d[] m2977a() {
            return this.f3133a;
        }
    }

    /* renamed from: androidx.core.content.res.e$d */
    public static final class d {

        /* renamed from: a */
        private final String f3134a;

        /* renamed from: b */
        private final int f3135b;

        /* renamed from: c */
        private final boolean f3136c;

        /* renamed from: d */
        private final String f3137d;

        /* renamed from: e */
        private final int f3138e;

        /* renamed from: f */
        private final int f3139f;

        public d(String str, int i6, boolean z5, String str2, int i7, int i8) {
            this.f3134a = str;
            this.f3135b = i6;
            this.f3136c = z5;
            this.f3137d = str2;
            this.f3138e = i7;
            this.f3139f = i8;
        }

        /* renamed from: a */
        public String m2978a() {
            return this.f3134a;
        }

        /* renamed from: b */
        public int m2979b() {
            return this.f3139f;
        }

        /* renamed from: c */
        public int m2980c() {
            return this.f3138e;
        }

        /* renamed from: d */
        public String m2981d() {
            return this.f3137d;
        }

        /* renamed from: e */
        public int m2982e() {
            return this.f3135b;
        }

        /* renamed from: f */
        public boolean m2983f() {
            return this.f3136c;
        }
    }

    /* renamed from: androidx.core.content.res.e$e */
    public static final class e implements b {

        /* renamed from: a */
        private final C0593e f3140a;

        /* renamed from: b */
        private final int f3141b;

        /* renamed from: c */
        private final int f3142c;

        /* renamed from: d */
        private final String f3143d;

        public e(C0593e c0593e, int i6, int i7, String str) {
            this.f3140a = c0593e;
            this.f3142c = i6;
            this.f3141b = i7;
            this.f3143d = str;
        }

        /* renamed from: a */
        public int m2984a() {
            return this.f3142c;
        }

        /* renamed from: b */
        public C0593e m2985b() {
            return this.f3140a;
        }

        /* renamed from: c */
        public String m2986c() {
            return this.f3143d;
        }

        /* renamed from: d */
        public int m2987d() {
            return this.f3141b;
        }
    }

    /* renamed from: a */
    private static int m2968a(TypedArray typedArray, int i6) {
        return a.m2976a(typedArray, i6);
    }

    /* renamed from: b */
    public static b m2969b(XmlPullParser xmlPullParser, Resources resources) {
        int next;
        do {
            next = xmlPullParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next == 2) {
            return m2971d(xmlPullParser, resources);
        }
        throw new XmlPullParserException("No start tag found");
    }

    /* renamed from: c */
    public static List<List<byte[]>> m2970c(Resources resources, int i6) {
        if (i6 == 0) {
            return Collections.emptyList();
        }
        TypedArray obtainTypedArray = resources.obtainTypedArray(i6);
        try {
            if (obtainTypedArray.length() == 0) {
                return Collections.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            if (m2968a(obtainTypedArray, 0) == 1) {
                for (int i7 = 0; i7 < obtainTypedArray.length(); i7++) {
                    int resourceId = obtainTypedArray.getResourceId(i7, 0);
                    if (resourceId != 0) {
                        arrayList.add(m2975h(resources.getStringArray(resourceId)));
                    }
                }
            } else {
                arrayList.add(m2975h(resources.getStringArray(i6)));
            }
            return arrayList;
        } finally {
            obtainTypedArray.recycle();
        }
    }

    /* renamed from: d */
    private static b m2971d(XmlPullParser xmlPullParser, Resources resources) {
        xmlPullParser.require(2, null, "font-family");
        if (xmlPullParser.getName().equals("font-family")) {
            return m2972e(xmlPullParser, resources);
        }
        m2974g(xmlPullParser);
        return null;
    }

    /* renamed from: e */
    private static b m2972e(XmlPullParser xmlPullParser, Resources resources) {
        TypedArray obtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), C3311c.FontFamily);
        String string = obtainAttributes.getString(C3311c.FontFamily_fontProviderAuthority);
        String string2 = obtainAttributes.getString(C3311c.FontFamily_fontProviderPackage);
        String string3 = obtainAttributes.getString(C3311c.FontFamily_fontProviderQuery);
        int resourceId = obtainAttributes.getResourceId(C3311c.FontFamily_fontProviderCerts, 0);
        int integer = obtainAttributes.getInteger(C3311c.FontFamily_fontProviderFetchStrategy, 1);
        int integer2 = obtainAttributes.getInteger(C3311c.FontFamily_fontProviderFetchTimeout, 500);
        String string4 = obtainAttributes.getString(C3311c.FontFamily_fontProviderSystemFontFamily);
        obtainAttributes.recycle();
        if (string != null && string2 != null && string3 != null) {
            while (xmlPullParser.next() != 3) {
                m2974g(xmlPullParser);
            }
            return new e(new C0593e(string, string2, string3, m2970c(resources, resourceId)), integer, integer2, string4);
        }
        ArrayList arrayList = new ArrayList();
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                if (xmlPullParser.getName().equals("font")) {
                    arrayList.add(m2973f(xmlPullParser, resources));
                } else {
                    m2974g(xmlPullParser);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new c((d[]) arrayList.toArray(new d[0]));
    }

    /* renamed from: f */
    private static d m2973f(XmlPullParser xmlPullParser, Resources resources) {
        TypedArray obtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), C3311c.FontFamilyFont);
        int i6 = C3311c.FontFamilyFont_fontWeight;
        if (!obtainAttributes.hasValue(i6)) {
            i6 = C3311c.FontFamilyFont_android_fontWeight;
        }
        int i7 = obtainAttributes.getInt(i6, 400);
        int i8 = C3311c.FontFamilyFont_fontStyle;
        if (!obtainAttributes.hasValue(i8)) {
            i8 = C3311c.FontFamilyFont_android_fontStyle;
        }
        boolean z5 = 1 == obtainAttributes.getInt(i8, 0);
        int i9 = C3311c.FontFamilyFont_ttcIndex;
        if (!obtainAttributes.hasValue(i9)) {
            i9 = C3311c.FontFamilyFont_android_ttcIndex;
        }
        int i10 = C3311c.FontFamilyFont_fontVariationSettings;
        if (!obtainAttributes.hasValue(i10)) {
            i10 = C3311c.FontFamilyFont_android_fontVariationSettings;
        }
        String string = obtainAttributes.getString(i10);
        int i11 = obtainAttributes.getInt(i9, 0);
        int i12 = C3311c.FontFamilyFont_font;
        if (!obtainAttributes.hasValue(i12)) {
            i12 = C3311c.FontFamilyFont_android_font;
        }
        int resourceId = obtainAttributes.getResourceId(i12, 0);
        String string2 = obtainAttributes.getString(i12);
        obtainAttributes.recycle();
        while (xmlPullParser.next() != 3) {
            m2974g(xmlPullParser);
        }
        return new d(string2, i7, z5, string, i11, resourceId);
    }

    /* renamed from: g */
    private static void m2974g(XmlPullParser xmlPullParser) {
        int i6 = 1;
        while (i6 > 0) {
            int next = xmlPullParser.next();
            if (next == 2) {
                i6++;
            } else if (next == 3) {
                i6--;
            }
        }
    }

    /* renamed from: h */
    private static List<byte[]> m2975h(String[] strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            arrayList.add(Base64.decode(str, 0));
        }
        return arrayList;
    }
}
