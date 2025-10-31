package p100o0;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import androidx.navigation.InterfaceC1056b;
import androidx.navigation.NavController;
import androidx.navigation.NavDestination;
import java.lang.ref.WeakReference;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.jvm.internal.C2706h;
import p029e.C2400d;
import p041f4.C2447f;
import p161y.InterfaceC3482c;

/* renamed from: o0.a */
/* loaded from: classes.dex */
public abstract class AbstractC3047a implements NavController.InterfaceC1043b {

    /* renamed from: a */
    private final Context f13172a;

    /* renamed from: b */
    private final Set<Integer> f13173b;

    /* renamed from: c */
    private final WeakReference<InterfaceC3482c> f13174c;

    /* renamed from: d */
    private C2400d f13175d;

    /* renamed from: e */
    private ValueAnimator f13176e;

    public AbstractC3047a(Context context, C3049c configuration) {
        C2706h.m14205f(context, "context");
        C2706h.m14205f(configuration, "configuration");
        this.f13172a = context;
        this.f13173b = configuration.m15291b();
        InterfaceC3482c m15290a = configuration.m15290a();
        this.f13174c = m15290a != null ? new WeakReference<>(m15290a) : null;
    }

    @SuppressLint({"ObjectAnimatorBinding"})
    /* renamed from: b */
    private final void m15287b(boolean z5) {
        Pair m13276a;
        C2400d c2400d = this.f13175d;
        if (c2400d == null || (m13276a = C2447f.m13276a(c2400d, Boolean.TRUE)) == null) {
            C2400d c2400d2 = new C2400d(this.f13172a);
            this.f13175d = c2400d2;
            m13276a = C2447f.m13276a(c2400d2, Boolean.FALSE);
        }
        C2400d c2400d3 = (C2400d) m13276a.component1();
        boolean booleanValue = ((Boolean) m13276a.component2()).booleanValue();
        mo15288c(c2400d3, z5 ? C3054h.nav_app_bar_open_drawer_description : C3054h.nav_app_bar_navigate_up_description);
        float f6 = z5 ? 0.0f : 1.0f;
        if (!booleanValue) {
            c2400d3.setProgress(f6);
            return;
        }
        float m13100a = c2400d3.m13100a();
        ValueAnimator valueAnimator = this.f13176e;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(c2400d3, "progress", m13100a, f6);
        this.f13176e = ofFloat;
        if (ofFloat == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.animation.ObjectAnimator");
        }
        ofFloat.start();
    }

    @Override // androidx.navigation.NavController.InterfaceC1043b
    /* renamed from: a */
    public void mo5538a(NavController controller, NavDestination destination, Bundle bundle) {
        C2706h.m14205f(controller, "controller");
        C2706h.m14205f(destination, "destination");
        if (destination instanceof InterfaceC1056b) {
            return;
        }
        WeakReference<InterfaceC3482c> weakReference = this.f13174c;
        InterfaceC3482c interfaceC3482c = weakReference != null ? weakReference.get() : null;
        if (this.f13174c != null && interfaceC3482c == null) {
            controller.m5514Z(this);
            return;
        }
        CharSequence m5575k = destination.m5575k();
        if (m5575k != null) {
            StringBuffer stringBuffer = new StringBuffer();
            Matcher matcher = Pattern.compile("\\{(.+?)\\}").matcher(m5575k);
            while (matcher.find()) {
                String group = matcher.group(1);
                if (bundle == null || !bundle.containsKey(group)) {
                    throw new IllegalArgumentException("Could not find \"" + group + "\" in " + bundle + " to fill label \"" + ((Object) m5575k) + '\"');
                }
                matcher.appendReplacement(stringBuffer, "");
                stringBuffer.append(String.valueOf(bundle.get(group)));
            }
            matcher.appendTail(stringBuffer);
            mo15289d(stringBuffer);
        }
        boolean m15295c = C3051e.m15295c(destination, this.f13173b);
        if (interfaceC3482c == null && m15295c) {
            mo15288c(null, 0);
        } else {
            m15287b(interfaceC3482c != null && m15295c);
        }
    }

    /* renamed from: c */
    protected abstract void mo15288c(Drawable drawable, int i6);

    /* renamed from: d */
    protected abstract void mo15289d(CharSequence charSequence);
}
