package androidx.versionedparcelable;

import android.os.Parcelable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p071k.C2607a;
import p138u0.InterfaceC3372a;

/* renamed from: androidx.versionedparcelable.a */
/* loaded from: classes.dex */
public abstract class AbstractC1247a {

    /* renamed from: a */
    protected final C2607a<String, Method> f5719a;

    /* renamed from: b */
    protected final C2607a<String, Method> f5720b;

    /* renamed from: c */
    protected final C2607a<String, Class> f5721c;

    public AbstractC1247a(C2607a<String, Method> c2607a, C2607a<String, Method> c2607a2, C2607a<String, Class> c2607a3) {
        this.f5719a = c2607a;
        this.f5720b = c2607a2;
        this.f5721c = c2607a3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: N */
    private void m7106N(InterfaceC3372a interfaceC3372a) {
        try {
            mo7118I(m7107c(interfaceC3372a.getClass()).getName());
        } catch (ClassNotFoundException e6) {
            throw new RuntimeException(interfaceC3372a.getClass().getSimpleName() + " does not have a Parcelizer", e6);
        }
    }

    /* renamed from: c */
    private Class m7107c(Class<? extends InterfaceC3372a> cls) {
        Class cls2 = this.f5721c.get(cls.getName());
        if (cls2 != null) {
            return cls2;
        }
        Class<?> cls3 = Class.forName(String.format("%s.%sParcelizer", cls.getPackage().getName(), cls.getSimpleName()), false, cls.getClassLoader());
        this.f5721c.put(cls.getName(), cls3);
        return cls3;
    }

    /* renamed from: d */
    private Method m7108d(String str) {
        Method method = this.f5719a.get(str);
        if (method != null) {
            return method;
        }
        System.currentTimeMillis();
        Method declaredMethod = Class.forName(str, true, AbstractC1247a.class.getClassLoader()).getDeclaredMethod("read", AbstractC1247a.class);
        this.f5719a.put(str, declaredMethod);
        return declaredMethod;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: e */
    private Method m7109e(Class cls) {
        Method method = this.f5720b.get(cls.getName());
        if (method != null) {
            return method;
        }
        Class m7107c = m7107c(cls);
        System.currentTimeMillis();
        Method declaredMethod = m7107c.getDeclaredMethod("write", cls, AbstractC1247a.class);
        this.f5720b.put(cls.getName(), declaredMethod);
        return declaredMethod;
    }

    /* renamed from: A */
    protected abstract void mo7110A(byte[] bArr);

    /* renamed from: B */
    public void m7111B(byte[] bArr, int i6) {
        mo7142w(i6);
        mo7110A(bArr);
    }

    /* renamed from: C */
    protected abstract void mo7112C(CharSequence charSequence);

    /* renamed from: D */
    public void m7113D(CharSequence charSequence, int i6) {
        mo7142w(i6);
        mo7112C(charSequence);
    }

    /* renamed from: E */
    protected abstract void mo7114E(int i6);

    /* renamed from: F */
    public void m7115F(int i6, int i7) {
        mo7142w(i7);
        mo7114E(i6);
    }

    /* renamed from: G */
    protected abstract void mo7116G(Parcelable parcelable);

    /* renamed from: H */
    public void m7117H(Parcelable parcelable, int i6) {
        mo7142w(i6);
        mo7116G(parcelable);
    }

    /* renamed from: I */
    protected abstract void mo7118I(String str);

    /* renamed from: J */
    public void m7119J(String str, int i6) {
        mo7142w(i6);
        mo7118I(str);
    }

    /* renamed from: K */
    protected <T extends InterfaceC3372a> void m7120K(T t5, AbstractC1247a abstractC1247a) {
        try {
            m7109e(t5.getClass()).invoke(null, t5, abstractC1247a);
        } catch (ClassNotFoundException e6) {
            throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e6);
        } catch (IllegalAccessException e7) {
            throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e7);
        } catch (NoSuchMethodException e8) {
            throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e8);
        } catch (InvocationTargetException e9) {
            if (!(e9.getCause() instanceof RuntimeException)) {
                throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e9);
            }
            throw ((RuntimeException) e9.getCause());
        }
    }

    /* renamed from: L */
    protected void m7121L(InterfaceC3372a interfaceC3372a) {
        if (interfaceC3372a == null) {
            mo7118I(null);
            return;
        }
        m7106N(interfaceC3372a);
        AbstractC1247a mo7124b = mo7124b();
        m7120K(interfaceC3372a, mo7124b);
        mo7124b.mo7123a();
    }

    /* renamed from: M */
    public void m7122M(InterfaceC3372a interfaceC3372a, int i6) {
        mo7142w(i6);
        m7121L(interfaceC3372a);
    }

    /* renamed from: a */
    protected abstract void mo7123a();

    /* renamed from: b */
    protected abstract AbstractC1247a mo7124b();

    /* renamed from: f */
    public boolean m7125f() {
        return false;
    }

    /* renamed from: g */
    protected abstract boolean mo7126g();

    /* renamed from: h */
    public boolean m7127h(boolean z5, int i6) {
        return !mo7132m(i6) ? z5 : mo7126g();
    }

    /* renamed from: i */
    protected abstract byte[] mo7128i();

    /* renamed from: j */
    public byte[] m7129j(byte[] bArr, int i6) {
        return !mo7132m(i6) ? bArr : mo7128i();
    }

    /* renamed from: k */
    protected abstract CharSequence mo7130k();

    /* renamed from: l */
    public CharSequence m7131l(CharSequence charSequence, int i6) {
        return !mo7132m(i6) ? charSequence : mo7130k();
    }

    /* renamed from: m */
    protected abstract boolean mo7132m(int i6);

    /* renamed from: n */
    protected <T extends InterfaceC3372a> T m7133n(String str, AbstractC1247a abstractC1247a) {
        try {
            return (T) m7108d(str).invoke(null, abstractC1247a);
        } catch (ClassNotFoundException e6) {
            throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e6);
        } catch (IllegalAccessException e7) {
            throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e7);
        } catch (NoSuchMethodException e8) {
            throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e8);
        } catch (InvocationTargetException e9) {
            if (e9.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e9.getCause());
            }
            throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e9);
        }
    }

    /* renamed from: o */
    protected abstract int mo7134o();

    /* renamed from: p */
    public int m7135p(int i6, int i7) {
        return !mo7132m(i7) ? i6 : mo7134o();
    }

    /* renamed from: q */
    protected abstract <T extends Parcelable> T mo7136q();

    /* renamed from: r */
    public <T extends Parcelable> T m7137r(T t5, int i6) {
        return !mo7132m(i6) ? t5 : (T) mo7136q();
    }

    /* renamed from: s */
    protected abstract String mo7138s();

    /* renamed from: t */
    public String m7139t(String str, int i6) {
        return !mo7132m(i6) ? str : mo7138s();
    }

    /* renamed from: u */
    protected <T extends InterfaceC3372a> T m7140u() {
        String mo7138s = mo7138s();
        if (mo7138s == null) {
            return null;
        }
        return (T) m7133n(mo7138s, mo7124b());
    }

    /* renamed from: v */
    public <T extends InterfaceC3372a> T m7141v(T t5, int i6) {
        return !mo7132m(i6) ? t5 : (T) m7140u();
    }

    /* renamed from: w */
    protected abstract void mo7142w(int i6);

    /* renamed from: x */
    public void m7143x(boolean z5, boolean z6) {
    }

    /* renamed from: y */
    protected abstract void mo7144y(boolean z5);

    /* renamed from: z */
    public void m7145z(boolean z5, int i6) {
        mo7142w(i6);
        mo7144y(z5);
    }
}
