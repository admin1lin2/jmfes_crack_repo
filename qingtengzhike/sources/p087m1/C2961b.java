package p087m1;

import android.content.Context;
import android.net.Uri;
import java.io.InputStream;
import p045g1.C2470d;
import p052h1.C2493b;
import p052h1.C2494c;
import p080l1.C2928r;
import p080l1.InterfaceC2924n;
import p080l1.InterfaceC2925o;
import p163y1.C3487b;

/* renamed from: m1.b */
/* loaded from: classes.dex */
public class C2961b implements InterfaceC2924n<Uri, InputStream> {

    /* renamed from: a */
    private final Context f13041a;

    /* renamed from: m1.b$a */
    public static class a implements InterfaceC2925o<Uri, InputStream> {

        /* renamed from: a */
        private final Context f13042a;

        public a(Context context) {
            this.f13042a = context;
        }

        @Override // p080l1.InterfaceC2925o
        /* renamed from: a */
        public InterfaceC2924n<Uri, InputStream> mo14972a(C2928r c2928r) {
            return new C2961b(this.f13042a);
        }
    }

    public C2961b(Context context) {
        this.f13041a = context.getApplicationContext();
    }

    @Override // p080l1.InterfaceC2924n
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC2924n.a<InputStream> mo14967a(Uri uri, int i6, int i7, C2470d c2470d) {
        if (C2493b.m13357d(i6, i7)) {
            return new InterfaceC2924n.a<>(new C3487b(uri), C2494c.m13360d(this.f13041a, uri));
        }
        return null;
    }

    @Override // p080l1.InterfaceC2924n
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo14968b(Uri uri) {
        return C2493b.m13354a(uri);
    }
}
