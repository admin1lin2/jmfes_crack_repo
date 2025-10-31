package androidx.window.layout;

import android.app.Activity;
import android.graphics.Rect;
import android.os.Build;
import androidx.window.extensions.WindowExtensionsProvider;
import androidx.window.extensions.layout.WindowLayoutComponent;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.function.Consumer;
import kotlin.C2641b;
import kotlin.jvm.internal.C2706h;
import kotlin.jvm.internal.C2708j;
import p041f4.InterfaceC2445d;
import p090m4.C2983a;
import p097n4.InterfaceC3020a;
import p130s4.InterfaceC3327c;

/* loaded from: classes.dex */
public final class SafeWindowLayoutComponentProvider {

    /* renamed from: a */
    public static final SafeWindowLayoutComponentProvider f5945a = new SafeWindowLayoutComponentProvider();

    /* renamed from: b */
    private static final InterfaceC2445d f5946b;

    static {
        InterfaceC2445d m13972a;
        m13972a = C2641b.m13972a(new InterfaceC3020a<WindowLayoutComponent>() { // from class: androidx.window.layout.SafeWindowLayoutComponentProvider$windowLayoutComponent$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // p097n4.InterfaceC3020a
            public final WindowLayoutComponent invoke() {
                boolean m7323i;
                ClassLoader classLoader = SafeWindowLayoutComponentProvider.class.getClassLoader();
                if (classLoader != null) {
                    m7323i = SafeWindowLayoutComponentProvider.f5945a.m7323i(classLoader);
                    if (m7323i) {
                        try {
                            return WindowExtensionsProvider.getWindowExtensions().getWindowLayoutComponent();
                        } catch (UnsupportedOperationException unused) {
                        }
                    }
                }
                return null;
            }
        });
        f5946b = m13972a;
    }

    private SafeWindowLayoutComponentProvider() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public final boolean m7323i(ClassLoader classLoader) {
        return Build.VERSION.SDK_INT >= 24 && m7331r(classLoader) && m7329p(classLoader) && m7330q(classLoader) && m7327n(classLoader);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public final boolean m7324j(Method method, Class<?> cls) {
        return method.getReturnType().equals(cls);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public final boolean m7325k(Method method, InterfaceC3327c<?> interfaceC3327c) {
        return m7324j(method, C2983a.m15212a(interfaceC3327c));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public final Class<?> m7326l(ClassLoader classLoader) {
        return classLoader.loadClass("androidx.window.extensions.layout.FoldingFeature");
    }

    /* renamed from: n */
    private final boolean m7327n(final ClassLoader classLoader) {
        return m7332s(new InterfaceC3020a<Boolean>() { // from class: androidx.window.layout.SafeWindowLayoutComponentProvider$isFoldingFeatureValid$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // p097n4.InterfaceC3020a
            public final Boolean invoke() {
                Class m7326l;
                boolean m7325k;
                boolean m7328o;
                boolean m7325k2;
                boolean m7328o2;
                boolean m7325k3;
                boolean m7328o3;
                SafeWindowLayoutComponentProvider safeWindowLayoutComponentProvider = SafeWindowLayoutComponentProvider.f5945a;
                m7326l = safeWindowLayoutComponentProvider.m7326l(classLoader);
                boolean z5 = false;
                Method getBoundsMethod = m7326l.getMethod("getBounds", new Class[0]);
                Method getTypeMethod = m7326l.getMethod("getType", new Class[0]);
                Method getStateMethod = m7326l.getMethod("getState", new Class[0]);
                C2706h.m14204e(getBoundsMethod, "getBoundsMethod");
                m7325k = safeWindowLayoutComponentProvider.m7325k(getBoundsMethod, C2708j.m14219b(Rect.class));
                if (m7325k) {
                    m7328o = safeWindowLayoutComponentProvider.m7328o(getBoundsMethod);
                    if (m7328o) {
                        C2706h.m14204e(getTypeMethod, "getTypeMethod");
                        Class cls = Integer.TYPE;
                        m7325k2 = safeWindowLayoutComponentProvider.m7325k(getTypeMethod, C2708j.m14219b(cls));
                        if (m7325k2) {
                            m7328o2 = safeWindowLayoutComponentProvider.m7328o(getTypeMethod);
                            if (m7328o2) {
                                C2706h.m14204e(getStateMethod, "getStateMethod");
                                m7325k3 = safeWindowLayoutComponentProvider.m7325k(getStateMethod, C2708j.m14219b(cls));
                                if (m7325k3) {
                                    m7328o3 = safeWindowLayoutComponentProvider.m7328o(getStateMethod);
                                    if (m7328o3) {
                                        z5 = true;
                                    }
                                }
                            }
                        }
                    }
                }
                return Boolean.valueOf(z5);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public final boolean m7328o(Method method) {
        return Modifier.isPublic(method.getModifiers());
    }

    /* renamed from: p */
    private final boolean m7329p(final ClassLoader classLoader) {
        return m7332s(new InterfaceC3020a<Boolean>() { // from class: androidx.window.layout.SafeWindowLayoutComponentProvider$isWindowExtensionsValid$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // p097n4.InterfaceC3020a
            public final Boolean invoke() {
                Class m7333t;
                Class windowLayoutComponentClass;
                boolean m7328o;
                boolean m7324j;
                SafeWindowLayoutComponentProvider safeWindowLayoutComponentProvider = SafeWindowLayoutComponentProvider.f5945a;
                m7333t = safeWindowLayoutComponentProvider.m7333t(classLoader);
                boolean z5 = false;
                Method getWindowLayoutComponentMethod = m7333t.getMethod("getWindowLayoutComponent", new Class[0]);
                windowLayoutComponentClass = safeWindowLayoutComponentProvider.m7335v(classLoader);
                C2706h.m14204e(getWindowLayoutComponentMethod, "getWindowLayoutComponentMethod");
                m7328o = safeWindowLayoutComponentProvider.m7328o(getWindowLayoutComponentMethod);
                if (m7328o) {
                    C2706h.m14204e(windowLayoutComponentClass, "windowLayoutComponentClass");
                    m7324j = safeWindowLayoutComponentProvider.m7324j(getWindowLayoutComponentMethod, windowLayoutComponentClass);
                    if (m7324j) {
                        z5 = true;
                    }
                }
                return Boolean.valueOf(z5);
            }
        });
    }

    /* renamed from: q */
    private final boolean m7330q(final ClassLoader classLoader) {
        return m7332s(new InterfaceC3020a<Boolean>() { // from class: androidx.window.layout.SafeWindowLayoutComponentProvider$isWindowLayoutComponentValid$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // p097n4.InterfaceC3020a
            public final Boolean invoke() {
                Class m7335v;
                boolean m7328o;
                boolean m7328o2;
                SafeWindowLayoutComponentProvider safeWindowLayoutComponentProvider = SafeWindowLayoutComponentProvider.f5945a;
                m7335v = safeWindowLayoutComponentProvider.m7335v(classLoader);
                boolean z5 = false;
                Method addListenerMethod = m7335v.getMethod("addWindowLayoutInfoListener", Activity.class, Consumer.class);
                Method removeListenerMethod = m7335v.getMethod("removeWindowLayoutInfoListener", Consumer.class);
                C2706h.m14204e(addListenerMethod, "addListenerMethod");
                m7328o = safeWindowLayoutComponentProvider.m7328o(addListenerMethod);
                if (m7328o) {
                    C2706h.m14204e(removeListenerMethod, "removeListenerMethod");
                    m7328o2 = safeWindowLayoutComponentProvider.m7328o(removeListenerMethod);
                    if (m7328o2) {
                        z5 = true;
                    }
                }
                return Boolean.valueOf(z5);
            }
        });
    }

    /* renamed from: r */
    private final boolean m7331r(final ClassLoader classLoader) {
        return m7332s(new InterfaceC3020a<Boolean>() { // from class: androidx.window.layout.SafeWindowLayoutComponentProvider$isWindowLayoutProviderValid$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // p097n4.InterfaceC3020a
            public final Boolean invoke() {
                Class m7334u;
                Class windowExtensionsClass;
                boolean m7324j;
                boolean m7328o;
                SafeWindowLayoutComponentProvider safeWindowLayoutComponentProvider = SafeWindowLayoutComponentProvider.f5945a;
                m7334u = safeWindowLayoutComponentProvider.m7334u(classLoader);
                boolean z5 = false;
                Method getWindowExtensionsMethod = m7334u.getDeclaredMethod("getWindowExtensions", new Class[0]);
                windowExtensionsClass = safeWindowLayoutComponentProvider.m7333t(classLoader);
                C2706h.m14204e(getWindowExtensionsMethod, "getWindowExtensionsMethod");
                C2706h.m14204e(windowExtensionsClass, "windowExtensionsClass");
                m7324j = safeWindowLayoutComponentProvider.m7324j(getWindowExtensionsMethod, windowExtensionsClass);
                if (m7324j) {
                    m7328o = safeWindowLayoutComponentProvider.m7328o(getWindowExtensionsMethod);
                    if (m7328o) {
                        z5 = true;
                    }
                }
                return Boolean.valueOf(z5);
            }
        });
    }

    /* renamed from: s */
    private final boolean m7332s(InterfaceC3020a<Boolean> interfaceC3020a) {
        try {
            return interfaceC3020a.invoke().booleanValue();
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t */
    public final Class<?> m7333t(ClassLoader classLoader) {
        return classLoader.loadClass("androidx.window.extensions.WindowExtensions");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u */
    public final Class<?> m7334u(ClassLoader classLoader) {
        return classLoader.loadClass("androidx.window.extensions.WindowExtensionsProvider");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: v */
    public final Class<?> m7335v(ClassLoader classLoader) {
        return classLoader.loadClass("androidx.window.extensions.layout.WindowLayoutComponent");
    }

    /* renamed from: m */
    public final WindowLayoutComponent m7336m() {
        return (WindowLayoutComponent) f5946b.getValue();
    }
}
