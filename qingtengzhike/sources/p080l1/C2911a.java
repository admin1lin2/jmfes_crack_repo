package p080l1;

import android.content.res.AssetManager;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.data.C1404h;
import com.bumptech.glide.load.data.C1409m;
import com.bumptech.glide.load.data.InterfaceC1400d;
import java.io.InputStream;
import p045g1.C2470d;
import p080l1.InterfaceC2924n;
import p163y1.C3487b;

/* renamed from: l1.a */
/* loaded from: classes.dex */
public class C2911a<Data> implements InterfaceC2924n<Uri, Data> {

    /* renamed from: c */
    private static final int f12766c = 22;

    /* renamed from: a */
    private final AssetManager f12767a;

    /* renamed from: b */
    private final a<Data> f12768b;

    /* renamed from: l1.a$a */
    public interface a<Data> {
        /* renamed from: b */
        InterfaceC1400d<Data> mo14971b(AssetManager assetManager, String str);
    }

    /* renamed from: l1.a$b */
    public static class b implements InterfaceC2925o<Uri, ParcelFileDescriptor>, a<ParcelFileDescriptor> {

        /* renamed from: a */
        private final AssetManager f12769a;

        public b(AssetManager assetManager) {
            this.f12769a = assetManager;
        }

        @Override // p080l1.InterfaceC2925o
        /* renamed from: a */
        public InterfaceC2924n<Uri, ParcelFileDescriptor> mo14972a(C2928r c2928r) {
            return new C2911a(this.f12769a, this);
        }

        @Override // p080l1.C2911a.a
        /* renamed from: b */
        public InterfaceC1400d<ParcelFileDescriptor> mo14971b(AssetManager assetManager, String str) {
            return new C1404h(assetManager, str);
        }
    }

    /* renamed from: l1.a$c */
    public static class c implements InterfaceC2925o<Uri, InputStream>, a<InputStream> {

        /* renamed from: a */
        private final AssetManager f12770a;

        public c(AssetManager assetManager) {
            this.f12770a = assetManager;
        }

        @Override // p080l1.InterfaceC2925o
        /* renamed from: a */
        public InterfaceC2924n<Uri, InputStream> mo14972a(C2928r c2928r) {
            return new C2911a(this.f12770a, this);
        }

        @Override // p080l1.C2911a.a
        /* renamed from: b */
        public InterfaceC1400d<InputStream> mo14971b(AssetManager assetManager, String str) {
            return new C1409m(assetManager, str);
        }
    }

    public C2911a(AssetManager assetManager, a<Data> aVar) {
        this.f12767a = assetManager;
        this.f12768b = aVar;
    }

    @Override // p080l1.InterfaceC2924n
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC2924n.a<Data> mo14967a(Uri uri, int i6, int i7, C2470d c2470d) {
        return new InterfaceC2924n.a<>(new C3487b(uri), this.f12768b.mo14971b(this.f12767a, uri.toString().substring(f12766c)));
    }

    @Override // p080l1.InterfaceC2924n
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo14968b(Uri uri) {
        return "file".equals(uri.getScheme()) && !uri.getPathSegments().isEmpty() && "android_asset".equals(uri.getPathSegments().get(0));
    }
}
