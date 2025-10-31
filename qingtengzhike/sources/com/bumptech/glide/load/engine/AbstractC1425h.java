package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.EncodeStrategy;

/* renamed from: com.bumptech.glide.load.engine.h */
/* loaded from: classes.dex */
public abstract class AbstractC1425h {

    /* renamed from: a */
    public static final AbstractC1425h f6400a = new a();

    /* renamed from: b */
    public static final AbstractC1425h f6401b = new b();

    /* renamed from: c */
    public static final AbstractC1425h f6402c = new c();

    /* renamed from: d */
    public static final AbstractC1425h f6403d = new d();

    /* renamed from: e */
    public static final AbstractC1425h f6404e = new e();

    /* renamed from: com.bumptech.glide.load.engine.h$a */
    class a extends AbstractC1425h {
        a() {
        }

        @Override // com.bumptech.glide.load.engine.AbstractC1425h
        /* renamed from: a */
        public boolean mo7857a() {
            return true;
        }

        @Override // com.bumptech.glide.load.engine.AbstractC1425h
        /* renamed from: b */
        public boolean mo7858b() {
            return true;
        }

        @Override // com.bumptech.glide.load.engine.AbstractC1425h
        /* renamed from: c */
        public boolean mo7859c(DataSource dataSource) {
            return dataSource == DataSource.REMOTE;
        }

        @Override // com.bumptech.glide.load.engine.AbstractC1425h
        /* renamed from: d */
        public boolean mo7860d(boolean z5, DataSource dataSource, EncodeStrategy encodeStrategy) {
            return (dataSource == DataSource.RESOURCE_DISK_CACHE || dataSource == DataSource.MEMORY_CACHE) ? false : true;
        }
    }

    /* renamed from: com.bumptech.glide.load.engine.h$b */
    class b extends AbstractC1425h {
        b() {
        }

        @Override // com.bumptech.glide.load.engine.AbstractC1425h
        /* renamed from: a */
        public boolean mo7857a() {
            return false;
        }

        @Override // com.bumptech.glide.load.engine.AbstractC1425h
        /* renamed from: b */
        public boolean mo7858b() {
            return false;
        }

        @Override // com.bumptech.glide.load.engine.AbstractC1425h
        /* renamed from: c */
        public boolean mo7859c(DataSource dataSource) {
            return false;
        }

        @Override // com.bumptech.glide.load.engine.AbstractC1425h
        /* renamed from: d */
        public boolean mo7860d(boolean z5, DataSource dataSource, EncodeStrategy encodeStrategy) {
            return false;
        }
    }

    /* renamed from: com.bumptech.glide.load.engine.h$c */
    class c extends AbstractC1425h {
        c() {
        }

        @Override // com.bumptech.glide.load.engine.AbstractC1425h
        /* renamed from: a */
        public boolean mo7857a() {
            return true;
        }

        @Override // com.bumptech.glide.load.engine.AbstractC1425h
        /* renamed from: b */
        public boolean mo7858b() {
            return false;
        }

        @Override // com.bumptech.glide.load.engine.AbstractC1425h
        /* renamed from: c */
        public boolean mo7859c(DataSource dataSource) {
            return (dataSource == DataSource.DATA_DISK_CACHE || dataSource == DataSource.MEMORY_CACHE) ? false : true;
        }

        @Override // com.bumptech.glide.load.engine.AbstractC1425h
        /* renamed from: d */
        public boolean mo7860d(boolean z5, DataSource dataSource, EncodeStrategy encodeStrategy) {
            return false;
        }
    }

    /* renamed from: com.bumptech.glide.load.engine.h$d */
    class d extends AbstractC1425h {
        d() {
        }

        @Override // com.bumptech.glide.load.engine.AbstractC1425h
        /* renamed from: a */
        public boolean mo7857a() {
            return false;
        }

        @Override // com.bumptech.glide.load.engine.AbstractC1425h
        /* renamed from: b */
        public boolean mo7858b() {
            return true;
        }

        @Override // com.bumptech.glide.load.engine.AbstractC1425h
        /* renamed from: c */
        public boolean mo7859c(DataSource dataSource) {
            return false;
        }

        @Override // com.bumptech.glide.load.engine.AbstractC1425h
        /* renamed from: d */
        public boolean mo7860d(boolean z5, DataSource dataSource, EncodeStrategy encodeStrategy) {
            return (dataSource == DataSource.RESOURCE_DISK_CACHE || dataSource == DataSource.MEMORY_CACHE) ? false : true;
        }
    }

    /* renamed from: com.bumptech.glide.load.engine.h$e */
    class e extends AbstractC1425h {
        e() {
        }

        @Override // com.bumptech.glide.load.engine.AbstractC1425h
        /* renamed from: a */
        public boolean mo7857a() {
            return true;
        }

        @Override // com.bumptech.glide.load.engine.AbstractC1425h
        /* renamed from: b */
        public boolean mo7858b() {
            return true;
        }

        @Override // com.bumptech.glide.load.engine.AbstractC1425h
        /* renamed from: c */
        public boolean mo7859c(DataSource dataSource) {
            return dataSource == DataSource.REMOTE;
        }

        @Override // com.bumptech.glide.load.engine.AbstractC1425h
        /* renamed from: d */
        public boolean mo7860d(boolean z5, DataSource dataSource, EncodeStrategy encodeStrategy) {
            return ((z5 && dataSource == DataSource.DATA_DISK_CACHE) || dataSource == DataSource.LOCAL) && encodeStrategy == EncodeStrategy.TRANSFORMED;
        }
    }

    /* renamed from: a */
    public abstract boolean mo7857a();

    /* renamed from: b */
    public abstract boolean mo7858b();

    /* renamed from: c */
    public abstract boolean mo7859c(DataSource dataSource);

    /* renamed from: d */
    public abstract boolean mo7860d(boolean z5, DataSource dataSource, EncodeStrategy encodeStrategy);
}
