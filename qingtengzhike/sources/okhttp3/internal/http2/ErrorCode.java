package okhttp3.internal.http2;

import kotlin.jvm.internal.C2704f;

/* loaded from: classes.dex */
public enum ErrorCode {
    NO_ERROR(0),
    PROTOCOL_ERROR(1),
    INTERNAL_ERROR(2),
    FLOW_CONTROL_ERROR(3),
    SETTINGS_TIMEOUT(4),
    STREAM_CLOSED(5),
    FRAME_SIZE_ERROR(6),
    REFUSED_STREAM(7),
    CANCEL(8),
    COMPRESSION_ERROR(9),
    CONNECT_ERROR(10),
    ENHANCE_YOUR_CALM(11),
    INADEQUATE_SECURITY(12),
    HTTP_1_1_REQUIRED(13);

    public static final C3096a Companion = new C3096a(null);
    private final int httpCode;

    /* renamed from: okhttp3.internal.http2.ErrorCode$a */
    public static final class C3096a {
        private C3096a() {
        }

        public /* synthetic */ C3096a(C2704f c2704f) {
            this();
        }

        /* renamed from: a */
        public final ErrorCode m15573a(int i6) {
            for (ErrorCode errorCode : ErrorCode.values()) {
                if (errorCode.getHttpCode() == i6) {
                    return errorCode;
                }
            }
            return null;
        }
    }

    ErrorCode(int i6) {
        this.httpCode = i6;
    }

    public final int getHttpCode() {
        return this.httpCode;
    }
}
