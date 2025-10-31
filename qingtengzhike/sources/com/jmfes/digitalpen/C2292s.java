package com.jmfes.digitalpen;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

/* renamed from: com.jmfes.digitalpen.s */
/* loaded from: classes.dex */
public class C2292s {
    /* renamed from: a */
    public static void m12372a(String str, File file, String str2) {
        try {
            Log.e("FileUtils", file.toString());
            RandomAccessFile randomAccessFile = new RandomAccessFile(new File(file, File.separator + str2), "rwd");
            randomAccessFile.seek(0L);
            randomAccessFile.setLength(0L);
            randomAccessFile.write(str.getBytes());
            randomAccessFile.close();
        } catch (IOException unused) {
        }
    }
}
