package p004a3;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Typeface;
import android.os.Build;
import p143v.C3425a;

/* renamed from: a3.j */
/* loaded from: classes.dex */
public class C0020j {
    /* renamed from: a */
    public static Typeface m133a(Context context, Typeface typeface) {
        return m134b(context.getResources().getConfiguration(), typeface);
    }

    /* renamed from: b */
    public static Typeface m134b(Configuration configuration, Typeface typeface) {
        int i6;
        int i7;
        int weight;
        int i8;
        Typeface create;
        if (Build.VERSION.SDK_INT < 31) {
            return null;
        }
        i6 = configuration.fontWeightAdjustment;
        if (i6 == Integer.MAX_VALUE) {
            return null;
        }
        i7 = configuration.fontWeightAdjustment;
        if (i7 == 0 || typeface == null) {
            return null;
        }
        weight = typeface.getWeight();
        i8 = configuration.fontWeightAdjustment;
        create = Typeface.create(typeface, C3425a.m16976b(weight + i8, 1, 1000), typeface.isItalic());
        return create;
    }
}
