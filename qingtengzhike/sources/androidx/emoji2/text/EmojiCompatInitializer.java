package androidx.emoji2.text;

import android.content.Context;
import androidx.core.os.C0588g;
import androidx.emoji2.text.C0852e;
import androidx.emoji2.text.EmojiCompatInitializer;
import androidx.lifecycle.C0975d;
import androidx.lifecycle.InterfaceC0977e;
import androidx.lifecycle.InterfaceC0992n;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ProcessLifecycleInitializer;
import androidx.startup.C1144a;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ThreadPoolExecutor;
import p120r0.InterfaceC3289a;

/* loaded from: classes.dex */
public class EmojiCompatInitializer implements InterfaceC3289a<Boolean> {

    /* renamed from: androidx.emoji2.text.EmojiCompatInitializer$a */
    static class C0845a extends C0852e.c {
        protected C0845a(Context context) {
            super(new C0846b(context));
            m4454b(1);
        }
    }

    /* renamed from: androidx.emoji2.text.EmojiCompatInitializer$b */
    static class C0846b implements C0852e.g {

        /* renamed from: a */
        private final Context f3655a;

        /* renamed from: androidx.emoji2.text.EmojiCompatInitializer$b$a */
        class a extends C0852e.h {

            /* renamed from: a */
            final /* synthetic */ C0852e.h f3656a;

            /* renamed from: b */
            final /* synthetic */ ThreadPoolExecutor f3657b;

            a(C0852e.h hVar, ThreadPoolExecutor threadPoolExecutor) {
                this.f3656a = hVar;
                this.f3657b = threadPoolExecutor;
            }

            @Override // androidx.emoji2.text.C0852e.h
            /* renamed from: a */
            public void mo4407a(Throwable th) {
                try {
                    this.f3656a.mo4407a(th);
                } finally {
                    this.f3657b.shutdown();
                }
            }

            @Override // androidx.emoji2.text.C0852e.h
            /* renamed from: b */
            public void mo4408b(C0860m c0860m) {
                try {
                    this.f3656a.mo4408b(c0860m);
                } finally {
                    this.f3657b.shutdown();
                }
            }
        }

        C0846b(Context context) {
            this.f3655a = context.getApplicationContext();
        }

        @Override // androidx.emoji2.text.C0852e.g
        /* renamed from: a */
        public void mo4405a(final C0852e.h hVar) {
            final ThreadPoolExecutor m4410b = C0849b.m4410b("EmojiCompatInitializer");
            m4410b.execute(new Runnable() { // from class: androidx.emoji2.text.f
                @Override // java.lang.Runnable
                public final void run() {
                    EmojiCompatInitializer.C0846b.this.m4404d(hVar, m4410b);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void m4404d(C0852e.h hVar, ThreadPoolExecutor threadPoolExecutor) {
            try {
                C0857j m4414a = C0850c.m4414a(this.f3655a);
                if (m4414a == null) {
                    throw new RuntimeException("EmojiCompat font provider not available on this device.");
                }
                m4414a.m4487c(threadPoolExecutor);
                m4414a.m4453a().mo4405a(new a(hVar, threadPoolExecutor));
            } catch (Throwable th) {
                hVar.mo4407a(th);
                threadPoolExecutor.shutdown();
            }
        }
    }

    /* renamed from: androidx.emoji2.text.EmojiCompatInitializer$c */
    static class RunnableC0847c implements Runnable {
        RunnableC0847c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                C0588g.m3245a("EmojiCompat.EmojiCompatInitializer.run");
                if (C0852e.m4433h()) {
                    C0852e.m4429b().m4439k();
                }
            } finally {
                C0588g.m3246b();
            }
        }
    }

    @Override // p120r0.InterfaceC3289a
    /* renamed from: a */
    public List<Class<? extends InterfaceC3289a<?>>> mo4392a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override // p120r0.InterfaceC3289a
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Boolean mo4393b(Context context) {
        C0852e.m4432g(new C0845a(context));
        m4395d(context);
        return Boolean.TRUE;
    }

    /* renamed from: d */
    void m4395d(Context context) {
        final Lifecycle mo200a = ((InterfaceC0992n) C1144a.m6726e(context).m6730f(ProcessLifecycleInitializer.class)).mo200a();
        mo200a.mo5221a(new InterfaceC0977e() { // from class: androidx.emoji2.text.EmojiCompatInitializer.1
            @Override // androidx.lifecycle.InterfaceC0981g
            /* renamed from: a */
            public void mo4397a(InterfaceC0992n interfaceC0992n) {
                EmojiCompatInitializer.this.m4396e();
                mo200a.mo5223c(this);
            }

            @Override // androidx.lifecycle.InterfaceC0981g
            /* renamed from: b */
            public /* synthetic */ void mo4398b(InterfaceC0992n interfaceC0992n) {
                C0975d.m5284b(this, interfaceC0992n);
            }

            @Override // androidx.lifecycle.InterfaceC0981g
            /* renamed from: c */
            public /* synthetic */ void mo4399c(InterfaceC0992n interfaceC0992n) {
                C0975d.m5283a(this, interfaceC0992n);
            }

            @Override // androidx.lifecycle.InterfaceC0981g
            /* renamed from: f */
            public /* synthetic */ void mo4400f(InterfaceC0992n interfaceC0992n) {
                C0975d.m5285c(this, interfaceC0992n);
            }

            @Override // androidx.lifecycle.InterfaceC0981g
            /* renamed from: g */
            public /* synthetic */ void mo4401g(InterfaceC0992n interfaceC0992n) {
                C0975d.m5286d(this, interfaceC0992n);
            }

            @Override // androidx.lifecycle.InterfaceC0981g
            /* renamed from: h */
            public /* synthetic */ void mo4402h(InterfaceC0992n interfaceC0992n) {
                C0975d.m5287e(this, interfaceC0992n);
            }
        });
    }

    /* renamed from: e */
    void m4396e() {
        C0849b.m4412d().postDelayed(new RunnableC0847c(), 500L);
    }
}
