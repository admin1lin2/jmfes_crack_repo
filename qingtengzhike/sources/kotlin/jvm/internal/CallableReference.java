package kotlin.jvm.internal;

import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;
import kotlin.jvm.KotlinReflectionNotSupportedError;
import kotlin.reflect.KVisibility;
import p130s4.InterfaceC3326b;
import p130s4.InterfaceC3328d;
import p130s4.InterfaceC3332h;

/* loaded from: classes.dex */
public abstract class CallableReference implements InterfaceC3326b, Serializable {
    public static final Object NO_RECEIVER = NoReceiver.f12441c;

    /* renamed from: c */
    private transient InterfaceC3326b f12440c;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private final String signature;

    private static class NoReceiver implements Serializable {

        /* renamed from: c */
        private static final NoReceiver f12441c = new NoReceiver();

        private NoReceiver() {
        }

        private Object readResolve() {
            return f12441c;
        }
    }

    public CallableReference() {
        this(NO_RECEIVER);
    }

    protected CallableReference(Object obj) {
        this(obj, null, null, null, false);
    }

    protected CallableReference(Object obj, Class cls, String str, String str2, boolean z5) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z5;
    }

    @Override // p130s4.InterfaceC3326b
    public Object call(Object... objArr) {
        return getReflected().call(objArr);
    }

    @Override // p130s4.InterfaceC3326b
    public Object callBy(Map map) {
        return getReflected().callBy(map);
    }

    public InterfaceC3326b compute() {
        InterfaceC3326b interfaceC3326b = this.f12440c;
        if (interfaceC3326b != null) {
            return interfaceC3326b;
        }
        InterfaceC3326b computeReflected = computeReflected();
        this.f12440c = computeReflected;
        return computeReflected;
    }

    protected abstract InterfaceC3326b computeReflected();

    @Override // p130s4.InterfaceC3325a
    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    public Object getBoundReceiver() {
        return this.receiver;
    }

    public String getName() {
        return this.name;
    }

    public InterfaceC3328d getOwner() {
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        return this.isTopLevel ? C2708j.m14220c(cls) : C2708j.m14219b(cls);
    }

    @Override // p130s4.InterfaceC3326b
    public List<Object> getParameters() {
        return getReflected().getParameters();
    }

    protected InterfaceC3326b getReflected() {
        InterfaceC3326b compute = compute();
        if (compute != this) {
            return compute;
        }
        throw new KotlinReflectionNotSupportedError();
    }

    @Override // p130s4.InterfaceC3326b
    public InterfaceC3332h getReturnType() {
        getReflected().getReturnType();
        return null;
    }

    public String getSignature() {
        return this.signature;
    }

    @Override // p130s4.InterfaceC3326b
    public List<Object> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    @Override // p130s4.InterfaceC3326b
    public KVisibility getVisibility() {
        return getReflected().getVisibility();
    }

    @Override // p130s4.InterfaceC3326b
    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    @Override // p130s4.InterfaceC3326b
    public boolean isFinal() {
        return getReflected().isFinal();
    }

    @Override // p130s4.InterfaceC3326b
    public boolean isOpen() {
        return getReflected().isOpen();
    }

    @Override // p130s4.InterfaceC3326b
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }
}
