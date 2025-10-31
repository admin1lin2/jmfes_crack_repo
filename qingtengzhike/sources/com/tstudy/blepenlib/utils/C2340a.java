package com.tstudy.blepenlib.utils;

import android.util.Log;

/* renamed from: com.tstudy.blepenlib.utils.a */
/* loaded from: classes.dex */
public final class C2340a {

    /* renamed from: a */
    public static boolean f11238a = false;

    /* renamed from: b */
    private static String f11239b = "TstudyBle_tag";

    /* renamed from: a */
    public static void m12545a(String str) {
        if (!f11238a || str == null) {
            return;
        }
        Log.d(f11239b, str);
    }

    /* renamed from: b */
    public static void m12546b(String str) {
        if (!f11238a || str == null) {
            return;
        }
        Log.e(f11239b, str);
    }

    /* renamed from: c */
    public static void m12547c(String str) {
        if (!f11238a || str == null) {
            return;
        }
        Log.i(f11239b, str);
    }

    /* renamed from: d */
    public static void m12548d(String str) {
        if (!f11238a || str == null) {
            return;
        }
        Log.w(f11239b, str);
    }
}
