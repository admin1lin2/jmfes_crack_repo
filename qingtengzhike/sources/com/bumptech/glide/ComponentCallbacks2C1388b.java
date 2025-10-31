package com.bumptech.glide;

import android.content.ComponentCallbacks2;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import com.bumptech.glide.C1389c;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.C1407k;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.bumptech.glide.load.engine.C1426i;
import com.bumptech.glide.load.resource.bitmap.C1457a;
import com.bumptech.glide.load.resource.bitmap.C1458a0;
import com.bumptech.glide.load.resource.bitmap.C1459b;
import com.bumptech.glide.load.resource.bitmap.C1461c;
import com.bumptech.glide.load.resource.bitmap.C1465g;
import com.bumptech.glide.load.resource.bitmap.C1467i;
import com.bumptech.glide.load.resource.bitmap.C1473o;
import com.bumptech.glide.load.resource.bitmap.C1476r;
import com.bumptech.glide.load.resource.bitmap.C1479u;
import com.bumptech.glide.load.resource.bitmap.C1481w;
import com.bumptech.glide.load.resource.bitmap.C1482x;
import com.bumptech.glide.load.resource.bitmap.C1483y;
import com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser;
import com.bumptech.glide.load.resource.bitmap.VideoDecoder;
import com.bumptech.glide.manager.C1493h;
import com.bumptech.glide.request.C1499e;
import com.bumptech.glide.request.InterfaceC1498d;
import java.io.File;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p038f1.InterfaceC2434a;
import p045g1.InterfaceC2471e;
import p059i1.InterfaceC2522b;
import p059i1.InterfaceC2524d;
import p066j1.InterfaceC2598h;
import p080l1.C2911a;
import p080l1.C2912b;
import p080l1.C2913c;
import p080l1.C2914d;
import p080l1.C2915e;
import p080l1.C2916f;
import p080l1.C2917g;
import p080l1.C2921k;
import p080l1.C2929s;
import p080l1.C2930t;
import p080l1.C2931u;
import p080l1.C2932v;
import p080l1.C2933w;
import p080l1.C2934x;
import p087m1.C2960a;
import p087m1.C2961b;
import p087m1.C2962c;
import p087m1.C2963d;
import p087m1.C2966g;
import p101o1.C3055a;
import p108p1.C3260d;
import p108p1.C3261e;
import p115q1.C3281a;
import p121r1.C3291a;
import p121r1.C3293c;
import p121r1.C3294d;
import p121r1.C3298h;
import p121r1.C3300j;
import p127s1.C3315a;
import p127s1.C3316b;
import p127s1.C3317c;
import p127s1.C3318d;
import p133t1.InterfaceC3354b;
import p139u1.C3376d;
import p139u1.InterfaceC3374b;
import p151w1.C3453b;
import p151w1.InterfaceC3455d;
import p169z1.C3505j;
import p169z1.C3506k;

/* renamed from: com.bumptech.glide.b */
/* loaded from: classes.dex */
public class ComponentCallbacks2C1388b implements ComponentCallbacks2 {

    /* renamed from: p */
    private static volatile ComponentCallbacks2C1388b f6182p;

    /* renamed from: q */
    private static volatile boolean f6183q;

    /* renamed from: c */
    private final C1426i f6184c;

    /* renamed from: f */
    private final InterfaceC2524d f6185f;

    /* renamed from: g */
    private final InterfaceC2598h f6186g;

    /* renamed from: h */
    private final C1390d f6187h;

    /* renamed from: i */
    private final Registry f6188i;

    /* renamed from: j */
    private final InterfaceC2522b f6189j;

    /* renamed from: k */
    private final C1493h f6190k;

    /* renamed from: l */
    private final InterfaceC3354b f6191l;

    /* renamed from: n */
    private final a f6193n;

    /* renamed from: m */
    private final List<ComponentCallbacks2C1393g> f6192m = new ArrayList();

    /* renamed from: o */
    private MemoryCategory f6194o = MemoryCategory.NORMAL;

    /* renamed from: com.bumptech.glide.b$a */
    public interface a {
        C1499e build();
    }

    ComponentCallbacks2C1388b(Context context, C1426i c1426i, InterfaceC2598h interfaceC2598h, InterfaceC2524d interfaceC2524d, InterfaceC2522b interfaceC2522b, C1493h c1493h, InterfaceC3354b interfaceC3354b, int i6, a aVar, Map<Class<?>, AbstractC1394h<?, ?>> map, List<InterfaceC1498d<Object>> list, C1391e c1391e) {
        InterfaceC2471e c1465g;
        InterfaceC2471e c1483y;
        Registry registry;
        this.f6184c = c1426i;
        this.f6185f = interfaceC2524d;
        this.f6189j = interfaceC2522b;
        this.f6186g = interfaceC2598h;
        this.f6190k = c1493h;
        this.f6191l = interfaceC3354b;
        this.f6193n = aVar;
        Resources resources = context.getResources();
        Registry registry2 = new Registry();
        this.f6188i = registry2;
        registry2.m7642o(new DefaultImageHeaderParser());
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 27) {
            registry2.m7642o(new C1476r());
        }
        List<ImageHeaderParser> m7634g = registry2.m7634g();
        C3291a c3291a = new C3291a(context, m7634g, interfaceC2524d, interfaceC2522b);
        InterfaceC2471e<ParcelFileDescriptor, Bitmap> m7955h = VideoDecoder.m7955h(interfaceC2524d);
        C1473o c1473o = new C1473o(registry2.m7634g(), resources.getDisplayMetrics(), interfaceC2524d, interfaceC2522b);
        if (!c1391e.m7676a(C1389c.b.class) || i7 < 28) {
            c1465g = new C1465g(c1473o);
            c1483y = new C1483y(c1473o, interfaceC2522b);
        } else {
            c1483y = new C1479u();
            c1465g = new C1467i();
        }
        C3260d c3260d = new C3260d(context);
        C2929s.c cVar = new C2929s.c(resources);
        C2929s.d dVar = new C2929s.d(resources);
        C2929s.b bVar = new C2929s.b(resources);
        C2929s.a aVar2 = new C2929s.a(resources);
        C1461c c1461c = new C1461c(interfaceC2522b);
        C3315a c3315a = new C3315a();
        C3318d c3318d = new C3318d();
        ContentResolver contentResolver = context.getContentResolver();
        registry2.m7629a(ByteBuffer.class, new C2913c()).m7629a(InputStream.class, new C2930t(interfaceC2522b)).m7633e("Bitmap", ByteBuffer.class, Bitmap.class, c1465g).m7633e("Bitmap", InputStream.class, Bitmap.class, c1483y);
        if (ParcelFileDescriptorRewinder.m7727c()) {
            registry2.m7633e("Bitmap", ParcelFileDescriptor.class, Bitmap.class, new C1481w(c1473o));
        }
        registry2.m7633e("Bitmap", ParcelFileDescriptor.class, Bitmap.class, m7955h).m7633e("Bitmap", AssetFileDescriptor.class, Bitmap.class, VideoDecoder.m7950c(interfaceC2524d)).m7632d(Bitmap.class, Bitmap.class, C2932v.a.m15045b()).m7633e("Bitmap", Bitmap.class, Bitmap.class, new C1458a0()).m7630b(Bitmap.class, c1461c).m7633e("BitmapDrawable", ByteBuffer.class, BitmapDrawable.class, new C1457a(resources, c1465g)).m7633e("BitmapDrawable", InputStream.class, BitmapDrawable.class, new C1457a(resources, c1483y)).m7633e("BitmapDrawable", ParcelFileDescriptor.class, BitmapDrawable.class, new C1457a(resources, m7955h)).m7630b(BitmapDrawable.class, new C1459b(interfaceC2524d, c1461c)).m7633e("Gif", InputStream.class, C3293c.class, new C3300j(m7634g, c3291a, interfaceC2522b)).m7633e("Gif", ByteBuffer.class, C3293c.class, c3291a).m7630b(C3293c.class, new C3294d()).m7632d(InterfaceC2434a.class, InterfaceC2434a.class, C2932v.a.m15045b()).m7633e("Bitmap", InterfaceC2434a.class, Bitmap.class, new C3298h(interfaceC2524d)).m7631c(Uri.class, Drawable.class, c3260d).m7631c(Uri.class, Bitmap.class, new C1482x(c3260d, interfaceC2524d)).m7643p(new C3055a.a()).m7632d(File.class, ByteBuffer.class, new C2914d.b()).m7632d(File.class, InputStream.class, new C2916f.e()).m7631c(File.class, File.class, new C3281a()).m7632d(File.class, ParcelFileDescriptor.class, new C2916f.b()).m7632d(File.class, File.class, C2932v.a.m15045b()).m7643p(new C1407k.a(interfaceC2522b));
        if (ParcelFileDescriptorRewinder.m7727c()) {
            registry = registry2;
            registry.m7643p(new ParcelFileDescriptorRewinder.C1396a());
        } else {
            registry = registry2;
        }
        Class cls = Integer.TYPE;
        registry.m7632d(cls, InputStream.class, cVar).m7632d(cls, ParcelFileDescriptor.class, bVar).m7632d(Integer.class, InputStream.class, cVar).m7632d(Integer.class, ParcelFileDescriptor.class, bVar).m7632d(Integer.class, Uri.class, dVar).m7632d(cls, AssetFileDescriptor.class, aVar2).m7632d(Integer.class, AssetFileDescriptor.class, aVar2).m7632d(cls, Uri.class, dVar).m7632d(String.class, InputStream.class, new C2915e.c()).m7632d(Uri.class, InputStream.class, new C2915e.c()).m7632d(String.class, InputStream.class, new C2931u.c()).m7632d(String.class, ParcelFileDescriptor.class, new C2931u.b()).m7632d(String.class, AssetFileDescriptor.class, new C2931u.a()).m7632d(Uri.class, InputStream.class, new C2911a.c(context.getAssets())).m7632d(Uri.class, ParcelFileDescriptor.class, new C2911a.b(context.getAssets())).m7632d(Uri.class, InputStream.class, new C2961b.a(context)).m7632d(Uri.class, InputStream.class, new C2962c.a(context));
        if (i7 >= 29) {
            registry.m7632d(Uri.class, InputStream.class, new C2963d.c(context));
            registry.m7632d(Uri.class, ParcelFileDescriptor.class, new C2963d.b(context));
        }
        registry.m7632d(Uri.class, InputStream.class, new C2933w.d(contentResolver)).m7632d(Uri.class, ParcelFileDescriptor.class, new C2933w.b(contentResolver)).m7632d(Uri.class, AssetFileDescriptor.class, new C2933w.a(contentResolver)).m7632d(Uri.class, InputStream.class, new C2934x.a()).m7632d(URL.class, InputStream.class, new C2966g.a()).m7632d(Uri.class, File.class, new C2921k.a(context)).m7632d(C2917g.class, InputStream.class, new C2960a.a()).m7632d(byte[].class, ByteBuffer.class, new C2912b.a()).m7632d(byte[].class, InputStream.class, new C2912b.d()).m7632d(Uri.class, Uri.class, C2932v.a.m15045b()).m7632d(Drawable.class, Drawable.class, C2932v.a.m15045b()).m7631c(Drawable.class, Drawable.class, new C3261e()).m7644q(Bitmap.class, BitmapDrawable.class, new C3316b(resources)).m7644q(Bitmap.class, byte[].class, c3315a).m7644q(Drawable.class, byte[].class, new C3317c(interfaceC2524d, c3315a, c3318d)).m7644q(C3293c.class, byte[].class, c3318d);
        if (i7 >= 23) {
            InterfaceC2471e<ByteBuffer, Bitmap> m7951d = VideoDecoder.m7951d(interfaceC2524d);
            registry.m7631c(ByteBuffer.class, Bitmap.class, m7951d);
            registry.m7631c(ByteBuffer.class, BitmapDrawable.class, new C1457a(resources, m7951d));
        }
        this.f6187h = new C1390d(context, interfaceC2522b, registry, new C3453b(), aVar, map, list, c1426i, c1391e, i6);
    }

    /* renamed from: a */
    private static void m7646a(Context context, GeneratedAppGlideModule generatedAppGlideModule) {
        if (f6183q) {
            throw new IllegalStateException("You cannot call Glide.get() in registerComponents(), use the provided Glide instance instead");
        }
        f6183q = true;
        m7650m(context, generatedAppGlideModule);
        f6183q = false;
    }

    /* renamed from: c */
    public static ComponentCallbacks2C1388b m7647c(Context context) {
        if (f6182p == null) {
            GeneratedAppGlideModule m7648d = m7648d(context.getApplicationContext());
            synchronized (ComponentCallbacks2C1388b.class) {
                if (f6182p == null) {
                    m7646a(context, m7648d);
                }
            }
        }
        return f6182p;
    }

    /* renamed from: d */
    private static GeneratedAppGlideModule m7648d(Context context) {
        try {
            return (GeneratedAppGlideModule) Class.forName("com.bumptech.glide.GeneratedAppGlideModuleImpl").getDeclaredConstructor(Context.class).newInstance(context.getApplicationContext());
        } catch (ClassNotFoundException unused) {
            if (Log.isLoggable("Glide", 5)) {
                Log.w("Glide", "Failed to find GeneratedAppGlideModule. You should include an annotationProcessor compile dependency on com.github.bumptech.glide:compiler in your application and a @GlideModule annotated AppGlideModule implementation or LibraryGlideModules will be silently ignored");
            }
            return null;
        } catch (IllegalAccessException e6) {
            e = e6;
            m7652q(e);
            return null;
        } catch (InstantiationException e7) {
            e = e7;
            m7652q(e);
            return null;
        } catch (NoSuchMethodException e8) {
            e = e8;
            m7652q(e);
            return null;
        } catch (InvocationTargetException e9) {
            e = e9;
            m7652q(e);
            return null;
        }
    }

    /* renamed from: l */
    private static C1493h m7649l(Context context) {
        C3505j.m17338e(context, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        return m7647c(context).m7661k();
    }

    /* renamed from: m */
    private static void m7650m(Context context, GeneratedAppGlideModule generatedAppGlideModule) {
        m7651n(context, new C1389c(), generatedAppGlideModule);
    }

    /* renamed from: n */
    private static void m7651n(Context context, C1389c c1389c, GeneratedAppGlideModule generatedAppGlideModule) {
        Context applicationContext = context.getApplicationContext();
        List<InterfaceC3374b> emptyList = Collections.emptyList();
        if (generatedAppGlideModule == null || generatedAppGlideModule.m16886c()) {
            emptyList = new C3376d(applicationContext).m16892a();
        }
        if (generatedAppGlideModule != null && !generatedAppGlideModule.m7626d().isEmpty()) {
            Set<Class<?>> m7626d = generatedAppGlideModule.m7626d();
            Iterator<InterfaceC3374b> it = emptyList.iterator();
            while (it.hasNext()) {
                InterfaceC3374b next = it.next();
                if (m7626d.contains(next.getClass())) {
                    if (Log.isLoggable("Glide", 3)) {
                        Log.d("Glide", "AppGlideModule excludes manifest GlideModule: " + next);
                    }
                    it.remove();
                }
            }
        }
        if (Log.isLoggable("Glide", 3)) {
            Iterator<InterfaceC3374b> it2 = emptyList.iterator();
            while (it2.hasNext()) {
                Log.d("Glide", "Discovered GlideModule from manifest: " + it2.next().getClass());
            }
        }
        c1389c.m7667b(generatedAppGlideModule != null ? generatedAppGlideModule.m7627e() : null);
        Iterator<InterfaceC3374b> it3 = emptyList.iterator();
        while (it3.hasNext()) {
            it3.next().m16887a(applicationContext, c1389c);
        }
        if (generatedAppGlideModule != null) {
            generatedAppGlideModule.m16885b(applicationContext, c1389c);
        }
        ComponentCallbacks2C1388b m7666a = c1389c.m7666a(applicationContext);
        for (InterfaceC3374b interfaceC3374b : emptyList) {
            try {
                interfaceC3374b.m16888b(applicationContext, m7666a, m7666a.f6188i);
            } catch (AbstractMethodError e6) {
                throw new IllegalStateException("Attempting to register a Glide v3 module. If you see this, you or one of your dependencies may be including Glide v3 even though you're using Glide v4. You'll need to find and remove (or update) the offending dependency. The v3 module name is: " + interfaceC3374b.getClass().getName(), e6);
            }
        }
        if (generatedAppGlideModule != null) {
            generatedAppGlideModule.m16889a(applicationContext, m7666a, m7666a.f6188i);
        }
        applicationContext.registerComponentCallbacks(m7666a);
        f6182p = m7666a;
    }

    /* renamed from: q */
    private static void m7652q(Exception exc) {
        throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", exc);
    }

    /* renamed from: t */
    public static ComponentCallbacks2C1393g m7653t(Context context) {
        return m7649l(context).m8083f(context);
    }

    /* renamed from: b */
    public void m7654b() {
        C3506k.m17339a();
        this.f6186g.m13788b();
        this.f6185f.mo13424b();
        this.f6189j.mo13417b();
    }

    /* renamed from: e */
    public InterfaceC2522b m7655e() {
        return this.f6189j;
    }

    /* renamed from: f */
    public InterfaceC2524d m7656f() {
        return this.f6185f;
    }

    /* renamed from: g */
    InterfaceC3354b m7657g() {
        return this.f6191l;
    }

    /* renamed from: h */
    public Context m7658h() {
        return this.f6187h.getBaseContext();
    }

    /* renamed from: i */
    C1390d m7659i() {
        return this.f6187h;
    }

    /* renamed from: j */
    public Registry m7660j() {
        return this.f6188i;
    }

    /* renamed from: k */
    public C1493h m7661k() {
        return this.f6190k;
    }

    /* renamed from: o */
    void m7662o(ComponentCallbacks2C1393g componentCallbacks2C1393g) {
        synchronized (this.f6192m) {
            if (this.f6192m.contains(componentCallbacks2C1393g)) {
                throw new IllegalStateException("Cannot register already registered manager");
            }
            this.f6192m.add(componentCallbacks2C1393g);
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        m7654b();
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i6) {
        m7664r(i6);
    }

    /* renamed from: p */
    boolean m7663p(InterfaceC3455d<?> interfaceC3455d) {
        synchronized (this.f6192m) {
            Iterator<ComponentCallbacks2C1393g> it = this.f6192m.iterator();
            while (it.hasNext()) {
                if (it.next().m7711w(interfaceC3455d)) {
                    return true;
                }
            }
            return false;
        }
    }

    /* renamed from: r */
    public void m7664r(int i6) {
        C3506k.m17339a();
        synchronized (this.f6192m) {
            Iterator<ComponentCallbacks2C1393g> it = this.f6192m.iterator();
            while (it.hasNext()) {
                it.next().onTrimMemory(i6);
            }
        }
        this.f6186g.mo13780a(i6);
        this.f6185f.mo13423a(i6);
        this.f6189j.mo13416a(i6);
    }

    /* renamed from: s */
    void m7665s(ComponentCallbacks2C1393g componentCallbacks2C1393g) {
        synchronized (this.f6192m) {
            if (!this.f6192m.contains(componentCallbacks2C1393g)) {
                throw new IllegalStateException("Cannot unregister not yet registered manager");
            }
            this.f6192m.remove(componentCallbacks2C1393g);
        }
    }
}
