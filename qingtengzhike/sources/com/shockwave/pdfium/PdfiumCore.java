package com.shockwave.pdfium;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.RectF;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import com.shockwave.pdfium.C2335a;
import com.shockwave.pdfium.util.Size;
import java.io.FileDescriptor;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class PdfiumCore {

    /* renamed from: b */
    private static final String f11181b = "com.shockwave.pdfium.PdfiumCore";

    /* renamed from: c */
    private static final Class f11182c = FileDescriptor.class;

    /* renamed from: d */
    private static final Object f11183d;

    /* renamed from: e */
    private static Field f11184e;

    /* renamed from: a */
    private int f11185a;

    static {
        try {
            System.loadLibrary("c++_shared");
            System.loadLibrary("modpng");
            System.loadLibrary("modft2");
            System.loadLibrary("modpdfium");
            System.loadLibrary("jniPdfium");
        } catch (UnsatisfiedLinkError e6) {
            Log.e(f11181b, "Native libraries failed to load - " + e6);
        }
        f11183d = new Object();
        f11184e = null;
    }

    public PdfiumCore(Context context) {
        this.f11185a = context.getResources().getDisplayMetrics().densityDpi;
        Log.d(f11181b, "Starting PdfiumAndroid 1.9.0");
    }

    /* renamed from: c */
    public static int m12456c(ParcelFileDescriptor parcelFileDescriptor) {
        try {
            if (f11184e == null) {
                Field declaredField = f11182c.getDeclaredField("descriptor");
                f11184e = declaredField;
                declaredField.setAccessible(true);
            }
            return f11184e.getInt(parcelFileDescriptor.getFileDescriptor());
        } catch (IllegalAccessException e6) {
            e6.printStackTrace();
            return -1;
        } catch (NoSuchFieldException e7) {
            e7.printStackTrace();
            return -1;
        }
    }

    /* renamed from: l */
    private void m12457l(List<C2335a.a> list, C2335a c2335a, long j6) {
        C2335a.a aVar = new C2335a.a();
        aVar.f11192d = j6;
        aVar.f11190b = nativeGetBookmarkTitle(j6);
        aVar.f11191c = nativeGetBookmarkDestIndex(c2335a.f11186a, j6);
        list.add(aVar);
        Long nativeGetFirstChildBookmark = nativeGetFirstChildBookmark(c2335a.f11186a, Long.valueOf(j6));
        if (nativeGetFirstChildBookmark != null) {
            m12457l(aVar.m12469a(), c2335a, nativeGetFirstChildBookmark.longValue());
        }
        Long nativeGetSiblingBookmark = nativeGetSiblingBookmark(c2335a.f11186a, j6);
        if (nativeGetSiblingBookmark != null) {
            m12457l(list, c2335a, nativeGetSiblingBookmark.longValue());
        }
    }

    private native void nativeCloseDocument(long j6);

    private native void nativeClosePage(long j6);

    private native long nativeGetBookmarkDestIndex(long j6, long j7);

    private native String nativeGetBookmarkTitle(long j6);

    private native Integer nativeGetDestPageIndex(long j6, long j7);

    private native String nativeGetDocumentMetaText(long j6, String str);

    private native Long nativeGetFirstChildBookmark(long j6, Long l6);

    private native RectF nativeGetLinkRect(long j6);

    private native String nativeGetLinkURI(long j6, long j7);

    private native int nativeGetPageCount(long j6);

    private native long[] nativeGetPageLinks(long j6);

    private native Size nativeGetPageSizeByIndex(long j6, int i6, int i7);

    private native Long nativeGetSiblingBookmark(long j6, long j7);

    private native long nativeLoadPage(long j6, int i6);

    private native long nativeOpenDocument(int i6, String str);

    private native Point nativePageCoordsToDevice(long j6, int i6, int i7, int i8, int i9, int i10, double d6, double d7);

    private native void nativeRenderPageBitmap(long j6, Bitmap bitmap, int i6, int i7, int i8, int i9, int i10, boolean z5);

    /* renamed from: a */
    public void m12458a(C2335a c2335a) {
        synchronized (f11183d) {
            Iterator<Integer> it = c2335a.f11188c.keySet().iterator();
            while (it.hasNext()) {
                nativeClosePage(c2335a.f11188c.get(it.next()).longValue());
            }
            c2335a.f11188c.clear();
            nativeCloseDocument(c2335a.f11186a);
            ParcelFileDescriptor parcelFileDescriptor = c2335a.f11187b;
            if (parcelFileDescriptor != null) {
                try {
                    parcelFileDescriptor.close();
                } catch (IOException unused) {
                }
                c2335a.f11187b = null;
            }
        }
    }

    /* renamed from: b */
    public C2335a.c m12459b(C2335a c2335a) {
        C2335a.c cVar;
        synchronized (f11183d) {
            cVar = new C2335a.c();
            cVar.f11196a = nativeGetDocumentMetaText(c2335a.f11186a, "Title");
            cVar.f11197b = nativeGetDocumentMetaText(c2335a.f11186a, "Author");
            cVar.f11198c = nativeGetDocumentMetaText(c2335a.f11186a, "Subject");
            cVar.f11199d = nativeGetDocumentMetaText(c2335a.f11186a, "Keywords");
            cVar.f11200e = nativeGetDocumentMetaText(c2335a.f11186a, "Creator");
            cVar.f11201f = nativeGetDocumentMetaText(c2335a.f11186a, "Producer");
            cVar.f11202g = nativeGetDocumentMetaText(c2335a.f11186a, "CreationDate");
            cVar.f11203h = nativeGetDocumentMetaText(c2335a.f11186a, "ModDate");
        }
        return cVar;
    }

    /* renamed from: d */
    public int m12460d(C2335a c2335a) {
        int nativeGetPageCount;
        synchronized (f11183d) {
            nativeGetPageCount = nativeGetPageCount(c2335a.f11186a);
        }
        return nativeGetPageCount;
    }

    /* renamed from: e */
    public List<C2335a.b> m12461e(C2335a c2335a, int i6) {
        synchronized (f11183d) {
            ArrayList arrayList = new ArrayList();
            Long l6 = c2335a.f11188c.get(Integer.valueOf(i6));
            if (l6 == null) {
                return arrayList;
            }
            for (long j6 : nativeGetPageLinks(l6.longValue())) {
                Integer nativeGetDestPageIndex = nativeGetDestPageIndex(c2335a.f11186a, j6);
                String nativeGetLinkURI = nativeGetLinkURI(c2335a.f11186a, j6);
                RectF nativeGetLinkRect = nativeGetLinkRect(j6);
                if (nativeGetLinkRect != null && (nativeGetDestPageIndex != null || nativeGetLinkURI != null)) {
                    arrayList.add(new C2335a.b(nativeGetLinkRect, nativeGetDestPageIndex, nativeGetLinkURI));
                }
            }
            return arrayList;
        }
    }

    /* renamed from: f */
    public Size m12462f(C2335a c2335a, int i6) {
        Size nativeGetPageSizeByIndex;
        synchronized (f11183d) {
            nativeGetPageSizeByIndex = nativeGetPageSizeByIndex(c2335a.f11186a, i6, this.f11185a);
        }
        return nativeGetPageSizeByIndex;
    }

    /* renamed from: g */
    public List<C2335a.a> m12463g(C2335a c2335a) {
        ArrayList arrayList;
        synchronized (f11183d) {
            arrayList = new ArrayList();
            Long nativeGetFirstChildBookmark = nativeGetFirstChildBookmark(c2335a.f11186a, null);
            if (nativeGetFirstChildBookmark != null) {
                m12457l(arrayList, c2335a, nativeGetFirstChildBookmark.longValue());
            }
        }
        return arrayList;
    }

    /* renamed from: h */
    public Point m12464h(C2335a c2335a, int i6, int i7, int i8, int i9, int i10, int i11, double d6, double d7) {
        return nativePageCoordsToDevice(c2335a.f11188c.get(Integer.valueOf(i6)).longValue(), i7, i8, i9, i10, i11, d6, d7);
    }

    /* renamed from: i */
    public RectF m12465i(C2335a c2335a, int i6, int i7, int i8, int i9, int i10, int i11, RectF rectF) {
        Point m12464h = m12464h(c2335a, i6, i7, i8, i9, i10, i11, rectF.left, rectF.top);
        Point m12464h2 = m12464h(c2335a, i6, i7, i8, i9, i10, i11, rectF.right, rectF.bottom);
        return new RectF(m12464h.x, m12464h.y, m12464h2.x, m12464h2.y);
    }

    /* renamed from: j */
    public C2335a m12466j(ParcelFileDescriptor parcelFileDescriptor, String str) {
        C2335a c2335a = new C2335a();
        c2335a.f11187b = parcelFileDescriptor;
        synchronized (f11183d) {
            c2335a.f11186a = nativeOpenDocument(m12456c(parcelFileDescriptor), str);
        }
        return c2335a;
    }

    /* renamed from: k */
    public long m12467k(C2335a c2335a, int i6) {
        long nativeLoadPage;
        synchronized (f11183d) {
            nativeLoadPage = nativeLoadPage(c2335a.f11186a, i6);
            c2335a.f11188c.put(Integer.valueOf(i6), Long.valueOf(nativeLoadPage));
        }
        return nativeLoadPage;
    }

    /* renamed from: m */
    public void m12468m(C2335a c2335a, Bitmap bitmap, int i6, int i7, int i8, int i9, int i10, boolean z5) {
        synchronized (f11183d) {
            try {
                try {
                } catch (NullPointerException e6) {
                    e = e6;
                } catch (Exception e7) {
                    e = e7;
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
                try {
                    nativeRenderPageBitmap(c2335a.f11188c.get(Integer.valueOf(i6)).longValue(), bitmap, this.f11185a, i7, i8, i9, i10, z5);
                } catch (NullPointerException e8) {
                    e = e8;
                    Log.e(f11181b, "mContext may be null");
                    e.printStackTrace();
                } catch (Exception e9) {
                    e = e9;
                    Log.e(f11181b, "Exception throw from native");
                    e.printStackTrace();
                }
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        }
    }
}
