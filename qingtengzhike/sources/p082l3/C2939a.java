package p082l3;

import com.google.gson.internal.AbstractC1920d;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.MalformedJsonException;
import java.io.Closeable;
import java.io.IOException;
import java.io.Reader;
import p061i3.C2542e;

/* renamed from: l3.a */
/* loaded from: classes.dex */
public class C2939a implements Closeable {

    /* renamed from: t */
    private static final char[] f12877t = ")]}'\n".toCharArray();

    /* renamed from: c */
    private final Reader f12878c;

    /* renamed from: m */
    private long f12886m;

    /* renamed from: n */
    private int f12887n;

    /* renamed from: o */
    private String f12888o;

    /* renamed from: p */
    private int[] f12889p;

    /* renamed from: r */
    private String[] f12891r;

    /* renamed from: s */
    private int[] f12892s;

    /* renamed from: f */
    private boolean f12879f = false;

    /* renamed from: g */
    private final char[] f12880g = new char[1024];

    /* renamed from: h */
    private int f12881h = 0;

    /* renamed from: i */
    private int f12882i = 0;

    /* renamed from: j */
    private int f12883j = 0;

    /* renamed from: k */
    private int f12884k = 0;

    /* renamed from: l */
    int f12885l = 0;

    /* renamed from: q */
    private int f12890q = 0 + 1;

    /* renamed from: l3.a$a */
    static class a extends AbstractC1920d {
        a() {
        }

        @Override // com.google.gson.internal.AbstractC1920d
        /* renamed from: a */
        public void mo11106a(C2939a c2939a) {
            int i6;
            if (c2939a instanceof C2542e) {
                ((C2542e) c2939a).m13513d0();
                return;
            }
            int i7 = c2939a.f12885l;
            if (i7 == 0) {
                i7 = c2939a.m15082j();
            }
            if (i7 == 13) {
                i6 = 9;
            } else if (i7 == 12) {
                i6 = 8;
            } else {
                if (i7 != 14) {
                    throw new IllegalStateException("Expected a name but was " + c2939a.mo13510O() + c2939a.m15080D());
                }
                i6 = 10;
            }
            c2939a.f12885l = i6;
        }
    }

    static {
        AbstractC1920d.f9143a = new a();
    }

    public C2939a(Reader reader) {
        int[] iArr = new int[32];
        this.f12889p = iArr;
        iArr[0] = 6;
        this.f12891r = new String[32];
        this.f12892s = new int[32];
        if (reader == null) {
            throw new NullPointerException("in == null");
        }
        this.f12878c = reader;
    }

    /* renamed from: C */
    private boolean m15064C(char c6) {
        if (c6 == '\t' || c6 == '\n' || c6 == '\f' || c6 == '\r' || c6 == ' ') {
            return false;
        }
        if (c6 != '#') {
            if (c6 == ',') {
                return false;
            }
            if (c6 != '/' && c6 != '=') {
                if (c6 == '{' || c6 == '}' || c6 == ':') {
                    return false;
                }
                if (c6 != ';') {
                    switch (c6) {
                        case '[':
                        case ']':
                            return false;
                        case '\\':
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        m15077g();
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0053, code lost:
    
        if (r1 != '/') goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0055, code lost:
    
        r7.f12881h = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0058, code lost:
    
        if (r4 != r2) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x005a, code lost:
    
        r7.f12881h = r4 - 1;
        r2 = m15079q(2);
        r7.f12881h++;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0067, code lost:
    
        if (r2 != false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0069, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x006a, code lost:
    
        m15077g();
        r2 = r7.f12881h;
        r3 = r0[r2];
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0073, code lost:
    
        if (r3 == '*') goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0080, code lost:
    
        r7.f12881h = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x008a, code lost:
    
        if (m15073V("*\/") == false) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0097, code lost:
    
        throw m15076Z("Unterminated comment");
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0075, code lost:
    
        if (r3 == '/') goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0078, code lost:
    
        r7.f12881h = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0077, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0098, code lost:
    
        r7.f12881h = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x009c, code lost:
    
        if (r1 != '#') goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x009e, code lost:
    
        m15077g();
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00a2, code lost:
    
        return r1;
     */
    /* renamed from: J */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int m15065J(boolean r8) {
        /*
            r7 = this;
            char[] r0 = r7.f12880g
        L2:
            int r1 = r7.f12881h
        L4:
            int r2 = r7.f12882i
        L6:
            r3 = 1
            if (r1 != r2) goto L34
            r7.f12881h = r1
            boolean r1 = r7.m15079q(r3)
            if (r1 != 0) goto L30
            if (r8 != 0) goto L15
            r8 = -1
            return r8
        L15:
            java.io.EOFException r8 = new java.io.EOFException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "End of input"
            r0.append(r1)
            java.lang.String r1 = r7.m15080D()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r8.<init>(r0)
            throw r8
        L30:
            int r1 = r7.f12881h
            int r2 = r7.f12882i
        L34:
            int r4 = r1 + 1
            char r1 = r0[r1]
            r5 = 10
            if (r1 != r5) goto L44
            int r1 = r7.f12883j
            int r1 = r1 + r3
            r7.f12883j = r1
            r7.f12884k = r4
            goto La3
        L44:
            r5 = 32
            if (r1 == r5) goto La3
            r5 = 13
            if (r1 == r5) goto La3
            r5 = 9
            if (r1 != r5) goto L51
            goto La3
        L51:
            r5 = 47
            if (r1 != r5) goto L98
            r7.f12881h = r4
            r6 = 2
            if (r4 != r2) goto L6a
            int r4 = r4 + (-1)
            r7.f12881h = r4
            boolean r2 = r7.m15079q(r6)
            int r4 = r7.f12881h
            int r4 = r4 + r3
            r7.f12881h = r4
            if (r2 != 0) goto L6a
            return r1
        L6a:
            r7.m15077g()
            int r2 = r7.f12881h
            char r3 = r0[r2]
            r4 = 42
            if (r3 == r4) goto L80
            if (r3 == r5) goto L78
            return r1
        L78:
            int r2 = r2 + 1
            r7.f12881h = r2
        L7c:
            r7.m15074W()
            goto L2
        L80:
            int r2 = r2 + 1
            r7.f12881h = r2
        */
        //  java.lang.String r1 = "*/"
        /*
            boolean r1 = r7.m15073V(r1)
            if (r1 == 0) goto L91
            int r1 = r7.f12881h
            int r1 = r1 + r6
            goto L4
        L91:
            java.lang.String r8 = "Unterminated comment"
            java.io.IOException r8 = r7.m15076Z(r8)
            throw r8
        L98:
            r2 = 35
            r7.f12881h = r4
            if (r1 != r2) goto La2
            r7.m15077g()
            goto L7c
        La2:
            return r1
        La3:
            r1 = r4
            goto L6
        */
        throw new UnsupportedOperationException("Method not decompiled: p082l3.C2939a.m15065J(boolean):int");
    }

    /* renamed from: L */
    private String m15066L(char c6) {
        char[] cArr = this.f12880g;
        StringBuilder sb = null;
        while (true) {
            int i6 = this.f12881h;
            int i7 = this.f12882i;
            while (true) {
                if (i6 < i7) {
                    int i8 = i6 + 1;
                    char c7 = cArr[i6];
                    if (c7 == c6) {
                        this.f12881h = i8;
                        int i9 = (i8 - i6) - 1;
                        if (sb == null) {
                            return new String(cArr, i6, i9);
                        }
                        sb.append(cArr, i6, i9);
                        return sb.toString();
                    }
                    if (c7 == '\\') {
                        this.f12881h = i8;
                        int i10 = (i8 - i6) - 1;
                        if (sb == null) {
                            sb = new StringBuilder(Math.max((i10 + 1) * 2, 16));
                        }
                        sb.append(cArr, i6, i10);
                        sb.append(m15071S());
                    } else {
                        if (c7 == '\n') {
                            this.f12883j++;
                            this.f12884k = i8;
                        }
                        i6 = i8;
                    }
                } else {
                    if (sb == null) {
                        sb = new StringBuilder(Math.max((i6 - i6) * 2, 16));
                    }
                    sb.append(cArr, i6, i6 - i6);
                    this.f12881h = i6;
                    if (!m15079q(1)) {
                        throw m15076Z("Unterminated string");
                    }
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x004a, code lost:
    
        m15077g();
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:54:0x0044. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x008a  */
    /* renamed from: N */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String m15067N() {
        /*
            r6 = this;
            r0 = 0
            r1 = 0
        L2:
            r2 = 0
        L3:
            int r3 = r6.f12881h
            int r4 = r3 + r2
            int r5 = r6.f12882i
            if (r4 >= r5) goto L4e
            char[] r4 = r6.f12880g
            int r3 = r3 + r2
            char r3 = r4[r3]
            r4 = 9
            if (r3 == r4) goto L5c
            r4 = 10
            if (r3 == r4) goto L5c
            r4 = 12
            if (r3 == r4) goto L5c
            r4 = 13
            if (r3 == r4) goto L5c
            r4 = 32
            if (r3 == r4) goto L5c
            r4 = 35
            if (r3 == r4) goto L4a
            r4 = 44
            if (r3 == r4) goto L5c
            r4 = 47
            if (r3 == r4) goto L4a
            r4 = 61
            if (r3 == r4) goto L4a
            r4 = 123(0x7b, float:1.72E-43)
            if (r3 == r4) goto L5c
            r4 = 125(0x7d, float:1.75E-43)
            if (r3 == r4) goto L5c
            r4 = 58
            if (r3 == r4) goto L5c
            r4 = 59
            if (r3 == r4) goto L4a
            switch(r3) {
                case 91: goto L5c;
                case 92: goto L4a;
                case 93: goto L5c;
                default: goto L47;
            }
        L47:
            int r2 = r2 + 1
            goto L3
        L4a:
            r6.m15077g()
            goto L5c
        L4e:
            char[] r3 = r6.f12880g
            int r3 = r3.length
            if (r2 >= r3) goto L5e
            int r3 = r2 + 1
            boolean r3 = r6.m15079q(r3)
            if (r3 == 0) goto L5c
            goto L3
        L5c:
            r1 = r2
            goto L7e
        L5e:
            if (r0 != 0) goto L6b
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r3 = 16
            int r3 = java.lang.Math.max(r2, r3)
            r0.<init>(r3)
        L6b:
            char[] r3 = r6.f12880g
            int r4 = r6.f12881h
            r0.append(r3, r4, r2)
            int r3 = r6.f12881h
            int r3 = r3 + r2
            r6.f12881h = r3
            r2 = 1
            boolean r2 = r6.m15079q(r2)
            if (r2 != 0) goto L2
        L7e:
            if (r0 != 0) goto L8a
            java.lang.String r0 = new java.lang.String
            char[] r2 = r6.f12880g
            int r3 = r6.f12881h
            r0.<init>(r2, r3, r1)
            goto L95
        L8a:
            char[] r2 = r6.f12880g
            int r3 = r6.f12881h
            r0.append(r2, r3, r1)
            java.lang.String r0 = r0.toString()
        L95:
            int r2 = r6.f12881h
            int r2 = r2 + r1
            r6.f12881h = r2
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p082l3.C2939a.m15067N():java.lang.String");
    }

    /* renamed from: P */
    private int m15068P() {
        String str;
        String str2;
        int i6;
        char c6 = this.f12880g[this.f12881h];
        if (c6 == 't' || c6 == 'T') {
            str = "true";
            str2 = "TRUE";
            i6 = 5;
        } else if (c6 == 'f' || c6 == 'F') {
            str = "false";
            str2 = "FALSE";
            i6 = 6;
        } else {
            if (c6 != 'n' && c6 != 'N') {
                return 0;
            }
            str = "null";
            str2 = "NULL";
            i6 = 7;
        }
        int length = str.length();
        for (int i7 = 1; i7 < length; i7++) {
            if (this.f12881h + i7 >= this.f12882i && !m15079q(i7 + 1)) {
                return 0;
            }
            char c7 = this.f12880g[this.f12881h + i7];
            if (c7 != str.charAt(i7) && c7 != str2.charAt(i7)) {
                return 0;
            }
        }
        if ((this.f12881h + length < this.f12882i || m15079q(length + 1)) && m15064C(this.f12880g[this.f12881h + length])) {
            return 0;
        }
        this.f12881h += length;
        this.f12885l = i6;
        return i6;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0097, code lost:
    
        if (r9 != 2) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0099, code lost:
    
        if (r10 == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x009f, code lost:
    
        if (r11 != Long.MIN_VALUE) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x00a1, code lost:
    
        if (r13 == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x00a7, code lost:
    
        if (r11 != 0) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x00a9, code lost:
    
        if (r13 != false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x00ab, code lost:
    
        if (r13 == false) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x00ae, code lost:
    
        r11 = -r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00af, code lost:
    
        r18.f12886m = r11;
        r18.f12881h += r8;
        r1 = 15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00b8, code lost:
    
        r18.f12885l = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00ba, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00bb, code lost:
    
        if (r9 == 2) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00be, code lost:
    
        if (r9 == 4) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00c1, code lost:
    
        if (r9 != 7) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00c4, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00c6, code lost:
    
        r18.f12887n = r8;
        r1 = 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0095, code lost:
    
        if (m15064C(r14) != false) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x00cb, code lost:
    
        return 0;
     */
    /* renamed from: Q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int m15069Q() {
        /*
            Method dump skipped, instructions count: 250
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p082l3.C2939a.m15069Q():int");
    }

    /* renamed from: R */
    private void m15070R(int i6) {
        int i7 = this.f12890q;
        int[] iArr = this.f12889p;
        if (i7 == iArr.length) {
            int[] iArr2 = new int[i7 * 2];
            int[] iArr3 = new int[i7 * 2];
            String[] strArr = new String[i7 * 2];
            System.arraycopy(iArr, 0, iArr2, 0, i7);
            System.arraycopy(this.f12892s, 0, iArr3, 0, this.f12890q);
            System.arraycopy(this.f12891r, 0, strArr, 0, this.f12890q);
            this.f12889p = iArr2;
            this.f12892s = iArr3;
            this.f12891r = strArr;
        }
        int[] iArr4 = this.f12889p;
        int i8 = this.f12890q;
        this.f12890q = i8 + 1;
        iArr4[i8] = i6;
    }

    /* renamed from: S */
    private char m15071S() {
        int i6;
        int i7;
        if (this.f12881h == this.f12882i && !m15079q(1)) {
            throw m15076Z("Unterminated escape sequence");
        }
        char[] cArr = this.f12880g;
        int i8 = this.f12881h;
        int i9 = i8 + 1;
        this.f12881h = i9;
        char c6 = cArr[i8];
        if (c6 == '\n') {
            this.f12883j++;
            this.f12884k = i9;
        } else if (c6 != '\"' && c6 != '\'' && c6 != '/' && c6 != '\\') {
            if (c6 == 'b') {
                return '\b';
            }
            if (c6 == 'f') {
                return '\f';
            }
            if (c6 == 'n') {
                return '\n';
            }
            if (c6 == 'r') {
                return '\r';
            }
            if (c6 == 't') {
                return '\t';
            }
            if (c6 != 'u') {
                throw m15076Z("Invalid escape sequence");
            }
            if (i9 + 4 > this.f12882i && !m15079q(4)) {
                throw m15076Z("Unterminated escape sequence");
            }
            int i10 = this.f12881h;
            int i11 = i10 + 4;
            char c7 = 0;
            while (i10 < i11) {
                char c8 = this.f12880g[i10];
                char c9 = (char) (c7 << 4);
                if (c8 < '0' || c8 > '9') {
                    if (c8 >= 'a' && c8 <= 'f') {
                        i6 = c8 - 'a';
                    } else {
                        if (c8 < 'A' || c8 > 'F') {
                            throw new NumberFormatException("\\u" + new String(this.f12880g, this.f12881h, 4));
                        }
                        i6 = c8 - 'A';
                    }
                    i7 = i6 + 10;
                } else {
                    i7 = c8 - '0';
                }
                c7 = (char) (c9 + i7);
                i10++;
            }
            this.f12881h += 4;
            return c7;
        }
        return c6;
    }

    /* renamed from: U */
    private void m15072U(char c6) {
        char[] cArr = this.f12880g;
        while (true) {
            int i6 = this.f12881h;
            int i7 = this.f12882i;
            while (true) {
                if (i6 < i7) {
                    int i8 = i6 + 1;
                    char c7 = cArr[i6];
                    if (c7 == c6) {
                        this.f12881h = i8;
                        return;
                    }
                    if (c7 == '\\') {
                        this.f12881h = i8;
                        m15071S();
                        break;
                    } else {
                        if (c7 == '\n') {
                            this.f12883j++;
                            this.f12884k = i8;
                        }
                        i6 = i8;
                    }
                } else {
                    this.f12881h = i6;
                    if (!m15079q(1)) {
                        throw m15076Z("Unterminated string");
                    }
                }
            }
        }
    }

    /* renamed from: V */
    private boolean m15073V(String str) {
        int length = str.length();
        while (true) {
            if (this.f12881h + length > this.f12882i && !m15079q(length)) {
                return false;
            }
            char[] cArr = this.f12880g;
            int i6 = this.f12881h;
            if (cArr[i6] != '\n') {
                for (int i7 = 0; i7 < length; i7++) {
                    if (this.f12880g[this.f12881h + i7] != str.charAt(i7)) {
                        break;
                    }
                }
                return true;
            }
            this.f12883j++;
            this.f12884k = i6 + 1;
            this.f12881h++;
        }
    }

    /* renamed from: W */
    private void m15074W() {
        char c6;
        do {
            if (this.f12881h >= this.f12882i && !m15079q(1)) {
                return;
            }
            char[] cArr = this.f12880g;
            int i6 = this.f12881h;
            int i7 = i6 + 1;
            this.f12881h = i7;
            c6 = cArr[i6];
            if (c6 == '\n') {
                this.f12883j++;
                this.f12884k = i7;
                return;
            }
        } while (c6 != '\r');
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0048, code lost:
    
        m15077g();
     */
    /* renamed from: X */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m15075X() {
        /*
            r4 = this;
        L0:
            r0 = 0
        L1:
            int r1 = r4.f12881h
            int r2 = r1 + r0
            int r3 = r4.f12882i
            if (r2 >= r3) goto L51
            char[] r2 = r4.f12880g
            int r1 = r1 + r0
            char r1 = r2[r1]
            r2 = 9
            if (r1 == r2) goto L4b
            r2 = 10
            if (r1 == r2) goto L4b
            r2 = 12
            if (r1 == r2) goto L4b
            r2 = 13
            if (r1 == r2) goto L4b
            r2 = 32
            if (r1 == r2) goto L4b
            r2 = 35
            if (r1 == r2) goto L48
            r2 = 44
            if (r1 == r2) goto L4b
            r2 = 47
            if (r1 == r2) goto L48
            r2 = 61
            if (r1 == r2) goto L48
            r2 = 123(0x7b, float:1.72E-43)
            if (r1 == r2) goto L4b
            r2 = 125(0x7d, float:1.75E-43)
            if (r1 == r2) goto L4b
            r2 = 58
            if (r1 == r2) goto L4b
            r2 = 59
            if (r1 == r2) goto L48
            switch(r1) {
                case 91: goto L4b;
                case 92: goto L48;
                case 93: goto L4b;
                default: goto L45;
            }
        L45:
            int r0 = r0 + 1
            goto L1
        L48:
            r4.m15077g()
        L4b:
            int r1 = r4.f12881h
            int r1 = r1 + r0
            r4.f12881h = r1
            return
        L51:
            int r1 = r1 + r0
            r4.f12881h = r1
            r0 = 1
            boolean r0 = r4.m15079q(r0)
            if (r0 != 0) goto L0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p082l3.C2939a.m15075X():void");
    }

    /* renamed from: Z */
    private IOException m15076Z(String str) {
        throw new MalformedJsonException(str + m15080D());
    }

    /* renamed from: g */
    private void m15077g() {
        if (!this.f12879f) {
            throw m15076Z("Use JsonReader.setLenient(true) to accept malformed JSON");
        }
    }

    /* renamed from: h */
    private void m15078h() {
        m15065J(true);
        int i6 = this.f12881h - 1;
        this.f12881h = i6;
        char[] cArr = f12877t;
        if (i6 + cArr.length > this.f12882i && !m15079q(cArr.length)) {
            return;
        }
        int i7 = 0;
        while (true) {
            char[] cArr2 = f12877t;
            if (i7 >= cArr2.length) {
                this.f12881h += cArr2.length;
                return;
            } else if (this.f12880g[this.f12881h + i7] != cArr2[i7]) {
                return;
            } else {
                i7++;
            }
        }
    }

    /* renamed from: q */
    private boolean m15079q(int i6) {
        int i7;
        int i8;
        char[] cArr = this.f12880g;
        int i9 = this.f12884k;
        int i10 = this.f12881h;
        this.f12884k = i9 - i10;
        int i11 = this.f12882i;
        if (i11 != i10) {
            int i12 = i11 - i10;
            this.f12882i = i12;
            System.arraycopy(cArr, i10, cArr, 0, i12);
        } else {
            this.f12882i = 0;
        }
        this.f12881h = 0;
        do {
            Reader reader = this.f12878c;
            int i13 = this.f12882i;
            int read = reader.read(cArr, i13, cArr.length - i13);
            if (read == -1) {
                return false;
            }
            i7 = this.f12882i + read;
            this.f12882i = i7;
            if (this.f12883j == 0 && (i8 = this.f12884k) == 0 && i7 > 0 && cArr[0] == 65279) {
                this.f12881h++;
                this.f12884k = i8 + 1;
                i6++;
            }
        } while (i7 < i6);
        return true;
    }

    /* renamed from: D */
    String m15080D() {
        return " at line " + (this.f12883j + 1) + " column " + ((this.f12881h - this.f12884k) + 1) + " path " + mo13517s();
    }

    /* renamed from: E */
    public boolean mo13503E() {
        int i6 = this.f12885l;
        if (i6 == 0) {
            i6 = m15082j();
        }
        if (i6 == 5) {
            this.f12885l = 0;
            int[] iArr = this.f12892s;
            int i7 = this.f12890q - 1;
            iArr[i7] = iArr[i7] + 1;
            return true;
        }
        if (i6 == 6) {
            this.f12885l = 0;
            int[] iArr2 = this.f12892s;
            int i8 = this.f12890q - 1;
            iArr2[i8] = iArr2[i8] + 1;
            return false;
        }
        throw new IllegalStateException("Expected a boolean but was " + mo13510O() + m15080D());
    }

    /* renamed from: F */
    public double mo13504F() {
        String m15066L;
        int i6 = this.f12885l;
        if (i6 == 0) {
            i6 = m15082j();
        }
        if (i6 == 15) {
            this.f12885l = 0;
            int[] iArr = this.f12892s;
            int i7 = this.f12890q - 1;
            iArr[i7] = iArr[i7] + 1;
            return this.f12886m;
        }
        if (i6 == 16) {
            this.f12888o = new String(this.f12880g, this.f12881h, this.f12887n);
            this.f12881h += this.f12887n;
        } else {
            if (i6 == 8 || i6 == 9) {
                m15066L = m15066L(i6 == 8 ? '\'' : '\"');
            } else if (i6 == 10) {
                m15066L = m15067N();
            } else if (i6 != 11) {
                throw new IllegalStateException("Expected a double but was " + mo13510O() + m15080D());
            }
            this.f12888o = m15066L;
        }
        this.f12885l = 11;
        double parseDouble = Double.parseDouble(this.f12888o);
        if (!this.f12879f && (Double.isNaN(parseDouble) || Double.isInfinite(parseDouble))) {
            throw new MalformedJsonException("JSON forbids NaN and infinities: " + parseDouble + m15080D());
        }
        this.f12888o = null;
        this.f12885l = 0;
        int[] iArr2 = this.f12892s;
        int i8 = this.f12890q - 1;
        iArr2[i8] = iArr2[i8] + 1;
        return parseDouble;
    }

    /* renamed from: G */
    public int mo13505G() {
        String m15066L;
        int i6 = this.f12885l;
        if (i6 == 0) {
            i6 = m15082j();
        }
        if (i6 == 15) {
            long j6 = this.f12886m;
            int i7 = (int) j6;
            if (j6 == i7) {
                this.f12885l = 0;
                int[] iArr = this.f12892s;
                int i8 = this.f12890q - 1;
                iArr[i8] = iArr[i8] + 1;
                return i7;
            }
            throw new NumberFormatException("Expected an int but was " + this.f12886m + m15080D());
        }
        if (i6 == 16) {
            this.f12888o = new String(this.f12880g, this.f12881h, this.f12887n);
            this.f12881h += this.f12887n;
        } else {
            if (i6 != 8 && i6 != 9 && i6 != 10) {
                throw new IllegalStateException("Expected an int but was " + mo13510O() + m15080D());
            }
            if (i6 == 10) {
                m15066L = m15067N();
            } else {
                m15066L = m15066L(i6 == 8 ? '\'' : '\"');
            }
            this.f12888o = m15066L;
            try {
                int parseInt = Integer.parseInt(this.f12888o);
                this.f12885l = 0;
                int[] iArr2 = this.f12892s;
                int i9 = this.f12890q - 1;
                iArr2[i9] = iArr2[i9] + 1;
                return parseInt;
            } catch (NumberFormatException unused) {
            }
        }
        this.f12885l = 11;
        double parseDouble = Double.parseDouble(this.f12888o);
        int i10 = (int) parseDouble;
        if (i10 != parseDouble) {
            throw new NumberFormatException("Expected an int but was " + this.f12888o + m15080D());
        }
        this.f12888o = null;
        this.f12885l = 0;
        int[] iArr3 = this.f12892s;
        int i11 = this.f12890q - 1;
        iArr3[i11] = iArr3[i11] + 1;
        return i10;
    }

    /* renamed from: H */
    public long mo13506H() {
        String m15066L;
        int i6 = this.f12885l;
        if (i6 == 0) {
            i6 = m15082j();
        }
        if (i6 == 15) {
            this.f12885l = 0;
            int[] iArr = this.f12892s;
            int i7 = this.f12890q - 1;
            iArr[i7] = iArr[i7] + 1;
            return this.f12886m;
        }
        if (i6 == 16) {
            this.f12888o = new String(this.f12880g, this.f12881h, this.f12887n);
            this.f12881h += this.f12887n;
        } else {
            if (i6 != 8 && i6 != 9 && i6 != 10) {
                throw new IllegalStateException("Expected a long but was " + mo13510O() + m15080D());
            }
            if (i6 == 10) {
                m15066L = m15067N();
            } else {
                m15066L = m15066L(i6 == 8 ? '\'' : '\"');
            }
            this.f12888o = m15066L;
            try {
                long parseLong = Long.parseLong(this.f12888o);
                this.f12885l = 0;
                int[] iArr2 = this.f12892s;
                int i8 = this.f12890q - 1;
                iArr2[i8] = iArr2[i8] + 1;
                return parseLong;
            } catch (NumberFormatException unused) {
            }
        }
        this.f12885l = 11;
        double parseDouble = Double.parseDouble(this.f12888o);
        long j6 = (long) parseDouble;
        if (j6 != parseDouble) {
            throw new NumberFormatException("Expected a long but was " + this.f12888o + m15080D());
        }
        this.f12888o = null;
        this.f12885l = 0;
        int[] iArr3 = this.f12892s;
        int i9 = this.f12890q - 1;
        iArr3[i9] = iArr3[i9] + 1;
        return j6;
    }

    /* renamed from: I */
    public String mo13507I() {
        char c6;
        String m15066L;
        int i6 = this.f12885l;
        if (i6 == 0) {
            i6 = m15082j();
        }
        if (i6 == 14) {
            m15066L = m15067N();
        } else {
            if (i6 == 12) {
                c6 = '\'';
            } else {
                if (i6 != 13) {
                    throw new IllegalStateException("Expected a name but was " + mo13510O() + m15080D());
                }
                c6 = '\"';
            }
            m15066L = m15066L(c6);
        }
        this.f12885l = 0;
        this.f12891r[this.f12890q - 1] = m15066L;
        return m15066L;
    }

    /* renamed from: K */
    public void mo13508K() {
        int i6 = this.f12885l;
        if (i6 == 0) {
            i6 = m15082j();
        }
        if (i6 == 7) {
            this.f12885l = 0;
            int[] iArr = this.f12892s;
            int i7 = this.f12890q - 1;
            iArr[i7] = iArr[i7] + 1;
            return;
        }
        throw new IllegalStateException("Expected null but was " + mo13510O() + m15080D());
    }

    /* renamed from: M */
    public String mo13509M() {
        String str;
        char c6;
        int i6 = this.f12885l;
        if (i6 == 0) {
            i6 = m15082j();
        }
        if (i6 == 10) {
            str = m15067N();
        } else {
            if (i6 == 8) {
                c6 = '\'';
            } else if (i6 == 9) {
                c6 = '\"';
            } else if (i6 == 11) {
                str = this.f12888o;
                this.f12888o = null;
            } else if (i6 == 15) {
                str = Long.toString(this.f12886m);
            } else {
                if (i6 != 16) {
                    throw new IllegalStateException("Expected a string but was " + mo13510O() + m15080D());
                }
                str = new String(this.f12880g, this.f12881h, this.f12887n);
                this.f12881h += this.f12887n;
            }
            str = m15066L(c6);
        }
        this.f12885l = 0;
        int[] iArr = this.f12892s;
        int i7 = this.f12890q - 1;
        iArr[i7] = iArr[i7] + 1;
        return str;
    }

    /* renamed from: O */
    public JsonToken mo13510O() {
        int i6 = this.f12885l;
        if (i6 == 0) {
            i6 = m15082j();
        }
        switch (i6) {
            case 1:
                return JsonToken.BEGIN_OBJECT;
            case 2:
                return JsonToken.END_OBJECT;
            case 3:
                return JsonToken.BEGIN_ARRAY;
            case 4:
                return JsonToken.END_ARRAY;
            case 5:
            case 6:
                return JsonToken.BOOLEAN;
            case 7:
                return JsonToken.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return JsonToken.STRING;
            case 12:
            case 13:
            case 14:
                return JsonToken.NAME;
            case 15:
            case 16:
                return JsonToken.NUMBER;
            case 17:
                return JsonToken.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    /* renamed from: T */
    public final void m15081T(boolean z5) {
        this.f12879f = z5;
    }

    /* renamed from: Y */
    public void mo13511Y() {
        char c6;
        int i6 = 0;
        do {
            int i7 = this.f12885l;
            if (i7 == 0) {
                i7 = m15082j();
            }
            if (i7 == 3) {
                m15070R(1);
            } else if (i7 == 1) {
                m15070R(3);
            } else {
                if (i7 == 4 || i7 == 2) {
                    this.f12890q--;
                    i6--;
                } else if (i7 == 14 || i7 == 10) {
                    m15075X();
                } else {
                    if (i7 == 8 || i7 == 12) {
                        c6 = '\'';
                    } else if (i7 == 9 || i7 == 13) {
                        c6 = '\"';
                    } else if (i7 == 16) {
                        this.f12881h += this.f12887n;
                    }
                    m15072U(c6);
                }
                this.f12885l = 0;
            }
            i6++;
            this.f12885l = 0;
        } while (i6 != 0);
        int[] iArr = this.f12892s;
        int i8 = this.f12890q;
        int i9 = i8 - 1;
        iArr[i9] = iArr[i9] + 1;
        this.f12891r[i8 - 1] = "null";
    }

    /* renamed from: c */
    public void mo13512c() {
        int i6 = this.f12885l;
        if (i6 == 0) {
            i6 = m15082j();
        }
        if (i6 == 3) {
            m15070R(1);
            this.f12892s[this.f12890q - 1] = 0;
            this.f12885l = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_ARRAY but was " + mo13510O() + m15080D());
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f12885l = 0;
        this.f12889p[0] = 8;
        this.f12890q = 1;
        this.f12878c.close();
    }

    /* renamed from: f */
    public void mo13514f() {
        int i6 = this.f12885l;
        if (i6 == 0) {
            i6 = m15082j();
        }
        if (i6 == 1) {
            m15070R(3);
            this.f12885l = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_OBJECT but was " + mo13510O() + m15080D());
        }
    }

    /* renamed from: j */
    int m15082j() {
        int i6;
        int m15065J;
        int[] iArr = this.f12889p;
        int i7 = this.f12890q;
        int i8 = iArr[i7 - 1];
        if (i8 == 1) {
            iArr[i7 - 1] = 2;
        } else {
            if (i8 != 2) {
                if (i8 == 3 || i8 == 5) {
                    iArr[i7 - 1] = 4;
                    if (i8 == 5 && (m15065J = m15065J(true)) != 44) {
                        if (m15065J != 59) {
                            if (m15065J != 125) {
                                throw m15076Z("Unterminated object");
                            }
                            this.f12885l = 2;
                            return 2;
                        }
                        m15077g();
                    }
                    int m15065J2 = m15065J(true);
                    if (m15065J2 == 34) {
                        i6 = 13;
                    } else if (m15065J2 == 39) {
                        m15077g();
                        i6 = 12;
                    } else {
                        if (m15065J2 == 125) {
                            if (i8 == 5) {
                                throw m15076Z("Expected name");
                            }
                            this.f12885l = 2;
                            return 2;
                        }
                        m15077g();
                        this.f12881h--;
                        if (!m15064C((char) m15065J2)) {
                            throw m15076Z("Expected name");
                        }
                        i6 = 14;
                    }
                } else if (i8 == 4) {
                    iArr[i7 - 1] = 5;
                    int m15065J3 = m15065J(true);
                    if (m15065J3 != 58) {
                        if (m15065J3 != 61) {
                            throw m15076Z("Expected ':'");
                        }
                        m15077g();
                        if (this.f12881h < this.f12882i || m15079q(1)) {
                            char[] cArr = this.f12880g;
                            int i9 = this.f12881h;
                            if (cArr[i9] == '>') {
                                this.f12881h = i9 + 1;
                            }
                        }
                    }
                } else if (i8 == 6) {
                    if (this.f12879f) {
                        m15078h();
                    }
                    this.f12889p[this.f12890q - 1] = 7;
                } else if (i8 == 7) {
                    if (m15065J(false) == -1) {
                        i6 = 17;
                    } else {
                        m15077g();
                        this.f12881h--;
                    }
                } else if (i8 == 8) {
                    throw new IllegalStateException("JsonReader is closed");
                }
                this.f12885l = i6;
                return i6;
            }
            int m15065J4 = m15065J(true);
            if (m15065J4 != 44) {
                if (m15065J4 != 59) {
                    if (m15065J4 != 93) {
                        throw m15076Z("Unterminated array");
                    }
                    this.f12885l = 4;
                    return 4;
                }
                m15077g();
            }
        }
        int m15065J5 = m15065J(true);
        if (m15065J5 != 34) {
            if (m15065J5 == 39) {
                m15077g();
                this.f12885l = 8;
                return 8;
            }
            if (m15065J5 != 44 && m15065J5 != 59) {
                if (m15065J5 == 91) {
                    this.f12885l = 3;
                    return 3;
                }
                if (m15065J5 != 93) {
                    if (m15065J5 == 123) {
                        this.f12885l = 1;
                        return 1;
                    }
                    this.f12881h--;
                    int m15068P = m15068P();
                    if (m15068P != 0) {
                        return m15068P;
                    }
                    int m15069Q = m15069Q();
                    if (m15069Q != 0) {
                        return m15069Q;
                    }
                    if (!m15064C(this.f12880g[this.f12881h])) {
                        throw m15076Z("Expected value");
                    }
                    m15077g();
                    i6 = 10;
                } else if (i8 == 1) {
                    this.f12885l = 4;
                    return 4;
                }
            }
            if (i8 != 1 && i8 != 2) {
                throw m15076Z("Unexpected value");
            }
            m15077g();
            this.f12881h--;
            this.f12885l = 7;
            return 7;
        }
        i6 = 9;
        this.f12885l = i6;
        return i6;
    }

    /* renamed from: l */
    public void mo13515l() {
        int i6 = this.f12885l;
        if (i6 == 0) {
            i6 = m15082j();
        }
        if (i6 != 4) {
            throw new IllegalStateException("Expected END_ARRAY but was " + mo13510O() + m15080D());
        }
        int i7 = this.f12890q - 1;
        this.f12890q = i7;
        int[] iArr = this.f12892s;
        int i8 = i7 - 1;
        iArr[i8] = iArr[i8] + 1;
        this.f12885l = 0;
    }

    /* renamed from: p */
    public void mo13516p() {
        int i6 = this.f12885l;
        if (i6 == 0) {
            i6 = m15082j();
        }
        if (i6 != 2) {
            throw new IllegalStateException("Expected END_OBJECT but was " + mo13510O() + m15080D());
        }
        int i7 = this.f12890q - 1;
        this.f12890q = i7;
        this.f12891r[i7] = null;
        int[] iArr = this.f12892s;
        int i8 = i7 - 1;
        iArr[i8] = iArr[i8] + 1;
        this.f12885l = 0;
    }

    /* renamed from: s */
    public String mo13517s() {
        StringBuilder sb = new StringBuilder();
        sb.append('$');
        int i6 = this.f12890q;
        for (int i7 = 0; i7 < i6; i7++) {
            int i8 = this.f12889p[i7];
            if (i8 == 1 || i8 == 2) {
                sb.append('[');
                sb.append(this.f12892s[i7]);
                sb.append(']');
            } else if (i8 == 3 || i8 == 4 || i8 == 5) {
                sb.append('.');
                String str = this.f12891r[i7];
                if (str != null) {
                    sb.append(str);
                }
            }
        }
        return sb.toString();
    }

    public String toString() {
        return getClass().getSimpleName() + m15080D();
    }

    /* renamed from: u */
    public boolean mo13518u() {
        int i6 = this.f12885l;
        if (i6 == 0) {
            i6 = m15082j();
        }
        return (i6 == 2 || i6 == 4) ? false : true;
    }

    /* renamed from: y */
    public final boolean m15083y() {
        return this.f12879f;
    }
}
