package p015c0;

import android.text.Editable;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.widget.TextView;
import androidx.emoji2.text.C0852e;

/* renamed from: c0.c */
/* loaded from: classes.dex */
final class C1370c extends InputConnectionWrapper {

    /* renamed from: a */
    private final TextView f6089a;

    /* renamed from: b */
    private final a f6090b;

    /* renamed from: c0.c$a */
    public static class a {
        /* renamed from: a */
        public boolean m7530a(InputConnection inputConnection, Editable editable, int i6, int i7, boolean z5) {
            return C0852e.m4430e(inputConnection, editable, i6, i7, z5);
        }

        /* renamed from: b */
        public void m7531b(EditorInfo editorInfo) {
            if (C0852e.m4433h()) {
                C0852e.m4429b().m4448u(editorInfo);
            }
        }
    }

    C1370c(TextView textView, InputConnection inputConnection, EditorInfo editorInfo) {
        this(textView, inputConnection, editorInfo, new a());
    }

    C1370c(TextView textView, InputConnection inputConnection, EditorInfo editorInfo, a aVar) {
        super(inputConnection, false);
        this.f6089a = textView;
        this.f6090b = aVar;
        aVar.m7531b(editorInfo);
    }

    /* renamed from: a */
    private Editable m7529a() {
        return this.f6089a.getEditableText();
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public boolean deleteSurroundingText(int i6, int i7) {
        return this.f6090b.m7530a(this, m7529a(), i6, i7, false) || super.deleteSurroundingText(i6, i7);
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public boolean deleteSurroundingTextInCodePoints(int i6, int i7) {
        return this.f6090b.m7530a(this, m7529a(), i6, i7, true) || super.deleteSurroundingTextInCodePoints(i6, i7);
    }
}
