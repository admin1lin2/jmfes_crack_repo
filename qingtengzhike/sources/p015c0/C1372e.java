package p015c0;

import android.text.Editable;
import android.text.method.KeyListener;
import android.view.KeyEvent;
import android.view.View;
import androidx.emoji2.text.C0852e;

/* renamed from: c0.e */
/* loaded from: classes.dex */
final class C1372e implements KeyListener {

    /* renamed from: a */
    private final KeyListener f6095a;

    /* renamed from: b */
    private final a f6096b;

    /* renamed from: c0.e$a */
    public static class a {
        /* renamed from: a */
        public boolean m7535a(Editable editable, int i6, KeyEvent keyEvent) {
            return C0852e.m4431f(editable, i6, keyEvent);
        }
    }

    C1372e(KeyListener keyListener) {
        this(keyListener, new a());
    }

    C1372e(KeyListener keyListener, a aVar) {
        this.f6095a = keyListener;
        this.f6096b = aVar;
    }

    @Override // android.text.method.KeyListener
    public void clearMetaKeyState(View view, Editable editable, int i6) {
        this.f6095a.clearMetaKeyState(view, editable, i6);
    }

    @Override // android.text.method.KeyListener
    public int getInputType() {
        return this.f6095a.getInputType();
    }

    @Override // android.text.method.KeyListener
    public boolean onKeyDown(View view, Editable editable, int i6, KeyEvent keyEvent) {
        return this.f6096b.m7535a(editable, i6, keyEvent) || this.f6095a.onKeyDown(view, editable, i6, keyEvent);
    }

    @Override // android.text.method.KeyListener
    public boolean onKeyOther(View view, Editable editable, KeyEvent keyEvent) {
        return this.f6095a.onKeyOther(view, editable, keyEvent);
    }

    @Override // android.text.method.KeyListener
    public boolean onKeyUp(View view, Editable editable, int i6, KeyEvent keyEvent) {
        return this.f6095a.onKeyUp(view, editable, i6, keyEvent);
    }
}
