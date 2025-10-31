package com.bumptech.glide;

import androidx.core.util.InterfaceC0619e;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.C1402f;
import com.bumptech.glide.load.data.InterfaceC1401e;
import com.bumptech.glide.load.engine.C1424g;
import com.bumptech.glide.load.engine.C1434q;
import com.bumptech.glide.load.engine.InterfaceC1436s;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p003a2.C0008a;
import p045g1.InterfaceC2467a;
import p045g1.InterfaceC2471e;
import p045g1.InterfaceC2472f;
import p080l1.C2926p;
import p080l1.InterfaceC2924n;
import p080l1.InterfaceC2925o;
import p127s1.C3320f;
import p127s1.InterfaceC3319e;
import p145v1.C3427a;
import p145v1.C3428b;
import p145v1.C3429c;
import p145v1.C3430d;
import p145v1.C3431e;
import p145v1.C3432f;

/* loaded from: classes.dex */
public class Registry {

    /* renamed from: a */
    private final C2926p f6172a;

    /* renamed from: b */
    private final C3427a f6173b;

    /* renamed from: c */
    private final C3431e f6174c;

    /* renamed from: d */
    private final C3432f f6175d;

    /* renamed from: e */
    private final C1402f f6176e;

    /* renamed from: f */
    private final C3320f f6177f;

    /* renamed from: g */
    private final C3428b f6178g;

    /* renamed from: h */
    private final C3430d f6179h = new C3430d();

    /* renamed from: i */
    private final C3429c f6180i = new C3429c();

    /* renamed from: j */
    private final InterfaceC0619e<List<Throwable>> f6181j;

    public static class MissingComponentException extends RuntimeException {
        public MissingComponentException(String str) {
            super(str);
        }
    }

    public static final class NoImageHeaderParserException extends MissingComponentException {
        public NoImageHeaderParserException() {
            super("Failed to find image header parser.");
        }
    }

    public static class NoModelLoaderAvailableException extends MissingComponentException {
        public NoModelLoaderAvailableException(Class<?> cls, Class<?> cls2) {
            super("Failed to find any ModelLoaders for model: " + cls + " and data: " + cls2);
        }

        public NoModelLoaderAvailableException(Object obj) {
            super("Failed to find any ModelLoaders registered for model class: " + obj.getClass());
        }

        public <M> NoModelLoaderAvailableException(M m6, List<InterfaceC2924n<M, ?>> list) {
            super("Found ModelLoaders for model class: " + list + ", but none that handle this specific model instance: " + m6);
        }
    }

    public static class NoResultEncoderAvailableException extends MissingComponentException {
        public NoResultEncoderAvailableException(Class<?> cls) {
            super("Failed to find result encoder for resource class: " + cls + ", you may need to consider registering a new Encoder for the requested type or DiskCacheStrategy.DATA/DiskCacheStrategy.NONE if caching your transformed resource is unnecessary.");
        }
    }

    public static class NoSourceEncoderAvailableException extends MissingComponentException {
        public NoSourceEncoderAvailableException(Class<?> cls) {
            super("Failed to find source encoder for data class: " + cls);
        }
    }

    public Registry() {
        InterfaceC0619e<List<Throwable>> m74e = C0008a.m74e();
        this.f6181j = m74e;
        this.f6172a = new C2926p(m74e);
        this.f6173b = new C3427a();
        this.f6174c = new C3431e();
        this.f6175d = new C3432f();
        this.f6176e = new C1402f();
        this.f6177f = new C3320f();
        this.f6178g = new C3428b();
        m7645r(Arrays.asList("Gif", "Bitmap", "BitmapDrawable"));
    }

    /* renamed from: f */
    private <Data, TResource, Transcode> List<C1424g<Data, TResource, Transcode>> m7628f(Class<Data> cls, Class<TResource> cls2, Class<Transcode> cls3) {
        ArrayList arrayList = new ArrayList();
        for (Class cls4 : this.f6174c.m16993d(cls, cls2)) {
            for (Class cls5 : this.f6177f.m16662b(cls4, cls3)) {
                arrayList.add(new C1424g(cls, cls4, cls5, this.f6174c.m16992b(cls, cls4), this.f6177f.m16661a(cls4, cls5), this.f6181j));
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public <Data> Registry m7629a(Class<Data> cls, InterfaceC2467a<Data> interfaceC2467a) {
        this.f6173b.m16979a(cls, interfaceC2467a);
        return this;
    }

    /* renamed from: b */
    public <TResource> Registry m7630b(Class<TResource> cls, InterfaceC2472f<TResource> interfaceC2472f) {
        this.f6175d.m16996a(cls, interfaceC2472f);
        return this;
    }

    /* renamed from: c */
    public <Data, TResource> Registry m7631c(Class<Data> cls, Class<TResource> cls2, InterfaceC2471e<Data, TResource> interfaceC2471e) {
        m7633e("legacy_append", cls, cls2, interfaceC2471e);
        return this;
    }

    /* renamed from: d */
    public <Model, Data> Registry m7632d(Class<Model> cls, Class<Data> cls2, InterfaceC2925o<Model, Data> interfaceC2925o) {
        this.f6172a.m15019a(cls, cls2, interfaceC2925o);
        return this;
    }

    /* renamed from: e */
    public <Data, TResource> Registry m7633e(String str, Class<Data> cls, Class<TResource> cls2, InterfaceC2471e<Data, TResource> interfaceC2471e) {
        this.f6174c.m16991a(str, interfaceC2471e, cls, cls2);
        return this;
    }

    /* renamed from: g */
    public List<ImageHeaderParser> m7634g() {
        List<ImageHeaderParser> m16983b = this.f6178g.m16983b();
        if (m16983b.isEmpty()) {
            throw new NoImageHeaderParserException();
        }
        return m16983b;
    }

    /* renamed from: h */
    public <Data, TResource, Transcode> C1434q<Data, TResource, Transcode> m7635h(Class<Data> cls, Class<TResource> cls2, Class<Transcode> cls3) {
        C1434q<Data, TResource, Transcode> m16985a = this.f6180i.m16985a(cls, cls2, cls3);
        if (this.f6180i.m16986c(m16985a)) {
            return null;
        }
        if (m16985a == null) {
            List<C1424g<Data, TResource, Transcode>> m7628f = m7628f(cls, cls2, cls3);
            m16985a = m7628f.isEmpty() ? null : new C1434q<>(cls, cls2, cls3, m7628f, this.f6181j);
            this.f6180i.m16987d(cls, cls2, cls3, m16985a);
        }
        return m16985a;
    }

    /* renamed from: i */
    public <Model> List<InterfaceC2924n<Model, ?>> m7636i(Model model) {
        return this.f6172a.m15021d(model);
    }

    /* renamed from: j */
    public <Model, TResource, Transcode> List<Class<?>> m7637j(Class<Model> cls, Class<TResource> cls2, Class<Transcode> cls3) {
        List<Class<?>> m16988a = this.f6179h.m16988a(cls, cls2, cls3);
        if (m16988a == null) {
            m16988a = new ArrayList<>();
            Iterator<Class<?>> it = this.f6172a.m15020c(cls).iterator();
            while (it.hasNext()) {
                for (Class<?> cls4 : this.f6174c.m16993d(it.next(), cls2)) {
                    if (!this.f6177f.m16662b(cls4, cls3).isEmpty() && !m16988a.contains(cls4)) {
                        m16988a.add(cls4);
                    }
                }
            }
            this.f6179h.m16989b(cls, cls2, cls3, Collections.unmodifiableList(m16988a));
        }
        return m16988a;
    }

    /* renamed from: k */
    public <X> InterfaceC2472f<X> m7638k(InterfaceC1436s<X> interfaceC1436s) {
        InterfaceC2472f<X> m16997b = this.f6175d.m16997b(interfaceC1436s.mo7904e());
        if (m16997b != null) {
            return m16997b;
        }
        throw new NoResultEncoderAvailableException(interfaceC1436s.mo7904e());
    }

    /* renamed from: l */
    public <X> InterfaceC1401e<X> m7639l(X x5) {
        return this.f6176e.m7749a(x5);
    }

    /* renamed from: m */
    public <X> InterfaceC2467a<X> m7640m(X x5) {
        InterfaceC2467a<X> m16980b = this.f6173b.m16980b(x5.getClass());
        if (m16980b != null) {
            return m16980b;
        }
        throw new NoSourceEncoderAvailableException(x5.getClass());
    }

    /* renamed from: n */
    public boolean m7641n(InterfaceC1436s<?> interfaceC1436s) {
        return this.f6175d.m16997b(interfaceC1436s.mo7904e()) != null;
    }

    /* renamed from: o */
    public Registry m7642o(ImageHeaderParser imageHeaderParser) {
        this.f6178g.m16982a(imageHeaderParser);
        return this;
    }

    /* renamed from: p */
    public Registry m7643p(InterfaceC1401e.a<?> aVar) {
        this.f6176e.m7750b(aVar);
        return this;
    }

    /* renamed from: q */
    public <TResource, Transcode> Registry m7644q(Class<TResource> cls, Class<Transcode> cls2, InterfaceC3319e<TResource, Transcode> interfaceC3319e) {
        this.f6177f.m16663c(cls, cls2, interfaceC3319e);
        return this;
    }

    /* renamed from: r */
    public final Registry m7645r(List<String> list) {
        ArrayList arrayList = new ArrayList(list.size());
        arrayList.add("legacy_prepend_all");
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        arrayList.add("legacy_append");
        this.f6174c.m16994e(arrayList);
        return this;
    }
}
