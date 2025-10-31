package p171z3;

import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;

/* renamed from: z3.a */
/* loaded from: classes.dex */
public class C3508a {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v13, types: [java.net.HttpURLConnection, java.net.URLConnection] */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.net.HttpURLConnection] */
    /* renamed from: a */
    public static byte[] m17362a(String str) {
        BufferedInputStream bufferedInputStream;
        Throwable th;
        HttpURLConnection httpURLConnection;
        IOException iOException;
        byte[] bArr;
        HttpURLConnection httpURLConnection2;
        MalformedURLException malformedURLException;
        BufferedInputStream bufferedInputStream2 = null;
        r0 = null;
        byte[] bArr2 = null;
        r0 = null;
        bufferedInputStream2 = null;
        BufferedInputStream bufferedInputStream3 = null;
        try {
            try {
                str = (HttpURLConnection) new URL(str).openConnection();
                try {
                    str.setRequestMethod("GET");
                    str.setDoInput(true);
                    str.setReadTimeout(20000);
                    str.setConnectTimeout(20000);
                    str.setUseCaches(false);
                    str.connect();
                    InputStream inputStream = str.getInputStream();
                    bufferedInputStream = new BufferedInputStream(inputStream);
                    try {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        byte[] bArr3 = new byte[2048];
                        while (true) {
                            int read = bufferedInputStream.read(bArr3);
                            if (read == -1) {
                                str.disconnect();
                                inputStream.close();
                                bArr2 = byteArrayOutputStream.toByteArray();
                                byteArrayOutputStream.flush();
                                try {
                                    bufferedInputStream.close();
                                    str.disconnect();
                                    return bArr2;
                                } catch (IOException e6) {
                                    e6.printStackTrace();
                                    return bArr2;
                                }
                            }
                            byteArrayOutputStream.write(bArr3, 0, read);
                        }
                    } catch (MalformedURLException e7) {
                        malformedURLException = e7;
                        bArr = bArr2;
                        bufferedInputStream3 = bufferedInputStream;
                        httpURLConnection2 = str;
                        malformedURLException.printStackTrace();
                        if (bufferedInputStream3 != null) {
                            try {
                                bufferedInputStream3.close();
                            } catch (IOException e8) {
                                e = e8;
                                e.printStackTrace();
                                return bArr;
                            }
                        }
                        if (httpURLConnection2 != null) {
                            httpURLConnection2.disconnect();
                        }
                        return bArr;
                    } catch (IOException e9) {
                        iOException = e9;
                        bArr = bArr2;
                        bufferedInputStream2 = bufferedInputStream;
                        httpURLConnection = str;
                        iOException.printStackTrace();
                        if (bufferedInputStream2 != null) {
                            try {
                                bufferedInputStream2.close();
                            } catch (IOException e10) {
                                e = e10;
                                e.printStackTrace();
                                return bArr;
                            }
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        return bArr;
                    } catch (Throwable th2) {
                        th = th2;
                        if (bufferedInputStream != null) {
                            try {
                                bufferedInputStream.close();
                            } catch (IOException e11) {
                                e11.printStackTrace();
                                throw th;
                            }
                        }
                        if (str != 0) {
                            str.disconnect();
                        }
                        throw th;
                    }
                } catch (MalformedURLException e12) {
                    malformedURLException = e12;
                    bArr = null;
                    httpURLConnection2 = str;
                } catch (IOException e13) {
                    iOException = e13;
                    bArr = null;
                    httpURLConnection = str;
                }
            } catch (MalformedURLException e14) {
                httpURLConnection2 = null;
                malformedURLException = e14;
                bArr = null;
            } catch (IOException e15) {
                httpURLConnection = null;
                iOException = e15;
                bArr = null;
            } catch (Throwable th3) {
                bufferedInputStream = null;
                th = th3;
                str = 0;
            }
        } catch (Throwable th4) {
            bufferedInputStream = null;
            th = th4;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0085: MOVE (r1 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:47:0x0085 */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v10, types: [java.net.HttpURLConnection, java.net.URLConnection] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.net.HttpURLConnection] */
    /* renamed from: b */
    public static String m17363b(String str) {
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2;
        StringBuilder sb = new StringBuilder();
        String str2 = null;
        str2 = null;
        str2 = null;
        str2 = null;
        str2 = null;
        r1 = null;
        BufferedReader bufferedReader3 = null;
        try {
        } catch (IOException e6) {
            e6.printStackTrace();
        }
        try {
            try {
                str = (HttpURLConnection) new URL(str).openConnection();
            } catch (MalformedURLException e7) {
                e = e7;
                str = 0;
                bufferedReader = null;
            } catch (IOException e8) {
                e = e8;
                str = 0;
                bufferedReader = null;
            } catch (Throwable th) {
                th = th;
                str = 0;
            }
            try {
                str.setRequestMethod("GET");
                str.setDoInput(true);
                str.setReadTimeout(3000);
                str.setConnectTimeout(3000);
                str.setUseCaches(false);
                str.connect();
                bufferedReader = new BufferedReader(new InputStreamReader(str.getInputStream(), "UTF-8"));
                while (true) {
                    try {
                        String readLine = bufferedReader.readLine();
                        if (readLine == null) {
                            break;
                        }
                        sb.append(readLine);
                    } catch (MalformedURLException e9) {
                        e = e9;
                        e.printStackTrace();
                        if (bufferedReader != null) {
                            bufferedReader.close();
                        }
                        if (str != 0) {
                            str.disconnect();
                        }
                        return str2;
                    } catch (IOException e10) {
                        e = e10;
                        e.printStackTrace();
                        if (bufferedReader != null) {
                            bufferedReader.close();
                        }
                        if (str != 0) {
                            str.disconnect();
                        }
                        return str2;
                    }
                }
                str2 = sb.toString();
                bufferedReader.close();
                str.disconnect();
            } catch (MalformedURLException e11) {
                e = e11;
                bufferedReader = null;
            } catch (IOException e12) {
                e = e12;
                bufferedReader = null;
            } catch (Throwable th2) {
                th = th2;
                if (bufferedReader3 != null) {
                    try {
                        bufferedReader3.close();
                    } catch (IOException e13) {
                        e13.printStackTrace();
                        throw th;
                    }
                }
                if (str != 0) {
                    str.disconnect();
                }
                throw th;
            }
            return str2;
        } catch (Throwable th3) {
            th = th3;
            bufferedReader3 = bufferedReader2;
        }
    }
}
