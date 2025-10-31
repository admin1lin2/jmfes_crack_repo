package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.os.Parcelable;
import androidx.versionedparcelable.AbstractC1247a;

/* loaded from: classes.dex */
public class IconCompatParcelizer {
    public static IconCompat read(AbstractC1247a abstractC1247a) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.f3179a = abstractC1247a.m7135p(iconCompat.f3179a, 1);
        iconCompat.f3181c = abstractC1247a.m7129j(iconCompat.f3181c, 2);
        iconCompat.f3182d = abstractC1247a.m7137r(iconCompat.f3182d, 3);
        iconCompat.f3183e = abstractC1247a.m7135p(iconCompat.f3183e, 4);
        iconCompat.f3184f = abstractC1247a.m7135p(iconCompat.f3184f, 5);
        iconCompat.f3185g = (ColorStateList) abstractC1247a.m7137r(iconCompat.f3185g, 6);
        iconCompat.f3187i = abstractC1247a.m7139t(iconCompat.f3187i, 7);
        iconCompat.f3188j = abstractC1247a.m7139t(iconCompat.f3188j, 8);
        iconCompat.m3083f();
        return iconCompat;
    }

    public static void write(IconCompat iconCompat, AbstractC1247a abstractC1247a) {
        abstractC1247a.m7143x(true, true);
        iconCompat.m3084g(abstractC1247a.m7125f());
        int i6 = iconCompat.f3179a;
        if (-1 != i6) {
            abstractC1247a.m7115F(i6, 1);
        }
        byte[] bArr = iconCompat.f3181c;
        if (bArr != null) {
            abstractC1247a.m7111B(bArr, 2);
        }
        Parcelable parcelable = iconCompat.f3182d;
        if (parcelable != null) {
            abstractC1247a.m7117H(parcelable, 3);
        }
        int i7 = iconCompat.f3183e;
        if (i7 != 0) {
            abstractC1247a.m7115F(i7, 4);
        }
        int i8 = iconCompat.f3184f;
        if (i8 != 0) {
            abstractC1247a.m7115F(i8, 5);
        }
        ColorStateList colorStateList = iconCompat.f3185g;
        if (colorStateList != null) {
            abstractC1247a.m7117H(colorStateList, 6);
        }
        String str = iconCompat.f3187i;
        if (str != null) {
            abstractC1247a.m7119J(str, 7);
        }
        String str2 = iconCompat.f3188j;
        if (str2 != null) {
            abstractC1247a.m7119J(str2, 8);
        }
    }
}
