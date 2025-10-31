package com.bumptech.glide.load.data;

import android.content.res.AssetManager;
import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.InterfaceC1400d;
import java.io.IOException;

/* renamed from: com.bumptech.glide.load.data.b */
/* loaded from: classes.dex */
public abstract class AbstractC1398b<T> implements InterfaceC1400d<T> {

    /* renamed from: c */
    private final String f6275c;

    /* renamed from: f */
    private final AssetManager f6276f;

    /* renamed from: g */
    private T f6277g;

    public AbstractC1398b(AssetManager assetManager, String str) {
        this.f6276f = assetManager;
        this.f6275c = str;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC1400d
    /* renamed from: b */
    public void mo7739b() {
        T t5 = this.f6277g;
        if (t5 == null) {
            return;
        }
        try {
            mo7740c(t5);
        } catch (IOException unused) {
        }
    }

    /* renamed from: c */
    protected abstract void mo7740c(T t5);

    @Override // com.bumptech.glide.load.data.InterfaceC1400d
    public void cancel() {
    }

    /* renamed from: d */
    protected abstract T mo7741d(AssetManager assetManager, String str);

    @Override // com.bumptech.glide.load.data.InterfaceC1400d
    /* renamed from: e */
    public DataSource mo7742e() {
        return DataSource.LOCAL;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC1400d
    /* renamed from: f */
    public void mo7743f(Priority priority, InterfaceC1400d.a<? super T> aVar) {
        try {
            T mo7741d = mo7741d(this.f6276f, this.f6275c);
            this.f6277g = mo7741d;
            aVar.mo7748d(mo7741d);
        } catch (IOException e6) {
            if (Log.isLoggable("AssetPathFetcher", 3)) {
                Log.d("AssetPathFetcher", "Failed to load data from asset manager", e6);
            }
            aVar.mo7747c(e6);
        }
    }
}
