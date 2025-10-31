package androidx.navigation;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.net.Uri;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import androidx.core.app.C0480g;
import androidx.navigation.Navigator;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;
import kotlin.sequences.InterfaceC2720g;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.text.C2749s;
import p097n4.InterfaceC3031l;
import p124r4.C3308f;

@Navigator.InterfaceC1054b("activity")
/* loaded from: classes.dex */
public class ActivityNavigator extends Navigator<C1035b> {

    /* renamed from: e */
    public static final C1034a f4511e = new C1034a(null);

    /* renamed from: c */
    private final Context f4512c;

    /* renamed from: d */
    private final Activity f4513d;

    /* renamed from: androidx.navigation.ActivityNavigator$a */
    public static final class C1034a {
        private C1034a() {
        }

        public /* synthetic */ C1034a(C2704f c2704f) {
            this();
        }
    }

    /* renamed from: androidx.navigation.ActivityNavigator$b */
    public static class C1035b extends NavDestination {

        /* renamed from: p */
        private Intent f4514p;

        /* renamed from: q */
        private String f4515q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1035b(Navigator<? extends C1035b> activityNavigator) {
            super(activityNavigator);
            C2706h.m14205f(activityNavigator, "activityNavigator");
        }

        /* renamed from: A */
        public final C1035b m5434A(ComponentName componentName) {
            if (this.f4514p == null) {
                this.f4514p = new Intent();
            }
            Intent intent = this.f4514p;
            C2706h.m14202c(intent);
            intent.setComponent(componentName);
            return this;
        }

        /* renamed from: B */
        public final C1035b m5435B(Uri uri) {
            if (this.f4514p == null) {
                this.f4514p = new Intent();
            }
            Intent intent = this.f4514p;
            C2706h.m14202c(intent);
            intent.setData(uri);
            return this;
        }

        /* renamed from: C */
        public final C1035b m5436C(String str) {
            this.f4515q = str;
            return this;
        }

        /* renamed from: D */
        public final C1035b m5437D(String str) {
            if (this.f4514p == null) {
                this.f4514p = new Intent();
            }
            Intent intent = this.f4514p;
            C2706h.m14202c(intent);
            intent.setPackage(str);
            return this;
        }

        @Override // androidx.navigation.NavDestination
        public boolean equals(Object obj) {
            if (obj == null || !(obj instanceof C1035b) || !super.equals(obj)) {
                return false;
            }
            Intent intent = this.f4514p;
            return (intent != null ? intent.filterEquals(((C1035b) obj).f4514p) : ((C1035b) obj).f4514p == null) && C2706h.m14200a(this.f4515q, ((C1035b) obj).f4515q);
        }

        @Override // androidx.navigation.NavDestination
        public int hashCode() {
            int hashCode = super.hashCode() * 31;
            Intent intent = this.f4514p;
            int filterHashCode = (hashCode + (intent != null ? intent.filterHashCode() : 0)) * 31;
            String str = this.f4515q;
            return filterHashCode + (str != null ? str.hashCode() : 0);
        }

        @Override // androidx.navigation.NavDestination
        /* renamed from: p */
        public void mo5438p(Context context, AttributeSet attrs) {
            C2706h.m14205f(context, "context");
            C2706h.m14205f(attrs, "attrs");
            super.mo5438p(context, attrs);
            TypedArray obtainAttributes = context.getResources().obtainAttributes(attrs, C1075t.ActivityNavigator);
            C2706h.m14204e(obtainAttributes, "context.resources.obtain…tyNavigator\n            )");
            String string = obtainAttributes.getString(C1075t.ActivityNavigator_targetPackage);
            if (string != null) {
                String packageName = context.getPackageName();
                C2706h.m14204e(packageName, "context.packageName");
                string = C2749s.m14444y(string, "${applicationId}", packageName, false, 4, null);
            }
            m5437D(string);
            String string2 = obtainAttributes.getString(C1075t.ActivityNavigator_android_name);
            if (string2 != null) {
                if (string2.charAt(0) == '.') {
                    string2 = context.getPackageName() + string2;
                }
                m5434A(new ComponentName(context, string2));
            }
            m5444z(obtainAttributes.getString(C1075t.ActivityNavigator_action));
            String string3 = obtainAttributes.getString(C1075t.ActivityNavigator_data);
            if (string3 != null) {
                m5435B(Uri.parse(string3));
            }
            m5436C(obtainAttributes.getString(C1075t.ActivityNavigator_dataPattern));
            obtainAttributes.recycle();
        }

        @Override // androidx.navigation.NavDestination
        public String toString() {
            String m5440v;
            ComponentName m5441w = m5441w();
            StringBuilder sb = new StringBuilder();
            sb.append(super.toString());
            if (m5441w == null) {
                m5440v = m5440v();
                if (m5440v != null) {
                    sb.append(" action=");
                }
                String sb2 = sb.toString();
                C2706h.m14204e(sb2, "sb.toString()");
                return sb2;
            }
            sb.append(" class=");
            m5440v = m5441w.getClassName();
            sb.append(m5440v);
            String sb22 = sb.toString();
            C2706h.m14204e(sb22, "sb.toString()");
            return sb22;
        }

        @Override // androidx.navigation.NavDestination
        /* renamed from: u */
        public boolean mo5439u() {
            return false;
        }

        /* renamed from: v */
        public final String m5440v() {
            Intent intent = this.f4514p;
            if (intent != null) {
                return intent.getAction();
            }
            return null;
        }

        /* renamed from: w */
        public final ComponentName m5441w() {
            Intent intent = this.f4514p;
            if (intent != null) {
                return intent.getComponent();
            }
            return null;
        }

        /* renamed from: x */
        public final String m5442x() {
            return this.f4515q;
        }

        /* renamed from: y */
        public final Intent m5443y() {
            return this.f4514p;
        }

        /* renamed from: z */
        public final C1035b m5444z(String str) {
            if (this.f4514p == null) {
                this.f4514p = new Intent();
            }
            Intent intent = this.f4514p;
            C2706h.m14202c(intent);
            intent.setAction(str);
            return this;
        }
    }

    /* renamed from: androidx.navigation.ActivityNavigator$c */
    public static final class C1036c implements Navigator.InterfaceC1053a {

        /* renamed from: a */
        private final int f4516a;

        /* renamed from: a */
        public final C0480g m5445a() {
            return null;
        }

        /* renamed from: b */
        public final int m5446b() {
            return this.f4516a;
        }
    }

    public ActivityNavigator(Context context) {
        InterfaceC2720g m14246e;
        Object obj;
        C2706h.m14205f(context, "context");
        this.f4512c = context;
        m14246e = SequencesKt__SequencesKt.m14246e(context, new InterfaceC3031l<Context, Context>() { // from class: androidx.navigation.ActivityNavigator$hostActivity$1
            @Override // p097n4.InterfaceC3031l
            public final Context invoke(Context it) {
                C2706h.m14205f(it, "it");
                if (it instanceof ContextWrapper) {
                    return ((ContextWrapper) it).getBaseContext();
                }
                return null;
            }
        });
        Iterator it = m14246e.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            } else {
                obj = it.next();
                if (((Context) obj) instanceof Activity) {
                    break;
                }
            }
        }
        this.f4513d = (Activity) obj;
    }

    @Override // androidx.navigation.Navigator
    /* renamed from: k */
    public boolean mo5431k() {
        Activity activity = this.f4513d;
        if (activity == null) {
            return false;
        }
        activity.finish();
        return true;
    }

    @Override // androidx.navigation.Navigator
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public C1035b mo5429a() {
        return new C1035b(this);
    }

    @Override // androidx.navigation.Navigator
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public NavDestination mo5430d(C1035b destination, Bundle bundle, C1066k c1066k, Navigator.InterfaceC1053a interfaceC1053a) {
        int m16643b;
        int m16643b2;
        Intent intent;
        int intExtra;
        C2706h.m14205f(destination, "destination");
        if (destination.m5443y() == null) {
            throw new IllegalStateException(("Destination " + destination.m5574j() + " does not have an Intent set.").toString());
        }
        Intent intent2 = new Intent(destination.m5443y());
        if (bundle != null) {
            intent2.putExtras(bundle);
            String m5442x = destination.m5442x();
            if (!(m5442x == null || m5442x.length() == 0)) {
                StringBuffer stringBuffer = new StringBuffer();
                Matcher matcher = Pattern.compile("\\{(.+?)\\}").matcher(m5442x);
                while (matcher.find()) {
                    String group = matcher.group(1);
                    if (!bundle.containsKey(group)) {
                        throw new IllegalArgumentException("Could not find " + group + " in " + bundle + " to fill data pattern " + m5442x);
                    }
                    matcher.appendReplacement(stringBuffer, "");
                    stringBuffer.append(Uri.encode(String.valueOf(bundle.get(group))));
                }
                matcher.appendTail(stringBuffer);
                intent2.setData(Uri.parse(stringBuffer.toString()));
            }
        }
        boolean z5 = interfaceC1053a instanceof C1036c;
        if (z5) {
            intent2.addFlags(((C1036c) interfaceC1053a).m5446b());
        }
        if (this.f4513d == null) {
            intent2.addFlags(268435456);
        }
        if (c1066k != null && c1066k.m5664g()) {
            intent2.addFlags(536870912);
        }
        Activity activity = this.f4513d;
        if (activity != null && (intent = activity.getIntent()) != null && (intExtra = intent.getIntExtra("android-support-navigation:ActivityNavigator:current", 0)) != 0) {
            intent2.putExtra("android-support-navigation:ActivityNavigator:source", intExtra);
        }
        intent2.putExtra("android-support-navigation:ActivityNavigator:current", destination.m5574j());
        Resources resources = this.f4512c.getResources();
        if (c1066k != null) {
            int m5660c = c1066k.m5660c();
            int m5661d = c1066k.m5661d();
            if ((m5660c <= 0 || !C2706h.m14200a(resources.getResourceTypeName(m5660c), "animator")) && (m5661d <= 0 || !C2706h.m14200a(resources.getResourceTypeName(m5661d), "animator"))) {
                intent2.putExtra("android-support-navigation:ActivityNavigator:popEnterAnim", m5660c);
                intent2.putExtra("android-support-navigation:ActivityNavigator:popExitAnim", m5661d);
            } else {
                Log.w("ActivityNavigator", "Activity destinations do not support Animator resource. Ignoring popEnter resource " + resources.getResourceName(m5660c) + " and popExit resource " + resources.getResourceName(m5661d) + " when launching " + destination);
            }
        }
        if (z5) {
            ((C1036c) interfaceC1053a).m5445a();
        }
        this.f4512c.startActivity(intent2);
        if (c1066k == null || this.f4513d == null) {
            return null;
        }
        int m5658a = c1066k.m5658a();
        int m5659b = c1066k.m5659b();
        if ((m5658a <= 0 || !C2706h.m14200a(resources.getResourceTypeName(m5658a), "animator")) && (m5659b <= 0 || !C2706h.m14200a(resources.getResourceTypeName(m5659b), "animator"))) {
            if (m5658a < 0 && m5659b < 0) {
                return null;
            }
            m16643b = C3308f.m16643b(m5658a, 0);
            m16643b2 = C3308f.m16643b(m5659b, 0);
            this.f4513d.overridePendingTransition(m16643b, m16643b2);
            return null;
        }
        Log.w("ActivityNavigator", "Activity destinations do not support Animator resource. Ignoring enter resource " + resources.getResourceName(m5658a) + " and exit resource " + resources.getResourceName(m5659b) + "when launching " + destination);
        return null;
    }
}
