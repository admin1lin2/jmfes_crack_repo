package androidx.core.view;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Build;
import android.view.PointerIcon;

/* renamed from: androidx.core.view.z0 */
/* loaded from: classes.dex */
public final class C0793z0 {

    /* renamed from: a */
    private final PointerIcon f3509a;

    /* renamed from: androidx.core.view.z0$a */
    static class a {
        /* renamed from: a */
        static PointerIcon m4113a(Bitmap bitmap, float f6, float f7) {
            PointerIcon create;
            create = PointerIcon.create(bitmap, f6, f7);
            return create;
        }

        /* renamed from: b */
        static PointerIcon m4114b(Context context, int i6) {
            PointerIcon systemIcon;
            systemIcon = PointerIcon.getSystemIcon(context, i6);
            return systemIcon;
        }

        /* renamed from: c */
        static PointerIcon m4115c(Resources resources, int i6) {
            PointerIcon load;
            load = PointerIcon.load(resources, i6);
            return load;
        }
    }

    private C0793z0(PointerIcon pointerIcon) {
        this.f3509a = pointerIcon;
    }

    /* renamed from: b */
    public static C0793z0 m4111b(Context context, int i6) {
        return Build.VERSION.SDK_INT >= 24 ? new C0793z0(a.m4114b(context, i6)) : new C0793z0(null);
    }

    /* renamed from: a */
    public Object m4112a() {
        return this.f3509a;
    }
}
