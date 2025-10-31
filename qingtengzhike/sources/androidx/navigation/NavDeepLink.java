package androidx.navigation;

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.C2641b;
import kotlin.collections.C2662m;
import kotlin.collections.C2667r;
import kotlin.collections.C2670u;
import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;
import kotlin.text.C2749s;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;
import p041f4.InterfaceC2445d;
import p097n4.InterfaceC3020a;

/* loaded from: classes.dex */
public final class NavDeepLink {

    /* renamed from: m */
    private static final C1048b f4574m = new C1048b(null);

    /* renamed from: n */
    @Deprecated
    private static final Pattern f4575n = Pattern.compile("^[a-zA-Z]+[+\\w\\-.]*:");

    /* renamed from: a */
    private final String f4576a;

    /* renamed from: b */
    private final String f4577b;

    /* renamed from: c */
    private final String f4578c;

    /* renamed from: d */
    private final List<String> f4579d = new ArrayList();

    /* renamed from: e */
    private final Map<String, C1050d> f4580e = new LinkedHashMap();

    /* renamed from: f */
    private String f4581f;

    /* renamed from: g */
    private final InterfaceC2445d f4582g;

    /* renamed from: h */
    private boolean f4583h;

    /* renamed from: i */
    private boolean f4584i;

    /* renamed from: j */
    private String f4585j;

    /* renamed from: k */
    private final InterfaceC2445d f4586k;

    /* renamed from: l */
    private boolean f4587l;

    /* renamed from: androidx.navigation.NavDeepLink$a */
    public static final class C1047a {

        /* renamed from: d */
        public static final a f4588d = new a(null);

        /* renamed from: a */
        private String f4589a;

        /* renamed from: b */
        private String f4590b;

        /* renamed from: c */
        private String f4591c;

        /* renamed from: androidx.navigation.NavDeepLink$a$a */
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(C2704f c2704f) {
                this();
            }
        }

        /* renamed from: a */
        public final NavDeepLink m5552a() {
            return new NavDeepLink(this.f4589a, this.f4590b, this.f4591c);
        }

        /* renamed from: b */
        public final C1047a m5553b(String action) {
            C2706h.m14205f(action, "action");
            if (!(action.length() > 0)) {
                throw new IllegalArgumentException("The NavDeepLink cannot have an empty action.".toString());
            }
            this.f4590b = action;
            return this;
        }

        /* renamed from: c */
        public final C1047a m5554c(String mimeType) {
            C2706h.m14205f(mimeType, "mimeType");
            this.f4591c = mimeType;
            return this;
        }

        /* renamed from: d */
        public final C1047a m5555d(String uriPattern) {
            C2706h.m14205f(uriPattern, "uriPattern");
            this.f4589a = uriPattern;
            return this;
        }
    }

    /* renamed from: androidx.navigation.NavDeepLink$b */
    private static final class C1048b {
        private C1048b() {
        }

        public /* synthetic */ C1048b(C2704f c2704f) {
            this();
        }
    }

    /* renamed from: androidx.navigation.NavDeepLink$c */
    private static final class C1049c implements Comparable<C1049c> {

        /* renamed from: c */
        private String f4592c;

        /* renamed from: f */
        private String f4593f;

        public C1049c(String mimeType) {
            List m14091f;
            C2706h.m14205f(mimeType, "mimeType");
            List<String> split = new Regex("/").split(mimeType, 0);
            if (!split.isEmpty()) {
                ListIterator<String> listIterator = split.listIterator(split.size());
                while (listIterator.hasPrevious()) {
                    if (!(listIterator.previous().length() == 0)) {
                        m14091f = C2670u.m14131U(split, listIterator.nextIndex() + 1);
                        break;
                    }
                }
            }
            m14091f = C2662m.m14091f();
            this.f4592c = (String) m14091f.get(0);
            this.f4593f = (String) m14091f.get(1);
        }

        @Override // java.lang.Comparable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(C1049c other) {
            C2706h.m14205f(other, "other");
            int i6 = C2706h.m14200a(this.f4592c, other.f4592c) ? 2 : 0;
            return C2706h.m14200a(this.f4593f, other.f4593f) ? i6 + 1 : i6;
        }

        /* renamed from: b */
        public final String m5557b() {
            return this.f4593f;
        }

        /* renamed from: c */
        public final String m5558c() {
            return this.f4592c;
        }
    }

    /* renamed from: androidx.navigation.NavDeepLink$d */
    private static final class C1050d {

        /* renamed from: a */
        private String f4594a;

        /* renamed from: b */
        private final List<String> f4595b = new ArrayList();

        /* renamed from: a */
        public final void m5559a(String name) {
            C2706h.m14205f(name, "name");
            this.f4595b.add(name);
        }

        /* renamed from: b */
        public final String m5560b(int i6) {
            return this.f4595b.get(i6);
        }

        /* renamed from: c */
        public final List<String> m5561c() {
            return this.f4595b;
        }

        /* renamed from: d */
        public final String m5562d() {
            return this.f4594a;
        }

        /* renamed from: e */
        public final void m5563e(String str) {
            this.f4594a = str;
        }

        /* renamed from: f */
        public final int m5564f() {
            return this.f4595b.size();
        }
    }

    public NavDeepLink(String str, String str2, String str3) {
        InterfaceC2445d m13972a;
        InterfaceC2445d m13972a2;
        String m14444y;
        String m14444y2;
        String m14444y3;
        this.f4576a = str;
        this.f4577b = str2;
        this.f4578c = str3;
        m13972a = C2641b.m13972a(new InterfaceC3020a<Pattern>() { // from class: androidx.navigation.NavDeepLink$pattern$2
            {
                super(0);
            }

            @Override // p097n4.InterfaceC3020a
            public final Pattern invoke() {
                String str4;
                str4 = NavDeepLink.this.f4581f;
                if (str4 != null) {
                    return Pattern.compile(str4, 2);
                }
                return null;
            }
        });
        this.f4582g = m13972a;
        m13972a2 = C2641b.m13972a(new InterfaceC3020a<Pattern>() { // from class: androidx.navigation.NavDeepLink$mimeTypePattern$2
            {
                super(0);
            }

            @Override // p097n4.InterfaceC3020a
            public final Pattern invoke() {
                String str4;
                str4 = NavDeepLink.this.f4585j;
                if (str4 != null) {
                    return Pattern.compile(str4);
                }
                return null;
            }
        });
        this.f4586k = m13972a2;
        if (str != null) {
            Uri parse = Uri.parse(str);
            this.f4583h = parse.getQuery() != null;
            StringBuilder sb = new StringBuilder("^");
            if (!f4575n.matcher(str).find()) {
                sb.append("http[s]?://");
            }
            Pattern fillInPattern = Pattern.compile("\\{(.+?)\\}");
            if (this.f4583h) {
                Matcher matcher = Pattern.compile("(\\?)").matcher(str);
                if (matcher.find()) {
                    String substring = str.substring(0, matcher.start());
                    C2706h.m14204e(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                    C2706h.m14204e(fillInPattern, "fillInPattern");
                    this.f4587l = m5541c(substring, sb, fillInPattern);
                }
                for (String paramName : parse.getQueryParameterNames()) {
                    StringBuilder sb2 = new StringBuilder();
                    String queryParam = parse.getQueryParameter(paramName);
                    if (queryParam == null) {
                        this.f4584i = true;
                        queryParam = paramName;
                    }
                    Matcher matcher2 = fillInPattern.matcher(queryParam);
                    C1050d c1050d = new C1050d();
                    int i6 = 0;
                    while (matcher2.find()) {
                        String group = matcher2.group(1);
                        if (group == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                        }
                        c1050d.m5559a(group);
                        C2706h.m14204e(queryParam, "queryParam");
                        String substring2 = queryParam.substring(i6, matcher2.start());
                        C2706h.m14204e(substring2, "this as java.lang.String…ing(startIndex, endIndex)");
                        sb2.append(Pattern.quote(substring2));
                        sb2.append("(.+?)?");
                        i6 = matcher2.end();
                    }
                    if (i6 < queryParam.length()) {
                        C2706h.m14204e(queryParam, "queryParam");
                        String substring3 = queryParam.substring(i6);
                        C2706h.m14204e(substring3, "this as java.lang.String).substring(startIndex)");
                        sb2.append(Pattern.quote(substring3));
                    }
                    String sb3 = sb2.toString();
                    C2706h.m14204e(sb3, "argRegex.toString()");
                    m14444y3 = C2749s.m14444y(sb3, ".*", "\\E.*\\Q", false, 4, null);
                    c1050d.m5563e(m14444y3);
                    Map<String, C1050d> map = this.f4580e;
                    C2706h.m14204e(paramName, "paramName");
                    map.put(paramName, c1050d);
                }
            } else {
                C2706h.m14204e(fillInPattern, "fillInPattern");
                this.f4587l = m5541c(str, sb, fillInPattern);
            }
            String sb4 = sb.toString();
            C2706h.m14204e(sb4, "uriRegex.toString()");
            m14444y2 = C2749s.m14444y(sb4, ".*", "\\E.*\\Q", false, 4, null);
            this.f4581f = m14444y2;
        }
        if (this.f4578c != null) {
            if (!Pattern.compile("^[\\s\\S]+/[\\s\\S]+$").matcher(this.f4578c).matches()) {
                throw new IllegalArgumentException(("The given mimeType " + this.f4578c + " does not match to required \"type/subtype\" format").toString());
            }
            C1049c c1049c = new C1049c(this.f4578c);
            m14444y = C2749s.m14444y("^(" + c1049c.m5558c() + "|[*]+)/(" + c1049c.m5557b() + "|[*]+)$", "*|[*]", "[\\s\\S]", false, 4, null);
            this.f4585j = m14444y;
        }
    }

    /* renamed from: c */
    private final boolean m5541c(String str, StringBuilder sb, Pattern pattern) {
        boolean m14322H;
        Matcher matcher = pattern.matcher(str);
        m14322H = StringsKt__StringsKt.m14322H(str, ".*", false, 2, null);
        boolean z5 = !m14322H;
        int i6 = 0;
        while (matcher.find()) {
            String group = matcher.group(1);
            if (group == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
            }
            this.f4579d.add(group);
            String substring = str.substring(i6, matcher.start());
            C2706h.m14204e(substring, "this as java.lang.String…ing(startIndex, endIndex)");
            sb.append(Pattern.quote(substring));
            sb.append("([^/]+?)");
            i6 = matcher.end();
            z5 = false;
        }
        if (i6 < str.length()) {
            String substring2 = str.substring(i6);
            C2706h.m14204e(substring2, "this as java.lang.String).substring(startIndex)");
            sb.append(Pattern.quote(substring2));
        }
        sb.append("($|(\\?(.)*)|(\\#(.)*))");
        return z5;
    }

    /* renamed from: i */
    private final Pattern m5542i() {
        return (Pattern) this.f4586k.getValue();
    }

    /* renamed from: j */
    private final Pattern m5543j() {
        return (Pattern) this.f4582g.getValue();
    }

    /* renamed from: m */
    private final boolean m5544m(Bundle bundle, String str, String str2, C1058d c1058d) {
        if (c1058d != null) {
            c1058d.m5628a().m5687d(bundle, str, str2);
            return false;
        }
        bundle.putString(str, str2);
        return false;
    }

    /* renamed from: d */
    public final String m5545d() {
        return this.f4577b;
    }

    /* renamed from: e */
    public final List<String> m5546e() {
        List<String> m14126P;
        List<String> list = this.f4579d;
        Collection<C1050d> values = this.f4580e.values();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = values.iterator();
        while (it.hasNext()) {
            C2667r.m14103r(arrayList, ((C1050d) it.next()).m5561c());
        }
        m14126P = C2670u.m14126P(list, arrayList);
        return m14126P;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof NavDeepLink)) {
            return false;
        }
        NavDeepLink navDeepLink = (NavDeepLink) obj;
        return C2706h.m14200a(this.f4576a, navDeepLink.f4576a) && C2706h.m14200a(this.f4577b, navDeepLink.f4577b) && C2706h.m14200a(this.f4578c, navDeepLink.f4578c);
    }

    /* renamed from: f */
    public final Bundle m5547f(Uri deepLink, Map<String, C1058d> arguments) {
        Matcher matcher;
        String str;
        String m14360t0;
        C2706h.m14205f(deepLink, "deepLink");
        C2706h.m14205f(arguments, "arguments");
        Pattern m5543j = m5543j();
        Matcher matcher2 = m5543j != null ? m5543j.matcher(deepLink.toString()) : null;
        if (matcher2 == null || !matcher2.matches()) {
            return null;
        }
        Bundle bundle = new Bundle();
        int size = this.f4579d.size();
        int i6 = 0;
        while (i6 < size) {
            String str2 = this.f4579d.get(i6);
            i6++;
            String value = Uri.decode(matcher2.group(i6));
            C1058d c1058d = arguments.get(str2);
            try {
                C2706h.m14204e(value, "value");
            } catch (IllegalArgumentException unused) {
            }
            if (m5544m(bundle, str2, value, c1058d)) {
                return null;
            }
        }
        if (this.f4583h) {
            for (String str3 : this.f4580e.keySet()) {
                C1050d c1050d = this.f4580e.get(str3);
                String queryParameter = deepLink.getQueryParameter(str3);
                if (this.f4584i) {
                    String uri = deepLink.toString();
                    C2706h.m14204e(uri, "deepLink.toString()");
                    m14360t0 = StringsKt__StringsKt.m14360t0(uri, '?', null, 2, null);
                    if (!C2706h.m14200a(m14360t0, uri)) {
                        queryParameter = m14360t0;
                    }
                }
                if (queryParameter != null) {
                    C2706h.m14202c(c1050d);
                    matcher = Pattern.compile(c1050d.m5562d(), 32).matcher(queryParameter);
                    if (!matcher.matches()) {
                        return null;
                    }
                } else {
                    matcher = null;
                }
                Bundle bundle2 = new Bundle();
                try {
                    C2706h.m14202c(c1050d);
                    int m5564f = c1050d.m5564f();
                    for (int i7 = 0; i7 < m5564f; i7++) {
                        if (matcher != null) {
                            str = matcher.group(i7 + 1);
                            if (str == null) {
                                str = "";
                            }
                        } else {
                            str = null;
                        }
                        String m5560b = c1050d.m5560b(i7);
                        C1058d c1058d2 = arguments.get(m5560b);
                        if (str != null) {
                            if (!C2706h.m14200a(str, '{' + m5560b + '}') && m5544m(bundle2, m5560b, str, c1058d2)) {
                                return null;
                            }
                        }
                    }
                    bundle.putAll(bundle2);
                } catch (IllegalArgumentException unused2) {
                }
            }
        }
        for (Map.Entry<String, C1058d> entry : arguments.entrySet()) {
            String key = entry.getKey();
            C1058d value2 = entry.getValue();
            if (((value2 == null || value2.m5630c() || value2.m5629b()) ? false : true) && !bundle.containsKey(key)) {
                return null;
            }
        }
        return bundle;
    }

    /* renamed from: g */
    public final String m5548g() {
        return this.f4578c;
    }

    /* renamed from: h */
    public final int m5549h(String mimeType) {
        C2706h.m14205f(mimeType, "mimeType");
        if (this.f4578c != null) {
            Pattern m5542i = m5542i();
            C2706h.m14202c(m5542i);
            if (m5542i.matcher(mimeType).matches()) {
                return new C1049c(this.f4578c).compareTo(new C1049c(mimeType));
            }
        }
        return -1;
    }

    public int hashCode() {
        String str = this.f4576a;
        int hashCode = ((str != null ? str.hashCode() : 0) + 0) * 31;
        String str2 = this.f4577b;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f4578c;
        return hashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    /* renamed from: k */
    public final String m5550k() {
        return this.f4576a;
    }

    /* renamed from: l */
    public final boolean m5551l() {
        return this.f4587l;
    }
}
