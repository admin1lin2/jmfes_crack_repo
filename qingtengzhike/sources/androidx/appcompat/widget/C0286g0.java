package androidx.appcompat.widget;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build;
import android.text.Selection;
import android.text.Spannable;
import android.util.Log;
import android.view.DragEvent;
import android.view.View;
import android.widget.TextView;
import androidx.core.view.C0664b1;
import androidx.core.view.C0668c;

/* renamed from: androidx.appcompat.widget.g0 */
/* loaded from: classes.dex */
final class C0286g0 {

    /* renamed from: androidx.appcompat.widget.g0$a */
    private static final class a {
        /* renamed from: a */
        static boolean m1236a(DragEvent dragEvent, TextView textView, Activity activity) {
            activity.requestDragAndDropPermissions(dragEvent);
            int offsetForPosition = textView.getOffsetForPosition(dragEvent.getX(), dragEvent.getY());
            textView.beginBatchEdit();
            try {
                Selection.setSelection((Spannable) textView.getText(), offsetForPosition);
                C0664b1.m3618k0(textView, new C0668c.a(dragEvent.getClipData(), 3).m3804a());
                textView.endBatchEdit();
                return true;
            } catch (Throwable th) {
                textView.endBatchEdit();
                throw th;
            }
        }

        /* renamed from: b */
        static boolean m1237b(DragEvent dragEvent, View view, Activity activity) {
            activity.requestDragAndDropPermissions(dragEvent);
            C0664b1.m3618k0(view, new C0668c.a(dragEvent.getClipData(), 3).m3804a());
            return true;
        }
    }

    /* renamed from: a */
    static boolean m1233a(View view, DragEvent dragEvent) {
        int i6 = Build.VERSION.SDK_INT;
        if (i6 < 31 && i6 >= 24 && dragEvent.getLocalState() == null && C0664b1.m3563H(view) != null) {
            Activity m1235c = m1235c(view);
            if (m1235c == null) {
                Log.i("ReceiveContent", "Can't handle drop: no activity: view=" + view);
                return false;
            }
            if (dragEvent.getAction() == 1) {
                return !(view instanceof TextView);
            }
            if (dragEvent.getAction() == 3) {
                return view instanceof TextView ? a.m1236a(dragEvent, (TextView) view, m1235c) : a.m1237b(dragEvent, view, m1235c);
            }
        }
        return false;
    }

    /* renamed from: b */
    static boolean m1234b(TextView textView, int i6) {
        if (Build.VERSION.SDK_INT >= 31 || C0664b1.m3563H(textView) == null || !(i6 == 16908322 || i6 == 16908337)) {
            return false;
        }
        ClipboardManager clipboardManager = (ClipboardManager) textView.getContext().getSystemService("clipboard");
        ClipData primaryClip = clipboardManager == null ? null : clipboardManager.getPrimaryClip();
        if (primaryClip != null && primaryClip.getItemCount() > 0) {
            C0664b1.m3618k0(textView, new C0668c.a(primaryClip, 1).m3806c(i6 != 16908322 ? 1 : 0).m3804a());
        }
        return true;
    }

    /* renamed from: c */
    static Activity m1235c(View view) {
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
        }
        return null;
    }
}
