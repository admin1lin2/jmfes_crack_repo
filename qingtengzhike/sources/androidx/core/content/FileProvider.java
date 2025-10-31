package androidx.core.content;

import android.annotation.SuppressLint;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.content.res.XmlResourceParser;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes.dex */
public class FileProvider extends ContentProvider {

    /* renamed from: g */
    private static final String[] f3103g = {"_display_name", "_size"};

    /* renamed from: h */
    private static final File f3104h = new File("/");

    /* renamed from: i */
    private static final HashMap<String, InterfaceC0499b> f3105i = new HashMap<>();

    /* renamed from: c */
    private InterfaceC0499b f3106c;

    /* renamed from: f */
    private int f3107f = 0;

    /* renamed from: androidx.core.content.FileProvider$a */
    static class C0498a {
        /* renamed from: a */
        static File[] m2890a(Context context) {
            return context.getExternalMediaDirs();
        }
    }

    /* renamed from: androidx.core.content.FileProvider$b */
    interface InterfaceC0499b {
        /* renamed from: a */
        File mo2891a(Uri uri);

        /* renamed from: b */
        Uri mo2892b(File file);
    }

    /* renamed from: androidx.core.content.FileProvider$c */
    static class C0500c implements InterfaceC0499b {

        /* renamed from: a */
        private final String f3108a;

        /* renamed from: b */
        private final HashMap<String, File> f3109b = new HashMap<>();

        C0500c(String str) {
            this.f3108a = str;
        }

        @Override // androidx.core.content.FileProvider.InterfaceC0499b
        /* renamed from: a */
        public File mo2891a(Uri uri) {
            String encodedPath = uri.getEncodedPath();
            int indexOf = encodedPath.indexOf(47, 1);
            String decode = Uri.decode(encodedPath.substring(1, indexOf));
            String decode2 = Uri.decode(encodedPath.substring(indexOf + 1));
            File file = this.f3109b.get(decode);
            if (file == null) {
                throw new IllegalArgumentException("Unable to find configured root for " + uri);
            }
            File file2 = new File(file, decode2);
            try {
                File canonicalFile = file2.getCanonicalFile();
                if (canonicalFile.getPath().startsWith(file.getPath())) {
                    return canonicalFile;
                }
                throw new SecurityException("Resolved path jumped beyond configured root");
            } catch (IOException unused) {
                throw new IllegalArgumentException("Failed to resolve canonical path for " + file2);
            }
        }

        @Override // androidx.core.content.FileProvider.InterfaceC0499b
        /* renamed from: b */
        public Uri mo2892b(File file) {
            try {
                String canonicalPath = file.getCanonicalPath();
                Map.Entry<String, File> entry = null;
                for (Map.Entry<String, File> entry2 : this.f3109b.entrySet()) {
                    String path = entry2.getValue().getPath();
                    if (canonicalPath.startsWith(path) && (entry == null || path.length() > entry.getValue().getPath().length())) {
                        entry = entry2;
                    }
                }
                if (entry == null) {
                    throw new IllegalArgumentException("Failed to find configured root that contains " + canonicalPath);
                }
                String path2 = entry.getValue().getPath();
                boolean endsWith = path2.endsWith("/");
                int length = path2.length();
                if (!endsWith) {
                    length++;
                }
                return new Uri.Builder().scheme("content").authority(this.f3108a).encodedPath(Uri.encode(entry.getKey()) + '/' + Uri.encode(canonicalPath.substring(length), "/")).build();
            } catch (IOException unused) {
                throw new IllegalArgumentException("Failed to resolve canonical path for " + file);
            }
        }

        /* renamed from: c */
        void m2893c(String str, File file) {
            if (TextUtils.isEmpty(str)) {
                throw new IllegalArgumentException("Name must not be empty");
            }
            try {
                this.f3109b.put(str, file.getCanonicalFile());
            } catch (IOException e6) {
                throw new IllegalArgumentException("Failed to resolve canonical path for " + file, e6);
            }
        }
    }

    /* renamed from: a */
    private static File m2882a(File file, String... strArr) {
        for (String str : strArr) {
            if (str != null) {
                file = new File(file, str);
            }
        }
        return file;
    }

    /* renamed from: b */
    private static Object[] m2883b(Object[] objArr, int i6) {
        Object[] objArr2 = new Object[i6];
        System.arraycopy(objArr, 0, objArr2, 0, i6);
        return objArr2;
    }

    /* renamed from: c */
    private static String[] m2884c(String[] strArr, int i6) {
        String[] strArr2 = new String[i6];
        System.arraycopy(strArr, 0, strArr2, 0, i6);
        return strArr2;
    }

    /* renamed from: d */
    static XmlResourceParser m2885d(Context context, String str, ProviderInfo providerInfo, int i6) {
        if (providerInfo == null) {
            throw new IllegalArgumentException("Couldn't find meta-data for provider with authority " + str);
        }
        if (providerInfo.metaData == null && i6 != 0) {
            Bundle bundle = new Bundle(1);
            providerInfo.metaData = bundle;
            bundle.putInt("android.support.FILE_PROVIDER_PATHS", i6);
        }
        XmlResourceParser loadXmlMetaData = providerInfo.loadXmlMetaData(context.getPackageManager(), "android.support.FILE_PROVIDER_PATHS");
        if (loadXmlMetaData != null) {
            return loadXmlMetaData;
        }
        throw new IllegalArgumentException("Missing android.support.FILE_PROVIDER_PATHS meta-data");
    }

    /* renamed from: e */
    private static InterfaceC0499b m2886e(Context context, String str, int i6) {
        InterfaceC0499b interfaceC0499b;
        HashMap<String, InterfaceC0499b> hashMap = f3105i;
        synchronized (hashMap) {
            interfaceC0499b = hashMap.get(str);
            if (interfaceC0499b == null) {
                try {
                    try {
                        interfaceC0499b = m2889h(context, str, i6);
                        hashMap.put(str, interfaceC0499b);
                    } catch (IOException e6) {
                        throw new IllegalArgumentException("Failed to parse android.support.FILE_PROVIDER_PATHS meta-data", e6);
                    }
                } catch (XmlPullParserException e7) {
                    throw new IllegalArgumentException("Failed to parse android.support.FILE_PROVIDER_PATHS meta-data", e7);
                }
            }
        }
        return interfaceC0499b;
    }

    /* renamed from: f */
    public static Uri m2887f(Context context, String str, File file) {
        return m2886e(context, str, 0).mo2892b(file);
    }

    /* renamed from: g */
    private static int m2888g(String str) {
        if ("r".equals(str)) {
            return 268435456;
        }
        if ("w".equals(str) || "wt".equals(str)) {
            return 738197504;
        }
        if ("wa".equals(str)) {
            return 704643072;
        }
        if ("rw".equals(str)) {
            return 939524096;
        }
        if ("rwt".equals(str)) {
            return 1006632960;
        }
        throw new IllegalArgumentException("Invalid mode: " + str);
    }

    /* renamed from: h */
    private static InterfaceC0499b m2889h(Context context, String str, int i6) {
        C0500c c0500c = new C0500c(str);
        XmlResourceParser m2885d = m2885d(context, str, context.getPackageManager().resolveContentProvider(str, 128), i6);
        while (true) {
            int next = m2885d.next();
            if (next == 1) {
                return c0500c;
            }
            if (next == 2) {
                String name = m2885d.getName();
                File file = null;
                String attributeValue = m2885d.getAttributeValue(null, "name");
                String attributeValue2 = m2885d.getAttributeValue(null, "path");
                if ("root-path".equals(name)) {
                    file = f3104h;
                } else if ("files-path".equals(name)) {
                    file = context.getFilesDir();
                } else if ("cache-path".equals(name)) {
                    file = context.getCacheDir();
                } else if ("external-path".equals(name)) {
                    file = Environment.getExternalStorageDirectory();
                } else if ("external-files-path".equals(name)) {
                    File[] m2901f = C0502a.m2901f(context, null);
                    if (m2901f.length > 0) {
                        file = m2901f[0];
                    }
                } else if ("external-cache-path".equals(name)) {
                    File[] m2900e = C0502a.m2900e(context);
                    if (m2900e.length > 0) {
                        file = m2900e[0];
                    }
                } else if ("external-media-path".equals(name)) {
                    File[] m2890a = C0498a.m2890a(context);
                    if (m2890a.length > 0) {
                        file = m2890a[0];
                    }
                }
                if (file != null) {
                    c0500c.m2893c(attributeValue, m2882a(file, attributeValue2));
                }
            }
        }
    }

    @Override // android.content.ContentProvider
    public void attachInfo(Context context, ProviderInfo providerInfo) {
        super.attachInfo(context, providerInfo);
        if (providerInfo.exported) {
            throw new SecurityException("Provider must not be exported");
        }
        if (!providerInfo.grantUriPermissions) {
            throw new SecurityException("Provider must grant uri permissions");
        }
        String str = providerInfo.authority.split(";")[0];
        HashMap<String, InterfaceC0499b> hashMap = f3105i;
        synchronized (hashMap) {
            hashMap.remove(str);
        }
        this.f3106c = m2886e(context, str, this.f3107f);
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return this.f3106c.mo2891a(uri).delete() ? 1 : 0;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        File mo2891a = this.f3106c.mo2891a(uri);
        int lastIndexOf = mo2891a.getName().lastIndexOf(46);
        if (lastIndexOf < 0) {
            return "application/octet-stream";
        }
        String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(mo2891a.getName().substring(lastIndexOf + 1));
        return mimeTypeFromExtension != null ? mimeTypeFromExtension : "application/octet-stream";
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        throw new UnsupportedOperationException("No external inserts");
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    @SuppressLint({"UnknownNullness"})
    public ParcelFileDescriptor openFile(Uri uri, String str) {
        return ParcelFileDescriptor.open(this.f3106c.mo2891a(uri), m2888g(str));
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        int i6;
        File mo2891a = this.f3106c.mo2891a(uri);
        String queryParameter = uri.getQueryParameter("displayName");
        if (strArr == null) {
            strArr = f3103g;
        }
        String[] strArr3 = new String[strArr.length];
        Object[] objArr = new Object[strArr.length];
        int i7 = 0;
        for (String str3 : strArr) {
            if ("_display_name".equals(str3)) {
                strArr3[i7] = "_display_name";
                i6 = i7 + 1;
                objArr[i7] = queryParameter == null ? mo2891a.getName() : queryParameter;
            } else if ("_size".equals(str3)) {
                strArr3[i7] = "_size";
                i6 = i7 + 1;
                objArr[i7] = Long.valueOf(mo2891a.length());
            }
            i7 = i6;
        }
        String[] m2884c = m2884c(strArr3, i7);
        Object[] m2883b = m2883b(objArr, i7);
        MatrixCursor matrixCursor = new MatrixCursor(m2884c, 1);
        matrixCursor.addRow(m2883b);
        return matrixCursor;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        throw new UnsupportedOperationException("No external updates");
    }
}
