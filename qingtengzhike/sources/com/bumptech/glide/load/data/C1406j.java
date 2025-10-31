package com.bumptech.glide.load.data;

import android.text.TextUtils;
import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.HttpException;
import com.bumptech.glide.load.data.InterfaceC1400d;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Map;
import p080l1.C2917g;
import p169z1.C3498c;
import p169z1.C3501f;

/* renamed from: com.bumptech.glide.load.data.j */
/* loaded from: classes.dex */
public class C1406j implements InterfaceC1400d<InputStream> {

    /* renamed from: k */
    static final b f6290k = new a();

    /* renamed from: c */
    private final C2917g f6291c;

    /* renamed from: f */
    private final int f6292f;

    /* renamed from: g */
    private final b f6293g;

    /* renamed from: h */
    private HttpURLConnection f6294h;

    /* renamed from: i */
    private InputStream f6295i;

    /* renamed from: j */
    private volatile boolean f6296j;

    /* renamed from: com.bumptech.glide.load.data.j$a */
    private static class a implements b {
        a() {
        }

        @Override // com.bumptech.glide.load.data.C1406j.b
        /* renamed from: a */
        public HttpURLConnection mo7761a(URL url) {
            return (HttpURLConnection) url.openConnection();
        }
    }

    /* renamed from: com.bumptech.glide.load.data.j$b */
    interface b {
        /* renamed from: a */
        HttpURLConnection mo7761a(URL url);
    }

    public C1406j(C2917g c2917g, int i6) {
        this(c2917g, i6, f6290k);
    }

    C1406j(C2917g c2917g, int i6, b bVar) {
        this.f6291c = c2917g;
        this.f6292f = i6;
        this.f6293g = bVar;
    }

    /* renamed from: c */
    private HttpURLConnection m7755c(URL url, Map<String, String> map) {
        try {
            HttpURLConnection mo7761a = this.f6293g.mo7761a(url);
            for (Map.Entry<String, String> entry : map.entrySet()) {
                mo7761a.addRequestProperty(entry.getKey(), entry.getValue());
            }
            mo7761a.setConnectTimeout(this.f6292f);
            mo7761a.setReadTimeout(this.f6292f);
            mo7761a.setUseCaches(false);
            mo7761a.setDoInput(true);
            mo7761a.setInstanceFollowRedirects(false);
            return mo7761a;
        } catch (IOException e6) {
            throw new HttpException("URL.openConnection threw", 0, e6);
        }
    }

    /* renamed from: d */
    private static int m7756d(HttpURLConnection httpURLConnection) {
        try {
            return httpURLConnection.getResponseCode();
        } catch (IOException e6) {
            if (!Log.isLoggable("HttpUrlFetcher", 3)) {
                return -1;
            }
            Log.d("HttpUrlFetcher", "Failed to get a response code", e6);
            return -1;
        }
    }

    /* renamed from: g */
    private InputStream m7757g(HttpURLConnection httpURLConnection) {
        InputStream inputStream;
        try {
            if (TextUtils.isEmpty(httpURLConnection.getContentEncoding())) {
                inputStream = C3498c.m17315f(httpURLConnection.getInputStream(), httpURLConnection.getContentLength());
            } else {
                if (Log.isLoggable("HttpUrlFetcher", 3)) {
                    Log.d("HttpUrlFetcher", "Got non empty content encoding: " + httpURLConnection.getContentEncoding());
                }
                inputStream = httpURLConnection.getInputStream();
            }
            this.f6295i = inputStream;
            return this.f6295i;
        } catch (IOException e6) {
            throw new HttpException("Failed to obtain InputStream", m7756d(httpURLConnection), e6);
        }
    }

    /* renamed from: h */
    private static boolean m7758h(int i6) {
        return i6 / 100 == 2;
    }

    /* renamed from: i */
    private static boolean m7759i(int i6) {
        return i6 / 100 == 3;
    }

    /* renamed from: j */
    private InputStream m7760j(URL url, int i6, URL url2, Map<String, String> map) {
        if (i6 >= 5) {
            throw new HttpException("Too many (> 5) redirects!", -1);
        }
        if (url2 != null) {
            try {
                if (url.toURI().equals(url2.toURI())) {
                    throw new HttpException("In re-direct loop", -1);
                }
            } catch (URISyntaxException unused) {
            }
        }
        HttpURLConnection m7755c = m7755c(url, map);
        this.f6294h = m7755c;
        try {
            m7755c.connect();
            this.f6295i = this.f6294h.getInputStream();
            if (this.f6296j) {
                return null;
            }
            int m7756d = m7756d(this.f6294h);
            if (m7758h(m7756d)) {
                return m7757g(this.f6294h);
            }
            if (!m7759i(m7756d)) {
                if (m7756d == -1) {
                    throw new HttpException(m7756d);
                }
                try {
                    throw new HttpException(this.f6294h.getResponseMessage(), m7756d);
                } catch (IOException e6) {
                    throw new HttpException("Failed to get a response message", m7756d, e6);
                }
            }
            String headerField = this.f6294h.getHeaderField("Location");
            if (TextUtils.isEmpty(headerField)) {
                throw new HttpException("Received empty or null redirect url", m7756d);
            }
            try {
                URL url3 = new URL(url, headerField);
                mo7739b();
                return m7760j(url3, i6 + 1, url, map);
            } catch (MalformedURLException e7) {
                throw new HttpException("Bad redirect url: " + headerField, m7756d, e7);
            }
        } catch (IOException e8) {
            throw new HttpException("Failed to connect or obtain data", m7756d(this.f6294h), e8);
        }
    }

    @Override // com.bumptech.glide.load.data.InterfaceC1400d
    /* renamed from: a */
    public Class<InputStream> mo7734a() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC1400d
    /* renamed from: b */
    public void mo7739b() {
        InputStream inputStream = this.f6295i;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
        HttpURLConnection httpURLConnection = this.f6294h;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        this.f6294h = null;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC1400d
    public void cancel() {
        this.f6296j = true;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC1400d
    /* renamed from: e */
    public DataSource mo7742e() {
        return DataSource.REMOTE;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC1400d
    /* renamed from: f */
    public void mo7743f(Priority priority, InterfaceC1400d.a<? super InputStream> aVar) {
        StringBuilder sb;
        long m17323b = C3501f.m17323b();
        try {
            try {
                aVar.mo7748d(m7760j(this.f6291c.m15001h(), 0, null, this.f6291c.m15000e()));
            } catch (IOException e6) {
                if (Log.isLoggable("HttpUrlFetcher", 3)) {
                    Log.d("HttpUrlFetcher", "Failed to load data for url", e6);
                }
                aVar.mo7747c(e6);
                if (!Log.isLoggable("HttpUrlFetcher", 2)) {
                    return;
                } else {
                    sb = new StringBuilder();
                }
            }
            if (Log.isLoggable("HttpUrlFetcher", 2)) {
                sb = new StringBuilder();
                sb.append("Finished http url fetcher fetch in ");
                sb.append(C3501f.m17322a(m17323b));
                Log.v("HttpUrlFetcher", sb.toString());
            }
        } catch (Throwable th) {
            if (Log.isLoggable("HttpUrlFetcher", 2)) {
                Log.v("HttpUrlFetcher", "Finished http url fetcher fetch in " + C3501f.m17322a(m17323b));
            }
            throw th;
        }
    }
}
