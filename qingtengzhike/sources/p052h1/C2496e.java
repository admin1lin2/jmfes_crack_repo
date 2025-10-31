package p052h1;

import android.content.ContentResolver;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.bumptech.glide.load.C1395a;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import p059i1.InterfaceC2522b;

/* renamed from: h1.e */
/* loaded from: classes.dex */
class C2496e {

    /* renamed from: f */
    private static final C2492a f11913f = new C2492a();

    /* renamed from: a */
    private final C2492a f11914a;

    /* renamed from: b */
    private final InterfaceC2495d f11915b;

    /* renamed from: c */
    private final InterfaceC2522b f11916c;

    /* renamed from: d */
    private final ContentResolver f11917d;

    /* renamed from: e */
    private final List<ImageHeaderParser> f11918e;

    C2496e(List<ImageHeaderParser> list, C2492a c2492a, InterfaceC2495d interfaceC2495d, InterfaceC2522b interfaceC2522b, ContentResolver contentResolver) {
        this.f11914a = c2492a;
        this.f11915b = interfaceC2495d;
        this.f11916c = interfaceC2522b;
        this.f11917d = contentResolver;
        this.f11918e = list;
    }

    C2496e(List<ImageHeaderParser> list, InterfaceC2495d interfaceC2495d, InterfaceC2522b interfaceC2522b, ContentResolver contentResolver) {
        this(list, f11913f, interfaceC2495d, interfaceC2522b, contentResolver);
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0048: MOVE (r1 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:26:0x0048 */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004b  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String m13364b(android.net.Uri r7) {
        /*
            r6 = this;
            java.lang.String r0 = "ThumbStreamOpener"
            r1 = 0
            h1.d r2 = r6.f11915b     // Catch: java.lang.Throwable -> L22 java.lang.SecurityException -> L24
            android.database.Cursor r2 = r2.mo13363a(r7)     // Catch: java.lang.Throwable -> L22 java.lang.SecurityException -> L24
            if (r2 == 0) goto L1c
            boolean r3 = r2.moveToFirst()     // Catch: java.lang.SecurityException -> L1a java.lang.Throwable -> L47
            if (r3 == 0) goto L1c
            r3 = 0
            java.lang.String r7 = r2.getString(r3)     // Catch: java.lang.SecurityException -> L1a java.lang.Throwable -> L47
            r2.close()
            return r7
        L1a:
            r3 = move-exception
            goto L26
        L1c:
            if (r2 == 0) goto L21
            r2.close()
        L21:
            return r1
        L22:
            r7 = move-exception
            goto L49
        L24:
            r3 = move-exception
            r2 = r1
        L26:
            r4 = 3
            boolean r4 = android.util.Log.isLoggable(r0, r4)     // Catch: java.lang.Throwable -> L47
            if (r4 == 0) goto L41
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L47
            r4.<init>()     // Catch: java.lang.Throwable -> L47
            java.lang.String r5 = "Failed to query for thumbnail for Uri: "
            r4.append(r5)     // Catch: java.lang.Throwable -> L47
            r4.append(r7)     // Catch: java.lang.Throwable -> L47
            java.lang.String r7 = r4.toString()     // Catch: java.lang.Throwable -> L47
            android.util.Log.d(r0, r7, r3)     // Catch: java.lang.Throwable -> L47
        L41:
            if (r2 == 0) goto L46
            r2.close()
        L46:
            return r1
        L47:
            r7 = move-exception
            r1 = r2
        L49:
            if (r1 == 0) goto L4e
            r1.close()
        L4e:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p052h1.C2496e.m13364b(android.net.Uri):java.lang.String");
    }

    /* renamed from: c */
    private boolean m13365c(File file) {
        return this.f11914a.m13351a(file) && 0 < this.f11914a.m13353c(file);
    }

    /* renamed from: a */
    int m13366a(Uri uri) {
        InputStream inputStream = null;
        try {
            try {
                inputStream = this.f11917d.openInputStream(uri);
                int m7719b = C1395a.m7719b(this.f11918e, inputStream, this.f11916c);
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException unused) {
                    }
                }
                return m7719b;
            } catch (IOException | NullPointerException e6) {
                if (Log.isLoggable("ThumbStreamOpener", 3)) {
                    Log.d("ThumbStreamOpener", "Failed to open uri: " + uri, e6);
                }
                if (inputStream == null) {
                    return -1;
                }
                try {
                    inputStream.close();
                    return -1;
                } catch (IOException unused2) {
                    return -1;
                }
            }
        } catch (Throwable th) {
            if (0 != 0) {
                try {
                    inputStream.close();
                } catch (IOException unused3) {
                }
            }
            throw th;
        }
    }

    /* renamed from: d */
    public InputStream m13367d(Uri uri) {
        String m13364b = m13364b(uri);
        if (TextUtils.isEmpty(m13364b)) {
            return null;
        }
        File m13352b = this.f11914a.m13352b(m13364b);
        if (!m13365c(m13352b)) {
            return null;
        }
        Uri fromFile = Uri.fromFile(m13352b);
        try {
            return this.f11917d.openInputStream(fromFile);
        } catch (NullPointerException e6) {
            throw ((FileNotFoundException) new FileNotFoundException("NPE opening uri: " + uri + " -> " + fromFile).initCause(e6));
        }
    }
}
