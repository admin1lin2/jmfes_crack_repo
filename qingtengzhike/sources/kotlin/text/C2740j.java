package kotlin.text;

import java.util.Iterator;
import java.util.regex.MatchResult;
import java.util.regex.Matcher;
import p124r4.C3305c;
import p124r4.C3308f;

/* renamed from: kotlin.text.j */
/* loaded from: classes.dex */
public final class C2740j {
    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public static final InterfaceC2739i m14385f(Matcher matcher, int i6, CharSequence charSequence) {
        if (matcher.find(i6)) {
            return new MatcherMatchResult(matcher, charSequence);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public static final InterfaceC2739i m14386g(Matcher matcher, CharSequence charSequence) {
        if (matcher.matches()) {
            return new MatcherMatchResult(matcher, charSequence);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public static final C3305c m14387h(MatchResult matchResult) {
        C3305c m16650i;
        m16650i = C3308f.m16650i(matchResult.start(), matchResult.end());
        return m16650i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public static final C3305c m14388i(MatchResult matchResult, int i6) {
        C3305c m16650i;
        m16650i = C3308f.m16650i(matchResult.start(i6), matchResult.end(i6));
        return m16650i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public static final int m14389j(Iterable<? extends InterfaceC2736f> iterable) {
        Iterator<? extends InterfaceC2736f> it = iterable.iterator();
        int i6 = 0;
        while (it.hasNext()) {
            i6 |= it.next().getValue();
        }
        return i6;
    }
}
