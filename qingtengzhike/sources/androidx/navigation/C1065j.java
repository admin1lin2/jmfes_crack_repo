package androidx.navigation;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.util.Xml;
import androidx.navigation.C1058d;
import androidx.navigation.C1066k;
import androidx.navigation.NavDeepLink;
import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;
import kotlin.text.C2749s;
import org.xmlpull.v1.XmlPullParserException;
import p041f4.C2449h;
import p086m0.C2959a;

/* renamed from: androidx.navigation.j */
/* loaded from: classes.dex */
public final class C1065j {

    /* renamed from: c */
    public static final a f4652c = new a(null);

    /* renamed from: d */
    private static final ThreadLocal<TypedValue> f4653d = new ThreadLocal<>();

    /* renamed from: a */
    private final Context f4654a;

    /* renamed from: b */
    private final C1071p f4655b;

    /* renamed from: androidx.navigation.j$a */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(C2704f c2704f) {
            this();
        }

        /* renamed from: a */
        public final AbstractC1069n<?> m5657a(TypedValue value, AbstractC1069n<?> abstractC1069n, AbstractC1069n<?> expectedNavType, String str, String foundType) {
            C2706h.m14205f(value, "value");
            C2706h.m14205f(expectedNavType, "expectedNavType");
            C2706h.m14205f(foundType, "foundType");
            if (abstractC1069n == null || abstractC1069n == expectedNavType) {
                return abstractC1069n == null ? expectedNavType : abstractC1069n;
            }
            throw new XmlPullParserException("Type is " + str + " but found " + foundType + ": " + value.data);
        }
    }

    public C1065j(Context context, C1071p navigatorProvider) {
        C2706h.m14205f(context, "context");
        C2706h.m14205f(navigatorProvider, "navigatorProvider");
        this.f4654a = context;
        this.f4655b = navigatorProvider;
    }

    /* renamed from: a */
    private final NavDestination m5650a(Resources resources, XmlResourceParser xmlResourceParser, AttributeSet attributeSet, int i6) {
        int depth;
        C1071p c1071p = this.f4655b;
        String name = xmlResourceParser.getName();
        C2706h.m14204e(name, "parser.name");
        NavDestination mo5429a = c1071p.m5739d(name).mo5429a();
        mo5429a.mo5438p(this.f4654a, attributeSet);
        int depth2 = xmlResourceParser.getDepth() + 1;
        while (true) {
            int next = xmlResourceParser.next();
            if (next == 1 || ((depth = xmlResourceParser.getDepth()) < depth2 && next == 3)) {
                break;
            }
            if (next == 2 && depth <= depth2) {
                String name2 = xmlResourceParser.getName();
                if (C2706h.m14200a("argument", name2)) {
                    m5654f(resources, mo5429a, attributeSet, i6);
                } else if (C2706h.m14200a("deepLink", name2)) {
                    m5655g(resources, mo5429a, attributeSet);
                } else if (C2706h.m14200a("action", name2)) {
                    m5651c(resources, mo5429a, attributeSet, xmlResourceParser, i6);
                } else if (C2706h.m14200a("include", name2) && (mo5429a instanceof NavGraph)) {
                    TypedArray obtainAttributes = resources.obtainAttributes(attributeSet, C1075t.NavInclude);
                    C2706h.m14204e(obtainAttributes, "res.obtainAttributes(att…n.R.styleable.NavInclude)");
                    ((NavGraph) mo5429a).m5596v(m5656b(obtainAttributes.getResourceId(C1075t.NavInclude_graph, 0)));
                    C2449h c2449h = C2449h.f11828a;
                    obtainAttributes.recycle();
                } else if (mo5429a instanceof NavGraph) {
                    ((NavGraph) mo5429a).m5596v(m5650a(resources, xmlResourceParser, attributeSet, i6));
                }
            }
        }
        return mo5429a;
    }

    /* renamed from: c */
    private final void m5651c(Resources resources, NavDestination navDestination, AttributeSet attributeSet, XmlResourceParser xmlResourceParser, int i6) {
        int depth;
        Context context = this.f4654a;
        int[] NavAction = C2959a.NavAction;
        C2706h.m14204e(NavAction, "NavAction");
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, NavAction, 0, 0);
        int resourceId = obtainStyledAttributes.getResourceId(C2959a.NavAction_android_id, 0);
        C1057c c1057c = new C1057c(obtainStyledAttributes.getResourceId(C2959a.NavAction_destination, 0), null, null, 6, null);
        C1066k.a aVar = new C1066k.a();
        aVar.m5671d(obtainStyledAttributes.getBoolean(C2959a.NavAction_launchSingleTop, false));
        aVar.m5676j(obtainStyledAttributes.getBoolean(C2959a.NavAction_restoreState, false));
        aVar.m5674g(obtainStyledAttributes.getResourceId(C2959a.NavAction_popUpTo, -1), obtainStyledAttributes.getBoolean(C2959a.NavAction_popUpToInclusive, false), obtainStyledAttributes.getBoolean(C2959a.NavAction_popUpToSaveState, false));
        aVar.m5669b(obtainStyledAttributes.getResourceId(C2959a.NavAction_enterAnim, -1));
        aVar.m5670c(obtainStyledAttributes.getResourceId(C2959a.NavAction_exitAnim, -1));
        aVar.m5672e(obtainStyledAttributes.getResourceId(C2959a.NavAction_popEnterAnim, -1));
        aVar.m5673f(obtainStyledAttributes.getResourceId(C2959a.NavAction_popExitAnim, -1));
        c1057c.m5627e(aVar.m5668a());
        Bundle bundle = new Bundle();
        int depth2 = xmlResourceParser.getDepth() + 1;
        while (true) {
            int next = xmlResourceParser.next();
            if (next == 1 || ((depth = xmlResourceParser.getDepth()) < depth2 && next == 3)) {
                break;
            }
            if (next == 2 && depth <= depth2 && C2706h.m14200a("argument", xmlResourceParser.getName())) {
                m5653e(resources, bundle, attributeSet, i6);
            }
        }
        if (!bundle.isEmpty()) {
            c1057c.m5626d(bundle);
        }
        navDestination.m5580q(resourceId, c1057c);
        obtainStyledAttributes.recycle();
    }

    /* renamed from: d */
    private final C1058d m5652d(TypedArray typedArray, Resources resources, int i6) {
        float f6;
        int dimension;
        C1058d.a aVar = new C1058d.a();
        int i7 = 0;
        aVar.m5635c(typedArray.getBoolean(C2959a.NavArgument_nullable, false));
        ThreadLocal<TypedValue> threadLocal = f4653d;
        TypedValue typedValue = threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        String string = typedArray.getString(C2959a.NavArgument_argType);
        Object obj = null;
        AbstractC1069n<Object> m5723a = string != null ? AbstractC1069n.f4683c.m5723a(string, resources.getResourcePackageName(i6)) : null;
        int i8 = C2959a.NavArgument_android_defaultValue;
        if (typedArray.getValue(i8, typedValue)) {
            AbstractC1069n<Object> abstractC1069n = AbstractC1069n.f4685e;
            if (m5723a == abstractC1069n) {
                int i9 = typedValue.resourceId;
                if (i9 != 0) {
                    i7 = i9;
                } else if (typedValue.type != 16 || typedValue.data != 0) {
                    throw new XmlPullParserException("unsupported value '" + ((Object) typedValue.string) + "' for " + m5723a.mo5685b() + ". Must be a reference to a resource.");
                }
                obj = Integer.valueOf(i7);
            } else {
                int i10 = typedValue.resourceId;
                if (i10 != 0) {
                    if (m5723a != null) {
                        throw new XmlPullParserException("unsupported value '" + ((Object) typedValue.string) + "' for " + m5723a.mo5685b() + ". You must use a \"" + abstractC1069n.mo5685b() + "\" type to reference other resources.");
                    }
                    m5723a = abstractC1069n;
                    obj = Integer.valueOf(i10);
                } else if (m5723a == AbstractC1069n.f4693m) {
                    obj = typedArray.getString(i8);
                } else {
                    int i11 = typedValue.type;
                    if (i11 != 3) {
                        if (i11 != 4) {
                            if (i11 == 5) {
                                m5723a = f4652c.m5657a(typedValue, m5723a, AbstractC1069n.f4684d, string, "dimension");
                                dimension = (int) typedValue.getDimension(resources.getDisplayMetrics());
                            } else if (i11 == 18) {
                                m5723a = f4652c.m5657a(typedValue, m5723a, AbstractC1069n.f4691k, string, "boolean");
                                obj = Boolean.valueOf(typedValue.data != 0);
                            } else {
                                if (i11 < 16 || i11 > 31) {
                                    throw new XmlPullParserException("unsupported argument type " + typedValue.type);
                                }
                                AbstractC1069n<Object> abstractC1069n2 = AbstractC1069n.f4689i;
                                a aVar2 = f4652c;
                                if (m5723a == abstractC1069n2) {
                                    m5723a = aVar2.m5657a(typedValue, m5723a, abstractC1069n2, string, "float");
                                    f6 = typedValue.data;
                                } else {
                                    m5723a = aVar2.m5657a(typedValue, m5723a, AbstractC1069n.f4684d, string, "integer");
                                    dimension = typedValue.data;
                                }
                            }
                            obj = Integer.valueOf(dimension);
                        } else {
                            m5723a = f4652c.m5657a(typedValue, m5723a, AbstractC1069n.f4689i, string, "float");
                            f6 = typedValue.getFloat();
                        }
                        obj = Float.valueOf(f6);
                    } else {
                        String obj2 = typedValue.string.toString();
                        if (m5723a == null) {
                            m5723a = AbstractC1069n.f4683c.m5724b(obj2);
                        }
                        obj = m5723a.mo5726h(obj2);
                    }
                }
            }
        }
        if (obj != null) {
            aVar.m5634b(obj);
        }
        if (m5723a != null) {
            aVar.m5636d(m5723a);
        }
        return aVar.m5633a();
    }

    /* renamed from: e */
    private final void m5653e(Resources resources, Bundle bundle, AttributeSet attributeSet, int i6) {
        TypedArray obtainAttributes = resources.obtainAttributes(attributeSet, C2959a.NavArgument);
        C2706h.m14204e(obtainAttributes, "res.obtainAttributes(att… R.styleable.NavArgument)");
        String string = obtainAttributes.getString(C2959a.NavArgument_android_name);
        if (string == null) {
            throw new XmlPullParserException("Arguments must have a name");
        }
        C2706h.m14204e(string, "array.getString(R.stylea…uments must have a name\")");
        C1058d m5652d = m5652d(obtainAttributes, resources, i6);
        if (m5652d.m5629b()) {
            m5652d.m5631d(string, bundle);
        }
        C2449h c2449h = C2449h.f11828a;
        obtainAttributes.recycle();
    }

    /* renamed from: f */
    private final void m5654f(Resources resources, NavDestination navDestination, AttributeSet attributeSet, int i6) {
        TypedArray obtainAttributes = resources.obtainAttributes(attributeSet, C2959a.NavArgument);
        C2706h.m14204e(obtainAttributes, "res.obtainAttributes(att… R.styleable.NavArgument)");
        String string = obtainAttributes.getString(C2959a.NavArgument_android_name);
        if (string == null) {
            throw new XmlPullParserException("Arguments must have a name");
        }
        C2706h.m14204e(string, "array.getString(R.stylea…uments must have a name\")");
        navDestination.m5566a(string, m5652d(obtainAttributes, resources, i6));
        C2449h c2449h = C2449h.f11828a;
        obtainAttributes.recycle();
    }

    /* renamed from: g */
    private final void m5655g(Resources resources, NavDestination navDestination, AttributeSet attributeSet) {
        String m14444y;
        String m14444y2;
        String m14444y3;
        TypedArray obtainAttributes = resources.obtainAttributes(attributeSet, C2959a.NavDeepLink);
        C2706h.m14204e(obtainAttributes, "res.obtainAttributes(att… R.styleable.NavDeepLink)");
        String string = obtainAttributes.getString(C2959a.NavDeepLink_uri);
        String string2 = obtainAttributes.getString(C2959a.NavDeepLink_action);
        String string3 = obtainAttributes.getString(C2959a.NavDeepLink_mimeType);
        if (string == null || string.length() == 0) {
            if (string2 == null || string2.length() == 0) {
                if (string3 == null || string3.length() == 0) {
                    throw new XmlPullParserException("Every <deepLink> must include at least one of app:uri, app:action, or app:mimeType");
                }
            }
        }
        NavDeepLink.C1047a c1047a = new NavDeepLink.C1047a();
        if (string != null) {
            String packageName = this.f4654a.getPackageName();
            C2706h.m14204e(packageName, "context.packageName");
            m14444y3 = C2749s.m14444y(string, "${applicationId}", packageName, false, 4, null);
            c1047a.m5555d(m14444y3);
        }
        if (!(string2 == null || string2.length() == 0)) {
            String packageName2 = this.f4654a.getPackageName();
            C2706h.m14204e(packageName2, "context.packageName");
            m14444y2 = C2749s.m14444y(string2, "${applicationId}", packageName2, false, 4, null);
            c1047a.m5553b(m14444y2);
        }
        if (string3 != null) {
            String packageName3 = this.f4654a.getPackageName();
            C2706h.m14204e(packageName3, "context.packageName");
            m14444y = C2749s.m14444y(string3, "${applicationId}", packageName3, false, 4, null);
            c1047a.m5554c(m14444y);
        }
        navDestination.m5567b(c1047a.m5552a());
        C2449h c2449h = C2449h.f11828a;
        obtainAttributes.recycle();
    }

    @SuppressLint({"ResourceType"})
    /* renamed from: b */
    public final NavGraph m5656b(int i6) {
        int next;
        Resources res = this.f4654a.getResources();
        XmlResourceParser xml = res.getXml(i6);
        C2706h.m14204e(xml, "res.getXml(graphResId)");
        AttributeSet attrs = Xml.asAttributeSet(xml);
        do {
            try {
                try {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } catch (Exception e6) {
                    throw new RuntimeException("Exception inflating " + res.getResourceName(i6) + " line " + xml.getLineNumber(), e6);
                }
            } finally {
                xml.close();
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        String name = xml.getName();
        C2706h.m14204e(res, "res");
        C2706h.m14204e(attrs, "attrs");
        NavDestination m5650a = m5650a(res, xml, attrs, i6);
        if (m5650a instanceof NavGraph) {
            return (NavGraph) m5650a;
        }
        throw new IllegalArgumentException(("Root element <" + name + "> did not inflate into a NavGraph").toString());
    }
}
