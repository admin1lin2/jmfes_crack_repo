package p061i3;

import com.google.gson.AbstractC1931p;
import com.google.gson.C1906d;
import com.google.gson.InterfaceC1932q;
import com.google.gson.JsonSyntaxException;
import com.google.gson.stream.JsonToken;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.Date;
import java.util.Locale;
import p068j3.C2602a;
import p075k3.C2621a;
import p082l3.C2939a;
import p082l3.C2940b;

/* renamed from: i3.c */
/* loaded from: classes.dex */
public final class C2540c extends AbstractC1931p<Date> {

    /* renamed from: c */
    public static final InterfaceC1932q f11999c = new a();

    /* renamed from: a */
    private final DateFormat f12000a = DateFormat.getDateTimeInstance(2, 2, Locale.US);

    /* renamed from: b */
    private final DateFormat f12001b = DateFormat.getDateTimeInstance(2, 2);

    /* renamed from: i3.c$a */
    static class a implements InterfaceC1932q {
        a() {
        }

        @Override // com.google.gson.InterfaceC1932q
        /* renamed from: a */
        public <T> AbstractC1931p<T> mo11101a(C1906d c1906d, C2621a<T> c2621a) {
            if (c2621a.m13921c() == Date.class) {
                return new C2540c();
            }
            return null;
        }
    }

    /* renamed from: e */
    private synchronized Date m13494e(String str) {
        try {
            try {
                try {
                } catch (ParseException unused) {
                    return this.f12000a.parse(str);
                }
            } catch (ParseException unused2) {
                return C2602a.m13803c(str, new ParsePosition(0));
            }
        } catch (ParseException e6) {
            throw new JsonSyntaxException(str, e6);
        }
        return this.f12001b.parse(str);
    }

    @Override // com.google.gson.AbstractC1931p
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public Date mo11028b(C2939a c2939a) {
        if (c2939a.mo13510O() != JsonToken.NULL) {
            return m13494e(c2939a.mo13509M());
        }
        c2939a.mo13508K();
        return null;
    }

    @Override // com.google.gson.AbstractC1931p
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public synchronized void mo11029d(C2940b c2940b, Date date) {
        if (date == null) {
            c2940b.mo13521D();
        } else {
            c2940b.mo13525Q(this.f12000a.format(date));
        }
    }
}
