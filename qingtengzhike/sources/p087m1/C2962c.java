package p087m1;

import android.content.Context;
import android.net.Uri;
import com.bumptech.glide.load.resource.bitmap.VideoDecoder;
import java.io.InputStream;
import p045g1.C2470d;
import p052h1.C2493b;
import p052h1.C2494c;
import p080l1.C2928r;
import p080l1.InterfaceC2924n;
import p080l1.InterfaceC2925o;
import p163y1.C3487b;

/* renamed from: m1.c */
/* loaded from: classes.dex */
public class C2962c implements InterfaceC2924n<Uri, InputStream> {

    /* renamed from: a */
    private final Context f13043a;

    /* renamed from: m1.c$a */
    public static class a implements InterfaceC2925o<Uri, InputStream> {

        /* renamed from: a */
        private final Context f13044a;

        public a(Context context) {
            this.f13044a = context;
        }

        @Override // p080l1.InterfaceC2925o
        /* renamed from: a */
        public InterfaceC2924n<Uri, InputStream> mo14972a(C2928r c2928r) {
            return new C2962c(this.f13044a);
        }
    }

    public C2962c(Context context) {
        this.f13043a = context.getApplicationContext();
    }

    /* renamed from: e */
    private boolean m15193e(C2470d c2470d) {
        Long l6 = (Long) c2470d.m13318c(VideoDecoder.f6542d);
        return l6 != null && l6.longValue() == -1;
    }

    @Override // p080l1.InterfaceC2924n
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC2924n.a<InputStream> mo14967a(Uri uri, int i6, int i7, C2470d c2470d) {
        if (C2493b.m13357d(i6, i7) && m15193e(c2470d)) {
            return new InterfaceC2924n.a<>(new C3487b(uri), C2494c.m13361g(this.f13043a, uri));
        }
        return null;
    }

    @Override // p080l1.InterfaceC2924n
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo14968b(Uri uri) {
        return C2493b.m13356c(uri);
    }
}
