package p149w;

import android.content.ClipDescription;
import android.net.Uri;
import android.os.Build;
import android.view.inputmethod.InputContentInfo;

/* renamed from: w.k */
/* loaded from: classes.dex */
public final class C3450k {

    /* renamed from: a */
    private final c f14390a;

    /* renamed from: w.k$a */
    private static final class a implements c {

        /* renamed from: a */
        final InputContentInfo f14391a;

        a(Uri uri, ClipDescription clipDescription, Uri uri2) {
            this.f14391a = new InputContentInfo(uri, clipDescription, uri2);
        }

        a(Object obj) {
            this.f14391a = (InputContentInfo) obj;
        }

        @Override // p149w.C3450k.c
        /* renamed from: a */
        public ClipDescription mo17047a() {
            ClipDescription description;
            description = this.f14391a.getDescription();
            return description;
        }

        @Override // p149w.C3450k.c
        /* renamed from: b */
        public Object mo17048b() {
            return this.f14391a;
        }

        @Override // p149w.C3450k.c
        /* renamed from: c */
        public Uri mo17049c() {
            Uri contentUri;
            contentUri = this.f14391a.getContentUri();
            return contentUri;
        }

        @Override // p149w.C3450k.c
        /* renamed from: d */
        public void mo17050d() {
            this.f14391a.requestPermission();
        }

        @Override // p149w.C3450k.c
        /* renamed from: e */
        public Uri mo17051e() {
            Uri linkUri;
            linkUri = this.f14391a.getLinkUri();
            return linkUri;
        }
    }

    /* renamed from: w.k$b */
    private static final class b implements c {

        /* renamed from: a */
        private final Uri f14392a;

        /* renamed from: b */
        private final ClipDescription f14393b;

        /* renamed from: c */
        private final Uri f14394c;

        b(Uri uri, ClipDescription clipDescription, Uri uri2) {
            this.f14392a = uri;
            this.f14393b = clipDescription;
            this.f14394c = uri2;
        }

        @Override // p149w.C3450k.c
        /* renamed from: a */
        public ClipDescription mo17047a() {
            return this.f14393b;
        }

        @Override // p149w.C3450k.c
        /* renamed from: b */
        public Object mo17048b() {
            return null;
        }

        @Override // p149w.C3450k.c
        /* renamed from: c */
        public Uri mo17049c() {
            return this.f14392a;
        }

        @Override // p149w.C3450k.c
        /* renamed from: d */
        public void mo17050d() {
        }

        @Override // p149w.C3450k.c
        /* renamed from: e */
        public Uri mo17051e() {
            return this.f14394c;
        }
    }

    /* renamed from: w.k$c */
    private interface c {
        /* renamed from: a */
        ClipDescription mo17047a();

        /* renamed from: b */
        Object mo17048b();

        /* renamed from: c */
        Uri mo17049c();

        /* renamed from: d */
        void mo17050d();

        /* renamed from: e */
        Uri mo17051e();
    }

    public C3450k(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.f14390a = Build.VERSION.SDK_INT >= 25 ? new a(uri, clipDescription, uri2) : new b(uri, clipDescription, uri2);
    }

    private C3450k(c cVar) {
        this.f14390a = cVar;
    }

    /* renamed from: f */
    public static C3450k m17041f(Object obj) {
        if (obj != null && Build.VERSION.SDK_INT >= 25) {
            return new C3450k(new a(obj));
        }
        return null;
    }

    /* renamed from: a */
    public Uri m17042a() {
        return this.f14390a.mo17049c();
    }

    /* renamed from: b */
    public ClipDescription m17043b() {
        return this.f14390a.mo17047a();
    }

    /* renamed from: c */
    public Uri m17044c() {
        return this.f14390a.mo17051e();
    }

    /* renamed from: d */
    public void m17045d() {
        this.f14390a.mo17050d();
    }

    /* renamed from: e */
    public Object m17046e() {
        return this.f14390a.mo17048b();
    }
}
