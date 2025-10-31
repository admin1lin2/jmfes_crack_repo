package androidx.emoji2.text;

import android.graphics.Typeface;
import android.util.SparseArray;
import androidx.core.os.C0588g;
import androidx.core.util.C0622h;
import java.nio.ByteBuffer;
import p008b0.C1332b;

/* renamed from: androidx.emoji2.text.m */
/* loaded from: classes.dex */
public final class C0860m {

    /* renamed from: a */
    private final C1332b f3735a;

    /* renamed from: b */
    private final char[] f3736b;

    /* renamed from: c */
    private final a f3737c = new a(1024);

    /* renamed from: d */
    private final Typeface f3738d;

    /* renamed from: androidx.emoji2.text.m$a */
    static class a {

        /* renamed from: a */
        private final SparseArray<a> f3739a;

        /* renamed from: b */
        private C0854g f3740b;

        private a() {
            this(1);
        }

        a(int i6) {
            this.f3739a = new SparseArray<>(i6);
        }

        /* renamed from: a */
        a m4512a(int i6) {
            SparseArray<a> sparseArray = this.f3739a;
            if (sparseArray == null) {
                return null;
            }
            return sparseArray.get(i6);
        }

        /* renamed from: b */
        final C0854g m4513b() {
            return this.f3740b;
        }

        /* renamed from: c */
        void m4514c(C0854g c0854g, int i6, int i7) {
            a m4512a = m4512a(c0854g.m4458b(i6));
            if (m4512a == null) {
                m4512a = new a();
                this.f3739a.put(c0854g.m4458b(i6), m4512a);
            }
            if (i7 > i6) {
                m4512a.m4514c(c0854g, i6 + 1, i7);
            } else {
                m4512a.f3740b = c0854g;
            }
        }
    }

    private C0860m(Typeface typeface, C1332b c1332b) {
        this.f3738d = typeface;
        this.f3735a = c1332b;
        this.f3736b = new char[c1332b.m7442k() * 2];
        m4504a(c1332b);
    }

    /* renamed from: a */
    private void m4504a(C1332b c1332b) {
        int m7442k = c1332b.m7442k();
        for (int i6 = 0; i6 < m7442k; i6++) {
            C0854g c0854g = new C0854g(this, i6);
            Character.toChars(c0854g.m4462f(), this.f3736b, i6 * 2);
            m4511h(c0854g);
        }
    }

    /* renamed from: b */
    public static C0860m m4505b(Typeface typeface, ByteBuffer byteBuffer) {
        try {
            C0588g.m3245a("EmojiCompat.MetadataRepo.create");
            return new C0860m(typeface, C0859l.m4497b(byteBuffer));
        } finally {
            C0588g.m3246b();
        }
    }

    /* renamed from: c */
    public char[] m4506c() {
        return this.f3736b;
    }

    /* renamed from: d */
    public C1332b m4507d() {
        return this.f3735a;
    }

    /* renamed from: e */
    int m4508e() {
        return this.f3735a.m7443l();
    }

    /* renamed from: f */
    a m4509f() {
        return this.f3737c;
    }

    /* renamed from: g */
    Typeface m4510g() {
        return this.f3738d;
    }

    /* renamed from: h */
    void m4511h(C0854g c0854g) {
        C0622h.m3362g(c0854g, "emoji metadata cannot be null");
        C0622h.m3356a(c0854g.m4459c() > 0, "invalid metadata codepoint length");
        this.f3737c.m4514c(c0854g, 0, c0854g.m4459c() - 1);
    }
}
