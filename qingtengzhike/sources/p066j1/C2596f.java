package p066j1;

import android.content.Context;
import java.io.File;
import p066j1.C2594d;

/* renamed from: j1.f */
/* loaded from: classes.dex */
public final class C2596f extends C2594d {

    /* renamed from: j1.f$a */
    class a implements C2594d.a {

        /* renamed from: a */
        final /* synthetic */ Context f12215a;

        /* renamed from: b */
        final /* synthetic */ String f12216b;

        a(Context context, String str) {
            this.f12215a = context;
            this.f12216b = str;
        }

        @Override // p066j1.C2594d.a
        /* renamed from: a */
        public File mo13777a() {
            File cacheDir = this.f12215a.getCacheDir();
            if (cacheDir == null) {
                return null;
            }
            return this.f12216b != null ? new File(cacheDir, this.f12216b) : cacheDir;
        }
    }

    public C2596f(Context context) {
        this(context, "image_manager_disk_cache", 262144000L);
    }

    public C2596f(Context context, String str, long j6) {
        super(new a(context, str), j6);
    }
}
