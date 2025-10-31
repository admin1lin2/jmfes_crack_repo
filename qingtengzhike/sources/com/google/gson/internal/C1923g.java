package com.google.gson.internal;

import com.google.gson.AbstractC1911i;
import com.google.gson.C1925j;
import com.google.gson.JsonIOException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.stream.MalformedJsonException;
import java.io.EOFException;
import java.io.IOException;
import java.io.Writer;
import p061i3.C2551n;
import p082l3.C2939a;
import p082l3.C2940b;

/* renamed from: com.google.gson.internal.g */
/* loaded from: classes.dex */
public final class C1923g {

    /* renamed from: com.google.gson.internal.g$a */
    private static final class a extends Writer {

        /* renamed from: c */
        private final Appendable f9146c;

        /* renamed from: f */
        private final C3523a f9147f = new C3523a();

        /* renamed from: com.google.gson.internal.g$a$a, reason: collision with other inner class name */
        static class C3523a implements CharSequence {

            /* renamed from: c */
            char[] f9148c;

            C3523a() {
            }

            @Override // java.lang.CharSequence
            public char charAt(int i6) {
                return this.f9148c[i6];
            }

            @Override // java.lang.CharSequence
            public int length() {
                return this.f9148c.length;
            }

            @Override // java.lang.CharSequence
            public CharSequence subSequence(int i6, int i7) {
                return new String(this.f9148c, i6, i7 - i6);
            }
        }

        a(Appendable appendable) {
            this.f9146c = appendable;
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
        }

        @Override // java.io.Writer
        public void write(int i6) {
            this.f9146c.append((char) i6);
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i6, int i7) {
            C3523a c3523a = this.f9147f;
            c3523a.f9148c = cArr;
            this.f9146c.append(c3523a, i6, i7 + i6);
        }
    }

    /* renamed from: a */
    public static AbstractC1911i m11110a(C2939a c2939a) {
        boolean z5;
        try {
            try {
                c2939a.mo13510O();
                z5 = false;
                try {
                    return C2551n.f12077X.mo11028b(c2939a);
                } catch (EOFException e6) {
                    e = e6;
                    if (z5) {
                        return C1925j.f9154c;
                    }
                    throw new JsonSyntaxException(e);
                }
            } catch (MalformedJsonException e7) {
                throw new JsonSyntaxException(e7);
            } catch (IOException e8) {
                throw new JsonIOException(e8);
            } catch (NumberFormatException e9) {
                throw new JsonSyntaxException(e9);
            }
        } catch (EOFException e10) {
            e = e10;
            z5 = true;
        }
    }

    /* renamed from: b */
    public static void m11111b(AbstractC1911i abstractC1911i, C2940b c2940b) {
        C2551n.f12077X.mo11029d(c2940b, abstractC1911i);
    }

    /* renamed from: c */
    public static Writer m11112c(Appendable appendable) {
        return appendable instanceof Writer ? (Writer) appendable : new a(appendable);
    }
}
