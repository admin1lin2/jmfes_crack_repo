package org.jsoup.parser;

import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.util.Arrays;
import java.util.Locale;
import org.jsoup.UncheckedIOException;
import org.jsoup.helper.C3121a;

/* renamed from: org.jsoup.parser.a */
/* loaded from: classes.dex */
public final class C3238a {

    /* renamed from: a */
    private char[] f13943a;

    /* renamed from: b */
    private Reader f13944b;

    /* renamed from: c */
    private int f13945c;

    /* renamed from: d */
    private int f13946d;

    /* renamed from: e */
    private int f13947e;

    /* renamed from: f */
    private int f13948f;

    /* renamed from: g */
    private int f13949g;

    /* renamed from: h */
    private String[] f13950h;

    /* renamed from: i */
    private boolean f13951i;

    public C3238a(Reader reader) {
        this(reader, 32768);
    }

    public C3238a(Reader reader, int i6) {
        this.f13949g = -1;
        this.f13950h = new String[512];
        C3121a.m16009i(reader);
        C3121a.m16003c(reader.markSupported());
        this.f13944b = reader;
        this.f13943a = new char[i6 > 32768 ? 32768 : i6];
        m16276b();
    }

    public C3238a(String str) {
        this(new StringReader(str), str.length());
    }

    /* renamed from: I */
    static boolean m16275I(char[] cArr, int i6, int i7, String str) {
        if (i7 != str.length()) {
            return false;
        }
        int i8 = 0;
        while (true) {
            int i9 = i7 - 1;
            if (i7 == 0) {
                return true;
            }
            int i10 = i6 + 1;
            int i11 = i8 + 1;
            if (cArr[i6] != str.charAt(i8)) {
                return false;
            }
            i6 = i10;
            i7 = i9;
            i8 = i11;
        }
    }

    /* renamed from: b */
    private void m16276b() {
        int i6;
        int i7;
        boolean z5;
        if (this.f13951i || (i6 = this.f13947e) < this.f13946d) {
            return;
        }
        int i8 = this.f13949g;
        if (i8 != -1) {
            i7 = i6 - i8;
            i6 = i8;
        } else {
            i7 = 0;
        }
        try {
            long j6 = i6;
            long skip = this.f13944b.skip(j6);
            this.f13944b.mark(32768);
            int i9 = 0;
            while (true) {
                z5 = true;
                if (i9 > 1024) {
                    break;
                }
                Reader reader = this.f13944b;
                char[] cArr = this.f13943a;
                int read = reader.read(cArr, i9, cArr.length - i9);
                if (read == -1) {
                    this.f13951i = true;
                }
                if (read <= 0) {
                    break;
                } else {
                    i9 += read;
                }
            }
            this.f13944b.reset();
            if (i9 > 0) {
                if (skip != j6) {
                    z5 = false;
                }
                C3121a.m16003c(z5);
                this.f13945c = i9;
                this.f13948f += i6;
                this.f13947e = i7;
                if (this.f13949g != -1) {
                    this.f13949g = 0;
                }
                if (i9 > 24576) {
                    i9 = 24576;
                }
                this.f13946d = i9;
            }
        } catch (IOException e6) {
            throw new UncheckedIOException(e6);
        }
    }

    /* renamed from: c */
    private static String m16277c(char[] cArr, String[] strArr, int i6, int i7) {
        if (i7 > 12) {
            return new String(cArr, i6, i7);
        }
        if (i7 < 1) {
            return "";
        }
        int i8 = i7 * 31;
        int i9 = 0;
        int i10 = i6;
        while (i9 < i7) {
            i8 = (i8 * 31) + cArr[i10];
            i9++;
            i10++;
        }
        int i11 = i8 & 511;
        String str = strArr[i11];
        if (str == null) {
            String str2 = new String(cArr, i6, i7);
            strArr[i11] = str2;
            return str2;
        }
        if (m16275I(cArr, i6, i7, str)) {
            return str;
        }
        String str3 = new String(cArr, i6, i7);
        strArr[i11] = str3;
        return str3;
    }

    /* renamed from: u */
    private boolean m16278u() {
        return this.f13947e >= this.f13945c;
    }

    /* renamed from: A */
    boolean m16279A(char... cArr) {
        if (m16307t()) {
            return false;
        }
        m16276b();
        char c6 = this.f13943a[this.f13947e];
        for (char c7 : cArr) {
            if (c7 == c6) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: B */
    boolean m16280B(char[] cArr) {
        m16276b();
        return !m16307t() && Arrays.binarySearch(cArr, this.f13943a[this.f13947e]) >= 0;
    }

    /* renamed from: C */
    boolean m16281C() {
        char c6;
        return !m16307t() && (c6 = this.f13943a[this.f13947e]) >= '0' && c6 <= '9';
    }

    /* renamed from: D */
    boolean m16282D(String str) {
        m16276b();
        int length = str.length();
        if (length > this.f13945c - this.f13947e) {
            return false;
        }
        for (int i6 = 0; i6 < length; i6++) {
            if (Character.toUpperCase(str.charAt(i6)) != Character.toUpperCase(this.f13943a[this.f13947e + i6])) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: E */
    boolean m16283E() {
        if (m16307t()) {
            return false;
        }
        char c6 = this.f13943a[this.f13947e];
        return (c6 >= 'A' && c6 <= 'Z') || (c6 >= 'a' && c6 <= 'z') || Character.isLetter(c6);
    }

    /* renamed from: F */
    int m16284F(char c6) {
        m16276b();
        for (int i6 = this.f13947e; i6 < this.f13945c; i6++) {
            if (c6 == this.f13943a[i6]) {
                return i6 - this.f13947e;
            }
        }
        return -1;
    }

    /* renamed from: G */
    int m16285G(CharSequence charSequence) {
        m16276b();
        char charAt = charSequence.charAt(0);
        int i6 = this.f13947e;
        while (i6 < this.f13945c) {
            if (charAt != this.f13943a[i6]) {
                do {
                    i6++;
                    if (i6 >= this.f13945c) {
                        break;
                    }
                } while (charAt != this.f13943a[i6]);
            }
            int i7 = i6 + 1;
            int length = (charSequence.length() + i7) - 1;
            int i8 = this.f13945c;
            if (i6 < i8 && length <= i8) {
                int i9 = i7;
                for (int i10 = 1; i9 < length && charSequence.charAt(i10) == this.f13943a[i9]; i10++) {
                    i9++;
                }
                if (i9 == length) {
                    return i6 - this.f13947e;
                }
            }
            i6 = i7;
        }
        return -1;
    }

    /* renamed from: H */
    public int m16286H() {
        return this.f13948f + this.f13947e;
    }

    /* renamed from: J */
    void m16287J() {
        int i6 = this.f13949g;
        if (i6 == -1) {
            throw new UncheckedIOException(new IOException("Mark invalid"));
        }
        this.f13947e = i6;
        m16289L();
    }

    /* renamed from: K */
    void m16288K() {
        int i6 = this.f13947e;
        if (i6 < 1) {
            throw new UncheckedIOException(new IOException("No buffer left to unconsume"));
        }
        this.f13947e = i6 - 1;
    }

    /* renamed from: L */
    void m16289L() {
        this.f13949g = -1;
    }

    /* renamed from: a */
    public void m16290a() {
        this.f13947e++;
    }

    /* renamed from: d */
    public void m16291d() {
        Reader reader = this.f13944b;
        if (reader == null) {
            return;
        }
        try {
            reader.close();
        } catch (IOException unused) {
        } catch (Throwable th) {
            this.f13944b = null;
            this.f13943a = null;
            this.f13950h = null;
            throw th;
        }
        this.f13944b = null;
        this.f13943a = null;
        this.f13950h = null;
    }

    /* renamed from: e */
    char m16292e() {
        m16276b();
        char c6 = m16278u() ? (char) 65535 : this.f13943a[this.f13947e];
        this.f13947e++;
        return c6;
    }

    /* renamed from: f */
    String m16293f() {
        int i6 = this.f13947e;
        int i7 = this.f13945c;
        char[] cArr = this.f13943a;
        int i8 = i6;
        while (i8 < i7) {
            char c6 = cArr[i8];
            if (c6 == 0 || c6 == '&' || c6 == '<') {
                break;
            }
            i8++;
        }
        this.f13947e = i8;
        return i8 > i6 ? m16277c(this.f13943a, this.f13950h, i6, i8 - i6) : "";
    }

    /* renamed from: g */
    String m16294g() {
        int i6;
        char c6;
        m16276b();
        int i7 = this.f13947e;
        while (true) {
            i6 = this.f13947e;
            if (i6 >= this.f13945c || (c6 = this.f13943a[i6]) < '0' || c6 > '9') {
                break;
            }
            this.f13947e = i6 + 1;
        }
        return m16277c(this.f13943a, this.f13950h, i7, i6 - i7);
    }

    /* renamed from: h */
    String m16295h() {
        int i6;
        char c6;
        m16276b();
        int i7 = this.f13947e;
        while (true) {
            i6 = this.f13947e;
            if (i6 >= this.f13945c || (((c6 = this.f13943a[i6]) < '0' || c6 > '9') && ((c6 < 'A' || c6 > 'F') && (c6 < 'a' || c6 > 'f')))) {
                break;
            }
            this.f13947e = i6 + 1;
        }
        return m16277c(this.f13943a, this.f13950h, i7, i6 - i7);
    }

    /* renamed from: i */
    String m16296i() {
        char c6;
        m16276b();
        int i6 = this.f13947e;
        while (true) {
            int i7 = this.f13947e;
            if (i7 >= this.f13945c || (((c6 = this.f13943a[i7]) < 'A' || c6 > 'Z') && ((c6 < 'a' || c6 > 'z') && !Character.isLetter(c6)))) {
                break;
            }
            this.f13947e++;
        }
        return m16277c(this.f13943a, this.f13950h, i6, this.f13947e - i6);
    }

    /* renamed from: j */
    String m16297j() {
        char c6;
        m16276b();
        int i6 = this.f13947e;
        while (true) {
            int i7 = this.f13947e;
            if (i7 >= this.f13945c || (((c6 = this.f13943a[i7]) < 'A' || c6 > 'Z') && ((c6 < 'a' || c6 > 'z') && !Character.isLetter(c6)))) {
                break;
            }
            this.f13947e++;
        }
        while (!m16278u()) {
            char[] cArr = this.f13943a;
            int i8 = this.f13947e;
            char c7 = cArr[i8];
            if (c7 < '0' || c7 > '9') {
                break;
            }
            this.f13947e = i8 + 1;
        }
        return m16277c(this.f13943a, this.f13950h, i6, this.f13947e - i6);
    }

    /* renamed from: k */
    String m16298k() {
        int i6 = this.f13947e;
        int i7 = this.f13945c;
        char[] cArr = this.f13943a;
        int i8 = i6;
        while (i8 < i7) {
            char c6 = cArr[i8];
            if (c6 == 0 || c6 == '<') {
                break;
            }
            i8++;
        }
        this.f13947e = i8;
        return i8 > i6 ? m16277c(this.f13943a, this.f13950h, i6, i8 - i6) : "";
    }

    /* renamed from: l */
    String m16299l() {
        m16276b();
        int i6 = this.f13947e;
        int i7 = this.f13945c;
        char[] cArr = this.f13943a;
        int i8 = i6;
        while (i8 < i7) {
            char c6 = cArr[i8];
            if (c6 == 0 || c6 == ' ' || c6 == '/' || c6 == '<' || c6 == '>' || c6 == '\t' || c6 == '\n' || c6 == '\f' || c6 == '\r') {
                break;
            }
            i8++;
        }
        this.f13947e = i8;
        return i8 > i6 ? m16277c(this.f13943a, this.f13950h, i6, i8 - i6) : "";
    }

    /* renamed from: m */
    public String m16300m(char c6) {
        int m16284F = m16284F(c6);
        if (m16284F == -1) {
            return m16304q();
        }
        String m16277c = m16277c(this.f13943a, this.f13950h, this.f13947e, m16284F);
        this.f13947e += m16284F;
        return m16277c;
    }

    /* renamed from: n */
    String m16301n(String str) {
        int m16285G = m16285G(str);
        if (m16285G != -1) {
            String m16277c = m16277c(this.f13943a, this.f13950h, this.f13947e, m16285G);
            this.f13947e += m16285G;
            return m16277c;
        }
        if (this.f13945c - this.f13947e < str.length()) {
            return m16304q();
        }
        int length = (this.f13945c - str.length()) + 1;
        char[] cArr = this.f13943a;
        String[] strArr = this.f13950h;
        int i6 = this.f13947e;
        String m16277c2 = m16277c(cArr, strArr, i6, length - i6);
        this.f13947e = length;
        return m16277c2;
    }

    /* renamed from: o */
    public String m16302o(char... cArr) {
        m16276b();
        int i6 = this.f13947e;
        int i7 = this.f13945c;
        char[] cArr2 = this.f13943a;
        int i8 = i6;
        loop0: while (i8 < i7) {
            for (char c6 : cArr) {
                if (cArr2[i8] == c6) {
                    break loop0;
                }
            }
            i8++;
        }
        this.f13947e = i8;
        return i8 > i6 ? m16277c(this.f13943a, this.f13950h, i6, i8 - i6) : "";
    }

    /* renamed from: p */
    String m16303p(char... cArr) {
        m16276b();
        int i6 = this.f13947e;
        int i7 = this.f13945c;
        char[] cArr2 = this.f13943a;
        int i8 = i6;
        while (i8 < i7 && Arrays.binarySearch(cArr, cArr2[i8]) < 0) {
            i8++;
        }
        this.f13947e = i8;
        return i8 > i6 ? m16277c(this.f13943a, this.f13950h, i6, i8 - i6) : "";
    }

    /* renamed from: q */
    String m16304q() {
        m16276b();
        char[] cArr = this.f13943a;
        String[] strArr = this.f13950h;
        int i6 = this.f13947e;
        String m16277c = m16277c(cArr, strArr, i6, this.f13945c - i6);
        this.f13947e = this.f13945c;
        return m16277c;
    }

    /* renamed from: r */
    boolean m16305r(String str) {
        Locale locale = Locale.ENGLISH;
        return m16285G(str.toLowerCase(locale)) > -1 || m16285G(str.toUpperCase(locale)) > -1;
    }

    /* renamed from: s */
    public char m16306s() {
        m16276b();
        if (m16278u()) {
            return (char) 65535;
        }
        return this.f13943a[this.f13947e];
    }

    /* renamed from: t */
    public boolean m16307t() {
        m16276b();
        return this.f13947e >= this.f13945c;
    }

    public String toString() {
        int i6 = this.f13945c;
        int i7 = this.f13947e;
        return i6 - i7 < 0 ? "" : new String(this.f13943a, i7, i6 - i7);
    }

    /* renamed from: v */
    void m16308v() {
        if (this.f13945c - this.f13947e < 1024) {
            this.f13946d = 0;
        }
        m16276b();
        this.f13949g = this.f13947e;
    }

    /* renamed from: w */
    boolean m16309w(String str) {
        m16276b();
        if (!m16312z(str)) {
            return false;
        }
        this.f13947e += str.length();
        return true;
    }

    /* renamed from: x */
    boolean m16310x(String str) {
        if (!m16282D(str)) {
            return false;
        }
        this.f13947e += str.length();
        return true;
    }

    /* renamed from: y */
    boolean m16311y(char c6) {
        return !m16307t() && this.f13943a[this.f13947e] == c6;
    }

    /* renamed from: z */
    boolean m16312z(String str) {
        m16276b();
        int length = str.length();
        if (length > this.f13945c - this.f13947e) {
            return false;
        }
        for (int i6 = 0; i6 < length; i6++) {
            if (str.charAt(i6) != this.f13943a[this.f13947e + i6]) {
                return false;
            }
        }
        return true;
    }
}
