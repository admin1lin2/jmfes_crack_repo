package com.github.barteksc.pdfviewer.exception;

/* loaded from: classes.dex */
public class PageRenderingException extends Exception {
    private final int page;

    public PageRenderingException(int i6, Throwable th) {
        super(th);
        this.page = i6;
    }

    public int getPage() {
        return this.page;
    }
}
