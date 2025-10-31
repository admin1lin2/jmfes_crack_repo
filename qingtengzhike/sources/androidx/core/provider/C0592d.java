package androidx.core.provider;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.database.Cursor;
import android.net.Uri;
import android.os.CancellationSignal;
import androidx.core.content.res.C0514e;
import androidx.core.provider.C0595g;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* renamed from: androidx.core.provider.d */
/* loaded from: classes.dex */
class C0592d {

    /* renamed from: a */
    private static final Comparator<byte[]> f3251a = new Comparator() { // from class: androidx.core.provider.c
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            int m3259g;
            m3259g = C0592d.m3259g((byte[]) obj, (byte[]) obj2);
            return m3259g;
        }
    };

    /* renamed from: androidx.core.provider.d$a */
    static class a {
        /* renamed from: a */
        static Cursor m3261a(ContentResolver contentResolver, Uri uri, String[] strArr, String str, String[] strArr2, String str2, Object obj) {
            return contentResolver.query(uri, strArr, str, strArr2, str2, (CancellationSignal) obj);
        }
    }

    /* renamed from: b */
    private static List<byte[]> m3254b(Signature[] signatureArr) {
        ArrayList arrayList = new ArrayList();
        for (Signature signature : signatureArr) {
            arrayList.add(signature.toByteArray());
        }
        return arrayList;
    }

    /* renamed from: c */
    private static boolean m3255c(List<byte[]> list, List<byte[]> list2) {
        if (list.size() != list2.size()) {
            return false;
        }
        for (int i6 = 0; i6 < list.size(); i6++) {
            if (!Arrays.equals(list.get(i6), list2.get(i6))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: d */
    private static List<List<byte[]>> m3256d(C0593e c0593e, Resources resources) {
        return c0593e.m3263b() != null ? c0593e.m3263b() : C0514e.m2970c(resources, c0593e.m3264c());
    }

    /* renamed from: e */
    static C0595g.a m3257e(Context context, C0593e c0593e, CancellationSignal cancellationSignal) {
        ProviderInfo m3258f = m3258f(context.getPackageManager(), c0593e, context.getResources());
        return m3258f == null ? C0595g.a.m3282a(1, null) : C0595g.a.m3282a(0, m3260h(context, c0593e, m3258f.authority, cancellationSignal));
    }

    /* renamed from: f */
    static ProviderInfo m3258f(PackageManager packageManager, C0593e c0593e, Resources resources) {
        String m3266e = c0593e.m3266e();
        ProviderInfo resolveContentProvider = packageManager.resolveContentProvider(m3266e, 0);
        if (resolveContentProvider == null) {
            throw new PackageManager.NameNotFoundException("No package found for authority: " + m3266e);
        }
        if (!resolveContentProvider.packageName.equals(c0593e.m3267f())) {
            throw new PackageManager.NameNotFoundException("Found content provider " + m3266e + ", but package was not " + c0593e.m3267f());
        }
        List<byte[]> m3254b = m3254b(packageManager.getPackageInfo(resolveContentProvider.packageName, 64).signatures);
        Collections.sort(m3254b, f3251a);
        List<List<byte[]>> m3256d = m3256d(c0593e, resources);
        for (int i6 = 0; i6 < m3256d.size(); i6++) {
            ArrayList arrayList = new ArrayList(m3256d.get(i6));
            Collections.sort(arrayList, f3251a);
            if (m3255c(m3254b, arrayList)) {
                return resolveContentProvider;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public static /* synthetic */ int m3259g(byte[] bArr, byte[] bArr2) {
        if (bArr.length != bArr2.length) {
            return bArr.length - bArr2.length;
        }
        for (int i6 = 0; i6 < bArr.length; i6++) {
            byte b6 = bArr[i6];
            byte b7 = bArr2[i6];
            if (b6 != b7) {
                return b6 - b7;
            }
        }
        return 0;
    }

    /* renamed from: h */
    static C0595g.b[] m3260h(Context context, C0593e c0593e, String str, CancellationSignal cancellationSignal) {
        int i6;
        boolean z5;
        ArrayList arrayList = new ArrayList();
        Uri build = new Uri.Builder().scheme("content").authority(str).build();
        Uri build2 = new Uri.Builder().scheme("content").authority(str).appendPath("file").build();
        Cursor cursor = null;
        try {
            cursor = a.m3261a(context.getContentResolver(), build, new String[]{"_id", "file_id", "font_ttc_index", "font_variation_settings", "font_weight", "font_italic", "result_code"}, "query = ?", new String[]{c0593e.m3268g()}, null, cancellationSignal);
            if (cursor != null && cursor.getCount() > 0) {
                int columnIndex = cursor.getColumnIndex("result_code");
                ArrayList arrayList2 = new ArrayList();
                int columnIndex2 = cursor.getColumnIndex("_id");
                int columnIndex3 = cursor.getColumnIndex("file_id");
                int columnIndex4 = cursor.getColumnIndex("font_ttc_index");
                int columnIndex5 = cursor.getColumnIndex("font_weight");
                int columnIndex6 = cursor.getColumnIndex("font_italic");
                while (cursor.moveToNext()) {
                    int i7 = columnIndex != -1 ? cursor.getInt(columnIndex) : 0;
                    int i8 = columnIndex4 != -1 ? cursor.getInt(columnIndex4) : 0;
                    int i9 = i7;
                    Uri withAppendedId = columnIndex3 == -1 ? ContentUris.withAppendedId(build, cursor.getLong(columnIndex2)) : ContentUris.withAppendedId(build2, cursor.getLong(columnIndex3));
                    int i10 = columnIndex5 != -1 ? cursor.getInt(columnIndex5) : 400;
                    if (columnIndex6 == -1 || cursor.getInt(columnIndex6) != 1) {
                        i6 = i9;
                        z5 = false;
                    } else {
                        i6 = i9;
                        z5 = true;
                    }
                    arrayList2.add(C0595g.b.m3285a(withAppendedId, i8, i10, z5, i6));
                }
                arrayList = arrayList2;
            }
            return (C0595g.b[]) arrayList.toArray(new C0595g.b[0]);
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
    }
}
