package androidx.appcompat.widget;

import android.view.View;
import android.view.ViewParent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;

/* renamed from: androidx.appcompat.widget.j */
/* loaded from: classes.dex */
class C0297j {
    /* renamed from: a */
    static InputConnection m1286a(InputConnection inputConnection, EditorInfo editorInfo, View view) {
        if (inputConnection != null && editorInfo.hintText == null) {
            ViewParent parent = view.getParent();
            while (true) {
                if (!(parent instanceof View)) {
                    break;
                }
                if (parent instanceof InterfaceC0356x2) {
                    editorInfo.hintText = ((InterfaceC0356x2) parent).m1517a();
                    break;
                }
                parent = parent.getParent();
            }
        }
        return inputConnection;
    }
}
