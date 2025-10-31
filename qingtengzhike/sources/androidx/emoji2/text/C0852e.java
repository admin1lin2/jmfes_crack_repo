package androidx.emoji2.text;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.view.KeyEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.core.util.C0622h;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import p071k.C2608b;

/* renamed from: androidx.emoji2.text.e */
/* loaded from: classes.dex */
public class C0852e {

    /* renamed from: n */
    private static final Object f3663n = new Object();

    /* renamed from: o */
    private static final Object f3664o = new Object();

    /* renamed from: p */
    private static volatile C0852e f3665p;

    /* renamed from: b */
    private final Set<e> f3667b;

    /* renamed from: e */
    private final b f3670e;

    /* renamed from: f */
    final g f3671f;

    /* renamed from: g */
    final boolean f3672g;

    /* renamed from: h */
    final boolean f3673h;

    /* renamed from: i */
    final int[] f3674i;

    /* renamed from: j */
    private final boolean f3675j;

    /* renamed from: k */
    private final int f3676k;

    /* renamed from: l */
    private final int f3677l;

    /* renamed from: m */
    private final d f3678m;

    /* renamed from: a */
    private final ReadWriteLock f3666a = new ReentrantReadWriteLock();

    /* renamed from: c */
    private volatile int f3668c = 3;

    /* renamed from: d */
    private final Handler f3669d = new Handler(Looper.getMainLooper());

    /* renamed from: androidx.emoji2.text.e$a */
    private static final class a extends b {

        /* renamed from: b */
        private volatile C0855h f3679b;

        /* renamed from: c */
        private volatile C0860m f3680c;

        /* renamed from: androidx.emoji2.text.e$a$a, reason: collision with other inner class name */
        class C3515a extends h {
            C3515a() {
            }

            @Override // androidx.emoji2.text.C0852e.h
            /* renamed from: a */
            public void mo4407a(Throwable th) {
                a.this.f3682a.m4440m(th);
            }

            @Override // androidx.emoji2.text.C0852e.h
            /* renamed from: b */
            public void mo4408b(C0860m c0860m) {
                a.this.m4452d(c0860m);
            }
        }

        a(C0852e c0852e) {
            super(c0852e);
        }

        @Override // androidx.emoji2.text.C0852e.b
        /* renamed from: a */
        void mo4449a() {
            try {
                this.f3682a.f3671f.mo4405a(new C3515a());
            } catch (Throwable th) {
                this.f3682a.m4440m(th);
            }
        }

        @Override // androidx.emoji2.text.C0852e.b
        /* renamed from: b */
        CharSequence mo4450b(CharSequence charSequence, int i6, int i7, int i8, boolean z5) {
            return this.f3679b.m4474h(charSequence, i6, i7, i8, z5);
        }

        @Override // androidx.emoji2.text.C0852e.b
        /* renamed from: c */
        void mo4451c(EditorInfo editorInfo) {
            editorInfo.extras.putInt("android.support.text.emoji.emojiCompat_metadataVersion", this.f3680c.m4508e());
            editorInfo.extras.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", this.f3682a.f3672g);
        }

        /* renamed from: d */
        void m4452d(C0860m c0860m) {
            if (c0860m == null) {
                this.f3682a.m4440m(new IllegalArgumentException("metadataRepo cannot be null"));
                return;
            }
            this.f3680c = c0860m;
            C0860m c0860m2 = this.f3680c;
            i iVar = new i();
            d dVar = this.f3682a.f3678m;
            C0852e c0852e = this.f3682a;
            this.f3679b = new C0855h(c0860m2, iVar, dVar, c0852e.f3673h, c0852e.f3674i);
            this.f3682a.m4441n();
        }
    }

    /* renamed from: androidx.emoji2.text.e$b */
    private static class b {

        /* renamed from: a */
        final C0852e f3682a;

        b(C0852e c0852e) {
            this.f3682a = c0852e;
        }

        /* renamed from: a */
        void mo4449a() {
            throw null;
        }

        /* renamed from: b */
        CharSequence mo4450b(CharSequence charSequence, int i6, int i7, int i8, boolean z5) {
            throw null;
        }

        /* renamed from: c */
        void mo4451c(EditorInfo editorInfo) {
            throw null;
        }
    }

    /* renamed from: androidx.emoji2.text.e$c */
    public static abstract class c {

        /* renamed from: a */
        final g f3683a;

        /* renamed from: b */
        boolean f3684b;

        /* renamed from: c */
        boolean f3685c;

        /* renamed from: d */
        int[] f3686d;

        /* renamed from: e */
        Set<e> f3687e;

        /* renamed from: f */
        boolean f3688f;

        /* renamed from: g */
        int f3689g = -16711936;

        /* renamed from: h */
        int f3690h = 0;

        /* renamed from: i */
        d f3691i = new C0851d();

        protected c(g gVar) {
            C0622h.m3362g(gVar, "metadataLoader cannot be null.");
            this.f3683a = gVar;
        }

        /* renamed from: a */
        protected final g m4453a() {
            return this.f3683a;
        }

        /* renamed from: b */
        public c m4454b(int i6) {
            this.f3690h = i6;
            return this;
        }
    }

    /* renamed from: androidx.emoji2.text.e$d */
    public interface d {
        /* renamed from: a */
        boolean mo4427a(CharSequence charSequence, int i6, int i7, int i8);
    }

    /* renamed from: androidx.emoji2.text.e$e */
    public static abstract class e {
        /* renamed from: a */
        public void mo1076a(Throwable th) {
        }

        /* renamed from: b */
        public void mo1077b() {
        }
    }

    /* renamed from: androidx.emoji2.text.e$f */
    private static class f implements Runnable {

        /* renamed from: c */
        private final List<e> f3692c;

        /* renamed from: f */
        private final Throwable f3693f;

        /* renamed from: g */
        private final int f3694g;

        f(e eVar, int i6) {
            this(Arrays.asList((e) C0622h.m3362g(eVar, "initCallback cannot be null")), i6, null);
        }

        f(Collection<e> collection, int i6) {
            this(collection, i6, null);
        }

        f(Collection<e> collection, int i6, Throwable th) {
            C0622h.m3362g(collection, "initCallbacks cannot be null");
            this.f3692c = new ArrayList(collection);
            this.f3694g = i6;
            this.f3693f = th;
        }

        @Override // java.lang.Runnable
        public void run() {
            int size = this.f3692c.size();
            int i6 = 0;
            if (this.f3694g != 1) {
                while (i6 < size) {
                    this.f3692c.get(i6).mo1076a(this.f3693f);
                    i6++;
                }
            } else {
                while (i6 < size) {
                    this.f3692c.get(i6).mo1077b();
                    i6++;
                }
            }
        }
    }

    /* renamed from: androidx.emoji2.text.e$g */
    public interface g {
        /* renamed from: a */
        void mo4405a(h hVar);
    }

    /* renamed from: androidx.emoji2.text.e$h */
    public static abstract class h {
        /* renamed from: a */
        public abstract void mo4407a(Throwable th);

        /* renamed from: b */
        public abstract void mo4408b(C0860m c0860m);
    }

    /* renamed from: androidx.emoji2.text.e$i */
    static class i {
        i() {
        }

        /* renamed from: a */
        AbstractC0856i m4455a(C0854g c0854g) {
            return new C0862o(c0854g);
        }
    }

    private C0852e(c cVar) {
        this.f3672g = cVar.f3684b;
        this.f3673h = cVar.f3685c;
        this.f3674i = cVar.f3686d;
        this.f3675j = cVar.f3688f;
        this.f3676k = cVar.f3689g;
        this.f3671f = cVar.f3683a;
        this.f3677l = cVar.f3690h;
        this.f3678m = cVar.f3691i;
        C2608b c2608b = new C2608b();
        this.f3667b = c2608b;
        Set<e> set = cVar.f3687e;
        if (set != null && !set.isEmpty()) {
            c2608b.addAll(cVar.f3687e);
        }
        this.f3670e = new a(this);
        m4435l();
    }

    /* renamed from: b */
    public static C0852e m4429b() {
        C0852e c0852e;
        synchronized (f3663n) {
            c0852e = f3665p;
            C0622h.m3363h(c0852e != null, "EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
        }
        return c0852e;
    }

    /* renamed from: e */
    public static boolean m4430e(InputConnection inputConnection, Editable editable, int i6, int i7, boolean z5) {
        return C0855h.m4469c(inputConnection, editable, i6, i7, z5);
    }

    /* renamed from: f */
    public static boolean m4431f(Editable editable, int i6, KeyEvent keyEvent) {
        return C0855h.m4470d(editable, i6, keyEvent);
    }

    /* renamed from: g */
    public static C0852e m4432g(c cVar) {
        C0852e c0852e = f3665p;
        if (c0852e == null) {
            synchronized (f3663n) {
                c0852e = f3665p;
                if (c0852e == null) {
                    c0852e = new C0852e(cVar);
                    f3665p = c0852e;
                }
            }
        }
        return c0852e;
    }

    /* renamed from: h */
    public static boolean m4433h() {
        return f3665p != null;
    }

    /* renamed from: j */
    private boolean m4434j() {
        return m4437d() == 1;
    }

    /* renamed from: l */
    private void m4435l() {
        this.f3666a.writeLock().lock();
        try {
            if (this.f3677l == 0) {
                this.f3668c = 0;
            }
            this.f3666a.writeLock().unlock();
            if (m4437d() == 0) {
                this.f3670e.mo4449a();
            }
        } catch (Throwable th) {
            this.f3666a.writeLock().unlock();
            throw th;
        }
    }

    /* renamed from: c */
    public int m4436c() {
        return this.f3676k;
    }

    /* renamed from: d */
    public int m4437d() {
        this.f3666a.readLock().lock();
        try {
            return this.f3668c;
        } finally {
            this.f3666a.readLock().unlock();
        }
    }

    /* renamed from: i */
    public boolean m4438i() {
        return this.f3675j;
    }

    /* renamed from: k */
    public void m4439k() {
        C0622h.m3363h(this.f3677l == 1, "Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
        if (m4434j()) {
            return;
        }
        this.f3666a.writeLock().lock();
        try {
            if (this.f3668c == 0) {
                return;
            }
            this.f3668c = 0;
            this.f3666a.writeLock().unlock();
            this.f3670e.mo4449a();
        } finally {
            this.f3666a.writeLock().unlock();
        }
    }

    /* renamed from: m */
    void m4440m(Throwable th) {
        ArrayList arrayList = new ArrayList();
        this.f3666a.writeLock().lock();
        try {
            this.f3668c = 2;
            arrayList.addAll(this.f3667b);
            this.f3667b.clear();
            this.f3666a.writeLock().unlock();
            this.f3669d.post(new f(arrayList, this.f3668c, th));
        } catch (Throwable th2) {
            this.f3666a.writeLock().unlock();
            throw th2;
        }
    }

    /* renamed from: n */
    void m4441n() {
        ArrayList arrayList = new ArrayList();
        this.f3666a.writeLock().lock();
        try {
            this.f3668c = 1;
            arrayList.addAll(this.f3667b);
            this.f3667b.clear();
            this.f3666a.writeLock().unlock();
            this.f3669d.post(new f(arrayList, this.f3668c));
        } catch (Throwable th) {
            this.f3666a.writeLock().unlock();
            throw th;
        }
    }

    /* renamed from: o */
    public CharSequence m4442o(CharSequence charSequence) {
        return m4443p(charSequence, 0, charSequence == null ? 0 : charSequence.length());
    }

    /* renamed from: p */
    public CharSequence m4443p(CharSequence charSequence, int i6, int i7) {
        return m4444q(charSequence, i6, i7, Integer.MAX_VALUE);
    }

    /* renamed from: q */
    public CharSequence m4444q(CharSequence charSequence, int i6, int i7, int i8) {
        return m4445r(charSequence, i6, i7, i8, 0);
    }

    /* renamed from: r */
    public CharSequence m4445r(CharSequence charSequence, int i6, int i7, int i8, int i9) {
        C0622h.m3363h(m4434j(), "Not initialized yet");
        C0622h.m3359d(i6, "start cannot be negative");
        C0622h.m3359d(i7, "end cannot be negative");
        C0622h.m3359d(i8, "maxEmojiCount cannot be negative");
        C0622h.m3356a(i6 <= i7, "start should be <= than end");
        if (charSequence == null) {
            return null;
        }
        C0622h.m3356a(i6 <= charSequence.length(), "start should be < than charSequence length");
        C0622h.m3356a(i7 <= charSequence.length(), "end should be < than charSequence length");
        if (charSequence.length() == 0 || i6 == i7) {
            return charSequence;
        }
        return this.f3670e.mo4450b(charSequence, i6, i7, i8, i9 != 1 ? i9 != 2 ? this.f3672g : false : true);
    }

    /* renamed from: s */
    public void m4446s(e eVar) {
        C0622h.m3362g(eVar, "initCallback cannot be null");
        this.f3666a.writeLock().lock();
        try {
            if (this.f3668c != 1 && this.f3668c != 2) {
                this.f3667b.add(eVar);
            }
            this.f3669d.post(new f(eVar, this.f3668c));
        } finally {
            this.f3666a.writeLock().unlock();
        }
    }

    /* renamed from: t */
    public void m4447t(e eVar) {
        C0622h.m3362g(eVar, "initCallback cannot be null");
        this.f3666a.writeLock().lock();
        try {
            this.f3667b.remove(eVar);
        } finally {
            this.f3666a.writeLock().unlock();
        }
    }

    /* renamed from: u */
    public void m4448u(EditorInfo editorInfo) {
        if (!m4434j() || editorInfo == null) {
            return;
        }
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        this.f3670e.mo4451c(editorInfo);
    }
}
