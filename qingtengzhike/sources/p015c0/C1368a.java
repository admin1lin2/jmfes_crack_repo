package p015c0;

import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import androidx.core.util.C0622h;

/* renamed from: c0.a */
/* loaded from: classes.dex */
public final class C1368a {

    /* renamed from: a */
    private final b f6081a;

    /* renamed from: b */
    private int f6082b = Integer.MAX_VALUE;

    /* renamed from: c */
    private int f6083c = 0;

    /* renamed from: c0.a$a */
    private static class a extends b {

        /* renamed from: a */
        private final EditText f6084a;

        /* renamed from: b */
        private final C1374g f6085b;

        a(EditText editText, boolean z5) {
            this.f6084a = editText;
            C1374g c1374g = new C1374g(editText, z5);
            this.f6085b = c1374g;
            editText.addTextChangedListener(c1374g);
            editText.setEditableFactory(C1369b.getInstance());
        }

        @Override // p015c0.C1368a.b
        /* renamed from: a */
        KeyListener mo7526a(KeyListener keyListener) {
            if (keyListener instanceof C1372e) {
                return keyListener;
            }
            if (keyListener == null) {
                return null;
            }
            return keyListener instanceof NumberKeyListener ? keyListener : new C1372e(keyListener);
        }

        @Override // p015c0.C1368a.b
        /* renamed from: b */
        InputConnection mo7527b(InputConnection inputConnection, EditorInfo editorInfo) {
            return inputConnection instanceof C1370c ? inputConnection : new C1370c(this.f6084a, inputConnection, editorInfo);
        }

        @Override // p015c0.C1368a.b
        /* renamed from: c */
        void mo7528c(boolean z5) {
            this.f6085b.m7558c(z5);
        }
    }

    /* renamed from: c0.a$b */
    static class b {
        b() {
        }

        /* renamed from: a */
        KeyListener mo7526a(KeyListener keyListener) {
            throw null;
        }

        /* renamed from: b */
        InputConnection mo7527b(InputConnection inputConnection, EditorInfo editorInfo) {
            throw null;
        }

        /* renamed from: c */
        void mo7528c(boolean z5) {
            throw null;
        }
    }

    public C1368a(EditText editText, boolean z5) {
        C0622h.m3362g(editText, "editText cannot be null");
        this.f6081a = new a(editText, z5);
    }

    /* renamed from: a */
    public KeyListener m7523a(KeyListener keyListener) {
        return this.f6081a.mo7526a(keyListener);
    }

    /* renamed from: b */
    public InputConnection m7524b(InputConnection inputConnection, EditorInfo editorInfo) {
        if (inputConnection == null) {
            return null;
        }
        return this.f6081a.mo7527b(inputConnection, editorInfo);
    }

    /* renamed from: c */
    public void m7525c(boolean z5) {
        this.f6081a.mo7528c(z5);
    }
}
