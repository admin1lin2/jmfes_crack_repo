package p130s4;

import java.util.List;
import java.util.Map;
import kotlin.reflect.KVisibility;

/* renamed from: s4.b */
/* loaded from: classes.dex */
public interface InterfaceC3326b<R> extends InterfaceC3325a {
    R call(Object... objArr);

    R callBy(Map<Object, ? extends Object> map);

    List<Object> getParameters();

    InterfaceC3332h getReturnType();

    List<Object> getTypeParameters();

    KVisibility getVisibility();

    boolean isAbstract();

    boolean isFinal();

    boolean isOpen();

    boolean isSuspend();
}
