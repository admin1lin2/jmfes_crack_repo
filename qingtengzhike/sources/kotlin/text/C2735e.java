package kotlin.text;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Pair;
import kotlin.jvm.internal.C2706h;
import kotlin.sequences.InterfaceC2720g;
import p097n4.InterfaceC3035p;
import p104o4.InterfaceC3064a;
import p124r4.C3305c;
import p124r4.C3308f;

/* renamed from: kotlin.text.e */
/* loaded from: classes.dex */
final class C2735e implements InterfaceC2720g<C3305c> {

    /* renamed from: a */
    private final CharSequence f12510a;

    /* renamed from: b */
    private final int f12511b;

    /* renamed from: c */
    private final int f12512c;

    /* renamed from: d */
    private final InterfaceC3035p<CharSequence, Integer, Pair<Integer, Integer>> f12513d;

    /* renamed from: kotlin.text.e$a */
    public static final class a implements Iterator<C3305c>, InterfaceC3064a {

        /* renamed from: c */
        private int f12514c = -1;

        /* renamed from: f */
        private int f12515f;

        /* renamed from: g */
        private int f12516g;

        /* renamed from: h */
        private C3305c f12517h;

        /* renamed from: i */
        private int f12518i;

        a() {
            int m16647f;
            m16647f = C3308f.m16647f(C2735e.this.f12511b, 0, C2735e.this.f12510a.length());
            this.f12515f = m16647f;
            this.f12516g = m16647f;
        }

        /* JADX WARN: Code restructure failed: missing block: B:9:0x0021, code lost:
        
            if (r0 < r6.f12519j.f12512c) goto L9;
         */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private final void m14378a() {
            /*
                r6 = this;
                int r0 = r6.f12516g
                r1 = 0
                if (r0 >= 0) goto Lc
                r6.f12514c = r1
                r0 = 0
                r6.f12517h = r0
                goto L99
            Lc:
                kotlin.text.e r0 = kotlin.text.C2735e.this
                int r0 = kotlin.text.C2735e.m14376d(r0)
                r2 = -1
                r3 = 1
                if (r0 <= 0) goto L23
                int r0 = r6.f12518i
                int r0 = r0 + r3
                r6.f12518i = r0
                kotlin.text.e r4 = kotlin.text.C2735e.this
                int r4 = kotlin.text.C2735e.m14376d(r4)
                if (r0 >= r4) goto L31
            L23:
                int r0 = r6.f12516g
                kotlin.text.e r4 = kotlin.text.C2735e.this
                java.lang.CharSequence r4 = kotlin.text.C2735e.m14375c(r4)
                int r4 = r4.length()
                if (r0 <= r4) goto L47
            L31:
                r4.c r0 = new r4.c
                int r1 = r6.f12515f
                kotlin.text.e r4 = kotlin.text.C2735e.this
                java.lang.CharSequence r4 = kotlin.text.C2735e.m14375c(r4)
                int r4 = kotlin.text.StringsKt__StringsKt.m14327M(r4)
                r0.<init>(r1, r4)
            L42:
                r6.f12517h = r0
            L44:
                r6.f12516g = r2
                goto L97
            L47:
                kotlin.text.e r0 = kotlin.text.C2735e.this
                n4.p r0 = kotlin.text.C2735e.m14374b(r0)
                kotlin.text.e r4 = kotlin.text.C2735e.this
                java.lang.CharSequence r4 = kotlin.text.C2735e.m14375c(r4)
                int r5 = r6.f12516g
                java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
                java.lang.Object r0 = r0.invoke(r4, r5)
                kotlin.Pair r0 = (kotlin.Pair) r0
                if (r0 != 0) goto L73
                r4.c r0 = new r4.c
                int r1 = r6.f12515f
                kotlin.text.e r4 = kotlin.text.C2735e.this
                java.lang.CharSequence r4 = kotlin.text.C2735e.m14375c(r4)
                int r4 = kotlin.text.StringsKt__StringsKt.m14327M(r4)
                r0.<init>(r1, r4)
                goto L42
            L73:
                java.lang.Object r2 = r0.component1()
                java.lang.Number r2 = (java.lang.Number) r2
                int r2 = r2.intValue()
                java.lang.Object r0 = r0.component2()
                java.lang.Number r0 = (java.lang.Number) r0
                int r0 = r0.intValue()
                int r4 = r6.f12515f
                r4.c r4 = p124r4.C3306d.m16641i(r4, r2)
                r6.f12517h = r4
                int r2 = r2 + r0
                r6.f12515f = r2
                if (r0 != 0) goto L95
                r1 = 1
            L95:
                int r2 = r2 + r1
                goto L44
            L97:
                r6.f12514c = r3
            L99:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.text.C2735e.a.m14378a():void");
        }

        @Override // java.util.Iterator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public C3305c next() {
            if (this.f12514c == -1) {
                m14378a();
            }
            if (this.f12514c == 0) {
                throw new NoSuchElementException();
            }
            C3305c c3305c = this.f12517h;
            C2706h.m14203d(c3305c, "null cannot be cast to non-null type kotlin.ranges.IntRange");
            this.f12517h = null;
            this.f12514c = -1;
            return c3305c;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f12514c == -1) {
                m14378a();
            }
            return this.f12514c == 1;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2735e(CharSequence input, int i6, int i7, InterfaceC3035p<? super CharSequence, ? super Integer, Pair<Integer, Integer>> getNextMatch) {
        C2706h.m14205f(input, "input");
        C2706h.m14205f(getNextMatch, "getNextMatch");
        this.f12510a = input;
        this.f12511b = i6;
        this.f12512c = i7;
        this.f12513d = getNextMatch;
    }

    @Override // kotlin.sequences.InterfaceC2720g
    public Iterator<C3305c> iterator() {
        return new a();
    }
}
