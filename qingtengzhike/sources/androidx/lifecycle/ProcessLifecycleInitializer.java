package androidx.lifecycle;

import android.content.Context;
import androidx.startup.C1144a;
import java.util.Collections;
import java.util.List;
import p120r0.InterfaceC3289a;

/* loaded from: classes.dex */
public final class ProcessLifecycleInitializer implements InterfaceC3289a<InterfaceC0992n> {
    @Override // p120r0.InterfaceC3289a
    /* renamed from: a */
    public List<Class<? extends InterfaceC3289a<?>>> mo4392a() {
        return Collections.emptyList();
    }

    @Override // p120r0.InterfaceC3289a
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC0992n mo4393b(Context context) {
        if (!C1144a.m6726e(context).m6731g(ProcessLifecycleInitializer.class)) {
            throw new IllegalStateException("ProcessLifecycleInitializer cannot be initialized lazily. \nPlease ensure that you have: \n<meta-data\n    android:name='androidx.lifecycle.ProcessLifecycleInitializer' \n    android:value='androidx.startup' /> \nunder InitializationProvider in your AndroidManifest.xml");
        }
        C0989k.m5308a(context);
        C1000v.m5331l(context);
        return C1000v.m5330k();
    }
}
