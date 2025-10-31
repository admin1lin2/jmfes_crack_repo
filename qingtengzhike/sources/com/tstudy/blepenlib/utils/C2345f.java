package com.tstudy.blepenlib.utils;

import android.content.Context;
import android.content.SharedPreferences;

/* renamed from: com.tstudy.blepenlib.utils.f */
/* loaded from: classes.dex */
public class C2345f {

    /* renamed from: a */
    private static SharedPreferences f11242a;

    /* renamed from: b */
    private static SharedPreferences.Editor f11243b;

    /* renamed from: c */
    private static C2345f f11244c;

    public C2345f(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("test", 0);
        f11242a = sharedPreferences;
        f11243b = sharedPreferences.edit();
    }

    /* renamed from: a */
    public static C2345f m12570a(Context context) {
        if (f11244c == null) {
            f11244c = new C2345f(context);
        }
        return f11244c;
    }

    /* renamed from: b */
    public String m12571b(String str) {
        return f11242a.getString(str, "");
    }

    /* renamed from: c */
    public void m12572c(String str, String str2) {
        f11243b.putString(str, str2);
        f11243b.commit();
    }
}
