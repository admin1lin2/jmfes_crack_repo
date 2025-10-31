package p061i3;

import com.google.gson.C1908f;
import com.google.gson.C1925j;
import com.google.gson.C1926k;
import com.google.gson.C1928m;
import com.google.gson.stream.JsonToken;
import java.io.Reader;
import java.util.Iterator;
import java.util.Map;
import p082l3.C2939a;

/* renamed from: i3.e */
/* loaded from: classes.dex */
public final class C2542e extends C2939a {

    /* renamed from: y */
    private static final Reader f12003y = new a();

    /* renamed from: z */
    private static final Object f12004z = new Object();

    /* renamed from: u */
    private Object[] f12005u;

    /* renamed from: v */
    private int f12006v;

    /* renamed from: w */
    private String[] f12007w;

    /* renamed from: x */
    private int[] f12008x;

    /* renamed from: i3.e$a */
    static class a extends Reader {
        a() {
        }

        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            throw new AssertionError();
        }

        @Override // java.io.Reader
        public int read(char[] cArr, int i6, int i7) {
            throw new AssertionError();
        }
    }

    /* renamed from: D */
    private String m13498D() {
        return " at path " + mo13517s();
    }

    /* renamed from: a0 */
    private void m13499a0(JsonToken jsonToken) {
        if (mo13510O() == jsonToken) {
            return;
        }
        throw new IllegalStateException("Expected " + jsonToken + " but was " + mo13510O() + m13498D());
    }

    /* renamed from: b0 */
    private Object m13500b0() {
        return this.f12005u[this.f12006v - 1];
    }

    /* renamed from: c0 */
    private Object m13501c0() {
        Object[] objArr = this.f12005u;
        int i6 = this.f12006v - 1;
        this.f12006v = i6;
        Object obj = objArr[i6];
        objArr[i6] = null;
        return obj;
    }

    /* renamed from: e0 */
    private void m13502e0(Object obj) {
        int i6 = this.f12006v;
        Object[] objArr = this.f12005u;
        if (i6 == objArr.length) {
            Object[] objArr2 = new Object[i6 * 2];
            int[] iArr = new int[i6 * 2];
            String[] strArr = new String[i6 * 2];
            System.arraycopy(objArr, 0, objArr2, 0, i6);
            System.arraycopy(this.f12008x, 0, iArr, 0, this.f12006v);
            System.arraycopy(this.f12007w, 0, strArr, 0, this.f12006v);
            this.f12005u = objArr2;
            this.f12008x = iArr;
            this.f12007w = strArr;
        }
        Object[] objArr3 = this.f12005u;
        int i7 = this.f12006v;
        this.f12006v = i7 + 1;
        objArr3[i7] = obj;
    }

    @Override // p082l3.C2939a
    /* renamed from: E */
    public boolean mo13503E() {
        m13499a0(JsonToken.BOOLEAN);
        boolean mo11042a = ((C1928m) m13501c0()).mo11042a();
        int i6 = this.f12006v;
        if (i6 > 0) {
            int[] iArr = this.f12008x;
            int i7 = i6 - 1;
            iArr[i7] = iArr[i7] + 1;
        }
        return mo11042a;
    }

    @Override // p082l3.C2939a
    /* renamed from: F */
    public double mo13504F() {
        JsonToken mo13510O = mo13510O();
        JsonToken jsonToken = JsonToken.NUMBER;
        if (mo13510O != jsonToken && mo13510O != JsonToken.STRING) {
            throw new IllegalStateException("Expected " + jsonToken + " but was " + mo13510O + m13498D());
        }
        double m11125n = ((C1928m) m13500b0()).m11125n();
        if (!m15083y() && (Double.isNaN(m11125n) || Double.isInfinite(m11125n))) {
            throw new NumberFormatException("JSON forbids NaN and infinities: " + m11125n);
        }
        m13501c0();
        int i6 = this.f12006v;
        if (i6 > 0) {
            int[] iArr = this.f12008x;
            int i7 = i6 - 1;
            iArr[i7] = iArr[i7] + 1;
        }
        return m11125n;
    }

    @Override // p082l3.C2939a
    /* renamed from: G */
    public int mo13505G() {
        JsonToken mo13510O = mo13510O();
        JsonToken jsonToken = JsonToken.NUMBER;
        if (mo13510O != jsonToken && mo13510O != JsonToken.STRING) {
            throw new IllegalStateException("Expected " + jsonToken + " but was " + mo13510O + m13498D());
        }
        int mo11044c = ((C1928m) m13500b0()).mo11044c();
        m13501c0();
        int i6 = this.f12006v;
        if (i6 > 0) {
            int[] iArr = this.f12008x;
            int i7 = i6 - 1;
            iArr[i7] = iArr[i7] + 1;
        }
        return mo11044c;
    }

    @Override // p082l3.C2939a
    /* renamed from: H */
    public long mo13506H() {
        JsonToken mo13510O = mo13510O();
        JsonToken jsonToken = JsonToken.NUMBER;
        if (mo13510O != jsonToken && mo13510O != JsonToken.STRING) {
            throw new IllegalStateException("Expected " + jsonToken + " but was " + mo13510O + m13498D());
        }
        long mo11045g = ((C1928m) m13500b0()).mo11045g();
        m13501c0();
        int i6 = this.f12006v;
        if (i6 > 0) {
            int[] iArr = this.f12008x;
            int i7 = i6 - 1;
            iArr[i7] = iArr[i7] + 1;
        }
        return mo11045g;
    }

    @Override // p082l3.C2939a
    /* renamed from: I */
    public String mo13507I() {
        m13499a0(JsonToken.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) m13500b0()).next();
        String str = (String) entry.getKey();
        this.f12007w[this.f12006v - 1] = str;
        m13502e0(entry.getValue());
        return str;
    }

    @Override // p082l3.C2939a
    /* renamed from: K */
    public void mo13508K() {
        m13499a0(JsonToken.NULL);
        m13501c0();
        int i6 = this.f12006v;
        if (i6 > 0) {
            int[] iArr = this.f12008x;
            int i7 = i6 - 1;
            iArr[i7] = iArr[i7] + 1;
        }
    }

    @Override // p082l3.C2939a
    /* renamed from: M */
    public String mo13509M() {
        JsonToken mo13510O = mo13510O();
        JsonToken jsonToken = JsonToken.STRING;
        if (mo13510O == jsonToken || mo13510O == JsonToken.NUMBER) {
            String mo11046h = ((C1928m) m13501c0()).mo11046h();
            int i6 = this.f12006v;
            if (i6 > 0) {
                int[] iArr = this.f12008x;
                int i7 = i6 - 1;
                iArr[i7] = iArr[i7] + 1;
            }
            return mo11046h;
        }
        throw new IllegalStateException("Expected " + jsonToken + " but was " + mo13510O + m13498D());
    }

    @Override // p082l3.C2939a
    /* renamed from: O */
    public JsonToken mo13510O() {
        if (this.f12006v == 0) {
            return JsonToken.END_DOCUMENT;
        }
        Object m13500b0 = m13500b0();
        if (m13500b0 instanceof Iterator) {
            boolean z5 = this.f12005u[this.f12006v - 2] instanceof C1926k;
            Iterator it = (Iterator) m13500b0;
            if (!it.hasNext()) {
                return z5 ? JsonToken.END_OBJECT : JsonToken.END_ARRAY;
            }
            if (z5) {
                return JsonToken.NAME;
            }
            m13502e0(it.next());
            return mo13510O();
        }
        if (m13500b0 instanceof C1926k) {
            return JsonToken.BEGIN_OBJECT;
        }
        if (m13500b0 instanceof C1908f) {
            return JsonToken.BEGIN_ARRAY;
        }
        if (!(m13500b0 instanceof C1928m)) {
            if (m13500b0 instanceof C1925j) {
                return JsonToken.NULL;
            }
            if (m13500b0 == f12004z) {
                throw new IllegalStateException("JsonReader is closed");
            }
            throw new AssertionError();
        }
        C1928m c1928m = (C1928m) m13500b0;
        if (c1928m.m11129t()) {
            return JsonToken.STRING;
        }
        if (c1928m.m11127p()) {
            return JsonToken.BOOLEAN;
        }
        if (c1928m.m11128r()) {
            return JsonToken.NUMBER;
        }
        throw new AssertionError();
    }

    @Override // p082l3.C2939a
    /* renamed from: Y */
    public void mo13511Y() {
        if (mo13510O() == JsonToken.NAME) {
            mo13507I();
            this.f12007w[this.f12006v - 2] = "null";
        } else {
            m13501c0();
            int i6 = this.f12006v;
            if (i6 > 0) {
                this.f12007w[i6 - 1] = "null";
            }
        }
        int i7 = this.f12006v;
        if (i7 > 0) {
            int[] iArr = this.f12008x;
            int i8 = i7 - 1;
            iArr[i8] = iArr[i8] + 1;
        }
    }

    @Override // p082l3.C2939a
    /* renamed from: c */
    public void mo13512c() {
        m13499a0(JsonToken.BEGIN_ARRAY);
        m13502e0(((C1908f) m13500b0()).iterator());
        this.f12008x[this.f12006v - 1] = 0;
    }

    @Override // p082l3.C2939a, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f12005u = new Object[]{f12004z};
        this.f12006v = 1;
    }

    /* renamed from: d0 */
    public void m13513d0() {
        m13499a0(JsonToken.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) m13500b0()).next();
        m13502e0(entry.getValue());
        m13502e0(new C1928m((String) entry.getKey()));
    }

    @Override // p082l3.C2939a
    /* renamed from: f */
    public void mo13514f() {
        m13499a0(JsonToken.BEGIN_OBJECT);
        m13502e0(((C1926k) m13500b0()).m11117n().iterator());
    }

    @Override // p082l3.C2939a
    /* renamed from: l */
    public void mo13515l() {
        m13499a0(JsonToken.END_ARRAY);
        m13501c0();
        m13501c0();
        int i6 = this.f12006v;
        if (i6 > 0) {
            int[] iArr = this.f12008x;
            int i7 = i6 - 1;
            iArr[i7] = iArr[i7] + 1;
        }
    }

    @Override // p082l3.C2939a
    /* renamed from: p */
    public void mo13516p() {
        m13499a0(JsonToken.END_OBJECT);
        m13501c0();
        m13501c0();
        int i6 = this.f12006v;
        if (i6 > 0) {
            int[] iArr = this.f12008x;
            int i7 = i6 - 1;
            iArr[i7] = iArr[i7] + 1;
        }
    }

    @Override // p082l3.C2939a
    /* renamed from: s */
    public String mo13517s() {
        StringBuilder sb = new StringBuilder();
        sb.append('$');
        int i6 = 0;
        while (i6 < this.f12006v) {
            Object[] objArr = this.f12005u;
            Object obj = objArr[i6];
            if (obj instanceof C1908f) {
                i6++;
                if (objArr[i6] instanceof Iterator) {
                    sb.append('[');
                    sb.append(this.f12008x[i6]);
                    sb.append(']');
                }
            } else if (obj instanceof C1926k) {
                i6++;
                if (objArr[i6] instanceof Iterator) {
                    sb.append('.');
                    String str = this.f12007w[i6];
                    if (str != null) {
                        sb.append(str);
                    }
                }
            }
            i6++;
        }
        return sb.toString();
    }

    @Override // p082l3.C2939a
    public String toString() {
        return C2542e.class.getSimpleName();
    }

    @Override // p082l3.C2939a
    /* renamed from: u */
    public boolean mo13518u() {
        JsonToken mo13510O = mo13510O();
        return (mo13510O == JsonToken.END_OBJECT || mo13510O == JsonToken.END_ARRAY) ? false : true;
    }
}
