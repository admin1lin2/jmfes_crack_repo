package p019c4;

import java.util.List;

/* renamed from: c4.a */
/* loaded from: classes.dex */
public class C1382a {

    /* renamed from: a */
    private String f6132a;

    /* renamed from: b */
    private String f6133b;

    /* renamed from: c */
    private List<C1382a> f6134c;

    /* renamed from: d */
    private C1383b f6135d;

    /* renamed from: e */
    private int f6136e;

    /* renamed from: f */
    private int f6137f;

    /* renamed from: a */
    public String m7581a() {
        return this.f6132a;
    }

    /* renamed from: b */
    public C1383b m7582b() {
        return this.f6135d;
    }

    /* renamed from: c */
    public int m7583c() {
        return this.f6136e;
    }

    /* renamed from: d */
    public List<C1382a> m7584d() {
        return this.f6134c;
    }

    /* renamed from: e */
    public String m7585e() {
        return this.f6133b;
    }

    /* renamed from: f */
    public void m7586f(String str) {
        this.f6132a = str;
    }

    /* renamed from: g */
    public void m7587g(C1383b c1383b) {
        this.f6135d = c1383b;
    }

    /* renamed from: h */
    public void m7588h(int i6) {
        this.f6137f = i6;
    }

    /* renamed from: i */
    public void m7589i(int i6) {
        this.f6136e = i6;
    }

    /* renamed from: j */
    public void m7590j(List<C1382a> list) {
        this.f6134c = list;
    }

    /* renamed from: k */
    public void m7591k(String str) {
        this.f6133b = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Stem{html='");
        String str = this.f6132a;
        sb.append(str == null ? null : str.replaceAll("'", "\\\\'"));
        sb.append('\'');
        sb.append(", type='");
        sb.append(this.f6133b);
        sb.append('\'');
        sb.append(", sqs=");
        sb.append(this.f6134c);
        sb.append(", og=");
        sb.append(this.f6135d);
        sb.append(", sqIdMode=");
        sb.append(this.f6136e);
        sb.append(", sqBlankCount=");
        sb.append(this.f6137f);
        sb.append('}');
        return sb.toString();
    }
}
