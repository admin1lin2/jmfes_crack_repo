package p080l1;

import android.net.Uri;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import p045g1.C2470d;
import p080l1.InterfaceC2924n;

/* renamed from: l1.x */
/* loaded from: classes.dex */
public class C2934x<Data> implements InterfaceC2924n<Uri, Data> {

    /* renamed from: b */
    private static final Set<String> f12857b = Collections.unmodifiableSet(new HashSet(Arrays.asList("http", "https")));

    /* renamed from: a */
    private final InterfaceC2924n<C2917g, Data> f12858a;

    /* renamed from: l1.x$a */
    public static class a implements InterfaceC2925o<Uri, InputStream> {
        @Override // p080l1.InterfaceC2925o
        /* renamed from: a */
        public InterfaceC2924n<Uri, InputStream> mo14972a(C2928r c2928r) {
            return new C2934x(c2928r.m15031d(C2917g.class, InputStream.class));
        }
    }

    public C2934x(InterfaceC2924n<C2917g, Data> interfaceC2924n) {
        this.f12858a = interfaceC2924n;
    }

    @Override // p080l1.InterfaceC2924n
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC2924n.a<Data> mo14967a(Uri uri, int i6, int i7, C2470d c2470d) {
        return this.f12858a.mo14967a(new C2917g(uri.toString()), i6, i7, c2470d);
    }

    @Override // p080l1.InterfaceC2924n
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo14968b(Uri uri) {
        return f12857b.contains(uri.getScheme());
    }
}
