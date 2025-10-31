package p061i3;

import com.google.gson.AbstractC1931p;
import com.google.gson.C1906d;
import com.google.gson.InterfaceC1905c;
import com.google.gson.InterfaceC1932q;
import com.google.gson.JsonSyntaxException;
import com.google.gson.internal.C$Gson$Types;
import com.google.gson.internal.C1918b;
import com.google.gson.internal.C1919c;
import com.google.gson.internal.C1922f;
import com.google.gson.internal.InterfaceC1921e;
import com.google.gson.stream.JsonToken;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p054h3.InterfaceC2508b;
import p054h3.InterfaceC2509c;
import p075k3.C2621a;
import p082l3.C2939a;
import p082l3.C2940b;

/* renamed from: i3.i */
/* loaded from: classes.dex */
public final class C2546i implements InterfaceC1932q {

    /* renamed from: c */
    private final C1918b f12023c;

    /* renamed from: f */
    private final InterfaceC1905c f12024f;

    /* renamed from: g */
    private final C1919c f12025g;

    /* renamed from: h */
    private final C2541d f12026h;

    /* renamed from: i3.i$a */
    class a extends c {

        /* renamed from: d */
        final /* synthetic */ Field f12027d;

        /* renamed from: e */
        final /* synthetic */ boolean f12028e;

        /* renamed from: f */
        final /* synthetic */ AbstractC1931p f12029f;

        /* renamed from: g */
        final /* synthetic */ C1906d f12030g;

        /* renamed from: h */
        final /* synthetic */ C2621a f12031h;

        /* renamed from: i */
        final /* synthetic */ boolean f12032i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, boolean z5, boolean z6, Field field, boolean z7, AbstractC1931p abstractC1931p, C1906d c1906d, C2621a c2621a, boolean z8) {
            super(str, z5, z6);
            this.f12027d = field;
            this.f12028e = z7;
            this.f12029f = abstractC1931p;
            this.f12030g = c1906d;
            this.f12031h = c2621a;
            this.f12032i = z8;
        }

        @Override // p061i3.C2546i.c
        /* renamed from: a */
        void mo13542a(C2939a c2939a, Object obj) {
            Object mo11028b = this.f12029f.mo11028b(c2939a);
            if (mo11028b == null && this.f12032i) {
                return;
            }
            this.f12027d.set(obj, mo11028b);
        }

        @Override // p061i3.C2546i.c
        /* renamed from: b */
        void mo13543b(C2940b c2940b, Object obj) {
            (this.f12028e ? this.f12029f : new C2550m(this.f12030g, this.f12029f, this.f12031h.m13922e())).mo11029d(c2940b, this.f12027d.get(obj));
        }

        @Override // p061i3.C2546i.c
        /* renamed from: c */
        public boolean mo13544c(Object obj) {
            return this.f12037b && this.f12027d.get(obj) != obj;
        }
    }

    /* renamed from: i3.i$b */
    public static final class b<T> extends AbstractC1931p<T> {

        /* renamed from: a */
        private final InterfaceC1921e<T> f12034a;

        /* renamed from: b */
        private final Map<String, c> f12035b;

        b(InterfaceC1921e<T> interfaceC1921e, Map<String, c> map) {
            this.f12034a = interfaceC1921e;
            this.f12035b = map;
        }

        @Override // com.google.gson.AbstractC1931p
        /* renamed from: b */
        public T mo11028b(C2939a c2939a) {
            if (c2939a.mo13510O() == JsonToken.NULL) {
                c2939a.mo13508K();
                return null;
            }
            T mo11094a = this.f12034a.mo11094a();
            try {
                c2939a.mo13514f();
                while (c2939a.mo13518u()) {
                    c cVar = this.f12035b.get(c2939a.mo13507I());
                    if (cVar != null && cVar.f12038c) {
                        cVar.mo13542a(c2939a, mo11094a);
                    }
                    c2939a.mo13511Y();
                }
                c2939a.mo13516p();
                return mo11094a;
            } catch (IllegalAccessException e6) {
                throw new AssertionError(e6);
            } catch (IllegalStateException e7) {
                throw new JsonSyntaxException(e7);
            }
        }

        @Override // com.google.gson.AbstractC1931p
        /* renamed from: d */
        public void mo11029d(C2940b c2940b, T t5) {
            if (t5 == null) {
                c2940b.mo13521D();
                return;
            }
            c2940b.mo13529h();
            try {
                for (c cVar : this.f12035b.values()) {
                    if (cVar.mo13544c(t5)) {
                        c2940b.mo13532y(cVar.f12036a);
                        cVar.mo13543b(c2940b, t5);
                    }
                }
                c2940b.mo13531p();
            } catch (IllegalAccessException e6) {
                throw new AssertionError(e6);
            }
        }
    }

    /* renamed from: i3.i$c */
    static abstract class c {

        /* renamed from: a */
        final String f12036a;

        /* renamed from: b */
        final boolean f12037b;

        /* renamed from: c */
        final boolean f12038c;

        protected c(String str, boolean z5, boolean z6) {
            this.f12036a = str;
            this.f12037b = z5;
            this.f12038c = z6;
        }

        /* renamed from: a */
        abstract void mo13542a(C2939a c2939a, Object obj);

        /* renamed from: b */
        abstract void mo13543b(C2940b c2940b, Object obj);

        /* renamed from: c */
        abstract boolean mo13544c(Object obj);
    }

    public C2546i(C1918b c1918b, InterfaceC1905c interfaceC1905c, C1919c c1919c, C2541d c2541d) {
        this.f12023c = c1918b;
        this.f12024f = interfaceC1905c;
        this.f12025g = c1919c;
        this.f12026h = c2541d;
    }

    /* renamed from: b */
    private c m13537b(C1906d c1906d, Field field, String str, C2621a<?> c2621a, boolean z5, boolean z6) {
        boolean m11108b = C1922f.m11108b(c2621a.m13921c());
        InterfaceC2508b interfaceC2508b = (InterfaceC2508b) field.getAnnotation(InterfaceC2508b.class);
        AbstractC1931p<?> m13497b = interfaceC2508b != null ? this.f12026h.m13497b(this.f12023c, c1906d, c2621a, interfaceC2508b) : null;
        boolean z7 = m13497b != null;
        if (m13497b == null) {
            m13497b = c1906d.m11017l(c2621a);
        }
        return new a(str, z5, z6, field, z7, m13497b, c1906d, c2621a, m11108b);
    }

    /* renamed from: d */
    static boolean m13538d(Field field, boolean z5, C1919c c1919c) {
        return (c1919c.m11103c(field.getType(), z5) || c1919c.m11104d(field, z5)) ? false : true;
    }

    /* renamed from: e */
    private Map<String, c> m13539e(C1906d c1906d, C2621a<?> c2621a, Class<?> cls) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (cls.isInterface()) {
            return linkedHashMap;
        }
        Type m13922e = c2621a.m13922e();
        C2621a<?> c2621a2 = c2621a;
        Class<?> cls2 = cls;
        while (cls2 != Object.class) {
            Field[] declaredFields = cls2.getDeclaredFields();
            int length = declaredFields.length;
            boolean z5 = false;
            int i6 = 0;
            while (i6 < length) {
                Field field = declaredFields[i6];
                boolean m13541c = m13541c(field, true);
                boolean m13541c2 = m13541c(field, z5);
                if (m13541c || m13541c2) {
                    field.setAccessible(true);
                    Type m11072p = C$Gson$Types.m11072p(c2621a2.m13922e(), cls2, field.getGenericType());
                    List<String> m13540f = m13540f(field);
                    int size = m13540f.size();
                    c cVar = null;
                    int i7 = 0;
                    while (i7 < size) {
                        String str = m13540f.get(i7);
                        boolean z6 = i7 != 0 ? false : m13541c;
                        int i8 = i7;
                        c cVar2 = cVar;
                        int i9 = size;
                        List<String> list = m13540f;
                        Field field2 = field;
                        cVar = cVar2 == null ? (c) linkedHashMap.put(str, m13537b(c1906d, field, str, C2621a.m13919b(m11072p), z6, m13541c2)) : cVar2;
                        i7 = i8 + 1;
                        m13541c = z6;
                        m13540f = list;
                        size = i9;
                        field = field2;
                    }
                    c cVar3 = cVar;
                    if (cVar3 != null) {
                        throw new IllegalArgumentException(m13922e + " declares multiple JSON fields named " + cVar3.f12036a);
                    }
                }
                i6++;
                z5 = false;
            }
            c2621a2 = C2621a.m13919b(C$Gson$Types.m11072p(c2621a2.m13922e(), cls2, cls2.getGenericSuperclass()));
            cls2 = c2621a2.m13921c();
        }
        return linkedHashMap;
    }

    /* renamed from: f */
    private List<String> m13540f(Field field) {
        InterfaceC2509c interfaceC2509c = (InterfaceC2509c) field.getAnnotation(InterfaceC2509c.class);
        if (interfaceC2509c == null) {
            return Collections.singletonList(this.f12024f.translateName(field));
        }
        String value = interfaceC2509c.value();
        String[] alternate = interfaceC2509c.alternate();
        if (alternate.length == 0) {
            return Collections.singletonList(value);
        }
        ArrayList arrayList = new ArrayList(alternate.length + 1);
        arrayList.add(value);
        for (String str : alternate) {
            arrayList.add(str);
        }
        return arrayList;
    }

    @Override // com.google.gson.InterfaceC1932q
    /* renamed from: a */
    public <T> AbstractC1931p<T> mo11101a(C1906d c1906d, C2621a<T> c2621a) {
        Class<? super T> m13921c = c2621a.m13921c();
        if (Object.class.isAssignableFrom(m13921c)) {
            return new b(this.f12023c.m11093a(c2621a), m13539e(c1906d, c2621a, m13921c));
        }
        return null;
    }

    /* renamed from: c */
    public boolean m13541c(Field field, boolean z5) {
        return m13538d(field, z5, this.f12025g);
    }
}
