package com.shockwave.pdfium;

import android.graphics.RectF;
import android.os.ParcelFileDescriptor;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p071k.C2607a;

/* renamed from: com.shockwave.pdfium.a */
/* loaded from: classes.dex */
public class C2335a {

    /* renamed from: a */
    long f11186a;

    /* renamed from: b */
    ParcelFileDescriptor f11187b;

    /* renamed from: c */
    final Map<Integer, Long> f11188c = new C2607a();

    /* renamed from: com.shockwave.pdfium.a$a */
    public static class a {

        /* renamed from: a */
        private List<a> f11189a = new ArrayList();

        /* renamed from: b */
        String f11190b;

        /* renamed from: c */
        long f11191c;

        /* renamed from: d */
        long f11192d;

        /* renamed from: a */
        public List<a> m12469a() {
            return this.f11189a;
        }
    }

    /* renamed from: com.shockwave.pdfium.a$b */
    public static class b {

        /* renamed from: a */
        private RectF f11193a;

        /* renamed from: b */
        private Integer f11194b;

        /* renamed from: c */
        private String f11195c;

        public b(RectF rectF, Integer num, String str) {
            this.f11193a = rectF;
            this.f11194b = num;
            this.f11195c = str;
        }

        /* renamed from: a */
        public RectF m12470a() {
            return this.f11193a;
        }

        /* renamed from: b */
        public Integer m12471b() {
            return this.f11194b;
        }

        /* renamed from: c */
        public String m12472c() {
            return this.f11195c;
        }
    }

    /* renamed from: com.shockwave.pdfium.a$c */
    public static class c {

        /* renamed from: a */
        String f11196a;

        /* renamed from: b */
        String f11197b;

        /* renamed from: c */
        String f11198c;

        /* renamed from: d */
        String f11199d;

        /* renamed from: e */
        String f11200e;

        /* renamed from: f */
        String f11201f;

        /* renamed from: g */
        String f11202g;

        /* renamed from: h */
        String f11203h;
    }

    C2335a() {
    }
}
