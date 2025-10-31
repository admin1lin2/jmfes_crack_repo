package androidx.activity;

import android.view.View;
import kotlin.jvm.internal.C2706h;

/* renamed from: androidx.activity.j */
/* loaded from: classes.dex */
public final class C0091j {
    /* renamed from: a */
    public static final void m234a(View view, InterfaceC0089h onBackPressedDispatcherOwner) {
        C2706h.m14205f(view, "<this>");
        C2706h.m14205f(onBackPressedDispatcherOwner, "onBackPressedDispatcherOwner");
        view.setTag(C0090i.view_tree_on_back_pressed_dispatcher_owner, onBackPressedDispatcherOwner);
    }
}
