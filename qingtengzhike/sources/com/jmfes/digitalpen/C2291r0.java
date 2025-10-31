package com.jmfes.digitalpen;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.jmfes.digitalpen.r0 */
/* loaded from: classes.dex */
public class C2291r0 {

    /* renamed from: a */
    private Context f11055a;

    public C2291r0(Context context) {
        this.f11055a = context;
    }

    /* renamed from: a */
    public void m12369a() {
        SharedPreferences.Editor edit = this.f11055a.getSharedPreferences("jmfessp", 0).edit();
        edit.clear();
        edit.commit();
    }

    /* renamed from: b */
    public Map<String, String> m12370b() {
        HashMap hashMap = new HashMap();
        SharedPreferences sharedPreferences = this.f11055a.getSharedPreferences("jmfessp", 0);
        hashMap.put("account", sharedPreferences.getString("account", ""));
        hashMap.put("password", sharedPreferences.getString("password", ""));
        return hashMap;
    }

    /* renamed from: c */
    public void m12371c(String str, String str2) {
        SharedPreferences.Editor edit = this.f11055a.getSharedPreferences("jmfessp", 0).edit();
        edit.putString("account", str);
        edit.putString("password", str2);
        edit.commit();
    }
}
