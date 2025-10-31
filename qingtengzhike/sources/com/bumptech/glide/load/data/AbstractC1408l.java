package com.bumptech.glide.load.data;

import android.content.ContentResolver;
import android.net.Uri;
import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.InterfaceC1400d;
import java.io.FileNotFoundException;
import java.io.IOException;

/* renamed from: com.bumptech.glide.load.data.l */
/* loaded from: classes.dex */
public abstract class AbstractC1408l<T> implements InterfaceC1400d<T> {

    /* renamed from: c */
    private final Uri f6299c;

    /* renamed from: f */
    private final ContentResolver f6300f;

    /* renamed from: g */
    private T f6301g;

    public AbstractC1408l(ContentResolver contentResolver, Uri uri) {
        this.f6300f = contentResolver;
        this.f6299c = uri;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC1400d
    /* renamed from: b */
    public void mo7739b() {
        T t5 = this.f6301g;
        if (t5 != null) {
            try {
                mo7735c(t5);
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: c */
    protected abstract void mo7735c(T t5);

    @Override // com.bumptech.glide.load.data.InterfaceC1400d
    public void cancel() {
    }

    /* renamed from: d */
    protected abstract T mo7736d(Uri uri, ContentResolver contentResolver);

    @Override // com.bumptech.glide.load.data.InterfaceC1400d
    /* renamed from: e */
    public DataSource mo7742e() {
        return DataSource.LOCAL;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC1400d
    /* renamed from: f */
    public final void mo7743f(Priority priority, InterfaceC1400d.a<? super T> aVar) {
        try {
            T mo7736d = mo7736d(this.f6299c, this.f6300f);
            this.f6301g = mo7736d;
            aVar.mo7748d(mo7736d);
        } catch (FileNotFoundException e6) {
            if (Log.isLoggable("LocalUriFetcher", 3)) {
                Log.d("LocalUriFetcher", "Failed to open Uri", e6);
            }
            aVar.mo7747c(e6);
        }
    }
}
