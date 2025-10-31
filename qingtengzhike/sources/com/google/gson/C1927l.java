package com.google.gson;

import com.google.gson.internal.C1923g;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.MalformedJsonException;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import p082l3.C2939a;

/* renamed from: com.google.gson.l */
/* loaded from: classes.dex */
public final class C1927l {
    /* renamed from: a */
    public AbstractC1911i m11119a(Reader reader) {
        try {
            C2939a c2939a = new C2939a(reader);
            AbstractC1911i m11121c = m11121c(c2939a);
            if (!m11121c.m11054j() && c2939a.mo13510O() != JsonToken.END_DOCUMENT) {
                throw new JsonSyntaxException("Did not consume the entire document.");
            }
            return m11121c;
        } catch (MalformedJsonException e6) {
            throw new JsonSyntaxException(e6);
        } catch (IOException e7) {
            throw new JsonIOException(e7);
        } catch (NumberFormatException e8) {
            throw new JsonSyntaxException(e8);
        }
    }

    /* renamed from: b */
    public AbstractC1911i m11120b(String str) {
        return m11119a(new StringReader(str));
    }

    /* renamed from: c */
    public AbstractC1911i m11121c(C2939a c2939a) {
        boolean m15083y = c2939a.m15083y();
        c2939a.m15081T(true);
        try {
            try {
                return C1923g.m11110a(c2939a);
            } catch (OutOfMemoryError e6) {
                throw new JsonParseException("Failed parsing JSON source: " + c2939a + " to Json", e6);
            } catch (StackOverflowError e7) {
                throw new JsonParseException("Failed parsing JSON source: " + c2939a + " to Json", e7);
            }
        } finally {
            c2939a.m15081T(m15083y);
        }
    }
}
