package androidx.navigation;

import android.content.Intent;
import android.net.Uri;
import kotlin.jvm.internal.C2706h;

/* renamed from: androidx.navigation.g */
/* loaded from: classes.dex */
public class C1062g {

    /* renamed from: a */
    private final Uri f4648a;

    /* renamed from: b */
    private final String f4649b;

    /* renamed from: c */
    private final String f4650c;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1062g(Intent intent) {
        this(intent.getData(), intent.getAction(), intent.getType());
        C2706h.m14205f(intent, "intent");
    }

    public C1062g(Uri uri, String str, String str2) {
        this.f4648a = uri;
        this.f4649b = str;
        this.f4650c = str2;
    }

    /* renamed from: a */
    public String m5645a() {
        return this.f4649b;
    }

    /* renamed from: b */
    public String m5646b() {
        return this.f4650c;
    }

    /* renamed from: c */
    public Uri m5647c() {
        return this.f4648a;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("NavDeepLinkRequest");
        sb.append("{");
        if (m5647c() != null) {
            sb.append(" uri=");
            sb.append(String.valueOf(m5647c()));
        }
        if (m5645a() != null) {
            sb.append(" action=");
            sb.append(m5645a());
        }
        if (m5646b() != null) {
            sb.append(" mimetype=");
            sb.append(m5646b());
        }
        sb.append(" }");
        String sb2 = sb.toString();
        C2706h.m14204e(sb2, "sb.toString()");
        return sb2;
    }
}
