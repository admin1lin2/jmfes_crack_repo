package com.tstudy.blepenlib.utils;

import android.util.Log;

/* renamed from: com.tstudy.blepenlib.utils.d */
/* loaded from: classes.dex */
public class C2343d {
    /* renamed from: a */
    public static int m12560a(int i6) {
        String str;
        switch (i6) {
            case 1:
                str = "00000010";
                break;
            case 2:
                str = "10000010";
                break;
            case 3:
                str = "00000001";
                break;
            case 4:
                str = "10000001";
                break;
            case 5:
                str = "000000100";
                break;
            case 6:
                str = "10000100";
                break;
            case 7:
                str = "00000110";
                break;
            case 8:
                str = "10000110";
                break;
            case 9:
                str = "00000111";
                break;
            case 10:
                str = "10000111";
                break;
            default:
                str = "00000000";
                break;
        }
        return Integer.parseInt(str, 2);
    }

    /* renamed from: b */
    public static String m12561b(int i6) {
        String m12557f = C2342c.m12557f(C2342c.m12554c(i6));
        byte[] bytes = m12557f.getBytes();
        Log.d("_TAG", "getPenLampStatus: " + m12557f);
        int i7 = bytes[7] + (-48);
        int i8 = bytes[6] + (-48);
        int i9 = bytes[5] + (-48);
        String str = bytes[0] + (-48) == 1 ? "闪烁" : "常亮";
        return ((i9 == 1 && i8 == 1 && i7 == 1) ? "白色" : (i9 == 1 && i8 == 1) ? "黄色" : (i9 == 1 && i7 == 1) ? "紫色" : (i7 == 1 && i8 == 1) ? "青色" : i9 == 1 ? "红色" : i8 == 1 ? "绿色" : i7 == 1 ? "蓝色" : "") + str;
    }

    /* renamed from: c */
    public static String m12562c(int i6) {
        return i6 != 1 ? i6 != 2 ? i6 != 3 ? i6 != 4 ? i6 != 5 ? "未知类型" : "笔存储满灯光" : "笔充电灯光" : "笔低电量灯光" : "笔连接灯光" : "笔开机灯光";
    }
}
