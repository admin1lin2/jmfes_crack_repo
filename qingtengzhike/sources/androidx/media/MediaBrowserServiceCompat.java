package androidx.media;

import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.support.v4.media.MediaBrowserCompat;
import android.support.v4.media.session.IMediaSession;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.os.ResultReceiver;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.app.C0487n;
import androidx.core.util.C0618d;
import androidx.media.C1024b;
import androidx.media.C1025c;
import androidx.media.C1026d;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import p071k.C2607a;

/* loaded from: classes.dex */
public abstract class MediaBrowserServiceCompat extends Service {

    /* renamed from: j */
    static final boolean f4409j = Log.isLoggable("MBServiceCompat", 3);

    /* renamed from: c */
    private InterfaceC1013g f4410c;

    /* renamed from: g */
    C1012f f4412g;

    /* renamed from: i */
    MediaSessionCompat.Token f4414i;

    /* renamed from: f */
    final C2607a<IBinder, C1012f> f4411f = new C2607a<>();

    /* renamed from: h */
    final HandlerC1022p f4413h = new HandlerC1022p();

    /* renamed from: androidx.media.MediaBrowserServiceCompat$a */
    class C1007a extends C1018l<List<MediaBrowserCompat.MediaItem>> {

        /* renamed from: f */
        final /* synthetic */ C1012f f4415f;

        /* renamed from: g */
        final /* synthetic */ String f4416g;

        /* renamed from: h */
        final /* synthetic */ Bundle f4417h;

        /* renamed from: i */
        final /* synthetic */ Bundle f4418i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C1007a(Object obj, C1012f c1012f, String str, Bundle bundle, Bundle bundle2) {
            super(obj);
            this.f4415f = c1012f;
            this.f4416g = str;
            this.f4417h = bundle;
            this.f4418i = bundle2;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.media.MediaBrowserServiceCompat.C1018l
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public void mo5380d(List<MediaBrowserCompat.MediaItem> list) {
            if (MediaBrowserServiceCompat.this.f4411f.get(this.f4415f.f4431f.asBinder()) != this.f4415f) {
                if (MediaBrowserServiceCompat.f4409j) {
                    Log.d("MBServiceCompat", "Not sending onLoadChildren result for connection that has been disconnected. pkg=" + this.f4415f.f4426a + " id=" + this.f4416g);
                    return;
                }
                return;
            }
            if ((m5395a() & 1) != 0) {
                list = MediaBrowserServiceCompat.this.m5365b(list, this.f4417h);
            }
            try {
                this.f4415f.f4431f.mo5410b(this.f4416g, list, this.f4417h, this.f4418i);
            } catch (RemoteException unused) {
                Log.w("MBServiceCompat", "Calling onLoadChildren() failed for id=" + this.f4416g + " package=" + this.f4415f.f4426a);
            }
        }
    }

    /* renamed from: androidx.media.MediaBrowserServiceCompat$b */
    class C1008b extends C1018l<MediaBrowserCompat.MediaItem> {

        /* renamed from: f */
        final /* synthetic */ ResultReceiver f4420f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C1008b(Object obj, ResultReceiver resultReceiver) {
            super(obj);
            this.f4420f = resultReceiver;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.media.MediaBrowserServiceCompat.C1018l
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public void mo5380d(MediaBrowserCompat.MediaItem mediaItem) {
            if ((m5395a() & 2) != 0) {
                this.f4420f.send(-1, null);
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putParcelable("media_item", mediaItem);
            this.f4420f.send(0, bundle);
        }
    }

    /* renamed from: androidx.media.MediaBrowserServiceCompat$c */
    class C1009c extends C1018l<List<MediaBrowserCompat.MediaItem>> {

        /* renamed from: f */
        final /* synthetic */ ResultReceiver f4422f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C1009c(Object obj, ResultReceiver resultReceiver) {
            super(obj);
            this.f4422f = resultReceiver;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.media.MediaBrowserServiceCompat.C1018l
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public void mo5380d(List<MediaBrowserCompat.MediaItem> list) {
            if ((m5395a() & 4) != 0 || list == null) {
                this.f4422f.send(-1, null);
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putParcelableArray("search_results", (Parcelable[]) list.toArray(new MediaBrowserCompat.MediaItem[0]));
            this.f4422f.send(0, bundle);
        }
    }

    /* renamed from: androidx.media.MediaBrowserServiceCompat$d */
    class C1010d extends C1018l<Bundle> {

        /* renamed from: f */
        final /* synthetic */ ResultReceiver f4424f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C1010d(Object obj, ResultReceiver resultReceiver) {
            super(obj);
            this.f4424f = resultReceiver;
        }

        @Override // androidx.media.MediaBrowserServiceCompat.C1018l
        /* renamed from: c */
        void mo5384c(Bundle bundle) {
            this.f4424f.send(-1, bundle);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.media.MediaBrowserServiceCompat.C1018l
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public void mo5380d(Bundle bundle) {
            this.f4424f.send(0, bundle);
        }
    }

    /* renamed from: androidx.media.MediaBrowserServiceCompat$e */
    public static final class C1011e {
    }

    /* renamed from: androidx.media.MediaBrowserServiceCompat$f */
    private class C1012f implements IBinder.DeathRecipient {

        /* renamed from: a */
        public final String f4426a;

        /* renamed from: b */
        public final int f4427b;

        /* renamed from: c */
        public final int f4428c;

        /* renamed from: d */
        public final C1027e f4429d;

        /* renamed from: e */
        public final Bundle f4430e;

        /* renamed from: f */
        public final InterfaceC1020n f4431f;

        /* renamed from: g */
        public final HashMap<String, List<C0618d<IBinder, Bundle>>> f4432g = new HashMap<>();

        /* renamed from: androidx.media.MediaBrowserServiceCompat$f$a */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C1012f c1012f = C1012f.this;
                MediaBrowserServiceCompat.this.f4411f.remove(c1012f.f4431f.asBinder());
            }
        }

        C1012f(String str, int i6, int i7, Bundle bundle, InterfaceC1020n interfaceC1020n) {
            this.f4426a = str;
            this.f4427b = i6;
            this.f4428c = i7;
            this.f4429d = new C1027e(str, i6, i7);
            this.f4430e = bundle;
            this.f4431f = interfaceC1020n;
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            MediaBrowserServiceCompat.this.f4413h.post(new a());
        }
    }

    /* renamed from: androidx.media.MediaBrowserServiceCompat$g */
    interface InterfaceC1013g {
        /* renamed from: a */
        void mo5386a();

        /* renamed from: d */
        IBinder mo5387d(Intent intent);
    }

    /* renamed from: androidx.media.MediaBrowserServiceCompat$h */
    class C1014h implements InterfaceC1013g, C1024b.d {

        /* renamed from: a */
        final List<Bundle> f4435a = new ArrayList();

        /* renamed from: b */
        Object f4436b;

        /* renamed from: c */
        Messenger f4437c;

        /* renamed from: androidx.media.MediaBrowserServiceCompat$h$a */
        class a extends C1018l<List<MediaBrowserCompat.MediaItem>> {

            /* renamed from: f */
            final /* synthetic */ C1024b.c f4439f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Object obj, C1024b.c cVar) {
                super(obj);
                this.f4439f = cVar;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // androidx.media.MediaBrowserServiceCompat.C1018l
            /* renamed from: h, reason: merged with bridge method [inline-methods] */
            public void mo5380d(List<MediaBrowserCompat.MediaItem> list) {
                ArrayList arrayList;
                if (list != null) {
                    arrayList = new ArrayList();
                    for (MediaBrowserCompat.MediaItem mediaItem : list) {
                        Parcel obtain = Parcel.obtain();
                        mediaItem.writeToParcel(obtain, 0);
                        arrayList.add(obtain);
                    }
                } else {
                    arrayList = null;
                }
                this.f4439f.m5418b(arrayList);
            }
        }

        C1014h() {
        }

        @Override // androidx.media.MediaBrowserServiceCompat.InterfaceC1013g
        /* renamed from: a */
        public void mo5386a() {
            Object m5414a = C1024b.m5414a(MediaBrowserServiceCompat.this, this);
            this.f4436b = m5414a;
            C1024b.m5416c(m5414a);
        }

        @Override // androidx.media.C1024b.d
        /* renamed from: b */
        public void mo5388b(String str, C1024b.c<List<Parcel>> cVar) {
            MediaBrowserServiceCompat.this.m5369f(str, new a(str, cVar));
        }

        @Override // androidx.media.MediaBrowserServiceCompat.InterfaceC1013g
        /* renamed from: d */
        public IBinder mo5387d(Intent intent) {
            return C1024b.m5415b(this.f4436b, intent);
        }

        @Override // androidx.media.C1024b.d
        /* renamed from: f */
        public C1024b.a mo5389f(String str, int i6, Bundle bundle) {
            if (bundle != null && bundle.getInt("extra_client_version", 0) != 0) {
                bundle.remove("extra_client_version");
                this.f4437c = new Messenger(MediaBrowserServiceCompat.this.f4413h);
                Bundle bundle2 = new Bundle();
                bundle2.putInt("extra_service_version", 2);
                C0487n.m2858b(bundle2, "extra_messenger", this.f4437c.getBinder());
                MediaSessionCompat.Token token = MediaBrowserServiceCompat.this.f4414i;
                if (token != null) {
                    IMediaSession extraBinder = token.getExtraBinder();
                    C0487n.m2858b(bundle2, "extra_session_binder", extraBinder == null ? null : extraBinder.asBinder());
                } else {
                    this.f4435a.add(bundle2);
                }
            }
            MediaBrowserServiceCompat mediaBrowserServiceCompat = MediaBrowserServiceCompat.this;
            mediaBrowserServiceCompat.f4412g = mediaBrowserServiceCompat.new C1012f(str, -1, i6, bundle, null);
            MediaBrowserServiceCompat.this.m5368e(str, i6, bundle);
            MediaBrowserServiceCompat.this.f4412g = null;
            return null;
        }
    }

    /* renamed from: androidx.media.MediaBrowserServiceCompat$i */
    class C1015i extends C1014h implements C1025c.b {

        /* renamed from: androidx.media.MediaBrowserServiceCompat$i$a */
        class a extends C1018l<MediaBrowserCompat.MediaItem> {

            /* renamed from: f */
            final /* synthetic */ C1024b.c f4442f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Object obj, C1024b.c cVar) {
                super(obj);
                this.f4442f = cVar;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // androidx.media.MediaBrowserServiceCompat.C1018l
            /* renamed from: h, reason: merged with bridge method [inline-methods] */
            public void mo5380d(MediaBrowserCompat.MediaItem mediaItem) {
                Parcel obtain;
                C1024b.c cVar;
                if (mediaItem == null) {
                    cVar = this.f4442f;
                    obtain = null;
                } else {
                    obtain = Parcel.obtain();
                    mediaItem.writeToParcel(obtain, 0);
                    cVar = this.f4442f;
                }
                cVar.m5418b(obtain);
            }
        }

        C1015i() {
            super();
        }

        @Override // androidx.media.MediaBrowserServiceCompat.C1014h, androidx.media.MediaBrowserServiceCompat.InterfaceC1013g
        /* renamed from: a */
        public void mo5386a() {
            Object m5419a = C1025c.m5419a(MediaBrowserServiceCompat.this, this);
            this.f4436b = m5419a;
            C1024b.m5416c(m5419a);
        }

        @Override // androidx.media.C1025c.b
        /* renamed from: c */
        public void mo5391c(String str, C1024b.c<Parcel> cVar) {
            MediaBrowserServiceCompat.this.m5371h(str, new a(str, cVar));
        }
    }

    /* renamed from: androidx.media.MediaBrowserServiceCompat$j */
    class C1016j extends C1015i implements C1026d.c {

        /* renamed from: androidx.media.MediaBrowserServiceCompat$j$a */
        class a extends C1018l<List<MediaBrowserCompat.MediaItem>> {

            /* renamed from: f */
            final /* synthetic */ C1026d.b f4445f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Object obj, C1026d.b bVar) {
                super(obj);
                this.f4445f = bVar;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // androidx.media.MediaBrowserServiceCompat.C1018l
            /* renamed from: h, reason: merged with bridge method [inline-methods] */
            public void mo5380d(List<MediaBrowserCompat.MediaItem> list) {
                ArrayList arrayList;
                if (list != null) {
                    arrayList = new ArrayList();
                    for (MediaBrowserCompat.MediaItem mediaItem : list) {
                        Parcel obtain = Parcel.obtain();
                        mediaItem.writeToParcel(obtain, 0);
                        arrayList.add(obtain);
                    }
                } else {
                    arrayList = null;
                }
                this.f4445f.m5422b(arrayList, m5395a());
            }
        }

        C1016j() {
            super();
        }

        @Override // androidx.media.MediaBrowserServiceCompat.C1015i, androidx.media.MediaBrowserServiceCompat.C1014h, androidx.media.MediaBrowserServiceCompat.InterfaceC1013g
        /* renamed from: a */
        public void mo5386a() {
            Object m5420a = C1026d.m5420a(MediaBrowserServiceCompat.this, this);
            this.f4436b = m5420a;
            C1024b.m5416c(m5420a);
        }

        @Override // androidx.media.C1026d.c
        /* renamed from: e */
        public void mo5393e(String str, C1026d.b bVar, Bundle bundle) {
            MediaBrowserServiceCompat.this.m5370g(str, new a(str, bVar), bundle);
        }
    }

    /* renamed from: androidx.media.MediaBrowserServiceCompat$k */
    class C1017k extends C1016j {
        C1017k() {
            super();
        }
    }

    /* renamed from: androidx.media.MediaBrowserServiceCompat$l */
    public static class C1018l<T> {

        /* renamed from: a */
        private final Object f4448a;

        /* renamed from: b */
        private boolean f4449b;

        /* renamed from: c */
        private boolean f4450c;

        /* renamed from: d */
        private boolean f4451d;

        /* renamed from: e */
        private int f4452e;

        C1018l(Object obj) {
            this.f4448a = obj;
        }

        /* renamed from: a */
        int m5395a() {
            return this.f4452e;
        }

        /* renamed from: b */
        boolean m5396b() {
            return this.f4449b || this.f4450c || this.f4451d;
        }

        /* renamed from: c */
        void mo5384c(Bundle bundle) {
            throw new UnsupportedOperationException("It is not supported to send an error for " + this.f4448a);
        }

        /* renamed from: d */
        void mo5380d(T t5) {
            throw null;
        }

        /* renamed from: e */
        public void m5397e(Bundle bundle) {
            if (!this.f4450c && !this.f4451d) {
                this.f4451d = true;
                mo5384c(bundle);
            } else {
                throw new IllegalStateException("sendError() called when either sendResult() or sendError() had already been called for: " + this.f4448a);
            }
        }

        /* renamed from: f */
        public void m5398f(T t5) {
            if (!this.f4450c && !this.f4451d) {
                this.f4450c = true;
                mo5380d(t5);
            } else {
                throw new IllegalStateException("sendResult() called when either sendResult() or sendError() had already been called for: " + this.f4448a);
            }
        }

        /* renamed from: g */
        void m5399g(int i6) {
            this.f4452e = i6;
        }
    }

    /* renamed from: androidx.media.MediaBrowserServiceCompat$m */
    private class C1019m {

        /* renamed from: androidx.media.MediaBrowserServiceCompat$m$a */
        class a implements Runnable {

            /* renamed from: c */
            final /* synthetic */ InterfaceC1020n f4454c;

            /* renamed from: f */
            final /* synthetic */ String f4455f;

            /* renamed from: g */
            final /* synthetic */ int f4456g;

            /* renamed from: h */
            final /* synthetic */ int f4457h;

            /* renamed from: i */
            final /* synthetic */ Bundle f4458i;

            a(InterfaceC1020n interfaceC1020n, String str, int i6, int i7, Bundle bundle) {
                this.f4454c = interfaceC1020n;
                this.f4455f = str;
                this.f4456g = i6;
                this.f4457h = i7;
                this.f4458i = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                MediaBrowserServiceCompat.this.f4411f.remove(this.f4454c.asBinder());
                C1012f c1012f = MediaBrowserServiceCompat.this.new C1012f(this.f4455f, this.f4456g, this.f4457h, this.f4458i, this.f4454c);
                MediaBrowserServiceCompat mediaBrowserServiceCompat = MediaBrowserServiceCompat.this;
                mediaBrowserServiceCompat.f4412g = c1012f;
                mediaBrowserServiceCompat.m5368e(this.f4455f, this.f4457h, this.f4458i);
                MediaBrowserServiceCompat.this.f4412g = null;
                Log.i("MBServiceCompat", "No root for client " + this.f4455f + " from service " + getClass().getName());
                try {
                    this.f4454c.mo5409a();
                } catch (RemoteException unused) {
                    Log.w("MBServiceCompat", "Calling onConnectFailed() failed. Ignoring. pkg=" + this.f4455f);
                }
            }
        }

        /* renamed from: androidx.media.MediaBrowserServiceCompat$m$b */
        class b implements Runnable {

            /* renamed from: c */
            final /* synthetic */ InterfaceC1020n f4460c;

            b(InterfaceC1020n interfaceC1020n) {
                this.f4460c = interfaceC1020n;
            }

            @Override // java.lang.Runnable
            public void run() {
                C1012f remove = MediaBrowserServiceCompat.this.f4411f.remove(this.f4460c.asBinder());
                if (remove != null) {
                    remove.f4431f.asBinder().unlinkToDeath(remove, 0);
                }
            }
        }

        /* renamed from: androidx.media.MediaBrowserServiceCompat$m$c */
        class c implements Runnable {

            /* renamed from: c */
            final /* synthetic */ InterfaceC1020n f4462c;

            /* renamed from: f */
            final /* synthetic */ String f4463f;

            /* renamed from: g */
            final /* synthetic */ IBinder f4464g;

            /* renamed from: h */
            final /* synthetic */ Bundle f4465h;

            c(InterfaceC1020n interfaceC1020n, String str, IBinder iBinder, Bundle bundle) {
                this.f4462c = interfaceC1020n;
                this.f4463f = str;
                this.f4464g = iBinder;
                this.f4465h = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                C1012f c1012f = MediaBrowserServiceCompat.this.f4411f.get(this.f4462c.asBinder());
                if (c1012f != null) {
                    MediaBrowserServiceCompat.this.m5364a(this.f4463f, c1012f, this.f4464g, this.f4465h);
                    return;
                }
                Log.w("MBServiceCompat", "addSubscription for callback that isn't registered id=" + this.f4463f);
            }
        }

        /* renamed from: androidx.media.MediaBrowserServiceCompat$m$d */
        class d implements Runnable {

            /* renamed from: c */
            final /* synthetic */ InterfaceC1020n f4467c;

            /* renamed from: f */
            final /* synthetic */ String f4468f;

            /* renamed from: g */
            final /* synthetic */ IBinder f4469g;

            d(InterfaceC1020n interfaceC1020n, String str, IBinder iBinder) {
                this.f4467c = interfaceC1020n;
                this.f4468f = str;
                this.f4469g = iBinder;
            }

            @Override // java.lang.Runnable
            public void run() {
                C1012f c1012f = MediaBrowserServiceCompat.this.f4411f.get(this.f4467c.asBinder());
                if (c1012f == null) {
                    Log.w("MBServiceCompat", "removeSubscription for callback that isn't registered id=" + this.f4468f);
                    return;
                }
                if (MediaBrowserServiceCompat.this.m5379p(this.f4468f, c1012f, this.f4469g)) {
                    return;
                }
                Log.w("MBServiceCompat", "removeSubscription called for " + this.f4468f + " which is not subscribed");
            }
        }

        /* renamed from: androidx.media.MediaBrowserServiceCompat$m$e */
        class e implements Runnable {

            /* renamed from: c */
            final /* synthetic */ InterfaceC1020n f4471c;

            /* renamed from: f */
            final /* synthetic */ String f4472f;

            /* renamed from: g */
            final /* synthetic */ ResultReceiver f4473g;

            e(InterfaceC1020n interfaceC1020n, String str, ResultReceiver resultReceiver) {
                this.f4471c = interfaceC1020n;
                this.f4472f = str;
                this.f4473g = resultReceiver;
            }

            @Override // java.lang.Runnable
            public void run() {
                C1012f c1012f = MediaBrowserServiceCompat.this.f4411f.get(this.f4471c.asBinder());
                if (c1012f != null) {
                    MediaBrowserServiceCompat.this.m5377n(this.f4472f, c1012f, this.f4473g);
                    return;
                }
                Log.w("MBServiceCompat", "getMediaItem for callback that isn't registered id=" + this.f4472f);
            }
        }

        /* renamed from: androidx.media.MediaBrowserServiceCompat$m$f */
        class f implements Runnable {

            /* renamed from: c */
            final /* synthetic */ InterfaceC1020n f4475c;

            /* renamed from: f */
            final /* synthetic */ String f4476f;

            /* renamed from: g */
            final /* synthetic */ int f4477g;

            /* renamed from: h */
            final /* synthetic */ int f4478h;

            /* renamed from: i */
            final /* synthetic */ Bundle f4479i;

            f(InterfaceC1020n interfaceC1020n, String str, int i6, int i7, Bundle bundle) {
                this.f4475c = interfaceC1020n;
                this.f4476f = str;
                this.f4477g = i6;
                this.f4478h = i7;
                this.f4479i = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                IBinder asBinder = this.f4475c.asBinder();
                MediaBrowserServiceCompat.this.f4411f.remove(asBinder);
                C1012f c1012f = MediaBrowserServiceCompat.this.new C1012f(this.f4476f, this.f4477g, this.f4478h, this.f4479i, this.f4475c);
                MediaBrowserServiceCompat.this.f4411f.put(asBinder, c1012f);
                try {
                    asBinder.linkToDeath(c1012f, 0);
                } catch (RemoteException unused) {
                    Log.w("MBServiceCompat", "IBinder is already dead.");
                }
            }
        }

        /* renamed from: androidx.media.MediaBrowserServiceCompat$m$g */
        class g implements Runnable {

            /* renamed from: c */
            final /* synthetic */ InterfaceC1020n f4481c;

            g(InterfaceC1020n interfaceC1020n) {
                this.f4481c = interfaceC1020n;
            }

            @Override // java.lang.Runnable
            public void run() {
                IBinder asBinder = this.f4481c.asBinder();
                C1012f remove = MediaBrowserServiceCompat.this.f4411f.remove(asBinder);
                if (remove != null) {
                    asBinder.unlinkToDeath(remove, 0);
                }
            }
        }

        /* renamed from: androidx.media.MediaBrowserServiceCompat$m$h */
        class h implements Runnable {

            /* renamed from: c */
            final /* synthetic */ InterfaceC1020n f4483c;

            /* renamed from: f */
            final /* synthetic */ String f4484f;

            /* renamed from: g */
            final /* synthetic */ Bundle f4485g;

            /* renamed from: h */
            final /* synthetic */ ResultReceiver f4486h;

            h(InterfaceC1020n interfaceC1020n, String str, Bundle bundle, ResultReceiver resultReceiver) {
                this.f4483c = interfaceC1020n;
                this.f4484f = str;
                this.f4485g = bundle;
                this.f4486h = resultReceiver;
            }

            @Override // java.lang.Runnable
            public void run() {
                C1012f c1012f = MediaBrowserServiceCompat.this.f4411f.get(this.f4483c.asBinder());
                if (c1012f != null) {
                    MediaBrowserServiceCompat.this.m5378o(this.f4484f, this.f4485g, c1012f, this.f4486h);
                    return;
                }
                Log.w("MBServiceCompat", "search for callback that isn't registered query=" + this.f4484f);
            }
        }

        /* renamed from: androidx.media.MediaBrowserServiceCompat$m$i */
        class i implements Runnable {

            /* renamed from: c */
            final /* synthetic */ InterfaceC1020n f4488c;

            /* renamed from: f */
            final /* synthetic */ String f4489f;

            /* renamed from: g */
            final /* synthetic */ Bundle f4490g;

            /* renamed from: h */
            final /* synthetic */ ResultReceiver f4491h;

            i(InterfaceC1020n interfaceC1020n, String str, Bundle bundle, ResultReceiver resultReceiver) {
                this.f4488c = interfaceC1020n;
                this.f4489f = str;
                this.f4490g = bundle;
                this.f4491h = resultReceiver;
            }

            @Override // java.lang.Runnable
            public void run() {
                C1012f c1012f = MediaBrowserServiceCompat.this.f4411f.get(this.f4488c.asBinder());
                if (c1012f != null) {
                    MediaBrowserServiceCompat.this.m5375l(this.f4489f, this.f4490g, c1012f, this.f4491h);
                    return;
                }
                Log.w("MBServiceCompat", "sendCustomAction for callback that isn't registered action=" + this.f4489f + ", extras=" + this.f4490g);
            }
        }

        C1019m() {
        }

        /* renamed from: a */
        public void m5400a(String str, IBinder iBinder, Bundle bundle, InterfaceC1020n interfaceC1020n) {
            MediaBrowserServiceCompat.this.f4413h.m5412a(new c(interfaceC1020n, str, iBinder, bundle));
        }

        /* renamed from: b */
        public void m5401b(String str, int i6, int i7, Bundle bundle, InterfaceC1020n interfaceC1020n) {
            if (MediaBrowserServiceCompat.this.m5366c(str, i7)) {
                MediaBrowserServiceCompat.this.f4413h.m5412a(new a(interfaceC1020n, str, i6, i7, bundle));
                return;
            }
            throw new IllegalArgumentException("Package/uid mismatch: uid=" + i7 + " package=" + str);
        }

        /* renamed from: c */
        public void m5402c(InterfaceC1020n interfaceC1020n) {
            MediaBrowserServiceCompat.this.f4413h.m5412a(new b(interfaceC1020n));
        }

        /* renamed from: d */
        public void m5403d(String str, ResultReceiver resultReceiver, InterfaceC1020n interfaceC1020n) {
            if (TextUtils.isEmpty(str) || resultReceiver == null) {
                return;
            }
            MediaBrowserServiceCompat.this.f4413h.m5412a(new e(interfaceC1020n, str, resultReceiver));
        }

        /* renamed from: e */
        public void m5404e(InterfaceC1020n interfaceC1020n, String str, int i6, int i7, Bundle bundle) {
            MediaBrowserServiceCompat.this.f4413h.m5412a(new f(interfaceC1020n, str, i6, i7, bundle));
        }

        /* renamed from: f */
        public void m5405f(String str, IBinder iBinder, InterfaceC1020n interfaceC1020n) {
            MediaBrowserServiceCompat.this.f4413h.m5412a(new d(interfaceC1020n, str, iBinder));
        }

        /* renamed from: g */
        public void m5406g(String str, Bundle bundle, ResultReceiver resultReceiver, InterfaceC1020n interfaceC1020n) {
            if (TextUtils.isEmpty(str) || resultReceiver == null) {
                return;
            }
            MediaBrowserServiceCompat.this.f4413h.m5412a(new h(interfaceC1020n, str, bundle, resultReceiver));
        }

        /* renamed from: h */
        public void m5407h(String str, Bundle bundle, ResultReceiver resultReceiver, InterfaceC1020n interfaceC1020n) {
            if (TextUtils.isEmpty(str) || resultReceiver == null) {
                return;
            }
            MediaBrowserServiceCompat.this.f4413h.m5412a(new i(interfaceC1020n, str, bundle, resultReceiver));
        }

        /* renamed from: i */
        public void m5408i(InterfaceC1020n interfaceC1020n) {
            MediaBrowserServiceCompat.this.f4413h.m5412a(new g(interfaceC1020n));
        }
    }

    /* renamed from: androidx.media.MediaBrowserServiceCompat$n */
    private interface InterfaceC1020n {
        /* renamed from: a */
        void mo5409a();

        IBinder asBinder();

        /* renamed from: b */
        void mo5410b(String str, List<MediaBrowserCompat.MediaItem> list, Bundle bundle, Bundle bundle2);
    }

    /* renamed from: androidx.media.MediaBrowserServiceCompat$o */
    private static class C1021o implements InterfaceC1020n {

        /* renamed from: a */
        final Messenger f4493a;

        C1021o(Messenger messenger) {
            this.f4493a = messenger;
        }

        /* renamed from: c */
        private void m5411c(int i6, Bundle bundle) {
            Message obtain = Message.obtain();
            obtain.what = i6;
            obtain.arg1 = 2;
            obtain.setData(bundle);
            this.f4493a.send(obtain);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.InterfaceC1020n
        /* renamed from: a */
        public void mo5409a() {
            m5411c(2, null);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.InterfaceC1020n
        public IBinder asBinder() {
            return this.f4493a.getBinder();
        }

        @Override // androidx.media.MediaBrowserServiceCompat.InterfaceC1020n
        /* renamed from: b */
        public void mo5410b(String str, List<MediaBrowserCompat.MediaItem> list, Bundle bundle, Bundle bundle2) {
            Bundle bundle3 = new Bundle();
            bundle3.putString("data_media_item_id", str);
            bundle3.putBundle("data_options", bundle);
            bundle3.putBundle("data_notify_children_changed_options", bundle2);
            if (list != null) {
                bundle3.putParcelableArrayList("data_media_item_list", list instanceof ArrayList ? (ArrayList) list : new ArrayList<>(list));
            }
            m5411c(3, bundle3);
        }
    }

    /* renamed from: androidx.media.MediaBrowserServiceCompat$p */
    private final class HandlerC1022p extends Handler {

        /* renamed from: a */
        private final C1019m f4494a;

        HandlerC1022p() {
            this.f4494a = MediaBrowserServiceCompat.this.new C1019m();
        }

        /* renamed from: a */
        public void m5412a(Runnable runnable) {
            if (Thread.currentThread() == getLooper().getThread()) {
                runnable.run();
            } else {
                post(runnable);
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Bundle data = message.getData();
            switch (message.what) {
                case 1:
                    Bundle bundle = data.getBundle("data_root_hints");
                    MediaSessionCompat.ensureClassLoader(bundle);
                    this.f4494a.m5401b(data.getString("data_package_name"), data.getInt("data_calling_pid"), data.getInt("data_calling_uid"), bundle, new C1021o(message.replyTo));
                    break;
                case 2:
                    this.f4494a.m5402c(new C1021o(message.replyTo));
                    break;
                case 3:
                    Bundle bundle2 = data.getBundle("data_options");
                    MediaSessionCompat.ensureClassLoader(bundle2);
                    this.f4494a.m5400a(data.getString("data_media_item_id"), C0487n.m2857a(data, "data_callback_token"), bundle2, new C1021o(message.replyTo));
                    break;
                case 4:
                    this.f4494a.m5405f(data.getString("data_media_item_id"), C0487n.m2857a(data, "data_callback_token"), new C1021o(message.replyTo));
                    break;
                case 5:
                    this.f4494a.m5403d(data.getString("data_media_item_id"), (ResultReceiver) data.getParcelable("data_result_receiver"), new C1021o(message.replyTo));
                    break;
                case 6:
                    Bundle bundle3 = data.getBundle("data_root_hints");
                    MediaSessionCompat.ensureClassLoader(bundle3);
                    this.f4494a.m5404e(new C1021o(message.replyTo), data.getString("data_package_name"), data.getInt("data_calling_pid"), data.getInt("data_calling_uid"), bundle3);
                    break;
                case 7:
                    this.f4494a.m5408i(new C1021o(message.replyTo));
                    break;
                case 8:
                    Bundle bundle4 = data.getBundle("data_search_extras");
                    MediaSessionCompat.ensureClassLoader(bundle4);
                    this.f4494a.m5406g(data.getString("data_search_query"), bundle4, (ResultReceiver) data.getParcelable("data_result_receiver"), new C1021o(message.replyTo));
                    break;
                case 9:
                    Bundle bundle5 = data.getBundle("data_custom_action_extras");
                    MediaSessionCompat.ensureClassLoader(bundle5);
                    this.f4494a.m5407h(data.getString("data_custom_action"), bundle5, (ResultReceiver) data.getParcelable("data_result_receiver"), new C1021o(message.replyTo));
                    break;
                default:
                    Log.w("MBServiceCompat", "Unhandled message: " + message + "\n  Service version: 2\n  Client version: " + message.arg1);
                    break;
            }
        }

        @Override // android.os.Handler
        public boolean sendMessageAtTime(Message message, long j6) {
            Bundle data = message.getData();
            data.setClassLoader(MediaBrowserCompat.class.getClassLoader());
            data.putInt("data_calling_uid", Binder.getCallingUid());
            data.putInt("data_calling_pid", Binder.getCallingPid());
            return super.sendMessageAtTime(message, j6);
        }
    }

    /* renamed from: a */
    void m5364a(String str, C1012f c1012f, IBinder iBinder, Bundle bundle) {
        List<C0618d<IBinder, Bundle>> list = c1012f.f4432g.get(str);
        if (list == null) {
            list = new ArrayList<>();
        }
        for (C0618d<IBinder, Bundle> c0618d : list) {
            if (iBinder == c0618d.f3333a && C1023a.m5413a(bundle, c0618d.f3334b)) {
                return;
            }
        }
        list.add(new C0618d<>(iBinder, bundle));
        c1012f.f4432g.put(str, list);
        m5376m(str, c1012f, bundle, null);
        this.f4412g = c1012f;
        m5373j(str, bundle);
        this.f4412g = null;
    }

    /* renamed from: b */
    List<MediaBrowserCompat.MediaItem> m5365b(List<MediaBrowserCompat.MediaItem> list, Bundle bundle) {
        if (list == null) {
            return null;
        }
        int i6 = bundle.getInt(MediaBrowserCompat.EXTRA_PAGE, -1);
        int i7 = bundle.getInt(MediaBrowserCompat.EXTRA_PAGE_SIZE, -1);
        if (i6 == -1 && i7 == -1) {
            return list;
        }
        int i8 = i7 * i6;
        int i9 = i8 + i7;
        if (i6 < 0 || i7 < 1 || i8 >= list.size()) {
            return Collections.emptyList();
        }
        if (i9 > list.size()) {
            i9 = list.size();
        }
        return list.subList(i8, i9);
    }

    /* renamed from: c */
    boolean m5366c(String str, int i6) {
        if (str == null) {
            return false;
        }
        for (String str2 : getPackageManager().getPackagesForUid(i6)) {
            if (str2.equals(str)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: d */
    public void m5367d(String str, Bundle bundle, C1018l<Bundle> c1018l) {
        c1018l.m5397e(null);
    }

    @Override // android.app.Service
    public void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }

    /* renamed from: e */
    public abstract C1011e m5368e(String str, int i6, Bundle bundle);

    /* renamed from: f */
    public abstract void m5369f(String str, C1018l<List<MediaBrowserCompat.MediaItem>> c1018l);

    /* renamed from: g */
    public void m5370g(String str, C1018l<List<MediaBrowserCompat.MediaItem>> c1018l, Bundle bundle) {
        c1018l.m5399g(1);
        m5369f(str, c1018l);
    }

    /* renamed from: h */
    public void m5371h(String str, C1018l<MediaBrowserCompat.MediaItem> c1018l) {
        c1018l.m5399g(2);
        c1018l.m5398f(null);
    }

    /* renamed from: i */
    public void m5372i(String str, Bundle bundle, C1018l<List<MediaBrowserCompat.MediaItem>> c1018l) {
        c1018l.m5399g(4);
        c1018l.m5398f(null);
    }

    /* renamed from: j */
    public void m5373j(String str, Bundle bundle) {
    }

    /* renamed from: k */
    public void m5374k(String str) {
    }

    /* renamed from: l */
    void m5375l(String str, Bundle bundle, C1012f c1012f, ResultReceiver resultReceiver) {
        C1010d c1010d = new C1010d(str, resultReceiver);
        this.f4412g = c1012f;
        m5367d(str, bundle, c1010d);
        this.f4412g = null;
        if (c1010d.m5396b()) {
            return;
        }
        throw new IllegalStateException("onCustomAction must call detach() or sendResult() or sendError() before returning for action=" + str + " extras=" + bundle);
    }

    /* renamed from: m */
    void m5376m(String str, C1012f c1012f, Bundle bundle, Bundle bundle2) {
        C1007a c1007a = new C1007a(str, c1012f, str, bundle, bundle2);
        this.f4412g = c1012f;
        if (bundle == null) {
            m5369f(str, c1007a);
        } else {
            m5370g(str, c1007a, bundle);
        }
        this.f4412g = null;
        if (c1007a.m5396b()) {
            return;
        }
        throw new IllegalStateException("onLoadChildren must call detach() or sendResult() before returning for package=" + c1012f.f4426a + " id=" + str);
    }

    /* renamed from: n */
    void m5377n(String str, C1012f c1012f, ResultReceiver resultReceiver) {
        C1008b c1008b = new C1008b(str, resultReceiver);
        this.f4412g = c1012f;
        m5371h(str, c1008b);
        this.f4412g = null;
        if (c1008b.m5396b()) {
            return;
        }
        throw new IllegalStateException("onLoadItem must call detach() or sendResult() before returning for id=" + str);
    }

    /* renamed from: o */
    void m5378o(String str, Bundle bundle, C1012f c1012f, ResultReceiver resultReceiver) {
        C1009c c1009c = new C1009c(str, resultReceiver);
        this.f4412g = c1012f;
        m5372i(str, bundle, c1009c);
        this.f4412g = null;
        if (c1009c.m5396b()) {
            return;
        }
        throw new IllegalStateException("onSearch must call detach() or sendResult() before returning for query=" + str);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.f4410c.mo5387d(intent);
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        int i6 = Build.VERSION.SDK_INT;
        this.f4410c = i6 >= 28 ? new C1017k() : i6 >= 26 ? new C1016j() : i6 >= 23 ? new C1015i() : new C1014h();
        this.f4410c.mo5386a();
    }

    /* renamed from: p */
    boolean m5379p(String str, C1012f c1012f, IBinder iBinder) {
        boolean z5 = false;
        try {
            if (iBinder == null) {
                return c1012f.f4432g.remove(str) != null;
            }
            List<C0618d<IBinder, Bundle>> list = c1012f.f4432g.get(str);
            if (list != null) {
                Iterator<C0618d<IBinder, Bundle>> it = list.iterator();
                while (it.hasNext()) {
                    if (iBinder == it.next().f3333a) {
                        it.remove();
                        z5 = true;
                    }
                }
                if (list.size() == 0) {
                    c1012f.f4432g.remove(str);
                }
            }
            return z5;
        } finally {
            this.f4412g = c1012f;
            m5374k(str);
            this.f4412g = null;
        }
    }
}
