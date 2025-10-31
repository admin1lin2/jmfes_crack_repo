package kotlin.text;

import java.util.regex.MatchResult;
import java.util.regex.Matcher;
import kotlin.jvm.internal.C2706h;
import p124r4.C3305c;

/* loaded from: classes.dex */
final class MatcherMatchResult implements InterfaceC2739i {

    /* renamed from: a */
    private final Matcher f12495a;

    /* renamed from: b */
    private final CharSequence f12496b;

    /* renamed from: c */
    private final InterfaceC2738h f12497c;

    public MatcherMatchResult(Matcher matcher, CharSequence input) {
        C2706h.m14205f(matcher, "matcher");
        C2706h.m14205f(input, "input");
        this.f12495a = matcher;
        this.f12496b = input;
        this.f12497c = new MatcherMatchResult$groups$1(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public final MatchResult m14302c() {
        return this.f12495a;
    }

    @Override // kotlin.text.InterfaceC2739i
    /* renamed from: a */
    public C3305c mo14303a() {
        C3305c m14387h;
        m14387h = C2740j.m14387h(m14302c());
        return m14387h;
    }

    @Override // kotlin.text.InterfaceC2739i
    public InterfaceC2739i next() {
        InterfaceC2739i m14385f;
        int end = m14302c().end() + (m14302c().end() == m14302c().start() ? 1 : 0);
        if (end > this.f12496b.length()) {
            return null;
        }
        Matcher matcher = this.f12495a.pattern().matcher(this.f12496b);
        C2706h.m14204e(matcher, "matcher.pattern().matcher(input)");
        m14385f = C2740j.m14385f(matcher, end, this.f12496b);
        return m14385f;
    }
}
