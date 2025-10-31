package androidx.appcompat.view;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import p014c.C1358a;
import p014c.C1359b;
import p014c.C1361d;
import p014c.C1367j;

/* renamed from: androidx.appcompat.view.a */
/* loaded from: classes.dex */
public class C0147a {

    /* renamed from: a */
    private Context f548a;

    private C0147a(Context context) {
        this.f548a = context;
    }

    /* renamed from: b */
    public static C0147a m559b(Context context) {
        return new C0147a(context);
    }

    /* renamed from: a */
    public boolean m560a() {
        return this.f548a.getApplicationInfo().targetSdkVersion < 14;
    }

    /* renamed from: c */
    public int m561c() {
        return this.f548a.getResources().getDisplayMetrics().widthPixels / 2;
    }

    /* renamed from: d */
    public int m562d() {
        Configuration configuration = this.f548a.getResources().getConfiguration();
        int i6 = configuration.screenWidthDp;
        int i7 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp > 600 || i6 > 600) {
            return 5;
        }
        if (i6 > 960 && i7 > 720) {
            return 5;
        }
        if (i6 > 720 && i7 > 960) {
            return 5;
        }
        if (i6 >= 500) {
            return 4;
        }
        if (i6 > 640 && i7 > 480) {
            return 4;
        }
        if (i6 <= 480 || i7 <= 640) {
            return i6 >= 360 ? 3 : 2;
        }
        return 4;
    }

    /* renamed from: e */
    public int m563e() {
        return this.f548a.getResources().getDimensionPixelSize(C1361d.abc_action_bar_stacked_tab_max_width);
    }

    /* renamed from: f */
    public int m564f() {
        TypedArray obtainStyledAttributes = this.f548a.obtainStyledAttributes(null, C1367j.ActionBar, C1358a.actionBarStyle, 0);
        int layoutDimension = obtainStyledAttributes.getLayoutDimension(C1367j.ActionBar_height, 0);
        Resources resources = this.f548a.getResources();
        if (!m565g()) {
            layoutDimension = Math.min(layoutDimension, resources.getDimensionPixelSize(C1361d.abc_action_bar_stacked_max_height));
        }
        obtainStyledAttributes.recycle();
        return layoutDimension;
    }

    /* renamed from: g */
    public boolean m565g() {
        return this.f548a.getResources().getBoolean(C1359b.abc_action_bar_embed_tabs);
    }

    /* renamed from: h */
    public boolean m566h() {
        return true;
    }
}
