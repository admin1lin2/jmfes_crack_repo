package androidx.core.content.res;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: androidx.core.content.res.d */
/* loaded from: classes.dex */
public final class C0513d {

    /* renamed from: a */
    private final Shader f3130a;

    /* renamed from: b */
    private final ColorStateList f3131b;

    /* renamed from: c */
    private int f3132c;

    private C0513d(Shader shader, ColorStateList colorStateList, int i6) {
        this.f3130a = shader;
        this.f3131b = colorStateList;
        this.f3132c = i6;
    }

    /* renamed from: a */
    private static C0513d m2956a(Resources resources, int i6, Resources.Theme theme) {
        int next;
        XmlResourceParser xml = resources.getXml(i6);
        AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
        do {
            next = xml.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        String name = xml.getName();
        name.hashCode();
        if (name.equals("gradient")) {
            return m2959d(C0515f.m2989b(resources, xml, asAttributeSet, theme));
        }
        if (name.equals("selector")) {
            return m2958c(C0512c.m2949b(resources, xml, asAttributeSet, theme));
        }
        throw new XmlPullParserException(xml.getPositionDescription() + ": unsupported complex color tag " + name);
    }

    /* renamed from: b */
    static C0513d m2957b(int i6) {
        return new C0513d(null, null, i6);
    }

    /* renamed from: c */
    static C0513d m2958c(ColorStateList colorStateList) {
        return new C0513d(null, colorStateList, colorStateList.getDefaultColor());
    }

    /* renamed from: d */
    static C0513d m2959d(Shader shader) {
        return new C0513d(shader, null, 0);
    }

    /* renamed from: g */
    public static C0513d m2960g(Resources resources, int i6, Resources.Theme theme) {
        try {
            return m2956a(resources, i6, theme);
        } catch (Exception e6) {
            Log.e("ComplexColorCompat", "Failed to inflate ComplexColor.", e6);
            return null;
        }
    }

    /* renamed from: e */
    public int m2961e() {
        return this.f3132c;
    }

    /* renamed from: f */
    public Shader m2962f() {
        return this.f3130a;
    }

    /* renamed from: h */
    public boolean m2963h() {
        return this.f3130a != null;
    }

    /* renamed from: i */
    public boolean m2964i() {
        ColorStateList colorStateList;
        return this.f3130a == null && (colorStateList = this.f3131b) != null && colorStateList.isStateful();
    }

    /* renamed from: j */
    public boolean m2965j(int[] iArr) {
        if (m2964i()) {
            ColorStateList colorStateList = this.f3131b;
            int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
            if (colorForState != this.f3132c) {
                this.f3132c = colorForState;
                return true;
            }
        }
        return false;
    }

    /* renamed from: k */
    public void m2966k(int i6) {
        this.f3132c = i6;
    }

    /* renamed from: l */
    public boolean m2967l() {
        return m2963h() || this.f3132c != 0;
    }
}
