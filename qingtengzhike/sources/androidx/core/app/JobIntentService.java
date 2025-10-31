package androidx.core.app;

import android.app.Service;
import android.app.job.JobInfo;
import android.app.job.JobParameters;
import android.app.job.JobScheduler;
import android.app.job.JobServiceEngine;
import android.app.job.JobWorkItem;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Build;
import android.os.IBinder;
import android.os.PowerManager;
import java.util.ArrayList;
import java.util.HashMap;

@Deprecated
/* loaded from: classes.dex */
public abstract class JobIntentService extends Service {

    /* renamed from: l */
    static final Object f3040l = new Object();

    /* renamed from: m */
    static final HashMap<ComponentName, AbstractC0473h> f3041m = new HashMap<>();

    /* renamed from: c */
    InterfaceC0467b f3042c;

    /* renamed from: f */
    AbstractC0473h f3043f;

    /* renamed from: g */
    AsyncTaskC0466a f3044g;

    /* renamed from: h */
    boolean f3045h = false;

    /* renamed from: i */
    boolean f3046i = false;

    /* renamed from: j */
    boolean f3047j = false;

    /* renamed from: k */
    final ArrayList<C0469d> f3048k;

    /* renamed from: androidx.core.app.JobIntentService$a */
    final class AsyncTaskC0466a extends AsyncTask<Void, Void, Void> {
        AsyncTaskC0466a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void doInBackground(Void... voidArr) {
            while (true) {
                InterfaceC0470e m2799a = JobIntentService.this.m2799a();
                if (m2799a == null) {
                    return null;
                }
                JobIntentService.this.m2802e(m2799a.getIntent());
                m2799a.mo2813a();
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onCancelled(Void r12) {
            JobIntentService.this.m2804g();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Void r12) {
            JobIntentService.this.m2804g();
        }
    }

    /* renamed from: androidx.core.app.JobIntentService$b */
    interface InterfaceC0467b {
        /* renamed from: a */
        InterfaceC0470e mo2808a();

        /* renamed from: b */
        IBinder mo2809b();
    }

    /* renamed from: androidx.core.app.JobIntentService$c */
    static final class C0468c extends AbstractC0473h {

        /* renamed from: d */
        private final Context f3050d;

        /* renamed from: e */
        private final PowerManager.WakeLock f3051e;

        /* renamed from: f */
        private final PowerManager.WakeLock f3052f;

        /* renamed from: g */
        boolean f3053g;

        /* renamed from: h */
        boolean f3054h;

        C0468c(Context context, ComponentName componentName) {
            super(componentName);
            this.f3050d = context.getApplicationContext();
            PowerManager powerManager = (PowerManager) context.getSystemService("power");
            PowerManager.WakeLock newWakeLock = powerManager.newWakeLock(1, componentName.getClassName() + ":launch");
            this.f3051e = newWakeLock;
            newWakeLock.setReferenceCounted(false);
            PowerManager.WakeLock newWakeLock2 = powerManager.newWakeLock(1, componentName.getClassName() + ":run");
            this.f3052f = newWakeLock2;
            newWakeLock2.setReferenceCounted(false);
        }

        @Override // androidx.core.app.JobIntentService.AbstractC0473h
        /* renamed from: b */
        public void mo2810b() {
            synchronized (this) {
                if (this.f3054h) {
                    if (this.f3053g) {
                        this.f3051e.acquire(60000L);
                    }
                    this.f3054h = false;
                    this.f3052f.release();
                }
            }
        }

        @Override // androidx.core.app.JobIntentService.AbstractC0473h
        /* renamed from: c */
        public void mo2811c() {
            synchronized (this) {
                if (!this.f3054h) {
                    this.f3054h = true;
                    this.f3052f.acquire(600000L);
                    this.f3051e.release();
                }
            }
        }

        @Override // androidx.core.app.JobIntentService.AbstractC0473h
        /* renamed from: d */
        public void mo2812d() {
            synchronized (this) {
                this.f3053g = false;
            }
        }
    }

    /* renamed from: androidx.core.app.JobIntentService$d */
    final class C0469d implements InterfaceC0470e {

        /* renamed from: a */
        final Intent f3055a;

        /* renamed from: b */
        final int f3056b;

        C0469d(Intent intent, int i6) {
            this.f3055a = intent;
            this.f3056b = i6;
        }

        @Override // androidx.core.app.JobIntentService.InterfaceC0470e
        /* renamed from: a */
        public void mo2813a() {
            JobIntentService.this.stopSelf(this.f3056b);
        }

        @Override // androidx.core.app.JobIntentService.InterfaceC0470e
        public Intent getIntent() {
            return this.f3055a;
        }
    }

    /* renamed from: androidx.core.app.JobIntentService$e */
    interface InterfaceC0470e {
        /* renamed from: a */
        void mo2813a();

        Intent getIntent();
    }

    /* renamed from: androidx.core.app.JobIntentService$f */
    static final class JobServiceEngineC0471f extends JobServiceEngine implements InterfaceC0467b {

        /* renamed from: a */
        final JobIntentService f3058a;

        /* renamed from: b */
        final Object f3059b;

        /* renamed from: c */
        JobParameters f3060c;

        /* renamed from: androidx.core.app.JobIntentService$f$a */
        final class a implements InterfaceC0470e {

            /* renamed from: a */
            final JobWorkItem f3061a;

            a(JobWorkItem jobWorkItem) {
                this.f3061a = jobWorkItem;
            }

            @Override // androidx.core.app.JobIntentService.InterfaceC0470e
            /* renamed from: a */
            public void mo2813a() {
                synchronized (JobServiceEngineC0471f.this.f3059b) {
                    JobParameters jobParameters = JobServiceEngineC0471f.this.f3060c;
                    if (jobParameters != null) {
                        jobParameters.completeWork(this.f3061a);
                    }
                }
            }

            @Override // androidx.core.app.JobIntentService.InterfaceC0470e
            public Intent getIntent() {
                Intent intent;
                intent = this.f3061a.getIntent();
                return intent;
            }
        }

        JobServiceEngineC0471f(JobIntentService jobIntentService) {
            super(jobIntentService);
            this.f3059b = new Object();
            this.f3058a = jobIntentService;
        }

        @Override // androidx.core.app.JobIntentService.InterfaceC0467b
        /* renamed from: a */
        public InterfaceC0470e mo2808a() {
            JobWorkItem dequeueWork;
            Intent intent;
            synchronized (this.f3059b) {
                JobParameters jobParameters = this.f3060c;
                if (jobParameters == null) {
                    return null;
                }
                dequeueWork = jobParameters.dequeueWork();
                if (dequeueWork == null) {
                    return null;
                }
                intent = dequeueWork.getIntent();
                intent.setExtrasClassLoader(this.f3058a.getClassLoader());
                return new a(dequeueWork);
            }
        }

        @Override // androidx.core.app.JobIntentService.InterfaceC0467b
        /* renamed from: b */
        public IBinder mo2809b() {
            return getBinder();
        }

        @Override // android.app.job.JobServiceEngine
        public boolean onStartJob(JobParameters jobParameters) {
            this.f3060c = jobParameters;
            this.f3058a.m2801c(false);
            return true;
        }

        @Override // android.app.job.JobServiceEngine
        public boolean onStopJob(JobParameters jobParameters) {
            boolean m2800b = this.f3058a.m2800b();
            synchronized (this.f3059b) {
                this.f3060c = null;
            }
            return m2800b;
        }
    }

    /* renamed from: androidx.core.app.JobIntentService$g */
    static final class C0472g extends AbstractC0473h {

        /* renamed from: d */
        private final JobInfo f3063d;

        /* renamed from: e */
        private final JobScheduler f3064e;

        C0472g(Context context, ComponentName componentName, int i6) {
            super(componentName);
            m2814a(i6);
            this.f3063d = new JobInfo.Builder(i6, this.f3065a).setOverrideDeadline(0L).build();
            this.f3064e = (JobScheduler) context.getApplicationContext().getSystemService("jobscheduler");
        }
    }

    /* renamed from: androidx.core.app.JobIntentService$h */
    static abstract class AbstractC0473h {

        /* renamed from: a */
        final ComponentName f3065a;

        /* renamed from: b */
        boolean f3066b;

        /* renamed from: c */
        int f3067c;

        AbstractC0473h(ComponentName componentName) {
            this.f3065a = componentName;
        }

        /* renamed from: a */
        void m2814a(int i6) {
            if (!this.f3066b) {
                this.f3066b = true;
                this.f3067c = i6;
            } else {
                if (this.f3067c == i6) {
                    return;
                }
                throw new IllegalArgumentException("Given job ID " + i6 + " is different than previous " + this.f3067c);
            }
        }

        /* renamed from: b */
        public void mo2810b() {
        }

        /* renamed from: c */
        public void mo2811c() {
        }

        /* renamed from: d */
        public void mo2812d() {
        }
    }

    public JobIntentService() {
        this.f3048k = Build.VERSION.SDK_INT >= 26 ? null : new ArrayList<>();
    }

    /* renamed from: d */
    static AbstractC0473h m2798d(Context context, ComponentName componentName, boolean z5, int i6) {
        AbstractC0473h c0468c;
        HashMap<ComponentName, AbstractC0473h> hashMap = f3041m;
        AbstractC0473h abstractC0473h = hashMap.get(componentName);
        if (abstractC0473h != null) {
            return abstractC0473h;
        }
        if (Build.VERSION.SDK_INT < 26) {
            c0468c = new C0468c(context, componentName);
        } else {
            if (!z5) {
                throw new IllegalArgumentException("Can't be here without a job id");
            }
            c0468c = new C0472g(context, componentName, i6);
        }
        AbstractC0473h abstractC0473h2 = c0468c;
        hashMap.put(componentName, abstractC0473h2);
        return abstractC0473h2;
    }

    /* renamed from: a */
    InterfaceC0470e m2799a() {
        InterfaceC0467b interfaceC0467b = this.f3042c;
        if (interfaceC0467b != null) {
            return interfaceC0467b.mo2808a();
        }
        synchronized (this.f3048k) {
            if (this.f3048k.size() <= 0) {
                return null;
            }
            return this.f3048k.remove(0);
        }
    }

    /* renamed from: b */
    boolean m2800b() {
        AsyncTaskC0466a asyncTaskC0466a = this.f3044g;
        if (asyncTaskC0466a != null) {
            asyncTaskC0466a.cancel(this.f3045h);
        }
        this.f3046i = true;
        return m2803f();
    }

    /* renamed from: c */
    void m2801c(boolean z5) {
        if (this.f3044g == null) {
            this.f3044g = new AsyncTaskC0466a();
            AbstractC0473h abstractC0473h = this.f3043f;
            if (abstractC0473h != null && z5) {
                abstractC0473h.mo2811c();
            }
            this.f3044g.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        }
    }

    /* renamed from: e */
    protected abstract void m2802e(Intent intent);

    /* renamed from: f */
    public boolean m2803f() {
        return true;
    }

    /* renamed from: g */
    void m2804g() {
        ArrayList<C0469d> arrayList = this.f3048k;
        if (arrayList != null) {
            synchronized (arrayList) {
                this.f3044g = null;
                ArrayList<C0469d> arrayList2 = this.f3048k;
                if (arrayList2 != null && arrayList2.size() > 0) {
                    m2801c(false);
                } else if (!this.f3047j) {
                    this.f3043f.mo2810b();
                }
            }
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        InterfaceC0467b interfaceC0467b = this.f3042c;
        if (interfaceC0467b != null) {
            return interfaceC0467b.mo2809b();
        }
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        if (Build.VERSION.SDK_INT >= 26) {
            this.f3042c = new JobServiceEngineC0471f(this);
            this.f3043f = null;
        } else {
            this.f3042c = null;
            this.f3043f = m2798d(this, new ComponentName(this, getClass()), false, 0);
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        ArrayList<C0469d> arrayList = this.f3048k;
        if (arrayList != null) {
            synchronized (arrayList) {
                this.f3047j = true;
                this.f3043f.mo2810b();
            }
        }
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i6, int i7) {
        if (this.f3048k == null) {
            return 2;
        }
        this.f3043f.mo2812d();
        synchronized (this.f3048k) {
            ArrayList<C0469d> arrayList = this.f3048k;
            if (intent == null) {
                intent = new Intent();
            }
            arrayList.add(new C0469d(intent, i7));
            m2801c(true);
        }
        return 3;
    }
}
