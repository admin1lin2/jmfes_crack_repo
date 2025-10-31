package androidx.emoji2.text;

import android.content.Context;
import android.content.pm.PackageManager;
import android.database.ContentObserver;
import android.graphics.Typeface;
import android.os.Handler;
import androidx.core.graphics.C0561f0;
import androidx.core.os.C0588g;
import androidx.core.provider.C0593e;
import androidx.core.provider.C0595g;
import androidx.core.util.C0622h;
import androidx.emoji2.text.C0852e;
import androidx.emoji2.text.C0857j;
import java.nio.ByteBuffer;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;

/* renamed from: androidx.emoji2.text.j */
/* loaded from: classes.dex */
public class C0857j extends C0852e.c {

    /* renamed from: j */
    private static final a f3720j = new a();

    /* renamed from: androidx.emoji2.text.j$a */
    public static class a {
        /* renamed from: a */
        public Typeface m4488a(Context context, C0595g.b bVar) {
            return C0595g.m3279a(context, null, new C0595g.b[]{bVar});
        }

        /* renamed from: b */
        public C0595g.a m4489b(Context context, C0593e c0593e) {
            return C0595g.m3280b(context, null, c0593e);
        }

        /* renamed from: c */
        public void m4490c(Context context, ContentObserver contentObserver) {
            context.getContentResolver().unregisterContentObserver(contentObserver);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.emoji2.text.j$b */
    static class b implements C0852e.g {

        /* renamed from: a */
        private final Context f3721a;

        /* renamed from: b */
        private final C0593e f3722b;

        /* renamed from: c */
        private final a f3723c;

        /* renamed from: d */
        private final Object f3724d = new Object();

        /* renamed from: e */
        private Handler f3725e;

        /* renamed from: f */
        private Executor f3726f;

        /* renamed from: g */
        private ThreadPoolExecutor f3727g;

        /* renamed from: h */
        C0852e.h f3728h;

        /* renamed from: i */
        private ContentObserver f3729i;

        /* renamed from: j */
        private Runnable f3730j;

        b(Context context, C0593e c0593e, a aVar) {
            C0622h.m3362g(context, "Context cannot be null");
            C0622h.m3362g(c0593e, "FontRequest cannot be null");
            this.f3721a = context.getApplicationContext();
            this.f3722b = c0593e;
            this.f3723c = aVar;
        }

        /* renamed from: b */
        private void m4491b() {
            synchronized (this.f3724d) {
                this.f3728h = null;
                ContentObserver contentObserver = this.f3729i;
                if (contentObserver != null) {
                    this.f3723c.m4490c(this.f3721a, contentObserver);
                    this.f3729i = null;
                }
                Handler handler = this.f3725e;
                if (handler != null) {
                    handler.removeCallbacks(this.f3730j);
                }
                this.f3725e = null;
                ThreadPoolExecutor threadPoolExecutor = this.f3727g;
                if (threadPoolExecutor != null) {
                    threadPoolExecutor.shutdown();
                }
                this.f3726f = null;
                this.f3727g = null;
            }
        }

        /* renamed from: e */
        private C0595g.b m4492e() {
            try {
                C0595g.a m4489b = this.f3723c.m4489b(this.f3721a, this.f3722b);
                if (m4489b.m3284c() == 0) {
                    C0595g.b[] m3283b = m4489b.m3283b();
                    if (m3283b == null || m3283b.length == 0) {
                        throw new RuntimeException("fetchFonts failed (empty result)");
                    }
                    return m3283b[0];
                }
                throw new RuntimeException("fetchFonts failed (" + m4489b.m3284c() + ")");
            } catch (PackageManager.NameNotFoundException e6) {
                throw new RuntimeException("provider not found", e6);
            }
        }

        @Override // androidx.emoji2.text.C0852e.g
        /* renamed from: a */
        public void mo4405a(C0852e.h hVar) {
            C0622h.m3362g(hVar, "LoaderCallback cannot be null");
            synchronized (this.f3724d) {
                this.f3728h = hVar;
            }
            m4494d();
        }

        /* renamed from: c */
        void m4493c() {
            synchronized (this.f3724d) {
                if (this.f3728h == null) {
                    return;
                }
                try {
                    C0595g.b m4492e = m4492e();
                    int m3286b = m4492e.m3286b();
                    if (m3286b == 2) {
                        synchronized (this.f3724d) {
                        }
                    }
                    if (m3286b != 0) {
                        throw new RuntimeException("fetchFonts result is not OK. (" + m3286b + ")");
                    }
                    try {
                        C0588g.m3245a("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                        Typeface m4488a = this.f3723c.m4488a(this.f3721a, m4492e);
                        ByteBuffer m3183f = C0561f0.m3183f(this.f3721a, null, m4492e.m3288d());
                        if (m3183f == null || m4488a == null) {
                            throw new RuntimeException("Unable to open file.");
                        }
                        C0860m m4505b = C0860m.m4505b(m4488a, m3183f);
                        C0588g.m3246b();
                        synchronized (this.f3724d) {
                            C0852e.h hVar = this.f3728h;
                            if (hVar != null) {
                                hVar.mo4408b(m4505b);
                            }
                        }
                        m4491b();
                    } catch (Throwable th) {
                        C0588g.m3246b();
                        throw th;
                    }
                } catch (Throwable th2) {
                    synchronized (this.f3724d) {
                        C0852e.h hVar2 = this.f3728h;
                        if (hVar2 != null) {
                            hVar2.mo4407a(th2);
                        }
                        m4491b();
                    }
                }
            }
        }

        /* renamed from: d */
        void m4494d() {
            synchronized (this.f3724d) {
                if (this.f3728h == null) {
                    return;
                }
                if (this.f3726f == null) {
                    ThreadPoolExecutor m4410b = C0849b.m4410b("emojiCompat");
                    this.f3727g = m4410b;
                    this.f3726f = m4410b;
                }
                this.f3726f.execute(new Runnable() { // from class: androidx.emoji2.text.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        C0857j.b.this.m4493c();
                    }
                });
            }
        }

        /* renamed from: f */
        public void m4495f(Executor executor) {
            synchronized (this.f3724d) {
                this.f3726f = executor;
            }
        }
    }

    public C0857j(Context context, C0593e c0593e) {
        super(new b(context, c0593e, f3720j));
    }

    /* renamed from: c */
    public C0857j m4487c(Executor executor) {
        ((b) m4453a()).m4495f(executor);
        return this;
    }
}
