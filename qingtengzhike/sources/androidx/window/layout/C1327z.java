package androidx.window.layout;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.Display;
import android.view.DisplayCutout;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.jvm.internal.C2706h;

/* renamed from: androidx.window.layout.z */
/* loaded from: classes.dex */
public final class C1327z implements InterfaceC1326y {

    /* renamed from: a */
    public static final C1327z f6022a = new C1327z();

    /* renamed from: b */
    private static final String f6023b;

    static {
        String simpleName = C1327z.class.getSimpleName();
        C2706h.m14204e(simpleName, "WindowMetricsCalculatorC…at::class.java.simpleName");
        f6023b = simpleName;
    }

    private C1327z() {
    }

    @SuppressLint({"BanUncheckedReflection"})
    /* renamed from: f */
    private final DisplayCutout m7417f(Display display) {
        try {
            Constructor<?> constructor = Class.forName("android.view.DisplayInfo").getConstructor(new Class[0]);
            constructor.setAccessible(true);
            Object newInstance = constructor.newInstance(new Object[0]);
            Method declaredMethod = display.getClass().getDeclaredMethod("getDisplayInfo", newInstance.getClass());
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(display, newInstance);
            Field declaredField = newInstance.getClass().getDeclaredField("displayCutout");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(newInstance);
            if (obj instanceof DisplayCutout) {
                return (DisplayCutout) obj;
            }
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchFieldException | NoSuchMethodException | InvocationTargetException e6) {
            Log.w(f6023b, e6);
        }
        return null;
    }

    /* renamed from: g */
    private final int m7418g(Context context) {
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier("navigation_bar_height", "dimen", "android");
        if (identifier > 0) {
            return resources.getDimensionPixelSize(identifier);
        }
        return 0;
    }

    /* renamed from: i */
    private final void m7419i(Activity activity, Rect rect) {
        activity.getWindowManager().getDefaultDisplay().getRectSize(rect);
    }

    /* renamed from: a */
    public C1325x m7420a(Activity activity) {
        C2706h.m14205f(activity, "activity");
        int i6 = Build.VERSION.SDK_INT;
        return new C1325x(i6 >= 30 ? C1306e.f5973a.m7372a(activity) : i6 >= 29 ? m7424e(activity) : i6 >= 28 ? m7423d(activity) : i6 >= 24 ? m7422c(activity) : m7421b(activity));
    }

    /* renamed from: b */
    public final Rect m7421b(Activity activity) {
        int i6;
        C2706h.m14205f(activity, "activity");
        Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
        C2706h.m14204e(defaultDisplay, "defaultDisplay");
        Point m7425h = m7425h(defaultDisplay);
        Rect rect = new Rect();
        int i7 = m7425h.x;
        if (i7 == 0 || (i6 = m7425h.y) == 0) {
            defaultDisplay.getRectSize(rect);
        } else {
            rect.right = i7;
            rect.bottom = i6;
        }
        return rect;
    }

    /* renamed from: c */
    public final Rect m7422c(Activity activity) {
        C2706h.m14205f(activity, "activity");
        Rect rect = new Rect();
        Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
        defaultDisplay.getRectSize(rect);
        if (!C1303b.f5972a.m7369a(activity)) {
            C2706h.m14204e(defaultDisplay, "defaultDisplay");
            Point m7425h = m7425h(defaultDisplay);
            int m7418g = m7418g(activity);
            int i6 = rect.bottom;
            if (i6 + m7418g == m7425h.y) {
                rect.bottom = i6 + m7418g;
            } else {
                int i7 = rect.right;
                if (i7 + m7418g == m7425h.x) {
                    rect.right = i7 + m7418g;
                }
            }
        }
        return rect;
    }

    @SuppressLint({"BanUncheckedReflection", "BlockedPrivateApi"})
    /* renamed from: d */
    public final Rect m7423d(Activity activity) {
        DisplayCutout m7417f;
        Rect rect;
        C2706h.m14205f(activity, "activity");
        Rect rect2 = new Rect();
        Configuration configuration = activity.getResources().getConfiguration();
        try {
            Field declaredField = Configuration.class.getDeclaredField("windowConfiguration");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(configuration);
            if (C1303b.f5972a.m7369a(activity)) {
                Object invoke = obj.getClass().getDeclaredMethod("getBounds", new Class[0]).invoke(obj, new Object[0]);
                if (invoke == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.graphics.Rect");
                }
                rect = (Rect) invoke;
            } else {
                Object invoke2 = obj.getClass().getDeclaredMethod("getAppBounds", new Class[0]).invoke(obj, new Object[0]);
                if (invoke2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.graphics.Rect");
                }
                rect = (Rect) invoke2;
            }
            rect2.set(rect);
        } catch (IllegalAccessException | NoSuchFieldException | NoSuchMethodException | InvocationTargetException e6) {
            Log.w(f6023b, e6);
            m7419i(activity, rect2);
        }
        Display currentDisplay = activity.getWindowManager().getDefaultDisplay();
        Point point = new Point();
        C1307f c1307f = C1307f.f5974a;
        C2706h.m14204e(currentDisplay, "currentDisplay");
        c1307f.m7373a(currentDisplay, point);
        C1303b c1303b = C1303b.f5972a;
        if (!c1303b.m7369a(activity)) {
            int m7418g = m7418g(activity);
            int i6 = rect2.bottom;
            if (i6 + m7418g == point.y) {
                rect2.bottom = i6 + m7418g;
            } else {
                int i7 = rect2.right;
                if (i7 + m7418g == point.x) {
                    rect2.right = i7 + m7418g;
                } else if (rect2.left == m7418g) {
                    rect2.left = 0;
                }
            }
        }
        if ((rect2.width() < point.x || rect2.height() < point.y) && !c1303b.m7369a(activity) && (m7417f = m7417f(currentDisplay)) != null) {
            int i8 = rect2.left;
            C1308g c1308g = C1308g.f5975a;
            if (i8 == c1308g.m7375b(m7417f)) {
                rect2.left = 0;
            }
            if (point.x - rect2.right == c1308g.m7376c(m7417f)) {
                rect2.right += c1308g.m7376c(m7417f);
            }
            if (rect2.top == c1308g.m7377d(m7417f)) {
                rect2.top = 0;
            }
            if (point.y - rect2.bottom == c1308g.m7374a(m7417f)) {
                rect2.bottom += c1308g.m7374a(m7417f);
            }
        }
        return rect2;
    }

    @SuppressLint({"BanUncheckedReflection", "BlockedPrivateApi"})
    /* renamed from: e */
    public final Rect m7424e(Activity activity) {
        C2706h.m14205f(activity, "activity");
        Configuration configuration = activity.getResources().getConfiguration();
        try {
            Field declaredField = Configuration.class.getDeclaredField("windowConfiguration");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(configuration);
            Object invoke = obj.getClass().getDeclaredMethod("getBounds", new Class[0]).invoke(obj, new Object[0]);
            if (invoke != null) {
                return new Rect((Rect) invoke);
            }
            throw new NullPointerException("null cannot be cast to non-null type android.graphics.Rect");
        } catch (IllegalAccessException | NoSuchFieldException | NoSuchMethodException | InvocationTargetException e6) {
            Log.w(f6023b, e6);
            return m7423d(activity);
        }
    }

    /* renamed from: h */
    public final Point m7425h(Display display) {
        C2706h.m14205f(display, "display");
        Point point = new Point();
        C1307f.f5974a.m7373a(display, point);
        return point;
    }
}
