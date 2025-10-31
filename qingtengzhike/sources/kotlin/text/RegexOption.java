package kotlin.text;

import kotlin.enums.C2698a;
import kotlin.jvm.internal.C2704f;
import p055h4.InterfaceC2512a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class RegexOption implements InterfaceC2736f {
    public static final RegexOption CANON_EQ;
    public static final RegexOption COMMENTS;
    public static final RegexOption DOT_MATCHES_ALL;
    public static final RegexOption IGNORE_CASE;
    public static final RegexOption LITERAL;
    public static final RegexOption MULTILINE;
    public static final RegexOption UNIX_LINES;

    /* renamed from: c */
    private static final /* synthetic */ RegexOption[] f12499c;

    /* renamed from: f */
    private static final /* synthetic */ InterfaceC2512a f12500f;
    private final int mask;
    private final int value;

    static {
        int i6 = 2;
        IGNORE_CASE = new RegexOption("IGNORE_CASE", 0, i6, 0, 2, null);
        int i7 = 0;
        int i8 = 2;
        C2704f c2704f = null;
        MULTILINE = new RegexOption("MULTILINE", 1, 8, i7, i8, c2704f);
        int i9 = 0;
        int i10 = 2;
        C2704f c2704f2 = null;
        LITERAL = new RegexOption("LITERAL", i6, 16, i9, i10, c2704f2);
        UNIX_LINES = new RegexOption("UNIX_LINES", 3, 1, i7, i8, c2704f);
        COMMENTS = new RegexOption("COMMENTS", 4, 4, i9, i10, c2704f2);
        DOT_MATCHES_ALL = new RegexOption("DOT_MATCHES_ALL", 5, 32, i7, i8, c2704f);
        CANON_EQ = new RegexOption("CANON_EQ", 6, 128, i9, i10, c2704f2);
        RegexOption[] m14308a = m14308a();
        f12499c = m14308a;
        f12500f = C2698a.m14192a(m14308a);
    }

    private RegexOption(String str, int i6, int i7, int i8) {
        this.value = i7;
        this.mask = i8;
    }

    /* synthetic */ RegexOption(String str, int i6, int i7, int i8, int i9, C2704f c2704f) {
        this(str, i6, i7, (i9 & 2) != 0 ? i7 : i8);
    }

    /* renamed from: a */
    private static final /* synthetic */ RegexOption[] m14308a() {
        return new RegexOption[]{IGNORE_CASE, MULTILINE, LITERAL, UNIX_LINES, COMMENTS, DOT_MATCHES_ALL, CANON_EQ};
    }

    public static InterfaceC2512a<RegexOption> getEntries() {
        return f12500f;
    }

    public static RegexOption valueOf(String str) {
        return (RegexOption) Enum.valueOf(RegexOption.class, str);
    }

    public static RegexOption[] values() {
        return (RegexOption[]) f12499c.clone();
    }

    @Override // kotlin.text.InterfaceC2736f
    public int getMask() {
        return this.mask;
    }

    @Override // kotlin.text.InterfaceC2736f
    public int getValue() {
        return this.value;
    }
}
