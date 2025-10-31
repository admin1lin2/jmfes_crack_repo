package p015c0;

import android.annotation.SuppressLint;
import android.text.Editable;
import androidx.emoji2.text.C0861n;

/* renamed from: c0.b */
/* loaded from: classes.dex */
final class C1369b extends Editable.Factory {

    /* renamed from: a */
    private static final Object f6086a = new Object();

    /* renamed from: b */
    private static volatile Editable.Factory f6087b;

    /* renamed from: c */
    private static Class<?> f6088c;

    @SuppressLint({"PrivateApi"})
    private C1369b() {
        try {
            f6088c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, C1369b.class.getClassLoader());
        } catch (Throwable unused) {
        }
    }

    public static Editable.Factory getInstance() {
        if (f6087b == null) {
            synchronized (f6086a) {
                if (f6087b == null) {
                    f6087b = new C1369b();
                }
            }
        }
        return f6087b;
    }

    @Override // android.text.Editable.Factory
    public Editable newEditable(CharSequence charSequence) {
        Class<?> cls = f6088c;
        return cls != null ? C0861n.m4516c(cls, charSequence) : super.newEditable(charSequence);
    }
}
