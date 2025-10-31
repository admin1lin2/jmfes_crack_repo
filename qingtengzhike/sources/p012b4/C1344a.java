package p012b4;

/* renamed from: b4.a */
/* loaded from: classes.dex */
public class C1344a {

    /* renamed from: a */
    private String f6047a;

    /* renamed from: b */
    private Boolean f6048b;

    /* renamed from: c */
    private Boolean f6049c;

    public C1344a() {
        Boolean bool = Boolean.FALSE;
        this.f6048b = bool;
        this.f6049c = bool;
    }

    /* renamed from: a */
    public String m7464a() {
        return this.f6047a;
    }

    /* renamed from: b */
    public Boolean m7465b() {
        return this.f6048b;
    }

    /* renamed from: c */
    public void m7466c(Boolean bool) {
        this.f6049c = bool;
    }

    /* renamed from: d */
    public void m7467d(String str) {
        this.f6047a = str;
    }

    /* renamed from: e */
    public void m7468e(Boolean bool) {
        this.f6048b = bool;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("An{html='");
        String str = this.f6047a;
        sb.append(str == null ? null : str.replaceAll("'", "\\\\'"));
        sb.append('\'');
        sb.append(", op=");
        sb.append(this.f6048b);
        sb.append(", exact=");
        sb.append(this.f6049c);
        sb.append('}');
        return sb.toString();
    }
}
