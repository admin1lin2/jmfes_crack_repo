package p031e1;

import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;

/* renamed from: e1.d */
/* loaded from: classes.dex */
final class C2408d {

    /* renamed from: a */
    static final Charset f11727a = Charset.forName("US-ASCII");

    /* renamed from: b */
    static final Charset f11728b = Charset.forName("UTF-8");

    /* renamed from: a */
    static void m13161a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e6) {
                throw e6;
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: b */
    static void m13162b(File file) {
        File[] listFiles = file.listFiles();
        if (listFiles == null) {
            throw new IOException("not a readable directory: " + file);
        }
        for (File file2 : listFiles) {
            if (file2.isDirectory()) {
                m13162b(file2);
            }
            if (!file2.delete()) {
                throw new IOException("failed to delete file: " + file2);
            }
        }
    }
}
