package androidx.core.widget;

import android.content.ClipData;
import android.content.Context;
import android.text.Editable;
import android.text.Selection;
import android.text.Spanned;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import androidx.core.view.C0668c;
import androidx.core.view.InterfaceC0763t0;

/* renamed from: androidx.core.widget.f0 */
/* loaded from: classes.dex */
public final class C0812f0 implements InterfaceC0763t0 {

    /* renamed from: androidx.core.widget.f0$a */
    private static final class a {
        /* renamed from: a */
        static CharSequence m4232a(Context context, ClipData.Item item, int i6) {
            if ((i6 & 1) == 0) {
                return item.coerceToStyledText(context);
            }
            CharSequence coerceToText = item.coerceToText(context);
            return coerceToText instanceof Spanned ? coerceToText.toString() : coerceToText;
        }
    }

    /* renamed from: b */
    private static CharSequence m4230b(Context context, ClipData.Item item, int i6) {
        return a.m4232a(context, item, i6);
    }

    /* renamed from: c */
    private static void m4231c(Editable editable, CharSequence charSequence) {
        int selectionStart = Selection.getSelectionStart(editable);
        int selectionEnd = Selection.getSelectionEnd(editable);
        int max = Math.max(0, Math.min(selectionStart, selectionEnd));
        int max2 = Math.max(0, Math.max(selectionStart, selectionEnd));
        Selection.setSelection(editable, max2);
        editable.replace(max, max2, charSequence);
    }

    @Override // androidx.core.view.InterfaceC0763t0
    /* renamed from: a */
    public C0668c mo4057a(View view, C0668c c0668c) {
        if (Log.isLoggable("ReceiveContent", 3)) {
            Log.d("ReceiveContent", "onReceive: " + c0668c);
        }
        if (c0668c.m3802d() == 2) {
            return c0668c;
        }
        ClipData m3800b = c0668c.m3800b();
        int m3801c = c0668c.m3801c();
        TextView textView = (TextView) view;
        Editable editable = (Editable) textView.getText();
        Context context = textView.getContext();
        boolean z5 = false;
        for (int i6 = 0; i6 < m3800b.getItemCount(); i6++) {
            CharSequence m4230b = m4230b(context, m3800b.getItemAt(i6), m3801c);
            if (m4230b != null) {
                if (z5) {
                    editable.insert(Selection.getSelectionEnd(editable), "\n");
                    editable.insert(Selection.getSelectionEnd(editable), m4230b);
                } else {
                    m4231c(editable, m4230b);
                    z5 = true;
                }
            }
        }
        return null;
    }
}
