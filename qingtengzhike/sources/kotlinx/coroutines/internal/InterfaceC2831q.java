package kotlinx.coroutines.internal;

import java.util.List;
import kotlinx.coroutines.AbstractC2861p1;

/* renamed from: kotlinx.coroutines.internal.q */
/* loaded from: classes.dex */
public interface InterfaceC2831q {
    AbstractC2861p1 createDispatcher(List<? extends InterfaceC2831q> list);

    int getLoadPriority();

    String hintOnError();
}
