package androidx.window.layout;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.res.Configuration;
import android.os.IBinder;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.window.core.Version;
import androidx.window.layout.InterfaceC1311j;
import androidx.window.sidecar.SidecarDeviceState;
import androidx.window.sidecar.SidecarInterface;
import androidx.window.sidecar.SidecarProvider;
import androidx.window.sidecar.SidecarWindowLayoutInfo;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.collections.C2662m;
import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;
import p041f4.C2449h;

/* loaded from: classes.dex */
public final class SidecarCompat implements InterfaceC1311j {

    /* renamed from: f */
    public static final C1297a f5950f = new C1297a(null);

    /* renamed from: a */
    private final SidecarInterface f5951a;

    /* renamed from: b */
    private final SidecarAdapter f5952b;

    /* renamed from: c */
    private final Map<IBinder, Activity> f5953c;

    /* renamed from: d */
    private final Map<Activity, ComponentCallbacks> f5954d;

    /* renamed from: e */
    private InterfaceC1311j.a f5955e;

    private static final class DistinctSidecarElementCallback implements SidecarInterface.SidecarCallback {

        /* renamed from: a */
        private final SidecarAdapter f5956a;

        /* renamed from: b */
        private final SidecarInterface.SidecarCallback f5957b;

        /* renamed from: c */
        private final ReentrantLock f5958c;

        /* renamed from: d */
        private SidecarDeviceState f5959d;

        /* renamed from: e */
        private final WeakHashMap<IBinder, SidecarWindowLayoutInfo> f5960e;

        public DistinctSidecarElementCallback(SidecarAdapter sidecarAdapter, SidecarInterface.SidecarCallback callbackInterface) {
            C2706h.m14205f(sidecarAdapter, "sidecarAdapter");
            C2706h.m14205f(callbackInterface, "callbackInterface");
            this.f5956a = sidecarAdapter;
            this.f5957b = callbackInterface;
            this.f5958c = new ReentrantLock();
            this.f5960e = new WeakHashMap<>();
        }

        public void onDeviceStateChanged(SidecarDeviceState newDeviceState) {
            C2706h.m14205f(newDeviceState, "newDeviceState");
            ReentrantLock reentrantLock = this.f5958c;
            reentrantLock.lock();
            try {
                if (this.f5956a.m7339a(this.f5959d, newDeviceState)) {
                    return;
                }
                this.f5959d = newDeviceState;
                this.f5957b.onDeviceStateChanged(newDeviceState);
                C2449h c2449h = C2449h.f11828a;
            } finally {
                reentrantLock.unlock();
            }
        }

        public void onWindowLayoutChanged(IBinder token, SidecarWindowLayoutInfo newLayout) {
            C2706h.m14205f(token, "token");
            C2706h.m14205f(newLayout, "newLayout");
            synchronized (this.f5958c) {
                if (this.f5956a.m7340d(this.f5960e.get(token), newLayout)) {
                    return;
                }
                this.f5960e.put(token, newLayout);
                this.f5957b.onWindowLayoutChanged(token, newLayout);
            }
        }
    }

    public final class TranslatingCallback implements SidecarInterface.SidecarCallback {

        /* renamed from: a */
        final /* synthetic */ SidecarCompat f5961a;

        public TranslatingCallback(SidecarCompat this$0) {
            C2706h.m14205f(this$0, "this$0");
            this.f5961a = this$0;
        }

        @SuppressLint({"SyntheticAccessor"})
        public void onDeviceStateChanged(SidecarDeviceState newDeviceState) {
            SidecarInterface m7356g;
            C2706h.m14205f(newDeviceState, "newDeviceState");
            Collection<Activity> values = this.f5961a.f5953c.values();
            SidecarCompat sidecarCompat = this.f5961a;
            for (Activity activity : values) {
                IBinder m7360a = SidecarCompat.f5950f.m7360a(activity);
                SidecarWindowLayoutInfo sidecarWindowLayoutInfo = null;
                if (m7360a != null && (m7356g = sidecarCompat.m7356g()) != null) {
                    sidecarWindowLayoutInfo = m7356g.getWindowLayoutInfo(m7360a);
                }
                InterfaceC1311j.a aVar = sidecarCompat.f5955e;
                if (aVar != null) {
                    aVar.mo7363a(activity, sidecarCompat.f5952b.m7341e(sidecarWindowLayoutInfo, newDeviceState));
                }
            }
        }

        @SuppressLint({"SyntheticAccessor"})
        public void onWindowLayoutChanged(IBinder windowToken, SidecarWindowLayoutInfo newLayout) {
            C2706h.m14205f(windowToken, "windowToken");
            C2706h.m14205f(newLayout, "newLayout");
            Activity activity = (Activity) this.f5961a.f5953c.get(windowToken);
            if (activity == null) {
                Log.w("SidecarCompat", "Unable to resolve activity from window token. Missing a call to #onWindowLayoutChangeListenerAdded()?");
                return;
            }
            SidecarAdapter sidecarAdapter = this.f5961a.f5952b;
            SidecarInterface m7356g = this.f5961a.m7356g();
            SidecarDeviceState deviceState = m7356g == null ? null : m7356g.getDeviceState();
            if (deviceState == null) {
                deviceState = new SidecarDeviceState();
            }
            C1324w m7341e = sidecarAdapter.m7341e(newLayout, deviceState);
            InterfaceC1311j.a aVar = this.f5961a.f5955e;
            if (aVar == null) {
                return;
            }
            aVar.mo7363a(activity, m7341e);
        }
    }

    /* renamed from: androidx.window.layout.SidecarCompat$a */
    public static final class C1297a {
        private C1297a() {
        }

        public /* synthetic */ C1297a(C2704f c2704f) {
            this();
        }

        /* renamed from: a */
        public final IBinder m7360a(Activity activity) {
            Window window;
            WindowManager.LayoutParams attributes;
            if (activity == null || (window = activity.getWindow()) == null || (attributes = window.getAttributes()) == null) {
                return null;
            }
            return attributes.token;
        }

        /* renamed from: b */
        public final SidecarInterface m7361b(Context context) {
            C2706h.m14205f(context, "context");
            return SidecarProvider.getSidecarImpl(context.getApplicationContext());
        }

        /* renamed from: c */
        public final Version m7362c() {
            try {
                String apiVersion = SidecarProvider.getApiVersion();
                if (TextUtils.isEmpty(apiVersion)) {
                    return null;
                }
                return Version.f5917j.m7306b(apiVersion);
            } catch (NoClassDefFoundError | UnsupportedOperationException unused) {
                return null;
            }
        }
    }

    /* renamed from: androidx.window.layout.SidecarCompat$b */
    private static final class C1298b implements InterfaceC1311j.a {

        /* renamed from: a */
        private final InterfaceC1311j.a f5962a;

        /* renamed from: b */
        private final ReentrantLock f5963b;

        /* renamed from: c */
        private final WeakHashMap<Activity, C1324w> f5964c;

        public C1298b(InterfaceC1311j.a callbackInterface) {
            C2706h.m14205f(callbackInterface, "callbackInterface");
            this.f5962a = callbackInterface;
            this.f5963b = new ReentrantLock();
            this.f5964c = new WeakHashMap<>();
        }

        @Override // androidx.window.layout.InterfaceC1311j.a
        /* renamed from: a */
        public void mo7363a(Activity activity, C1324w newLayout) {
            C2706h.m14205f(activity, "activity");
            C2706h.m14205f(newLayout, "newLayout");
            ReentrantLock reentrantLock = this.f5963b;
            reentrantLock.lock();
            try {
                if (C2706h.m14200a(newLayout, this.f5964c.get(activity))) {
                    return;
                }
                this.f5964c.put(activity, newLayout);
                reentrantLock.unlock();
                this.f5962a.mo7363a(activity, newLayout);
            } finally {
                reentrantLock.unlock();
            }
        }
    }

    /* renamed from: androidx.window.layout.SidecarCompat$c */
    private static final class ViewOnAttachStateChangeListenerC1299c implements View.OnAttachStateChangeListener {

        /* renamed from: c */
        private final SidecarCompat f5965c;

        /* renamed from: f */
        private final WeakReference<Activity> f5966f;

        public ViewOnAttachStateChangeListenerC1299c(SidecarCompat sidecarCompat, Activity activity) {
            C2706h.m14205f(sidecarCompat, "sidecarCompat");
            C2706h.m14205f(activity, "activity");
            this.f5965c = sidecarCompat;
            this.f5966f = new WeakReference<>(activity);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            C2706h.m14205f(view, "view");
            view.removeOnAttachStateChangeListener(this);
            Activity activity = this.f5966f.get();
            IBinder m7360a = SidecarCompat.f5950f.m7360a(activity);
            if (activity == null || m7360a == null) {
                return;
            }
            this.f5965c.m7358i(m7360a, activity);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            C2706h.m14205f(view, "view");
        }
    }

    /* renamed from: androidx.window.layout.SidecarCompat$d */
    public static final class ComponentCallbacksC1300d implements ComponentCallbacks {

        /* renamed from: f */
        final /* synthetic */ Activity f5968f;

        ComponentCallbacksC1300d(Activity activity) {
            this.f5968f = activity;
        }

        @Override // android.content.ComponentCallbacks
        public void onConfigurationChanged(Configuration newConfig) {
            C2706h.m14205f(newConfig, "newConfig");
            InterfaceC1311j.a aVar = SidecarCompat.this.f5955e;
            if (aVar == null) {
                return;
            }
            Activity activity = this.f5968f;
            aVar.mo7363a(activity, SidecarCompat.this.m7357h(activity));
        }

        @Override // android.content.ComponentCallbacks
        public void onLowMemory() {
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SidecarCompat(Context context) {
        this(f5950f.m7361b(context), new SidecarAdapter(null, 1, null));
        C2706h.m14205f(context, "context");
    }

    public SidecarCompat(SidecarInterface sidecarInterface, SidecarAdapter sidecarAdapter) {
        C2706h.m14205f(sidecarAdapter, "sidecarAdapter");
        this.f5951a = sidecarInterface;
        this.f5952b = sidecarAdapter;
        this.f5953c = new LinkedHashMap();
        this.f5954d = new LinkedHashMap();
    }

    /* renamed from: j */
    private final void m7351j(Activity activity) {
        if (this.f5954d.get(activity) == null) {
            ComponentCallbacksC1300d componentCallbacksC1300d = new ComponentCallbacksC1300d(activity);
            this.f5954d.put(activity, componentCallbacksC1300d);
            activity.registerComponentCallbacks(componentCallbacksC1300d);
        }
    }

    /* renamed from: k */
    private final void m7352k(Activity activity) {
        activity.unregisterComponentCallbacks(this.f5954d.get(activity));
        this.f5954d.remove(activity);
    }

    @Override // androidx.window.layout.InterfaceC1311j
    /* renamed from: a */
    public void mo7353a(Activity activity) {
        C2706h.m14205f(activity, "activity");
        IBinder m7360a = f5950f.m7360a(activity);
        if (m7360a != null) {
            m7358i(m7360a, activity);
        } else {
            activity.getWindow().getDecorView().addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC1299c(this, activity));
        }
    }

    @Override // androidx.window.layout.InterfaceC1311j
    /* renamed from: b */
    public void mo7354b(InterfaceC1311j.a extensionCallback) {
        C2706h.m14205f(extensionCallback, "extensionCallback");
        this.f5955e = new C1298b(extensionCallback);
        SidecarInterface sidecarInterface = this.f5951a;
        if (sidecarInterface == null) {
            return;
        }
        sidecarInterface.setSidecarCallback(new DistinctSidecarElementCallback(this.f5952b, new TranslatingCallback(this)));
    }

    @Override // androidx.window.layout.InterfaceC1311j
    /* renamed from: c */
    public void mo7355c(Activity activity) {
        SidecarInterface sidecarInterface;
        C2706h.m14205f(activity, "activity");
        IBinder m7360a = f5950f.m7360a(activity);
        if (m7360a == null) {
            return;
        }
        SidecarInterface sidecarInterface2 = this.f5951a;
        if (sidecarInterface2 != null) {
            sidecarInterface2.onWindowLayoutChangeListenerRemoved(m7360a);
        }
        m7352k(activity);
        boolean z5 = this.f5953c.size() == 1;
        this.f5953c.remove(m7360a);
        if (!z5 || (sidecarInterface = this.f5951a) == null) {
            return;
        }
        sidecarInterface.onDeviceStateListenersChanged(true);
    }

    /* renamed from: g */
    public final SidecarInterface m7356g() {
        return this.f5951a;
    }

    /* renamed from: h */
    public final C1324w m7357h(Activity activity) {
        C2706h.m14205f(activity, "activity");
        IBinder m7360a = f5950f.m7360a(activity);
        if (m7360a == null) {
            return new C1324w(C2662m.m14091f());
        }
        SidecarInterface sidecarInterface = this.f5951a;
        SidecarWindowLayoutInfo windowLayoutInfo = sidecarInterface == null ? null : sidecarInterface.getWindowLayoutInfo(m7360a);
        SidecarAdapter sidecarAdapter = this.f5952b;
        SidecarInterface sidecarInterface2 = this.f5951a;
        SidecarDeviceState deviceState = sidecarInterface2 != null ? sidecarInterface2.getDeviceState() : null;
        if (deviceState == null) {
            deviceState = new SidecarDeviceState();
        }
        return sidecarAdapter.m7341e(windowLayoutInfo, deviceState);
    }

    /* renamed from: i */
    public final void m7358i(IBinder windowToken, Activity activity) {
        SidecarInterface sidecarInterface;
        C2706h.m14205f(windowToken, "windowToken");
        C2706h.m14205f(activity, "activity");
        this.f5953c.put(windowToken, activity);
        SidecarInterface sidecarInterface2 = this.f5951a;
        if (sidecarInterface2 != null) {
            sidecarInterface2.onWindowLayoutChangeListenerAdded(windowToken);
        }
        if (this.f5953c.size() == 1 && (sidecarInterface = this.f5951a) != null) {
            sidecarInterface.onDeviceStateListenersChanged(false);
        }
        InterfaceC1311j.a aVar = this.f5955e;
        if (aVar != null) {
            aVar.mo7363a(activity, m7357h(activity));
        }
        m7351j(activity);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002c A[Catch: all -> 0x0196, TryCatch #1 {all -> 0x0196, blocks: (B:3:0x0001, B:8:0x0024, B:10:0x002c, B:13:0x0034, B:16:0x003c, B:22:0x005d, B:24:0x0065, B:29:0x0084, B:31:0x008c, B:36:0x00aa, B:38:0x00b2, B:41:0x00b8, B:42:0x00ee, B:44:0x010a, B:49:0x010d, B:51:0x013c, B:53:0x0146, B:54:0x014d, B:55:0x014e, B:56:0x0155, B:58:0x00bb, B:60:0x00e6, B:62:0x0156, B:63:0x015d, B:64:0x015e, B:65:0x0165, B:66:0x0166, B:67:0x0171, B:68:0x00a6, B:69:0x0092, B:72:0x0099, B:73:0x0172, B:74:0x017d, B:75:0x0080, B:76:0x006b, B:79:0x0072, B:80:0x017e, B:81:0x0189, B:82:0x0059, B:83:0x0044, B:86:0x004b, B:87:0x0039, B:88:0x0031, B:89:0x018a, B:90:0x0195, B:91:0x0020, B:92:0x0009, B:95:0x0010), top: B:2:0x0001, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0065 A[Catch: all -> 0x0196, TryCatch #1 {all -> 0x0196, blocks: (B:3:0x0001, B:8:0x0024, B:10:0x002c, B:13:0x0034, B:16:0x003c, B:22:0x005d, B:24:0x0065, B:29:0x0084, B:31:0x008c, B:36:0x00aa, B:38:0x00b2, B:41:0x00b8, B:42:0x00ee, B:44:0x010a, B:49:0x010d, B:51:0x013c, B:53:0x0146, B:54:0x014d, B:55:0x014e, B:56:0x0155, B:58:0x00bb, B:60:0x00e6, B:62:0x0156, B:63:0x015d, B:64:0x015e, B:65:0x0165, B:66:0x0166, B:67:0x0171, B:68:0x00a6, B:69:0x0092, B:72:0x0099, B:73:0x0172, B:74:0x017d, B:75:0x0080, B:76:0x006b, B:79:0x0072, B:80:0x017e, B:81:0x0189, B:82:0x0059, B:83:0x0044, B:86:0x004b, B:87:0x0039, B:88:0x0031, B:89:0x018a, B:90:0x0195, B:91:0x0020, B:92:0x0009, B:95:0x0010), top: B:2:0x0001, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008c A[Catch: all -> 0x0196, TryCatch #1 {all -> 0x0196, blocks: (B:3:0x0001, B:8:0x0024, B:10:0x002c, B:13:0x0034, B:16:0x003c, B:22:0x005d, B:24:0x0065, B:29:0x0084, B:31:0x008c, B:36:0x00aa, B:38:0x00b2, B:41:0x00b8, B:42:0x00ee, B:44:0x010a, B:49:0x010d, B:51:0x013c, B:53:0x0146, B:54:0x014d, B:55:0x014e, B:56:0x0155, B:58:0x00bb, B:60:0x00e6, B:62:0x0156, B:63:0x015d, B:64:0x015e, B:65:0x0165, B:66:0x0166, B:67:0x0171, B:68:0x00a6, B:69:0x0092, B:72:0x0099, B:73:0x0172, B:74:0x017d, B:75:0x0080, B:76:0x006b, B:79:0x0072, B:80:0x017e, B:81:0x0189, B:82:0x0059, B:83:0x0044, B:86:0x004b, B:87:0x0039, B:88:0x0031, B:89:0x018a, B:90:0x0195, B:91:0x0020, B:92:0x0009, B:95:0x0010), top: B:2:0x0001, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b2 A[Catch: all -> 0x0196, TRY_LEAVE, TryCatch #1 {all -> 0x0196, blocks: (B:3:0x0001, B:8:0x0024, B:10:0x002c, B:13:0x0034, B:16:0x003c, B:22:0x005d, B:24:0x0065, B:29:0x0084, B:31:0x008c, B:36:0x00aa, B:38:0x00b2, B:41:0x00b8, B:42:0x00ee, B:44:0x010a, B:49:0x010d, B:51:0x013c, B:53:0x0146, B:54:0x014d, B:55:0x014e, B:56:0x0155, B:58:0x00bb, B:60:0x00e6, B:62:0x0156, B:63:0x015d, B:64:0x015e, B:65:0x0165, B:66:0x0166, B:67:0x0171, B:68:0x00a6, B:69:0x0092, B:72:0x0099, B:73:0x0172, B:74:0x017d, B:75:0x0080, B:76:0x006b, B:79:0x0072, B:80:0x017e, B:81:0x0189, B:82:0x0059, B:83:0x0044, B:86:0x004b, B:87:0x0039, B:88:0x0031, B:89:0x018a, B:90:0x0195, B:91:0x0020, B:92:0x0009, B:95:0x0010), top: B:2:0x0001, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0166 A[Catch: all -> 0x0196, TryCatch #1 {all -> 0x0196, blocks: (B:3:0x0001, B:8:0x0024, B:10:0x002c, B:13:0x0034, B:16:0x003c, B:22:0x005d, B:24:0x0065, B:29:0x0084, B:31:0x008c, B:36:0x00aa, B:38:0x00b2, B:41:0x00b8, B:42:0x00ee, B:44:0x010a, B:49:0x010d, B:51:0x013c, B:53:0x0146, B:54:0x014d, B:55:0x014e, B:56:0x0155, B:58:0x00bb, B:60:0x00e6, B:62:0x0156, B:63:0x015d, B:64:0x015e, B:65:0x0165, B:66:0x0166, B:67:0x0171, B:68:0x00a6, B:69:0x0092, B:72:0x0099, B:73:0x0172, B:74:0x017d, B:75:0x0080, B:76:0x006b, B:79:0x0072, B:80:0x017e, B:81:0x0189, B:82:0x0059, B:83:0x0044, B:86:0x004b, B:87:0x0039, B:88:0x0031, B:89:0x018a, B:90:0x0195, B:91:0x0020, B:92:0x0009, B:95:0x0010), top: B:2:0x0001, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00a6 A[Catch: all -> 0x0196, TryCatch #1 {all -> 0x0196, blocks: (B:3:0x0001, B:8:0x0024, B:10:0x002c, B:13:0x0034, B:16:0x003c, B:22:0x005d, B:24:0x0065, B:29:0x0084, B:31:0x008c, B:36:0x00aa, B:38:0x00b2, B:41:0x00b8, B:42:0x00ee, B:44:0x010a, B:49:0x010d, B:51:0x013c, B:53:0x0146, B:54:0x014d, B:55:0x014e, B:56:0x0155, B:58:0x00bb, B:60:0x00e6, B:62:0x0156, B:63:0x015d, B:64:0x015e, B:65:0x0165, B:66:0x0166, B:67:0x0171, B:68:0x00a6, B:69:0x0092, B:72:0x0099, B:73:0x0172, B:74:0x017d, B:75:0x0080, B:76:0x006b, B:79:0x0072, B:80:0x017e, B:81:0x0189, B:82:0x0059, B:83:0x0044, B:86:0x004b, B:87:0x0039, B:88:0x0031, B:89:0x018a, B:90:0x0195, B:91:0x0020, B:92:0x0009, B:95:0x0010), top: B:2:0x0001, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0172 A[Catch: all -> 0x0196, TryCatch #1 {all -> 0x0196, blocks: (B:3:0x0001, B:8:0x0024, B:10:0x002c, B:13:0x0034, B:16:0x003c, B:22:0x005d, B:24:0x0065, B:29:0x0084, B:31:0x008c, B:36:0x00aa, B:38:0x00b2, B:41:0x00b8, B:42:0x00ee, B:44:0x010a, B:49:0x010d, B:51:0x013c, B:53:0x0146, B:54:0x014d, B:55:0x014e, B:56:0x0155, B:58:0x00bb, B:60:0x00e6, B:62:0x0156, B:63:0x015d, B:64:0x015e, B:65:0x0165, B:66:0x0166, B:67:0x0171, B:68:0x00a6, B:69:0x0092, B:72:0x0099, B:73:0x0172, B:74:0x017d, B:75:0x0080, B:76:0x006b, B:79:0x0072, B:80:0x017e, B:81:0x0189, B:82:0x0059, B:83:0x0044, B:86:0x004b, B:87:0x0039, B:88:0x0031, B:89:0x018a, B:90:0x0195, B:91:0x0020, B:92:0x0009, B:95:0x0010), top: B:2:0x0001, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0080 A[Catch: all -> 0x0196, TryCatch #1 {all -> 0x0196, blocks: (B:3:0x0001, B:8:0x0024, B:10:0x002c, B:13:0x0034, B:16:0x003c, B:22:0x005d, B:24:0x0065, B:29:0x0084, B:31:0x008c, B:36:0x00aa, B:38:0x00b2, B:41:0x00b8, B:42:0x00ee, B:44:0x010a, B:49:0x010d, B:51:0x013c, B:53:0x0146, B:54:0x014d, B:55:0x014e, B:56:0x0155, B:58:0x00bb, B:60:0x00e6, B:62:0x0156, B:63:0x015d, B:64:0x015e, B:65:0x0165, B:66:0x0166, B:67:0x0171, B:68:0x00a6, B:69:0x0092, B:72:0x0099, B:73:0x0172, B:74:0x017d, B:75:0x0080, B:76:0x006b, B:79:0x0072, B:80:0x017e, B:81:0x0189, B:82:0x0059, B:83:0x0044, B:86:0x004b, B:87:0x0039, B:88:0x0031, B:89:0x018a, B:90:0x0195, B:91:0x0020, B:92:0x0009, B:95:0x0010), top: B:2:0x0001, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x017e A[Catch: all -> 0x0196, TryCatch #1 {all -> 0x0196, blocks: (B:3:0x0001, B:8:0x0024, B:10:0x002c, B:13:0x0034, B:16:0x003c, B:22:0x005d, B:24:0x0065, B:29:0x0084, B:31:0x008c, B:36:0x00aa, B:38:0x00b2, B:41:0x00b8, B:42:0x00ee, B:44:0x010a, B:49:0x010d, B:51:0x013c, B:53:0x0146, B:54:0x014d, B:55:0x014e, B:56:0x0155, B:58:0x00bb, B:60:0x00e6, B:62:0x0156, B:63:0x015d, B:64:0x015e, B:65:0x0165, B:66:0x0166, B:67:0x0171, B:68:0x00a6, B:69:0x0092, B:72:0x0099, B:73:0x0172, B:74:0x017d, B:75:0x0080, B:76:0x006b, B:79:0x0072, B:80:0x017e, B:81:0x0189, B:82:0x0059, B:83:0x0044, B:86:0x004b, B:87:0x0039, B:88:0x0031, B:89:0x018a, B:90:0x0195, B:91:0x0020, B:92:0x0009, B:95:0x0010), top: B:2:0x0001, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0059 A[Catch: all -> 0x0196, TryCatch #1 {all -> 0x0196, blocks: (B:3:0x0001, B:8:0x0024, B:10:0x002c, B:13:0x0034, B:16:0x003c, B:22:0x005d, B:24:0x0065, B:29:0x0084, B:31:0x008c, B:36:0x00aa, B:38:0x00b2, B:41:0x00b8, B:42:0x00ee, B:44:0x010a, B:49:0x010d, B:51:0x013c, B:53:0x0146, B:54:0x014d, B:55:0x014e, B:56:0x0155, B:58:0x00bb, B:60:0x00e6, B:62:0x0156, B:63:0x015d, B:64:0x015e, B:65:0x0165, B:66:0x0166, B:67:0x0171, B:68:0x00a6, B:69:0x0092, B:72:0x0099, B:73:0x0172, B:74:0x017d, B:75:0x0080, B:76:0x006b, B:79:0x0072, B:80:0x017e, B:81:0x0189, B:82:0x0059, B:83:0x0044, B:86:0x004b, B:87:0x0039, B:88:0x0031, B:89:0x018a, B:90:0x0195, B:91:0x0020, B:92:0x0009, B:95:0x0010), top: B:2:0x0001, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x018a A[Catch: all -> 0x0196, TryCatch #1 {all -> 0x0196, blocks: (B:3:0x0001, B:8:0x0024, B:10:0x002c, B:13:0x0034, B:16:0x003c, B:22:0x005d, B:24:0x0065, B:29:0x0084, B:31:0x008c, B:36:0x00aa, B:38:0x00b2, B:41:0x00b8, B:42:0x00ee, B:44:0x010a, B:49:0x010d, B:51:0x013c, B:53:0x0146, B:54:0x014d, B:55:0x014e, B:56:0x0155, B:58:0x00bb, B:60:0x00e6, B:62:0x0156, B:63:0x015d, B:64:0x015e, B:65:0x0165, B:66:0x0166, B:67:0x0171, B:68:0x00a6, B:69:0x0092, B:72:0x0099, B:73:0x0172, B:74:0x017d, B:75:0x0080, B:76:0x006b, B:79:0x0072, B:80:0x017e, B:81:0x0189, B:82:0x0059, B:83:0x0044, B:86:0x004b, B:87:0x0039, B:88:0x0031, B:89:0x018a, B:90:0x0195, B:91:0x0020, B:92:0x0009, B:95:0x0010), top: B:2:0x0001, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0020 A[Catch: all -> 0x0196, TryCatch #1 {all -> 0x0196, blocks: (B:3:0x0001, B:8:0x0024, B:10:0x002c, B:13:0x0034, B:16:0x003c, B:22:0x005d, B:24:0x0065, B:29:0x0084, B:31:0x008c, B:36:0x00aa, B:38:0x00b2, B:41:0x00b8, B:42:0x00ee, B:44:0x010a, B:49:0x010d, B:51:0x013c, B:53:0x0146, B:54:0x014d, B:55:0x014e, B:56:0x0155, B:58:0x00bb, B:60:0x00e6, B:62:0x0156, B:63:0x015d, B:64:0x015e, B:65:0x0165, B:66:0x0166, B:67:0x0171, B:68:0x00a6, B:69:0x0092, B:72:0x0099, B:73:0x0172, B:74:0x017d, B:75:0x0080, B:76:0x006b, B:79:0x0072, B:80:0x017e, B:81:0x0189, B:82:0x0059, B:83:0x0044, B:86:0x004b, B:87:0x0039, B:88:0x0031, B:89:0x018a, B:90:0x0195, B:91:0x0020, B:92:0x0009, B:95:0x0010), top: B:2:0x0001, inners: #0, #2 }] */
    @android.annotation.SuppressLint({"BanUncheckedReflection"})
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m7359l() {
        /*
            Method dump skipped, instructions count: 407
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.window.layout.SidecarCompat.m7359l():boolean");
    }
}
