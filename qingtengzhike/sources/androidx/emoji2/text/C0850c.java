package androidx.emoji2.text;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.os.Build;
import android.util.Log;
import androidx.core.provider.C0593e;
import androidx.core.util.C0622h;
import androidx.emoji2.text.C0852e;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* renamed from: androidx.emoji2.text.c */
/* loaded from: classes.dex */
public final class C0850c {

    /* renamed from: androidx.emoji2.text.c$a */
    public static class a {

        /* renamed from: a */
        private final b f3660a;

        public a(b bVar) {
            this.f3660a = bVar == null ? m4418e() : bVar;
        }

        /* renamed from: a */
        private C0852e.c m4415a(Context context, C0593e c0593e) {
            if (c0593e == null) {
                return null;
            }
            return new C0857j(context, c0593e);
        }

        /* renamed from: b */
        private List<List<byte[]>> m4416b(Signature[] signatureArr) {
            ArrayList arrayList = new ArrayList();
            for (Signature signature : signatureArr) {
                arrayList.add(signature.toByteArray());
            }
            return Collections.singletonList(arrayList);
        }

        /* renamed from: d */
        private C0593e m4417d(ProviderInfo providerInfo, PackageManager packageManager) {
            String str = providerInfo.authority;
            String str2 = providerInfo.packageName;
            return new C0593e(str, str2, "emojicompat-emoji-font", m4416b(this.f3660a.mo4424b(packageManager, str2)));
        }

        /* renamed from: e */
        private static b m4418e() {
            return Build.VERSION.SDK_INT >= 28 ? new d() : new c();
        }

        /* renamed from: f */
        private boolean m4419f(ProviderInfo providerInfo) {
            ApplicationInfo applicationInfo;
            return (providerInfo == null || (applicationInfo = providerInfo.applicationInfo) == null || (applicationInfo.flags & 1) != 1) ? false : true;
        }

        /* renamed from: g */
        private ProviderInfo m4420g(PackageManager packageManager) {
            Iterator<ResolveInfo> it = this.f3660a.mo4425c(packageManager, new Intent("androidx.content.action.LOAD_EMOJI_FONT"), 0).iterator();
            while (it.hasNext()) {
                ProviderInfo mo4423a = this.f3660a.mo4423a(it.next());
                if (m4419f(mo4423a)) {
                    return mo4423a;
                }
            }
            return null;
        }

        /* renamed from: c */
        public C0852e.c m4421c(Context context) {
            return m4415a(context, m4422h(context));
        }

        /* renamed from: h */
        C0593e m4422h(Context context) {
            PackageManager packageManager = context.getPackageManager();
            C0622h.m3362g(packageManager, "Package manager required to locate emoji font provider");
            ProviderInfo m4420g = m4420g(packageManager);
            if (m4420g == null) {
                return null;
            }
            try {
                return m4417d(m4420g, packageManager);
            } catch (PackageManager.NameNotFoundException e6) {
                Log.wtf("emoji2.text.DefaultEmojiConfig", e6);
                return null;
            }
        }
    }

    /* renamed from: androidx.emoji2.text.c$b */
    public static class b {
        /* renamed from: a */
        public ProviderInfo mo4423a(ResolveInfo resolveInfo) {
            throw null;
        }

        /* renamed from: b */
        public Signature[] mo4424b(PackageManager packageManager, String str) {
            return packageManager.getPackageInfo(str, 64).signatures;
        }

        /* renamed from: c */
        public List<ResolveInfo> mo4425c(PackageManager packageManager, Intent intent, int i6) {
            throw null;
        }
    }

    /* renamed from: androidx.emoji2.text.c$c */
    public static class c extends b {
        @Override // androidx.emoji2.text.C0850c.b
        /* renamed from: a */
        public ProviderInfo mo4423a(ResolveInfo resolveInfo) {
            return resolveInfo.providerInfo;
        }

        @Override // androidx.emoji2.text.C0850c.b
        /* renamed from: c */
        public List<ResolveInfo> mo4425c(PackageManager packageManager, Intent intent, int i6) {
            return packageManager.queryIntentContentProviders(intent, i6);
        }
    }

    /* renamed from: androidx.emoji2.text.c$d */
    public static class d extends c {
        @Override // androidx.emoji2.text.C0850c.b
        /* renamed from: b */
        public Signature[] mo4424b(PackageManager packageManager, String str) {
            return packageManager.getPackageInfo(str, 64).signatures;
        }
    }

    /* renamed from: a */
    public static C0857j m4414a(Context context) {
        return (C0857j) new a(null).m4421c(context);
    }
}
