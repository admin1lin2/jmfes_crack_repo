package p028d5;

import java.util.List;
import kotlin.jvm.internal.C2706h;
import okhttp3.internal.http2.ErrorCode;
import p063i5.InterfaceC2559e;

/* renamed from: d5.f */
/* loaded from: classes.dex */
public interface InterfaceC2395f {

    /* renamed from: a */
    public static final a f11603a = a.f11605a;

    /* renamed from: b */
    public static final InterfaceC2395f f11604b = new a.C3531a();

    /* renamed from: d5.f$a */
    public static final class a {

        /* renamed from: a */
        static final /* synthetic */ a f11605a = new a();

        /* renamed from: d5.f$a$a, reason: collision with other inner class name */
        private static final class C3531a implements InterfaceC2395f {
            @Override // p028d5.InterfaceC2395f
            /* renamed from: a */
            public boolean mo13022a(int i6, List<C2390a> requestHeaders) {
                C2706h.m14205f(requestHeaders, "requestHeaders");
                return true;
            }

            @Override // p028d5.InterfaceC2395f
            /* renamed from: b */
            public boolean mo13023b(int i6, List<C2390a> responseHeaders, boolean z5) {
                C2706h.m14205f(responseHeaders, "responseHeaders");
                return true;
            }

            @Override // p028d5.InterfaceC2395f
            /* renamed from: c */
            public boolean mo13024c(int i6, InterfaceC2559e source, int i7, boolean z5) {
                C2706h.m14205f(source, "source");
                source.skip(i7);
                return true;
            }

            @Override // p028d5.InterfaceC2395f
            /* renamed from: d */
            public void mo13025d(int i6, ErrorCode errorCode) {
                C2706h.m14205f(errorCode, "errorCode");
            }
        }

        private a() {
        }
    }

    /* renamed from: a */
    boolean mo13022a(int i6, List<C2390a> list);

    /* renamed from: b */
    boolean mo13023b(int i6, List<C2390a> list, boolean z5);

    /* renamed from: c */
    boolean mo13024c(int i6, InterfaceC2559e interfaceC2559e, int i7, boolean z5);

    /* renamed from: d */
    void mo13025d(int i6, ErrorCode errorCode);
}
