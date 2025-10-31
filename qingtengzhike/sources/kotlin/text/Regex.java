package kotlin.text;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.collections.C2661l;
import kotlin.collections.C2667r;
import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;
import kotlin.sequences.C2724k;
import kotlin.sequences.InterfaceC2720g;
import kotlin.sequences.SequencesKt__SequencesKt;
import p097n4.InterfaceC3020a;
import p097n4.InterfaceC3031l;
import p124r4.C3308f;

/* loaded from: classes.dex */
public final class Regex implements Serializable {
    public static final C2730a Companion = new C2730a(null);
    private Set<? extends RegexOption> _options;
    private final Pattern nativePattern;

    private static final class Serialized implements Serializable {
        public static final C2729a Companion = new C2729a(null);
        private static final long serialVersionUID = 0;
        private final int flags;
        private final String pattern;

        /* renamed from: kotlin.text.Regex$Serialized$a */
        public static final class C2729a {
            private C2729a() {
            }

            public /* synthetic */ C2729a(C2704f c2704f) {
                this();
            }
        }

        public Serialized(String pattern, int i6) {
            C2706h.m14205f(pattern, "pattern");
            this.pattern = pattern;
            this.flags = i6;
        }

        private final Object readResolve() {
            Pattern compile = Pattern.compile(this.pattern, this.flags);
            C2706h.m14204e(compile, "compile(pattern, flags)");
            return new Regex(compile);
        }

        public final int getFlags() {
            return this.flags;
        }

        public final String getPattern() {
            return this.pattern;
        }
    }

    /* renamed from: kotlin.text.Regex$a */
    public static final class C2730a {
        private C2730a() {
        }

        public /* synthetic */ C2730a(C2704f c2704f) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public final int m14307b(int i6) {
            return (i6 & 2) != 0 ? i6 | 64 : i6;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public Regex(java.lang.String r2) {
        /*
            r1 = this;
            java.lang.String r0 = "pattern"
            kotlin.jvm.internal.C2706h.m14205f(r2, r0)
            java.util.regex.Pattern r2 = java.util.regex.Pattern.compile(r2)
            java.lang.String r0 = "compile(pattern)"
            kotlin.jvm.internal.C2706h.m14204e(r2, r0)
            r1.<init>(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.text.Regex.<init>(java.lang.String):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public Regex(java.lang.String r2, java.util.Set<? extends kotlin.text.RegexOption> r3) {
        /*
            r1 = this;
            java.lang.String r0 = "pattern"
            kotlin.jvm.internal.C2706h.m14205f(r2, r0)
            java.lang.String r0 = "options"
            kotlin.jvm.internal.C2706h.m14205f(r3, r0)
            kotlin.text.Regex$a r0 = kotlin.text.Regex.Companion
            int r3 = kotlin.text.C2740j.m14384e(r3)
            int r3 = kotlin.text.Regex.C2730a.m14306a(r0, r3)
            java.util.regex.Pattern r2 = java.util.regex.Pattern.compile(r2, r3)
            java.lang.String r3 = "compile(pattern, ensureU…odeCase(options.toInt()))"
            kotlin.jvm.internal.C2706h.m14204e(r2, r3)
            r1.<init>(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.text.Regex.<init>(java.lang.String, java.util.Set):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public Regex(java.lang.String r2, kotlin.text.RegexOption r3) {
        /*
            r1 = this;
            java.lang.String r0 = "pattern"
            kotlin.jvm.internal.C2706h.m14205f(r2, r0)
            java.lang.String r0 = "option"
            kotlin.jvm.internal.C2706h.m14205f(r3, r0)
            kotlin.text.Regex$a r0 = kotlin.text.Regex.Companion
            int r3 = r3.getValue()
            int r3 = kotlin.text.Regex.C2730a.m14306a(r0, r3)
            java.util.regex.Pattern r2 = java.util.regex.Pattern.compile(r2, r3)
            java.lang.String r3 = "compile(pattern, ensureUnicodeCase(option.value))"
            kotlin.jvm.internal.C2706h.m14204e(r2, r3)
            r1.<init>(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.text.Regex.<init>(java.lang.String, kotlin.text.RegexOption):void");
    }

    public Regex(Pattern nativePattern) {
        C2706h.m14205f(nativePattern, "nativePattern");
        this.nativePattern = nativePattern;
    }

    public static /* synthetic */ InterfaceC2739i find$default(Regex regex, CharSequence charSequence, int i6, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            i6 = 0;
        }
        return regex.find(charSequence, i6);
    }

    public static /* synthetic */ InterfaceC2720g findAll$default(Regex regex, CharSequence charSequence, int i6, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            i6 = 0;
        }
        return regex.findAll(charSequence, i6);
    }

    public static /* synthetic */ List split$default(Regex regex, CharSequence charSequence, int i6, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            i6 = 0;
        }
        return regex.split(charSequence, i6);
    }

    public static /* synthetic */ InterfaceC2720g splitToSequence$default(Regex regex, CharSequence charSequence, int i6, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            i6 = 0;
        }
        return regex.splitToSequence(charSequence, i6);
    }

    private final Object writeReplace() {
        String pattern = this.nativePattern.pattern();
        C2706h.m14204e(pattern, "nativePattern.pattern()");
        return new Serialized(pattern, this.nativePattern.flags());
    }

    public final boolean containsMatchIn(CharSequence input) {
        C2706h.m14205f(input, "input");
        return this.nativePattern.matcher(input).find();
    }

    public final InterfaceC2739i find(CharSequence input, int i6) {
        InterfaceC2739i m14385f;
        C2706h.m14205f(input, "input");
        Matcher matcher = this.nativePattern.matcher(input);
        C2706h.m14204e(matcher, "nativePattern.matcher(input)");
        m14385f = C2740j.m14385f(matcher, i6, input);
        return m14385f;
    }

    public final InterfaceC2720g<InterfaceC2739i> findAll(final CharSequence input, final int i6) {
        InterfaceC2720g<InterfaceC2739i> m14247f;
        C2706h.m14205f(input, "input");
        if (i6 >= 0 && i6 <= input.length()) {
            m14247f = SequencesKt__SequencesKt.m14247f(new InterfaceC3020a<InterfaceC2739i>() { // from class: kotlin.text.Regex$findAll$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // p097n4.InterfaceC3020a
                public final InterfaceC2739i invoke() {
                    return Regex.this.find(input, i6);
                }
            }, Regex$findAll$2.INSTANCE);
            return m14247f;
        }
        throw new IndexOutOfBoundsException("Start index out of bounds: " + i6 + ", input length: " + input.length());
    }

    public final Set<RegexOption> getOptions() {
        Set set = this._options;
        if (set != null) {
            return set;
        }
        final int flags = this.nativePattern.flags();
        EnumSet fromInt$lambda$1 = EnumSet.allOf(RegexOption.class);
        C2706h.m14204e(fromInt$lambda$1, "fromInt$lambda$1");
        C2667r.m14108w(fromInt$lambda$1, new InterfaceC3031l<RegexOption, Boolean>() { // from class: kotlin.text.Regex$special$$inlined$fromInt$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // p097n4.InterfaceC3031l
            public final Boolean invoke(RegexOption regexOption) {
                RegexOption regexOption2 = regexOption;
                return Boolean.valueOf((flags & regexOption2.getMask()) == regexOption2.getValue());
            }
        });
        Set<RegexOption> unmodifiableSet = Collections.unmodifiableSet(fromInt$lambda$1);
        C2706h.m14204e(unmodifiableSet, "unmodifiableSet(EnumSet.…mask == it.value }\n    })");
        this._options = unmodifiableSet;
        return unmodifiableSet;
    }

    public final String getPattern() {
        String pattern = this.nativePattern.pattern();
        C2706h.m14204e(pattern, "nativePattern.pattern()");
        return pattern;
    }

    public final InterfaceC2739i matchAt(CharSequence input, int i6) {
        C2706h.m14205f(input, "input");
        Matcher region = this.nativePattern.matcher(input).useAnchoringBounds(false).useTransparentBounds(true).region(i6, input.length());
        if (!region.lookingAt()) {
            return null;
        }
        C2706h.m14204e(region, "this");
        return new MatcherMatchResult(region, input);
    }

    public final InterfaceC2739i matchEntire(CharSequence input) {
        InterfaceC2739i m14386g;
        C2706h.m14205f(input, "input");
        Matcher matcher = this.nativePattern.matcher(input);
        C2706h.m14204e(matcher, "nativePattern.matcher(input)");
        m14386g = C2740j.m14386g(matcher, input);
        return m14386g;
    }

    public final boolean matches(CharSequence input) {
        C2706h.m14205f(input, "input");
        return this.nativePattern.matcher(input).matches();
    }

    public final boolean matchesAt(CharSequence input, int i6) {
        C2706h.m14205f(input, "input");
        return this.nativePattern.matcher(input).useAnchoringBounds(false).useTransparentBounds(true).region(i6, input.length()).lookingAt();
    }

    public final String replace(CharSequence input, String replacement) {
        C2706h.m14205f(input, "input");
        C2706h.m14205f(replacement, "replacement");
        String replaceAll = this.nativePattern.matcher(input).replaceAll(replacement);
        C2706h.m14204e(replaceAll, "nativePattern.matcher(in…).replaceAll(replacement)");
        return replaceAll;
    }

    public final String replace(CharSequence input, InterfaceC3031l<? super InterfaceC2739i, ? extends CharSequence> transform) {
        C2706h.m14205f(input, "input");
        C2706h.m14205f(transform, "transform");
        int i6 = 0;
        InterfaceC2739i find$default = find$default(this, input, 0, 2, null);
        if (find$default == null) {
            return input.toString();
        }
        int length = input.length();
        StringBuilder sb = new StringBuilder(length);
        do {
            sb.append(input, i6, find$default.mo14303a().m16632h().intValue());
            sb.append(transform.invoke(find$default));
            i6 = find$default.mo14303a().m16631g().intValue() + 1;
            find$default = find$default.next();
            if (i6 >= length) {
                break;
            }
        } while (find$default != null);
        if (i6 < length) {
            sb.append(input, i6, length);
        }
        String sb2 = sb.toString();
        C2706h.m14204e(sb2, "sb.toString()");
        return sb2;
    }

    public final String replaceFirst(CharSequence input, String replacement) {
        C2706h.m14205f(input, "input");
        C2706h.m14205f(replacement, "replacement");
        String replaceFirst = this.nativePattern.matcher(input).replaceFirst(replacement);
        C2706h.m14204e(replaceFirst, "nativePattern.matcher(in…replaceFirst(replacement)");
        return replaceFirst;
    }

    public final List<String> split(CharSequence input, int i6) {
        C2706h.m14205f(input, "input");
        StringsKt__StringsKt.m14349i0(i6);
        Matcher matcher = this.nativePattern.matcher(input);
        if (i6 == 1 || !matcher.find()) {
            return C2661l.m14087b(input.toString());
        }
        ArrayList arrayList = new ArrayList(i6 > 0 ? C3308f.m16645d(i6, 10) : 10);
        int i7 = i6 - 1;
        int i8 = 0;
        do {
            arrayList.add(input.subSequence(i8, matcher.start()).toString());
            i8 = matcher.end();
            if (i7 >= 0 && arrayList.size() == i7) {
                break;
            }
        } while (matcher.find());
        arrayList.add(input.subSequence(i8, input.length()).toString());
        return arrayList;
    }

    public final InterfaceC2720g<String> splitToSequence(CharSequence input, int i6) {
        InterfaceC2720g<String> m14295b;
        C2706h.m14205f(input, "input");
        StringsKt__StringsKt.m14349i0(i6);
        m14295b = C2724k.m14295b(new Regex$splitToSequence$1(this, input, i6, null));
        return m14295b;
    }

    public final Pattern toPattern() {
        return this.nativePattern;
    }

    public String toString() {
        String pattern = this.nativePattern.toString();
        C2706h.m14204e(pattern, "nativePattern.toString()");
        return pattern;
    }
}
