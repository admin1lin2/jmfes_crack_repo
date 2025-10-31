package p080l1;

import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import java.io.File;
import java.io.InputStream;
import p045g1.C2470d;
import p080l1.InterfaceC2924n;

/* renamed from: l1.u */
/* loaded from: classes.dex */
public class C2931u<Data> implements InterfaceC2924n<String, Data> {

    /* renamed from: a */
    private final InterfaceC2924n<Uri, Data> f12848a;

    /* renamed from: l1.u$a */
    public static final class a implements InterfaceC2925o<String, AssetFileDescriptor> {
        @Override // p080l1.InterfaceC2925o
        /* renamed from: a */
        public InterfaceC2924n<String, AssetFileDescriptor> mo14972a(C2928r c2928r) {
            return new C2931u(c2928r.m15031d(Uri.class, AssetFileDescriptor.class));
        }
    }

    /* renamed from: l1.u$b */
    public static class b implements InterfaceC2925o<String, ParcelFileDescriptor> {
        @Override // p080l1.InterfaceC2925o
        /* renamed from: a */
        public InterfaceC2924n<String, ParcelFileDescriptor> mo14972a(C2928r c2928r) {
            return new C2931u(c2928r.m15031d(Uri.class, ParcelFileDescriptor.class));
        }
    }

    /* renamed from: l1.u$c */
    public static class c implements InterfaceC2925o<String, InputStream> {
        @Override // p080l1.InterfaceC2925o
        /* renamed from: a */
        public InterfaceC2924n<String, InputStream> mo14972a(C2928r c2928r) {
            return new C2931u(c2928r.m15031d(Uri.class, InputStream.class));
        }
    }

    public C2931u(InterfaceC2924n<Uri, Data> interfaceC2924n) {
        this.f12848a = interfaceC2924n;
    }

    /* renamed from: e */
    private static Uri m15040e(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.charAt(0) != '/') {
            Uri parse = Uri.parse(str);
            if (parse.getScheme() != null) {
                return parse;
            }
        }
        return m15041f(str);
    }

    /* renamed from: f */
    private static Uri m15041f(String str) {
        return Uri.fromFile(new File(str));
    }

    @Override // p080l1.InterfaceC2924n
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC2924n.a<Data> mo14967a(String str, int i6, int i7, C2470d c2470d) {
        Uri m15040e = m15040e(str);
        if (m15040e == null || !this.f12848a.mo14968b(m15040e)) {
            return null;
        }
        return this.f12848a.mo14967a(m15040e, i6, i7, c2470d);
    }

    @Override // p080l1.InterfaceC2924n
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo14968b(String str) {
        return true;
    }
}
