package androidx.core.view;

import android.content.ClipData;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.ContentInfo;
import androidx.core.util.C0622h;
import java.util.Objects;

/* renamed from: androidx.core.view.c */
/* loaded from: classes.dex */
public final class C0668c {

    /* renamed from: a */
    private final f f3425a;

    /* renamed from: androidx.core.view.c$a */
    public static final class a {

        /* renamed from: a */
        private final c f3426a;

        public a(ClipData clipData, int i6) {
            this.f3426a = Build.VERSION.SDK_INT >= 31 ? new b(clipData, i6) : new d(clipData, i6);
        }

        /* renamed from: a */
        public C0668c m3804a() {
            return this.f3426a.build();
        }

        /* renamed from: b */
        public a m3805b(Bundle bundle) {
            this.f3426a.setExtras(bundle);
            return this;
        }

        /* renamed from: c */
        public a m3806c(int i6) {
            this.f3426a.setFlags(i6);
            return this;
        }

        /* renamed from: d */
        public a m3807d(Uri uri) {
            this.f3426a.mo3808a(uri);
            return this;
        }
    }

    /* renamed from: androidx.core.view.c$b */
    private static final class b implements c {

        /* renamed from: a */
        private final ContentInfo.Builder f3427a;

        b(ClipData clipData, int i6) {
            this.f3427a = new ContentInfo.Builder(clipData, i6);
        }

        @Override // androidx.core.view.C0668c.c
        /* renamed from: a */
        public void mo3808a(Uri uri) {
            this.f3427a.setLinkUri(uri);
        }

        @Override // androidx.core.view.C0668c.c
        public C0668c build() {
            ContentInfo build;
            build = this.f3427a.build();
            return new C0668c(new e(build));
        }

        @Override // androidx.core.view.C0668c.c
        public void setExtras(Bundle bundle) {
            this.f3427a.setExtras(bundle);
        }

        @Override // androidx.core.view.C0668c.c
        public void setFlags(int i6) {
            this.f3427a.setFlags(i6);
        }
    }

    /* renamed from: androidx.core.view.c$c */
    private interface c {
        /* renamed from: a */
        void mo3808a(Uri uri);

        C0668c build();

        void setExtras(Bundle bundle);

        void setFlags(int i6);
    }

    /* renamed from: androidx.core.view.c$d */
    private static final class d implements c {

        /* renamed from: a */
        ClipData f3428a;

        /* renamed from: b */
        int f3429b;

        /* renamed from: c */
        int f3430c;

        /* renamed from: d */
        Uri f3431d;

        /* renamed from: e */
        Bundle f3432e;

        d(ClipData clipData, int i6) {
            this.f3428a = clipData;
            this.f3429b = i6;
        }

        @Override // androidx.core.view.C0668c.c
        /* renamed from: a */
        public void mo3808a(Uri uri) {
            this.f3431d = uri;
        }

        @Override // androidx.core.view.C0668c.c
        public C0668c build() {
            return new C0668c(new g(this));
        }

        @Override // androidx.core.view.C0668c.c
        public void setExtras(Bundle bundle) {
            this.f3432e = bundle;
        }

        @Override // androidx.core.view.C0668c.c
        public void setFlags(int i6) {
            this.f3430c = i6;
        }
    }

    /* renamed from: androidx.core.view.c$e */
    private static final class e implements f {

        /* renamed from: a */
        private final ContentInfo f3433a;

        e(ContentInfo contentInfo) {
            this.f3433a = (ContentInfo) C0622h.m3361f(contentInfo);
        }

        @Override // androidx.core.view.C0668c.f
        /* renamed from: a */
        public ClipData mo3809a() {
            ClipData clip;
            clip = this.f3433a.getClip();
            return clip;
        }

        @Override // androidx.core.view.C0668c.f
        /* renamed from: b */
        public ContentInfo mo3810b() {
            return this.f3433a;
        }

        @Override // androidx.core.view.C0668c.f
        /* renamed from: c */
        public int mo3811c() {
            int source;
            source = this.f3433a.getSource();
            return source;
        }

        @Override // androidx.core.view.C0668c.f
        public int getFlags() {
            int flags;
            flags = this.f3433a.getFlags();
            return flags;
        }

        public String toString() {
            return "ContentInfoCompat{" + this.f3433a + "}";
        }
    }

    /* renamed from: androidx.core.view.c$f */
    private interface f {
        /* renamed from: a */
        ClipData mo3809a();

        /* renamed from: b */
        ContentInfo mo3810b();

        /* renamed from: c */
        int mo3811c();

        int getFlags();
    }

    /* renamed from: androidx.core.view.c$g */
    private static final class g implements f {

        /* renamed from: a */
        private final ClipData f3434a;

        /* renamed from: b */
        private final int f3435b;

        /* renamed from: c */
        private final int f3436c;

        /* renamed from: d */
        private final Uri f3437d;

        /* renamed from: e */
        private final Bundle f3438e;

        g(d dVar) {
            this.f3434a = (ClipData) C0622h.m3361f(dVar.f3428a);
            this.f3435b = C0622h.m3357b(dVar.f3429b, 0, 5, "source");
            this.f3436c = C0622h.m3360e(dVar.f3430c, 1);
            this.f3437d = dVar.f3431d;
            this.f3438e = dVar.f3432e;
        }

        @Override // androidx.core.view.C0668c.f
        /* renamed from: a */
        public ClipData mo3809a() {
            return this.f3434a;
        }

        @Override // androidx.core.view.C0668c.f
        /* renamed from: b */
        public ContentInfo mo3810b() {
            return null;
        }

        @Override // androidx.core.view.C0668c.f
        /* renamed from: c */
        public int mo3811c() {
            return this.f3435b;
        }

        @Override // androidx.core.view.C0668c.f
        public int getFlags() {
            return this.f3436c;
        }

        public String toString() {
            String str;
            StringBuilder sb = new StringBuilder();
            sb.append("ContentInfoCompat{clip=");
            sb.append(this.f3434a.getDescription());
            sb.append(", source=");
            sb.append(C0668c.m3798e(this.f3435b));
            sb.append(", flags=");
            sb.append(C0668c.m3797a(this.f3436c));
            if (this.f3437d == null) {
                str = "";
            } else {
                str = ", hasLinkUri(" + this.f3437d.toString().length() + ")";
            }
            sb.append(str);
            sb.append(this.f3438e != null ? ", hasExtras" : "");
            sb.append("}");
            return sb.toString();
        }
    }

    C0668c(f fVar) {
        this.f3425a = fVar;
    }

    /* renamed from: a */
    static String m3797a(int i6) {
        return (i6 & 1) != 0 ? "FLAG_CONVERT_TO_PLAIN_TEXT" : String.valueOf(i6);
    }

    /* renamed from: e */
    static String m3798e(int i6) {
        return i6 != 0 ? i6 != 1 ? i6 != 2 ? i6 != 3 ? i6 != 4 ? i6 != 5 ? String.valueOf(i6) : "SOURCE_PROCESS_TEXT" : "SOURCE_AUTOFILL" : "SOURCE_DRAG_AND_DROP" : "SOURCE_INPUT_METHOD" : "SOURCE_CLIPBOARD" : "SOURCE_APP";
    }

    /* renamed from: g */
    public static C0668c m3799g(ContentInfo contentInfo) {
        return new C0668c(new e(contentInfo));
    }

    /* renamed from: b */
    public ClipData m3800b() {
        return this.f3425a.mo3809a();
    }

    /* renamed from: c */
    public int m3801c() {
        return this.f3425a.getFlags();
    }

    /* renamed from: d */
    public int m3802d() {
        return this.f3425a.mo3811c();
    }

    /* renamed from: f */
    public ContentInfo m3803f() {
        ContentInfo mo3810b = this.f3425a.mo3810b();
        Objects.requireNonNull(mo3810b);
        return mo3810b;
    }

    public String toString() {
        return this.f3425a.toString();
    }
}
