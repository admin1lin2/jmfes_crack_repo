package kotlinx.coroutines;

import java.io.Closeable;
import kotlin.coroutines.AbstractC2680b;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.C2704f;
import p097n4.InterfaceC3031l;

/* loaded from: classes.dex */
public abstract class ExecutorCoroutineDispatcher extends CoroutineDispatcher implements Closeable {

    /* renamed from: f */
    public static final Key f12525f = new Key(null);

    public static final class Key extends AbstractC2680b<CoroutineDispatcher, ExecutorCoroutineDispatcher> {
        private Key() {
            super(CoroutineDispatcher.f12522c, new InterfaceC3031l<CoroutineContext.InterfaceC2677a, ExecutorCoroutineDispatcher>() { // from class: kotlinx.coroutines.ExecutorCoroutineDispatcher.Key.1
                @Override // p097n4.InterfaceC3031l
                public final ExecutorCoroutineDispatcher invoke(CoroutineContext.InterfaceC2677a interfaceC2677a) {
                    if (interfaceC2677a instanceof ExecutorCoroutineDispatcher) {
                        return (ExecutorCoroutineDispatcher) interfaceC2677a;
                    }
                    return null;
                }
            });
        }

        public /* synthetic */ Key(C2704f c2704f) {
            this();
        }
    }
}
