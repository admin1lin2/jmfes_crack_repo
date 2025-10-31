package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import androidx.core.content.C0502a;
import androidx.core.graphics.drawable.C0537a;
import androidx.vectordrawable.graphics.drawable.C1240e;
import androidx.vectordrawable.graphics.drawable.C1245j;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p029e.C2397a;
import p036f.C2430c;
import p036f.C2431d;
import p071k.C2610d;
import p071k.C2611e;
import p071k.C2613g;
import p071k.C2614h;

/* renamed from: androidx.appcompat.widget.c2 */
/* loaded from: classes.dex */
public final class C0272c2 {

    /* renamed from: i */
    private static C0272c2 f1357i;

    /* renamed from: a */
    private WeakHashMap<Context, C2614h<ColorStateList>> f1359a;

    /* renamed from: b */
    private C2613g<String, e> f1360b;

    /* renamed from: c */
    private C2614h<String> f1361c;

    /* renamed from: d */
    private final WeakHashMap<Context, C2610d<WeakReference<Drawable.ConstantState>>> f1362d = new WeakHashMap<>(0);

    /* renamed from: e */
    private TypedValue f1363e;

    /* renamed from: f */
    private boolean f1364f;

    /* renamed from: g */
    private f f1365g;

    /* renamed from: h */
    private static final PorterDuff.Mode f1356h = PorterDuff.Mode.SRC_IN;

    /* renamed from: j */
    private static final c f1358j = new c(6);

    /* renamed from: androidx.appcompat.widget.c2$a */
    static class a implements e {
        a() {
        }

        @Override // androidx.appcompat.widget.C0272c2.e
        /* renamed from: a */
        public Drawable mo1161a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            try {
                return C2397a.m13035m(context, context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception e6) {
                Log.e("AsldcInflateDelegate", "Exception while inflating <animated-selector>", e6);
                return null;
            }
        }
    }

    /* renamed from: androidx.appcompat.widget.c2$b */
    private static class b implements e {
        b() {
        }

        @Override // androidx.appcompat.widget.C0272c2.e
        /* renamed from: a */
        public Drawable mo1161a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            try {
                return C1240e.m7034b(context, context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception e6) {
                Log.e("AvdcInflateDelegate", "Exception while inflating <animated-vector>", e6);
                return null;
            }
        }
    }

    /* renamed from: androidx.appcompat.widget.c2$c */
    private static class c extends C2611e<Integer, PorterDuffColorFilter> {
        public c(int i6) {
            super(i6);
        }

        /* renamed from: h */
        private static int m1162h(int i6, PorterDuff.Mode mode) {
            return ((i6 + 31) * 31) + mode.hashCode();
        }

        /* renamed from: i */
        PorterDuffColorFilter m1163i(int i6, PorterDuff.Mode mode) {
            return m13859c(Integer.valueOf(m1162h(i6, mode)));
        }

        /* renamed from: j */
        PorterDuffColorFilter m1164j(int i6, PorterDuff.Mode mode, PorterDuffColorFilter porterDuffColorFilter) {
            return m13860d(Integer.valueOf(m1162h(i6, mode)), porterDuffColorFilter);
        }
    }

    /* renamed from: androidx.appcompat.widget.c2$d */
    static class d implements e {
        d() {
        }

        @Override // androidx.appcompat.widget.C0272c2.e
        /* renamed from: a */
        public Drawable mo1161a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            String classAttribute = attributeSet.getClassAttribute();
            if (classAttribute != null) {
                try {
                    Drawable drawable = (Drawable) d.class.getClassLoader().loadClass(classAttribute).asSubclass(Drawable.class).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                    C2430c.m13222c(drawable, context.getResources(), xmlPullParser, attributeSet, theme);
                    return drawable;
                } catch (Exception e6) {
                    Log.e("DrawableDelegate", "Exception while inflating <drawable>", e6);
                }
            }
            return null;
        }
    }

    /* renamed from: androidx.appcompat.widget.c2$e */
    private interface e {
        /* renamed from: a */
        Drawable mo1161a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme);
    }

    /* renamed from: androidx.appcompat.widget.c2$f */
    public interface f {
        /* renamed from: a */
        boolean mo1165a(Context context, int i6, Drawable drawable);

        /* renamed from: b */
        PorterDuff.Mode mo1166b(int i6);

        /* renamed from: c */
        Drawable mo1167c(C0272c2 c0272c2, Context context, int i6);

        /* renamed from: d */
        ColorStateList mo1168d(Context context, int i6);

        /* renamed from: e */
        boolean mo1169e(Context context, int i6, Drawable drawable);
    }

    /* renamed from: androidx.appcompat.widget.c2$g */
    private static class g implements e {
        g() {
        }

        @Override // androidx.appcompat.widget.C0272c2.e
        /* renamed from: a */
        public Drawable mo1161a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            try {
                return C1245j.m7066c(context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception e6) {
                Log.e("VdcInflateDelegate", "Exception while inflating <vector>", e6);
                return null;
            }
        }
    }

    /* renamed from: a */
    private void m1137a(String str, e eVar) {
        if (this.f1360b == null) {
            this.f1360b = new C2613g<>();
        }
        this.f1360b.put(str, eVar);
    }

    /* renamed from: b */
    private synchronized boolean m1138b(Context context, long j6, Drawable drawable) {
        Drawable.ConstantState constantState = drawable.getConstantState();
        if (constantState == null) {
            return false;
        }
        C2610d<WeakReference<Drawable.ConstantState>> c2610d = this.f1362d.get(context);
        if (c2610d == null) {
            c2610d = new C2610d<>();
            this.f1362d.put(context, c2610d);
        }
        c2610d.m13851j(j6, new WeakReference<>(constantState));
        return true;
    }

    /* renamed from: c */
    private void m1139c(Context context, int i6, ColorStateList colorStateList) {
        if (this.f1359a == null) {
            this.f1359a = new WeakHashMap<>();
        }
        C2614h<ColorStateList> c2614h = this.f1359a.get(context);
        if (c2614h == null) {
            c2614h = new C2614h<>();
            this.f1359a.put(context, c2614h);
        }
        c2614h.m13888a(i6, colorStateList);
    }

    /* renamed from: d */
    private void m1140d(Context context) {
        if (this.f1364f) {
            return;
        }
        this.f1364f = true;
        Drawable m1153j = m1153j(context, C2431d.abc_vector_test);
        if (m1153j == null || !m1149q(m1153j)) {
            this.f1364f = false;
            throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
        }
    }

    /* renamed from: e */
    private static long m1141e(TypedValue typedValue) {
        return (typedValue.assetCookie << 32) | typedValue.data;
    }

    /* renamed from: f */
    private Drawable m1142f(Context context, int i6) {
        if (this.f1363e == null) {
            this.f1363e = new TypedValue();
        }
        TypedValue typedValue = this.f1363e;
        context.getResources().getValue(i6, typedValue, true);
        long m1141e = m1141e(typedValue);
        Drawable m1145i = m1145i(context, m1141e);
        if (m1145i != null) {
            return m1145i;
        }
        f fVar = this.f1365g;
        Drawable mo1167c = fVar == null ? null : fVar.mo1167c(this, context, i6);
        if (mo1167c != null) {
            mo1167c.setChangingConfigurations(typedValue.changingConfigurations);
            m1138b(context, m1141e, mo1167c);
        }
        return mo1167c;
    }

    /* renamed from: g */
    private static PorterDuffColorFilter m1143g(ColorStateList colorStateList, PorterDuff.Mode mode, int[] iArr) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return m1146l(colorStateList.getColorForState(iArr, 0), mode);
    }

    /* renamed from: h */
    public static synchronized C0272c2 m1144h() {
        C0272c2 c0272c2;
        synchronized (C0272c2.class) {
            if (f1357i == null) {
                C0272c2 c0272c22 = new C0272c2();
                f1357i = c0272c22;
                m1148p(c0272c22);
            }
            c0272c2 = f1357i;
        }
        return c0272c2;
    }

    /* renamed from: i */
    private synchronized Drawable m1145i(Context context, long j6) {
        C2610d<WeakReference<Drawable.ConstantState>> c2610d = this.f1362d.get(context);
        if (c2610d == null) {
            return null;
        }
        WeakReference<Drawable.ConstantState> m13847e = c2610d.m13847e(j6);
        if (m13847e != null) {
            Drawable.ConstantState constantState = m13847e.get();
            if (constantState != null) {
                return constantState.newDrawable(context.getResources());
            }
            c2610d.m13852k(j6);
        }
        return null;
    }

    /* renamed from: l */
    public static synchronized PorterDuffColorFilter m1146l(int i6, PorterDuff.Mode mode) {
        PorterDuffColorFilter m1163i;
        synchronized (C0272c2.class) {
            c cVar = f1358j;
            m1163i = cVar.m1163i(i6, mode);
            if (m1163i == null) {
                m1163i = new PorterDuffColorFilter(i6, mode);
                cVar.m1164j(i6, mode, m1163i);
            }
        }
        return m1163i;
    }

    /* renamed from: n */
    private ColorStateList m1147n(Context context, int i6) {
        C2614h<ColorStateList> c2614h;
        WeakHashMap<Context, C2614h<ColorStateList>> weakHashMap = this.f1359a;
        if (weakHashMap == null || (c2614h = weakHashMap.get(context)) == null) {
            return null;
        }
        return c2614h.m13892g(i6);
    }

    /* renamed from: p */
    private static void m1148p(C0272c2 c0272c2) {
        if (Build.VERSION.SDK_INT < 24) {
            c0272c2.m1137a("vector", new g());
            c0272c2.m1137a("animated-vector", new b());
            c0272c2.m1137a("animated-selector", new a());
            c0272c2.m1137a("drawable", new d());
        }
    }

    /* renamed from: q */
    private static boolean m1149q(Drawable drawable) {
        return (drawable instanceof C1245j) || "android.graphics.drawable.VectorDrawable".equals(drawable.getClass().getName());
    }

    /* renamed from: r */
    private Drawable m1150r(Context context, int i6) {
        int next;
        C2613g<String, e> c2613g = this.f1360b;
        if (c2613g == null || c2613g.isEmpty()) {
            return null;
        }
        C2614h<String> c2614h = this.f1361c;
        if (c2614h != null) {
            String m13892g = c2614h.m13892g(i6);
            if ("appcompat_skip_skip".equals(m13892g) || (m13892g != null && this.f1360b.get(m13892g) == null)) {
                return null;
            }
        } else {
            this.f1361c = new C2614h<>();
        }
        if (this.f1363e == null) {
            this.f1363e = new TypedValue();
        }
        TypedValue typedValue = this.f1363e;
        Resources resources = context.getResources();
        resources.getValue(i6, typedValue, true);
        long m1141e = m1141e(typedValue);
        Drawable m1145i = m1145i(context, m1141e);
        if (m1145i != null) {
            return m1145i;
        }
        CharSequence charSequence = typedValue.string;
        if (charSequence != null && charSequence.toString().endsWith(".xml")) {
            try {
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
                this.f1361c.m13888a(i6, name);
                e eVar = this.f1360b.get(name);
                if (eVar != null) {
                    m1145i = eVar.mo1161a(context, xml, asAttributeSet, context.getTheme());
                }
                if (m1145i != null) {
                    m1145i.setChangingConfigurations(typedValue.changingConfigurations);
                    m1138b(context, m1141e, m1145i);
                }
            } catch (Exception e6) {
                Log.e("ResourceManagerInternal", "Exception while inflating drawable", e6);
            }
        }
        if (m1145i == null) {
            this.f1361c.m13888a(i6, "appcompat_skip_skip");
        }
        return m1145i;
    }

    /* renamed from: v */
    private Drawable m1151v(Context context, int i6, boolean z5, Drawable drawable) {
        ColorStateList m1155m = m1155m(context, i6);
        if (m1155m == null) {
            f fVar = this.f1365g;
            if ((fVar == null || !fVar.mo1169e(context, i6, drawable)) && !m1160x(context, i6, drawable) && z5) {
                return null;
            }
            return drawable;
        }
        if (C0327q1.m1416a(drawable)) {
            drawable = drawable.mutate();
        }
        Drawable m3114r = C0537a.m3114r(drawable);
        C0537a.m3111o(m3114r, m1155m);
        PorterDuff.Mode m1156o = m1156o(i6);
        if (m1156o == null) {
            return m3114r;
        }
        C0537a.m3112p(m3114r, m1156o);
        return m3114r;
    }

    /* renamed from: w */
    static void m1152w(Drawable drawable, C0304k2 c0304k2, int[] iArr) {
        int[] state = drawable.getState();
        if (C0327q1.m1416a(drawable)) {
            if (!(drawable.mutate() == drawable)) {
                Log.d("ResourceManagerInternal", "Mutated drawable is not the same instance as the input.");
                return;
            }
        }
        if ((drawable instanceof LayerDrawable) && drawable.isStateful()) {
            drawable.setState(new int[0]);
            drawable.setState(state);
        }
        boolean z5 = c0304k2.f1456d;
        if (z5 || c0304k2.f1455c) {
            drawable.setColorFilter(m1143g(z5 ? c0304k2.f1453a : null, c0304k2.f1455c ? c0304k2.f1454b : f1356h, iArr));
        } else {
            drawable.clearColorFilter();
        }
        if (Build.VERSION.SDK_INT <= 23) {
            drawable.invalidateSelf();
        }
    }

    /* renamed from: j */
    public synchronized Drawable m1153j(Context context, int i6) {
        return m1154k(context, i6, false);
    }

    /* renamed from: k */
    synchronized Drawable m1154k(Context context, int i6, boolean z5) {
        Drawable m1150r;
        m1140d(context);
        m1150r = m1150r(context, i6);
        if (m1150r == null) {
            m1150r = m1142f(context, i6);
        }
        if (m1150r == null) {
            m1150r = C0502a.m2899d(context, i6);
        }
        if (m1150r != null) {
            m1150r = m1151v(context, i6, z5, m1150r);
        }
        if (m1150r != null) {
            C0327q1.m1417b(m1150r);
        }
        return m1150r;
    }

    /* renamed from: m */
    synchronized ColorStateList m1155m(Context context, int i6) {
        ColorStateList m1147n;
        m1147n = m1147n(context, i6);
        if (m1147n == null) {
            f fVar = this.f1365g;
            m1147n = fVar == null ? null : fVar.mo1168d(context, i6);
            if (m1147n != null) {
                m1139c(context, i6, m1147n);
            }
        }
        return m1147n;
    }

    /* renamed from: o */
    PorterDuff.Mode m1156o(int i6) {
        f fVar = this.f1365g;
        if (fVar == null) {
            return null;
        }
        return fVar.mo1166b(i6);
    }

    /* renamed from: s */
    public synchronized void m1157s(Context context) {
        C2610d<WeakReference<Drawable.ConstantState>> c2610d = this.f1362d.get(context);
        if (c2610d != null) {
            c2610d.m13845b();
        }
    }

    /* renamed from: t */
    synchronized Drawable m1158t(Context context, C0348v2 c0348v2, int i6) {
        Drawable m1150r = m1150r(context, i6);
        if (m1150r == null) {
            m1150r = c0348v2.m1183a(i6);
        }
        if (m1150r == null) {
            return null;
        }
        return m1151v(context, i6, false, m1150r);
    }

    /* renamed from: u */
    public synchronized void m1159u(f fVar) {
        this.f1365g = fVar;
    }

    /* renamed from: x */
    boolean m1160x(Context context, int i6, Drawable drawable) {
        f fVar = this.f1365g;
        return fVar != null && fVar.mo1165a(context, i6, drawable);
    }
}
