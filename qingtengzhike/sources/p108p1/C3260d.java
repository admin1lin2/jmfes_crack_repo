package p108p1;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.bumptech.glide.load.engine.InterfaceC1436s;
import java.util.List;
import p045g1.C2470d;
import p045g1.InterfaceC2471e;

/* renamed from: p1.d */
/* loaded from: classes.dex */
public class C3260d implements InterfaceC2471e<Uri, Drawable> {

    /* renamed from: a */
    private final Context f14066a;

    public C3260d(Context context) {
        this.f14066a = context.getApplicationContext();
    }

    /* renamed from: d */
    private Context m16512d(Uri uri, String str) {
        if (str.equals(this.f14066a.getPackageName())) {
            return this.f14066a;
        }
        try {
            return this.f14066a.createPackageContext(str, 0);
        } catch (PackageManager.NameNotFoundException e6) {
            if (str.contains(this.f14066a.getPackageName())) {
                return this.f14066a;
            }
            throw new IllegalArgumentException("Failed to obtain context or unrecognized Uri format for: " + uri, e6);
        }
    }

    /* renamed from: e */
    private int m16513e(Uri uri) {
        try {
            return Integer.parseInt(uri.getPathSegments().get(0));
        } catch (NumberFormatException e6) {
            throw new IllegalArgumentException("Unrecognized Uri format: " + uri, e6);
        }
    }

    /* renamed from: f */
    private int m16514f(Context context, Uri uri) {
        List<String> pathSegments = uri.getPathSegments();
        String authority = uri.getAuthority();
        String str = pathSegments.get(0);
        String str2 = pathSegments.get(1);
        int identifier = context.getResources().getIdentifier(str2, str, authority);
        if (identifier == 0) {
            identifier = Resources.getSystem().getIdentifier(str2, str, "android");
        }
        if (identifier != 0) {
            return identifier;
        }
        throw new IllegalArgumentException("Failed to find resource id for: " + uri);
    }

    /* renamed from: g */
    private int m16515g(Context context, Uri uri) {
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments.size() == 2) {
            return m16514f(context, uri);
        }
        if (pathSegments.size() == 1) {
            return m16513e(uri);
        }
        throw new IllegalArgumentException("Unrecognized Uri format: " + uri);
    }

    @Override // p045g1.InterfaceC2471e
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC1436s<Drawable> mo7957b(Uri uri, int i6, int i7, C2470d c2470d) {
        Context m16512d = m16512d(uri, uri.getAuthority());
        return C3259c.m16511f(C3257a.m16506b(this.f14066a, m16512d, m16515g(m16512d, uri)));
    }

    @Override // p045g1.InterfaceC2471e
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public boolean mo7956a(Uri uri, C2470d c2470d) {
        return uri.getScheme().equals("android.resource");
    }
}
