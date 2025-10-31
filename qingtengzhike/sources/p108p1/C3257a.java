package p108p1;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import androidx.appcompat.view.C0150d;
import androidx.core.content.C0502a;
import androidx.core.content.res.C0517h;
import p022d.C2348a;

/* renamed from: p1.a */
/* loaded from: classes.dex */
public final class C3257a {

    /* renamed from: a */
    private static volatile boolean f14064a = true;

    /* renamed from: a */
    public static Drawable m16505a(Context context, int i6, Resources.Theme theme) {
        return m16507c(context, context, i6, theme);
    }

    /* renamed from: b */
    public static Drawable m16506b(Context context, Context context2, int i6) {
        return m16507c(context, context2, i6, null);
    }

    /* renamed from: c */
    private static Drawable m16507c(Context context, Context context2, int i6, Resources.Theme theme) {
        try {
            if (f14064a) {
                return m16509e(context2, i6, theme);
            }
        } catch (Resources.NotFoundException unused) {
        } catch (IllegalStateException e6) {
            if (context.getPackageName().equals(context2.getPackageName())) {
                throw e6;
            }
            return C0502a.m2899d(context2, i6);
        } catch (NoClassDefFoundError unused2) {
            f14064a = false;
        }
        if (theme == null) {
            theme = context2.getTheme();
        }
        return m16508d(context2, i6, theme);
    }

    /* renamed from: d */
    private static Drawable m16508d(Context context, int i6, Resources.Theme theme) {
        return C0517h.m2999e(context.getResources(), i6, theme);
    }

    /* renamed from: e */
    private static Drawable m16509e(Context context, int i6, Resources.Theme theme) {
        if (theme != null) {
            context = new C0150d(context, theme);
        }
        return C2348a.m12578b(context, i6);
    }
}
