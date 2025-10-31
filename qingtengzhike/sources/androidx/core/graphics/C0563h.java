package androidx.core.graphics;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import androidx.core.content.res.C0514e;
import androidx.core.provider.C0595g;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: androidx.core.graphics.h */
/* loaded from: classes.dex */
class C0563h extends C0559e0 {

    /* renamed from: b */
    private static Class<?> f3215b = null;

    /* renamed from: c */
    private static Constructor<?> f3216c = null;

    /* renamed from: d */
    private static Method f3217d = null;

    /* renamed from: e */
    private static Method f3218e = null;

    /* renamed from: f */
    private static boolean f3219f = false;

    C0563h() {
    }

    /* renamed from: g */
    private static boolean m3196g(Object obj, String str, int i6, boolean z5) {
        m3199j();
        try {
            return ((Boolean) f3217d.invoke(obj, str, Integer.valueOf(i6), Boolean.valueOf(z5))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException e6) {
            throw new RuntimeException(e6);
        }
    }

    /* renamed from: h */
    private static Typeface m3197h(Object obj) {
        m3199j();
        try {
            Object newInstance = Array.newInstance(f3215b, 1);
            Array.set(newInstance, 0, obj);
            return (Typeface) f3218e.invoke(null, newInstance);
        } catch (IllegalAccessException | InvocationTargetException e6) {
            throw new RuntimeException(e6);
        }
    }

    /* renamed from: i */
    private File m3198i(ParcelFileDescriptor parcelFileDescriptor) {
        try {
            String readlink = Os.readlink("/proc/self/fd/" + parcelFileDescriptor.getFd());
            if (OsConstants.S_ISREG(Os.stat(readlink).st_mode)) {
                return new File(readlink);
            }
        } catch (ErrnoException unused) {
        }
        return null;
    }

    /* renamed from: j */
    private static void m3199j() {
        Class<?> cls;
        Method method;
        Constructor<?> constructor;
        Method method2;
        if (f3219f) {
            return;
        }
        f3219f = true;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            constructor = cls.getConstructor(new Class[0]);
            method2 = cls.getMethod("addFontWeightStyle", String.class, Integer.TYPE, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
        } catch (ClassNotFoundException | NoSuchMethodException e6) {
            Log.e("TypefaceCompatApi21Impl", e6.getClass().getName(), e6);
            cls = null;
            method = null;
            constructor = null;
            method2 = null;
        }
        f3216c = constructor;
        f3215b = cls;
        f3217d = method2;
        f3218e = method;
    }

    /* renamed from: k */
    private static Object m3200k() {
        m3199j();
        try {
            return f3216c.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e6) {
            throw new RuntimeException(e6);
        }
    }

    @Override // androidx.core.graphics.C0559e0
    /* renamed from: a */
    public Typeface mo3073a(Context context, C0514e.c cVar, Resources resources, int i6) {
        Object m3200k = m3200k();
        for (C0514e.d dVar : cVar.m2977a()) {
            File m3182e = C0561f0.m3182e(context);
            if (m3182e == null) {
                return null;
            }
            try {
                if (!C0561f0.m3180c(m3182e, resources, dVar.m2979b())) {
                    return null;
                }
                if (!m3196g(m3200k, m3182e.getPath(), dVar.m2982e(), dVar.m2983f())) {
                    return null;
                }
            } catch (RuntimeException unused) {
                return null;
            } finally {
                m3182e.delete();
            }
        }
        return m3197h(m3200k);
    }

    @Override // androidx.core.graphics.C0559e0
    /* renamed from: b */
    public Typeface mo3074b(Context context, CancellationSignal cancellationSignal, C0595g.b[] bVarArr, int i6) {
        if (bVarArr.length < 1) {
            return null;
        }
        C0595g.b mo3076f = mo3076f(bVarArr, i6);
        try {
            ParcelFileDescriptor openFileDescriptor = context.getContentResolver().openFileDescriptor(mo3076f.m3288d(), "r", cancellationSignal);
            if (openFileDescriptor == null) {
                if (openFileDescriptor != null) {
                    openFileDescriptor.close();
                }
                return null;
            }
            try {
                File m3198i = m3198i(openFileDescriptor);
                if (m3198i != null && m3198i.canRead()) {
                    Typeface createFromFile = Typeface.createFromFile(m3198i);
                    openFileDescriptor.close();
                    return createFromFile;
                }
                FileInputStream fileInputStream = new FileInputStream(openFileDescriptor.getFileDescriptor());
                try {
                    Typeface m3158c = super.m3158c(context, fileInputStream);
                    fileInputStream.close();
                    openFileDescriptor.close();
                    return m3158c;
                } finally {
                }
            } finally {
            }
        } catch (IOException unused) {
            return null;
        }
    }
}
