package p080l1;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.data.C1397a;
import com.bumptech.glide.load.data.C1405i;
import com.bumptech.glide.load.data.C1410n;
import com.bumptech.glide.load.data.InterfaceC1400d;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import p045g1.C2470d;
import p080l1.InterfaceC2924n;
import p163y1.C3487b;

/* renamed from: l1.w */
/* loaded from: classes.dex */
public class C2933w<Data> implements InterfaceC2924n<Uri, Data> {

    /* renamed from: b */
    private static final Set<String> f12852b = Collections.unmodifiableSet(new HashSet(Arrays.asList("file", "android.resource", "content")));

    /* renamed from: a */
    private final c<Data> f12853a;

    /* renamed from: l1.w$a */
    public static final class a implements InterfaceC2925o<Uri, AssetFileDescriptor>, c<AssetFileDescriptor> {

        /* renamed from: a */
        private final ContentResolver f12854a;

        public a(ContentResolver contentResolver) {
            this.f12854a = contentResolver;
        }

        @Override // p080l1.InterfaceC2925o
        /* renamed from: a */
        public InterfaceC2924n<Uri, AssetFileDescriptor> mo14972a(C2928r c2928r) {
            return new C2933w(this);
        }

        @Override // p080l1.C2933w.c
        /* renamed from: b */
        public InterfaceC1400d<AssetFileDescriptor> mo15048b(Uri uri) {
            return new C1397a(this.f12854a, uri);
        }
    }

    /* renamed from: l1.w$b */
    public static class b implements InterfaceC2925o<Uri, ParcelFileDescriptor>, c<ParcelFileDescriptor> {

        /* renamed from: a */
        private final ContentResolver f12855a;

        public b(ContentResolver contentResolver) {
            this.f12855a = contentResolver;
        }

        @Override // p080l1.InterfaceC2925o
        /* renamed from: a */
        public InterfaceC2924n<Uri, ParcelFileDescriptor> mo14972a(C2928r c2928r) {
            return new C2933w(this);
        }

        @Override // p080l1.C2933w.c
        /* renamed from: b */
        public InterfaceC1400d<ParcelFileDescriptor> mo15048b(Uri uri) {
            return new C1405i(this.f12855a, uri);
        }
    }

    /* renamed from: l1.w$c */
    public interface c<Data> {
        /* renamed from: b */
        InterfaceC1400d<Data> mo15048b(Uri uri);
    }

    /* renamed from: l1.w$d */
    public static class d implements InterfaceC2925o<Uri, InputStream>, c<InputStream> {

        /* renamed from: a */
        private final ContentResolver f12856a;

        public d(ContentResolver contentResolver) {
            this.f12856a = contentResolver;
        }

        @Override // p080l1.InterfaceC2925o
        /* renamed from: a */
        public InterfaceC2924n<Uri, InputStream> mo14972a(C2928r c2928r) {
            return new C2933w(this);
        }

        @Override // p080l1.C2933w.c
        /* renamed from: b */
        public InterfaceC1400d<InputStream> mo15048b(Uri uri) {
            return new C1410n(this.f12856a, uri);
        }
    }

    public C2933w(c<Data> cVar) {
        this.f12853a = cVar;
    }

    @Override // p080l1.InterfaceC2924n
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC2924n.a<Data> mo14967a(Uri uri, int i6, int i7, C2470d c2470d) {
        return new InterfaceC2924n.a<>(new C3487b(uri), this.f12853a.mo15048b(uri));
    }

    @Override // p080l1.InterfaceC2924n
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo14968b(Uri uri) {
        return f12852b.contains(uri.getScheme());
    }
}
