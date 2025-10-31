package org.jsoup.select;

import org.jsoup.nodes.AbstractC3133j;

/* loaded from: classes.dex */
public interface NodeFilter {

    public enum FilterResult {
        CONTINUE,
        SKIP_CHILDREN,
        SKIP_ENTIRELY,
        REMOVE,
        STOP
    }

    /* renamed from: a */
    FilterResult mo16464a(AbstractC3133j abstractC3133j, int i6);

    /* renamed from: b */
    FilterResult mo16465b(AbstractC3133j abstractC3133j, int i6);
}
