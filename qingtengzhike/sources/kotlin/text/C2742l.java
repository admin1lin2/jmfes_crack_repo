package kotlin.text;

import kotlin.jvm.internal.C2706h;
import p097n4.InterfaceC3031l;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: kotlin.text.l */
/* loaded from: classes.dex */
public class C2742l {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.lang.Object] */
    /* renamed from: a */
    public static <T> void m14424a(Appendable appendable, T t5, InterfaceC3031l<? super T, ? extends CharSequence> interfaceC3031l) {
        CharSequence valueOf;
        C2706h.m14205f(appendable, "<this>");
        if (interfaceC3031l != null) {
            t5 = (T) interfaceC3031l.invoke(t5);
        } else {
            if (!(t5 == 0 ? true : t5 instanceof CharSequence)) {
                if (t5 instanceof Character) {
                    appendable.append(((Character) t5).charValue());
                    return;
                } else {
                    valueOf = String.valueOf((Object) t5);
                    appendable.append(valueOf);
                }
            }
        }
        valueOf = (CharSequence) t5;
        appendable.append(valueOf);
    }
}
