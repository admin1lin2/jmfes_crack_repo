package p061i3;

import com.google.gson.AbstractC1911i;
import com.google.gson.AbstractC1931p;
import com.google.gson.C1906d;
import com.google.gson.C1908f;
import com.google.gson.C1925j;
import com.google.gson.C1926k;
import com.google.gson.C1928m;
import com.google.gson.InterfaceC1932q;
import com.google.gson.JsonIOException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.internal.LazilyParsedNumber;
import com.google.gson.stream.JsonToken;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Currency;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;
import p054h3.InterfaceC2509c;
import p075k3.C2621a;
import p082l3.C2939a;
import p082l3.C2940b;

/* renamed from: i3.n */
/* loaded from: classes.dex */
public final class C2551n {

    /* renamed from: A */
    public static final AbstractC1931p<String> f12054A;

    /* renamed from: B */
    public static final AbstractC1931p<BigDecimal> f12055B;

    /* renamed from: C */
    public static final AbstractC1931p<BigInteger> f12056C;

    /* renamed from: D */
    public static final InterfaceC1932q f12057D;

    /* renamed from: E */
    public static final AbstractC1931p<StringBuilder> f12058E;

    /* renamed from: F */
    public static final InterfaceC1932q f12059F;

    /* renamed from: G */
    public static final AbstractC1931p<StringBuffer> f12060G;

    /* renamed from: H */
    public static final InterfaceC1932q f12061H;

    /* renamed from: I */
    public static final AbstractC1931p<URL> f12062I;

    /* renamed from: J */
    public static final InterfaceC1932q f12063J;

    /* renamed from: K */
    public static final AbstractC1931p<URI> f12064K;

    /* renamed from: L */
    public static final InterfaceC1932q f12065L;

    /* renamed from: M */
    public static final AbstractC1931p<InetAddress> f12066M;

    /* renamed from: N */
    public static final InterfaceC1932q f12067N;

    /* renamed from: O */
    public static final AbstractC1931p<UUID> f12068O;

    /* renamed from: P */
    public static final InterfaceC1932q f12069P;

    /* renamed from: Q */
    public static final AbstractC1931p<Currency> f12070Q;

    /* renamed from: R */
    public static final InterfaceC1932q f12071R;

    /* renamed from: S */
    public static final InterfaceC1932q f12072S;

    /* renamed from: T */
    public static final AbstractC1931p<Calendar> f12073T;

    /* renamed from: U */
    public static final InterfaceC1932q f12074U;

    /* renamed from: V */
    public static final AbstractC1931p<Locale> f12075V;

    /* renamed from: W */
    public static final InterfaceC1932q f12076W;

    /* renamed from: X */
    public static final AbstractC1931p<AbstractC1911i> f12077X;

    /* renamed from: Y */
    public static final InterfaceC1932q f12078Y;

    /* renamed from: Z */
    public static final InterfaceC1932q f12079Z;

    /* renamed from: a */
    public static final AbstractC1931p<Class> f12080a;

    /* renamed from: b */
    public static final InterfaceC1932q f12081b;

    /* renamed from: c */
    public static final AbstractC1931p<BitSet> f12082c;

    /* renamed from: d */
    public static final InterfaceC1932q f12083d;

    /* renamed from: e */
    public static final AbstractC1931p<Boolean> f12084e;

    /* renamed from: f */
    public static final AbstractC1931p<Boolean> f12085f;

    /* renamed from: g */
    public static final InterfaceC1932q f12086g;

    /* renamed from: h */
    public static final AbstractC1931p<Number> f12087h;

    /* renamed from: i */
    public static final InterfaceC1932q f12088i;

    /* renamed from: j */
    public static final AbstractC1931p<Number> f12089j;

    /* renamed from: k */
    public static final InterfaceC1932q f12090k;

    /* renamed from: l */
    public static final AbstractC1931p<Number> f12091l;

    /* renamed from: m */
    public static final InterfaceC1932q f12092m;

    /* renamed from: n */
    public static final AbstractC1931p<AtomicInteger> f12093n;

    /* renamed from: o */
    public static final InterfaceC1932q f12094o;

    /* renamed from: p */
    public static final AbstractC1931p<AtomicBoolean> f12095p;

    /* renamed from: q */
    public static final InterfaceC1932q f12096q;

    /* renamed from: r */
    public static final AbstractC1931p<AtomicIntegerArray> f12097r;

    /* renamed from: s */
    public static final InterfaceC1932q f12098s;

    /* renamed from: t */
    public static final AbstractC1931p<Number> f12099t;

    /* renamed from: u */
    public static final AbstractC1931p<Number> f12100u;

    /* renamed from: v */
    public static final AbstractC1931p<Number> f12101v;

    /* renamed from: w */
    public static final AbstractC1931p<Number> f12102w;

    /* renamed from: x */
    public static final InterfaceC1932q f12103x;

    /* renamed from: y */
    public static final AbstractC1931p<Character> f12104y;

    /* renamed from: z */
    public static final InterfaceC1932q f12105z;

    /* renamed from: i3.n$a */
    static class a extends AbstractC1931p<AtomicIntegerArray> {
        a() {
        }

        @Override // com.google.gson.AbstractC1931p
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public AtomicIntegerArray mo11028b(C2939a c2939a) {
            ArrayList arrayList = new ArrayList();
            c2939a.mo13512c();
            while (c2939a.mo13518u()) {
                try {
                    arrayList.add(Integer.valueOf(c2939a.mo13505G()));
                } catch (NumberFormatException e6) {
                    throw new JsonSyntaxException(e6);
                }
            }
            c2939a.mo13515l();
            int size = arrayList.size();
            AtomicIntegerArray atomicIntegerArray = new AtomicIntegerArray(size);
            for (int i6 = 0; i6 < size; i6++) {
                atomicIntegerArray.set(i6, ((Integer) arrayList.get(i6)).intValue());
            }
            return atomicIntegerArray;
        }

        @Override // com.google.gson.AbstractC1931p
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo11029d(C2940b c2940b, AtomicIntegerArray atomicIntegerArray) {
            c2940b.mo13528g();
            int length = atomicIntegerArray.length();
            for (int i6 = 0; i6 < length; i6++) {
                c2940b.mo13522N(atomicIntegerArray.get(i6));
            }
            c2940b.mo13530l();
        }
    }

    /* renamed from: i3.n$a0 */
    static class a0 implements InterfaceC1932q {

        /* renamed from: c */
        final /* synthetic */ Class f12106c;

        /* renamed from: f */
        final /* synthetic */ AbstractC1931p f12107f;

        /* JADX INFO: Add missing generic type declarations: [T1] */
        /* renamed from: i3.n$a0$a */
        class a<T1> extends AbstractC1931p<T1> {

            /* renamed from: a */
            final /* synthetic */ Class f12108a;

            a(Class cls) {
                this.f12108a = cls;
            }

            @Override // com.google.gson.AbstractC1931p
            /* renamed from: b */
            public T1 mo11028b(C2939a c2939a) {
                T1 t12 = (T1) a0.this.f12107f.mo11028b(c2939a);
                if (t12 == null || this.f12108a.isInstance(t12)) {
                    return t12;
                }
                throw new JsonSyntaxException("Expected a " + this.f12108a.getName() + " but was " + t12.getClass().getName());
            }

            @Override // com.google.gson.AbstractC1931p
            /* renamed from: d */
            public void mo11029d(C2940b c2940b, T1 t12) {
                a0.this.f12107f.mo11029d(c2940b, t12);
            }
        }

        a0(Class cls, AbstractC1931p abstractC1931p) {
            this.f12106c = cls;
            this.f12107f = abstractC1931p;
        }

        @Override // com.google.gson.InterfaceC1932q
        /* renamed from: a */
        public <T2> AbstractC1931p<T2> mo11101a(C1906d c1906d, C2621a<T2> c2621a) {
            Class<? super T2> m13921c = c2621a.m13921c();
            if (this.f12106c.isAssignableFrom(m13921c)) {
                return new a(m13921c);
            }
            return null;
        }

        public String toString() {
            return "Factory[typeHierarchy=" + this.f12106c.getName() + ",adapter=" + this.f12107f + "]";
        }
    }

    /* renamed from: i3.n$b */
    static class b extends AbstractC1931p<Number> {
        b() {
        }

        @Override // com.google.gson.AbstractC1931p
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number mo11028b(C2939a c2939a) {
            if (c2939a.mo13510O() == JsonToken.NULL) {
                c2939a.mo13508K();
                return null;
            }
            try {
                return Long.valueOf(c2939a.mo13506H());
            } catch (NumberFormatException e6) {
                throw new JsonSyntaxException(e6);
            }
        }

        @Override // com.google.gson.AbstractC1931p
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo11029d(C2940b c2940b, Number number) {
            c2940b.mo13524P(number);
        }
    }

    /* renamed from: i3.n$b0 */
    static /* synthetic */ class b0 {

        /* renamed from: a */
        static final /* synthetic */ int[] f12110a;

        static {
            int[] iArr = new int[JsonToken.values().length];
            f12110a = iArr;
            try {
                iArr[JsonToken.NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12110a[JsonToken.BOOLEAN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12110a[JsonToken.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f12110a[JsonToken.NULL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f12110a[JsonToken.BEGIN_ARRAY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f12110a[JsonToken.BEGIN_OBJECT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f12110a[JsonToken.END_DOCUMENT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f12110a[JsonToken.NAME.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f12110a[JsonToken.END_OBJECT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f12110a[JsonToken.END_ARRAY.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* renamed from: i3.n$c */
    static class c extends AbstractC1931p<Number> {
        c() {
        }

        @Override // com.google.gson.AbstractC1931p
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number mo11028b(C2939a c2939a) {
            if (c2939a.mo13510O() != JsonToken.NULL) {
                return Float.valueOf((float) c2939a.mo13504F());
            }
            c2939a.mo13508K();
            return null;
        }

        @Override // com.google.gson.AbstractC1931p
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo11029d(C2940b c2940b, Number number) {
            c2940b.mo13524P(number);
        }
    }

    /* renamed from: i3.n$c0 */
    static class c0 extends AbstractC1931p<Boolean> {
        c0() {
        }

        @Override // com.google.gson.AbstractC1931p
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Boolean mo11028b(C2939a c2939a) {
            if (c2939a.mo13510O() != JsonToken.NULL) {
                return c2939a.mo13510O() == JsonToken.STRING ? Boolean.valueOf(Boolean.parseBoolean(c2939a.mo13509M())) : Boolean.valueOf(c2939a.mo13503E());
            }
            c2939a.mo13508K();
            return null;
        }

        @Override // com.google.gson.AbstractC1931p
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo11029d(C2940b c2940b, Boolean bool) {
            c2940b.mo13523O(bool);
        }
    }

    /* renamed from: i3.n$d */
    static class d extends AbstractC1931p<Number> {
        d() {
        }

        @Override // com.google.gson.AbstractC1931p
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number mo11028b(C2939a c2939a) {
            if (c2939a.mo13510O() != JsonToken.NULL) {
                return Double.valueOf(c2939a.mo13504F());
            }
            c2939a.mo13508K();
            return null;
        }

        @Override // com.google.gson.AbstractC1931p
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo11029d(C2940b c2940b, Number number) {
            c2940b.mo13524P(number);
        }
    }

    /* renamed from: i3.n$d0 */
    static class d0 extends AbstractC1931p<Boolean> {
        d0() {
        }

        @Override // com.google.gson.AbstractC1931p
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Boolean mo11028b(C2939a c2939a) {
            if (c2939a.mo13510O() != JsonToken.NULL) {
                return Boolean.valueOf(c2939a.mo13509M());
            }
            c2939a.mo13508K();
            return null;
        }

        @Override // com.google.gson.AbstractC1931p
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo11029d(C2940b c2940b, Boolean bool) {
            c2940b.mo13525Q(bool == null ? "null" : bool.toString());
        }
    }

    /* renamed from: i3.n$e */
    static class e extends AbstractC1931p<Number> {
        e() {
        }

        @Override // com.google.gson.AbstractC1931p
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number mo11028b(C2939a c2939a) {
            JsonToken mo13510O = c2939a.mo13510O();
            int i6 = b0.f12110a[mo13510O.ordinal()];
            if (i6 == 1 || i6 == 3) {
                return new LazilyParsedNumber(c2939a.mo13509M());
            }
            if (i6 == 4) {
                c2939a.mo13508K();
                return null;
            }
            throw new JsonSyntaxException("Expecting number, got: " + mo13510O);
        }

        @Override // com.google.gson.AbstractC1931p
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo11029d(C2940b c2940b, Number number) {
            c2940b.mo13524P(number);
        }
    }

    /* renamed from: i3.n$e0 */
    static class e0 extends AbstractC1931p<Number> {
        e0() {
        }

        @Override // com.google.gson.AbstractC1931p
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number mo11028b(C2939a c2939a) {
            if (c2939a.mo13510O() == JsonToken.NULL) {
                c2939a.mo13508K();
                return null;
            }
            try {
                return Byte.valueOf((byte) c2939a.mo13505G());
            } catch (NumberFormatException e6) {
                throw new JsonSyntaxException(e6);
            }
        }

        @Override // com.google.gson.AbstractC1931p
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo11029d(C2940b c2940b, Number number) {
            c2940b.mo13524P(number);
        }
    }

    /* renamed from: i3.n$f */
    static class f extends AbstractC1931p<Character> {
        f() {
        }

        @Override // com.google.gson.AbstractC1931p
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Character mo11028b(C2939a c2939a) {
            if (c2939a.mo13510O() == JsonToken.NULL) {
                c2939a.mo13508K();
                return null;
            }
            String mo13509M = c2939a.mo13509M();
            if (mo13509M.length() == 1) {
                return Character.valueOf(mo13509M.charAt(0));
            }
            throw new JsonSyntaxException("Expecting character, got: " + mo13509M);
        }

        @Override // com.google.gson.AbstractC1931p
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo11029d(C2940b c2940b, Character ch) {
            c2940b.mo13525Q(ch == null ? null : String.valueOf(ch));
        }
    }

    /* renamed from: i3.n$f0 */
    static class f0 extends AbstractC1931p<Number> {
        f0() {
        }

        @Override // com.google.gson.AbstractC1931p
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number mo11028b(C2939a c2939a) {
            if (c2939a.mo13510O() == JsonToken.NULL) {
                c2939a.mo13508K();
                return null;
            }
            try {
                return Short.valueOf((short) c2939a.mo13505G());
            } catch (NumberFormatException e6) {
                throw new JsonSyntaxException(e6);
            }
        }

        @Override // com.google.gson.AbstractC1931p
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo11029d(C2940b c2940b, Number number) {
            c2940b.mo13524P(number);
        }
    }

    /* renamed from: i3.n$g */
    static class g extends AbstractC1931p<String> {
        g() {
        }

        @Override // com.google.gson.AbstractC1931p
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public String mo11028b(C2939a c2939a) {
            JsonToken mo13510O = c2939a.mo13510O();
            if (mo13510O != JsonToken.NULL) {
                return mo13510O == JsonToken.BOOLEAN ? Boolean.toString(c2939a.mo13503E()) : c2939a.mo13509M();
            }
            c2939a.mo13508K();
            return null;
        }

        @Override // com.google.gson.AbstractC1931p
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo11029d(C2940b c2940b, String str) {
            c2940b.mo13525Q(str);
        }
    }

    /* renamed from: i3.n$g0 */
    static class g0 extends AbstractC1931p<Number> {
        g0() {
        }

        @Override // com.google.gson.AbstractC1931p
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number mo11028b(C2939a c2939a) {
            if (c2939a.mo13510O() == JsonToken.NULL) {
                c2939a.mo13508K();
                return null;
            }
            try {
                return Integer.valueOf(c2939a.mo13505G());
            } catch (NumberFormatException e6) {
                throw new JsonSyntaxException(e6);
            }
        }

        @Override // com.google.gson.AbstractC1931p
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo11029d(C2940b c2940b, Number number) {
            c2940b.mo13524P(number);
        }
    }

    /* renamed from: i3.n$h */
    static class h extends AbstractC1931p<BigDecimal> {
        h() {
        }

        @Override // com.google.gson.AbstractC1931p
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public BigDecimal mo11028b(C2939a c2939a) {
            if (c2939a.mo13510O() == JsonToken.NULL) {
                c2939a.mo13508K();
                return null;
            }
            try {
                return new BigDecimal(c2939a.mo13509M());
            } catch (NumberFormatException e6) {
                throw new JsonSyntaxException(e6);
            }
        }

        @Override // com.google.gson.AbstractC1931p
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo11029d(C2940b c2940b, BigDecimal bigDecimal) {
            c2940b.mo13524P(bigDecimal);
        }
    }

    /* renamed from: i3.n$h0 */
    static class h0 extends AbstractC1931p<AtomicInteger> {
        h0() {
        }

        @Override // com.google.gson.AbstractC1931p
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public AtomicInteger mo11028b(C2939a c2939a) {
            try {
                return new AtomicInteger(c2939a.mo13505G());
            } catch (NumberFormatException e6) {
                throw new JsonSyntaxException(e6);
            }
        }

        @Override // com.google.gson.AbstractC1931p
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo11029d(C2940b c2940b, AtomicInteger atomicInteger) {
            c2940b.mo13522N(atomicInteger.get());
        }
    }

    /* renamed from: i3.n$i */
    static class i extends AbstractC1931p<BigInteger> {
        i() {
        }

        @Override // com.google.gson.AbstractC1931p
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public BigInteger mo11028b(C2939a c2939a) {
            if (c2939a.mo13510O() == JsonToken.NULL) {
                c2939a.mo13508K();
                return null;
            }
            try {
                return new BigInteger(c2939a.mo13509M());
            } catch (NumberFormatException e6) {
                throw new JsonSyntaxException(e6);
            }
        }

        @Override // com.google.gson.AbstractC1931p
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo11029d(C2940b c2940b, BigInteger bigInteger) {
            c2940b.mo13524P(bigInteger);
        }
    }

    /* renamed from: i3.n$i0 */
    static class i0 extends AbstractC1931p<AtomicBoolean> {
        i0() {
        }

        @Override // com.google.gson.AbstractC1931p
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public AtomicBoolean mo11028b(C2939a c2939a) {
            return new AtomicBoolean(c2939a.mo13503E());
        }

        @Override // com.google.gson.AbstractC1931p
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo11029d(C2940b c2940b, AtomicBoolean atomicBoolean) {
            c2940b.mo13526R(atomicBoolean.get());
        }
    }

    /* renamed from: i3.n$j */
    static class j extends AbstractC1931p<StringBuilder> {
        j() {
        }

        @Override // com.google.gson.AbstractC1931p
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public StringBuilder mo11028b(C2939a c2939a) {
            if (c2939a.mo13510O() != JsonToken.NULL) {
                return new StringBuilder(c2939a.mo13509M());
            }
            c2939a.mo13508K();
            return null;
        }

        @Override // com.google.gson.AbstractC1931p
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo11029d(C2940b c2940b, StringBuilder sb) {
            c2940b.mo13525Q(sb == null ? null : sb.toString());
        }
    }

    /* renamed from: i3.n$j0 */
    private static final class j0<T extends Enum<T>> extends AbstractC1931p<T> {

        /* renamed from: a */
        private final Map<String, T> f12111a = new HashMap();

        /* renamed from: b */
        private final Map<T, String> f12112b = new HashMap();

        public j0(Class<T> cls) {
            try {
                for (T t5 : cls.getEnumConstants()) {
                    String name = t5.name();
                    InterfaceC2509c interfaceC2509c = (InterfaceC2509c) cls.getField(name).getAnnotation(InterfaceC2509c.class);
                    if (interfaceC2509c != null) {
                        name = interfaceC2509c.value();
                        for (String str : interfaceC2509c.alternate()) {
                            this.f12111a.put(str, t5);
                        }
                    }
                    this.f12111a.put(name, t5);
                    this.f12112b.put(t5, name);
                }
            } catch (NoSuchFieldException e6) {
                throw new AssertionError(e6);
            }
        }

        @Override // com.google.gson.AbstractC1931p
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public T mo11028b(C2939a c2939a) {
            if (c2939a.mo13510O() != JsonToken.NULL) {
                return this.f12111a.get(c2939a.mo13509M());
            }
            c2939a.mo13508K();
            return null;
        }

        @Override // com.google.gson.AbstractC1931p
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo11029d(C2940b c2940b, T t5) {
            c2940b.mo13525Q(t5 == null ? null : this.f12112b.get(t5));
        }
    }

    /* renamed from: i3.n$k */
    static class k extends AbstractC1931p<Class> {
        k() {
        }

        @Override // com.google.gson.AbstractC1931p
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Class mo11028b(C2939a c2939a) {
            throw new UnsupportedOperationException("Attempted to deserialize a java.lang.Class. Forgot to register a type adapter?");
        }

        @Override // com.google.gson.AbstractC1931p
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo11029d(C2940b c2940b, Class cls) {
            throw new UnsupportedOperationException("Attempted to serialize java.lang.Class: " + cls.getName() + ". Forgot to register a type adapter?");
        }
    }

    /* renamed from: i3.n$l */
    static class l extends AbstractC1931p<StringBuffer> {
        l() {
        }

        @Override // com.google.gson.AbstractC1931p
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public StringBuffer mo11028b(C2939a c2939a) {
            if (c2939a.mo13510O() != JsonToken.NULL) {
                return new StringBuffer(c2939a.mo13509M());
            }
            c2939a.mo13508K();
            return null;
        }

        @Override // com.google.gson.AbstractC1931p
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo11029d(C2940b c2940b, StringBuffer stringBuffer) {
            c2940b.mo13525Q(stringBuffer == null ? null : stringBuffer.toString());
        }
    }

    /* renamed from: i3.n$m */
    static class m extends AbstractC1931p<URL> {
        m() {
        }

        @Override // com.google.gson.AbstractC1931p
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public URL mo11028b(C2939a c2939a) {
            if (c2939a.mo13510O() == JsonToken.NULL) {
                c2939a.mo13508K();
                return null;
            }
            String mo13509M = c2939a.mo13509M();
            if ("null".equals(mo13509M)) {
                return null;
            }
            return new URL(mo13509M);
        }

        @Override // com.google.gson.AbstractC1931p
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo11029d(C2940b c2940b, URL url) {
            c2940b.mo13525Q(url == null ? null : url.toExternalForm());
        }
    }

    /* renamed from: i3.n$n */
    static class n extends AbstractC1931p<URI> {
        n() {
        }

        @Override // com.google.gson.AbstractC1931p
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public URI mo11028b(C2939a c2939a) {
            if (c2939a.mo13510O() == JsonToken.NULL) {
                c2939a.mo13508K();
                return null;
            }
            try {
                String mo13509M = c2939a.mo13509M();
                if ("null".equals(mo13509M)) {
                    return null;
                }
                return new URI(mo13509M);
            } catch (URISyntaxException e6) {
                throw new JsonIOException(e6);
            }
        }

        @Override // com.google.gson.AbstractC1931p
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo11029d(C2940b c2940b, URI uri) {
            c2940b.mo13525Q(uri == null ? null : uri.toASCIIString());
        }
    }

    /* renamed from: i3.n$o */
    static class o extends AbstractC1931p<InetAddress> {
        o() {
        }

        @Override // com.google.gson.AbstractC1931p
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public InetAddress mo11028b(C2939a c2939a) {
            if (c2939a.mo13510O() != JsonToken.NULL) {
                return InetAddress.getByName(c2939a.mo13509M());
            }
            c2939a.mo13508K();
            return null;
        }

        @Override // com.google.gson.AbstractC1931p
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo11029d(C2940b c2940b, InetAddress inetAddress) {
            c2940b.mo13525Q(inetAddress == null ? null : inetAddress.getHostAddress());
        }
    }

    /* renamed from: i3.n$p */
    static class p extends AbstractC1931p<UUID> {
        p() {
        }

        @Override // com.google.gson.AbstractC1931p
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public UUID mo11028b(C2939a c2939a) {
            if (c2939a.mo13510O() != JsonToken.NULL) {
                return UUID.fromString(c2939a.mo13509M());
            }
            c2939a.mo13508K();
            return null;
        }

        @Override // com.google.gson.AbstractC1931p
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo11029d(C2940b c2940b, UUID uuid) {
            c2940b.mo13525Q(uuid == null ? null : uuid.toString());
        }
    }

    /* renamed from: i3.n$q */
    static class q extends AbstractC1931p<Currency> {
        q() {
        }

        @Override // com.google.gson.AbstractC1931p
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Currency mo11028b(C2939a c2939a) {
            return Currency.getInstance(c2939a.mo13509M());
        }

        @Override // com.google.gson.AbstractC1931p
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo11029d(C2940b c2940b, Currency currency) {
            c2940b.mo13525Q(currency.getCurrencyCode());
        }
    }

    /* renamed from: i3.n$r */
    static class r implements InterfaceC1932q {

        /* renamed from: i3.n$r$a */
        class a extends AbstractC1931p<Timestamp> {

            /* renamed from: a */
            final /* synthetic */ AbstractC1931p f12113a;

            a(AbstractC1931p abstractC1931p) {
                this.f12113a = abstractC1931p;
            }

            @Override // com.google.gson.AbstractC1931p
            /* renamed from: e, reason: merged with bridge method [inline-methods] */
            public Timestamp mo11028b(C2939a c2939a) {
                Date date = (Date) this.f12113a.mo11028b(c2939a);
                if (date != null) {
                    return new Timestamp(date.getTime());
                }
                return null;
            }

            @Override // com.google.gson.AbstractC1931p
            /* renamed from: f, reason: merged with bridge method [inline-methods] */
            public void mo11029d(C2940b c2940b, Timestamp timestamp) {
                this.f12113a.mo11029d(c2940b, timestamp);
            }
        }

        r() {
        }

        @Override // com.google.gson.InterfaceC1932q
        /* renamed from: a */
        public <T> AbstractC1931p<T> mo11101a(C1906d c1906d, C2621a<T> c2621a) {
            if (c2621a.m13921c() != Timestamp.class) {
                return null;
            }
            return new a(c1906d.m11016k(Date.class));
        }
    }

    /* renamed from: i3.n$s */
    static class s extends AbstractC1931p<Calendar> {
        s() {
        }

        @Override // com.google.gson.AbstractC1931p
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Calendar mo11028b(C2939a c2939a) {
            if (c2939a.mo13510O() == JsonToken.NULL) {
                c2939a.mo13508K();
                return null;
            }
            c2939a.mo13514f();
            int i6 = 0;
            int i7 = 0;
            int i8 = 0;
            int i9 = 0;
            int i10 = 0;
            int i11 = 0;
            while (c2939a.mo13510O() != JsonToken.END_OBJECT) {
                String mo13507I = c2939a.mo13507I();
                int mo13505G = c2939a.mo13505G();
                if ("year".equals(mo13507I)) {
                    i6 = mo13505G;
                } else if ("month".equals(mo13507I)) {
                    i7 = mo13505G;
                } else if ("dayOfMonth".equals(mo13507I)) {
                    i8 = mo13505G;
                } else if ("hourOfDay".equals(mo13507I)) {
                    i9 = mo13505G;
                } else if ("minute".equals(mo13507I)) {
                    i10 = mo13505G;
                } else if ("second".equals(mo13507I)) {
                    i11 = mo13505G;
                }
            }
            c2939a.mo13516p();
            return new GregorianCalendar(i6, i7, i8, i9, i10, i11);
        }

        @Override // com.google.gson.AbstractC1931p
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo11029d(C2940b c2940b, Calendar calendar) {
            if (calendar == null) {
                c2940b.mo13521D();
                return;
            }
            c2940b.mo13529h();
            c2940b.mo13532y("year");
            c2940b.mo13522N(calendar.get(1));
            c2940b.mo13532y("month");
            c2940b.mo13522N(calendar.get(2));
            c2940b.mo13532y("dayOfMonth");
            c2940b.mo13522N(calendar.get(5));
            c2940b.mo13532y("hourOfDay");
            c2940b.mo13522N(calendar.get(11));
            c2940b.mo13532y("minute");
            c2940b.mo13522N(calendar.get(12));
            c2940b.mo13532y("second");
            c2940b.mo13522N(calendar.get(13));
            c2940b.mo13531p();
        }
    }

    /* renamed from: i3.n$t */
    static class t extends AbstractC1931p<Locale> {
        t() {
        }

        @Override // com.google.gson.AbstractC1931p
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Locale mo11028b(C2939a c2939a) {
            if (c2939a.mo13510O() == JsonToken.NULL) {
                c2939a.mo13508K();
                return null;
            }
            StringTokenizer stringTokenizer = new StringTokenizer(c2939a.mo13509M(), "_");
            String nextToken = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
            String nextToken2 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
            String nextToken3 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
            return (nextToken2 == null && nextToken3 == null) ? new Locale(nextToken) : nextToken3 == null ? new Locale(nextToken, nextToken2) : new Locale(nextToken, nextToken2, nextToken3);
        }

        @Override // com.google.gson.AbstractC1931p
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo11029d(C2940b c2940b, Locale locale) {
            c2940b.mo13525Q(locale == null ? null : locale.toString());
        }
    }

    /* renamed from: i3.n$u */
    static class u extends AbstractC1931p<AbstractC1911i> {
        u() {
        }

        @Override // com.google.gson.AbstractC1931p
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public AbstractC1911i mo11028b(C2939a c2939a) {
            switch (b0.f12110a[c2939a.mo13510O().ordinal()]) {
                case 1:
                    return new C1928m(new LazilyParsedNumber(c2939a.mo13509M()));
                case 2:
                    return new C1928m(Boolean.valueOf(c2939a.mo13503E()));
                case 3:
                    return new C1928m(c2939a.mo13509M());
                case 4:
                    c2939a.mo13508K();
                    return C1925j.f9154c;
                case 5:
                    C1908f c1908f = new C1908f();
                    c2939a.mo13512c();
                    while (c2939a.mo13518u()) {
                        c1908f.m11047m(mo11028b(c2939a));
                    }
                    c2939a.mo13515l();
                    return c1908f;
                case 6:
                    C1926k c1926k = new C1926k();
                    c2939a.mo13514f();
                    while (c2939a.mo13518u()) {
                        c1926k.m11116m(c2939a.mo13507I(), mo11028b(c2939a));
                    }
                    c2939a.mo13516p();
                    return c1926k;
                default:
                    throw new IllegalArgumentException();
            }
        }

        @Override // com.google.gson.AbstractC1931p
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo11029d(C2940b c2940b, AbstractC1911i abstractC1911i) {
            if (abstractC1911i == null || abstractC1911i.m11054j()) {
                c2940b.mo13521D();
                return;
            }
            if (abstractC1911i.m11056l()) {
                C1928m m11052f = abstractC1911i.m11052f();
                if (m11052f.m11128r()) {
                    c2940b.mo13524P(m11052f.m11126o());
                    return;
                } else if (m11052f.m11127p()) {
                    c2940b.mo13526R(m11052f.mo11042a());
                    return;
                } else {
                    c2940b.mo13525Q(m11052f.mo11046h());
                    return;
                }
            }
            if (abstractC1911i.m11053i()) {
                c2940b.mo13528g();
                Iterator<AbstractC1911i> it = abstractC1911i.m11050d().iterator();
                while (it.hasNext()) {
                    mo11029d(c2940b, it.next());
                }
                c2940b.mo13530l();
                return;
            }
            if (!abstractC1911i.m11055k()) {
                throw new IllegalArgumentException("Couldn't write " + abstractC1911i.getClass());
            }
            c2940b.mo13529h();
            for (Map.Entry<String, AbstractC1911i> entry : abstractC1911i.m11051e().m11117n()) {
                c2940b.mo13532y(entry.getKey());
                mo11029d(c2940b, entry.getValue());
            }
            c2940b.mo13531p();
        }
    }

    /* renamed from: i3.n$v */
    static class v extends AbstractC1931p<BitSet> {
        v() {
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x002b, code lost:
        
            if (java.lang.Integer.parseInt(r1) != 0) goto L23;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x002e, code lost:
        
            r5 = false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x0067, code lost:
        
            if (r8.mo13505G() != 0) goto L23;
         */
        @Override // com.google.gson.AbstractC1931p
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.util.BitSet mo11028b(p082l3.C2939a r8) {
            /*
                r7 = this;
                java.util.BitSet r0 = new java.util.BitSet
                r0.<init>()
                r8.mo13512c()
                com.google.gson.stream.JsonToken r1 = r8.mo13510O()
                r2 = 0
                r3 = 0
            Le:
                com.google.gson.stream.JsonToken r4 = com.google.gson.stream.JsonToken.END_ARRAY
                if (r1 == r4) goto L75
                int[] r4 = p061i3.C2551n.b0.f12110a
                int r5 = r1.ordinal()
                r4 = r4[r5]
                r5 = 1
                if (r4 == r5) goto L63
                r6 = 2
                if (r4 == r6) goto L5e
                r6 = 3
                if (r4 != r6) goto L47
                java.lang.String r1 = r8.mo13509M()
                int r1 = java.lang.Integer.parseInt(r1)     // Catch: java.lang.NumberFormatException -> L30
                if (r1 == 0) goto L2e
                goto L69
            L2e:
                r5 = 0
                goto L69
            L30:
                com.google.gson.JsonSyntaxException r8 = new com.google.gson.JsonSyntaxException
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r2 = "Error: Expecting: bitset number value (1, 0), Found: "
                r0.append(r2)
                r0.append(r1)
                java.lang.String r0 = r0.toString()
                r8.<init>(r0)
                throw r8
            L47:
                com.google.gson.JsonSyntaxException r8 = new com.google.gson.JsonSyntaxException
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r2 = "Invalid bitset value type: "
                r0.append(r2)
                r0.append(r1)
                java.lang.String r0 = r0.toString()
                r8.<init>(r0)
                throw r8
            L5e:
                boolean r5 = r8.mo13503E()
                goto L69
            L63:
                int r1 = r8.mo13505G()
                if (r1 == 0) goto L2e
            L69:
                if (r5 == 0) goto L6e
                r0.set(r3)
            L6e:
                int r3 = r3 + 1
                com.google.gson.stream.JsonToken r1 = r8.mo13510O()
                goto Le
            L75:
                r8.mo13515l()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: p061i3.C2551n.v.mo11028b(l3.a):java.util.BitSet");
        }

        @Override // com.google.gson.AbstractC1931p
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo11029d(C2940b c2940b, BitSet bitSet) {
            c2940b.mo13528g();
            int length = bitSet.length();
            for (int i6 = 0; i6 < length; i6++) {
                c2940b.mo13522N(bitSet.get(i6) ? 1L : 0L);
            }
            c2940b.mo13530l();
        }
    }

    /* renamed from: i3.n$w */
    static class w implements InterfaceC1932q {
        w() {
        }

        @Override // com.google.gson.InterfaceC1932q
        /* renamed from: a */
        public <T> AbstractC1931p<T> mo11101a(C1906d c1906d, C2621a<T> c2621a) {
            Class<? super T> m13921c = c2621a.m13921c();
            if (!Enum.class.isAssignableFrom(m13921c) || m13921c == Enum.class) {
                return null;
            }
            if (!m13921c.isEnum()) {
                m13921c = m13921c.getSuperclass();
            }
            return new j0(m13921c);
        }
    }

    /* renamed from: i3.n$x */
    static class x implements InterfaceC1932q {

        /* renamed from: c */
        final /* synthetic */ Class f12115c;

        /* renamed from: f */
        final /* synthetic */ AbstractC1931p f12116f;

        x(Class cls, AbstractC1931p abstractC1931p) {
            this.f12115c = cls;
            this.f12116f = abstractC1931p;
        }

        @Override // com.google.gson.InterfaceC1932q
        /* renamed from: a */
        public <T> AbstractC1931p<T> mo11101a(C1906d c1906d, C2621a<T> c2621a) {
            if (c2621a.m13921c() == this.f12115c) {
                return this.f12116f;
            }
            return null;
        }

        public String toString() {
            return "Factory[type=" + this.f12115c.getName() + ",adapter=" + this.f12116f + "]";
        }
    }

    /* renamed from: i3.n$y */
    static class y implements InterfaceC1932q {

        /* renamed from: c */
        final /* synthetic */ Class f12117c;

        /* renamed from: f */
        final /* synthetic */ Class f12118f;

        /* renamed from: g */
        final /* synthetic */ AbstractC1931p f12119g;

        y(Class cls, Class cls2, AbstractC1931p abstractC1931p) {
            this.f12117c = cls;
            this.f12118f = cls2;
            this.f12119g = abstractC1931p;
        }

        @Override // com.google.gson.InterfaceC1932q
        /* renamed from: a */
        public <T> AbstractC1931p<T> mo11101a(C1906d c1906d, C2621a<T> c2621a) {
            Class<? super T> m13921c = c2621a.m13921c();
            if (m13921c == this.f12117c || m13921c == this.f12118f) {
                return this.f12119g;
            }
            return null;
        }

        public String toString() {
            return "Factory[type=" + this.f12118f.getName() + "+" + this.f12117c.getName() + ",adapter=" + this.f12119g + "]";
        }
    }

    /* renamed from: i3.n$z */
    static class z implements InterfaceC1932q {

        /* renamed from: c */
        final /* synthetic */ Class f12120c;

        /* renamed from: f */
        final /* synthetic */ Class f12121f;

        /* renamed from: g */
        final /* synthetic */ AbstractC1931p f12122g;

        z(Class cls, Class cls2, AbstractC1931p abstractC1931p) {
            this.f12120c = cls;
            this.f12121f = cls2;
            this.f12122g = abstractC1931p;
        }

        @Override // com.google.gson.InterfaceC1932q
        /* renamed from: a */
        public <T> AbstractC1931p<T> mo11101a(C1906d c1906d, C2621a<T> c2621a) {
            Class<? super T> m13921c = c2621a.m13921c();
            if (m13921c == this.f12120c || m13921c == this.f12121f) {
                return this.f12122g;
            }
            return null;
        }

        public String toString() {
            return "Factory[type=" + this.f12120c.getName() + "+" + this.f12121f.getName() + ",adapter=" + this.f12122g + "]";
        }
    }

    static {
        AbstractC1931p<Class> m11132a = new k().m11132a();
        f12080a = m11132a;
        f12081b = m13551a(Class.class, m11132a);
        AbstractC1931p<BitSet> m11132a2 = new v().m11132a();
        f12082c = m11132a2;
        f12083d = m13551a(BitSet.class, m11132a2);
        c0 c0Var = new c0();
        f12084e = c0Var;
        f12085f = new d0();
        f12086g = m13552b(Boolean.TYPE, Boolean.class, c0Var);
        e0 e0Var = new e0();
        f12087h = e0Var;
        f12088i = m13552b(Byte.TYPE, Byte.class, e0Var);
        f0 f0Var = new f0();
        f12089j = f0Var;
        f12090k = m13552b(Short.TYPE, Short.class, f0Var);
        g0 g0Var = new g0();
        f12091l = g0Var;
        f12092m = m13552b(Integer.TYPE, Integer.class, g0Var);
        AbstractC1931p<AtomicInteger> m11132a3 = new h0().m11132a();
        f12093n = m11132a3;
        f12094o = m13551a(AtomicInteger.class, m11132a3);
        AbstractC1931p<AtomicBoolean> m11132a4 = new i0().m11132a();
        f12095p = m11132a4;
        f12096q = m13551a(AtomicBoolean.class, m11132a4);
        AbstractC1931p<AtomicIntegerArray> m11132a5 = new a().m11132a();
        f12097r = m11132a5;
        f12098s = m13551a(AtomicIntegerArray.class, m11132a5);
        f12099t = new b();
        f12100u = new c();
        f12101v = new d();
        e eVar = new e();
        f12102w = eVar;
        f12103x = m13551a(Number.class, eVar);
        f fVar = new f();
        f12104y = fVar;
        f12105z = m13552b(Character.TYPE, Character.class, fVar);
        g gVar = new g();
        f12054A = gVar;
        f12055B = new h();
        f12056C = new i();
        f12057D = m13551a(String.class, gVar);
        j jVar = new j();
        f12058E = jVar;
        f12059F = m13551a(StringBuilder.class, jVar);
        l lVar = new l();
        f12060G = lVar;
        f12061H = m13551a(StringBuffer.class, lVar);
        m mVar = new m();
        f12062I = mVar;
        f12063J = m13551a(URL.class, mVar);
        n nVar = new n();
        f12064K = nVar;
        f12065L = m13551a(URI.class, nVar);
        o oVar = new o();
        f12066M = oVar;
        f12067N = m13554d(InetAddress.class, oVar);
        p pVar = new p();
        f12068O = pVar;
        f12069P = m13551a(UUID.class, pVar);
        AbstractC1931p<Currency> m11132a6 = new q().m11132a();
        f12070Q = m11132a6;
        f12071R = m13551a(Currency.class, m11132a6);
        f12072S = new r();
        s sVar = new s();
        f12073T = sVar;
        f12074U = m13553c(Calendar.class, GregorianCalendar.class, sVar);
        t tVar = new t();
        f12075V = tVar;
        f12076W = m13551a(Locale.class, tVar);
        u uVar = new u();
        f12077X = uVar;
        f12078Y = m13554d(AbstractC1911i.class, uVar);
        f12079Z = new w();
    }

    /* renamed from: a */
    public static <TT> InterfaceC1932q m13551a(Class<TT> cls, AbstractC1931p<TT> abstractC1931p) {
        return new x(cls, abstractC1931p);
    }

    /* renamed from: b */
    public static <TT> InterfaceC1932q m13552b(Class<TT> cls, Class<TT> cls2, AbstractC1931p<? super TT> abstractC1931p) {
        return new y(cls, cls2, abstractC1931p);
    }

    /* renamed from: c */
    public static <TT> InterfaceC1932q m13553c(Class<TT> cls, Class<? extends TT> cls2, AbstractC1931p<? super TT> abstractC1931p) {
        return new z(cls, cls2, abstractC1931p);
    }

    /* renamed from: d */
    public static <T1> InterfaceC1932q m13554d(Class<T1> cls, AbstractC1931p<T1> abstractC1931p) {
        return new a0(cls, abstractC1931p);
    }
}
