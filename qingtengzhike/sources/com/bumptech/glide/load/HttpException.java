package com.bumptech.glide.load;

import java.io.IOException;

/* loaded from: classes.dex */
public final class HttpException extends IOException {
    public static final int UNKNOWN = -1;
    private static final long serialVersionUID = 1;
    private final int statusCode;

    public HttpException(int i6) {
        this("Http request failed", i6);
    }

    @Deprecated
    public HttpException(String str) {
        this(str, -1);
    }

    public HttpException(String str, int i6) {
        this(str, i6, null);
    }

    public HttpException(String str, int i6, Throwable th) {
        super(str + ", status code: " + i6, th);
        this.statusCode = i6;
    }

    public int getStatusCode() {
        return this.statusCode;
    }
}
