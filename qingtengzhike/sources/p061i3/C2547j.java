package p061i3;

import com.google.gson.AbstractC1931p;
import com.google.gson.C1906d;
import com.google.gson.InterfaceC1932q;
import com.google.gson.JsonSyntaxException;
import com.google.gson.stream.JsonToken;
import java.sql.Date;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import p075k3.C2621a;
import p082l3.C2939a;
import p082l3.C2940b;

/* renamed from: i3.j */
/* loaded from: classes.dex */
public final class C2547j extends AbstractC1931p<Date> {

    /* renamed from: b */
    public static final InterfaceC1932q f12039b = new a();

    /* renamed from: a */
    private final DateFormat f12040a = new SimpleDateFormat("MMM d, yyyy");

    /* renamed from: i3.j$a */
    static class a implements InterfaceC1932q {
        a() {
        }

        @Override // com.google.gson.InterfaceC1932q
        /* renamed from: a */
        public <T> AbstractC1931p<T> mo11101a(C1906d c1906d, C2621a<T> c2621a) {
            if (c2621a.m13921c() == Date.class) {
                return new C2547j();
            }
            return null;
        }
    }

    @Override // com.google.gson.AbstractC1931p
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public synchronized Date mo11028b(C2939a c2939a) {
        if (c2939a.mo13510O() == JsonToken.NULL) {
            c2939a.mo13508K();
            return null;
        }
        try {
            return new Date(this.f12040a.parse(c2939a.mo13509M()).getTime());
        } catch (ParseException e6) {
            throw new JsonSyntaxException(e6);
        }
    }

    @Override // com.google.gson.AbstractC1931p
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public synchronized void mo11029d(C2940b c2940b, Date date) {
        c2940b.mo13525Q(date == null ? null : this.f12040a.format((java.util.Date) date));
    }
}
