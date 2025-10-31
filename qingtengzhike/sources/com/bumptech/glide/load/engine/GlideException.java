package com.bumptech.glide.load.engine;

import android.util.Log;
import com.bumptech.glide.load.DataSource;
import java.io.IOException;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p045g1.InterfaceC2468b;

/* loaded from: classes.dex */
public final class GlideException extends Exception {

    /* renamed from: c */
    private static final StackTraceElement[] f6348c = new StackTraceElement[0];
    private static final long serialVersionUID = 1;
    private final List<Throwable> causes;
    private Class<?> dataClass;
    private DataSource dataSource;
    private String detailMessage;
    private Exception exception;
    private InterfaceC2468b key;

    /* renamed from: com.bumptech.glide.load.engine.GlideException$a */
    private static final class C1417a implements Appendable {

        /* renamed from: c */
        private final Appendable f6349c;

        /* renamed from: f */
        private boolean f6350f = true;

        C1417a(Appendable appendable) {
            this.f6349c = appendable;
        }

        /* renamed from: a */
        private CharSequence m7818a(CharSequence charSequence) {
            return charSequence == null ? "" : charSequence;
        }

        @Override // java.lang.Appendable
        public Appendable append(char c6) {
            if (this.f6350f) {
                this.f6350f = false;
                this.f6349c.append("  ");
            }
            this.f6350f = c6 == '\n';
            this.f6349c.append(c6);
            return this;
        }

        @Override // java.lang.Appendable
        public Appendable append(CharSequence charSequence) {
            CharSequence m7818a = m7818a(charSequence);
            return append(m7818a, 0, m7818a.length());
        }

        @Override // java.lang.Appendable
        public Appendable append(CharSequence charSequence, int i6, int i7) {
            CharSequence m7818a = m7818a(charSequence);
            boolean z5 = false;
            if (this.f6350f) {
                this.f6350f = false;
                this.f6349c.append("  ");
            }
            if (m7818a.length() > 0 && m7818a.charAt(i7 - 1) == '\n') {
                z5 = true;
            }
            this.f6350f = z5;
            this.f6349c.append(m7818a, i6, i7);
            return this;
        }
    }

    public GlideException(String str) {
        this(str, (List<Throwable>) Collections.emptyList());
    }

    public GlideException(String str, Throwable th) {
        this(str, (List<Throwable>) Collections.singletonList(th));
    }

    public GlideException(String str, List<Throwable> list) {
        this.detailMessage = str;
        setStackTrace(f6348c);
        this.causes = list;
    }

    /* renamed from: a */
    private void m7813a(Throwable th, List<Throwable> list) {
        if (!(th instanceof GlideException)) {
            list.add(th);
            return;
        }
        Iterator<Throwable> it = ((GlideException) th).getCauses().iterator();
        while (it.hasNext()) {
            m7813a(it.next(), list);
        }
    }

    /* renamed from: b */
    private static void m7814b(List<Throwable> list, Appendable appendable) {
        try {
            m7815c(list, appendable);
        } catch (IOException e6) {
            throw new RuntimeException(e6);
        }
    }

    /* renamed from: c */
    private static void m7815c(List<Throwable> list, Appendable appendable) {
        int size = list.size();
        int i6 = 0;
        while (i6 < size) {
            int i7 = i6 + 1;
            appendable.append("Cause (").append(String.valueOf(i7)).append(" of ").append(String.valueOf(size)).append("): ");
            Throwable th = list.get(i6);
            if (th instanceof GlideException) {
                ((GlideException) th).m7817e(appendable);
            } else {
                m7816d(th, appendable);
            }
            i6 = i7;
        }
    }

    /* renamed from: d */
    private static void m7816d(Throwable th, Appendable appendable) {
        try {
            appendable.append(th.getClass().toString()).append(": ").append(th.getMessage()).append('\n');
        } catch (IOException unused) {
            throw new RuntimeException(th);
        }
    }

    /* renamed from: e */
    private void m7817e(Appendable appendable) {
        m7816d(this, appendable);
        m7814b(getCauses(), new C1417a(appendable));
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        return this;
    }

    public List<Throwable> getCauses() {
        return this.causes;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String str;
        StringBuilder sb = new StringBuilder(71);
        sb.append(this.detailMessage);
        sb.append(this.dataClass != null ? ", " + this.dataClass : "");
        sb.append(this.dataSource != null ? ", " + this.dataSource : "");
        sb.append(this.key != null ? ", " + this.key : "");
        List<Throwable> rootCauses = getRootCauses();
        if (rootCauses.isEmpty()) {
            return sb.toString();
        }
        if (rootCauses.size() == 1) {
            str = "\nThere was 1 root cause:";
        } else {
            sb.append("\nThere were ");
            sb.append(rootCauses.size());
            str = " root causes:";
        }
        sb.append(str);
        for (Throwable th : rootCauses) {
            sb.append('\n');
            sb.append(th.getClass().getName());
            sb.append('(');
            sb.append(th.getMessage());
            sb.append(')');
        }
        sb.append("\n call GlideException#logRootCauses(String) for more detail");
        return sb.toString();
    }

    public Exception getOrigin() {
        return this.exception;
    }

    public List<Throwable> getRootCauses() {
        ArrayList arrayList = new ArrayList();
        m7813a(this, arrayList);
        return arrayList;
    }

    public void logRootCauses(String str) {
        List<Throwable> rootCauses = getRootCauses();
        int size = rootCauses.size();
        int i6 = 0;
        while (i6 < size) {
            StringBuilder sb = new StringBuilder();
            sb.append("Root cause (");
            int i7 = i6 + 1;
            sb.append(i7);
            sb.append(" of ");
            sb.append(size);
            sb.append(")");
            Log.i(str, sb.toString(), rootCauses.get(i6));
            i6 = i7;
        }
    }

    @Override // java.lang.Throwable
    public void printStackTrace() {
        printStackTrace(System.err);
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintStream printStream) {
        m7817e(printStream);
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter printWriter) {
        m7817e(printWriter);
    }

    void setLoggingDetails(InterfaceC2468b interfaceC2468b, DataSource dataSource) {
        setLoggingDetails(interfaceC2468b, dataSource, null);
    }

    void setLoggingDetails(InterfaceC2468b interfaceC2468b, DataSource dataSource, Class<?> cls) {
        this.key = interfaceC2468b;
        this.dataSource = dataSource;
        this.dataClass = cls;
    }

    public void setOrigin(Exception exc) {
        this.exception = exc;
    }
}
