package com.jmfes.digitalpen;

import android.content.ContentValues;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.util.Log;
import java.io.File;

/* renamed from: com.jmfes.digitalpen.q0 */
/* loaded from: classes.dex */
public class C2289q0 {

    /* renamed from: a */
    private static String f11044a = "";

    /* renamed from: b */
    public static ContentValues m12358b(Context context) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", f11044a + ".png");
        contentValues.put("mime_type", "image/png");
        contentValues.put("relative_path", Environment.DIRECTORY_DCIM + File.separator + "jmfes");
        contentValues.put("is_pending", (Integer) 1);
        contentValues.put("datetaken", Long.valueOf(System.currentTimeMillis()));
        contentValues.put("date_modified", Long.valueOf(System.currentTimeMillis()));
        contentValues.put("date_added", Long.valueOf(System.currentTimeMillis()));
        contentValues.put("height", (Integer) 1800);
        contentValues.put("width", (Integer) 900);
        return contentValues;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static /* synthetic */ void m12359c(String str, Uri uri) {
        Log.d("SaveUtils", "saveImgToAlbum: " + str + " " + uri);
    }

    /* renamed from: d */
    public static boolean m12360d(Context context, Bitmap bitmap) {
        f11044a = "lockscreen_wallpaper_custom";
        if (bitmap == null) {
            return false;
        }
        return Build.VERSION.SDK_INT < 29 ? m12362f(context, bitmap) : m12361e(context, bitmap);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x007f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean m12361e(android.content.Context r7, android.graphics.Bitmap r8) {
        /*
            java.lang.String r0 = android.os.Environment.getExternalStorageState()
            java.lang.String r1 = android.os.Environment.DIRECTORY_PICTURES
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto Lf
            android.net.Uri r0 = android.provider.MediaStore.Images.Media.EXTERNAL_CONTENT_URI
            goto L11
        Lf:
            android.net.Uri r0 = android.provider.MediaStore.Images.Media.INTERNAL_CONTENT_URI
        L11:
            android.content.ContentValues r1 = m12358b(r7)
            android.content.ContentResolver r2 = r7.getContentResolver()
            android.net.Uri r0 = r2.insert(r0, r1)
            r2 = 0
            if (r0 != 0) goto L21
            return r2
        L21:
            java.lang.String r3 = r1.toString()
            java.lang.String r4 = "URI"
            android.util.Log.d(r4, r3)
            java.lang.String r3 = r0.toString()
            android.util.Log.d(r4, r3)
            r3 = 0
            android.content.ContentResolver r4 = r7.getContentResolver()     // Catch: java.lang.Throwable -> L62 java.lang.Exception -> L64
            java.io.OutputStream r4 = r4.openOutputStream(r0)     // Catch: java.lang.Throwable -> L62 java.lang.Exception -> L64
            android.graphics.Bitmap$CompressFormat r5 = android.graphics.Bitmap.CompressFormat.PNG     // Catch: java.lang.Exception -> L60 java.lang.Throwable -> L7b
            r6 = 100
            r8.compress(r5, r6, r4)     // Catch: java.lang.Exception -> L60 java.lang.Throwable -> L7b
            r1.clear()     // Catch: java.lang.Exception -> L60 java.lang.Throwable -> L7b
            java.lang.String r8 = "is_pending"
            java.lang.Integer r5 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Exception -> L60 java.lang.Throwable -> L7b
            r1.put(r8, r5)     // Catch: java.lang.Exception -> L60 java.lang.Throwable -> L7b
            android.content.ContentResolver r8 = r7.getContentResolver()     // Catch: java.lang.Exception -> L60 java.lang.Throwable -> L7b
            r8.update(r0, r1, r3, r3)     // Catch: java.lang.Exception -> L60 java.lang.Throwable -> L7b
            if (r4 == 0) goto L5e
            r4.close()     // Catch: java.io.IOException -> L5a
            goto L5e
        L5a:
            r7 = move-exception
            r7.printStackTrace()
        L5e:
            r7 = 1
            return r7
        L60:
            r8 = move-exception
            goto L66
        L62:
            r7 = move-exception
            goto L7d
        L64:
            r8 = move-exception
            r4 = r3
        L66:
            android.content.ContentResolver r7 = r7.getContentResolver()     // Catch: java.lang.Throwable -> L7b
            r7.delete(r0, r3, r3)     // Catch: java.lang.Throwable -> L7b
            r8.printStackTrace()     // Catch: java.lang.Throwable -> L7b
            if (r4 == 0) goto L7a
            r4.close()     // Catch: java.io.IOException -> L76
            goto L7a
        L76:
            r7 = move-exception
            r7.printStackTrace()
        L7a:
            return r2
        L7b:
            r7 = move-exception
            r3 = r4
        L7d:
            if (r3 == 0) goto L87
            r3.close()     // Catch: java.io.IOException -> L83
            goto L87
        L83:
            r8 = move-exception
            r8.printStackTrace()
        L87:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jmfes.digitalpen.C2289q0.m12361e(android.content.Context, android.graphics.Bitmap):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0076 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean m12362f(android.content.Context r6, android.graphics.Bitmap r7) {
        /*
            java.lang.String r0 = android.os.Environment.DIRECTORY_PICTURES
            java.io.File r0 = android.os.Environment.getExternalStoragePublicDirectory(r0)
            java.io.File r1 = new java.io.File
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = java.io.File.separator
            r2.append(r3)
            java.lang.String r3 = com.jmfes.digitalpen.C2289q0.f11044a
            r2.append(r3)
            java.lang.String r3 = ".png"
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.<init>(r0, r2)
            r0 = 0
            r2 = 0
            java.lang.String r3 = "destFile"
            java.lang.String r4 = r1.toString()     // Catch: java.lang.Throwable -> L6d java.io.IOException -> L6f
            android.util.Log.e(r3, r4)     // Catch: java.lang.Throwable -> L6d java.io.IOException -> L6f
            boolean r3 = r1.exists()     // Catch: java.lang.Throwable -> L6d java.io.IOException -> L6f
            if (r3 != 0) goto L3e
            java.io.File r3 = r1.getParentFile()     // Catch: java.lang.Throwable -> L6d java.io.IOException -> L6f
            r3.mkdirs()     // Catch: java.lang.Throwable -> L6d java.io.IOException -> L6f
            r1.createNewFile()     // Catch: java.lang.Throwable -> L6d java.io.IOException -> L6f
        L3e:
            java.io.BufferedOutputStream r3 = new java.io.BufferedOutputStream     // Catch: java.lang.Throwable -> L6d java.io.IOException -> L6f
            java.io.FileOutputStream r4 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L6d java.io.IOException -> L6f
            r4.<init>(r1)     // Catch: java.lang.Throwable -> L6d java.io.IOException -> L6f
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L6d java.io.IOException -> L6f
            android.graphics.Bitmap$CompressFormat r0 = android.graphics.Bitmap.CompressFormat.PNG     // Catch: java.lang.Throwable -> L67 java.io.IOException -> L6a
            r4 = 100
            boolean r0 = r7.compress(r0, r4, r3)     // Catch: java.lang.Throwable -> L67 java.io.IOException -> L6a
            boolean r4 = r7.isRecycled()     // Catch: java.io.IOException -> L62 java.lang.Throwable -> L67
            if (r4 != 0) goto L59
            r7.recycle()     // Catch: java.io.IOException -> L62 java.lang.Throwable -> L67
        L59:
            r3.close()     // Catch: java.io.IOException -> L5d
            goto L7f
        L5d:
            r7 = move-exception
            r7.printStackTrace()
            goto L7f
        L62:
            r7 = move-exception
            r5 = r3
            r3 = r0
            r0 = r5
            goto L71
        L67:
            r6 = move-exception
            r0 = r3
            goto L97
        L6a:
            r7 = move-exception
            r0 = r3
            goto L70
        L6d:
            r6 = move-exception
            goto L97
        L6f:
            r7 = move-exception
        L70:
            r3 = 0
        L71:
            r7.printStackTrace()     // Catch: java.lang.Throwable -> L6d
            if (r0 == 0) goto L7e
            r0.close()     // Catch: java.io.IOException -> L7a
            goto L7e
        L7a:
            r7 = move-exception
            r7.printStackTrace()
        L7e:
            r0 = r3
        L7f:
            r7 = 1
            java.lang.String[] r7 = new java.lang.String[r7]
            java.lang.String r1 = r1.getAbsolutePath()
            r7[r2] = r1
            java.lang.String r1 = "image/*"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            com.jmfes.digitalpen.p0 r2 = new com.jmfes.digitalpen.p0
            r2.<init>()
            android.media.MediaScannerConnection.scanFile(r6, r7, r1, r2)
            return r0
        L97:
            if (r0 == 0) goto La1
            r0.close()     // Catch: java.io.IOException -> L9d
            goto La1
        L9d:
            r7 = move-exception
            r7.printStackTrace()
        La1:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jmfes.digitalpen.C2289q0.m12362f(android.content.Context, android.graphics.Bitmap):boolean");
    }
}
