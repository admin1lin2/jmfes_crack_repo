package androidx.fragment.app;

import android.util.Log;
import java.io.Writer;

/* renamed from: androidx.fragment.app.d0 */
/* loaded from: classes.dex */
final class C0913d0 extends Writer {

    /* renamed from: c */
    private final String f4081c;

    /* renamed from: f */
    private StringBuilder f4082f = new StringBuilder(128);

    C0913d0(String str) {
        this.f4081c = str;
    }

    /* renamed from: c */
    private void m4969c() {
        if (this.f4082f.length() > 0) {
            Log.d(this.f4081c, this.f4082f.toString());
            StringBuilder sb = this.f4082f;
            sb.delete(0, sb.length());
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        m4969c();
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        m4969c();
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i6, int i7) {
        for (int i8 = 0; i8 < i7; i8++) {
            char c6 = cArr[i6 + i8];
            if (c6 == '\n') {
                m4969c();
            } else {
                this.f4082f.append(c6);
            }
        }
    }
}
