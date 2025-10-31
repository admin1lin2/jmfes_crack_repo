package p080l1;

import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.InputStream;
import p045g1.C2470d;
import p080l1.InterfaceC2924n;

/* renamed from: l1.s */
/* loaded from: classes.dex */
public class C2929s<Data> implements InterfaceC2924n<Integer, Data> {

    /* renamed from: a */
    private final InterfaceC2924n<Uri, Data> f12841a;

    /* renamed from: b */
    private final Resources f12842b;

    /* renamed from: l1.s$a */
    public static final class a implements InterfaceC2925o<Integer, AssetFileDescriptor> {

        /* renamed from: a */
        private final Resources f12843a;

        public a(Resources resources) {
            this.f12843a = resources;
        }

        @Override // p080l1.InterfaceC2925o
        /* renamed from: a */
        public InterfaceC2924n<Integer, AssetFileDescriptor> mo14972a(C2928r c2928r) {
            return new C2929s(this.f12843a, c2928r.m15031d(Uri.class, AssetFileDescriptor.class));
        }
    }

    /* renamed from: l1.s$b */
    public static class b implements InterfaceC2925o<Integer, ParcelFileDescriptor> {

        /* renamed from: a */
        private final Resources f12844a;

        public b(Resources resources) {
            this.f12844a = resources;
        }

        @Override // p080l1.InterfaceC2925o
        /* renamed from: a */
        public InterfaceC2924n<Integer, ParcelFileDescriptor> mo14972a(C2928r c2928r) {
            return new C2929s(this.f12844a, c2928r.m15031d(Uri.class, ParcelFileDescriptor.class));
        }
    }

    /* renamed from: l1.s$c */
    public static class c implements InterfaceC2925o<Integer, InputStream> {

        /* renamed from: a */
        private final Resources f12845a;

        public c(Resources resources) {
            this.f12845a = resources;
        }

        @Override // p080l1.InterfaceC2925o
        /* renamed from: a */
        public InterfaceC2924n<Integer, InputStream> mo14972a(C2928r c2928r) {
            return new C2929s(this.f12845a, c2928r.m15031d(Uri.class, InputStream.class));
        }
    }

    /* renamed from: l1.s$d */
    public static class d implements InterfaceC2925o<Integer, Uri> {

        /* renamed from: a */
        private final Resources f12846a;

        public d(Resources resources) {
            this.f12846a = resources;
        }

        @Override // p080l1.InterfaceC2925o
        /* renamed from: a */
        public InterfaceC2924n<Integer, Uri> mo14972a(C2928r c2928r) {
            return new C2929s(this.f12846a, C2932v.m15044c());
        }
    }

    public C2929s(Resources resources, InterfaceC2924n<Uri, Data> interfaceC2924n) {
        this.f12842b = resources;
        this.f12841a = interfaceC2924n;
    }

    /* renamed from: d */
    private Uri m15036d(Integer num) {
        try {
            return Uri.parse("android.resource://" + this.f12842b.getResourcePackageName(num.intValue()) + '/' + this.f12842b.getResourceTypeName(num.intValue()) + '/' + this.f12842b.getResourceEntryName(num.intValue()));
        } catch (Resources.NotFoundException e6) {
            if (!Log.isLoggable("ResourceLoader", 5)) {
                return null;
            }
            Log.w("ResourceLoader", "Received invalid resource id: " + num, e6);
            return null;
        }
    }

    @Override // p080l1.InterfaceC2924n
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC2924n.a<Data> mo14967a(Integer num, int i6, int i7, C2470d c2470d) {
        Uri m15036d = m15036d(num);
        if (m15036d == null) {
            return null;
        }
        return this.f12841a.mo14967a(m15036d, i6, i7, c2470d);
    }

    @Override // p080l1.InterfaceC2924n
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public boolean mo14968b(Integer num) {
        return true;
    }
}
