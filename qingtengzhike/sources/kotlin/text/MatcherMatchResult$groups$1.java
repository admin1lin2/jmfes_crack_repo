package kotlin.text;

import java.util.Iterator;
import java.util.regex.MatchResult;
import kotlin.collections.AbstractCollection;
import kotlin.collections.C2662m;
import kotlin.collections.C2670u;
import kotlin.jvm.internal.C2706h;
import kotlin.sequences.InterfaceC2720g;
import kotlin.sequences.SequencesKt___SequencesKt;
import p097n4.InterfaceC3031l;
import p124r4.C3305c;

/* loaded from: classes.dex */
public final class MatcherMatchResult$groups$1 extends AbstractCollection<C2737g> implements InterfaceC2738h {

    /* renamed from: c */
    final /* synthetic */ MatcherMatchResult f12498c;

    MatcherMatchResult$groups$1(MatcherMatchResult matcherMatchResult) {
        this.f12498c = matcherMatchResult;
    }

    /* renamed from: a */
    public /* bridge */ boolean m14304a(C2737g c2737g) {
        return super.contains(c2737g);
    }

    /* renamed from: b */
    public C2737g m14305b(int i6) {
        MatchResult m14302c;
        C3305c m14388i;
        MatchResult m14302c2;
        m14302c = this.f12498c.m14302c();
        m14388i = C2740j.m14388i(m14302c, i6);
        if (m14388i.m16632h().intValue() < 0) {
            return null;
        }
        m14302c2 = this.f12498c.m14302c();
        String group = m14302c2.group(i6);
        C2706h.m14204e(group, "matchResult.group(index)");
        return new C2737g(group, m14388i);
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj == null ? true : obj instanceof C2737g) {
            return m14304a((C2737g) obj);
        }
        return false;
    }

    @Override // kotlin.collections.AbstractCollection
    public int getSize() {
        MatchResult m14302c;
        m14302c = this.f12498c.m14302c();
        return m14302c.groupCount() + 1;
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        return false;
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator<C2737g> iterator() {
        C3305c m14092g;
        InterfaceC2720g m14140z;
        InterfaceC2720g m14257p;
        m14092g = C2662m.m14092g(this);
        m14140z = C2670u.m14140z(m14092g);
        m14257p = SequencesKt___SequencesKt.m14257p(m14140z, new InterfaceC3031l<Integer, C2737g>() { // from class: kotlin.text.MatcherMatchResult$groups$1$iterator$1
            {
                super(1);
            }

            @Override // p097n4.InterfaceC3031l
            public /* bridge */ /* synthetic */ C2737g invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final C2737g invoke(int i6) {
                return MatcherMatchResult$groups$1.this.m14305b(i6);
            }
        });
        return m14257p.iterator();
    }
}
