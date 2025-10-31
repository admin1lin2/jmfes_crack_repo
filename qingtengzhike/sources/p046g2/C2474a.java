package p046g2;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.Log;
import com.github.barteksc.pdfviewer.PDFView;
import p060i2.C2536a;

/* renamed from: g2.a */
/* loaded from: classes.dex */
public class C2474a implements InterfaceC2475b {

    /* renamed from: b */
    private static final String f11866b = "a";

    /* renamed from: a */
    private PDFView f11867a;

    public C2474a(PDFView pDFView) {
        this.f11867a = pDFView;
    }

    /* renamed from: b */
    private void m13321b(int i6) {
        this.f11867a.m8229F(i6);
    }

    /* renamed from: c */
    private void m13322c(String str) {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
        Context context = this.f11867a.getContext();
        if (intent.resolveActivity(context.getPackageManager()) != null) {
            context.startActivity(intent);
            return;
        }
        Log.w(f11866b, "No activity found for URI: " + str);
    }

    @Override // p046g2.InterfaceC2475b
    /* renamed from: a */
    public void mo13323a(C2536a c2536a) {
        String m12472c = c2536a.m13485a().m12472c();
        Integer m12471b = c2536a.m13485a().m12471b();
        if (m12472c != null && !m12472c.isEmpty()) {
            m13322c(m12472c);
        } else if (m12471b != null) {
            m13321b(m12471b.intValue());
        }
    }
}
