package p089m3;

import java.io.IOException;
import java.util.UUID;
import p089m3.C2982c;
import p096n3.C3019a;

/* renamed from: m3.a */
/* loaded from: classes.dex */
public class C2980a {
    /* renamed from: a */
    public C2982c<C3019a> m15206a(String str, String str2) {
        try {
            return new C2982c.c(new C3019a(UUID.randomUUID().toString(), "Jane Doe"));
        } catch (Exception e6) {
            return new C2982c.b(new IOException("Error logging in", e6));
        }
    }
}
