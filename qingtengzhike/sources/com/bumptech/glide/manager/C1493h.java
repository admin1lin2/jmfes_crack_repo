package com.bumptech.glide.manager;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.app.FragmentManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bumptech.glide.C1389c;
import com.bumptech.glide.C1391e;
import com.bumptech.glide.ComponentCallbacks2C1388b;
import com.bumptech.glide.ComponentCallbacks2C1393g;
import com.bumptech.glide.load.resource.bitmap.C1477s;
import java.util.HashMap;
import java.util.Map;
import p071k.C2607a;
import p133t1.InterfaceC3357e;
import p133t1.InterfaceC3360h;
import p169z1.C3506k;

/* renamed from: com.bumptech.glide.manager.h */
/* loaded from: classes.dex */
public class C1493h implements Handler.Callback {

    /* renamed from: j */
    private static final b f6624j = new a();

    /* renamed from: a */
    private volatile ComponentCallbacks2C1393g f6625a;

    /* renamed from: d */
    private final Handler f6628d;

    /* renamed from: e */
    private final b f6629e;

    /* renamed from: i */
    private final InterfaceC1492g f6633i;

    /* renamed from: b */
    final Map<FragmentManager, RequestManagerFragment> f6626b = new HashMap();

    /* renamed from: c */
    final Map<androidx.fragment.app.FragmentManager, C1494i> f6627c = new HashMap();

    /* renamed from: f */
    private final C2607a<View, Fragment> f6630f = new C2607a<>();

    /* renamed from: g */
    private final C2607a<View, android.app.Fragment> f6631g = new C2607a<>();

    /* renamed from: h */
    private final Bundle f6632h = new Bundle();

    /* renamed from: com.bumptech.glide.manager.h$a */
    class a implements b {
        a() {
        }

        @Override // com.bumptech.glide.manager.C1493h.b
        /* renamed from: a */
        public ComponentCallbacks2C1393g mo8087a(ComponentCallbacks2C1388b componentCallbacks2C1388b, InterfaceC3357e interfaceC3357e, InterfaceC3360h interfaceC3360h, Context context) {
            return new ComponentCallbacks2C1393g(componentCallbacks2C1388b, interfaceC3357e, interfaceC3360h, context);
        }
    }

    /* renamed from: com.bumptech.glide.manager.h$b */
    public interface b {
        /* renamed from: a */
        ComponentCallbacks2C1393g mo8087a(ComponentCallbacks2C1388b componentCallbacks2C1388b, InterfaceC3357e interfaceC3357e, InterfaceC3360h interfaceC3360h, Context context);
    }

    public C1493h(b bVar, C1391e c1391e) {
        this.f6629e = bVar == null ? f6624j : bVar;
        this.f6628d = new Handler(Looper.getMainLooper(), this);
        this.f6633i = m8074b(c1391e);
    }

    @TargetApi(17)
    /* renamed from: a */
    private static void m8073a(Activity activity) {
        if (activity.isDestroyed()) {
            throw new IllegalArgumentException("You cannot start a load for a destroyed activity");
        }
    }

    /* renamed from: b */
    private static InterfaceC1492g m8074b(C1391e c1391e) {
        return (C1477s.f6583h && C1477s.f6582g) ? c1391e.m7676a(C1389c.d.class) ? new ComponentCallbacks2C1490e() : new C1491f() : new C1488c();
    }

    /* renamed from: c */
    private static Activity m8075c(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return m8075c(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    @Deprecated
    /* renamed from: d */
    private ComponentCallbacks2C1393g m8076d(Context context, FragmentManager fragmentManager, android.app.Fragment fragment, boolean z5) {
        RequestManagerFragment m8078j = m8078j(fragmentManager, fragment);
        ComponentCallbacks2C1393g m8062e = m8078j.m8062e();
        if (m8062e == null) {
            m8062e = this.f6629e.mo8087a(ComponentCallbacks2C1388b.m7647c(context), m8078j.m8061c(), m8078j.m8063f(), context);
            if (z5) {
                m8062e.mo7697b();
            }
            m8078j.m8065k(m8062e);
        }
        return m8062e;
    }

    /* renamed from: h */
    private ComponentCallbacks2C1393g m8077h(Context context) {
        if (this.f6625a == null) {
            synchronized (this) {
                if (this.f6625a == null) {
                    this.f6625a = this.f6629e.mo8087a(ComponentCallbacks2C1388b.m7647c(context.getApplicationContext()), new C1487b(), new C1489d(), context.getApplicationContext());
                }
            }
        }
        return this.f6625a;
    }

    /* renamed from: j */
    private RequestManagerFragment m8078j(FragmentManager fragmentManager, android.app.Fragment fragment) {
        RequestManagerFragment requestManagerFragment = (RequestManagerFragment) fragmentManager.findFragmentByTag("com.bumptech.glide.manager");
        if (requestManagerFragment != null) {
            return requestManagerFragment;
        }
        RequestManagerFragment requestManagerFragment2 = this.f6626b.get(fragmentManager);
        if (requestManagerFragment2 != null) {
            return requestManagerFragment2;
        }
        RequestManagerFragment requestManagerFragment3 = new RequestManagerFragment();
        requestManagerFragment3.m8064j(fragment);
        this.f6626b.put(fragmentManager, requestManagerFragment3);
        fragmentManager.beginTransaction().add(requestManagerFragment3, "com.bumptech.glide.manager").commitAllowingStateLoss();
        this.f6628d.obtainMessage(1, fragmentManager).sendToTarget();
        return requestManagerFragment3;
    }

    /* renamed from: l */
    private C1494i m8079l(androidx.fragment.app.FragmentManager fragmentManager, Fragment fragment) {
        C1494i c1494i = (C1494i) fragmentManager.m4798i0("com.bumptech.glide.manager");
        if (c1494i != null) {
            return c1494i;
        }
        C1494i c1494i2 = this.f6627c.get(fragmentManager);
        if (c1494i2 != null) {
            return c1494i2;
        }
        C1494i c1494i3 = new C1494i();
        c1494i3.m8099P1(fragment);
        this.f6627c.put(fragmentManager, c1494i3);
        fragmentManager.m4809o().m5093d(c1494i3, "com.bumptech.glide.manager").mo4892j();
        this.f6628d.obtainMessage(2, fragmentManager).sendToTarget();
        return c1494i3;
    }

    /* renamed from: m */
    private static boolean m8080m(Context context) {
        Activity m8075c = m8075c(context);
        return m8075c == null || !m8075c.isFinishing();
    }

    /* renamed from: n */
    private ComponentCallbacks2C1393g m8081n(Context context, androidx.fragment.app.FragmentManager fragmentManager, Fragment fragment, boolean z5) {
        C1494i m8079l = m8079l(fragmentManager, fragment);
        ComponentCallbacks2C1393g m8097J1 = m8079l.m8097J1();
        if (m8097J1 == null) {
            m8097J1 = this.f6629e.mo8087a(ComponentCallbacks2C1388b.m7647c(context), m8079l.m8096H1(), m8079l.m8098K1(), context);
            if (z5) {
                m8097J1.mo7697b();
            }
            m8079l.m8100Q1(m8097J1);
        }
        return m8097J1;
    }

    /* renamed from: e */
    public ComponentCallbacks2C1393g m8082e(Activity activity) {
        if (C3506k.m17354p()) {
            return m8083f(activity.getApplicationContext());
        }
        if (activity instanceof FragmentActivity) {
            return m8084g((FragmentActivity) activity);
        }
        m8073a(activity);
        this.f6633i.mo8072a(activity);
        return m8076d(activity, activity.getFragmentManager(), null, m8080m(activity));
    }

    /* renamed from: f */
    public ComponentCallbacks2C1393g m8083f(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("You cannot start a load on a null Context");
        }
        if (C3506k.m17355q() && !(context instanceof Application)) {
            if (context instanceof FragmentActivity) {
                return m8084g((FragmentActivity) context);
            }
            if (context instanceof Activity) {
                return m8082e((Activity) context);
            }
            if (context instanceof ContextWrapper) {
                ContextWrapper contextWrapper = (ContextWrapper) context;
                if (contextWrapper.getBaseContext().getApplicationContext() != null) {
                    return m8083f(contextWrapper.getBaseContext());
                }
            }
        }
        return m8077h(context);
    }

    /* renamed from: g */
    public ComponentCallbacks2C1393g m8084g(FragmentActivity fragmentActivity) {
        if (C3506k.m17354p()) {
            return m8083f(fragmentActivity.getApplicationContext());
        }
        m8073a(fragmentActivity);
        this.f6633i.mo8072a(fragmentActivity);
        return m8081n(fragmentActivity, fragmentActivity.m4691R(), null, m8080m(fragmentActivity));
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        Object obj;
        Map map;
        Object obj2;
        Object obj3;
        int i6 = message.what;
        boolean z5 = true;
        if (i6 == 1) {
            obj = (FragmentManager) message.obj;
            map = this.f6626b;
        } else {
            if (i6 != 2) {
                obj3 = null;
                z5 = false;
                obj2 = null;
                if (z5 && obj3 == null && Log.isLoggable("RMRetriever", 5)) {
                    Log.w("RMRetriever", "Failed to remove expected request manager fragment, manager: " + obj2);
                }
                return z5;
            }
            obj = (androidx.fragment.app.FragmentManager) message.obj;
            map = this.f6627c;
        }
        Object remove = map.remove(obj);
        obj2 = obj;
        obj3 = remove;
        if (z5) {
            Log.w("RMRetriever", "Failed to remove expected request manager fragment, manager: " + obj2);
        }
        return z5;
    }

    @Deprecated
    /* renamed from: i */
    RequestManagerFragment m8085i(Activity activity) {
        return m8078j(activity.getFragmentManager(), null);
    }

    /* renamed from: k */
    C1494i m8086k(androidx.fragment.app.FragmentManager fragmentManager) {
        return m8079l(fragmentManager, null);
    }
}
