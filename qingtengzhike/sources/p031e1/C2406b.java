package p031e1;

import android.annotation.TargetApi;
import android.os.Build;
import android.os.StrictMode;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: e1.b */
/* loaded from: classes.dex */
public final class C2406b implements Closeable {

    /* renamed from: c */
    private final File f11689c;

    /* renamed from: f */
    private final File f11690f;

    /* renamed from: g */
    private final File f11691g;

    /* renamed from: h */
    private final File f11692h;

    /* renamed from: i */
    private final int f11693i;

    /* renamed from: j */
    private long f11694j;

    /* renamed from: k */
    private final int f11695k;

    /* renamed from: m */
    private Writer f11697m;

    /* renamed from: o */
    private int f11699o;

    /* renamed from: l */
    private long f11696l = 0;

    /* renamed from: n */
    private final LinkedHashMap<String, d> f11698n = new LinkedHashMap<>(0, 0.75f, true);

    /* renamed from: p */
    private long f11700p = 0;

    /* renamed from: q */
    final ThreadPoolExecutor f11701q = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new b(null));

    /* renamed from: r */
    private final Callable<Void> f11702r = new a();

    /* renamed from: e1.b$a */
    class a implements Callable<Void> {
        a() {
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            synchronized (C2406b.this) {
                if (C2406b.this.f11697m == null) {
                    return null;
                }
                C2406b.this.m13119Q();
                if (C2406b.this.m13112I()) {
                    C2406b.this.m13117N();
                    C2406b.this.f11699o = 0;
                }
                return null;
            }
        }
    }

    /* renamed from: e1.b$b */
    private static final class b implements ThreadFactory {
        private b() {
        }

        /* synthetic */ b(a aVar) {
            this();
        }

        @Override // java.util.concurrent.ThreadFactory
        public synchronized Thread newThread(Runnable runnable) {
            Thread thread;
            thread = new Thread(runnable, "glide-disk-lru-cache-thread");
            thread.setPriority(1);
            return thread;
        }
    }

    /* renamed from: e1.b$c */
    public final class c {

        /* renamed from: a */
        private final d f11704a;

        /* renamed from: b */
        private final boolean[] f11705b;

        /* renamed from: c */
        private boolean f11706c;

        private c(d dVar) {
            this.f11704a = dVar;
            this.f11705b = dVar.f11712e ? null : new boolean[C2406b.this.f11695k];
        }

        /* synthetic */ c(C2406b c2406b, d dVar, a aVar) {
            this(dVar);
        }

        /* renamed from: a */
        public void m13138a() {
            C2406b.this.m13130y(this, false);
        }

        /* renamed from: b */
        public void m13139b() {
            if (this.f11706c) {
                return;
            }
            try {
                m13138a();
            } catch (IOException unused) {
            }
        }

        /* renamed from: e */
        public void m13140e() {
            C2406b.this.m13130y(this, true);
            this.f11706c = true;
        }

        /* renamed from: f */
        public File m13141f(int i6) {
            File m13154k;
            synchronized (C2406b.this) {
                if (this.f11704a.f11713f != this) {
                    throw new IllegalStateException();
                }
                if (!this.f11704a.f11712e) {
                    this.f11705b[i6] = true;
                }
                m13154k = this.f11704a.m13154k(i6);
                C2406b.this.f11689c.mkdirs();
            }
            return m13154k;
        }
    }

    /* renamed from: e1.b$d */
    private final class d {

        /* renamed from: a */
        private final String f11708a;

        /* renamed from: b */
        private final long[] f11709b;

        /* renamed from: c */
        File[] f11710c;

        /* renamed from: d */
        File[] f11711d;

        /* renamed from: e */
        private boolean f11712e;

        /* renamed from: f */
        private c f11713f;

        /* renamed from: g */
        private long f11714g;

        private d(String str) {
            this.f11708a = str;
            this.f11709b = new long[C2406b.this.f11695k];
            this.f11710c = new File[C2406b.this.f11695k];
            this.f11711d = new File[C2406b.this.f11695k];
            StringBuilder sb = new StringBuilder(str);
            sb.append('.');
            int length = sb.length();
            for (int i6 = 0; i6 < C2406b.this.f11695k; i6++) {
                sb.append(i6);
                this.f11710c[i6] = new File(C2406b.this.f11689c, sb.toString());
                sb.append(".tmp");
                this.f11711d[i6] = new File(C2406b.this.f11689c, sb.toString());
                sb.setLength(length);
            }
        }

        /* synthetic */ d(C2406b c2406b, String str, a aVar) {
            this(str);
        }

        /* renamed from: m */
        private IOException m13151m(String[] strArr) {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: n */
        public void m13152n(String[] strArr) {
            if (strArr.length != C2406b.this.f11695k) {
                throw m13151m(strArr);
            }
            for (int i6 = 0; i6 < strArr.length; i6++) {
                try {
                    this.f11709b[i6] = Long.parseLong(strArr[i6]);
                } catch (NumberFormatException unused) {
                    throw m13151m(strArr);
                }
            }
        }

        /* renamed from: j */
        public File m13153j(int i6) {
            return this.f11710c[i6];
        }

        /* renamed from: k */
        public File m13154k(int i6) {
            return this.f11711d[i6];
        }

        /* renamed from: l */
        public String m13155l() {
            StringBuilder sb = new StringBuilder();
            for (long j6 : this.f11709b) {
                sb.append(' ');
                sb.append(j6);
            }
            return sb.toString();
        }
    }

    /* renamed from: e1.b$e */
    public final class e {

        /* renamed from: a */
        private final String f11716a;

        /* renamed from: b */
        private final long f11717b;

        /* renamed from: c */
        private final long[] f11718c;

        /* renamed from: d */
        private final File[] f11719d;

        private e(String str, long j6, File[] fileArr, long[] jArr) {
            this.f11716a = str;
            this.f11717b = j6;
            this.f11719d = fileArr;
            this.f11718c = jArr;
        }

        /* synthetic */ e(C2406b c2406b, String str, long j6, File[] fileArr, long[] jArr, a aVar) {
            this(str, j6, fileArr, jArr);
        }

        /* renamed from: a */
        public File m13156a(int i6) {
            return this.f11719d[i6];
        }
    }

    private C2406b(File file, int i6, int i7, long j6) {
        this.f11689c = file;
        this.f11693i = i6;
        this.f11690f = new File(file, "journal");
        this.f11691g = new File(file, "journal.tmp");
        this.f11692h = new File(file, "journal.bkp");
        this.f11695k = i7;
        this.f11694j = j6;
    }

    /* renamed from: D */
    private static void m13109D(File file) {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    /* renamed from: F */
    private synchronized c m13110F(String str, long j6) {
        m13128s();
        d dVar = this.f11698n.get(str);
        a aVar = null;
        if (j6 != -1 && (dVar == null || dVar.f11714g != j6)) {
            return null;
        }
        if (dVar == null) {
            dVar = new d(this, str, aVar);
            this.f11698n.put(str, dVar);
        } else if (dVar.f11713f != null) {
            return null;
        }
        c cVar = new c(this, dVar, aVar);
        dVar.f11713f = cVar;
        this.f11697m.append((CharSequence) "DIRTY");
        this.f11697m.append(' ');
        this.f11697m.append((CharSequence) str);
        this.f11697m.append('\n');
        m13111G(this.f11697m);
        return cVar;
    }

    @TargetApi(26)
    /* renamed from: G */
    private static void m13111G(Writer writer) {
        StrictMode.ThreadPolicy.Builder permitUnbufferedIo;
        if (Build.VERSION.SDK_INT < 26) {
            writer.flush();
            return;
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        permitUnbufferedIo = new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo();
        StrictMode.setThreadPolicy(permitUnbufferedIo.build());
        try {
            writer.flush();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: I */
    public boolean m13112I() {
        int i6 = this.f11699o;
        return i6 >= 2000 && i6 >= this.f11698n.size();
    }

    /* renamed from: J */
    public static C2406b m13113J(File file, int i6, int i7, long j6) {
        if (j6 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        if (i7 <= 0) {
            throw new IllegalArgumentException("valueCount <= 0");
        }
        File file2 = new File(file, "journal.bkp");
        if (file2.exists()) {
            File file3 = new File(file, "journal");
            if (file3.exists()) {
                file2.delete();
            } else {
                m13118P(file2, file3, false);
            }
        }
        C2406b c2406b = new C2406b(file, i6, i7, j6);
        if (c2406b.f11690f.exists()) {
            try {
                c2406b.m13115L();
                c2406b.m13114K();
                return c2406b;
            } catch (IOException e6) {
                System.out.println("DiskLruCache " + file + " is corrupt: " + e6.getMessage() + ", removing");
                c2406b.m13131C();
            }
        }
        file.mkdirs();
        C2406b c2406b2 = new C2406b(file, i6, i7, j6);
        c2406b2.m13117N();
        return c2406b2;
    }

    /* renamed from: K */
    private void m13114K() {
        m13109D(this.f11691g);
        Iterator<d> it = this.f11698n.values().iterator();
        while (it.hasNext()) {
            d next = it.next();
            int i6 = 0;
            if (next.f11713f == null) {
                while (i6 < this.f11695k) {
                    this.f11696l += next.f11709b[i6];
                    i6++;
                }
            } else {
                next.f11713f = null;
                while (i6 < this.f11695k) {
                    m13109D(next.m13153j(i6));
                    m13109D(next.m13154k(i6));
                    i6++;
                }
                it.remove();
            }
        }
    }

    /* renamed from: L */
    private void m13115L() {
        C2407c c2407c = new C2407c(new FileInputStream(this.f11690f), C2408d.f11727a);
        try {
            String m13160h = c2407c.m13160h();
            String m13160h2 = c2407c.m13160h();
            String m13160h3 = c2407c.m13160h();
            String m13160h4 = c2407c.m13160h();
            String m13160h5 = c2407c.m13160h();
            if (!"libcore.io.DiskLruCache".equals(m13160h) || !"1".equals(m13160h2) || !Integer.toString(this.f11693i).equals(m13160h3) || !Integer.toString(this.f11695k).equals(m13160h4) || !"".equals(m13160h5)) {
                throw new IOException("unexpected journal header: [" + m13160h + ", " + m13160h2 + ", " + m13160h4 + ", " + m13160h5 + "]");
            }
            int i6 = 0;
            while (true) {
                try {
                    m13116M(c2407c.m13160h());
                    i6++;
                } catch (EOFException unused) {
                    this.f11699o = i6 - this.f11698n.size();
                    if (c2407c.m13159g()) {
                        m13117N();
                    } else {
                        this.f11697m = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f11690f, true), C2408d.f11727a));
                    }
                    C2408d.m13161a(c2407c);
                    return;
                }
            }
        } catch (Throwable th) {
            C2408d.m13161a(c2407c);
            throw th;
        }
    }

    /* renamed from: M */
    private void m13116M(String str) {
        String substring;
        int indexOf = str.indexOf(32);
        if (indexOf == -1) {
            throw new IOException("unexpected journal line: " + str);
        }
        int i6 = indexOf + 1;
        int indexOf2 = str.indexOf(32, i6);
        if (indexOf2 == -1) {
            substring = str.substring(i6);
            if (indexOf == 6 && str.startsWith("REMOVE")) {
                this.f11698n.remove(substring);
                return;
            }
        } else {
            substring = str.substring(i6, indexOf2);
        }
        d dVar = this.f11698n.get(substring);
        a aVar = null;
        if (dVar == null) {
            dVar = new d(this, substring, aVar);
            this.f11698n.put(substring, dVar);
        }
        if (indexOf2 != -1 && indexOf == 5 && str.startsWith("CLEAN")) {
            String[] split = str.substring(indexOf2 + 1).split(" ");
            dVar.f11712e = true;
            dVar.f11713f = null;
            dVar.m13152n(split);
            return;
        }
        if (indexOf2 == -1 && indexOf == 5 && str.startsWith("DIRTY")) {
            dVar.f11713f = new c(this, dVar, aVar);
            return;
        }
        if (indexOf2 == -1 && indexOf == 4 && str.startsWith("READ")) {
            return;
        }
        throw new IOException("unexpected journal line: " + str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N */
    public synchronized void m13117N() {
        Writer writer = this.f11697m;
        if (writer != null) {
            m13129u(writer);
        }
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f11691g), C2408d.f11727a));
        try {
            bufferedWriter.write("libcore.io.DiskLruCache");
            bufferedWriter.write("\n");
            bufferedWriter.write("1");
            bufferedWriter.write("\n");
            bufferedWriter.write(Integer.toString(this.f11693i));
            bufferedWriter.write("\n");
            bufferedWriter.write(Integer.toString(this.f11695k));
            bufferedWriter.write("\n");
            bufferedWriter.write("\n");
            for (d dVar : this.f11698n.values()) {
                bufferedWriter.write(dVar.f11713f != null ? "DIRTY " + dVar.f11708a + '\n' : "CLEAN " + dVar.f11708a + dVar.m13155l() + '\n');
            }
            m13129u(bufferedWriter);
            if (this.f11690f.exists()) {
                m13118P(this.f11690f, this.f11692h, true);
            }
            m13118P(this.f11691g, this.f11690f, false);
            this.f11692h.delete();
            this.f11697m = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f11690f, true), C2408d.f11727a));
        } catch (Throwable th) {
            m13129u(bufferedWriter);
            throw th;
        }
    }

    /* renamed from: P */
    private static void m13118P(File file, File file2, boolean z5) {
        if (z5) {
            m13109D(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Q */
    public void m13119Q() {
        while (this.f11696l > this.f11694j) {
            m13134O(this.f11698n.entrySet().iterator().next().getKey());
        }
    }

    /* renamed from: s */
    private void m13128s() {
        if (this.f11697m == null) {
            throw new IllegalStateException("cache is closed");
        }
    }

    @TargetApi(26)
    /* renamed from: u */
    private static void m13129u(Writer writer) {
        StrictMode.ThreadPolicy.Builder permitUnbufferedIo;
        if (Build.VERSION.SDK_INT < 26) {
            writer.close();
            return;
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        permitUnbufferedIo = new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo();
        StrictMode.setThreadPolicy(permitUnbufferedIo.build());
        try {
            writer.close();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: y */
    public synchronized void m13130y(c cVar, boolean z5) {
        d dVar = cVar.f11704a;
        if (dVar.f11713f != cVar) {
            throw new IllegalStateException();
        }
        if (z5 && !dVar.f11712e) {
            for (int i6 = 0; i6 < this.f11695k; i6++) {
                if (!cVar.f11705b[i6]) {
                    cVar.m13138a();
                    throw new IllegalStateException("Newly created entry didn't create value for index " + i6);
                }
                if (!dVar.m13154k(i6).exists()) {
                    cVar.m13138a();
                    return;
                }
            }
        }
        for (int i7 = 0; i7 < this.f11695k; i7++) {
            File m13154k = dVar.m13154k(i7);
            if (!z5) {
                m13109D(m13154k);
            } else if (m13154k.exists()) {
                File m13153j = dVar.m13153j(i7);
                m13154k.renameTo(m13153j);
                long j6 = dVar.f11709b[i7];
                long length = m13153j.length();
                dVar.f11709b[i7] = length;
                this.f11696l = (this.f11696l - j6) + length;
            }
        }
        this.f11699o++;
        dVar.f11713f = null;
        if (dVar.f11712e || z5) {
            dVar.f11712e = true;
            this.f11697m.append((CharSequence) "CLEAN");
            this.f11697m.append(' ');
            this.f11697m.append((CharSequence) dVar.f11708a);
            this.f11697m.append((CharSequence) dVar.m13155l());
            this.f11697m.append('\n');
            if (z5) {
                long j7 = this.f11700p;
                this.f11700p = 1 + j7;
                dVar.f11714g = j7;
            }
        } else {
            this.f11698n.remove(dVar.f11708a);
            this.f11697m.append((CharSequence) "REMOVE");
            this.f11697m.append(' ');
            this.f11697m.append((CharSequence) dVar.f11708a);
            this.f11697m.append('\n');
        }
        m13111G(this.f11697m);
        if (this.f11696l > this.f11694j || m13112I()) {
            this.f11701q.submit(this.f11702r);
        }
    }

    /* renamed from: C */
    public void m13131C() {
        close();
        C2408d.m13162b(this.f11689c);
    }

    /* renamed from: E */
    public c m13132E(String str) {
        return m13110F(str, -1L);
    }

    /* renamed from: H */
    public synchronized e m13133H(String str) {
        m13128s();
        d dVar = this.f11698n.get(str);
        if (dVar == null) {
            return null;
        }
        if (!dVar.f11712e) {
            return null;
        }
        for (File file : dVar.f11710c) {
            if (!file.exists()) {
                return null;
            }
        }
        this.f11699o++;
        this.f11697m.append((CharSequence) "READ");
        this.f11697m.append(' ');
        this.f11697m.append((CharSequence) str);
        this.f11697m.append('\n');
        if (m13112I()) {
            this.f11701q.submit(this.f11702r);
        }
        return new e(this, str, dVar.f11714g, dVar.f11710c, dVar.f11709b, null);
    }

    /* renamed from: O */
    public synchronized boolean m13134O(String str) {
        m13128s();
        d dVar = this.f11698n.get(str);
        if (dVar != null && dVar.f11713f == null) {
            for (int i6 = 0; i6 < this.f11695k; i6++) {
                File m13153j = dVar.m13153j(i6);
                if (m13153j.exists() && !m13153j.delete()) {
                    throw new IOException("failed to delete " + m13153j);
                }
                this.f11696l -= dVar.f11709b[i6];
                dVar.f11709b[i6] = 0;
            }
            this.f11699o++;
            this.f11697m.append((CharSequence) "REMOVE");
            this.f11697m.append(' ');
            this.f11697m.append((CharSequence) str);
            this.f11697m.append('\n');
            this.f11698n.remove(str);
            if (m13112I()) {
                this.f11701q.submit(this.f11702r);
            }
            return true;
        }
        return false;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        if (this.f11697m == null) {
            return;
        }
        Iterator it = new ArrayList(this.f11698n.values()).iterator();
        while (it.hasNext()) {
            d dVar = (d) it.next();
            if (dVar.f11713f != null) {
                dVar.f11713f.m13138a();
            }
        }
        m13119Q();
        m13129u(this.f11697m);
        this.f11697m = null;
    }
}
