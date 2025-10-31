package p074k2;

import android.content.Context;
import android.os.ParcelFileDescriptor;
import com.shockwave.pdfium.C2335a;
import com.shockwave.pdfium.PdfiumCore;
import java.io.File;

/* renamed from: k2.b */
/* loaded from: classes.dex */
public class C2620b implements InterfaceC2619a {

    /* renamed from: a */
    private File f12318a;

    public C2620b(File file) {
        this.f12318a = file;
    }

    @Override // p074k2.InterfaceC2619a
    /* renamed from: a */
    public C2335a mo13917a(Context context, PdfiumCore pdfiumCore, String str) {
        return pdfiumCore.m12466j(ParcelFileDescriptor.open(this.f12318a, 268435456), str);
    }
}
