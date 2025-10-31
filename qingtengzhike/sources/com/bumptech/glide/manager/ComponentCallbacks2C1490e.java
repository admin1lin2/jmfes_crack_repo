package com.bumptech.glide.manager;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.res.Configuration;

/* renamed from: com.bumptech.glide.manager.e */
/* loaded from: classes.dex */
final class ComponentCallbacks2C1490e implements InterfaceC1492g, ComponentCallbacks2 {
    ComponentCallbacks2C1490e() {
    }

    @Override // com.bumptech.glide.manager.InterfaceC1492g
    /* renamed from: a */
    public void mo8072a(Activity activity) {
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        onTrimMemory(20);
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i6) {
    }
}
