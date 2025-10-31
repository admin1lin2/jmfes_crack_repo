package androidx.core.text;

import android.text.SpannableStringBuilder;
import java.util.Locale;

/* renamed from: androidx.core.text.a */
/* loaded from: classes.dex */
public final class C0597a {

    /* renamed from: d */
    static final InterfaceC0612p f3290d;

    /* renamed from: e */
    private static final String f3291e;

    /* renamed from: f */
    private static final String f3292f;

    /* renamed from: g */
    static final C0597a f3293g;

    /* renamed from: h */
    static final C0597a f3294h;

    /* renamed from: a */
    private final boolean f3295a;

    /* renamed from: b */
    private final int f3296b;

    /* renamed from: c */
    private final InterfaceC0612p f3297c;

    /* renamed from: androidx.core.text.a$a */
    public static final class a {

        /* renamed from: a */
        private boolean f3298a;

        /* renamed from: b */
        private int f3299b;

        /* renamed from: c */
        private InterfaceC0612p f3300c;

        public a() {
            m3306c(C0597a.m3297e(Locale.getDefault()));
        }

        /* renamed from: b */
        private static C0597a m3305b(boolean z5) {
            return z5 ? C0597a.f3294h : C0597a.f3293g;
        }

        /* renamed from: c */
        private void m3306c(boolean z5) {
            this.f3298a = z5;
            this.f3300c = C0597a.f3290d;
            this.f3299b = 2;
        }

        /* renamed from: a */
        public C0597a m3307a() {
            return (this.f3299b == 2 && this.f3300c == C0597a.f3290d) ? m3305b(this.f3298a) : new C0597a(this.f3298a, this.f3299b, this.f3300c);
        }
    }

    /* renamed from: androidx.core.text.a$b */
    private static class b {

        /* renamed from: f */
        private static final byte[] f3301f = new byte[1792];

        /* renamed from: a */
        private final CharSequence f3302a;

        /* renamed from: b */
        private final boolean f3303b;

        /* renamed from: c */
        private final int f3304c;

        /* renamed from: d */
        private int f3305d;

        /* renamed from: e */
        private char f3306e;

        static {
            for (int i6 = 0; i6 < 1792; i6++) {
                f3301f[i6] = Character.getDirectionality(i6);
            }
        }

        b(CharSequence charSequence, boolean z5) {
            this.f3302a = charSequence;
            this.f3303b = z5;
            this.f3304c = charSequence.length();
        }

        /* renamed from: c */
        private static byte m3308c(char c6) {
            return c6 < 1792 ? f3301f[c6] : Character.getDirectionality(c6);
        }

        /* renamed from: f */
        private byte m3309f() {
            char charAt;
            int i6 = this.f3305d;
            do {
                int i7 = this.f3305d;
                if (i7 <= 0) {
                    break;
                }
                CharSequence charSequence = this.f3302a;
                int i8 = i7 - 1;
                this.f3305d = i8;
                charAt = charSequence.charAt(i8);
                this.f3306e = charAt;
                if (charAt == '&') {
                    return (byte) 12;
                }
            } while (charAt != ';');
            this.f3305d = i6;
            this.f3306e = ';';
            return (byte) 13;
        }

        /* renamed from: g */
        private byte m3310g() {
            char charAt;
            do {
                int i6 = this.f3305d;
                if (i6 >= this.f3304c) {
                    return (byte) 12;
                }
                CharSequence charSequence = this.f3302a;
                this.f3305d = i6 + 1;
                charAt = charSequence.charAt(i6);
                this.f3306e = charAt;
            } while (charAt != ';');
            return (byte) 12;
        }

        /* renamed from: h */
        private byte m3311h() {
            char charAt;
            int i6 = this.f3305d;
            while (true) {
                int i7 = this.f3305d;
                if (i7 <= 0) {
                    break;
                }
                CharSequence charSequence = this.f3302a;
                int i8 = i7 - 1;
                this.f3305d = i8;
                char charAt2 = charSequence.charAt(i8);
                this.f3306e = charAt2;
                if (charAt2 == '<') {
                    return (byte) 12;
                }
                if (charAt2 == '>') {
                    break;
                }
                if (charAt2 == '\"' || charAt2 == '\'') {
                    do {
                        int i9 = this.f3305d;
                        if (i9 > 0) {
                            CharSequence charSequence2 = this.f3302a;
                            int i10 = i9 - 1;
                            this.f3305d = i10;
                            charAt = charSequence2.charAt(i10);
                            this.f3306e = charAt;
                        }
                    } while (charAt != charAt2);
                }
            }
            this.f3305d = i6;
            this.f3306e = '>';
            return (byte) 13;
        }

        /* renamed from: i */
        private byte m3312i() {
            char charAt;
            int i6 = this.f3305d;
            while (true) {
                int i7 = this.f3305d;
                if (i7 >= this.f3304c) {
                    this.f3305d = i6;
                    this.f3306e = '<';
                    return (byte) 13;
                }
                CharSequence charSequence = this.f3302a;
                this.f3305d = i7 + 1;
                char charAt2 = charSequence.charAt(i7);
                this.f3306e = charAt2;
                if (charAt2 == '>') {
                    return (byte) 12;
                }
                if (charAt2 == '\"' || charAt2 == '\'') {
                    do {
                        int i8 = this.f3305d;
                        if (i8 < this.f3304c) {
                            CharSequence charSequence2 = this.f3302a;
                            this.f3305d = i8 + 1;
                            charAt = charSequence2.charAt(i8);
                            this.f3306e = charAt;
                        }
                    } while (charAt != charAt2);
                }
            }
        }

        /* renamed from: a */
        byte m3313a() {
            char charAt = this.f3302a.charAt(this.f3305d - 1);
            this.f3306e = charAt;
            if (Character.isLowSurrogate(charAt)) {
                int codePointBefore = Character.codePointBefore(this.f3302a, this.f3305d);
                this.f3305d -= Character.charCount(codePointBefore);
                return Character.getDirectionality(codePointBefore);
            }
            this.f3305d--;
            byte m3308c = m3308c(this.f3306e);
            if (!this.f3303b) {
                return m3308c;
            }
            char c6 = this.f3306e;
            return c6 == '>' ? m3311h() : c6 == ';' ? m3309f() : m3308c;
        }

        /* renamed from: b */
        byte m3314b() {
            char charAt = this.f3302a.charAt(this.f3305d);
            this.f3306e = charAt;
            if (Character.isHighSurrogate(charAt)) {
                int codePointAt = Character.codePointAt(this.f3302a, this.f3305d);
                this.f3305d += Character.charCount(codePointAt);
                return Character.getDirectionality(codePointAt);
            }
            this.f3305d++;
            byte m3308c = m3308c(this.f3306e);
            if (!this.f3303b) {
                return m3308c;
            }
            char c6 = this.f3306e;
            return c6 == '<' ? m3312i() : c6 == '&' ? m3310g() : m3308c;
        }

        /* renamed from: d */
        int m3315d() {
            this.f3305d = 0;
            int i6 = 0;
            int i7 = 0;
            int i8 = 0;
            while (this.f3305d < this.f3304c && i6 == 0) {
                byte m3314b = m3314b();
                if (m3314b != 0) {
                    if (m3314b == 1 || m3314b == 2) {
                        if (i8 == 0) {
                            return 1;
                        }
                    } else if (m3314b != 9) {
                        switch (m3314b) {
                            case 14:
                            case 15:
                                i8++;
                                i7 = -1;
                                continue;
                            case 16:
                            case 17:
                                i8++;
                                i7 = 1;
                                continue;
                            case 18:
                                i8--;
                                i7 = 0;
                                continue;
                        }
                    }
                } else if (i8 == 0) {
                    return -1;
                }
                i6 = i8;
            }
            if (i6 == 0) {
                return 0;
            }
            if (i7 != 0) {
                return i7;
            }
            while (this.f3305d > 0) {
                switch (m3313a()) {
                    case 14:
                    case 15:
                        if (i6 == i8) {
                            return -1;
                        }
                        break;
                    case 16:
                    case 17:
                        if (i6 == i8) {
                            return 1;
                        }
                        break;
                    case 18:
                        i8++;
                        continue;
                }
                i8--;
            }
            return 0;
        }

        /* renamed from: e */
        int m3316e() {
            this.f3305d = this.f3304c;
            int i6 = 0;
            int i7 = 0;
            while (this.f3305d > 0) {
                byte m3313a = m3313a();
                if (m3313a != 0) {
                    if (m3313a == 1 || m3313a == 2) {
                        if (i6 == 0) {
                            return 1;
                        }
                        if (i7 == 0) {
                            i7 = i6;
                        }
                    } else if (m3313a != 9) {
                        switch (m3313a) {
                            case 14:
                            case 15:
                                if (i7 == i6) {
                                    return -1;
                                }
                                i6--;
                                break;
                            case 16:
                            case 17:
                                if (i7 == i6) {
                                    return 1;
                                }
                                i6--;
                                break;
                            case 18:
                                i6++;
                                break;
                            default:
                                if (i7 != 0) {
                                    break;
                                } else {
                                    i7 = i6;
                                    break;
                                }
                        }
                    } else {
                        continue;
                    }
                } else {
                    if (i6 == 0) {
                        return -1;
                    }
                    if (i7 == 0) {
                        i7 = i6;
                    }
                }
            }
            return 0;
        }
    }

    static {
        InterfaceC0612p interfaceC0612p = C0613q.f3322c;
        f3290d = interfaceC0612p;
        f3291e = Character.toString((char) 8206);
        f3292f = Character.toString((char) 8207);
        f3293g = new C0597a(false, 2, interfaceC0612p);
        f3294h = new C0597a(true, 2, interfaceC0612p);
    }

    C0597a(boolean z5, int i6, InterfaceC0612p interfaceC0612p) {
        this.f3295a = z5;
        this.f3296b = i6;
        this.f3297c = interfaceC0612p;
    }

    /* renamed from: a */
    private static int m3294a(CharSequence charSequence) {
        return new b(charSequence, false).m3315d();
    }

    /* renamed from: b */
    private static int m3295b(CharSequence charSequence) {
        return new b(charSequence, false).m3316e();
    }

    /* renamed from: c */
    public static C0597a m3296c() {
        return new a().m3307a();
    }

    /* renamed from: e */
    static boolean m3297e(Locale locale) {
        return C0614r.m3346a(locale) == 1;
    }

    /* renamed from: f */
    private String m3298f(CharSequence charSequence, InterfaceC0612p interfaceC0612p) {
        boolean isRtl = interfaceC0612p.isRtl(charSequence, 0, charSequence.length());
        return (this.f3295a || !(isRtl || m3295b(charSequence) == 1)) ? this.f3295a ? (!isRtl || m3295b(charSequence) == -1) ? f3292f : "" : "" : f3291e;
    }

    /* renamed from: g */
    private String m3299g(CharSequence charSequence, InterfaceC0612p interfaceC0612p) {
        boolean isRtl = interfaceC0612p.isRtl(charSequence, 0, charSequence.length());
        return (this.f3295a || !(isRtl || m3294a(charSequence) == 1)) ? this.f3295a ? (!isRtl || m3294a(charSequence) == -1) ? f3292f : "" : "" : f3291e;
    }

    /* renamed from: d */
    public boolean m3300d() {
        return (this.f3296b & 2) != 0;
    }

    /* renamed from: h */
    public CharSequence m3301h(CharSequence charSequence) {
        return m3302i(charSequence, this.f3297c, true);
    }

    /* renamed from: i */
    public CharSequence m3302i(CharSequence charSequence, InterfaceC0612p interfaceC0612p, boolean z5) {
        if (charSequence == null) {
            return null;
        }
        boolean isRtl = interfaceC0612p.isRtl(charSequence, 0, charSequence.length());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (m3300d() && z5) {
            spannableStringBuilder.append((CharSequence) m3299g(charSequence, isRtl ? C0613q.f3321b : C0613q.f3320a));
        }
        if (isRtl != this.f3295a) {
            spannableStringBuilder.append(isRtl ? (char) 8235 : (char) 8234);
            spannableStringBuilder.append(charSequence);
            spannableStringBuilder.append((char) 8236);
        } else {
            spannableStringBuilder.append(charSequence);
        }
        if (z5) {
            spannableStringBuilder.append((CharSequence) m3298f(charSequence, isRtl ? C0613q.f3321b : C0613q.f3320a));
        }
        return spannableStringBuilder;
    }

    /* renamed from: j */
    public String m3303j(String str) {
        return m3304k(str, this.f3297c, true);
    }

    /* renamed from: k */
    public String m3304k(String str, InterfaceC0612p interfaceC0612p, boolean z5) {
        if (str == null) {
            return null;
        }
        return m3302i(str, interfaceC0612p, z5).toString();
    }
}
