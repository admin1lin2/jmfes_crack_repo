package com.tstudy.blepenlib.utils;

import android.os.Build;
import android.text.TextUtils;
import android.widget.Toast;
import p129s3.C3323a;

/* renamed from: com.tstudy.blepenlib.utils.h */
/* loaded from: classes.dex */
public class C2347h {

    /* renamed from: a */
    private static Toast f11250a;

    /* renamed from: a */
    public static void m12575a(String str) {
        m12576b(str, 0);
    }

    /* renamed from: b */
    public static void m12576b(String str, int i6) {
        Toast toast;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            toast = Toast.makeText(C3323a.m16681l().m16695k(), str, i6);
        } else {
            Toast toast2 = f11250a;
            if (toast2 != null) {
                toast2.setText(str);
            } else {
                f11250a = Toast.makeText(C3323a.m16681l().m16695k(), str, i6);
            }
            toast = f11250a;
        }
        toast.show();
    }
}
